package defpackage;
public final class xo8 {
    public final io4 a;

    public xo8(io4 io4Var) {
        this.a = io4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xo8)) {
            return false;
        }
        return this.a.equals(((xo8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
