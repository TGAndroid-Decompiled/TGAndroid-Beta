package defpackage;
public final class yr7 implements Runnable {
    public final byte a;
    public final es7 b;

    public yr7(es7 es7Var, byte b) {
        this.a = b;
        this.b = es7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        es7 es7Var = this.b;
        switch (b) {
            case 0:
                bm.w1(es7Var.h1);
                return;
            default:
                bm.H3(es7Var.i1.getEditText());
                return;
        }
    }
}
