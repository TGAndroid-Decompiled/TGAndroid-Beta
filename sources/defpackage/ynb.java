package defpackage;

import java.util.Arrays;
public final class ynb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public ynb(r10 r10Var) {
        this.a = r10Var.a;
        this.b = r10Var.b;
        this.c = r10Var.c;
    }

    public final urf a() {
        mo2 mo2Var = new mo2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        mo2Var.b = bool;
        mo2Var.c = Boolean.valueOf(this.a);
        mo2Var.d = Boolean.valueOf(this.b);
        mo2Var.e = bool;
        mo2Var.f = Boolean.valueOf(this.c);
        return new urf(mo2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ynb) {
                ynb ynbVar = (ynb) obj;
                if (this.a == ynbVar.a && this.b == ynbVar.b && this.c == ynbVar.c && x5f.a(null, null)) {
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
