package defpackage;
public final class zp7 {
    public final int a;
    public final int b;

    public zp7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zp7)) {
            return false;
        }
        zp7 zp7Var = (zp7) obj;
        if (this.a != zp7Var.a || this.b != zp7Var.b) {
            return false;
        }
        return true;
    }
}
