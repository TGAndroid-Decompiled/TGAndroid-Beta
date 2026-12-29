package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class x0h implements Iterable, Serializable {
    public static final x0h c = new x0h(f9h.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = dyg.a;
    }

    public x0h(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    bs3.d(h50.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                bs3.d(h50.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            bs3.d(sh4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static x0h l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new x0h(bArr2);
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof x0h) && h() == ((x0h) obj).h()) {
                if (h() != 0) {
                    if (obj instanceof x0h) {
                        x0h x0hVar = (x0h) obj;
                        int i = this.a;
                        int i2 = x0hVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int h = h();
                            if (h <= x0hVar.h()) {
                                if (h <= x0hVar.h()) {
                                    byte[] bArr = x0hVar.b;
                                    int i3 = 0;
                                    int i4 = 0;
                                    while (i3 < h) {
                                        if (this.b[i3] == bArr[i4]) {
                                            i3++;
                                            i4++;
                                        }
                                    }
                                    return true;
                                }
                                ej6.j(h50.h(h, x0hVar.h(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            i3g.c(h, h());
                            return false;
                        }
                    } else {
                        return obj.equals(this);
                    }
                } else {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public byte g(int i) {
        return this.b[i];
    }

    public int h() {
        return this.b.length;
    }

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int h = h();
            int i2 = h;
            for (int i3 = 0; i3 < h; i3++) {
                i2 = (i2 * 31) + this.b[i3];
            }
            if (i2 == 0) {
                i2 = 1;
            }
            this.a = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final Iterator iterator() {
        return new e71(this);
    }

    public final String toString() {
        x0h c0hVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h = h();
        if (h() <= 50) {
            concat = rbi.a(this);
        } else {
            int k = k(0, 47, h());
            if (k == 0) {
                c0hVar = c;
            } else {
                c0hVar = new c0h(k, this.b);
            }
            concat = rbi.a(c0hVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h);
        sb.append(" contents=\"");
        return h50.k(sb, concat, "\">");
    }
}
