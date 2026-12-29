package defpackage;
public final class wj7 {
    public final int a;
    public final int b;

    public wj7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wj7)) {
            return false;
        }
        wj7 wj7Var = (wj7) obj;
        if (this.a != wj7Var.a || this.b != wj7Var.b) {
            return false;
        }
        return true;
    }
}
