package defpackage;
public final class wfb implements s11 {
    public final float[] a = new float[2];
    public final xfb b;

    public wfb(xfb xfbVar) {
        this.b = xfbVar;
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final int e(int i) {
        xfb xfbVar = this.b;
        jgb jgbVar = xfbVar.y0;
        t98 w = jgbVar.w();
        if (w == null) {
            return 0;
        }
        z88 z88Var = w.S0;
        xfb xfbVar2 = jgbVar.s;
        float[] fArr = this.a;
        hl.q1(z88Var, xfbVar2, fArr);
        return (int) (xfbVar.getMeasuredHeight() - (fArr[1] + z88Var.getMeasuredHeight()));
    }

    @Override
    public final boolean f(int i) {
        return false;
    }

    @Override
    public final int h(int i) {
        return 0;
    }

    @Override
    public final void b(float f) {
    }

    @Override
    public final void c(w21 w21Var) {
    }

    @Override
    public final void g(w21 w21Var) {
    }
}
