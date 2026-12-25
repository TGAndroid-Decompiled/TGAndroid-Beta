package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public abstract class ww4 {
    public static final tv6 a = new tv6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final f4b d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new f4b(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((qw4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static vw4 b(String str, Context context, List list, int i) {
        vw4 vw4Var;
        int i2;
        Typeface b2;
        tv6 tv6Var = a;
        bpf.a("getFontSync");
        try {
            Typeface typeface = (Typeface) tv6Var.a(str);
            if (typeface != null) {
                vw4Var = new vw4(typeface);
            } else {
                try {
                    bx4 a2 = pw4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        cx4[] cx4VarArr = (cx4[]) list2.get(0);
                        if (cx4VarArr != null && cx4VarArr.length != 0) {
                            int length = cx4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = cx4VarArr[i3].e;
                                    if (i4 != 0) {
                                        if (i4 >= 0) {
                                            i2 = i4;
                                        }
                                    } else {
                                        i3++;
                                    }
                                } else {
                                    i2 = 0;
                                    break;
                                }
                            }
                            i2 = -3;
                        } else {
                            i2 = 1;
                        }
                    }
                    if (i2 != 0) {
                        vw4Var = new vw4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            jpf jpfVar = orc.a;
                            bpf.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = orc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            cx4[] cx4VarArr2 = (cx4[]) list2.get(0);
                            jpf jpfVar2 = orc.a;
                            bpf.a("TypefaceCompat.createFromFontInfo");
                            b2 = orc.a.b(context, cx4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            tv6Var.b(str, b2);
                            vw4Var = new vw4(b2);
                        } else {
                            vw4Var = new vw4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    vw4Var = new vw4(-1);
                }
            }
            return vw4Var;
        } finally {
            Trace.endSection();
        }
    }
}
