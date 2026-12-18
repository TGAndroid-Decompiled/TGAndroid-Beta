package defpackage;
public final class xtb implements s31 {
    public final float[] a = new float[2];
    public final ytb b;

    public xtb(ytb ytbVar) {
        this.b = ytbVar;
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
        ytb ytbVar = this.b;
        kub kubVar = ytbVar.m0;
        xl8 x = kubVar.x();
        if (x == null) {
            return 0;
        }
        el8 el8Var = x.G0;
        ytb ytbVar2 = kubVar.s;
        float[] fArr = this.a;
        cm.s1(el8Var, ytbVar2, fArr);
        return (int) (ytbVar.getMeasuredHeight() - (fArr[1] + el8Var.getMeasuredHeight()));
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
    public final void c(w41 w41Var) {
    }

    @Override
    public final void g(w41 w41Var) {
    }
}
