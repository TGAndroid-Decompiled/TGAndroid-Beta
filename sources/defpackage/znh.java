package defpackage;

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class znh implements Iterable, Serializable {
    public static final znh c = new znh(iqh.a);
    public int a = 0;
    public final byte[] b;

    static {
        int i = lmh.a;
    }

    public znh(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int n(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    lq3.d(c50.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                lq3.d(c50.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            lq3.d(of4.q(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static znh o(int i, byte[] bArr) {
        n(0, i, bArr.length);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return new znh(bArr2);
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof znh) && k() == ((znh) obj).k()) {
                if (k() != 0) {
                    if (obj instanceof znh) {
                        znh znhVar = (znh) obj;
                        int i = this.a;
                        int i2 = znhVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int k = k();
                            if (k <= znhVar.k()) {
                                if (k <= znhVar.k()) {
                                    byte[] bArr = znhVar.b;
                                    int h = h() + k;
                                    int h2 = h();
                                    int h3 = znhVar.h();
                                    while (h2 < h) {
                                        if (this.b[h2] == bArr[h3]) {
                                            h2++;
                                            h3++;
                                        }
                                    }
                                    return true;
                                }
                                qf6.j(c50.h(k, znhVar.k(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            scg.b(k, k());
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
        return 0;
    }

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int k = k();
            int h = h();
            byte[] bArr = iqh.a;
            int i2 = k;
            for (int i3 = h; i3 < h + k; i3++) {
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
        return new s61(this);
    }

    public int k() {
        return this.b.length;
    }

    public void l(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public final ByteArrayInputStream m() {
        return new ByteArrayInputStream(this.b, h(), k());
    }

    public final byte[] p() {
        int k = k();
        if (k == 0) {
            return iqh.a;
        }
        byte[] bArr = new byte[k];
        l(k, bArr);
        return bArr;
    }

    public final String toString() {
        znh jnhVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int k = k();
        if (k() <= 50) {
            concat = ali.a(this);
        } else {
            int n = n(0, 47, k());
            if (n == 0) {
                jnhVar = c;
            } else {
                jnhVar = new jnh(this.b, h(), n);
            }
            concat = ali.a(jnhVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(k);
        sb.append(" contents=\"");
        return c50.k(sb, concat, "\">");
    }
}
