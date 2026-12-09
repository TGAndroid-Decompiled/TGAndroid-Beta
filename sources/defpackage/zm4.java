package defpackage;

import java.io.Serializable;
public final class zm4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(i36 i36Var, boolean z) {
        k75 k75Var = (k75) this.d;
        if (((i36) this.c) != i36Var) {
            bm.r(k75Var);
            this.c = i36Var;
            if (z) {
                ((zbd) this.b).a(i36Var);
            }
            if (i36Var == i36.b || i36Var == i36.c) {
                bm.g3(k75Var, this.a);
            }
        }
    }
}
