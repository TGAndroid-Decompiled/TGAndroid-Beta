package defpackage;
public final class xgb implements d21 {
    public final float[] a = new float[2];
    public final ygb b;

    public xgb(ygb ygbVar) {
        this.b = ygbVar;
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
        ygb ygbVar = this.b;
        khb khbVar = ygbVar.y0;
        ua8 w = khbVar.w();
        if (w == null) {
            return 0;
        }
        z98 z98Var = w.S0;
        ygb ygbVar2 = khbVar.s;
        float[] fArr = this.a;
        gl.q1(z98Var, ygbVar2, fArr);
        return (int) (ygbVar.getMeasuredHeight() - (fArr[1] + z98Var.getMeasuredHeight()));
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
    public final void c(h31 h31Var) {
    }

    @Override
    public final void g(h31 h31Var) {
    }
}
