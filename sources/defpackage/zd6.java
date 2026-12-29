package defpackage;
public final class zd6 {
    public final wd6 a;
    public final fcf b = new fcf(0.0f);
    public final fcf c = new fcf(0.0f);
    public final fcf d = new fcf(0.0f);
    public final fcf e = new fcf(0.0f);
    public final fcf f = new fcf(0.0f);
    public final fcf g = new fcf(0.0f);

    public zd6(ae6 ae6Var, wd6 wd6Var) {
        this.a = wd6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        fcf fcfVar = this.c;
        fcf fcfVar2 = this.b;
        if (z) {
            fcfVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            fcfVar.c = f;
            return;
        }
        fcfVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        fcfVar.d(f);
    }
}
