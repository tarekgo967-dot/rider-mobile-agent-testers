package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import java.util.List;
import kotlin.Result.Companion;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
@dalvik.annotation.MemberClasses({dev.togo.rider.offlinemap.MainActivity$Companion.class, dev.togo.rider.offlinemap.MainActivity$RiderAttribution.class, dev.togo.rider.offlinemap.MainActivity.ShiftStart.class, dev.togo.rider.offlinemap.MainActivity$WhenMappings.class})
@dalvik.annotation.SourceDebugExtension("SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ndev/togo/rider/offlinemap/MainActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,4860:1\n1782#2,4:4861\n1782#2,4:4865\n774#2:4874\n865#2,2:4875\n295#2,2:4877\n295#2,2:4879\n774#2:4881\n865#2,2:4882\n1863#2,2:4884\n774#2:4886\n865#2,2:4887\n1567#2:4889\n1598#2,4:4890\n774#2:4894\n865#2,2:4895\n1557#2:4897\n1628#2,3:4898\n774#2:4901\n865#2,2:4902\n1863#2,2:4904\n774#2:4906\n865#2,2:4907\n1872#2,3:4909\n1872#2,3:4912\n774#2:4915\n865#2,2:4916\n1557#2:4918\n1628#2,3:4919\n2632#2,3:4922\n295#2,2:4925\n295#2,2:4927\n1782#2,4:4929\n1782#2,4:4933\n774#2:4937\n865#2,2:4938\n1734#2,3:4940\n1863#2,2:4943\n1782#2,4:4945\n1782#2,4:4949\n295#2,2:4953\n774#2:4955\n865#2,2:4956\n1782#2,4:4958\n1863#2,2:4962\n774#2:4964\n865#2,2:4965\n1557#2:4967\n1628#2,3:4968\n1557#2:4971\n1628#2,3:4972\n1755#2,3:4975\n295#2,2:4978\n1202#2,2:4980\n1230#2,4:4982\n1611#2,9:4986\n1863#2:4995\n1864#2:4997\n1620#2:4998\n774#2:4999\n865#2,2:5000\n774#2:5002\n865#2,2:5003\n1755#2,3:5005\n295#2,2:5010\n1782#2,4:5012\n774#2:5016\n865#2,2:5017\n1557#2:5019\n1628#2,3:5020\n1557#2:5023\n1628#2,3:5024\n1782#2,4:5027\n774#2:5031\n865#2,2:5032\n1611#2,9:5034\n1863#2:5043\n1864#2:5045\n1620#2:5046\n1557#2:5047\n1628#2,3:5048\n295#2,2:5051\n1#3:4869\n1#3:4996\n1#3:5044\n11165#4:4870\n11500#4,3:4871\n1069#5,2:5008\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ndev/togo/rider/offlinemap/MainActivity\n*L\n111#1:4861,4\n112#1:4865,4\n1177#1:4874\n1177#1:4875,2\n1789#1:4877,2\n2318#1:4879,2\n2421#1:4881\n2421#1:4882,2\n2423#1:4884,2\n2510#1:4886\n2510#1:4887,2\n2511#1:4889\n2511#1:4890,4\n2528#1:4894\n2528#1:4895,2\n2528#1:4897\n2528#1:4898,3\n2570#1:4901\n2570#1:4902,2\n2595#1:4904,2\n2645#1:4906\n2645#1:4907,2\n2652#1:4909,3\n2677#1:4912,3\n2685#1:4915\n2685#1:4916,2\n2685#1:4918\n2685#1:4919,3\n2688#1:4922,3\n2708#1:4925,2\n2709#1:4927,2\n2710#1:4929,4\n2723#1:4933,4\n2725#1:4937\n2725#1:4938,2\n2726#1:4940,3\n2833#1:4943,2\n2879#1:4945,4\n2880#1:4949,4\n2925#1:4953,2\n3000#1:4955\n3000#1:4956,2\n3005#1:4958,4\n3135#1:4962,2\n3559#1:4964\n3559#1:4965,2\n3559#1:4967\n3559#1:4968,3\n3561#1:4971\n3561#1:4972,3\n3567#1:4975,3\n3571#1:4978,2\n3578#1:4980,2\n3578#1:4982,4\n3579#1:4986,9\n3579#1:4995\n3579#1:4997\n3579#1:4998\n3581#1:4999\n3581#1:5000,2\n4093#1:5002\n4093#1:5003,2\n4565#1:5005,3\n4716#1:5010,2\n1626#1:5012,4\n2603#1:5016\n2603#1:5017,2\n2616#1:5019\n2616#1:5020,3\n3397#1:5023\n3397#1:5024,3\n3398#1:5027,4\n3406#1:5031\n3406#1:5032,2\n3450#1:5034,9\n3450#1:5043\n3450#1:5045\n3450#1:5046\n3523#1:5047\n3523#1:5048,3\n4419#1:5051,2\n3579#1:4996\n3450#1:5044\n1177#1:4870\n1177#1:4871,3\n4625#1:5008,2\n*E\n")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\000\u00b2\004\n\002\030\002\n\002\030\002\n\002\010\002\n\002\020\016\n\000\n\002\020\006\n\002\010\004\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020 \n\000\n\002\020\t\n\000\n\002\020\013\n\002\010\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\010\002\n\002\020\010\n\002\010\005\n\002\030\002\n\002\010\002\n\002\030\002\n\002\010\004\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\010\010\n\002\030\002\n\000\n\002\030\002\n\000\n\002\010\003\n\002\030\002\n\002\010\004\n\002\030\002\n\000\n\002\030\002\n\002\010\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\010\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\010\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\010\004\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\010\002\n\002\030\002\n\002\010\002\n\002\030\002\n\000\n\002\030\002\n\002\010\002\n\002\030\002\n\002\010\002\n\002\030\002\n\002\010\010\n\002\030\002\n\002\010\002\n\002\010\004\n\002\020\"\n\002\010\005\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020#\n\000\n\002\030\002\n\002\010\003\n\002\030\002\n\002\010\t\n\002\030\002\n\002\010\010\n\002\030\002\n\000\n\002\030\002\n\002\010\004\n\002\020!\n\002\010\t\n\002\030\002\n\000\n\002\030\002\n\002\010\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\010\002\n\002\020\002\n\002\010\014\n\002\030\002\n\002\010\022\n\002\020$\n\002\010\013\n\002\020\003\n\002\010\022\n\002\030\002\n\002\010\010\n\002\020\025\n\002\010\r\n\002\030\002\n\002\010\003\n\002\030\002\n\002\010\003\n\002\030\002\n\002\010\002\n\002\030\002\n\002\010\004\n\002\020\021\n\002\010\020\n\002\030\002\n\002\010\020\n\002\030\002\n\002\010\003\n\002\030\002\n\002\010\021\n\002\030\002\n\002\010\022\n\002\030\002\n\002\010\033\n\002\030\002\n\002\010\027*\004;a\u0083\001\030\000 \u00ac\0032\0020\001:\006\u00ac\003\u00ad\003\u00ae\003B\005\u00a2\006\002\020\002J\t\020\u00c9\001\032\0020\013H\002J\034\020\u00ca\001\032\0030\u00cb\0012\007\020\u00cc\001\032\0020R2\007\020\u00cd\001\032\0020\004H\002J\n\020\u00ce\001\032\0030\u00cb\001H\002J%\020\u00cf\001\032\0030\u00cb\0012\007\020\u00d0\001\032\0020,2\007\020\u00d1\001\032\0020\0212\007\020\u00d2\001\032\0020\021H\002J6\020\u00d3\001\032\0030\u00cb\0012\007\020\u00d4\001\032\0020\0042\007\020\u00d5\001\032\0020\0042\007\020\u00d6\001\032\0020\0042\017\020\u00d7\001\032\n\022\005\022\0030\u00cb\0010\u00d8\001H\002J\n\020\u00d9\001\032\0030\u00cb\001H\002J%\020\u00da\001\032\0030\u00cb\0012\007\020\u00db\001\032\0020M2\007\020\u00dc\001\032\0020\0042\007\020\u00dd\001\032\0020\004H\002J\t\020\u00de\001\032\0020\034H\002J\022\020\u00df\001\032\0020\0042\007\020\u00e0\001\032\0020\004H\002J\023\020\u00e1\001\032\0030\u00cb\0012\007\020\u00e2\001\032\0020\004H\002J\n\020\u00e3\001\032\0030\u00cb\001H\002J\023\020\u00e4\001\032\0030\u00cb\0012\007\020\u00d0\001\032\0020,H\002J0\020\u00e5\001\032\0030\u00cb\0012\007\020\u00e6\001\032\0020\0042\007\020\u00e7\001\032\0020\0042\007\020\u00e8\001\032\0020\0042\t\020\u00e9\001\032\004\030\0010\004H\002J\026\020\u00ea\001\032\017\022\004\022\0020\004\022\004\022\0020\0340\u00eb\001H\002J\t\020\u00ec\001\032\0020.H\002J\n\020\u00ed\001\032\0030\u00cb\001H\002J\t\020\u00ee\001\032\0020YH\002J\022\020\u00ef\001\032\0020\0042\007\020\u00d0\001\032\0020,H\002J\024\020\u00f0\001\032\0020\0042\t\020\u00f1\001\032\004\030\0010\004H\002J\n\020\u00f2\001\032\0030\u00cb\001H\002J\t\020\u00f3\001\032\0020\023H\002J\013\020\u00f4\001\032\004\030\0010\004H\002J!\020\u00f5\001\032\0030\u00cb\0012\007\020\u00d5\001\032\0020\0042\014\010\002\020\u00f6\001\032\005\030\0010\u00f7\001H\002J\n\020\u00f8\001\032\0030\u00cb\001H\002J\034\020\u00f9\001\032\0030\u00cb\0012\007\020\u00d0\001\032\0020,2\007\020\u00fa\001\032\0020\023H\002J\n\020\u00fb\001\032\0030\u00cb\001H\002J\n\020\u00fc\001\032\0030\u00cb\001H\002J\021\020\u00fd\001\032\004\030\0010\021H\002\u00a2\006\003\020\u00fe\001J\024\020\u00ff\001\032\0020\0232\t\020\u00f1\001\032\004\030\0010\004H\002J\024\020\u0080\002\032\0020\0232\t\020\u00f1\001\032\004\030\0010\004H\002J\t\020\u0081\002\032\0020\034H\002J\030\020\u0082\002\032\0020\0042\r\020\u0083\002\032\010\022\004\022\0020,0\017H\002J\n\020\u0084\002\032\0030\u00cb\001H\002J\n\020\u0085\002\032\0030\u00cb\001H\002J\n\020\u0086\002\032\0030\u00cb\001H\002J\n\020\u0087\002\032\0030\u00cb\001H\002J\024\020\u0088\002\032\0030\u00cb\0012\010\020\u0089\002\032\0030\u008a\002H\002J\n\020\u008b\002\032\0030\u00cb\001H\002J\034\020\u008c\002\032\0030\u00cb\0012\007\020\u008d\002\032\0020\0042\007\020\u00e8\001\032\0020\004H\002J<\020\u008e\002\032\0030\u00cb\0012\007\020\u008d\002\032\0020\0042\007\020\u00a9\001\032\0020\0042\013\010\002\020\u00f1\001\032\004\030\0010\0042\013\010\002\020\u008f\002\032\004\030\0010\034H\002\u00a2\006\003\020\u0090\002J\t\020\u0091\002\032\0020\021H\002J\n\020\u0092\002\032\0030\u0093\002H\002J\n\020\u0094\002\032\0030\u00cb\001H\002J\034\020\u0095\002\032\0030\u00cb\0012\007\020\u0096\002\032\0020\0042\007\020\u0097\002\032\0020\004H\002J\n\020\u0098\002\032\0030\u00cb\001H\002J\n\020\u0099\002\032\0030\u00cb\001H\002J\022\020\u009a\002\032\0020\0042\007\020\u009b\002\032\0020\021H\002J\n\020\u009c\002\032\0030\u00cb\001H\002J\t\020\u009d\002\032\0020iH\002J\034\020\u009e\002\032\0030\u00cb\0012\007\020\u00e8\001\032\0020\0042\007\020\u00a9\001\032\0020\004H\002J\026\020\u009f\002\032\0030\u00cb\0012\n\020\u00a0\002\032\005\030\0010\u00a1\002H\024J\n\020\u00a2\002\032\0030\u00cb\001H\024J\024\020\u00a3\002\032\0030\u00cb\0012\010\020\u00a4\002\032\0030\u00a5\002H\002J\n\020\u00a6\002\032\0030\u00cb\001H\026J\024\020\u00a7\002\032\0030\u00cb\0012\010\020\u00a8\002\032\0030\u00a9\002H\002J\024\020\u00aa\002\032\0030\u00cb\0012\010\020\u00ab\002\032\0030\u00ac\002H\024J\n\020\u00ad\002\032\0030\u00cb\001H\024J5\020\u00ae\002\032\0030\u00cb\0012\007\020\u00af\002\032\0020\0342\020\020\u00b0\002\032\013\022\006\010\001\022\0020\0040\u00b1\0022\010\020\u00b2\002\032\0030\u0093\002H\026\u00a2\006\003\020\u00b3\002J\n\020\u00b4\002\032\0030\u00cb\001H\024J\024\020\u00b5\002\032\0030\u00cb\0012\010\020\u00b6\002\032\0030\u00a1\002H\024J\023\020\u00b7\002\032\0030\u00cb\0012\007\020\u00a9\001\032\0020\004H\002J\n\020\u00b8\002\032\0030\u00cb\001H\024J\n\020\u00b9\002\032\0030\u00cb\001H\024J\n\020\u00ba\002\032\0030\u00cb\001H\002J\n\020\u00bb\002\032\0030\u00cb\001H\002J\023\020\u00bc\002\032\0030\u00cb\0012\007\020\u00a9\001\032\0020\004H\002J\n\020\u00bd\002\032\0030\u00cb\001H\002J\n\020\u00be\002\032\0030\u00cb\001H\002J\n\020\u00bf\002\032\0030\u00cb\001H\002J\n\020\u00c0\002\032\0030\u00cb\001H\002J\023\020\u00c1\002\032\0030\u00c2\0022\007\020\u00c3\002\032\0020\004H\002J\n\020\u00c4\002\032\0030\u00cb\001H\002J\034\020\u00c5\002\032\0030\u00cb\0012\007\020\u00c6\002\032\0020\0042\007\020\u00c7\002\032\0020\004H\002J\n\020\u00c8\002\032\0030\u00cb\001H\002J\t\020\u00c9\002\032\0020\004H\002J\022\020\u00ca\002\032\0020\0042\007\020\u00cb\002\032\0020qH\002J\024\020\u00cc\002\032\0020\0042\t\020\u00f1\001\032\004\030\0010\004H\002J\030\020\u00cd\002\032\010\022\004\022\0020,0\0172\007\020\u00ce\002\032\0020tH\002J\022\020\u00cf\002\032\0020\0212\007\020\u00d0\002\032\0020\004H\002J\022\020\u00d1\002\032\0020\0232\007\020\u00e0\001\032\0020\004H\002J\020\020\u00d2\002\032\t\022\005\022\0030\u00d3\0020\017H\002J\n\020\u00d4\002\032\0030\u00cb\001H\002J\023\020\u00d5\002\032\0030\u00cb\0012\007\020\u0096\002\032\0020\004H\002J\n\020\u00d6\002\032\0030\u00d7\002H\002J\021\020\u00d8\002\032\004\030\0010\034H\002\u00a2\006\003\020\u00d9\002J\036\020\u00da\002\032\0030\u00cb\0012\007\020\u00db\002\032\0020\0042\t\010\002\020\u00dc\002\032\0020\023H\002J\n\020\u00dd\002\032\0030\u00cb\001H\002J\023\020\u00de\002\032\0030\u00cb\0012\007\020\u00df\002\032\0020\004H\002J\n\020\u00e0\002\032\0030\u00cb\001H\002J\024\020\u00e1\002\032\0030\u00cb\0012\010\020\u00db\001\032\0030\u00a1\001H\002J\n\020\u00e2\002\032\0030\u00cb\001H\002J\n\020\u00e3\002\032\0030\u00cb\001H\002J\n\020\u00e4\002\032\0030\u00cb\001H\002J\n\020\u00e5\002\032\0030\u00cb\001H\002J\024\020\u00e6\002\032\0030\u00cb\0012\010\020\u00db\001\032\0030\u00a1\001H\002J\024\020\u00e7\002\032\0030\u00cb\0012\010\020\u00e8\002\032\0030\u00e9\002H\002J\n\020\u00ea\002\032\0030\u00cb\001H\002J\025\020\u00eb\002\032\0030\u00cb\0012\t\010\002\020\u00ec\002\032\0020\023H\002J\022\020\u00ed\002\032\0020\0232\007\020\u00e6\001\032\0020\004H\002J\024\020\u00ee\002\032\0030\u00cb\0012\010\020\u00ef\002\032\0030\u00c4\001H\002J\024\020\u00f0\002\032\0020\0042\t\020\u00a0\002\032\004\030\0010EH\002J\t\020\u00f1\002\032\0020\023H\002J\026\020\u00f2\002\032\017\022\004\022\0020\004\022\004\022\0020\0340\u00eb\001H\002J\"\020\u00f3\002\032\033\022\004\022\0020\004\022\020\022\016\022\004\022\0020\004\022\004\022\0020\004070\u00eb\001H\002J\n\020\u00f4\002\032\0030\u00cb\001H\002J\n\020\u00f5\002\032\0030\u00cb\001H\002J%\020\u00f6\002\032\0030\u00cb\0012\007\020\u00d0\001\032\0020,2\007\020\u00d1\001\032\0020\0212\007\020\u00d2\001\032\0020\021H\002J\034\020\u00f7\002\032\0030\u00cb\0012\007\020\u00e6\001\032\0020\0042\007\020\u00d1\001\032\0020\021H\002J\023\020\u00f8\002\032\0030\u00cb\0012\007\020\u00a9\001\032\0020\004H\002J\023\020\u00f9\002\032\0030\u00cb\0012\007\020\u00fa\002\032\0020\023H\002J\014\020\u00fb\002\032\005\030\0010\u00fc\002H\002J\n\020\u00fd\002\032\0030\u00cb\001H\002J\n\020\u00fe\002\032\0030\u00cb\001H\002J7\020\u00ff\002\032\0030\u00cb\0012\007\020\u00d0\001\032\0020,2\007\020\u00d1\001\032\0020\0212\007\020\u00d2\001\032\0020\0212\007\020\u00fa\001\032\0020\0232\007\020\u0080\003\032\0020\023H\002J\n\020\u0081\003\032\0030\u00cb\001H\002J\023\020\u0082\003\032\0030\u00cb\0012\007\020\u0083\003\032\0020PH\002J\n\020\u0084\003\032\0030\u00cb\001H\002J\n\020\u0085\003\032\0030\u00cb\001H\002J\023\020\u0085\003\032\0030\u00cb\0012\007\020\u00a9\001\032\0020\004H\002J\034\020\u0086\003\032\0030\u00cb\0012\007\020\u0087\003\032\0020\0342\007\020\u00e8\001\032\0020\004H\002J\024\020\u0088\003\032\0030\u00cb\0012\010\020\u00a4\002\032\0030\u00a5\002H\002J\n\020\u0089\003\032\0030\u00cb\001H\002J\n\020\u008a\003\032\0030\u00cb\001H\002J \020\u008b\003\032\0030\u00cb\0012\010\020\u008c\003\032\0030\u00aa\0012\n\020\u00a0\002\032\005\030\0010\u00a1\002H\002J\022\020\u008d\003\032\0020\0232\t\020\u008e\003\032\004\030\0010%J\n\020\u008f\003\032\0030\u00cb\001H\002J\n\020\u0090\003\032\0030\u00cb\001H\002J\n\020\u0091\003\032\0030\u00cb\001H\002J\026\020\u0092\003\032\0030\u00cb\0012\n\020\u00a0\002\032\005\030\0010\u00a1\002H\002J\025\020\u0093\003\032\010\022\004\022\0020\0340\017H\000\u00a2\006\003\010\u0094\003J\025\020\u0095\003\032\010\022\004\022\0020\0040\017H\000\u00a2\006\003\010\u0096\003J-\020\u0097\003\032\t\022\005\022\0030\u0098\0030\0172\t\020\u00e6\001\032\004\030\0010\0042\007\020\u0099\003\032\0020\0062\007\020\u009a\003\032\0020\006H\002J\n\020\u009b\003\032\0030\u00cb\001H\002J\n\020\u009c\003\032\0030\u00bb\001H\002J\033\020\u009d\003\032\0020\0042\007\020\u009e\003\032\0020E2\007\020\u009f\003\032\0020\004H\002J\n\020\u00a0\003\032\0030\u00cb\001H\002J\023\020\u00a1\003\032\0030\u00cb\0012\007\020\u00a2\003\032\0020\004H\002J\n\020\u00a3\003\032\0030\u00c0\001H\002J\034\020\u00a4\003\032\0030\u00cb\0012\007\020\u0099\003\032\0020\0062\007\020\u009a\003\032\0020\006H\002J\035\020\u00a5\003\032\0030\u00cb\0012\010\020\u00a4\002\032\0030\u00a5\0022\007\020\u00d0\001\032\0020,H\002J)\020\u00a6\003\032\010\022\004\022\0020,0\0172\r\020\u00a7\003\032\010\022\004\022\0020,0\0172\t\020\u00a0\002\032\004\030\0010EH\002J\037\020\u00a8\003\032\0020\0042\t\020\u00f1\001\032\004\030\0010\0042\t\010\002\020\u00a9\003\032\0020\004H\002J$\020\u00aa\003\032\0020\0232\007\020\u00d0\001\032\0020,2\007\020\u00e6\001\032\0020\0042\007\020\u00ab\003\032\0020\004H\002R\016\020\003\032\0020\004X\u0082D\u00a2\006\002\n\000R\016\020\005\032\0020\006X\u0082D\u00a2\006\002\n\000R\016\020\007\032\0020\006X\u0082D\u00a2\006\002\n\000R\016\020\010\032\0020\006X\u0082D\u00a2\006\002\n\000R\016\020\t\032\0020\006X\u0082D\u00a2\006\002\n\000R\020\020\n\032\004\030\0010\013X\u0082\016\u00a2\006\002\n\000R\020\020\014\032\004\030\0010\rX\u0082\016\u00a2\006\002\n\000R\024\020\016\032\010\022\004\022\0020\0040\017X\u0082\016\u00a2\006\002\n\000R\016\020\020\032\0020\021X\u0082\004\u00a2\006\002\n\000R\016\020\022\032\0020\023X\u0082\016\u00a2\006\002\n\000R\016\020\024\032\0020\021X\u0082\016\u00a2\006\002\n\000R*\020\025\032\036\022\004\022\0020\004\022\004\022\0020\0210\026j\016\022\004\022\0020\004\022\004\022\0020\021`\027X\u0082\004\u00a2\006\002\n\000R\020\020\030\032\004\030\0010\031X\u0082\016\u00a2\006\002\n\000R\016\020\032\032\0020\023X\u0082\016\u00a2\006\002\n\000R\016\020\033\032\0020\034X\u0082\016\u00a2\006\002\n\000R\016\020\035\032\0020\023X\u0082\016\u00a2\006\002\n\000R\022\020\036\032\004\030\0010\023X\u0082\016\u00a2\006\004\n\002\020\037R\016\020 \032\0020\023X\u0082\016\u00a2\006\002\n\000R\020\020!\032\004\030\0010\"X\u0082\016\u00a2\006\002\n\000R\016\020#\032\0020\023X\u0082\016\u00a2\006\002\n\000R\020\020$\032\004\030\0010%X\u0082\016\u00a2\006\002\n\000R\020\020&\032\004\030\0010\004X\u0082\016\u00a2\006\002\n\000R\016\020\'\032\0020\023X\u0082\016\u00a2\006\002\n\000R\016\020(\032\0020\023X\u0082\016\u00a2\006\002\n\000R\024\020)\032\010\022\004\022\0020*0\017X\u0082\016\u00a2\006\002\n\000R\020\020+\032\004\030\0010,X\u0082\016\u00a2\006\002\n\000R\020\020-\032\004\030\0010.X\u0082\016\u00a2\006\002\n\000R\036\0200\032\0020\0212\006\020/\032\0020\021@BX\u0086\016\u00a2\006\010\n\000\032\004\0101\0202R\016\0203\032\0020\034X\u0082\016\u00a2\006\002\n\000R\016\0204\032\0020\023X\u0082\016\u00a2\006\002\n\000R\016\0205\032\0020\034X\u0082\016\u00a2\006\002\n\000R$\0206\032\030\022\024\022\022\022\006\022\004\030\0010\004\022\006\022\004\030\0010\004070\017X\u0082\016\u00a2\006\002\n\000R\020\0208\032\004\030\00109X\u0082\016\u00a2\006\002\n\000R\020\020:\032\0020;X\u0082\004\u00a2\006\004\n\002\020<R\016\020=\032\0020>X\u0082\004\u00a2\006\002\n\000R\016\020?\032\0020\021X\u0082\016\u00a2\006\002\n\000R\016\020@\032\0020\021X\u0082\016\u00a2\006\002\n\000R\022\020A\032\004\030\0010\023X\u0082\016\u00a2\006\004\n\002\020\037R\026\020B\032\n\022\004\022\0020C\030\0010\017X\u0082\016\u00a2\006\002\n\000R\020\020D\032\004\030\0010EX\u0082\016\u00a2\006\002\n\000R\016\020F\032\0020\023X\u0082\016\u00a2\006\002\n\000R\016\020G\032\0020\023X\u0082\016\u00a2\006\002\n\000R\020\020H\032\004\030\0010IX\u0082\016\u00a2\006\002\n\000R\020\020J\032\004\030\0010KX\u0082\016\u00a2\006\002\n\000R\020\020L\032\004\030\0010MX\u0082\016\u00a2\006\002\n\000R\016\020N\032\0020\023X\u0082\016\u00a2\006\002\n\000R\020\020O\032\004\030\0010PX\u0082\016\u00a2\006\002\n\000R\020\020Q\032\004\030\0010RX\u0082\016\u00a2\006\002\n\000R\016\020S\032\0020TX\u0082\004\u00a2\006\002\n\000R\016\020U\032\0020\023X\u0082\016\u00a2\006\002\n\000R\020\020V\032\004\030\0010WX\u0082\016\u00a2\006\002\n\000R\020\020X\032\004\030\0010YX\u0082\016\u00a2\006\002\n\000R\020\020Z\032\004\030\0010[X\u0082\016\u00a2\006\002\n\000R\020\020\\\032\004\030\0010]X\u0082\016\u00a2\006\002\n\000R\020\020^\032\004\030\0010_X\u0082\016\u00a2\006\002\n\000R\020\020`\032\0020aX\u0082\004\u00a2\006\004\n\002\020bR\016\020c\032\0020>X\u0082\004\u00a2\006\002\n\000R\020\020d\032\004\030\0010eX\u0082\016\u00a2\006\002\n\000R\026\020f\032\n\022\004\022\0020g\030\0010\017X\u0082\016\u00a2\006\002\n\000R\020\020h\032\004\030\0010iX\u0082\016\u00a2\006\002\n\000R\016\020j\032\0020TX\u0082\004\u00a2\006\002\n\000R\020\020k\032\004\030\0010lX\u0082\016\u00a2\006\002\n\000R\020\020m\032\004\030\0010\004X\u0082\016\u00a2\006\002\n\000R\024\020n\032\010\022\004\022\0020o0\017X\u0082\016\u00a2\006\002\n\000R\016\020p\032\0020qX\u0082\016\u00a2\006\002\n\000R\020\020r\032\004\030\0010\004X\u0082\016\u00a2\006\002\n\000R\016\020s\032\0020tX\u0082\016\u00a2\006\002\n\000R\020\020u\032\004\030\0010\004X\u0082\016\u00a2\006\002\n\000R\020\020v\032\004\030\0010wX\u0082\016\u00a2\006\002\n\000R\016\020x\032\0020\034X\u0082\016\u00a2\006\002\n\000R\016\020y\032\0020\023X\u0082\016\u00a2\006\002\n\000R\016\020z\032\0020\023X\u0082\016\u00a2\006\002\n\000R\022\020{\032\004\030\0010\034X\u0082\016\u00a2\006\004\n\002\020|R\016\020}\032\0020\034X\u0082\016\u00a2\006\002\n\000R\016\020~\032\0020\021X\u0082\004\u00a2\006\002\n\000R\021\020\u007f\032\005\030\0010\u0080\001X\u0082\016\u00a2\006\002\n\000R\017\020\u0081\001\032\0020>X\u0082\004\u00a2\006\002\n\000R\023\020\u0082\001\032\0030\u0083\001X\u0082\004\u00a2\006\005\n\003\020\u0084\001R\017\020\u0085\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\026\020\u0086\001\032\t\022\004\022\0020\0040\u0087\001X\u0082\016\u00a2\006\002\n\000R\017\020\u0088\001\032\0020\021X\u0082\016\u00a2\006\002\n\000R\017\020\u0089\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\017\020\u008a\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\017\020\u008b\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\022\020\u008c\001\032\005\030\0010\u008d\001X\u0082\016\u00a2\006\002\n\000R\022\020\u008e\001\032\005\030\0010\u008f\001X\u0082\016\u00a2\006\002\n\000R\026\020\u0090\001\032\t\022\004\022\0020\0040\u0091\001X\u0082\016\u00a2\006\002\n\000R\020\020\u0092\001\032\0030\u0093\001X\u0082.\u00a2\006\002\n\000R\017\020\u0094\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\021\020\u0095\001\032\004\030\0010\004X\u0082\016\u00a2\006\002\n\000R\022\020\u0096\001\032\005\030\0010\u0097\001X\u0082\016\u00a2\006\002\n\000R\017\020\u0098\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\021\020\u0099\001\032\004\030\0010\004X\u0082\016\u00a2\006\002\n\000R\021\020\u009a\001\032\004\030\0010\004X\u0082\016\u00a2\006\002\n\000R\021\020\u009b\001\032\004\030\0010\004X\u0082\016\u00a2\006\002\n\000R\017\020\u009c\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\017\020\u009d\001\032\0020>X\u0082\004\u00a2\006\002\n\000R\017\020\u009e\001\032\0020\034X\u0082\016\u00a2\006\002\n\000R\017\020\u009f\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\022\020\u00a0\001\032\005\030\0010\u00a1\001X\u0082\016\u00a2\006\002\n\000R\017\020\u00a2\001\032\0020\021X\u0082\016\u00a2\006\002\n\000R\017\020\u00a3\001\032\0020\021X\u0082\016\u00a2\006\002\n\000R\017\020\u00a4\001\032\0020\021X\u0082\016\u00a2\006\002\n\000R\017\020\u00a5\001\032\0020\021X\u0082\016\u00a2\006\002\n\000R\017\020\u00a6\001\032\0020\021X\u0082\016\u00a2\006\002\n\000R\017\020\u00a7\001\032\0020\004X\u0082\016\u00a2\006\002\n\000R\017\020\u00a8\001\032\0020\004X\u0082\016\u00a2\006\002\n\000R\022\020\u00a9\001\032\005\030\0010\u00aa\001X\u0082\016\u00a2\006\002\n\000R\022\020\u00ab\001\032\005\030\0010\u00ac\001X\u0082\016\u00a2\006\002\n\000R\017\020\u00ad\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\017\020\u00ae\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\017\020\u00af\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R7\020\u00b0\001\032*\022\r\022\013 \u00b2\001*\004\030\0010\0340\034 \u00b2\001*\023\022\r\022\013 \u00b2\001*\004\030\0010\0340\034\030\0010\0170\u00b1\001X\u0082\004\u00a2\006\002\n\000R\017\020\u00b3\001\032\0020\004X\u0082\016\u00a2\006\002\n\000R7\020\u00b4\001\032*\022\r\022\013 \u00b2\001*\004\030\0010\0040\004 \u00b2\001*\023\022\r\022\013 \u00b2\001*\004\030\0010\0040\004\030\0010\0170\u00b1\001X\u0082\004\u00a2\006\002\n\000R\025\020\u00b5\001\032\010\022\004\022\0020,0\017X\u0082\016\u00a2\006\002\n\000R\017\020\u00b6\001\032\0020\021X\u0082\016\u00a2\006\002\n\000R\017\020\u00b7\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\023\020\u00b8\001\032\004\030\0010\034X\u0082\016\u00a2\006\004\n\002\020|R\023\020\u00b9\001\032\004\030\0010\034X\u0082\016\u00a2\006\004\n\002\020|R\022\020\u00ba\001\032\005\030\0010\u00bb\001X\u0082\016\u00a2\006\002\n\000R\022\020\u00bc\001\032\005\030\0010\u00bd\001X\u0082\016\u00a2\006\002\n\000R\017\020\u00be\001\032\0020\023X\u0082\016\u00a2\006\002\n\000R\022\020\u00bf\001\032\005\030\0010\u00c0\001X\u0082\016\u00a2\006\002\n\000R\022\020\u00c1\001\032\005\030\0010\u00c2\001X\u0082\016\u00a2\006\002\n\000R\022\020\u00c3\001\032\005\030\0010\u00c4\001X\u0082\016\u00a2\006\002\n\000R\022\020\u00c5\001\032\005\030\0010\u00c6\001X\u0082\016\u00a2\006\002\n\000R\032\020\u00c7\001\032\r \u00b2\001*\005\030\0010\u00c8\0010\u00c8\001X\u0082\004\u00a2\006\002\n\000\u00a8\006\u00af\003"}, d2 = {"Ldev/togo/rider/offlinemap/MainActivity;", "Landroidx/activity/ComponentActivity;", "()V", "DATA_TAG", "", "MAP_REGION_LAT_MAX", "", "MAP_REGION_LAT_MIN", "MAP_REGION_LNG_MAX", "MAP_REGION_LNG_MIN", "about", "Ldev/togo/rider/offlinemap/AboutPage;", "account", "Ldev/togo/rider/offlinemap/AccountPage;", "activeOrderIds", "", "activityStartMs", "", "adminWorkNow", "", "archiveMs", "arrivalCandidates", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "assignmentsPage", "Ldev/togo/rider/offlinemap/AssignmentsPage;", "authExpiredShown", "backPresses", "", "canOperate", "canOperateNow", "Ljava/lang/Boolean;", "canStartNow", "card", "Ldev/togo/rider/offlinemap/UpdateCardView;", "coverageInside", "currentDestination", "Ldev/togo/rider/offlinemap/nav/NavDestination;", "currentOrderId", "defaultCameraApplied", "defaultCameraReapplied", "deliveryLog", "Ldev/togo/rider/offlinemap/Movements$Entry;", "demoOrderRow", "Ldev/togo/rider/offlinemap/OrdersPage$Order;", "dest", "Ldev/togo/rider/offlinemap/DestinationSheet;", "<set-?>", "firstFullFrameNs", "getFirstFullFrameNs", "()J", "followLogs", "followRider", "followSkips", "heldReturns", "Lkotlin/Pair;", "home", "Ldev/togo/rider/offlinemap/HomeOverlay;", "jwtTick", "dev/togo/rider/offlinemap/MainActivity$jwtTick$1", "Ldev/togo/rider/offlinemap/MainActivity$jwtTick$1;", "jwtTicker", "Landroid/os/Handler;", "lastBackPress", "lastMapProgressMs", "lastNear", "lastRouteGeometry", "Ldev/togo/rider/offlinemap/routing/LatLng;", "lastState", "Lorg/json/JSONObject;", "legsBusy", "legsPending", "location", "Ldev/togo/rider/offlinemap/LocationSource;", "locationDot", "Ldev/togo/rider/offlinemap/LocationDot;", "loginPage", "Ldev/togo/rider/offlinemap/LoginPage;", "mapDownloading", "mapInstaller", "Ldev/togo/rider/offlinemap/MapInstaller;", "mapRef", "Lorg/maplibre/android/maps/MapLibreMap;", "mapRefreshed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mapStarted", "markers", "Ldev/togo/rider/offlinemap/MapMarkers;", "menu", "Ldev/togo/rider/offlinemap/MenuDrawer;", "navOverlay", "Ldev/togo/rider/offlinemap/nav/NavOverlay;", "navRunner", "Ldev/togo/rider/offlinemap/nav/NavRunner;", "navSession", "Ldev/togo/rider/offlinemap/nav/NavSession;", "navTick", "dev/togo/rider/offlinemap/MainActivity$navTick$1", "Ldev/togo/rider/offlinemap/MainActivity$navTick$1;", "navTicker", "newOrderAlert", "Ldev/togo/rider/offlinemap/NewOrderAlert;", "notificationItems", "Ldev/togo/rider/offlinemap/NotificationCenter$Item;", "notificationPanelView", "Ldev/togo/rider/offlinemap/NotificationPanel;", "notificationsLoadedOnce", "notificationsPage", "Ldev/togo/rider/offlinemap/NotificationsPage;", "openShiftId", "ordersAdmin", "Ldev/togo/rider/offlinemap/OrdersPage$AdminAssignment;", "ordersDate", "Ljava/util/Calendar;", "ordersError", "ordersFilter", "Ldev/togo/rider/offlinemap/OrdersPage$Filter;", "ordersLoadedFrom", "ordersPage", "Ldev/togo/rider/offlinemap/OrdersPage;", "ordersPageIndex", "ordersReading", "ordersRetried", "performanceRating", "Ljava/lang/Integer;", "plannedOrdersCount", "processStartMs", "profile", "Ldev/togo/rider/offlinemap/ProfilePage;", "readPoll", "readPollTick", "dev/togo/rider/offlinemap/MainActivity$readPollTick$1", "Ldev/togo/rider/offlinemap/MainActivity$readPollTick$1;", "refreshAsked", "refreshBefore", "", "rendererMs", "rendererReady", "reroutePending", "resumed", "returnPrompt", "Ldev/togo/rider/offlinemap/ReturnPointPrompt;", "rewardDialog", "Ldev/togo/rider/offlinemap/RewardDialog;", "rewardShownIds", "", "root", "Landroid/widget/FrameLayout;", "routeHold", "routeHoldStatus", "routePlan", "Ldev/togo/rider/offlinemap/RouteLegs$Plan;", "routePlanHasOrigin", "routePlanSig", "routeWaitReason", "routeWaitUntil", "scopeDeniedShown", "scopeRetry", "scopeRetryCount", "scopeRetryPending", "settings", "Ldev/togo/rider/offlinemap/SettingsPage;", "shiftCardCheckedAtMillis", "shiftCardEndMillis", "shiftCardServerNowMillis", "shiftCardStartMillis", "shiftStartsAtMillis", "signingCert", "signingHistory", "source", "Ldev/togo/rider/offlinemap/BundledMapSource;", "splash", "Ldev/togo/rider/offlinemap/StartupSplashView;", "startInFlight", "started", "startupFailed", "startupHistory", "", "kotlin.jvm.PlatformType", "startupInfo", "startupTimeline", "stopOrders", "styleMs", "styleReady", "successMonth", "successTotal", "support", "Ldev/togo/rider/offlinemap/SupportPage;", "supportSheet", "Ldev/togo/rider/offlinemap/SupportSheet;", "tourAsked", "tourView", "Ldev/togo/rider/offlinemap/Tour;", "updates", "Ldev/togo/rider/offlinemap/UpdateController;", "view", "Lorg/maplibre/android/maps/MapView;", "wallet", "Ldev/togo/rider/offlinemap/WalletPage;", "worker", "Ljava/util/concurrent/ExecutorService;", "aboutPage", "applyDefaultCamera", "", "map", "when_", "applyMapCreditMargins", "askCashThenSend", "order", "version", "due", "askConfirm", "title", "message", "okLabel", "onYes", "Lkotlin/Function0;", "askReturnPoint", "attemptLogin", "page", "identifier", "password", "bottomInset", "clockText", "iso", "closeOtherPopovers", "keep", "confirmDelivery", "confirmWarehouseReceive", "decide", "orderId", "decision", "reason", "postponeOn", "deliveryCounts", "", "destSheet", "drawPill", "drawer", "dueText", "emptyReason", "code", "endShift", "exactAlarmAllowed", "existingInstallReason", "failStartup", "error", "", "goHomeForTour", "holdKindSend", "pickup", "injectDemoOrder", "installBackStack", "installedBuild", "()Ljava/lang/Long;", "isOutsideDeliverySquare", "isReplayConflict", "layoutFlags", "legsSignature", "ordered", "loadAccount", "loadNotifications", "loadOrders", "loadSupportState", "loadWallet", "period", "Ldev/togo/rider/offlinemap/WalletPage$Period;", "locate", "logPageEmpty", "name", "logPageOpen", "rows", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "mapKeptBytes", "mapRegionPadding", "", "markAllNotificationsRead", "markNotification", "id", "event", "maybeShowReward", "maybeTour", "money", "minor", "navToRet", "notificationPanel", "onAuthExpired", "onCreate", "state", "Landroid/os/Bundle;", "onDestroy", "onLocationFix", "fix", "Ldev/togo/rider/offlinemap/LocationSource$Fix;", "onLowMemory", "onMapLongPress", "point", "Lorg/maplibre/android/geometry/LatLng;", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "onRequestPermissionsResult", "requestCode", "permissions", "", "grantResults", "(I[Ljava/lang/String;[I)V", "onResume", "onSaveInstanceState", "out", "onScopeDenied", "onStart", "onStop", "openAccount", "openAssignments", "openLoginDoor", "openNotifications", "openOrders", "openProfile", "openSettings", "openShift", "Ldev/togo/rider/offlinemap/MainActivity$ShiftStart;", "jwt", "openSupport", "openSystemScreen", "action", "tag", "openWallet", "ordersDayKey", "ordersDayKeyOf", "day", "ordersReason", "pageOrders", "filter", "parseWhen", "value", "pastNotBefore", "peekRows", "Ldev/togo/rider/offlinemap/OrdersPeek$Row;", "performSignOut", "pickStopFromPeek", "profileData", "Ldev/togo/rider/offlinemap/ProfileData;", "ratingPercent", "()Ljava/lang/Integer;", "readStateOnce", "token", "retry", "rebuildRouteLegs", "recordSigningCert", "cert", "recordStartupNumbers", "refreshAlarmPermissions", "refreshMapMarkers", "refreshOpenPeek", "renderMapSheet", "renderOrdersNow", "renderPlaces", "renderStops", "style", "Lorg/maplibre/android/maps/Style;", "requestLocationPermission", "requestNotificationPermissionIfNeeded", "force", "requireFreshFix", "revealMap", "mapView", "rootKeys", "routeLockGap", "routeNumbers", "routeTravel", "scheduleScopeRetry", "seedDemoOrderOnStart", "sendDelivery", "sendWarehouseReceive", "sessionGone", "setHomeVisible", "visible", "shiftCounts", "Ldev/togo/rider/offlinemap/ShiftCounts;", "showAttribution", "showHeldReturns", "showInvoice", "exchange", "showLoginIfNeeded", "showMapPending", "installer", "showScopeDenied", "signOut", "stage", "percent", "stampArrival", "startDemoNavigation", "startJwtTicker", "startMap", "prepared", "startNavigationTo", "destination", "startReadPoll", "startTour", "startTourAuto", "startWhenReady", "startupStages", "startupStages$app_release", "startupTimings", "startupTimings$app_release", "stationsFor", "Ldev/togo/rider/offlinemap/nav/NavStation;", "lat", "lng", "stopReadPoll", "supportPage", "text", "o", "key", "toggleOrdersPeek", "touchSession", "why", "tour", "updateCoverageLine", "updateNearButton", "visitOrder", "orders", "walletReason", "what", "withinDeliverySquare", "whenLabel", "Companion", "RiderAttribution", "ShiftStart", "app_release"})
public final class MainActivity extends androidx.activity.ComponentActivity {


    public static final dev.togo.rider.offlinemap.MainActivity$Companion Companion = new dev.togo.rider.offlinemap.MainActivity$Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    protected static final double FOLLOW_ZOOM = 15.5;
    protected static final double LOCATE_ZOOM = 15.5;
    protected static final int LOCATION_REQUEST = 0x1005;
    protected static final long MAP_DOWNLOAD_STALL_MS = 0x4e20L;
    protected static final int NAV_Z = 0x3;
    protected static final int NOTIF_REQUEST = 0x1006;
    protected static final int SCOPE_RETRY_LIMIT = 0x5;
    protected static final long STARTUP_TIMEOUT_MS = 0x1770L;
    public static final java.lang.String TAG = "RiderOfflineMap";
    protected static final long WATCHDOG_MS = 0x7d0L;
    public static dev.togo.rider.offlinemap.OrdersPage.Order currentOrder;
    protected final java.lang.String DATA_TAG;
    protected final double MAP_REGION_LAT_MAX;
    protected final double MAP_REGION_LAT_MIN;
    protected final double MAP_REGION_LNG_MAX;
    protected final double MAP_REGION_LNG_MIN;
    protected dev.togo.rider.offlinemap.AboutPage about;
    protected dev.togo.rider.offlinemap.AccountPage account;
    protected java.util.List<java.lang.String> activeOrderIds;
    protected final long activityStartMs;
    protected boolean adminWorkNow;
    protected long archiveMs;
    protected final java.util.HashMap<java.lang.String, java.lang.Long> arrivalCandidates;
    protected dev.togo.rider.offlinemap.AssignmentsPage assignmentsPage;
    protected boolean authExpiredShown;
    protected int backPresses;
    protected boolean canOperate;
    protected java.lang.Boolean canOperateNow;
    protected boolean canStartNow;
    protected dev.togo.rider.offlinemap.UpdateCardView card;
    protected boolean coverageInside;
    protected dev.togo.rider.offlinemap.nav.NavDestination currentDestination;
    protected java.lang.String currentOrderId;
    protected boolean defaultCameraApplied;
    protected boolean defaultCameraReapplied;
    protected java.util.List<dev.togo.rider.offlinemap.Movements.Entry> deliveryLog;
    protected dev.togo.rider.offlinemap.OrdersPage.Order demoOrderRow;
    protected dev.togo.rider.offlinemap.DestinationSheet dest;
    protected volatile long firstFullFrameNs;
    protected int followLogs;
    protected volatile boolean followRider;
    protected int followSkips;
    protected java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> heldReturns;
    protected dev.togo.rider.offlinemap.HomeOverlay home;
    protected final dev.togo.rider.offlinemap.MainActivity$jwtTick$1 jwtTick;
    protected final android.os.Handler jwtTicker;
    protected long lastBackPress;
    protected volatile long lastMapProgressMs;
    protected java.lang.Boolean lastNear;
    protected java.util.List<dev.togo.rider.offlinemap.routing.LatLng> lastRouteGeometry;
    protected org.json.JSONObject lastState;
    protected boolean legsBusy;
    protected boolean legsPending;
    public dev.togo.rider.offlinemap.LocationSource location;
    protected dev.togo.rider.offlinemap.LocationDot locationDot;
    protected dev.togo.rider.offlinemap.LoginPage loginPage;
    protected volatile boolean mapDownloading;
    protected dev.togo.rider.offlinemap.MapInstaller mapInstaller;
    protected org.maplibre.android.maps.MapLibreMap mapRef;
    protected final java.util.concurrent.atomic.AtomicBoolean mapRefreshed;
    protected boolean mapStarted;
    protected dev.togo.rider.offlinemap.MapMarkers markers;
    protected dev.togo.rider.offlinemap.MenuDrawer menu;
    protected dev.togo.rider.offlinemap.nav.NavOverlay navOverlay;
    protected dev.togo.rider.offlinemap.nav.NavRunner navRunner;
    protected dev.togo.rider.offlinemap.nav.NavSession navSession;
    protected final dev.togo.rider.offlinemap.MainActivity$navTick$1 navTick;
    protected final android.os.Handler navTicker;
    protected dev.togo.rider.offlinemap.NewOrderAlert newOrderAlert;
    protected java.util.List<dev.togo.rider.offlinemap.NotificationCenter.Item> notificationItems;
    protected dev.togo.rider.offlinemap.NotificationPanel notificationPanelView;
    protected final java.util.concurrent.atomic.AtomicBoolean notificationsLoadedOnce;
    protected dev.togo.rider.offlinemap.NotificationsPage notificationsPage;
    protected java.lang.String openShiftId;
    protected java.util.List<dev.togo.rider.offlinemap.OrdersPage.AdminAssignment> ordersAdmin;
    protected java.util.Calendar ordersDate;
    protected java.lang.String ordersError;
    protected dev.togo.rider.offlinemap.OrdersPage.Filter ordersFilter;
    protected java.lang.String ordersLoadedFrom;
    protected dev.togo.rider.offlinemap.OrdersPage ordersPage;
    protected int ordersPageIndex;
    protected boolean ordersReading;
    protected boolean ordersRetried;
    protected long outsideCloseAt;
    protected java.lang.String outsideCloseWhich;
    protected java.lang.Integer performanceRating;
    protected int plannedOrdersCount;
    protected final long processStartMs;
    protected dev.togo.rider.offlinemap.ProfilePage profile;
    protected dev.togo.rider.offlinemap.RatingPage rating;
    public org.json.JSONObject ratingJson;
    protected java.lang.String ratingRecord;
    protected java.lang.String ratingScore;
    protected java.lang.String ratingShift;
    protected java.lang.String ratingWork;
    protected final android.os.Handler readPoll;
    protected final dev.togo.rider.offlinemap.MainActivity$readPollTick$1 readPollTick;
    protected boolean refreshAsked;
    protected java.util.Set<java.lang.String> refreshBefore;
    protected long rendererMs;
    protected boolean rendererReady;
    protected boolean reroutePending;
    protected boolean resumed;
    protected dev.togo.rider.offlinemap.ReturnPointPrompt returnPrompt;
    protected dev.togo.rider.offlinemap.RewardDialog rewardDialog;
    protected java.util.Set<java.lang.String> rewardShownIds;
    protected android.widget.FrameLayout root;
    protected boolean routeHold;
    protected java.lang.String routeHoldStatus;
    protected long routeOriginRetryAt;
    protected dev.togo.rider.offlinemap.RouteLegs.Plan routePlan;
    protected boolean routePlanHasOrigin;
    protected java.lang.String routePlanSig;
    protected java.lang.String routeWaitReason;
    protected java.lang.String routeWaitUntil;
    protected boolean scopeDeniedShown;
    protected final android.os.Handler scopeRetry;
    protected int scopeRetryCount;
    protected boolean scopeRetryPending;
    protected dev.togo.rider.offlinemap.SettingsPage settings;
    protected long shiftCardCheckedAtMillis;
    protected long shiftCardEndMillis;
    protected long shiftCardServerNowMillis;
    protected long shiftCardStartMillis;
    protected long shiftStartsAtMillis;
    protected java.lang.String signingCert;
    protected java.lang.String signingHistory;
    protected dev.togo.rider.offlinemap.BundledMapSource source;
    protected dev.togo.rider.offlinemap.StartupSplashView splash;
    protected volatile boolean startInFlight;
    protected boolean started;
    protected boolean startupFailed;
    protected final java.util.List<java.lang.Integer> startupHistory;
    protected java.lang.String startupInfo;
    protected final java.util.List<java.lang.String> startupTimeline;
    protected java.util.List<dev.togo.rider.offlinemap.OrdersPage.Order> stopOrders;
    protected long styleMs;
    protected boolean styleReady;
    protected java.lang.Integer successMonth;
    protected java.lang.Integer successTotal;
    protected dev.togo.rider.offlinemap.SupportPage support;
    protected dev.togo.rider.offlinemap.SupportSheet supportSheet;
    protected boolean tourAsked;
    protected dev.togo.rider.offlinemap.Tour tourView;
    protected dev.togo.rider.offlinemap.UpdateController updates;
    protected org.maplibre.android.maps.MapView view;
    protected dev.togo.rider.offlinemap.WalletPage wallet;
    protected final java.util.concurrent.ExecutorService worker;

    public MainActivity() {
        super();
        this.navTicker = new android.os.Handler(android.os.Looper.getMainLooper());
        this.navTick = new dev.togo.rider.offlinemap.MainActivity$navTick$1(
                (dev.togo.rider.offlinemap.MainActivity) this);
        this.startupInfo = "";
        this.deliveryLog = kotlin.collections.CollectionsKt.emptyList();
        this.ordersDate = java.util.Calendar.getInstance();
        this.ordersDate.set(11, 12);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(
                this.ordersDate, "apply(...)");
        this.ordersFilter = dev.togo.rider.offlinemap.OrdersPage.Filter.ACTIVE;
        this.signingCert = "unknown";
        this.signingHistory = "";
        this.followRider = true;
        this.mapRefreshed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.startupHistory = java.util.Collections.synchronizedList(
                new java.util.ArrayList<Integer>());
        this.startupTimeline = java.util.Collections.synchronizedList(
                new java.util.ArrayList<String>());
        this.processStartMs = android.os.Process.getStartElapsedRealtime();
        this.activityStartMs = android.os.SystemClock.elapsedRealtime();
        this.worker = java.util.concurrent.Executors.newSingleThreadExecutor(
                new dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda2());
        this.jwtTicker = new android.os.Handler(android.os.Looper.getMainLooper());
        this.jwtTick = new dev.togo.rider.offlinemap.MainActivity$jwtTick$1(
                (dev.togo.rider.offlinemap.MainActivity) this);
        this.DATA_TAG = "rider-data";
        java.util.Set<String> rewardShownIdsInit = java.util.Collections.synchronizedSet(
                new java.util.LinkedHashSet<String>());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(
                rewardShownIdsInit, "synchronizedSet(...)");
        this.rewardShownIds = rewardShownIdsInit;
        this.ordersAdmin = kotlin.collections.CollectionsKt.emptyList();
        this.heldReturns = kotlin.collections.CollectionsKt.emptyList();
        this.stopOrders = kotlin.collections.CollectionsKt.emptyList();
        this.readPoll = new android.os.Handler(android.os.Looper.getMainLooper());
        this.readPollTick = new dev.togo.rider.offlinemap.MainActivity$readPollTick$1(
                (dev.togo.rider.offlinemap.MainActivity) this);
        this.refreshBefore = kotlin.collections.SetsKt.emptySet();
        this.scopeRetry = new android.os.Handler(android.os.Looper.getMainLooper());
        this.MAP_REGION_LNG_MIN = 30.855;
        this.MAP_REGION_LAT_MIN = 29.905;
        this.MAP_REGION_LNG_MAX = 31.045;
        this.MAP_REGION_LAT_MAX = 30.095;
        this.activeOrderIds = kotlin.collections.CollectionsKt.emptyList();
        this.notificationsLoadedOnce =
                new java.util.concurrent.atomic.AtomicBoolean(false);
        this.arrivalCandidates = new java.util.HashMap<String, Long>();
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void $r8$lambda$0QXyqrkntYO_SOtSlve6EMkcBKo(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.SupportPage a1) {
        loadSupportState$lambda$44(a0, a1);
        return;
    }
    public static void $r8$lambda$17TgZfALEt7bX_bnzNHNPONedmw(dev.togo.rider.offlinemap.AccountPage a0, dev.togo.rider.offlinemap.MainActivity a1, dev.togo.rider.offlinemap.DataApiClient.Outcome a2) {
        loadAccount$lambda$79$lambda$76(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$1aKjTN0rlG3oJVJepZbAULVxWTM(dev.togo.rider.offlinemap.MainActivity a0) {
        onCreate$lambda$14$lambda$11(a0);
        return;
    }
    public static void $r8$lambda$3g_DiuE3ZWP1dudaSEv6W6dxbcs(dev.togo.rider.offlinemap.OrdersPage.Order a0, android.content.DialogInterface a1, int a2) {
        askCashThenSend$lambda$113(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$43GwUxvwLGtJ5U2hyUlu6T91A5w(dev.togo.rider.offlinemap.MainActivity a0, android.os.Bundle a1) {
        onCreate$lambda$15(a0, a1);
        return;
    }
    public static void $r8$lambda$83ZoKJmkxomVXdWrSUX4GTyh3YY(dev.togo.rider.offlinemap.MainActivity a0) {
        loadNotifications$lambda$130(a0);
        return;
    }
    public static void $r8$lambda$8bGe7pREFx2mzrl2aBJQt7rsga4(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.DataApiClient.Outcome a1, dev.togo.rider.offlinemap.OrdersPage.Order a2) {
        sendDelivery$lambda$116$lambda$115(a0, a1, a2);
        return;
    }
    public static java.lang.Thread $r8$lambda$AVbP_zQ9FERvjCiEIeJuuhUJdds(java.lang.Runnable a0) {
        java.lang.Thread p0 = worker$lambda$6(a0);
        return p0;
    }
    public static void $r8$lambda$BxMvZq_oxs9YrlgqPoTxbuKw77M(dev.togo.rider.offlinemap.MainActivity a0) {
        loadOrders$lambda$234(a0);
        return;
    }
    public static void $r8$lambda$DHoLLjnuDDPXzgiaVBMSyyWUNFE(dev.togo.rider.offlinemap.NotificationCenter.Answer a0, dev.togo.rider.offlinemap.MainActivity a1) {
        loadNotifications$lambda$130$lambda$129(a0, a1);
        return;
    }
    public static void $r8$lambda$Dm5itYe_d2TTOGwux57WIa75bLc(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, dev.togo.rider.offlinemap.LoginPage a3) {
        attemptLogin$lambda$62(a0, a1, a2, a3);
        return;
    }
    public static void $r8$lambda$ElkZ9SGeJ9GSvfdjn6dYiFPIt54(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, java.lang.String a2, java.lang.String a3, android.content.DialogInterface a4, int a5) {
        pickStopFromPeek$lambda$171(a0, a1, a2, a3, a4, a5);
        return;
    }
    public static void $r8$lambda$HKQIOiwJaFVG1KTmYqgv0pb1MG0(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.BundledMapSource a1, dev.togo.rider.offlinemap.HomeOverlay a2, dev.togo.rider.offlinemap.LocationDot a3, org.maplibre.android.maps.MapLibreMap a4) {
        startMap$lambda$40(a0, a1, a2, a3, a4);
        return;
    }
    public static void $r8$lambda$HjoWDAW5aAIoPawYimruTLkhTBI(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.AccountPage a1) {
        loadAccount$lambda$79(a0, a1);
        return;
    }
    public static void $r8$lambda$IL5dC1v30GtQpWJYHHu10lzmWHo(dev.togo.rider.offlinemap.MainActivity a0) {
        sendDelivery$lambda$116$lambda$114(a0);
        return;
    }
    public static void $r8$lambda$JM1GvtSwjkOJftTk0eoH1V3Rcsc(dev.togo.rider.offlinemap.OrdersPage.Order a0, dev.togo.rider.offlinemap.MainActivity a1, long a2, long a3, android.content.DialogInterface a4, int a5) {
        askCashThenSend$lambda$112(a0, a1, a2, a3, a4, a5);
        return;
    }
    public static void $r8$lambda$KfLMIMf1EquJeOuYswIhH636OfY(dev.togo.rider.offlinemap.MapInstaller a0, dev.togo.rider.offlinemap.MainActivity a1, dev.togo.rider.offlinemap.MapPendingView a2) {
        showMapPending$start$lambda$17(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$MfGqupt7Shx8zYgEAUe69sxeSRY(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2) {
        endShift$lambda$90(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$NSmmE5lgD45QcrUp9tnQO9oKw6o(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.WalletPage.Period a1, dev.togo.rider.offlinemap.WalletPage a2) {
        loadWallet$lambda$84(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$PpuD_f8u3LIRbof0Vs2gb17Kxn0(dev.togo.rider.offlinemap.MainActivity a0) {
        loadOrders$lambda$234$lambda$233$lambda$199(a0);
        return;
    }
    public static void $r8$lambda$QUQK41VMGAZqWh47QWC2eLuFsHo(kotlin.jvm.functions.Function0 a0, android.content.DialogInterface a1, int a2) {
        askConfirm$lambda$96(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$RypRI4VjRrRTqnmHYqcC535UWTI(dev.togo.rider.offlinemap.AccountPage a0) {
        loadAccount$lambda$79$lambda$75(a0);
        return;
    }
    public static void $r8$lambda$SNqHea8gVvVDGDqCxhqtn2Gt1HA(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        startMap$lambda$20(a0, a1);
        return;
    }
    public static void $r8$lambda$SpUauzFnNPWXfnvXZU2izBL1gdk(java.lang.String a0, android.content.DialogInterface a1, int a2) {
        showInvoice$lambda$108(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$TgUPBTh8IWocaOb6tnbmh3PF33c(dev.togo.rider.offlinemap.OrdersPage.Order a0, android.content.DialogInterface a1, int a2) {
        confirmWarehouseReceive$lambda$86(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$UNwD6dpAKTucWNM17xW8SKdbkHI(dev.togo.rider.offlinemap.MainActivity a0) {
        scheduleScopeRetry$lambda$251(a0);
        return;
    }
    public static void $r8$lambda$VJBlyR00mmxpTMacLF_4bXQ1SGQ(dev.togo.rider.offlinemap.MainActivity a0) {
        readStateOnce$lambda$73$lambda$71(a0);
        return;
    }
    public static void $r8$lambda$VoncmR7wdRuXtDjViQbE8scGiuo(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        readStateOnce$lambda$73$lambda$69(a0, a1);
        return;
    }
    public static void $r8$lambda$WlNdhtEfX5Hj7ngLjuwP_EdXghw(dev.togo.rider.offlinemap.AuthClient.Result a0, dev.togo.rider.offlinemap.MainActivity a1, dev.togo.rider.offlinemap.LoginPage a2, java.lang.String a3) {
        attemptLogin$lambda$62$lambda$61(a0, a1, a2, a3);
        return;
    }
    public static void $r8$lambda$Yc9hxhFAdWV2eARLZLl3GsLu7vU(dev.togo.rider.offlinemap.MainActivity a0, java.lang.Throwable a1) {
        onCreate$lambda$14$lambda$13(a0, a1);
        return;
    }
    public static void $r8$lambda$_qmkU3uADH3EGF8dv17XuKxiUcQ(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.BundledMapSource a1, android.os.Bundle a2) {
        onCreate$lambda$14$lambda$12(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$bryXfxAauST1NcU2TERVzy6vhB0(dev.togo.rider.offlinemap.MainActivity a0, java.util.ArrayList a1, java.lang.String a2) {
        rebuildRouteLegs$lambda$145(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$cED27nHl3ifajFivCTCO4VEZJsY(dev.togo.rider.offlinemap.MainActivity a0) {
        maybeTour$lambda$51(a0);
        return;
    }
    public static void $r8$lambda$cqKafyA4aJQ4VjH9gC417rZiYu0(dev.togo.rider.offlinemap.MainActivity a0) {
        startMap$lambda$40$lambda$39$lambda$36(a0);
        return;
    }
    public static void $r8$lambda$grS5a3jOAPdB5Qd9oDKKn3MOggA(dev.togo.rider.offlinemap.MainActivity a0, int a1) {
        startMap$lambda$40$lambda$31(a0, a1);
        return;
    }
    public static void $r8$lambda$hEhLtbfaZLmmViwoepgrIPaqu04(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, java.lang.String a4, java.lang.String a5) {
        decide$lambda$46(a0, a1, a2, a3, a4, a5);
        return;
    }
    public static void $r8$lambda$ixfCuZAw3eI2G1_nPBVe7f0rqOg(dev.togo.rider.offlinemap.MainActivity a0) {
        startMap$lambda$40$lambda$33(a0);
        return;
    }
    public static void $r8$lambda$jF9ph7KBSrxSPoyvhstp7McfL34(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.geometry.LatLng a1, android.content.DialogInterface a2, int a3) {
        onMapLongPress$lambda$269(a0, a1, a2, a3);
        return;
    }
    public static void $r8$lambda$lTRT18hzLVaZq7WOC0m14RrdKtc(java.lang.String a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, boolean a2, boolean a3, dev.togo.rider.offlinemap.MainActivity a4, long a5, long a6, android.content.DialogInterface a7, int a8) {
        showInvoice$lambda$107(a0, a1, a2, a3, a4, a5, a6, a7, a8);
        return;
    }
    public static void $r8$lambda$nZpo4p_pMbke_9ap5c_8eup_hKg(dev.togo.rider.offlinemap.WalletPage a0, dev.togo.rider.offlinemap.WalletPage.Period a1) {
        loadWallet$lambda$84$lambda$81(a0, a1);
        return;
    }
    public static void $r8$lambda$nra2KVp243Dd7uR3A6UxN79dS34(dev.togo.rider.offlinemap.DataApiClient.Outcome a0, dev.togo.rider.offlinemap.MainActivity a1, java.lang.String a2) {
        endShift$lambda$90$lambda$89(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$o9GRfnYo0Z4RK6MeZXncvnl_f2A(dev.togo.rider.offlinemap.MainActivity a0) {
        loadNotifications$lambda$130$lambda$127(a0);
        return;
    }
    public static void $r8$lambda$peVVk5rmJmF13jmA8CPtIyDjMxE(dev.togo.rider.offlinemap.DataApiClient.Outcome a0, dev.togo.rider.offlinemap.SupportPage a1) {
        loadSupportState$lambda$44$lambda$43(a0, a1);
        return;
    }
    public static void $r8$lambda$pj5OAkT2phmseGI4k0JEro2lZv8(android.content.DialogInterface a0, int a1) {
        showHeldReturns$lambda$182(a0, a1);
        return;
    }
    public static void $r8$lambda$pqznjXaXyg8IJdTykAT6aXj8UOk(dev.togo.rider.offlinemap.MainActivity a0) {
        readStateOnce$lambda$73$lambda$72(a0);
        return;
    }
    public static void $r8$lambda$qEYSbxBYZB6xi88eh1FCDLMZAaA(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2) {
        markNotification$lambda$133(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$qEts0j6vaLAKE07R2SlsMTj_Hnc(dev.togo.rider.offlinemap.MainActivity a0, android.content.DialogInterface a1, int a2) {
        askConfirm$lambda$97(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$qe5lJZj9QE08xo6nrKavMPYzOs0(dev.togo.rider.offlinemap.MainActivity a0) {
        readStateOnce$lambda$73$lambda$70(a0);
        return;
    }
    public static void $r8$lambda$qth1B2BbwG9N_Cbt5y4Zj_0meHI(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, dev.togo.rider.offlinemap.RouteLegs.Plan a2) {
        rebuildRouteLegs$lambda$145$lambda$144(a0, a1, a2);
        return;
    }
    public static void $r8$lambda$r69EbZpDg7zS1cjhFSkHCp9CB4s(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, long a2, java.lang.String a3) {
        sendWarehouseReceive$lambda$88(a0, a1, a2, a3);
        return;
    }
    public static void $r8$lambda$raZWguZgQqJKUs0EJAMSewoz524(android.content.DialogInterface a0, int a1) {
        onMapLongPress$lambda$270(a0, a1);
        return;
    }
    public static void $r8$lambda$t0dvaGJoeBJxEvdAjGmvfeEwM1A(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.BundledMapSource a1, org.maplibre.android.maps.MapView a2, boolean a3, double a4, double a5) {
        startMap$lambda$30(a0, a1, a2, a3, a4, a5);
        return;
    }
    public static void $r8$lambda$uro2nxkrD35mZrjfxrKMrIFOLa8(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.DataApiClient.Outcome a1, java.lang.String a2, java.util.List a3, dev.togo.rider.offlinemap.Assignments.Result a4, org.json.JSONObject a5, boolean a6, java.lang.Integer a7, boolean a8, java.lang.Integer a9, boolean a10, dev.togo.rider.offlinemap.DataApiClient.Outcome a11) {
        loadOrders$lambda$234$lambda$233(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11);
        return;
    }
    public static void $r8$lambda$vdzSCaOfGcsn4LcJZx2rqbuxfkY(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        readStateOnce$lambda$73(a0, a1);
        return;
    }
    private final dev.togo.rider.offlinemap.AboutPage aboutPage() {
        dev.togo.rider.offlinemap.AboutPage v0 = dev.togo.rider.source18419.MainActivityPagesSource.aboutPage(this);
        return v0;
    }
    public static final dev.togo.rider.offlinemap.AboutPage access$aboutPage(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.AboutPage p0 = a0.aboutPage();
        return p0;
    }
    public static final void access$attemptLogin(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.LoginPage a1, java.lang.String a2, java.lang.String a3) {
        a0.attemptLogin(a1, a2, a3);
        return;
    }
    public static final void access$closeOtherPopovers(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.closeOtherPopovers(a1);
        return;
    }
    public static final void access$confirmDelivery(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.confirmDelivery();
        return;
    }
    public static final void access$confirmWarehouseReceive(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1) {
        a0.confirmWarehouseReceive(a1);
        return;
    }
    public static final void access$decide(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, java.lang.String a4) {
        a0.decide(a1, a2, a3, a4);
        return;
    }
    public static final java.util.Map access$deliveryCounts(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.Map p0 = a0.deliveryCounts();
        return p0;
    }
    public static final dev.togo.rider.offlinemap.DestinationSheet access$destSheet(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.DestinationSheet p0 = a0.destSheet();
        return p0;
    }
    public static final dev.togo.rider.offlinemap.MenuDrawer access$drawer(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.MenuDrawer p0 = a0.drawer();
        return p0;
    }
    public static final void access$endShift(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.endShift();
        return;
    }
    public static final dev.togo.rider.offlinemap.AboutPage access$getAbout$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.AboutPage p0 = a0.about;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.AccountPage access$getAccount$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.AccountPage p0 = a0.account;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.AssignmentsPage access$getAssignmentsPage$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.AssignmentsPage p0 = a0.assignmentsPage;
        return p0;
    }
    public static final int access$getBackPresses$p(dev.togo.rider.offlinemap.MainActivity a0) {
        int p0 = a0.backPresses;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.UpdateCardView access$getCard$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.UpdateCardView p0 = a0.card;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.nav.NavDestination access$getCurrentDestination$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.nav.NavDestination p0 = a0.currentDestination;
        return p0;
    }
    public static final java.lang.String access$getCurrentOrderId$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.String p0 = a0.currentOrderId;
        return p0;
    }
    public static final java.lang.String access$getDATA_TAG$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.String p0 = a0.DATA_TAG;
        return p0;
    }
    public static final java.util.List access$getDeliveryLog$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.List p0 = a0.deliveryLog;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.DestinationSheet access$getDest$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.DestinationSheet p0 = a0.dest;
        return p0;
    }
    public static final java.util.List access$getHeldReturns$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.List p0 = a0.heldReturns;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.HomeOverlay access$getHome$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.HomeOverlay p0 = a0.home;
        return p0;
    }
    public static final android.os.Handler access$getJwtTicker$p(dev.togo.rider.offlinemap.MainActivity a0) {
        android.os.Handler p0 = a0.jwtTicker;
        return p0;
    }
    public static final long access$getLastMapProgressMs$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.lastMapProgressMs;
        return v0;
    }
    public static final java.util.List access$getLastRouteGeometry$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.List p0 = a0.lastRouteGeometry;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.LocationSource access$getLocation$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.LocationSource p0 = a0.location;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.LocationDot access$getLocationDot$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.LocationDot p0 = a0.locationDot;
        return p0;
    }
    public static final boolean access$getMapDownloading$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.mapDownloading;
        return p0;
    }
    public static final org.maplibre.android.maps.MapLibreMap access$getMapRef$p(dev.togo.rider.offlinemap.MainActivity a0) {
        org.maplibre.android.maps.MapLibreMap p0 = a0.mapRef;
        return p0;
    }
    public static final boolean access$getMapStarted$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.mapStarted;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.MapMarkers access$getMarkers$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.MapMarkers p0 = a0.markers;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.MenuDrawer access$getMenu$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.MenuDrawer p0 = a0.menu;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.nav.NavSession access$getNavSession$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.nav.NavSession p0 = a0.navSession;
        return p0;
    }
    public static final android.os.Handler access$getNavTicker$p(dev.togo.rider.offlinemap.MainActivity a0) {
        android.os.Handler p0 = a0.navTicker;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.NewOrderAlert access$getNewOrderAlert$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.NewOrderAlert p0 = a0.newOrderAlert;
        return p0;
    }
    public static final java.util.List access$getNotificationItems$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.List p0 = a0.notificationItems;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.NotificationPanel access$getNotificationPanelView$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.NotificationPanel p0 = a0.notificationPanelView;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.NotificationsPage access$getNotificationsPage$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.NotificationsPage p0 = a0.notificationsPage;
        return p0;
    }
    public static final java.util.List access$getOrdersAdmin$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.List p0 = a0.ordersAdmin;
        return p0;
    }
    public static final java.util.Calendar access$getOrdersDate$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.Calendar p0 = a0.ordersDate;
        return p0;
    }
    public static final java.lang.String access$getOrdersError$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.String p0 = a0.ordersError;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.OrdersPage.Filter access$getOrdersFilter$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.OrdersPage.Filter p0 = a0.ordersFilter;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.OrdersPage access$getOrdersPage$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.OrdersPage p0 = a0.ordersPage;
        return p0;
    }
    public static final int access$getOrdersPageIndex$p(dev.togo.rider.offlinemap.MainActivity a0) {
        int p0 = a0.ordersPageIndex;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.ProfilePage access$getProfile$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.ProfilePage p0 = a0.profile;
        return p0;
    }
    public static final android.os.Handler access$getReadPoll$p(dev.togo.rider.offlinemap.MainActivity a0) {
        android.os.Handler p0 = a0.readPoll;
        return p0;
    }
    public static final boolean access$getReroutePending$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.reroutePending;
        return p0;
    }
    public static final boolean access$getResumed$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.resumed;
        return p0;
    }
    public static final java.util.Set access$getRewardShownIds$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.Set p0 = a0.rewardShownIds;
        return p0;
    }
    public static final android.widget.FrameLayout access$getRoot$p(dev.togo.rider.offlinemap.MainActivity a0) {
        android.widget.FrameLayout p0 = a0.root;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.SettingsPage access$getSettings$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.SettingsPage p0 = a0.settings;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.BundledMapSource access$getSource$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.BundledMapSource p0 = a0.source;
        return p0;
    }
    public static final boolean access$getStartInFlight$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.startInFlight;
        return p0;
    }
    public static final boolean access$getStartupFailed$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.startupFailed;
        return p0;
    }
    public static final java.util.List access$getStartupHistory$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.List p0 = a0.startupHistory;
        return p0;
    }
    public static final java.util.List access$getStopOrders$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.List p0 = a0.stopOrders;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.SupportPage access$getSupport$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.SupportPage p0 = a0.support;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.SupportSheet access$getSupportSheet$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.SupportSheet p0 = a0.supportSheet;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.UpdateController access$getUpdates$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.UpdateController p0 = a0.updates;
        return p0;
    }
    public static final org.maplibre.android.maps.MapView access$getView$p(dev.togo.rider.offlinemap.MainActivity a0) {
        org.maplibre.android.maps.MapView p0 = a0.view;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.WalletPage access$getWallet$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.WalletPage p0 = a0.wallet;
        return p0;
    }
    public static final void access$injectDemoOrder(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.injectDemoOrder();
        return;
    }
    public static final void access$loadAccount(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.loadAccount();
        return;
    }
    public static final void access$loadNotifications(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.loadNotifications();
        return;
    }
    public static final void access$loadOrders(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.loadOrders();
        return;
    }
    public static final void access$loadSupportState(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.loadSupportState();
        return;
    }
    public static final void access$loadWallet(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.WalletPage.Period a1) {
        a0.loadWallet(a1);
        return;
    }
    public static final void access$locate(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.locate();
        return;
    }
    public static final void access$markAllNotificationsRead(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.markAllNotificationsRead();
        return;
    }
    public static final void access$markNotification(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2) {
        a0.markNotification(a1, a2);
        return;
    }
    public static final void access$navToRet(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.navToRet();
        return;
    }
    public static final dev.togo.rider.offlinemap.NotificationPanel access$notificationPanel(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.NotificationPanel p0 = a0.notificationPanel();
        return p0;
    }
    public static final void access$onAuthExpired(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2) {
        a0.onAuthExpired(a1, a2);
        return;
    }
    public static final void access$onLocationFix(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.LocationSource.Fix a1) {
        a0.onLocationFix(a1);
        return;
    }
    public static final void access$openAccount(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.openAccount();
        return;
    }
    public static final void access$openAssignments(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.openAssignments();
        return;
    }
    public static final void access$openLoginDoor(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.openLoginDoor(a1);
        return;
    }
    public static final void access$openOrders(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.openOrders();
        return;
    }
    public static final void access$openProfile(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.openProfile();
        return;
    }
    public static final void access$openSettings(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.openSettings();
        return;
    }
    public static final dev.togo.rider.offlinemap.MainActivity.ShiftStart access$openShift(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        dev.togo.rider.offlinemap.MainActivity.ShiftStart p0 = a0.openShift(a1);
        return p0;
    }
    public static final void access$openSupport(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.openSupport();
        return;
    }
    public static final void access$openSystemScreen(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2) {
        a0.openSystemScreen(a1, a2);
        return;
    }
    public static final void access$openWallet(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.openWallet();
        return;
    }
    public static final java.lang.String access$ordersDayKeyOf(dev.togo.rider.offlinemap.MainActivity a0, java.util.Calendar a1) {
        java.lang.String p0 = a0.ordersDayKeyOf(a1);
        return p0;
    }
    public static final java.util.List access$pageOrders(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Filter a1) {
        java.util.List p0 = a0.pageOrders(a1);
        return p0;
    }
    public static final void access$pickStopFromPeek(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.pickStopFromPeek(a1);
        return;
    }
    public static final dev.togo.rider.offlinemap.RatingPage access$ratingPage(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.RatingPage p0 = a0.ratingPage();
        return p0;
    }
    public static final void access$refreshAlarmPermissions(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.SettingsPage a1) {
        a0.refreshAlarmPermissions(a1);
        return;
    }
    public static final void access$renderMapSheet(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.renderMapSheet();
        return;
    }
    public static final void access$renderPlaces(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.SettingsPage a1) {
        a0.renderPlaces(a1);
        return;
    }
    public static final void access$requestNotificationPermissionIfNeeded(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.requestNotificationPermissionIfNeeded(a1);
        return;
    }
    public static final void access$revealMap(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.maps.MapView a1) {
        a0.revealMap(a1);
        return;
    }
    public static final void access$scheduleScopeRetry(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.scheduleScopeRetry();
        return;
    }
    public static final void access$sessionGone(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.sessionGone(a1);
        return;
    }
    public static final void access$setBackPresses$p(dev.togo.rider.offlinemap.MainActivity a0, int a1) {
        a0.backPresses = a1;
        return;
    }
    public static final void access$setCurrentDestination$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.nav.NavDestination a1) {
        a0.currentDestination = a1;
        return;
    }
    public static final void access$setCurrentOrderId$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.currentOrderId = a1;
        return;
    }
    public static final void access$setLastRouteGeometry$p(dev.togo.rider.offlinemap.MainActivity a0, java.util.List a1) {
        a0.lastRouteGeometry = a1;
        return;
    }
    public static final void access$setOrdersDate$p(dev.togo.rider.offlinemap.MainActivity a0, java.util.Calendar a1) {
        a0.ordersDate = a1;
        return;
    }
    public static final void access$setOrdersFilter$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Filter a1) {
        a0.ordersFilter = a1;
        return;
    }
    public static final void access$setOrdersPageIndex$p(dev.togo.rider.offlinemap.MainActivity a0, int a1) {
        a0.ordersPageIndex = a1;
        return;
    }
    public static final void access$setRefreshAsked$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.refreshAsked = a1;
        return;
    }
    public static final void access$setRefreshBefore$p(dev.togo.rider.offlinemap.MainActivity a0, java.util.Set a1) {
        a0.refreshBefore = a1;
        return;
    }
    public static final void access$setReroutePending$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.reroutePending = a1;
        return;
    }
    public static final void access$setStartInFlight$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.startInFlight = a1;
        return;
    }
    public static final void access$showAttribution(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.showAttribution();
        return;
    }
    public static final void access$showHeldReturns(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.showHeldReturns();
        return;
    }
    public static final void access$showInvoice(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, long a2, long a3, boolean a4, boolean a5) {
        a0.showInvoice(a1, a2, a3, a4, a5);
        return;
    }
    public static final void access$showMapPending$start(dev.togo.rider.offlinemap.MapInstaller a0, dev.togo.rider.offlinemap.MainActivity a1, dev.togo.rider.offlinemap.MapPendingView a2) {
        showMapPending$start(a0, a1, a2);
        return;
    }
    public static final void access$signOut(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.signOut();
        return;
    }
    public static final void access$startTour(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.startTour();
        return;
    }
    public static final java.util.List access$stationsFor(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, double a2, double a3) {
        java.util.List p0 = a0.stationsFor(a1, a2, a3);
        return p0;
    }
    public static final void access$toggleOrdersPeek(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.toggleOrdersPeek();
        return;
    }
    private final void applyDefaultCamera(org.maplibre.android.maps.MapLibreMap a0, java.lang.String a1) {
        dev.togo.rider.source18419.MainActivityNavSource.applyDefaultCamera(this, a0, a1);
        return;
    }
    private final void applyMapCreditMargins() {
        dev.togo.rider.source18419.MainActivityNavSource.applyMapCreditMargins(this);
        return;
    }
    private final void askCashThenSend(dev.togo.rider.offlinemap.OrdersPage.Order a0, long a1, long a2) {
        dev.togo.rider.source18419.MainActivityDeliverySource.askCashThenSend(this, a0, a1, a2);
        return;
    }
    private static final void askCashThenSend$lambda$112(dev.togo.rider.offlinemap.OrdersPage.Order a0, dev.togo.rider.offlinemap.MainActivity a1, long a2, long a3, android.content.DialogInterface a4, int a5) {
        dev.togo.rider.source18419.MainActivityDeliverySource.askCashThenSend$lambda$112(a0, a1, a2, a3, a4, a5);
        return;
    }
    private static final void askCashThenSend$lambda$113(dev.togo.rider.offlinemap.OrdersPage.Order a0, android.content.DialogInterface a1, int a2) {
        dev.togo.rider.source18419.MainActivityDeliverySource.askCashThenSend$lambda$113(a0, a1, a2);
        return;
    }
    private final void askConfirm(java.lang.String a0, java.lang.String a1, java.lang.String a2, kotlin.jvm.functions.Function0 a3) {
        dev.togo.rider.source18419.MainActivityRemainingSource.askConfirm(this, a0, a1, a2, a3);
        return;
    }
    private static final void askConfirm$lambda$96(kotlin.jvm.functions.Function0 a0, android.content.DialogInterface a1, int a2) {
        dev.togo.rider.source18419.MainActivityRemainingSource.askConfirm$lambda$96(a0, a1, a2);
        return;
    }
    private static final void askConfirm$lambda$97(dev.togo.rider.offlinemap.MainActivity a0, android.content.DialogInterface a1, int a2) {
        dev.togo.rider.source18419.MainActivityRemainingSource.askConfirm$lambda$97(a0, a1, a2);
        return;
    }
    private final void askReturnPoint() {
        dev.togo.rider.source18419.MainActivityDeliverySource.askReturnPoint(this);
        return;
    }
    private final void attemptLogin(dev.togo.rider.offlinemap.LoginPage a0, java.lang.String a1, java.lang.String a2) {
        dev.togo.rider.source18419.MainActivitySessionSource.attemptLogin(this, a0, a1, a2);
        return;
    }
    private static final void attemptLogin$lambda$62(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, dev.togo.rider.offlinemap.LoginPage a3) {
        dev.togo.rider.source18419.MainActivitySessionSource.attemptLogin$lambda$62(a0, a1, a2, a3);
        return;
    }
    private static final void attemptLogin$lambda$62$lambda$61(dev.togo.rider.offlinemap.AuthClient.Result a0, dev.togo.rider.offlinemap.MainActivity a1, dev.togo.rider.offlinemap.LoginPage a2, java.lang.String a3) {
        dev.togo.rider.source18419.MainActivitySessionSource.attemptLogin$lambda$62$lambda$61(a0, a1, a2, a3);
        return;
    }
    private void bgPause498() {
        dev.togo.rider.source18419.MainActivityRemainingSource.bgPause498(this);
        return;
    }
    private final int bottomInset() {
        int v0 = dev.togo.rider.source18419.MainActivityRemainingSource.bottomInset(this);
        return v0;
    }
    private final java.lang.String clockText(java.lang.String a0) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.clockText(this, a0);
        return v0;
    }
    private final void closeOtherPopovers(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivityPagesSource.closeOtherPopovers(this, a0);
        return;
    }
    private final void confirmDelivery() {
        dev.togo.rider.source18419.MainActivityDeliverySource.confirmDelivery(this);
        return;
    }
    private final void confirmWarehouseReceive(dev.togo.rider.offlinemap.OrdersPage.Order a0) {
        dev.togo.rider.source18419.MainActivityDeliverySource.confirmWarehouseReceive(this, a0);
        return;
    }
    private static final void confirmWarehouseReceive$lambda$85(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, java.lang.Long a2, android.content.DialogInterface a3, int a4) {
        dev.togo.rider.source18419.MainActivityDeliverySource.confirmWarehouseReceive$lambda$85(a0, a1, a2, a3, a4);
        return;
    }
    private static final void confirmWarehouseReceive$lambda$86(dev.togo.rider.offlinemap.OrdersPage.Order a0, android.content.DialogInterface a1, int a2) {
        dev.togo.rider.source18419.MainActivityDeliverySource.confirmWarehouseReceive$lambda$86(a0, a1, a2);
        return;
    }
    private final void decide(java.lang.String a0, java.lang.String a1, java.lang.String a2, java.lang.String a3) {
        dev.togo.rider.source18419.MainActivityRemainingSource.decide(this, a0, a1, a2, a3);
        return;
    }
    private static final void decide$lambda$46(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, java.lang.String a4, java.lang.String a5) {
        dev.togo.rider.source18419.MainActivityRemainingSource.decide$lambda$46(a0, a1, a2, a3, a4, a5);
        return;
    }
    private static final void decide$lambda$46$lambda$45(dev.togo.rider.offlinemap.DataApiClient.Outcome a0, dev.togo.rider.offlinemap.MainActivity a1) {
        dev.togo.rider.source18419.MainActivityRemainingSource.decide$lambda$46$lambda$45(a0, a1);
        return;
    }
    private final java.util.Map deliveryCounts() {
        java.util.Map v0 = dev.togo.rider.source18419.MainActivityHelpersSource.deliveryCounts(this);
        return v0;
    }
    private final dev.togo.rider.offlinemap.DestinationSheet destSheet() {
        dev.togo.rider.offlinemap.DestinationSheet v0 = dev.togo.rider.source18419.MainActivityPagesSource.destSheet(this);
        return v0;
    }
    private final void drawPill() {
        dev.togo.rider.source18419.MainActivityNavSource.drawPill(this);
        return;
    }
    private final dev.togo.rider.offlinemap.MenuDrawer drawer() {
        dev.togo.rider.offlinemap.MenuDrawer v0 = dev.togo.rider.source18419.MainActivityPagesSource.drawer(this);
        return v0;
    }
    private final java.lang.String dueText(dev.togo.rider.offlinemap.OrdersPage.Order a0) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.dueText(this, a0);
        return v0;
    }
    private final java.lang.String emptyReason(java.lang.String a0) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.emptyReason(this, a0);
        return v0;
    }
    private final void endShift() {
        dev.togo.rider.source18419.MainActivitySessionSource.endShift(this);
        return;
    }
    private static final void endShift$lambda$90(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2) {
        dev.togo.rider.source18419.MainActivitySessionSource.endShift$lambda$90(a0, a1, a2);
        return;
    }
    private static final void endShift$lambda$90$lambda$89(dev.togo.rider.offlinemap.DataApiClient.Outcome a0, dev.togo.rider.offlinemap.MainActivity a1, java.lang.String a2) {
        dev.togo.rider.source18419.MainActivitySessionSource.endShift$lambda$90$lambda$89(a0, a1, a2);
        return;
    }
    private boolean endShiftGuard498() {
        boolean v0 = dev.togo.rider.source18419.MainActivitySessionSource.endShiftGuard498(this);
        return v0;
    }
    private final boolean exactAlarmAllowed() {
        boolean v0 = dev.togo.rider.source18419.MainActivityHelpersSource.exactAlarmAllowed(this);
        return v0;
    }
    private final java.lang.String existingInstallReason() {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.existingInstallReason(this);
        return v0;
    }
    private final void failStartup(java.lang.String a0, java.lang.Throwable a1) {
        dev.togo.rider.source18419.MainActivityRemainingSource.failStartup(this, a0, a1);
        return;
    }
    public static void failStartup$default(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.Throwable a2, int a3, java.lang.Object a4) {
        dev.togo.rider.source18419.MainActivityRemainingSource.failStartup$default(a0, a1, a2, a3, a4);
        return;
    }
    private final void goHomeForTour() {
        dev.togo.rider.source18419.MainActivityPagesSource.goHomeForTour(this);
        return;
    }
    private static void guardDiag110(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.Throwable a2) {
        dev.togo.rider.source18419.MainActivityRemainingSource.guardDiag110(a0, a1, a2);
        return;
    }
    private final void holdKindSend(dev.togo.rider.offlinemap.OrdersPage.Order a0, boolean a1) {
        dev.togo.rider.source18419.MainActivityRemainingSource.holdKindSend(this, a0, a1);
        return;
    }
    private final void injectDemoOrder() {
        dev.togo.rider.source18419.MainActivityRemainingSource.injectDemoOrder(this);
        return;
    }
    private final void installBackStack() {
        dev.togo.rider.source18419.MainActivityRemainingSource.installBackStack(this);
        return;
    }
    private final java.lang.Long installedBuild() {
        java.lang.Long v0 = dev.togo.rider.source18419.MainActivityHelpersSource.installedBuild(this);
        return v0;
    }
    private final boolean isOutsideDeliverySquare(java.lang.String a0) {
        boolean v0 = dev.togo.rider.source18419.MainActivityHelpersSource.isOutsideDeliverySquare(this, a0);
        return v0;
    }
    private final boolean isReplayConflict(java.lang.String a0) {
        boolean v0 = dev.togo.rider.source18419.MainActivityHelpersSource.isReplayConflict(this, a0);
        return v0;
    }
    private final int layoutFlags() {
        int v0 = dev.togo.rider.source18419.MainActivityHelpersSource.layoutFlags(this);
        return v0;
    }
    private final java.lang.String legsSignature(java.util.List a0) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.legsSignature(this, a0);
        return v0;
    }
    private final void loadAccount() {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadAccount(this);
        return;
    }
    private static final void loadAccount$lambda$79(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.AccountPage a1) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadAccount$lambda$79(a0, a1);
        return;
    }
    private static final void loadAccount$lambda$79$lambda$75(dev.togo.rider.offlinemap.AccountPage a0) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadAccount$lambda$79$lambda$75(a0);
        return;
    }
    private static final void loadAccount$lambda$79$lambda$76(dev.togo.rider.offlinemap.AccountPage a0, dev.togo.rider.offlinemap.MainActivity a1, dev.togo.rider.offlinemap.DataApiClient.Outcome a2) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadAccount$lambda$79$lambda$76(a0, a1, a2);
        return;
    }
    private static final void loadAccount$lambda$79$lambda$78(dev.togo.rider.offlinemap.AccountPage a0, dev.togo.rider.offlinemap.WalletPage.Summary a1) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadAccount$lambda$79$lambda$78(a0, a1);
        return;
    }
    private static final void loadAccount$lambda$79$orig110(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.AccountPage a1) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadAccount$lambda$79$orig110(a0, a1);
        return;
    }
    private final void loadNotifications() {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadNotifications(this);
        return;
    }
    private static final void loadNotifications$lambda$130(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadNotifications$lambda$130(a0);
        return;
    }
    private static final void loadNotifications$lambda$130$lambda$127(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadNotifications$lambda$130$lambda$127(a0);
        return;
    }
    private static final void loadNotifications$lambda$130$lambda$129(dev.togo.rider.offlinemap.NotificationCenter.Answer a0, dev.togo.rider.offlinemap.MainActivity a1) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadNotifications$lambda$130$lambda$129(a0, a1);
        return;
    }
    private final void loadOrders() {
        dev.togo.rider.source18419.MainActivityLoadOrdersSource.loadOrders(this);
        return;
    }
    private static final void loadOrders$lambda$184(dev.togo.rider.offlinemap.MainActivity a0, java.util.List a1) {
        dev.togo.rider.source18419.MainActivityLoadOrdersSource.loadOrders$lambda$184(a0, a1);
        return;
    }
    private static final void loadOrders$lambda$234(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityLoadOrdersSource.loadOrders$lambda$234(a0);
        return;
    }
    private static final void loadOrders$lambda$234$lambda$233(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.DataApiClient.Outcome a1, java.lang.String a2, java.util.List a3, dev.togo.rider.offlinemap.Assignments.Result a4, org.json.JSONObject a5, boolean a6, java.lang.Integer a7, boolean a8, java.lang.Integer a9, boolean a10, dev.togo.rider.offlinemap.DataApiClient.Outcome a11) {
        dev.togo.rider.source18419.MainActivityLoadOrdersSource.loadOrders$lambda$234$lambda$233(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11);
        return;
    }
    private static final void loadOrders$lambda$234$lambda$233$lambda$199(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityLoadOrdersSource.loadOrders$lambda$234$lambda$233$lambda$199(a0);
        return;
    }
    private static final void loadOrders$lambda$234$lambda$233$orig110(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.DataApiClient.Outcome a1, java.lang.String a2, java.util.List a3, dev.togo.rider.offlinemap.Assignments.Result a4, org.json.JSONObject a5, boolean a6, java.lang.Integer a7, boolean a8, java.lang.Integer a9, boolean a10, dev.togo.rider.offlinemap.DataApiClient.Outcome a11) {
        dev.togo.rider.source18419.MainActivityLoadOrdersSource.loadOrders$lambda$234$lambda$233$orig110(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11);
        return;
    }
    private static final void loadOrders$lambda$234$orig110(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityLoadOrdersSource.loadOrders$lambda$234$orig110(a0);
        return;
    }
    private static final java.lang.String loadOrders$lambda$234$part(org.json.JSONObject a0, java.lang.String a1) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityLoadOrdersSource.loadOrders$lambda$234$part(a0, a1);
        return v0;
    }
    private final void loadSupportState() {
        dev.togo.rider.source18419.MainActivitySupportSource.loadSupportState(this);
        return;
    }
    private static final void loadSupportState$lambda$44(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.SupportPage a1) {
        dev.togo.rider.source18419.MainActivitySupportSource.loadSupportState$lambda$44(a0, a1);
        return;
    }
    private static final void loadSupportState$lambda$44$lambda$43(dev.togo.rider.offlinemap.DataApiClient.Outcome a0, dev.togo.rider.offlinemap.SupportPage a1) {
        dev.togo.rider.source18419.MainActivitySupportSource.loadSupportState$lambda$44$lambda$43(a0, a1);
        return;
    }
    private final void loadWallet(dev.togo.rider.offlinemap.WalletPage.Period a0) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadWallet(this, a0);
        return;
    }
    private static final void loadWallet$lambda$84(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.WalletPage.Period a1, dev.togo.rider.offlinemap.WalletPage a2) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadWallet$lambda$84(a0, a1, a2);
        return;
    }
    private static final void loadWallet$lambda$84$lambda$81(dev.togo.rider.offlinemap.WalletPage a0, dev.togo.rider.offlinemap.WalletPage.Period a1) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadWallet$lambda$84$lambda$81(a0, a1);
        return;
    }
    private static final void loadWallet$lambda$84$lambda$82(dev.togo.rider.offlinemap.WalletPage a0, dev.togo.rider.offlinemap.WalletPage.Period a1, dev.togo.rider.offlinemap.MainActivity a2, dev.togo.rider.offlinemap.DataApiClient.Outcome a3) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadWallet$lambda$84$lambda$82(a0, a1, a2, a3);
        return;
    }
    private static final void loadWallet$lambda$84$lambda$83(dev.togo.rider.offlinemap.WalletPage a0, dev.togo.rider.offlinemap.WalletPage.Summary a1, dev.togo.rider.offlinemap.WalletPage.Period a2) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.loadWallet$lambda$84$lambda$83(a0, a1, a2);
        return;
    }
    private final void locate() {
        dev.togo.rider.source18419.MainActivityNavSource.locate(this);
        return;
    }
    private final void logPageEmpty(java.lang.String a0, java.lang.String a1) {
        dev.togo.rider.source18419.MainActivityPagesSource.logPageEmpty(this, a0, a1);
        return;
    }
    private final void logPageOpen(java.lang.String a0, java.lang.String a1, java.lang.String a2, java.lang.Integer a3) {
        dev.togo.rider.source18419.MainActivityPagesSource.logPageOpen(this, a0, a1, a2, a3);
        return;
    }
    static void logPageOpen$default(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, java.lang.Integer a4, int a5, java.lang.Object a6) {
        dev.togo.rider.source18419.MainActivityPagesSource.logPageOpen$default(a0, a1, a2, a3, a4, a5, a6);
        return;
    }
    private final long mapKeptBytes() {
        long v0 = dev.togo.rider.source18419.MainActivityHelpersSource.mapKeptBytes(this);
        return v0;
    }
    private final int[] mapRegionPadding() {
        int[] v0 = dev.togo.rider.source18419.MainActivityNavSource.mapRegionPadding(this);
        return v0;
    }
    private final void markAllNotificationsRead() {
        dev.togo.rider.source18419.MainActivityNotificationsSource.markAllNotificationsRead(this);
        return;
    }
    private final void markNotification(java.lang.String a0, java.lang.String a1) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.markNotification(this, a0, a1);
        return;
    }
    private static final void markNotification$lambda$133(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.markNotification$lambda$133(a0, a1, a2);
        return;
    }
    private final void maybeShowReward() {
        dev.togo.rider.source18419.MainActivityRemainingSource.maybeShowReward(this);
        return;
    }
    private final void maybeTour() {
        dev.togo.rider.source18419.MainActivityPagesSource.maybeTour(this);
        return;
    }
    private static final void maybeTour$lambda$51(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityPagesSource.maybeTour$lambda$51(a0);
        return;
    }
    private static final void maybeTour$lambda$51$orig111(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityPagesSource.maybeTour$lambda$51$orig111(a0);
        return;
    }
    private final java.lang.String money(long a0) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.money(this, a0);
        return v0;
    }
    private dev.togo.rider.offlinemap.nav.NavDestination nav053DestinationFor(dev.togo.rider.offlinemap.OrdersPage.Order a0, java.lang.String a1) {
        dev.togo.rider.offlinemap.nav.NavDestination v0 = dev.togo.rider.source18419.MainActivityNavSource.nav053DestinationFor(this, a0, a1);
        return v0;
    }
    private void nav053EnsureStartButton(dev.togo.rider.offlinemap.OrdersPage.Order a0) {
        dev.togo.rider.source18419.MainActivityNavSource.nav053EnsureStartButton(this, a0);
        return;
    }
    private void nav053ShiftChanged(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivityNavSource.nav053ShiftChanged(this, a0);
        return;
    }
    private final void navToRet() {
        dev.togo.rider.source18419.MainActivityRemainingSource.navToRet(this);
        return;
    }
    private final dev.togo.rider.offlinemap.NotificationPanel notificationPanel() {
        dev.togo.rider.offlinemap.NotificationPanel v0 = dev.togo.rider.source18419.MainActivityNotificationsSource.notificationPanel(this);
        return v0;
    }
    private final void ntHandleIntent() {
        dev.togo.rider.source18419.MainActivityRemainingSource.ntHandleIntent(this);
        return;
    }
    private final void onAuthExpired(java.lang.String a0, java.lang.String a1) {
        dev.togo.rider.source18419.MainActivitySessionSource.onAuthExpired(this, a0, a1);
        return;
    }
    private final void onAuthExpired$orig112(java.lang.String a0, java.lang.String a1) {
        dev.togo.rider.source18419.MainActivitySessionSource.onAuthExpired$orig112(this, a0, a1);
        return;
    }
    private static final void onCreate$lambda$14(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.MapInstaller a1, android.os.Bundle a2) {
        dev.togo.rider.source18419.MainActivityOnCreateSource.onCreate$lambda$14(a0, a1, a2);
        return;
    }
    private static final void onCreate$lambda$14$lambda$11(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityOnCreateSource.onCreate$lambda$14$lambda$11(a0);
        return;
    }
    private static final void onCreate$lambda$14$lambda$12(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.BundledMapSource a1, android.os.Bundle a2) {
        dev.togo.rider.source18419.MainActivityOnCreateSource.onCreate$lambda$14$lambda$12(a0, a1, a2);
        return;
    }
    private static final void onCreate$lambda$14$lambda$13(dev.togo.rider.offlinemap.MainActivity a0, java.lang.Throwable a1) {
        dev.togo.rider.source18419.MainActivityOnCreateSource.onCreate$lambda$14$lambda$13(a0, a1);
        return;
    }
    private static final void onCreate$lambda$15(dev.togo.rider.offlinemap.MainActivity a0, android.os.Bundle a1) {
        dev.togo.rider.source18419.MainActivityOnCreateSource.onCreate$lambda$15(a0, a1);
        return;
    }
    private final void onLocationFix(dev.togo.rider.offlinemap.LocationSource.Fix a0) {
        dev.togo.rider.source18419.MainActivityNavSource.onLocationFix(this, a0);
        return;
    }
    private final void onMapLongPress(org.maplibre.android.geometry.LatLng a0) {
        dev.togo.rider.source18419.MainActivityNavSource.onMapLongPress(this, a0);
        return;
    }
    private static final void onMapLongPress$lambda$269(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.geometry.LatLng a1, android.content.DialogInterface a2, int a3) {
        dev.togo.rider.source18419.MainActivityNavSource.onMapLongPress$lambda$269(a0, a1, a2, a3);
        return;
    }
    private static final void onMapLongPress$lambda$270(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.source18419.MainActivityNavSource.onMapLongPress$lambda$270(a0, a1);
        return;
    }
    private final void onScopeDenied(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.onScopeDenied(this, a0);
        return;
    }
    private final void openAccount() {
        dev.togo.rider.source18419.MainActivityPagesSource.openAccount(this);
        return;
    }
    private final void openAssignments() {
        dev.togo.rider.source18419.MainActivityPagesSource.openAssignments(this);
        return;
    }
    private final void openLoginDoor(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivitySessionSource.openLoginDoor(this, a0);
        return;
    }
    private final void openNotifications() {
        dev.togo.rider.source18419.MainActivityNotificationsSource.openNotifications(this);
        return;
    }
    private final void openOrders() {
        dev.togo.rider.source18419.MainActivityPagesSource.openOrders(this);
        return;
    }
    private final void openProfile() {
        dev.togo.rider.source18419.MainActivityPagesSource.openProfile(this);
        return;
    }
    private final void openSettings() {
        dev.togo.rider.source18419.MainActivityPagesSource.openSettings(this);
        return;
    }
    private final dev.togo.rider.offlinemap.MainActivity.ShiftStart openShift(java.lang.String a0) {
        dev.togo.rider.offlinemap.MainActivity.ShiftStart v0 = dev.togo.rider.source18419.MainActivityOpenShiftSource.openShift(this, a0);
        return v0;
    }
    private final void openSupport() {
        dev.togo.rider.source18419.MainActivitySupportSource.openSupport(this);
        return;
    }
    private final void openSystemScreen(java.lang.String a0, java.lang.String a1) {
        dev.togo.rider.source18419.MainActivityPagesSource.openSystemScreen(this, a0, a1);
        return;
    }
    private final void openWallet() {
        dev.togo.rider.source18419.MainActivityPagesSource.openWallet(this);
        return;
    }
    private final java.lang.String ordersDayKey() {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.ordersDayKey(this);
        return v0;
    }
    private final java.lang.String ordersDayKeyOf(java.util.Calendar a0) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.ordersDayKeyOf(this, a0);
        return v0;
    }
    private final java.lang.String ordersReason(java.lang.String a0) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.ordersReason(this, a0);
        return v0;
    }
    private final java.util.List pageOrders(dev.togo.rider.offlinemap.OrdersPage.Filter a0) {
        java.util.List v0 = dev.togo.rider.source18419.MainActivityPagesSource.pageOrders(this, a0);
        return v0;
    }
    private final java.util.List parseActiveIds(org.json.JSONObject a0) {
        java.util.List v0 = dev.togo.rider.source18419.MainActivityHelpersSource.parseActiveIds(this, a0);
        return v0;
    }
    private final long parseWhen(java.lang.String a0) {
        long v0 = dev.togo.rider.source18419.MainActivityHelpersSource.parseWhen(this, a0);
        return v0;
    }
    private final boolean pastNotBefore(java.lang.String a0) {
        boolean v0 = dev.togo.rider.source18419.MainActivityHelpersSource.pastNotBefore(this, a0);
        return v0;
    }
    private final java.util.List peekRows() {
        java.util.List v0 = dev.togo.rider.source18419.MainActivityDeliverySource.peekRows(this);
        return v0;
    }
    private final void performSignOut() {
        dev.togo.rider.source18419.MainActivitySessionSource.performSignOut(this);
        return;
    }
    private final void pickStopFromPeek(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.pickStopFromPeek(this, a0);
        return;
    }
    private static final void pickStopFromPeek$lambda$171(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, java.lang.String a2, java.lang.String a3, android.content.DialogInterface a4, int a5) {
        dev.togo.rider.source18419.MainActivityRemainingSource.pickStopFromPeek$lambda$171(a0, a1, a2, a3, a4, a5);
        return;
    }
    private final dev.togo.rider.offlinemap.ProfileData profileData() {
        dev.togo.rider.offlinemap.ProfileData v0 = dev.togo.rider.source18419.MainActivityHelpersSource.profileData(this);
        return v0;
    }
    private final dev.togo.rider.offlinemap.RatingPage ratingPage() {
        dev.togo.rider.offlinemap.RatingPage v0 = dev.togo.rider.source18419.MainActivityPagesSource.ratingPage(this);
        return v0;
    }
    private final java.lang.Integer ratingPercent() {
        java.lang.Integer v0 = dev.togo.rider.source18419.MainActivityHelpersSource.ratingPercent(this);
        return v0;
    }
    private final void readStateOnce(java.lang.String a0, boolean a1) {
        dev.togo.rider.source18419.MainActivitySessionSource.readStateOnce(this, a0, a1);
        return;
    }
    static void readStateOnce$default(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, boolean a2, int a3, java.lang.Object a4) {
        dev.togo.rider.source18419.MainActivitySessionSource.readStateOnce$default(a0, a1, a2, a3, a4);
        return;
    }
    private static final void readStateOnce$lambda$73(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        dev.togo.rider.source18419.MainActivitySessionSource.readStateOnce$lambda$73(a0, a1);
        return;
    }
    private static final void readStateOnce$lambda$73$lambda$63(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivitySessionSource.readStateOnce$lambda$73$lambda$63(a0);
        return;
    }
    private static final void readStateOnce$lambda$73$lambda$69(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        dev.togo.rider.source18419.MainActivitySessionSource.readStateOnce$lambda$73$lambda$69(a0, a1);
        return;
    }
    private static final void readStateOnce$lambda$73$lambda$70(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivitySessionSource.readStateOnce$lambda$73$lambda$70(a0);
        return;
    }
    private static final void readStateOnce$lambda$73$lambda$71(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivitySessionSource.readStateOnce$lambda$73$lambda$71(a0);
        return;
    }
    private static final void readStateOnce$lambda$73$lambda$72(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivitySessionSource.readStateOnce$lambda$73$lambda$72(a0);
        return;
    }
    private static final void readStateOnce$lambda$73$orig110(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        dev.togo.rider.source18419.MainActivitySessionSource.readStateOnce$lambda$73$orig110(a0, a1);
        return;
    }
    private final void rebuildRouteLegs() {
        dev.togo.rider.source18419.MainActivityNavSource.rebuildRouteLegs(this);
        return;
    }
    private static final void rebuildRouteLegs$lambda$145(dev.togo.rider.offlinemap.MainActivity a0, java.util.ArrayList a1, java.lang.String a2) {
        dev.togo.rider.source18419.MainActivityNavSource.rebuildRouteLegs$lambda$145(a0, a1, a2);
        return;
    }
    private static final void rebuildRouteLegs$lambda$145$lambda$144(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, dev.togo.rider.offlinemap.RouteLegs.Plan a2) {
        dev.togo.rider.source18419.MainActivityNavSource.rebuildRouteLegs$lambda$145$lambda$144(a0, a1, a2);
        return;
    }
    private static final void rebuildRouteLegs$lambda$145$orig110(dev.togo.rider.offlinemap.MainActivity a0, java.util.ArrayList a1, java.lang.String a2) {
        dev.togo.rider.source18419.MainActivityNavSource.rebuildRouteLegs$lambda$145$orig110(a0, a1, a2);
        return;
    }
    private final void rebuildRouteLegs$orig110() {
        dev.togo.rider.source18419.MainActivityNavSource.rebuildRouteLegs$orig110(this);
        return;
    }
    private final void recordSigningCert(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.recordSigningCert(this, a0);
        return;
    }
    private final void recordStartupDiag(java.lang.String a0, java.lang.Throwable a1) {
        dev.togo.rider.source18419.MainActivityRemainingSource.recordStartupDiag(this, a0, a1);
        return;
    }
    private final void recordStartupNumbers() {
        dev.togo.rider.source18419.MainActivityRemainingSource.recordStartupNumbers(this);
        return;
    }
    private final void refreshAlarmPermissions(dev.togo.rider.offlinemap.SettingsPage a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.refreshAlarmPermissions(this, a0);
        return;
    }
    private final void refreshMapMarkers() {
        dev.togo.rider.source18419.MainActivityNavSource.refreshMapMarkers(this);
        return;
    }
    private final void refreshOpenPeek() {
        dev.togo.rider.source18419.MainActivityRemainingSource.refreshOpenPeek(this);
        return;
    }
    private final void renderMapSheet() {
        dev.togo.rider.source18419.MainActivityRenderMapSheetSource.renderMapSheet(this);
        return;
    }
    private final void renderOrdersNow() {
        dev.togo.rider.source18419.MainActivityRemainingSource.renderOrdersNow(this);
        return;
    }
    private final void renderPlaces(dev.togo.rider.offlinemap.SettingsPage a0) {
        dev.togo.rider.source18419.MainActivityPagesSource.renderPlaces(this, a0);
        return;
    }
    private final void renderShiftOrNextCard(dev.togo.rider.offlinemap.HomeOverlay a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.renderShiftOrNextCard(this, a0);
        return;
    }
    private final void renderStops(org.maplibre.android.maps.Style a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.renderStops(this, a0);
        return;
    }
    private final void reorderStopOrders(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.reorderStopOrders(this, a0);
        return;
    }
    private final void requestLocationPermission() {
        dev.togo.rider.source18419.MainActivityRemainingSource.requestLocationPermission(this);
        return;
    }
    private final void requestNotificationPermissionIfNeeded(boolean a0) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.requestNotificationPermissionIfNeeded(this, a0);
        return;
    }
    static void requestNotificationPermissionIfNeeded$default(dev.togo.rider.offlinemap.MainActivity a0, boolean a1, int a2, java.lang.Object a3) {
        dev.togo.rider.source18419.MainActivityNotificationsSource.requestNotificationPermissionIfNeeded$default(a0, a1, a2, a3);
        return;
    }
    private final boolean requireFreshFix(java.lang.String a0) {
        boolean v0 = dev.togo.rider.source18419.MainActivityNavSource.requireFreshFix(this, a0);
        return v0;
    }
    private final void revealMap(org.maplibre.android.maps.MapView a0) {
        dev.togo.rider.source18419.MainActivityNavSource.revealMap(this, a0);
        return;
    }
    private final java.lang.String rootKeys(org.json.JSONObject a0) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.rootKeys(this, a0);
        return v0;
    }
    private final boolean routeLockGap() {
        boolean v0 = dev.togo.rider.source18419.MainActivityNavSource.routeLockGap(this);
        return v0;
    }
    private final java.util.Map routeNumbers() {
        java.util.Map v0 = dev.togo.rider.source18419.MainActivityHelpersSource.routeNumbers(this);
        return v0;
    }
    private final java.util.Map routeTravel() {
        java.util.Map v0 = dev.togo.rider.source18419.MainActivityHelpersSource.routeTravel(this);
        return v0;
    }
    private final void scheduleScopeRetry() {
        dev.togo.rider.source18419.MainActivityRemainingSource.scheduleScopeRetry(this);
        return;
    }
    private static final void scheduleScopeRetry$lambda$251(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.scheduleScopeRetry$lambda$251(a0);
        return;
    }
    private final void seedDemoOrderOnStart() {
        dev.togo.rider.source18419.MainActivityRemainingSource.seedDemoOrderOnStart(this);
        return;
    }
    private static final void seedDemoOrderOnStart$lambda$271(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.seedDemoOrderOnStart$lambda$271(a0);
        return;
    }
    private final void sendDelivery(dev.togo.rider.offlinemap.OrdersPage.Order a0, long a1, long a2) {
        dev.togo.rider.source18419.MainActivityDeliverySource.sendDelivery(this, a0, a1, a2);
        return;
    }
    private static final void sendDelivery$lambda$116(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, long a2, long a3, java.lang.String a4, double[] a5, java.lang.String a6) {
        dev.togo.rider.source18419.MainActivityDeliverySource.sendDelivery$lambda$116(a0, a1, a2, a3, a4, a5, a6);
        return;
    }
    private static final void sendDelivery$lambda$116$lambda$114(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityDeliverySource.sendDelivery$lambda$116$lambda$114(a0);
        return;
    }
    private static final void sendDelivery$lambda$116$lambda$115(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.DataApiClient.Outcome a1, dev.togo.rider.offlinemap.OrdersPage.Order a2) {
        dev.togo.rider.source18419.MainActivityDeliverySource.sendDelivery$lambda$116$lambda$115(a0, a1, a2);
        return;
    }
    private final void sendWarehouseReceive(java.lang.String a0, long a1) {
        dev.togo.rider.source18419.MainActivityDeliverySource.sendWarehouseReceive(this, a0, a1);
        return;
    }
    private static final void sendWarehouseReceive$lambda$88(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, long a2, java.lang.String a3) {
        dev.togo.rider.source18419.MainActivityDeliverySource.sendWarehouseReceive$lambda$88(a0, a1, a2, a3);
        return;
    }
    private static final void sendWarehouseReceive$lambda$88$lambda$87(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.DataApiClient.Outcome a1) {
        dev.togo.rider.source18419.MainActivityDeliverySource.sendWarehouseReceive$lambda$88$lambda$87(a0, a1);
        return;
    }
    private final void sessionGone(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivitySessionSource.sessionGone(this, a0);
        return;
    }
    private final void sessionGone$orig112(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivitySessionSource.sessionGone$orig112(this, a0);
        return;
    }
    private final void setHomeVisible(boolean a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.setHomeVisible(this, a0);
        return;
    }
    private final dev.togo.rider.offlinemap.ShiftCounts shiftCounts() {
        dev.togo.rider.offlinemap.ShiftCounts v0 = dev.togo.rider.source18419.MainActivityHelpersSource.shiftCounts(this);
        return v0;
    }
    private final void showAttribution() {
        dev.togo.rider.source18419.MainActivityPagesSource.showAttribution(this);
        return;
    }
    private final void showHeldReturns() {
        dev.togo.rider.source18419.MainActivityDeliverySource.showHeldReturns(this);
        return;
    }
    private static final void showHeldReturns$lambda$182(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.source18419.MainActivityDeliverySource.showHeldReturns$lambda$182(a0, a1);
        return;
    }
    private final void showInvoice(dev.togo.rider.offlinemap.OrdersPage.Order a0, long a1, long a2, boolean a3, boolean a4) {
        dev.togo.rider.source18419.MainActivityDeliverySource.showInvoice(this, a0, a1, a2, a3, a4);
        return;
    }
    private static final void showInvoice$lambda$107(java.lang.String a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, boolean a2, boolean a3, dev.togo.rider.offlinemap.MainActivity a4, long a5, long a6, android.content.DialogInterface a7, int a8) {
        dev.togo.rider.source18419.MainActivityDeliverySource.showInvoice$lambda$107(a0, a1, a2, a3, a4, a5, a6, a7, a8);
        return;
    }
    private static final void showInvoice$lambda$108(java.lang.String a0, android.content.DialogInterface a1, int a2) {
        dev.togo.rider.source18419.MainActivityDeliverySource.showInvoice$lambda$108(a0, a1, a2);
        return;
    }
    private static final void showInvoice$line(dev.togo.rider.offlinemap.MainActivity a0, android.widget.LinearLayout a1, java.lang.String a2, java.lang.String a3) {
        dev.togo.rider.source18419.MainActivityDeliverySource.showInvoice$line(a0, a1, a2, a3);
        return;
    }
    private final void showLoginIfNeeded() {
        dev.togo.rider.source18419.MainActivitySessionSource.showLoginIfNeeded(this);
        return;
    }
    private final void showMapPending(dev.togo.rider.offlinemap.MapInstaller a0) {
        dev.togo.rider.source18419.MainActivityPagesSource.showMapPending(this, a0);
        return;
    }
    private static final void showMapPending$start(dev.togo.rider.offlinemap.MapInstaller a0, dev.togo.rider.offlinemap.MainActivity a1, dev.togo.rider.offlinemap.MapPendingView a2) {
        dev.togo.rider.source18419.MainActivityPagesSource.showMapPending$start(a0, a1, a2);
        return;
    }
    private static final void showMapPending$start$lambda$17(dev.togo.rider.offlinemap.MapInstaller a0, dev.togo.rider.offlinemap.MainActivity a1, dev.togo.rider.offlinemap.MapPendingView a2) {
        dev.togo.rider.source18419.MainActivityPagesSource.showMapPending$start$lambda$17(a0, a1, a2);
        return;
    }
    private static final void showMapPending$start$lambda$17$lambda$16(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.MapInstaller a1, boolean a2, dev.togo.rider.offlinemap.MapPendingView a3) {
        dev.togo.rider.source18419.MainActivityPagesSource.showMapPending$start$lambda$17$lambda$16(a0, a1, a2, a3);
        return;
    }
    private final void showScopeDenied() {
        dev.togo.rider.source18419.MainActivityRemainingSource.showScopeDenied(this);
        return;
    }
    private final void signOut() {
        dev.togo.rider.source18419.MainActivitySessionSource.signOut(this);
        return;
    }
    private final void signOut(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivitySessionSource.signOut(this, a0);
        return;
    }
    private static final void signOut$lambda$255(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.source18419.MainActivitySessionSource.signOut$lambda$255(a0, a1);
        return;
    }
    private static final void signOut$lambda$256(dev.togo.rider.offlinemap.MainActivity a0, android.content.DialogInterface a1, int a2) {
        dev.togo.rider.source18419.MainActivitySessionSource.signOut$lambda$256(a0, a1, a2);
        return;
    }
    private final void stage(int a0, java.lang.String a1) {
        dev.togo.rider.source18419.MainActivityRemainingSource.stage(this, a0, a1);
        return;
    }
    private final void stampArrival(dev.togo.rider.offlinemap.LocationSource.Fix a0) {
        dev.togo.rider.source18419.MainActivityDeliverySource.stampArrival(this, a0);
        return;
    }
    private static final void stampArrival$lambda$278(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, java.lang.String a3) {
        dev.togo.rider.source18419.MainActivityDeliverySource.stampArrival$lambda$278(a0, a1, a2, a3);
        return;
    }
    private final void startDemoNavigation() {
        dev.togo.rider.source18419.MainActivityRemainingSource.startDemoNavigation(this);
        return;
    }
    private final void startJwtTicker() {
        dev.togo.rider.source18419.MainActivityRemainingSource.startJwtTicker(this);
        return;
    }
    private final void startMap(dev.togo.rider.offlinemap.BundledMapSource a0, android.os.Bundle a1) {
        dev.togo.rider.source18419.MainActivityStartMapSource.startMap(this, a0, a1);
        return;
    }
    private static final void startMap$lambda$20(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        dev.togo.rider.source18419.MainActivityStartMapSource.startMap$lambda$20(a0, a1);
        return;
    }
    private static final void startMap$lambda$30(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.BundledMapSource a1, org.maplibre.android.maps.MapView a2, boolean a3, double a4, double a5) {
        dev.togo.rider.source18419.MainActivityStartMapSource.startMap$lambda$30(a0, a1, a2, a3, a4, a5);
        return;
    }
    private static final void startMap$lambda$30$lambda$27$lambda$25(dev.togo.rider.offlinemap.MapInstaller a0) {
        dev.togo.rider.source18419.MainActivityStartMapSource.startMap$lambda$30$lambda$27$lambda$25(a0);
        return;
    }
    private static final void startMap$lambda$40(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.BundledMapSource a1, dev.togo.rider.offlinemap.HomeOverlay a2, dev.togo.rider.offlinemap.LocationDot a3, org.maplibre.android.maps.MapLibreMap a4) {
        dev.togo.rider.source18419.MainActivityStartMapSource.startMap$lambda$40(a0, a1, a2, a3, a4);
        return;
    }
    private static final void startMap$lambda$40$lambda$31(dev.togo.rider.offlinemap.MainActivity a0, int a1) {
        dev.togo.rider.source18419.MainActivityStartMapSource.startMap$lambda$40$lambda$31(a0, a1);
        return;
    }
    private static final boolean startMap$lambda$40$lambda$32(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.geometry.LatLng a1) {
        boolean v0 = dev.togo.rider.source18419.MainActivityStartMapSource.startMap$lambda$40$lambda$32(a0, a1);
        return v0;
    }
    private static final void startMap$lambda$40$lambda$33(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityStartMapSource.startMap$lambda$40$lambda$33(a0);
        return;
    }
    private static final void startMap$lambda$40$lambda$39(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.maps.MapLibreMap a1, dev.togo.rider.offlinemap.HomeOverlay a2, dev.togo.rider.offlinemap.LocationDot a3, org.maplibre.android.maps.Style a4) {
        dev.togo.rider.source18419.MainActivityStartMapSource.startMap$lambda$40$lambda$39(a0, a1, a2, a3, a4);
        return;
    }
    private static final void startMap$lambda$40$lambda$39$lambda$35(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityStartMapSource.startMap$lambda$40$lambda$39$lambda$35(a0);
        return;
    }
    private static final void startMap$lambda$40$lambda$39$lambda$36(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.source18419.MainActivityStartMapSource.startMap$lambda$40$lambda$39$lambda$36(a0);
        return;
    }
    private final void startReadPoll() {
        dev.togo.rider.source18419.MainActivityRemainingSource.startReadPoll(this);
        return;
    }
    private final void startTour() {
        dev.togo.rider.source18419.MainActivityPagesSource.startTour(this);
        return;
    }
    private final void startTourAuto() {
        dev.togo.rider.source18419.MainActivityPagesSource.startTourAuto(this);
        return;
    }
    private final void startWhenReady(android.os.Bundle a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.startWhenReady(this, a0);
        return;
    }
    private final java.util.List stationsFor(java.lang.String a0, double a1, double a2) {
        java.util.List v0 = dev.togo.rider.source18419.MainActivityHelpersSource.stationsFor(this, a0, a1, a2);
        return v0;
    }
    private final void stopReadPoll() {
        dev.togo.rider.source18419.MainActivityRemainingSource.stopReadPoll(this);
        return;
    }
    private final dev.togo.rider.offlinemap.SupportPage supportPage() {
        dev.togo.rider.offlinemap.SupportPage v0 = dev.togo.rider.source18419.MainActivitySupportSource.supportPage(this);
        return v0;
    }
    private final java.lang.String text(org.json.JSONObject a0, java.lang.String a1) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.text(this, a0, a1);
        return v0;
    }
    private final void toggleOrdersPeek() {
        dev.togo.rider.source18419.MainActivityRemainingSource.toggleOrdersPeek(this);
        return;
    }
    private final void touchSession(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivitySessionSource.touchSession(this, a0);
        return;
    }
    private static final void touchSession$lambda$250(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, android.content.SharedPreferences a2, java.lang.String a3) {
        dev.togo.rider.source18419.MainActivitySessionSource.touchSession$lambda$250(a0, a1, a2, a3);
        return;
    }
    private static final void touchSession$lambda$250$orig110(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, android.content.SharedPreferences a2, java.lang.String a3) {
        dev.togo.rider.source18419.MainActivitySessionSource.touchSession$lambda$250$orig110(a0, a1, a2, a3);
        return;
    }
    private final dev.togo.rider.offlinemap.Tour tour() {
        dev.togo.rider.offlinemap.Tour v0 = dev.togo.rider.source18419.MainActivityPagesSource.tour(this);
        return v0;
    }
    private final void updateCoverageLine(double a0, double a1) {
        dev.togo.rider.source18419.MainActivityNavSource.updateCoverageLine(this, a0, a1);
        return;
    }
    private final void updateNearButton(dev.togo.rider.offlinemap.LocationSource.Fix a0, dev.togo.rider.offlinemap.OrdersPage.Order a1) {
        dev.togo.rider.source18419.MainActivityNavSource.updateNearButton(this, a0, a1);
        return;
    }
    private final java.util.List visitOrder(java.util.List a0, org.json.JSONObject a1) {
        java.util.List v0 = dev.togo.rider.source18419.MainActivityDeliverySource.visitOrder(this, a0, a1);
        return v0;
    }
    private final java.lang.String walletReason(java.lang.String a0, java.lang.String a1) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.walletReason(this, a0, a1);
        return v0;
    }
    static java.lang.String walletReason$default(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, int a3, java.lang.Object a4) {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityHelpersSource.walletReason$default(a0, a1, a2, a3, a4);
        return v0;
    }
    private final boolean withinDeliverySquare(dev.togo.rider.offlinemap.OrdersPage.Order a0, java.lang.String a1, java.lang.String a2) {
        boolean v0 = dev.togo.rider.source18419.MainActivityHelpersSource.withinDeliverySquare(this, a0, a1, a2);
        return v0;
    }
    private static final java.lang.Thread worker$lambda$6(java.lang.Runnable a0) {
        java.lang.Thread v0 = dev.togo.rider.source18419.MainActivityRemainingSource.worker$lambda$6(a0);
        return v0;
    }
    public final boolean consumeOutsideClose(java.lang.String a0) {
        boolean v0 = dev.togo.rider.source18419.MainActivityRemainingSource.consumeOutsideClose(this, a0);
        return v0;
    }
    public boolean dispatchTouchEvent(android.view.MotionEvent a0) {
        boolean v0 = dev.togo.rider.source18419.MainActivityRemainingSource.dispatchTouchEvent(this, a0);
        return v0;
    }
    public final long getFirstFullFrameNs() {
        long v0 = dev.togo.rider.source18419.MainActivityRemainingSource.getFirstFullFrameNs(this);
        return v0;
    }
    public final void home102CheckUpdate() {
        dev.togo.rider.source18419.MainActivityRemainingSource.home102CheckUpdate(this);
        return;
    }
    public final void home102Reload() {
        dev.togo.rider.source18419.MainActivityRemainingSource.home102Reload(this);
        return;
    }
    public final void home102SetOrders(java.util.List a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.home102SetOrders(this, a0);
        return;
    }
    public final void home102SignOut() {
        dev.togo.rider.source18419.MainActivityRemainingSource.home102SignOut(this);
        return;
    }
    public boolean nav053AfterDelivery(java.lang.String a0) {
        boolean v0 = dev.togo.rider.source18419.MainActivityNavSource.nav053AfterDelivery(this, a0);
        return v0;
    }
    public void nav053NavNext(java.lang.String a0) {
        dev.togo.rider.source18419.MainActivityNavSource.nav053NavNext(this, a0);
        return;
    }
    public void nav053Restore() {
        dev.togo.rider.source18419.MainActivityNavSource.nav053Restore(this);
        return;
    }
    public void nav053SetDestFrom(dev.togo.rider.offlinemap.nav.NavDestination a0) {
        dev.togo.rider.source18419.MainActivityNavSource.nav053SetDestFrom(this, a0);
        return;
    }
    public void nav053StampOthers(dev.togo.rider.offlinemap.LocationSource.Fix a0) {
        dev.togo.rider.source18419.MainActivityNavSource.nav053StampOthers(this, a0);
        return;
    }
    public void nav053StartButton() {
        dev.togo.rider.source18419.MainActivityNavSource.nav053StartButton(this);
        return;
    }
    public boolean nav053StopBack() {
        boolean v0 = dev.togo.rider.source18419.MainActivityNavSource.nav053StopBack(this);
        return v0;
    }
    public final dev.togo.rider.offlinemap.HomeOverlay ntHome() {
        dev.togo.rider.offlinemap.HomeOverlay v0 = dev.togo.rider.source18419.MainActivityRemainingSource.ntHome(this);
        return v0;
    }
    public final boolean ntHomeVisible() {
        boolean v0 = dev.togo.rider.source18419.MainActivityRemainingSource.ntHomeVisible(this);
        return v0;
    }
    public final boolean ntMenuOpen() {
        boolean v0 = dev.togo.rider.source18419.MainActivityRemainingSource.ntMenuOpen(this);
        return v0;
    }
    public final void ntPageShow(java.util.List a0, java.lang.String a1) {
        dev.togo.rider.source18419.MainActivityRemainingSource.ntPageShow(this, a0, a1);
        return;
    }
    public final void ntSetItems(java.util.List a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.ntSetItems(this, a0);
        return;
    }
    public final java.lang.String ntShiftKey() {
        java.lang.String v0 = dev.togo.rider.source18419.MainActivityRemainingSource.ntShiftKey(this);
        return v0;
    }
    protected void onActivityResult(int a0, int a1, android.content.Intent a2) {
        dev.togo.rider.source18419.MainActivityRemainingSource.onActivityResult(this, a0, a1, a2);
        return;
    }
    protected void onCreate(android.os.Bundle a0) {
        dev.togo.rider.source18419.MainActivityOnCreateSource.onCreate(this, a0);
        return;
    }
    protected void onDestroy() {
        dev.togo.rider.source18419.MainActivityRemainingSource.onDestroy(this);
        return;
    }
    public void onLowMemory() {
        dev.togo.rider.source18419.MainActivityRemainingSource.onLowMemory(this);
        return;
    }
    protected void onNewIntent(android.content.Intent a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.onNewIntent(this, a0);
        return;
    }
    protected void onPause() {
        dev.togo.rider.source18419.MainActivityRemainingSource.onPause(this);
        return;
    }
    public void onRequestPermissionsResult(int a0, java.lang.String[] a1, int[] a2) {
        dev.togo.rider.source18419.MainActivityRemainingSource.onRequestPermissionsResult(this, a0, a1, a2);
        return;
    }
    protected void onResume() {
        dev.togo.rider.source18419.MainActivityRemainingSource.onResume(this);
        return;
    }
    protected void onSaveInstanceState(android.os.Bundle a0) {
        dev.togo.rider.source18419.MainActivityRemainingSource.onSaveInstanceState(this, a0);
        return;
    }
    protected void onStart() {
        dev.togo.rider.source18419.MainActivityRemainingSource.onStart(this);
        return;
    }
    protected void onStop() {
        dev.togo.rider.source18419.MainActivityRemainingSource.onStop(this);
        return;
    }
    public final boolean startNavigationTo(dev.togo.rider.offlinemap.nav.NavDestination a0) {
        boolean v0 = dev.togo.rider.source18419.MainActivityNavSource.startNavigationTo(this, a0);
        return v0;
    }
    public final java.util.List startupStages$app_release() {
        java.util.List v0 = dev.togo.rider.source18419.MainActivityRemainingSource.startupStages$app_release(this);
        return v0;
    }
    public final java.util.List startupTimings$app_release() {
        java.util.List v0 = dev.togo.rider.source18419.MainActivityRemainingSource.startupTimings$app_release(this);
        return v0;
    }
    public static final java.lang.Boolean access$getCanOperateNow$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.Boolean p0 = a0.canOperateNow;
        return p0;
    }
    public static final org.json.JSONObject access$getLastState$p(dev.togo.rider.offlinemap.MainActivity a0) {
        org.json.JSONObject p0 = a0.lastState;
        return p0;
    }
    public static final java.lang.String access$getOpenShiftId$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.String p0 = a0.openShiftId;
        return p0;
    }
    public static final java.lang.String access$getOrdersLoadedFrom$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.String p0 = a0.ordersLoadedFrom;
        return p0;
    }
    public static final java.lang.Integer access$getPerformanceRating$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.Integer p0 = a0.performanceRating;
        return p0;
    }
    public static final int access$getPlannedOrdersCount$p(dev.togo.rider.offlinemap.MainActivity a0) {
        int p0 = a0.plannedOrdersCount;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.RatingPage access$getRating$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.RatingPage p0 = a0.rating;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.RouteLegs.Plan access$getRoutePlan$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.RouteLegs.Plan p0 = a0.routePlan;
        return p0;
    }
    public static final boolean access$getRoutePlanHasOrigin$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.routePlanHasOrigin;
        return p0;
    }
    public static final java.lang.String access$getRoutePlanSig$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.String p0 = a0.routePlanSig;
        return p0;
    }
    public static final java.lang.Integer access$getSuccessMonth$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.Integer p0 = a0.successMonth;
        return p0;
    }
    public static final java.lang.Integer access$getSuccessTotal$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.Integer p0 = a0.successTotal;
        return p0;
    }
    public static final boolean access$getTourAsked$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.tourAsked;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.Tour access$getTourView$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.Tour p0 = a0.tourView;
        return p0;
    }
    public static final void access$setAbout$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.AboutPage a1) {
        a0.about = a1;
        return;
    }
    public static final void access$setAccount$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.AccountPage a1) {
        a0.account = a1;
        return;
    }
    public static final void access$setAssignmentsPage$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.AssignmentsPage a1) {
        a0.assignmentsPage = a1;
        return;
    }
    public static final void access$setDest$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.DestinationSheet a1) {
        a0.dest = a1;
        return;
    }
    public static final void access$setMenu$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.MenuDrawer a1) {
        a0.menu = a1;
        return;
    }
    public static final void access$setOrdersPage$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage a1) {
        a0.ordersPage = a1;
        return;
    }
    public static final void access$setProfile$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.ProfilePage a1) {
        a0.profile = a1;
        return;
    }
    public static final void access$setRating$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.RatingPage a1) {
        a0.rating = a1;
        return;
    }
    public static final void access$setSettings$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.SettingsPage a1) {
        a0.settings = a1;
        return;
    }
    public static final void access$setTourAsked$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.tourAsked = a1;
        return;
    }
    public static final void access$setTourView$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.Tour a1) {
        a0.tourView = a1;
        return;
    }
    public static final void access$setWallet$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.WalletPage a1) {
        a0.wallet = a1;
        return;
    }
    public static final void access$stage(dev.togo.rider.offlinemap.MainActivity a0, int a1, java.lang.String a2) {
        a0.stage(a1, a2);
        return;
    }
    public static final void access$guardDiag110(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.Throwable a2) {
        guardDiag110(a0, a1, a2);
        return;
    }
    public static final java.util.HashMap access$getArrivalCandidates$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.HashMap p0 = a0.arrivalCandidates;
        return p0;
    }
    public static final void access$setNotificationItems$p(dev.togo.rider.offlinemap.MainActivity a0, java.util.List a1) {
        a0.notificationItems = a1;
        return;
    }
    public static final void access$setNotificationPanelView$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.NotificationPanel a1) {
        a0.notificationPanelView = a1;
        return;
    }
    public static final void access$setNotificationsPage$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.NotificationsPage a1) {
        a0.notificationsPage = a1;
        return;
    }
    public static final void access$setReturnPrompt$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.ReturnPointPrompt a1) {
        a0.returnPrompt = a1;
        return;
    }
    public static final void access$setSupport$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.SupportPage a1) {
        a0.support = a1;
        return;
    }
    public static final void access$askConfirm(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, kotlin.jvm.functions.Function0 a4) {
        a0.askConfirm(a1, a2, a3, a4);
        return;
    }
    public static final void access$holdKindSend(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, boolean a2) {
        a0.holdKindSend(a1, a2);
        return;
    }
    public static final void access$maybeShowReward(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.maybeShowReward();
        return;
    }
    public static final boolean access$requireFreshFix(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        boolean v0 = a0.requireFreshFix(a1);
        return v0;
    }
    public static final void access$updateNearButton(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.LocationSource.Fix a1, dev.togo.rider.offlinemap.OrdersPage.Order a2) {
        a0.updateNearButton(a1, a2);
        return;
    }
    public static final int access$getNOTIF_REQUEST$p() {
        int v0 = NOTIF_REQUEST;
        return v0;
    }
    public static final boolean access$getAuthExpiredShown$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.authExpiredShown;
        return p0;
    }
    public static final boolean access$getCoverageInside$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.coverageInside;
        return p0;
    }
    public static final boolean access$getDefaultCameraApplied$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.defaultCameraApplied;
        return p0;
    }
    public static final boolean access$getDefaultCameraReapplied$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.defaultCameraReapplied;
        return p0;
    }
    public static final int access$getFollowLogs$p(dev.togo.rider.offlinemap.MainActivity a0) {
        int p0 = a0.followLogs;
        return p0;
    }
    public static final boolean access$getFollowRider$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.followRider;
        return p0;
    }
    public static final int access$getFollowSkips$p(dev.togo.rider.offlinemap.MainActivity a0) {
        int p0 = a0.followSkips;
        return p0;
    }
    public static final java.lang.Boolean access$getLastNear$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.Boolean p0 = a0.lastNear;
        return p0;
    }
    public static final boolean access$getLegsBusy$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.legsBusy;
        return p0;
    }
    public static final boolean access$getLegsPending$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.legsPending;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.LoginPage access$getLoginPage$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.LoginPage p0 = a0.loginPage;
        return p0;
    }
    public static final double access$getMAP_REGION_LAT_MAX$p(dev.togo.rider.offlinemap.MainActivity a0) {
        double v0 = a0.MAP_REGION_LAT_MAX;
        return v0;
    }
    public static final double access$getMAP_REGION_LAT_MIN$p(dev.togo.rider.offlinemap.MainActivity a0) {
        double v0 = a0.MAP_REGION_LAT_MIN;
        return v0;
    }
    public static final double access$getMAP_REGION_LNG_MAX$p(dev.togo.rider.offlinemap.MainActivity a0) {
        double v0 = a0.MAP_REGION_LNG_MAX;
        return v0;
    }
    public static final double access$getMAP_REGION_LNG_MIN$p(dev.togo.rider.offlinemap.MainActivity a0) {
        double v0 = a0.MAP_REGION_LNG_MIN;
        return v0;
    }
    public static final dev.togo.rider.offlinemap.nav.NavOverlay access$getNavOverlay$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.nav.NavOverlay p0 = a0.navOverlay;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.nav.NavRunner access$getNavRunner$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.nav.NavRunner p0 = a0.navRunner;
        return p0;
    }
    public static final java.util.concurrent.atomic.AtomicBoolean access$getNotificationsLoadedOnce$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.concurrent.atomic.AtomicBoolean p0 = a0.notificationsLoadedOnce;
        return p0;
    }
    public static final long access$getRouteOriginRetryAt$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.routeOriginRetryAt;
        return v0;
    }
    public static final dev.togo.rider.offlinemap.StartupSplashView access$getSplash$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.StartupSplashView p0 = a0.splash;
        return p0;
    }
    public static final void access$setAuthExpiredShown$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.authExpiredShown = a1;
        return;
    }
    public static final void access$setCanOperateNow$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.Boolean a1) {
        a0.canOperateNow = a1;
        return;
    }
    public static final void access$setCoverageInside$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.coverageInside = a1;
        return;
    }
    public static final void access$setDefaultCameraApplied$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.defaultCameraApplied = a1;
        return;
    }
    public static final void access$setDefaultCameraReapplied$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.defaultCameraReapplied = a1;
        return;
    }
    public static final void access$setFollowLogs$p(dev.togo.rider.offlinemap.MainActivity a0, int a1) {
        a0.followLogs = a1;
        return;
    }
    public static final void access$setFollowRider$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.followRider = a1;
        return;
    }
    public static final void access$setFollowSkips$p(dev.togo.rider.offlinemap.MainActivity a0, int a1) {
        a0.followSkips = a1;
        return;
    }
    public static final void access$setLastNear$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.Boolean a1) {
        a0.lastNear = a1;
        return;
    }
    public static final void access$setLegsBusy$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.legsBusy = a1;
        return;
    }
    public static final void access$setLegsPending$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.legsPending = a1;
        return;
    }
    public static final void access$setLoginPage$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.LoginPage a1) {
        a0.loginPage = a1;
        return;
    }
    public static final void access$setOpenShiftId$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.openShiftId = a1;
        return;
    }
    public static final void access$setRouteOriginRetryAt$p(dev.togo.rider.offlinemap.MainActivity a0, long a1) {
        a0.routeOriginRetryAt = a1;
        return;
    }
    public static final void access$setRoutePlan$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.RouteLegs.Plan a1) {
        a0.routePlan = a1;
        return;
    }
    public static final void access$setRoutePlanHasOrigin$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.routePlanHasOrigin = a1;
        return;
    }
    public static final void access$setRoutePlanSig$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.routePlanSig = a1;
        return;
    }
    public static final void access$setScopeRetryCount$p(dev.togo.rider.offlinemap.MainActivity a0, int a1) {
        a0.scopeRetryCount = a1;
        return;
    }
    public static final void access$setSplash$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.StartupSplashView a1) {
        a0.splash = a1;
        return;
    }
    public static final int access$bottomInset(dev.togo.rider.offlinemap.MainActivity a0) {
        int v0 = a0.bottomInset();
        return v0;
    }
    public static final void access$onScopeDenied(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.onScopeDenied(a1);
        return;
    }
    public static final void access$refreshOpenPeek(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.refreshOpenPeek();
        return;
    }
    public static final void access$renderOrdersNow(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.renderOrdersNow();
        return;
    }
    public static final void access$setHomeVisible(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.setHomeVisible(a1);
        return;
    }
    public static final void access$startJwtTicker(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.startJwtTicker();
        return;
    }
    public static final void access$startReadPoll(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.startReadPoll();
        return;
    }
    public static final void access$stopReadPoll(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.stopReadPoll();
        return;
    }
    public static final java.util.List access$getActiveOrderIds$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.List p0 = a0.activeOrderIds;
        return p0;
    }
    public static final boolean access$getAdminWorkNow$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.adminWorkNow;
        return p0;
    }
    public static final boolean access$getCanOperate$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.canOperate;
        return p0;
    }
    public static final boolean access$getCanStartNow$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.canStartNow;
        return p0;
    }
    public static final boolean access$getOrdersReading$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.ordersReading;
        return p0;
    }
    public static final boolean access$getOrdersRetried$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.ordersRetried;
        return p0;
    }
    public static final boolean access$getRefreshAsked$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.refreshAsked;
        return p0;
    }
    public static final java.util.Set access$getRefreshBefore$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.Set p0 = a0.refreshBefore;
        return p0;
    }
    public static final boolean access$getRouteHold$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.routeHold;
        return p0;
    }
    public static final java.lang.String access$getRouteHoldStatus$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.String p0 = a0.routeHoldStatus;
        return p0;
    }
    public static final java.lang.String access$getRouteWaitReason$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.String p0 = a0.routeWaitReason;
        return p0;
    }
    public static final java.lang.String access$getRouteWaitUntil$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.String p0 = a0.routeWaitUntil;
        return p0;
    }
    public static final long access$getShiftCardCheckedAtMillis$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.shiftCardCheckedAtMillis;
        return v0;
    }
    public static final long access$getShiftCardEndMillis$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.shiftCardEndMillis;
        return v0;
    }
    public static final long access$getShiftCardServerNowMillis$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.shiftCardServerNowMillis;
        return v0;
    }
    public static final long access$getShiftCardStartMillis$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.shiftCardStartMillis;
        return v0;
    }
    public static final long access$getShiftStartsAtMillis$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.shiftStartsAtMillis;
        return v0;
    }
    public static final void access$setActiveOrderIds$p(dev.togo.rider.offlinemap.MainActivity a0, java.util.List a1) {
        a0.activeOrderIds = a1;
        return;
    }
    public static final void access$setAdminWorkNow$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.adminWorkNow = a1;
        return;
    }
    public static final void access$setCanOperate$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.canOperate = a1;
        return;
    }
    public static final void access$setCanStartNow$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.canStartNow = a1;
        return;
    }
    public static final void access$setDeliveryLog$p(dev.togo.rider.offlinemap.MainActivity a0, java.util.List a1) {
        a0.deliveryLog = a1;
        return;
    }
    public static final void access$setHeldReturns$p(dev.togo.rider.offlinemap.MainActivity a0, java.util.List a1) {
        a0.heldReturns = a1;
        return;
    }
    public static final void access$setLastState$p(dev.togo.rider.offlinemap.MainActivity a0, org.json.JSONObject a1) {
        a0.lastState = a1;
        return;
    }
    public static final void access$setOrdersAdmin$p(dev.togo.rider.offlinemap.MainActivity a0, java.util.List a1) {
        a0.ordersAdmin = a1;
        return;
    }
    public static final void access$setOrdersError$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.ordersError = a1;
        return;
    }
    public static final void access$setOrdersLoadedFrom$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.ordersLoadedFrom = a1;
        return;
    }
    public static final void access$setOrdersReading$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.ordersReading = a1;
        return;
    }
    public static final void access$setOrdersRetried$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.ordersRetried = a1;
        return;
    }
    public static final void access$setPerformanceRating$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.Integer a1) {
        a0.performanceRating = a1;
        return;
    }
    public static final void access$setPlannedOrdersCount$p(dev.togo.rider.offlinemap.MainActivity a0, int a1) {
        a0.plannedOrdersCount = a1;
        return;
    }
    public static final void access$setRatingRecord$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.ratingRecord = a1;
        return;
    }
    public static final void access$setRatingScore$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.ratingScore = a1;
        return;
    }
    public static final void access$setRatingShift$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.ratingShift = a1;
        return;
    }
    public static final void access$setRatingWork$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.ratingWork = a1;
        return;
    }
    public static final void access$setRouteHold$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.routeHold = a1;
        return;
    }
    public static final void access$setRouteHoldStatus$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.routeHoldStatus = a1;
        return;
    }
    public static final void access$setRouteWaitReason$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.routeWaitReason = a1;
        return;
    }
    public static final void access$setRouteWaitUntil$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.routeWaitUntil = a1;
        return;
    }
    public static final void access$setShiftCardCheckedAtMillis$p(dev.togo.rider.offlinemap.MainActivity a0, long a1) {
        a0.shiftCardCheckedAtMillis = a1;
        return;
    }
    public static final void access$setShiftCardEndMillis$p(dev.togo.rider.offlinemap.MainActivity a0, long a1) {
        a0.shiftCardEndMillis = a1;
        return;
    }
    public static final void access$setShiftCardServerNowMillis$p(dev.togo.rider.offlinemap.MainActivity a0, long a1) {
        a0.shiftCardServerNowMillis = a1;
        return;
    }
    public static final void access$setShiftCardStartMillis$p(dev.togo.rider.offlinemap.MainActivity a0, long a1) {
        a0.shiftCardStartMillis = a1;
        return;
    }
    public static final void access$setShiftStartsAtMillis$p(dev.togo.rider.offlinemap.MainActivity a0, long a1) {
        a0.shiftStartsAtMillis = a1;
        return;
    }
    public static final void access$setStopOrders$p(dev.togo.rider.offlinemap.MainActivity a0, java.util.List a1) {
        a0.stopOrders = a1;
        return;
    }
    public static final void access$setSuccessMonth$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.Integer a1) {
        a0.successMonth = a1;
        return;
    }
    public static final void access$setSuccessTotal$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.Integer a1) {
        a0.successTotal = a1;
        return;
    }
    public static final void access$renderShiftOrNextCard(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.HomeOverlay a1) {
        a0.renderShiftOrNextCard(a1);
        return;
    }
    public static final void access$renderStops(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.maps.Style a1) {
        a0.renderStops(a1);
        return;
    }
    public static final long access$getActivityStartMs$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.activityStartMs;
        return v0;
    }
    public static final long access$getArchiveMs$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.archiveMs;
        return v0;
    }
    public static final long access$getFirstFullFrameNs$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.firstFullFrameNs;
        return v0;
    }
    public static final dev.togo.rider.offlinemap.MainActivity$jwtTick$1 access$getJwtTick$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.MainActivity$jwtTick$1 p0 = a0.jwtTick;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.MapInstaller access$getMapInstaller$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.MapInstaller p0 = a0.mapInstaller;
        return p0;
    }
    public static final java.util.concurrent.atomic.AtomicBoolean access$getMapRefreshed$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.concurrent.atomic.AtomicBoolean p0 = a0.mapRefreshed;
        return p0;
    }
    public static final dev.togo.rider.offlinemap.MainActivity$navTick$1 access$getNavTick$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.MainActivity$navTick$1 p0 = a0.navTick;
        return p0;
    }
    public static final long access$getOutsideCloseAt$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.outsideCloseAt;
        return v0;
    }
    public static final java.lang.String access$getOutsideCloseWhich$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.lang.String p0 = a0.outsideCloseWhich;
        return p0;
    }
    public static final long access$getProcessStartMs$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.processStartMs;
        return v0;
    }
    public static final dev.togo.rider.offlinemap.MainActivity$readPollTick$1 access$getReadPollTick$p(dev.togo.rider.offlinemap.MainActivity a0) {
        dev.togo.rider.offlinemap.MainActivity$readPollTick$1 p0 = a0.readPollTick;
        return p0;
    }
    public static final long access$getRendererMs$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.rendererMs;
        return v0;
    }
    public static final boolean access$getRendererReady$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.rendererReady;
        return p0;
    }
    public static final boolean access$getScopeDeniedShown$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.scopeDeniedShown;
        return p0;
    }
    public static final android.os.Handler access$getScopeRetry$p(dev.togo.rider.offlinemap.MainActivity a0) {
        android.os.Handler p0 = a0.scopeRetry;
        return p0;
    }
    public static final int access$getScopeRetryCount$p(dev.togo.rider.offlinemap.MainActivity a0) {
        int p0 = a0.scopeRetryCount;
        return p0;
    }
    public static final boolean access$getScopeRetryPending$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.scopeRetryPending;
        return p0;
    }
    public static final boolean access$getStarted$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.started;
        return p0;
    }
    public static final java.util.List access$getStartupTimeline$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.List p0 = a0.startupTimeline;
        return p0;
    }
    public static final long access$getStyleMs$p(dev.togo.rider.offlinemap.MainActivity a0) {
        long v0 = a0.styleMs;
        return v0;
    }
    public static final boolean access$getStyleReady$p(dev.togo.rider.offlinemap.MainActivity a0) {
        boolean p0 = a0.styleReady;
        return p0;
    }
    public static final java.util.concurrent.ExecutorService access$getWorker$p(dev.togo.rider.offlinemap.MainActivity a0) {
        java.util.concurrent.ExecutorService p0 = a0.worker;
        return p0;
    }
    public static final void access$setArchiveMs$p(dev.togo.rider.offlinemap.MainActivity a0, long a1) {
        a0.archiveMs = a1;
        return;
    }
    public static final void access$setCard$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.UpdateCardView a1) {
        a0.card = a1;
        return;
    }
    public static final void access$setFirstFullFrameNs$p(dev.togo.rider.offlinemap.MainActivity a0, long a1) {
        a0.firstFullFrameNs = a1;
        return;
    }
    public static final void access$setHome$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.HomeOverlay a1) {
        a0.home = a1;
        return;
    }
    public static final void access$setLocationDot$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.LocationDot a1) {
        a0.locationDot = a1;
        return;
    }
    public static final void access$setMapInstaller$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.MapInstaller a1) {
        a0.mapInstaller = a1;
        return;
    }
    public static final void access$setMapRef$p(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.maps.MapLibreMap a1) {
        a0.mapRef = a1;
        return;
    }
    public static final void access$setMapStarted$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.mapStarted = a1;
        return;
    }
    public static final void access$setMarkers$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.MapMarkers a1) {
        a0.markers = a1;
        return;
    }
    public static final void access$setNavOverlay$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.nav.NavOverlay a1) {
        a0.navOverlay = a1;
        return;
    }
    public static final void access$setNavRunner$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.nav.NavRunner a1) {
        a0.navRunner = a1;
        return;
    }
    public static final void access$setNavSession$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.nav.NavSession a1) {
        a0.navSession = a1;
        return;
    }
    public static final void access$setOutsideCloseAt$p(dev.togo.rider.offlinemap.MainActivity a0, long a1) {
        a0.outsideCloseAt = a1;
        return;
    }
    public static final void access$setOutsideCloseWhich$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.outsideCloseWhich = a1;
        return;
    }
    public static final void access$setRendererMs$p(dev.togo.rider.offlinemap.MainActivity a0, long a1) {
        a0.rendererMs = a1;
        return;
    }
    public static final void access$setRendererReady$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.rendererReady = a1;
        return;
    }
    public static final void access$setResumed$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.resumed = a1;
        return;
    }
    public static final void access$setRoot$p(dev.togo.rider.offlinemap.MainActivity a0, android.widget.FrameLayout a1) {
        a0.root = a1;
        return;
    }
    public static final void access$setScopeDeniedShown$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.scopeDeniedShown = a1;
        return;
    }
    public static final void access$setScopeRetryPending$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.scopeRetryPending = a1;
        return;
    }
    public static final void access$setSigningCert$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.signingCert = a1;
        return;
    }
    public static final void access$setSigningHistory$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.signingHistory = a1;
        return;
    }
    public static final void access$setSource$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.BundledMapSource a1) {
        a0.source = a1;
        return;
    }
    public static final void access$setStarted$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.started = a1;
        return;
    }
    public static final void access$setStartupFailed$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.startupFailed = a1;
        return;
    }
    public static final void access$setStartupInfo$p(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        a0.startupInfo = a1;
        return;
    }
    public static final void access$setStyleMs$p(dev.togo.rider.offlinemap.MainActivity a0, long a1) {
        a0.styleMs = a1;
        return;
    }
    public static final void access$setStyleReady$p(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {
        a0.styleReady = a1;
        return;
    }
    public static final void access$setSupportSheet$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.SupportSheet a1) {
        a0.supportSheet = a1;
        return;
    }
    public static final void access$setUpdates$p(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.UpdateController a1) {
        a0.updates = a1;
        return;
    }
    public static final void access$setView$p(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.maps.MapView a1) {
        a0.view = a1;
        return;
    }
    public static final int access$getLOCATION_REQUEST$p() {
        int v0 = LOCATION_REQUEST;
        return v0;
    }
    public static final int access$getNAV_Z$p() {
        int v0 = NAV_Z;
        return v0;
    }
    public static final int access$getSCOPE_RETRY_LIMIT$p() {
        int v0 = SCOPE_RETRY_LIMIT;
        return v0;
    }
    public static final long access$getSTARTUP_TIMEOUT_MS$p() {
        long v0 = STARTUP_TIMEOUT_MS;
        return v0;
    }
    public static final boolean access$superDispatchTouchEvent(dev.togo.rider.offlinemap.MainActivity a0, android.view.MotionEvent a1) {
        boolean v0 = a0.collapseSuper$dispatchTouchEvent(a1);
        return v0;
    }
    public static final void access$superOnActivityResult(dev.togo.rider.offlinemap.MainActivity a0, int a1, int a2, android.content.Intent a3) {
        a0.collapseSuper$onActivityResult(a1, a2, a3);
        return;
    }
    public static final void access$superOnCreate(dev.togo.rider.offlinemap.MainActivity a0, android.os.Bundle a1) {
        a0.collapseSuper$onCreate(a1);
        return;
    }
    public static final void access$superOnDestroy(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.collapseSuper$onDestroy();
        return;
    }
    public static final void access$superOnLowMemory(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.collapseSuper$onLowMemory();
        return;
    }
    public static final void access$superOnNewIntent(dev.togo.rider.offlinemap.MainActivity a0, android.content.Intent a1) {
        a0.collapseSuper$onNewIntent(a1);
        return;
    }
    public static final void access$superOnPause(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.collapseSuper$onPause();
        return;
    }
    public static final void access$superOnRequestPermissionsResult(dev.togo.rider.offlinemap.MainActivity a0, int a1, java.lang.String[] a2, int[] a3) {
        a0.collapseSuper$onRequestPermissionsResult(a1, a2, a3);
        return;
    }
    public static final void access$superOnResume(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.collapseSuper$onResume();
        return;
    }
    public static final void access$superOnSaveInstanceState(dev.togo.rider.offlinemap.MainActivity a0, android.os.Bundle a1) {
        a0.collapseSuper$onSaveInstanceState(a1);
        return;
    }
    public static final void access$superOnStart(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.collapseSuper$onStart();
        return;
    }
    public static final void access$superOnStop(dev.togo.rider.offlinemap.MainActivity a0) {
        a0.collapseSuper$onStop();
        return;
    }
    public static void access$r8$lambda$R8NAOva_qunIMSBrBS_c5umDdPE(dev.togo.rider.offlinemap.MapInstaller a0) {
        startMap$lambda$30$lambda$27$lambda$25(a0);
        return;
    }
    public static void access$r8$lambda$i_kTm45G_Y3dP_WmewYmbcNzlWc(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, java.lang.Long a2, android.content.DialogInterface a3, int a4) {
        confirmWarehouseReceive$lambda$85(a0, a1, a2, a3, a4);
        return;
    }
    public static void access$r8$lambda$SoK2u_4Punwtjad_hoM2TyLtkYc(android.content.DialogInterface a0, int a1) {
        signOut$lambda$255(a0, a1);
        return;
    }
    public static void access$r8$lambda$UCGs_7QoQK7dle6B_JTxU5omYtU(dev.togo.rider.offlinemap.MainActivity a0, android.content.DialogInterface a1, int a2) {
        signOut$lambda$256(a0, a1, a2);
        return;
    }
    public static void access$r8$lambda$JI_nOQolLmLxC_7PgfmXKWXM4HQ(dev.togo.rider.offlinemap.WalletPage a0, dev.togo.rider.offlinemap.WalletPage.Period a1, dev.togo.rider.offlinemap.MainActivity a2, dev.togo.rider.offlinemap.DataApiClient.Outcome a3) {
        loadWallet$lambda$84$lambda$82(a0, a1, a2, a3);
        return;
    }
    public static void access$r8$lambda$u_nZ2VPNnrUzYBZb0LWvp6sLUaI(dev.togo.rider.offlinemap.WalletPage a0, dev.togo.rider.offlinemap.WalletPage.Summary a1, dev.togo.rider.offlinemap.WalletPage.Period a2) {
        loadWallet$lambda$84$lambda$83(a0, a1, a2);
        return;
    }
    public static boolean access$r8$lambda$Zz_apGwL03_FcOe4X_k_YKV_W3c(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.geometry.LatLng a1) {
        boolean p0 = startMap$lambda$40$lambda$32(a0, a1);
        return p0;
    }
    public static void access$r8$lambda$6nCRUCdqbdi3H6Zos_G9a6C54Hc(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.maps.MapLibreMap a1, dev.togo.rider.offlinemap.HomeOverlay a2, dev.togo.rider.offlinemap.LocationDot a3, org.maplibre.android.maps.Style a4) {
        startMap$lambda$40$lambda$39(a0, a1, a2, a3, a4);
        return;
    }
    public static void access$r8$lambda$5tO9FoZL_xCndlNVkC5UgVhgY_A(dev.togo.rider.offlinemap.MainActivity a0) {
        readStateOnce$lambda$73$lambda$63(a0);
        return;
    }
    public static void access$r8$lambda$BGn_GegSMiBg4CpkswoqReBXkFY(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, android.content.SharedPreferences a2, java.lang.String a3) {
        touchSession$lambda$250(a0, a1, a2, a3);
        return;
    }
    public static void access$r8$lambda$5xRBWFnT6s7h2B5LRMql_SYbWuU(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.DataApiClient.Outcome a1) {
        sendWarehouseReceive$lambda$88$lambda$87(a0, a1);
        return;
    }
    public static void access$r8$lambda$vJaFlXdum_4t87UPrlI0mZyySU4(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, long a2, long a3, java.lang.String a4, double[] a5, java.lang.String a6) {
        sendDelivery$lambda$116(a0, a1, a2, a3, a4, a5, a6);
        return;
    }
    public static void access$r8$lambda$Djf6CE_RexrRWWcUk_JM0xvDnBM(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, java.lang.String a3) {
        stampArrival$lambda$278(a0, a1, a2, a3);
        return;
    }
    public static void access$r8$lambda$OVYRDkN33p_mY6WHYDqGkljsf0g(dev.togo.rider.offlinemap.MainActivity a0) {
        startMap$lambda$40$lambda$39$lambda$35(a0);
        return;
    }
    public static void access$r8$lambda$UuqPcIK2Xt8wWi_X0D0anh9soCw(dev.togo.rider.offlinemap.AccountPage a0, dev.togo.rider.offlinemap.WalletPage.Summary a1) {
        loadAccount$lambda$79$lambda$78(a0, a1);
        return;
    }
    public static void access$r8$lambda$7mA5RLQHMnl_s0iSG0_UKmMGwaI(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.MapInstaller a1, android.os.Bundle a2) {
        onCreate$lambda$14(a0, a1, a2);
        return;
    }
    public static void access$r8$lambda$udAkxuo5HB1Ek7Rd6kxdh_HiJyg(dev.togo.rider.offlinemap.MainActivity a0, java.util.List a1) {
        loadOrders$lambda$184(a0, a1);
        return;
    }
    public static void access$r8$lambda$vEzIAsHwlIwiZxZtIX5v_ipo0gc(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.MapInstaller a1, boolean a2, dev.togo.rider.offlinemap.MapPendingView a3) {
        showMapPending$start$lambda$17$lambda$16(a0, a1, a2, a3);
        return;
    }
    public static void access$r8$lambda$p64vyScnft3x_Wptu_wSJFMEJ08(dev.togo.rider.offlinemap.DataApiClient.Outcome a0, dev.togo.rider.offlinemap.MainActivity a1) {
        decide$lambda$46$lambda$45(a0, a1);
        return;
    }
    private boolean collapseSuper$dispatchTouchEvent(android.view.MotionEvent a0) {
        return super.dispatchTouchEvent(a0);
    }
    private void collapseSuper$onActivityResult(int a0, int a1, android.content.Intent a2) {
        super.onActivityResult(a0, a1, a2);
    }
    private void collapseSuper$onCreate(android.os.Bundle a0) {
        super.onCreate(a0);
    }
    private void collapseSuper$onDestroy() {
        super.onDestroy();
    }
    private void collapseSuper$onLowMemory() {
        super.onLowMemory();
    }
    private void collapseSuper$onNewIntent(android.content.Intent a0) {
        super.onNewIntent(a0);
    }
    private void collapseSuper$onPause() {
        super.onPause();
    }
    private void collapseSuper$onRequestPermissionsResult(int a0, java.lang.String[] a1, int[] a2) {
        super.onRequestPermissionsResult(a0, a1, a2);
    }
    private void collapseSuper$onResume() {
        super.onResume();
    }
    private void collapseSuper$onSaveInstanceState(android.os.Bundle a0) {
        super.onSaveInstanceState(a0);
    }
    private void collapseSuper$onStart() {
        super.onStart();
    }
    private void collapseSuper$onStop() {
        super.onStop();
    }
    public static final class ShiftStart {

        protected final boolean ok;
        protected final boolean reconciled;
        protected final String error;
        protected final String message;

        public ShiftStart(boolean ok, boolean reconciled, String error, String message) {
            this.ok = ok;
            this.reconciled = reconciled;
            this.error = error;
            this.message = message;
        }

        public final boolean getOk() { return ok; }
        public final boolean component1() { return ok; }
        public final boolean getReconciled() { return reconciled; }
        public final boolean component2() { return reconciled; }
        public final String getError() { return error; }
        public final String component3() { return error; }
        public final String getMessage() { return message; }
        public final String component4() { return message; }
        public final MainActivity.ShiftStart copy(boolean ok, boolean reconciled, String error, String message) {
            return new MainActivity.ShiftStart(ok, reconciled, error, message);
        }

        public static MainActivity.ShiftStart copy$default(MainActivity.ShiftStart self, boolean ok, boolean reconciled, String error, String message,
                int mask, Object marker) {
            if ((mask & 1) != 0) ok = self.ok;
            if ((mask & 2) != 0) reconciled = self.reconciled;
            if ((mask & 4) != 0) error = self.error;
            if ((mask & 8) != 0) message = self.message;
            return self.copy(ok, reconciled, error, message);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof MainActivity.ShiftStart)) return false;
            MainActivity.ShiftStart o = (MainActivity.ShiftStart) other;
            if (ok != o.ok) return false;
            if (reconciled != o.reconciled) return false;
            if (!Intrinsics.areEqual(error, o.error)) return false;
            if (!Intrinsics.areEqual(message, o.message)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Boolean.hashCode(ok);
            result = result * 31 + Boolean.hashCode(reconciled);
            result = result * 31 + (error != null ? error.hashCode() : 0);
            result = result * 31 + (message != null ? message.hashCode() : 0);
            return result;
        }

        @Override public String toString() {
            return "ShiftStart(ok=" + ok
                + ", reconciled=" + reconciled
                + ", error=" + error
                + ", message=" + message
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.MainActivity.ShiftStart
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public ShiftStart(boolean a0, boolean a1, java.lang.String a2, java.lang.String a3, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, (mask & 2) != 0 ? false : a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3);
        }
    }
}
