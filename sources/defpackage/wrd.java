package defpackage;
public final class wrd extends ord {
    public final i69 a;

    public wrd(i69 i69Var) {
        this.a = i69Var;
    }

    @Override
    public final Object a() {
        return this.a;
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wrd) {
            return this.a.equals(((wrd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return bh4.y("Optional.of(", this.a.toString(), ")");
    }
}
