package defpackage;
public final class y34 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public y34(Object obj, float f, int i, byte b) {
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
                p54 p54Var = ((z34) obj).G;
                try {
                    sb6 sb6Var = new sb6(p54Var.Q.getContext(), 0, f);
                    sb6Var.a = i;
                    p54Var.R.v0(sb6Var);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            default:
                paa paaVar = (paa) obj;
                try {
                    sb6 sb6Var2 = new sb6(paaVar.i0.getContext(), 0, f);
                    sb6Var2.a = i;
                    paaVar.s0.v0(sb6Var2);
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
        }
    }
}
