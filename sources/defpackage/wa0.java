package defpackage;
public final class wa0 extends uz2 {
    public final String a;
    public final String b;
    public final long c;

    public wa0(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uz2) {
            wa0 wa0Var = (wa0) ((uz2) obj);
            if (this.a.equals(wa0Var.a) && this.b.equals(wa0Var.b) && this.c == wa0Var.c) {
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
        return zo6.r(sb, this.c, "}");
    }
}
