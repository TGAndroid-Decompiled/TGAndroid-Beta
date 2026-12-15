package defpackage;
public final class zr7 implements Runnable {
    public final byte a;
    public final fs7 b;

    public zr7(fs7 fs7Var, byte b) {
        this.a = b;
        this.b = fs7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fs7 fs7Var = this.b;
        switch (b) {
            case 0:
                bm.w1(fs7Var.h1);
                return;
            default:
                bm.H3(fs7Var.i1.getEditText());
                return;
        }
    }
}
