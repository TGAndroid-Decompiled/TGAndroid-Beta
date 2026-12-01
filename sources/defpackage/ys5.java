package defpackage;
public final class ys5 implements Runnable {
    public final byte a;
    public final at5 b;
    public final t58 c;

    public ys5(at5 at5Var, t58 t58Var, byte b) {
        this.a = b;
        this.b = at5Var;
        this.c = t58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t58 t58Var = this.c;
        at5 at5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ys5(at5Var, t58Var, (byte) 1));
                return;
            default:
                at5Var.i = t58Var.a;
                return;
        }
    }
}
