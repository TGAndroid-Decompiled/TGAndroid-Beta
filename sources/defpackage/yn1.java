package defpackage;
public final class yn1 implements Runnable {
    public final byte a;
    public final kw1 b;
    public final j2a c;
    public final String d;

    public yn1(kw1 kw1Var, j2a j2aVar, String str, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = j2aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        j2a j2aVar = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                j2aVar.dismiss();
                bm.g(str);
                m41.b0(kw1Var).i(kh6.M0(2131746001, null)).j();
                return;
            case 1:
                kw1Var.getClass();
                j2aVar.dismiss();
                bm.g(str);
                m41.b0(kw1Var).i(kh6.M0(2131742785, null)).j();
                return;
            case 2:
                j2aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(kw1Var).i(kh6.M0(2131743253, null)).j();
                return;
            default:
                j2aVar.dismiss();
                bm.g(str);
                m41.b0(kw1Var).i(kh6.M0(2131752527, null)).j();
                return;
        }
    }
}
