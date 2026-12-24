package defpackage;

import j$.util.Objects;
public final class zm1 implements xm1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final ac6 d;

    public zm1(long j, long j2, boolean z, ac6 ac6Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        alf.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = ac6Var;
    }

    @Override
    public final ix4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zm1.class == obj.getClass()) {
                zm1 zm1Var = (zm1) obj;
                if (this.a == zm1Var.a && this.b == zm1Var.b && this.c == zm1Var.c && Objects.equals(this.d, zm1Var.d)) {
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
        int b = (((ghf.b(this.b) + ((ghf.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        ac6 ac6Var = this.d;
        if (ac6Var != null) {
            i = ac6Var.hashCode();
        } else {
            i = 0;
        }
        return b + i;
    }

    public final String toString() {
        Object valueOf;
        String l;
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
            l = "";
        } else {
            l = yz6.l(j2, ", endTimeMs=");
        }
        sb.append(l);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        ac6 ac6Var = this.d;
        if (ac6Var != null) {
            str2 = ", title=" + ac6Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(y67 y67Var) {
    }
}
