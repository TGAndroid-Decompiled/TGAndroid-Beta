package defpackage;
public final class x74 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public x74(Object obj, float f, int i, byte b) {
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
                n94 n94Var = ((y74) obj).J;
                try {
                    di6 di6Var = new di6(n94Var.T.getContext(), 0, f);
                    di6Var.a = i;
                    n94Var.U.v0(di6Var);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                xia xiaVar = (xia) obj;
                try {
                    di6 di6Var2 = new di6(xiaVar.l0.getContext(), 0, f);
                    di6Var2.a = i;
                    xiaVar.v0.v0(di6Var2);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }
}
