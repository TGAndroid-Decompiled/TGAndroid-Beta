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
public abstract class yw4 {
    public static final wv6 a = new wv6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final f5b d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new f5b(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((sw4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static xw4 b(String str, Context context, List list, int i) {
        xw4 xw4Var;
        int i2;
        Typeface b2;
        wv6 wv6Var = a;
        iqf.a("getFontSync");
        try {
            Typeface typeface = (Typeface) wv6Var.a(str);
            if (typeface != null) {
                xw4Var = new xw4(typeface);
            } else {
                try {
                    dx4 a2 = rw4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        ex4[] ex4VarArr = (ex4[]) list2.get(0);
                        if (ex4VarArr != null && ex4VarArr.length != 0) {
                            int length = ex4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = ex4VarArr[i3].e;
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
                        xw4Var = new xw4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            rqf rqfVar = xsc.a;
                            iqf.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = xsc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            ex4[] ex4VarArr2 = (ex4[]) list2.get(0);
                            rqf rqfVar2 = xsc.a;
                            iqf.a("TypefaceCompat.createFromFontInfo");
                            b2 = xsc.a.b(context, ex4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            wv6Var.b(str, b2);
                            xw4Var = new xw4(b2);
                        } else {
                            xw4Var = new xw4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    xw4Var = new xw4(-1);
                }
            }
            return xw4Var;
        } finally {
            Trace.endSection();
        }
    }
}
