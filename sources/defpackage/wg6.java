package defpackage;
public final class wg6 implements Runnable {
    public final byte a;
    public final ty5 b;
    public final fh6 c;

    public wg6(ty5 ty5Var, fh6 fh6Var, byte b) {
        this.a = b;
        this.b = ty5Var;
        this.c = fh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fh6 fh6Var = this.c;
        ty5 ty5Var = this.b;
        switch (b) {
            case 0:
                ty5Var.run();
                fh6Var.a();
                return;
            default:
                ty5Var.run();
                fh6Var.a();
                return;
        }
    }
}
