package defpackage;
public final class z7a {
    public static final z7a c = new z7a(0, 0);
    public final long a;
    public final long b;

    public z7a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z7a.class == obj.getClass()) {
            z7a z7aVar = (z7a) obj;
            if (this.a == z7aVar.a && this.b == z7aVar.b) {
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
        return d37.p(sb, this.b, "]");
    }
}
