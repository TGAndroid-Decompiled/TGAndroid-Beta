package defpackage;
public abstract class yce {
    public static final int a(tt ttVar, Object obj, int i) {
        int i2 = ttVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = fw3.a(i2, i, ttVar.a);
            if (a < 0 || j36.a(obj, ttVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && ttVar.a[i3] == i) {
                if (j36.a(obj, ttVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && ttVar.a[i4] == i; i4--) {
                if (j36.a(obj, ttVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            wg.b();
            return 0;
        }
    }
}
