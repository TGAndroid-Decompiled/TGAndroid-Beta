package defpackage;

import java.util.Arrays;
public final class y5e {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public y5e(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && y5e.class == obj.getClass()) {
                y5e y5eVar = (y5e) obj;
                if (this.a == y5eVar.a && this.c == y5eVar.c && this.d == y5eVar.d && Arrays.equals(this.b, y5eVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}
