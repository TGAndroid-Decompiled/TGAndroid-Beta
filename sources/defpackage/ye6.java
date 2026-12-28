package defpackage;
public final class ye6 {
    public final Object a;
    public e51 b = new e51();
    public boolean c;
    public boolean d;

    public ye6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ye6.class == obj.getClass()) {
            return this.a.equals(((ye6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
