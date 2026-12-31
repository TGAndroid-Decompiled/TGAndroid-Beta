package defpackage;
public final class w96 implements Runnable {
    public final byte a;
    public final x96 b;
    public final ba6 c;

    public w96(x96 x96Var, ba6 ba6Var, byte b) {
        this.a = b;
        this.b = x96Var;
        this.c = ba6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ba6 ba6Var = this.c;
        x96 x96Var = this.b;
        switch (b) {
            case 0:
                x96Var.l(ba6Var, false);
                return;
            default:
                x96Var.l(ba6Var, false);
                return;
        }
    }
}
