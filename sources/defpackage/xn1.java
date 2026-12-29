package defpackage;
public final class xn1 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final l4a c;
    public final String d;

    public xn1(yv1 yv1Var, l4a l4aVar, String str, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = l4aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        l4a l4aVar = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                l4aVar.dismiss();
                nm.g(str);
                v41.b0(yv1Var).i(fj6.M0(2131745866, null)).j();
                return;
            case 1:
                yv1Var.getClass();
                l4aVar.dismiss();
                nm.g(str);
                v41.b0(yv1Var).i(fj6.M0(2131742610, null)).j();
                return;
            case 2:
                l4aVar.dismiss();
                nm.g(str);
                v41.b0(yv1Var).i(fj6.M0(2131752496, null)).j();
                return;
            default:
                l4aVar.dismiss();
                nm.g("@".concat(str));
                v41.b0(yv1Var).i(fj6.M0(2131743080, null)).j();
                return;
        }
    }
}
