package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
public class xfi implements Iterable, Serializable {
    public static final xfi c = new xfi(ehi.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = nfi.a;
    }

    public xfi(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        as3.f(emb.j(i, "End index: 47 >= "));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof xfi) && h() == ((xfi) obj).h()) {
                if (h() != 0) {
                    if (obj instanceof xfi) {
                        xfi xfiVar = (xfi) obj;
                        int i = this.a;
                        int i2 = xfiVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int h = h();
                            if (h <= xfiVar.h()) {
                                if (h <= xfiVar.h()) {
                                    byte[] bArr = xfiVar.b;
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
                                ji6.l(h50.h(h, xfiVar.h(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            i1g.b(h, h());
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
            Charset charset = ehi.a;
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
        return new d71(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h = h();
        if (h() <= 50) {
            concat = aai.a(this);
        } else {
            k(h());
            byte[] bArr = this.b;
            xfi xfiVar = new xfi(bArr);
            k(bArr.length);
            concat = aai.a(xfiVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h);
        sb.append(" contents=\"");
        return h50.k(sb, concat, "\">");
    }
}
