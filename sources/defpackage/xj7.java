package defpackage;

import java.util.Arrays;
public final class xj7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof xj7)) {
            return false;
        }
        xj7 xj7Var = (xj7) obj;
        if (this.a != xj7Var.a || this.b != xj7Var.b || !Arrays.equals(this.c, xj7Var.c)) {
            return false;
        }
        return true;
    }
}
