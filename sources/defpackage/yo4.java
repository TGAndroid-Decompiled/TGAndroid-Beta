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
public abstract class yo4 {
    public static final oj6 a = new oj6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final goa d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new goa(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((so4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static xo4 b(String str, Context context, List list, int i) {
        xo4 xo4Var;
        int i2;
        Typeface b2;
        oj6 oj6Var = a;
        o3f.a("getFontSync");
        try {
            Typeface typeface = (Typeface) oj6Var.a(str);
            if (typeface != null) {
                xo4Var = new xo4(typeface);
            } else {
                try {
                    dp4 a2 = ro4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        ep4[] ep4VarArr = (ep4[]) list2.get(0);
                        if (ep4VarArr != null && ep4VarArr.length != 0) {
                            int length = ep4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = ep4VarArr[i3].e;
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
                        xo4Var = new xo4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            o4f o4fVar = jac.a;
                            o3f.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = jac.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            ep4[] ep4VarArr2 = (ep4[]) list2.get(0);
                            o4f o4fVar2 = jac.a;
                            o3f.a("TypefaceCompat.createFromFontInfo");
                            b2 = jac.a.b(context, ep4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            oj6Var.b(str, b2);
                            xo4Var = new xo4(b2);
                        } else {
                            xo4Var = new xo4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    xo4Var = new xo4(-1);
                }
            }
            return xo4Var;
        } finally {
            Trace.endSection();
        }
    }
}
