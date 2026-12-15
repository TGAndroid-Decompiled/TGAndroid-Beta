package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class yhc {
    public static final idf a;
    public static final ep6 b;

    static {
        ycf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new idf();
        } else if (i >= 28) {
            a = new bic();
        } else if (i >= 26) {
            a = new bic();
        } else {
            if (i >= 24) {
                if (aic.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new idf();
                }
            }
            a = new idf();
        }
        b = new ep6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r14, defpackage.zr4 r15, android.content.res.Resources r16, int r17, java.lang.String r18, int r19, int r20, defpackage.ir r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yhc.a(android.content.Context, zr4, android.content.res.Resources, int, java.lang.String, int, int, ir):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
