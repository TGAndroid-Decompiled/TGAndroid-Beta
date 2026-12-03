package defpackage;

import java.util.Arrays;
public final class zjb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public zjb(h10 h10Var) {
        this.a = h10Var.a;
        this.b = h10Var.b;
        this.c = h10Var.c;
    }

    public final vnf a() {
        rn2 rn2Var = new rn2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        rn2Var.b = bool;
        rn2Var.c = Boolean.valueOf(this.a);
        rn2Var.d = Boolean.valueOf(this.b);
        rn2Var.e = bool;
        rn2Var.f = Boolean.valueOf(this.c);
        return new vnf(rn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof zjb) {
                zjb zjbVar = (zjb) obj;
                if (this.a == zjbVar.a && this.b == zjbVar.b && this.c == zjbVar.c && p1f.a(null, null)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
