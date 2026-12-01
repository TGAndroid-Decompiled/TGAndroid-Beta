package defpackage;

import java.util.Arrays;
public final class w6c {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    public w6c(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && w6c.class == obj.getClass()) {
                w6c w6cVar = (w6c) obj;
                if (this.a == w6cVar.a && this.c == w6cVar.c && this.d == w6cVar.d && Arrays.equals(this.b, w6cVar.b)) {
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
