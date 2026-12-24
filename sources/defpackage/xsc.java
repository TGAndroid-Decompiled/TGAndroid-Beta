package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class xsc {
    public static final rqf a;
    public static final wv6 b;

    static {
        iqf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new rqf();
        } else if (i >= 28) {
            a = new atc();
        } else if (i >= 26) {
            a = new atc();
        } else {
            if (i >= 24) {
                if (zsc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new rqf();
                }
            }
            a = new rqf();
        }
        b = new wv6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.zw4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.js r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xsc.a(android.content.Context, zw4, android.content.res.Resources, int, java.lang.String, int, int, js):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
