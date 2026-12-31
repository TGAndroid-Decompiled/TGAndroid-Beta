package defpackage;

import java.io.Serializable;
public final class xl4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(e16 e16Var, boolean z) {
        zv5 zv5Var = (zv5) this.d;
        if (((e16) this.c) != e16Var) {
            pm.r(zv5Var);
            this.c = e16Var;
            if (z) {
                ((qwf) this.b).a(e16Var);
            }
            if (e16Var == e16.b || e16Var == e16.c) {
                pm.i3(zv5Var, this.a);
            }
        }
    }
}
