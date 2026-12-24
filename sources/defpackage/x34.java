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
                n54 n54Var = ((y34) obj).G;
                try {
                    ec6 ec6Var = new ec6(n54Var.Q.getContext(), 0, f);
                    ec6Var.a = i;
                    n54Var.R.v0(ec6Var);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                jca jcaVar = (jca) obj;
                try {
                    ec6 ec6Var2 = new ec6(jcaVar.i0.getContext(), 0, f);
                    ec6Var2.a = i;
                    jcaVar.s0.v0(ec6Var2);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
