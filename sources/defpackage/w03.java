package defpackage;
public final class w03 implements Runnable {
    public final byte a;
    public final ae1 b;
    public final hd1 c;

    public w03(ae1 ae1Var, hd1 hd1Var, byte b) {
        this.a = b;
        this.b = ae1Var;
        this.c = hd1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hd1 hd1Var = this.c;
        ae1 ae1Var = this.b;
        switch (b) {
            case 0:
                ae1Var.a(hd1Var);
                return;
            default:
                ae1Var.a(hd1Var);
                return;
        }
    }
}
