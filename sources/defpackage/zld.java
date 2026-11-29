package defpackage;
public final class zld extends rld {
    public final m09 a;

    public zld(m09 m09Var) {
        this.a = m09Var;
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
        if (obj instanceof zld) {
            return this.a.equals(((zld) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return te4.y("Optional.of(", this.a.toString(), ")");
    }
}
