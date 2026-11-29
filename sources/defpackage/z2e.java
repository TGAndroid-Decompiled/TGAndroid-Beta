package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
public class z2e implements Iterable, Serializable {
    public static final z2e c = new z2e(ibe.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = e0e.a;
    }

    public z2e(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    et3.g(b10.h(i, i2, "Beginning index larger than ending index: ", ", "));
                    return 0;
                }
                et3.g(b10.h(i2, i3, "End index: ", " >= "));
                return 0;
            }
            et3.g(te4.n(i, "Beginning index: ", " < 0"));
            return 0;
        }
        return i4;
    }

    public static z2e l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new z2e(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof z2e) && j() == ((z2e) obj).j()) {
                if (j() != 0) {
                    if (obj instanceof z2e) {
                        z2e z2eVar = (z2e) obj;
                        int i = this.a;
                        int i2 = z2eVar.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int j = j();
                            if (j <= z2eVar.j()) {
                                if (j <= z2eVar.j()) {
                                    byte[] bArr = z2eVar.b;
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
                                no5.i(b10.h(j, z2eVar.j(), "Ran off end of other: 0, ", ", "));
                                return false;
                            }
                            w3d.c(j, j());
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
            int j = j();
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

    public byte i(int i) {
        return this.b[i];
    }

    @Override
    public final Iterator iterator() {
        return new k61(this);
    }

    public int j() {
        return this.b.length;
    }

    public final String toString() {
        z2e e2eVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int j = j();
        if (j() <= 50) {
            concat = jaf.a(this);
        } else {
            int k = k(0, 47, j());
            if (k == 0) {
                e2eVar = c;
            } else {
                e2eVar = new e2e(k, this.b);
            }
            concat = jaf.a(e2eVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return b10.k(sb, concat, "\">");
    }
}
