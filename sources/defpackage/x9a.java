package defpackage;
public final class x9a {
    public static final x9a c = new x9a(0, 0);
    public final long a;
    public final long b;

    public x9a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x9a.class == obj.getClass()) {
            x9a x9aVar = (x9a) obj;
            if (this.a == x9aVar.a && this.b == x9aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[timeUs=");
        sb.append(this.a);
        sb.append(", position=");
        return j47.p(sb, this.b, "]");
    }
}
