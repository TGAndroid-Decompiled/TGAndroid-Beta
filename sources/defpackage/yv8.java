package defpackage;

import java.util.Arrays;
public final class yv8 extends js5 {
    public final String b;
    public final byte[] c;

    public yv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && yv8.class == obj.getClass()) {
                yv8 yv8Var = (yv8) obj;
                if (this.b.equals(yv8Var.b) && Arrays.equals(this.c, yv8Var.c)) {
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
