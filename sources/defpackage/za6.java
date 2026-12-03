package defpackage;
public final class za6 {
    public final wa6 a;
    public final bjc b = new bjc(0.0f);
    public final bjc c = new bjc(0.0f);
    public final bjc d = new bjc(0.0f);
    public final bjc e = new bjc(0.0f);
    public final bjc f = new bjc(0.0f);
    public final bjc g = new bjc(0.0f);

    public za6(ab6 ab6Var, wa6 wa6Var) {
        this.a = wa6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        bjc bjcVar = this.c;
        bjc bjcVar2 = this.b;
        if (z) {
            bjcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            bjcVar.c = f;
            return;
        }
        bjcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        bjcVar.d(f);
    }
}
