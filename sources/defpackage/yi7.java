package defpackage;

import java.util.Arrays;
public final class yi7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof yi7)) {
            return false;
        }
        yi7 yi7Var = (yi7) obj;
        if (this.a != yi7Var.a || this.b != yi7Var.b || !Arrays.equals(this.c, yi7Var.c)) {
            return false;
        }
        return true;
    }
}
