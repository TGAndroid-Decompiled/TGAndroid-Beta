package defpackage;
public final class yeb implements r21 {
    public final float[] a = new float[2];
    public final zeb b;

    public yeb(zeb zebVar) {
        this.b = zebVar;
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
        zeb zebVar = this.b;
        lfb lfbVar = zebVar.y0;
        x88 w = lfbVar.w();
        if (w == null) {
            return 0;
        }
        c88 c88Var = w.S0;
        zeb zebVar2 = lfbVar.s;
        float[] fArr = this.a;
        hm.p1(c88Var, zebVar2, fArr);
        return (int) (zebVar.getMeasuredHeight() - (fArr[1] + c88Var.getMeasuredHeight()));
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
    public final void c(v31 v31Var) {
    }

    @Override
    public final void g(v31 v31Var) {
    }
}
