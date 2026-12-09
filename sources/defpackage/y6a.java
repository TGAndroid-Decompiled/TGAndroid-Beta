package defpackage;
public final class y6a {
    public static final y6a c = new y6a(0, 0);
    public final long a;
    public final long b;

    public y6a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y6a.class == obj.getClass()) {
            y6a y6aVar = (y6a) obj;
            if (this.a == y6aVar.a && this.b == y6aVar.b) {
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
        return j07.p(sb, this.b, "]");
    }
}
