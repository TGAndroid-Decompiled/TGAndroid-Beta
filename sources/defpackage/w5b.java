package defpackage;
public final class w5b {
    public static final w5b c = new w5b(-1, -1);
    public final int a;
    public final int b;

    static {
        new w5b(0, 0);
        String str = ghe.a;
    }

    public w5b(int i, int i2) {
        boolean z;
        if ((i != -1 && i < 0) || (i2 != -1 && i2 < 0)) {
            z = false;
        } else {
            z = true;
        }
        i4h.f(z);
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof w5b) {
            w5b w5bVar = (w5b) obj;
            if (this.a == w5bVar.a && this.b == w5bVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        return this.b ^ ((i << 16) | (i >>> 16));
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }
}
