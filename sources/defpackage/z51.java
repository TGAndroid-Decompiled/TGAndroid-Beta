package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class z51 implements Iterable, Serializable {
    public static final z51 c = new z51(pu5.b);
    public static final y51 d;
    public int a = 0;
    public final byte[] b;

    static {
        y51 tffVar;
        if (wj.a()) {
            tffVar = new iof((byte) 14);
        } else {
            tffVar = new tff((byte) 14);
        }
        d = tffVar;
    }

    public z51(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int i(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    dt3.g(m00.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                dt3.g(m00.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            dt3.g(nf4.o(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static z51 j(int i, int i2, byte[] bArr) {
        i(i, i + i2, bArr.length);
        return new z51(d.j(i, i2, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof z51) && size() == ((z51) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof z51) {
                        z51 z51Var = (z51) obj;
                        int i = this.a;
                        int i2 = z51Var.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= z51Var.size()) {
                                if (size <= z51Var.size()) {
                                    byte[] bArr = z51Var.b;
                                    int l = l() + size;
                                    int l2 = l();
                                    int l3 = z51Var.l();
                                    while (l2 < l) {
                                        if (this.b[l2] == bArr[l3]) {
                                            l2++;
                                            l3++;
                                        }
                                    }
                                    return true;
                                }
                                p5d.h(z51Var.size(), jm9.l(size, "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            p5d.c(size, size());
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

    public byte h(int i) {
        return this.b[i];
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
        return new w51(this);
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
        z51 x51Var;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = q5f.a(this);
        } else {
            int i = i(0, 47, size());
            if (i == 0) {
                x51Var = c;
            } else {
                x51Var = new x51(this.b, l(), i);
            }
            concat = q5f.a(x51Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return m00.k(sb, concat, "\">");
    }
}
