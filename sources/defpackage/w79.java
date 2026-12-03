package defpackage;
public final class w79 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public w79(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final w79 a(w79 w79Var, String str) {
        w79 w79Var2;
        long j;
        String c = z8f.c(str, this.c);
        if (w79Var != null) {
            long j2 = w79Var.b;
            if (c.equals(z8f.c(str, w79Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    w79Var2 = null;
                    if (j5 + j3 == w79Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new w79(j5, j4, c);
                    }
                } else {
                    w79Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = w79Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new w79(j6, j4, c);
                    }
                }
                return w79Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w79.class == obj.getClass()) {
            w79 w79Var = (w79) obj;
            if (this.a == w79Var.a && this.b == w79Var.b && this.c.equals(w79Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.d;
        if (i == 0) {
            int hashCode = this.c.hashCode() + ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31);
            this.d = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.c);
        sb.append(", start=");
        sb.append(this.a);
        sb.append(", length=");
        return my6.p(sb, this.b, ")");
    }
}
