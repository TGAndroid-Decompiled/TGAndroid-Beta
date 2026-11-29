package defpackage;
public final class zi6 implements Runnable {
    public final byte a;
    public final gl3 b;

    public zi6(gl3 gl3Var, byte b) {
        this.a = b;
        this.b = gl3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gl3 gl3Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new zi6(gl3Var, (byte) 1));
                return;
            default:
                gl3Var.a("CANCELLED");
                return;
        }
    }
}
