package defpackage;
public final class zj7 {
    public final int a;
    public final int b;

    public zj7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zj7)) {
            return false;
        }
        zj7 zj7Var = (zj7) obj;
        if (this.a != zj7Var.a || this.b != zj7Var.b) {
            return false;
        }
        return true;
    }
}
