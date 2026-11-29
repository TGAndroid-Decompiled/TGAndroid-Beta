package defpackage;
public final class z90 extends s03 {
    public final String a;
    public final String b;
    public final long c;

    public z90(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s03) {
            z90 z90Var = (z90) ((s03) obj);
            if (this.a.equals(z90Var.a) && this.b.equals(z90Var.b) && this.c == z90Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.c;
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Signal{name=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", address=");
        return ow6.p(sb, this.c, "}");
    }
}
