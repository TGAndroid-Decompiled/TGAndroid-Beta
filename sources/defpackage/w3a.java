package defpackage;
public final class w3a {
    public static final w3a c = new w3a(0, 0);
    public final long a;
    public final long b;

    public w3a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w3a.class == obj.getClass()) {
            w3a w3aVar = (w3a) obj;
            if (this.a == w3aVar.a && this.b == w3aVar.b) {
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
        return rw6.q(sb, this.b, "]");
    }
}
