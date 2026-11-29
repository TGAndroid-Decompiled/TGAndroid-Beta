package defpackage;
public final class y86 {
    public final v86 a;
    public final cgc b = new cgc(0.0f);
    public final cgc c = new cgc(0.0f);
    public final cgc d = new cgc(0.0f);
    public final cgc e = new cgc(0.0f);
    public final cgc f = new cgc(0.0f);
    public final cgc g = new cgc(0.0f);

    public y86(z86 z86Var, v86 v86Var) {
        this.a = v86Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        cgc cgcVar = this.c;
        cgc cgcVar2 = this.b;
        if (z) {
            cgcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            cgcVar.c = f;
            return;
        }
        cgcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        cgcVar.d(f);
    }
}
