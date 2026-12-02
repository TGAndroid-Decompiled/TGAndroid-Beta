package defpackage;
public final class x79 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public x79(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final x79 a(x79 x79Var, String str) {
        x79 x79Var2;
        long j;
        String c = a9f.c(str, this.c);
        if (x79Var != null) {
            long j2 = x79Var.b;
            if (c.equals(a9f.c(str, x79Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    x79Var2 = null;
                    if (j5 + j3 == x79Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new x79(j5, j4, c);
                    }
                } else {
                    x79Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = x79Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new x79(j6, j4, c);
                    }
                }
                return x79Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x79.class == obj.getClass()) {
            x79 x79Var = (x79) obj;
            if (this.a == x79Var.a && this.b == x79Var.b && this.c.equals(x79Var.c)) {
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
        return ny6.p(sb, this.b, ")");
    }
}
