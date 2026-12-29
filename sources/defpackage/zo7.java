package defpackage;
public final class zo7 implements Runnable {
    public final byte a;
    public final bp7 b;

    public zo7(bp7 bp7Var, byte b) {
        this.a = b;
        this.b = bp7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bp7 bp7Var = this.b;
        switch (b) {
            case 0:
                bp7Var.A();
                return;
            case 1:
                bp7Var.a();
                return;
            default:
                bp7Var.p(true);
                return;
        }
    }
}
