package defpackage;
public final class w7a {
    public static final w7a c = new w7a(0, 0);
    public final long a;
    public final long b;

    public w7a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w7a.class == obj.getClass()) {
            w7a w7aVar = (w7a) obj;
            if (this.a == w7aVar.a && this.b == w7aVar.b) {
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
        return a37.p(sb, this.b, "]");
    }
}
