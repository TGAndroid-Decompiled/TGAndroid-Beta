package defpackage;

import j$.util.Objects;
public final class xm1 implements vm1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final xb6 d;

    public xm1(long j, long j2, boolean z, xb6 xb6Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        tjf.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = xb6Var;
    }

    @Override
    public final gx4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && xm1.class == obj.getClass()) {
                xm1 xm1Var = (xm1) obj;
                if (this.a == xm1Var.a && this.b == xm1Var.b && this.c == xm1Var.c && Objects.equals(this.d, xm1Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int b = (((bgf.b(this.b) + ((bgf.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        xb6 xb6Var = this.d;
        if (xb6Var != null) {
            i = xb6Var.hashCode();
        } else {
            i = 0;
        }
        return b + i;
    }

    public final String toString() {
        Object valueOf;
        String m;
        String str;
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        if (j == -9223372036854775807L) {
            valueOf = "UNSET";
        } else {
            valueOf = Long.valueOf(j);
        }
        sb.append(valueOf);
        long j2 = this.b;
        String str2 = "";
        if (j2 == -9223372036854775807L) {
            m = "";
        } else {
            m = jz6.m(j2, ", endTimeMs=");
        }
        sb.append(m);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        xb6 xb6Var = this.d;
        if (xb6Var != null) {
            str2 = ", title=" + xb6Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(j67 j67Var) {
    }
}
