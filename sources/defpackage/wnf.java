package defpackage;

import java.util.Arrays;
public final class wnf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public wnf(rn2 rn2Var) {
        this.a = (Boolean) rn2Var.b;
        this.b = (Boolean) rn2Var.c;
        this.c = (Boolean) rn2Var.d;
        this.d = (Boolean) rn2Var.e;
        this.e = (Boolean) rn2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wnf)) {
            return false;
        }
        wnf wnfVar = (wnf) obj;
        if (q1f.a(this.a, wnfVar.a) && q1f.a(this.b, wnfVar.b) && q1f.a(this.c, wnfVar.c) && q1f.a(this.d, wnfVar.d) && q1f.a(this.e, wnfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
