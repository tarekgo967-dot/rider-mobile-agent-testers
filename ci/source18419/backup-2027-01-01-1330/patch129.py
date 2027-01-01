import pathlib, re
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18429-2027-01-01/tree129/app"
OFF = "smali/dev/togo/rider/offlinemap/"
S = "Ldev/togo/rider/source18419/"

# --- AboutPage: غلاف رفيع يرث AboutView (سورس Java مترجم) ---
about = B/(OFF+"AboutPage.smali")
old_lines = len(about.read_text().splitlines())
about.write_text(f""".class public final Ldev/togo/rider/offlinemap/AboutPage;
.super {S}AboutView;
.source "AboutPage.kt"

# 18429: الجسم كله في AboutView (سورس Java مترجم في classes5.dex)

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {{p0, p1}}, {S}AboutView;-><init>(Landroid/content/Context;)V

    return-void
.end method
""")
print("AboutPage", old_lines, "->", len(about.read_text().splitlines()))
for i in range(5):
    lam = B/(OFF+f"AboutPage$$ExternalSyntheticLambda{i}.smali")
    print(lam.name, len(lam.read_text().splitlines()), "deleted")
    lam.unlink()

# --- Assignments: أجسام غلافات إلى AssignmentsView ---
P = B/(OFF+"Assignments.smali")
t = P.read_text()

def wrap(sig_line):
    m = re.match(r"\.method (.+?) (\w+|\$?\w+)\(([^)]*)\)(\S+)", sig_line)
    mods, name, args, ret = m.groups()
    arg_types = re.findall(r"L[^;]+;|\[[^ ]+|[ZBCSIFJD]", args)
    is_static = "static" in mods
    start = 0 if is_static else 1
    regs = ", ".join(f"p{start+i}" for i in range(len(arg_types)))
    lines = [sig_line, "    .locals 1", "", "    # 18429 source",
             f"    invoke-static {{{regs}}}, {S}AssignmentsView;->{name}({args}){ret}"]
    if ret != "V":
        if ret.startswith("L") or ret.startswith("["):
            lines += ["", "    move-result-object v0", "", "    return-object v0"]
        else:
            lines += ["", "    move-result v0", "", "    return v0"]
    else:
        lines += ["", "    return-void"]
    lines.append(".end method")
    return "\n".join(lines)

# استبدل كل method ما عدا clinit والكونستركتور، من الآخر للأول
methods = list(re.finditer(r"^\.method .+$", t, re.M))
total_old = total_new = 0
for m in reversed(methods):
    sig = m.group(0)
    if "<clinit>" in sig or "<init>" in sig:
        continue
    start = m.start()
    end = t.index(".end method", start) + len(".end method")
    # شيل annotations التوقيع اللي قبل الجسم؟ هي جوه نطاق method بعد السطر الأول
    new_body = wrap(sig)
    total_old += t[start:end].count("\n") + 1
    total_new += new_body.count("\n") + 1
    print(sig.split("(")[0], t[start:end].count("\n") + 1, "->", new_body.count("\n") + 1)
    t = t[:start] + new_body + t[end:]
P.write_text(t)
print("Assignments methods", total_old, "->", total_new,
      "file lines", len(t.splitlines()))

def patch(rel, old, new, name):
    p = B/rel; txt = p.read_text()
    assert txt.count(old) == 1, f"{name}: {txt.count(old)}"
    p.write_text(txt.replace(old, new)); print("OK", name)

patch("apktool.yml", "versionCode: 18428", "versionCode: 18429", "versionCode")
patch(OFF+"BuildConfig.smali",
      ".field public static final VERSION_CODE:I = 0x47fc",
      ".field public static final VERSION_CODE:I = 0x47fd",
      "BuildConfig-VERSION_CODE")
print("ALL PATCHED")
