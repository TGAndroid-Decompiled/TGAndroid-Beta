package defpackage;

import java.util.Arrays;
public final class zkd {
    public final hp a;
    public final vb4 b;

    public zkd(hp hpVar, vb4 vb4Var) {
        this.a = hpVar;
        this.b = vb4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zkd) {
            zkd zkdVar = (zkd) obj;
            if (p9f.a(this.a, zkdVar.a) && p9f.a(this.b, zkdVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        xq4 xq4Var = new xq4(this);
        xq4Var.l(this.a, "key");
        xq4Var.l(this.b, "feature");
        return xq4Var.toString();
    }
}
