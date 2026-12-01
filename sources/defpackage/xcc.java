package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class xcc {
    public static final p7f a;
    public static final pl6 b;

    static {
        e7f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new p7f();
        } else if (i >= 28) {
            a = new adc();
        } else if (i >= 26) {
            a = new adc();
        } else {
            if (i >= 24) {
                if (zcc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new p7f();
                }
            }
            a = new p7f();
        }
        b = new pl6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.aq4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.hq r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xcc.a(android.content.Context, aq4, android.content.res.Resources, int, java.lang.String, int, int, hq):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
