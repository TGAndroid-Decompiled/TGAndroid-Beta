package defpackage;
public final class xpf extends ppf {
    public final mf9 a;

    public xpf(mf9 mf9Var) {
        this.a = mf9Var;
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
        if (obj instanceof xpf) {
            return this.a.equals(((xpf) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return qz6.n("Optional.of(", this.a.toString(), ")");
    }
}
