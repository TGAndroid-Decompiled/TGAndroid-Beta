package defpackage;

import android.os.Build;
public abstract class yx5 {
    public static final n16 a;

    static {
        n16 t;
        if (Build.VERSION.SDK_INT < 32) {
            t = n16.p(4, 12, 252, 6396, 4);
        } else {
            t = n16.t(12, 252, 6396, 4, 3145980, 82172, 737532, 9126140, 33904892, 202070268, 744444, 67108860, 743676, 3152124, 88316, 81980, 205215996, 3890172);
        }
        a = t;
    }
}
