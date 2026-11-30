package defpackage;

import java.util.Comparator;
public abstract class zp2 {
    public static final xp2 a = new Object();
    public static final yp2 b = new yp2(-1);
    public static final yp2 c = new yp2(1);

    public zp2 a(int i, int i2) {
        return xp2.f(Integer.compare(i, i2));
    }

    public zp2 b(Object obj, Object obj2, Comparator comparator) {
        return xp2.f(comparator.compare(obj, obj2));
    }

    public zp2 c(boolean z, boolean z2) {
        return xp2.f(Boolean.compare(z, z2));
    }

    public zp2 d(boolean z, boolean z2) {
        return xp2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}
