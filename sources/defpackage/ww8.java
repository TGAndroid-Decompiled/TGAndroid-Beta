package defpackage;
public final class ww8 {
    public final at4 a;

    public ww8(at4 at4Var) {
        this.a = at4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ww8)) {
            return false;
        }
        return this.a.equals(((ww8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
