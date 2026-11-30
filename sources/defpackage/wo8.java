package defpackage;
public final class wo8 implements Runnable {
    public final byte a;
    public final bp8 b;

    public wo8(bp8 bp8Var, byte b) {
        this.a = b;
        this.b = bp8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bp8 bp8Var = this.b;
        switch (b) {
            case 0:
                mk2 mk2Var = bp8Var.h;
                if (mk2Var != null) {
                    mk2Var.close();
                    return;
                }
                return;
            default:
                bp8Var.a();
                return;
        }
    }
}
