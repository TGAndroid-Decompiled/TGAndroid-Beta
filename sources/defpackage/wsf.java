package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class wsf implements sod {
    public transient gbf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            dtf dtfVar = (dtf) this;
            e3 e3Var2 = new e3(dtfVar, dtfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        gbf gbfVar = this.a;
        if (gbfVar == null) {
            dtf dtfVar = (dtf) this;
            gbf gbfVar2 = new gbf(dtfVar, dtfVar.c);
            this.a = gbfVar2;
            return gbfVar2;
        }
        return gbfVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sod)) {
            return false;
        }
        return a().equals(((wsf) ((sod) obj)).a());
    }

    public final int hashCode() {
        return ((br2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((br2) ((e3) a()).d).toString();
    }
}
