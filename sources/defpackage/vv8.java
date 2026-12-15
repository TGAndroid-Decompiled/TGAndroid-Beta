package defpackage;

import java.util.Arrays;
public final class vv8 extends gs5 {
    public final String b;
    public final byte[] c;

    public vv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && vv8.class == obj.getClass()) {
                vv8 vv8Var = (vv8) obj;
                if (this.b.equals(vv8Var.b) && Arrays.equals(this.c, vv8Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + zu2.h(527, 31, this.b);
    }

    @Override
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
