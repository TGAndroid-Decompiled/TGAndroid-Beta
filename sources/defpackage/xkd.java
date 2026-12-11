package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class xkd implements isd {
    public transient tid a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            ald aldVar = (ald) this;
            e3 e3Var2 = new e3(aldVar, aldVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        tid tidVar = this.a;
        if (tidVar == null) {
            ald aldVar = (ald) this;
            tid tidVar2 = new tid(aldVar, aldVar.c);
            this.a = tidVar2;
            return tidVar2;
        }
        return tidVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof isd)) {
            return false;
        }
        return a().equals(((xkd) ((isd) obj)).a());
    }

    public final int hashCode() {
        return ((kr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((kr2) ((e3) a()).d).toString();
    }
}
