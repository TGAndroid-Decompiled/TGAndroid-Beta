package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class zkg implements gsg {
    public transient yig a;
    public transient f3 b;

    public final Map a() {
        f3 f3Var = this.b;
        if (f3Var == null) {
            blg blgVar = (blg) this;
            f3 f3Var2 = new f3(blgVar, blgVar.c, (byte) 2);
            this.b = f3Var2;
            return f3Var2;
        }
        return f3Var;
    }

    public final Set b() {
        yig yigVar = this.a;
        if (yigVar == null) {
            blg blgVar = (blg) this;
            yig yigVar2 = new yig(blgVar, blgVar.c);
            this.a = yigVar2;
            return yigVar2;
        }
        return yigVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gsg)) {
            return false;
        }
        return a().equals(((zkg) ((gsg) obj)).a());
    }

    public final int hashCode() {
        return ((sp2) ((f3) a()).d).hashCode();
    }

    public final String toString() {
        return ((sp2) ((f3) a()).d).toString();
    }
}
