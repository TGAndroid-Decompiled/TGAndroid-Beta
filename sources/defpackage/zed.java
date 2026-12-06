package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class zed implements ih0 {
    public final c45 a;
    public final zo b;
    public fn5 c;
    public Set d;
    public boolean e;
    public final m45 f;

    public zed(m45 m45Var, c45 c45Var, zo zoVar) {
        Objects.requireNonNull(m45Var);
        this.f = m45Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = c45Var;
        this.b = zoVar;
    }

    @Override
    public final void a(wu2 wu2Var) {
        this.f.y.post(new xyd((Object) this, (Object) wu2Var, false, (byte) 12));
    }

    public final void b(wu2 wu2Var) {
        xed xedVar = (xed) this.f.s.get(this.b);
        if (xedVar != null) {
            xedVar.k(wu2Var);
        }
    }
}
