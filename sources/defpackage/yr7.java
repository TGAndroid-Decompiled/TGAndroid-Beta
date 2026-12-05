package defpackage;
public final class yr7 implements Runnable {
    public final byte a;
    public final bs7 b;
    public final d1a c;
    public final String d;

    public yr7(bs7 bs7Var, d1a d1aVar, String str, byte b) {
        this.a = b;
        this.b = bs7Var;
        this.c = d1aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        d1a d1aVar = this.c;
        bs7 bs7Var = this.b;
        switch (b) {
            case 0:
                d1aVar.dismiss();
                pl.g(str);
                c41.b0(bs7Var.a).i(ag6.M0(2131742793, null)).j();
                return;
            case 1:
                bs7Var.getClass();
                d1aVar.dismiss();
                pl.g("@".concat(str));
                c41.b0(bs7Var.a).i(ag6.M0(2131743261, null)).j();
                return;
            case 2:
                d1aVar.dismiss();
                pl.g(str);
                c41.b0(bs7Var.a).i(ag6.M0(2131752526, null)).j();
                return;
            default:
                d1aVar.dismiss();
                pl.g(str);
                c41.b0(bs7Var.a).i(ag6.M0(2131746009, null)).j();
                return;
        }
    }
}
