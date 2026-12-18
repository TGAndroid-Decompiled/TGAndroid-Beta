package defpackage;
public final class xi6 {
    public final ui6 a;
    public final jwc b = new jwc(0.0f);
    public final jwc c = new jwc(0.0f);
    public final jwc d = new jwc(0.0f);
    public final jwc e = new jwc(0.0f);
    public final jwc f = new jwc(0.0f);
    public final jwc g = new jwc(0.0f);

    public xi6(yi6 yi6Var, ui6 ui6Var) {
        this.a = ui6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        jwc jwcVar = this.c;
        jwc jwcVar2 = this.b;
        if (z) {
            jwcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            jwcVar.c = f;
            return;
        }
        jwcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        jwcVar.d(f);
    }
}
