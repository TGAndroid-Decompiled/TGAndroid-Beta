package defpackage;

import java.util.Comparator;
public abstract class wp2 {
    public static final up2 a = new Object();
    public static final vp2 b = new vp2(-1);
    public static final vp2 c = new vp2(1);

    public wp2 a(int i, int i2) {
        return up2.g(Integer.compare(i, i2));
    }

    public wp2 b(long j, long j2) {
        return up2.g(Long.compare(j, j2));
    }

    public wp2 c(Object obj, Object obj2, Comparator comparator) {
        return up2.g(comparator.compare(obj, obj2));
    }

    public wp2 d(boolean z, boolean z2) {
        return up2.g(Boolean.compare(z, z2));
    }

    public wp2 e(boolean z, boolean z2) {
        return up2.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}
