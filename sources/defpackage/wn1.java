package defpackage;
public final class wn1 implements Runnable {
    public final byte a;
    public final wu1 b;
    public final ny9 c;
    public final String d;

    public wn1(wu1 wu1Var, ny9 ny9Var, String str, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = ny9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ny9 ny9Var = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                ny9Var.dismiss();
                pm.g(str);
                j41.b0(wu1Var).i(rf6.M0(2131745866, null)).j();
                return;
            case 1:
                wu1Var.getClass();
                ny9Var.dismiss();
                pm.g(str);
                j41.b0(wu1Var).i(rf6.M0(2131742608, null)).j();
                return;
            case 2:
                ny9Var.dismiss();
                pm.g(str);
                j41.b0(wu1Var).i(rf6.M0(2131752496, null)).j();
                return;
            default:
                ny9Var.dismiss();
                pm.g("@".concat(str));
                j41.b0(wu1Var).i(rf6.M0(2131743078, null)).j();
                return;
        }
    }
}
