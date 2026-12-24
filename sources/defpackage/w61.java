package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class w61 implements Iterable, Serializable {
    public static final w61 c = new w61(my5.b);
    public static final v61 d;
    public int a = 0;
    public final byte[] b;

    static {
        v61 qofVar;
        if (rk.a()) {
            qofVar = new gxf((byte) 14);
        } else {
            qofVar = new qof((byte) 14);
        }
        d = qofVar;
    }

    public w61(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int i(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    xu3.e(o40.i(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                xu3.e(o40.i(i2, i3, "End index: ", " >= "));
                return 0;
            }
            xu3.e(ho4.n(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static w61 j(int i, int i2, byte[] bArr) {
        i(i, i + i2, bArr.length);
        return new w61(d.f(i, i2, bArr));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof w61) && size() == ((w61) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof w61) {
                        w61 w61Var = (w61) obj;
                        int i = this.a;
                        int i2 = w61Var.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= w61Var.size()) {
                                if (size <= w61Var.size()) {
                                    byte[] bArr = w61Var.b;
                                    int l = l() + size;
                                    int l2 = l();
                                    int l3 = w61Var.l();
                                    while (l2 < l) {
                                        if (this.b[l2] == bArr[l3]) {
                                            l2++;
                                            l3++;
                                        }
                                    }
                                    return true;
                                }
                                hed.e(w61Var.size(), nu9.m(size, "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            tsf.b(size, size());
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

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int size = size();
            int l = l();
            int i2 = size;
            for (int i3 = l; i3 < l + size; i3++) {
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
        return new t61(this);
    }

    public void k(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public int l() {
        return 0;
    }

    public byte m(int i) {
        return this.b[i];
    }

    public int size() {
        return this.b.length;
    }

    public final String toString() {
        w61 u61Var;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = pef.a(this);
        } else {
            int i = i(0, 47, size());
            if (i == 0) {
                u61Var = c;
            } else {
                u61Var = new u61(this.b, l(), i);
            }
            concat = pef.a(u61Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return o40.l(sb, concat, "\">");
    }
}
