package defpackage;
public final class yjg extends pjg {
    public final f89 a;

    public yjg(f89 f89Var) {
        this.a = f89Var;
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
        if (obj instanceof yjg) {
            return this.a.equals(((yjg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return zt6.o("Optional.of(", this.a.toString(), ")");
    }
}
