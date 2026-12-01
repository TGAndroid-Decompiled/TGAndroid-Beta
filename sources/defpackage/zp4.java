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
public abstract class zp4 {
    public static final pl6 a = new pl6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final vqa d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new vqa(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((tp4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static yp4 b(String str, Context context, List list, int i) {
        yp4 yp4Var;
        int i2;
        Typeface b2;
        pl6 pl6Var = a;
        e7f.a("getFontSync");
        try {
            Typeface typeface = (Typeface) pl6Var.a(str);
            if (typeface != null) {
                yp4Var = new yp4(typeface);
            } else {
                try {
                    eq4 a2 = sp4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        fq4[] fq4VarArr = (fq4[]) list2.get(0);
                        if (fq4VarArr != null && fq4VarArr.length != 0) {
                            int length = fq4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = fq4VarArr[i3].e;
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
                        yp4Var = new yp4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            p7f p7fVar = xcc.a;
                            e7f.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = xcc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            fq4[] fq4VarArr2 = (fq4[]) list2.get(0);
                            p7f p7fVar2 = xcc.a;
                            e7f.a("TypefaceCompat.createFromFontInfo");
                            b2 = xcc.a.b(context, fq4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            pl6Var.b(str, b2);
                            yp4Var = new yp4(b2);
                        } else {
                            yp4Var = new yp4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    yp4Var = new yp4(-1);
                }
            }
            return yp4Var;
        } finally {
            Trace.endSection();
        }
    }
}
