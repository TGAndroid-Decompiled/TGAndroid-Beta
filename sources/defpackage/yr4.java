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
public abstract class yr4 {
    public static final ep6 a = new ep6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final mva d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new mva(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((sr4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static xr4 b(String str, Context context, List list, int i) {
        xr4 xr4Var;
        int i2;
        Typeface b2;
        ep6 ep6Var = a;
        ycf.a("getFontSync");
        try {
            Typeface typeface = (Typeface) ep6Var.a(str);
            if (typeface != null) {
                xr4Var = new xr4(typeface);
            } else {
                try {
                    ds4 a2 = rr4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        es4[] es4VarArr = (es4[]) list2.get(0);
                        if (es4VarArr != null && es4VarArr.length != 0) {
                            int length = es4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = es4VarArr[i3].e;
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
                        xr4Var = new xr4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            idf idfVar = yhc.a;
                            ycf.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = yhc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            es4[] es4VarArr2 = (es4[]) list2.get(0);
                            idf idfVar2 = yhc.a;
                            ycf.a("TypefaceCompat.createFromFontInfo");
                            b2 = yhc.a.b(context, es4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            ep6Var.b(str, b2);
                            xr4Var = new xr4(b2);
                        } else {
                            xr4Var = new xr4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    xr4Var = new xr4(-1);
                }
            }
            return xr4Var;
        } finally {
            Trace.endSection();
        }
    }
}
