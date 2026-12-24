package defpackage;
public final class yvb implements s41 {
    public final float[] a = new float[2];
    public final zvb b;

    public yvb(zvb zvbVar) {
        this.b = zvbVar;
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
        zvb zvbVar = this.b;
        lwb lwbVar = zvbVar.m0;
        jn8 w = lwbVar.w();
        if (w == null) {
            return 0;
        }
        qm8 qm8Var = w.G0;
        zvb zvbVar2 = lwbVar.s;
        float[] fArr = this.a;
        cn.t1(qm8Var, zvbVar2, fArr);
        return (int) (zvbVar.getMeasuredHeight() - (fArr[1] + qm8Var.getMeasuredHeight()));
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
    public final void c(w51 w51Var) {
    }

    @Override
    public final void g(w51 w51Var) {
    }
}
