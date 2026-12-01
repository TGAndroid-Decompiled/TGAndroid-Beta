package defpackage;
public final class xo7 implements Runnable {
    public final byte a;
    public final ep7 b;

    public xo7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                gl.u1(ep7Var.h1);
                return;
            default:
                gl.F3(ep7Var.i1.getEditText());
                return;
        }
    }
}
