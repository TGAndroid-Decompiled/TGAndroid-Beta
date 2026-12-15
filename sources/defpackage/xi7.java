package defpackage;
public final class xi7 {
    public final int a;
    public final int b;

    public xi7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xi7)) {
            return false;
        }
        xi7 xi7Var = (xi7) obj;
        if (this.a != xi7Var.a || this.b != xi7Var.b) {
            return false;
        }
        return true;
    }
}
