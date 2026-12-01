package defpackage;

import java.util.Arrays;
public final class z6c {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public z6c(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && z6c.class == obj.getClass()) {
                z6c z6cVar = (z6c) obj;
                if (this.a == z6cVar.a && this.c == z6cVar.c && this.d == z6cVar.d && Arrays.equals(this.b, z6cVar.b)) {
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
