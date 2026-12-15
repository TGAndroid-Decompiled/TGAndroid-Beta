package defpackage;

import java.util.Arrays;
public final class wv8 extends hs5 {
    public final String b;
    public final byte[] c;

    public wv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && wv8.class == obj.getClass()) {
                wv8 wv8Var = (wv8) obj;
                if (this.b.equals(wv8Var.b) && Arrays.equals(this.c, wv8Var.c)) {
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
