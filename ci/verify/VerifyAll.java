// verifier168: dexlib2 MethodAnalyzer (نفس تحليل baksmali النوعي)
// على كل كلاسات dev/togo في كل dexات APK، boot classpath =
// android.jar API35 مدكس بـd8 + dexات التطبيق. API35 opcodes.
// الاستخدام: VerifyAll <apk> <android35.dex>
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.analysis.*;
import com.android.tools.smali.dexlib2.dexbacked.DexBackedDexFile;
import com.android.tools.smali.dexlib2.iface.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

public class VerifyAll {
    public static void main(String[] args) throws Exception {
        Opcodes op = Opcodes.forApi(35);
        List<ClassProvider> providers = new ArrayList<>();
        List<DexFile> appDexes = new ArrayList<>();
        // 18471: boot classpath قد يكون zip بعدة dex (android.jar API35)
        if (args[1].endsWith(".zip")) {
            try (ZipFile bz = new ZipFile(args[1])) {
                List<String> bn = new ArrayList<>();
                bz.stream().forEach(e -> {
                    if (e.getName().matches(".*classes\\d*\\.dex"))
                        bn.add(e.getName());
                });
                Collections.sort(bn);
                for (String n : bn) {
                    try (InputStream in = bz.getInputStream(bz.getEntry(n))) {
                        DexFile d = DexBackedDexFile.fromInputStream(
                            op, new BufferedInputStream(in));
                        providers.add(new DexClassProvider(d));
                        System.out.println("boot " + n + " classes="
                            + d.getClasses().size());
                    }
                }
            }
        } else {
            try (InputStream in = Files.newInputStream(Paths.get(args[1]))) {
                providers.add(new DexClassProvider(
                    DexBackedDexFile.fromInputStream(op, new BufferedInputStream(in))));
            }
        }
        try (ZipFile z = new ZipFile(args[0])) {
            List<String> names = new ArrayList<>();
            z.stream().forEach(e -> {
                if (e.getName().matches("classes\\d*\\.dex"))
                    names.add(e.getName());
            });
            Collections.sort(names);
            for (String n : names) {
                try (InputStream in = z.getInputStream(z.getEntry(n))) {
                    DexFile d = DexBackedDexFile.fromInputStream(op, new BufferedInputStream(in));
                    appDexes.add(d);
                    providers.add(new DexClassProvider(d));
                    System.out.println("dex " + n + " classes="
                        + d.getClasses().size());
                }
            }
        }
        ClassPath cp = new ClassPath(providers, true, 0);
        int classes = 0, methods = 0, errors = 0;
        List<String> errorLines = new ArrayList<>();
        for (DexFile d : appDexes) {
            for (ClassDef c : d.getClasses()) {
                if (!c.getType().startsWith("Ldev/togo/")) continue;
                classes++;
                for (Method m : c.getMethods()) {
                    if (m.getImplementation() == null) continue;
                    methods++;
                    try {
                        MethodAnalyzer a = new MethodAnalyzer(cp, m,
                            null, false);
                        AnalysisException ex = a.getAnalysisException();
                        if (ex != null) {
                            errors++;
                            errorLines.add(c.getType() + "->" + m.getName()
                                + " :: " + ex.getMessage());
                        }
                    } catch (Throwable t) {
                        errors++;
                        errorLines.add(c.getType() + "->" + m.getName()
                            + " :: THROW " + t);
                    }
                }
            }
        }
        System.out.println("VERIFY_ALL api=35 classes=" + classes
            + " methods=" + methods + " errors=" + errors);
        for (String l : errorLines) System.out.println("ERROR " + l);
        System.exit(errors == 0 ? 0 : 1);
    }
}
