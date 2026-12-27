package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class wdf implements yi0 {
    public final sb5 a;
    public final gq b;
    public yu5 c;
    public Set d;
    public boolean e;
    public final bc5 f;

    public wdf(bc5 bc5Var, sb5 sb5Var, gq gqVar) {
        Objects.requireNonNull(bc5Var);
        this.f = bc5Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = sb5Var;
        this.b = gqVar;
    }

    @Override
    public final void a(nx2 nx2Var) {
        this.f.y.post(new z15((Object) this, (Object) nx2Var, false, (byte) 15));
    }

    public final void b(nx2 nx2Var) {
        udf udfVar = (udf) this.f.s.get(this.b);
        if (udfVar != null) {
            udfVar.k(nx2Var);
        }
    }
}
