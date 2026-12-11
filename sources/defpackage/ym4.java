package defpackage;

import java.io.Serializable;
public final class ym4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(g36 g36Var, boolean z) {
        cb5 cb5Var = (cb5) this.d;
        if (((g36) this.c) != g36Var) {
            am.r(cb5Var);
            this.c = g36Var;
            if (z) {
                ((rbd) this.b).a(g36Var);
            }
            if (g36Var == g36.b || g36Var == g36.c) {
                am.g3(cb5Var, this.a);
            }
        }
    }
}
