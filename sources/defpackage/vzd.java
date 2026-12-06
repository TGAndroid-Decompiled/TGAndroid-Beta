package defpackage;
public abstract class vzd {
    public static final int a(kt ktVar, Object obj, int i) {
        int i2 = ktVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = ws3.a(i2, i, ktVar.a);
            if (a < 0 || dw5.a(obj, ktVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && ktVar.a[i3] == i) {
                if (dw5.a(obj, ktVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && ktVar.a[i4] == i; i4--) {
                if (dw5.a(obj, ktVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            pg.b();
            return 0;
        }
    }
}
