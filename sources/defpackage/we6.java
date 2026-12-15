package defpackage;
public final class we6 {
    public final Object a;
    public w41 b = new w41();
    public boolean c;
    public boolean d;

    public we6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && we6.class == obj.getClass()) {
            return this.a.equals(((we6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
