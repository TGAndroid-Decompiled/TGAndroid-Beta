package defpackage;

import java.util.Arrays;
public final class wi7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof wi7)) {
            return false;
        }
        wi7 wi7Var = (wi7) obj;
        if (this.a != wi7Var.a || this.b != wi7Var.b || !Arrays.equals(this.c, wi7Var.c)) {
            return false;
        }
        return true;
    }
}
