package defpackage;
public final class x34 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public x34(Object obj, float f, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                o54 o54Var = ((y34) obj).G;
                try {
                    pb6 pb6Var = new pb6(o54Var.Q.getContext(), 0, f);
                    pb6Var.a = i;
                    o54Var.R.v0(pb6Var);
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            default:
                maa maaVar = (maa) obj;
                try {
                    pb6 pb6Var2 = new pb6(maaVar.i0.getContext(), 0, f);
                    pb6Var2.a = i;
                    maaVar.s0.v0(pb6Var2);
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
        }
    }
}
