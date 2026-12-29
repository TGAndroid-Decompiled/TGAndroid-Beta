package defpackage;
public final class ylb implements l31 {
    public final float[] a = new float[2];
    public final zlb b;

    public ylb(zlb zlbVar) {
        this.b = zlbVar;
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
        zlb zlbVar = this.b;
        lmb lmbVar = zlbVar.m0;
        tg8 x = lmbVar.x();
        if (x == null) {
            return 0;
        }
        ag8 ag8Var = x.G0;
        zlb zlbVar2 = lmbVar.s;
        float[] fArr = this.a;
        nm.t1(ag8Var, zlbVar2, fArr);
        return (int) (zlbVar.getMeasuredHeight() - (fArr[1] + ag8Var.getMeasuredHeight()));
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
    public final void c(o41 o41Var) {
    }

    @Override
    public final void g(o41 o41Var) {
    }
}
