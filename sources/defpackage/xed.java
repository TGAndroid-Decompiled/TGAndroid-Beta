package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class xed implements fmd {
    public transient tcd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            zed zedVar = (zed) this;
            e3 e3Var2 = new e3(zedVar, zedVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        tcd tcdVar = this.a;
        if (tcdVar == null) {
            zed zedVar = (zed) this;
            tcd tcdVar2 = new tcd(zedVar, zedVar.c);
            this.a = tcdVar2;
            return tcdVar2;
        }
        return tcdVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fmd)) {
            return false;
        }
        return a().equals(((xed) ((fmd) obj)).a());
    }

    public final int hashCode() {
        return ((up2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((up2) ((e3) a()).d).toString();
    }
}
