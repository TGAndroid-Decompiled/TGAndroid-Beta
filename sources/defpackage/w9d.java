package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class w9d implements gh0 {
    public final w15 a;
    public final hp b;
    public qk5 c;
    public Set d;
    public boolean e;
    public final f25 f;

    public w9d(f25 f25Var, w15 w15Var, hp hpVar) {
        Objects.requireNonNull(f25Var);
        this.f = f25Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = w15Var;
        this.b = hpVar;
    }

    @Override
    public final void a(cu2 cu2Var) {
        this.f.y.post(new ttd((Object) this, (Object) cu2Var, false, (byte) 12));
    }

    public final void b(cu2 cu2Var) {
        u9d u9dVar = (u9d) this.f.s.get(this.b);
        if (u9dVar != null) {
            u9dVar.k(cu2Var);
        }
    }
}
