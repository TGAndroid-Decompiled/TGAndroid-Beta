package defpackage;
public abstract class w5e {
    public static final int a(rt rtVar, Object obj, int i) {
        int i2 = rtVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = st3.a(i2, i, rtVar.a);
            if (a < 0 || ry5.a(obj, rtVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && rtVar.a[i3] == i) {
                if (ry5.a(obj, rtVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && rtVar.a[i4] == i; i4--) {
                if (ry5.a(obj, rtVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            vg.b();
            return 0;
        }
    }
}
