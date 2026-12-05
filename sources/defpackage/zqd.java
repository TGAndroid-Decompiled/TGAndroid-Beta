package defpackage;
public final class zqd extends rqd {
    public final q49 a;

    public zqd(q49 q49Var) {
        this.a = q49Var;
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
        if (obj instanceof zqd) {
            return this.a.equals(((zqd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return wx6.o("Optional.of(", this.a.toString(), ")");
    }
}
