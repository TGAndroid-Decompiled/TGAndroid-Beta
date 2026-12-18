package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
public class x3g implements Iterable, Serializable {
    public static final x3g c = new x3g(e5g.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = n3g.a;
    }

    public x3g(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        au3.e(le9.l(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof x3g) && j() == ((x3g) obj).j()) {
                if (j() != 0) {
                    if (obj instanceof x3g) {
                        x3g x3gVar = (x3g) obj;
                        int i = this.a;
                        int i2 = x3gVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int j = j();
                            if (j <= x3gVar.j()) {
                                if (j <= x3gVar.j()) {
                                    byte[] bArr = x3gVar.b;
                                    int i3 = 0;
                                    int i4 = 0;
                                    while (i3 < j) {
                                        if (this.b[i3] == bArr[i4]) {
                                            i3++;
                                            i4++;
                                        }
                                    }
                                    return true;
                                }
                                nn6.k(y40.h(j, x3gVar.j(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            hpd.b(j, j());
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

    public byte f(int i) {
        return this.b[i];
    }

    public byte g(int i) {
        return this.b[i];
    }

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int j = j();
            Charset charset = e5g.a;
            int i2 = j;
            for (int i3 = 0; i3 < j; i3++) {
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
        return new n71(this);
    }

    public int j() {
        return this.b.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int j = j();
        if (j() <= 50) {
            concat = uwf.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            x3g x3gVar = new x3g(bArr);
            k(bArr.length);
            concat = uwf.a(x3gVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return y40.k(sb, concat, "\">");
    }
}
