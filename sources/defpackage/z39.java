package defpackage;

import java.util.Arrays;
public final class z39 extends zx5 {
    public final String b;
    public final byte[] c;

    public z39(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && z39.class == obj.getClass()) {
                z39 z39Var = (z39) obj;
                if (this.b.equals(z39Var.b) && Arrays.equals(this.c, z39Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + sw2.k(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
