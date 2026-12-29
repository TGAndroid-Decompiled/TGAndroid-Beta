package defpackage;
public final class wg2 implements Runnable {
    public final byte a;
    public final vh2 b;

    public wg2(vh2 vh2Var, byte b) {
        this.a = b;
        this.b = vh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vh2 vh2Var = this.b;
        switch (b) {
            case 0:
                vh2Var.C0();
                return;
            default:
                vh2Var.getMessagesController().h3(0, vh2Var.Q, true);
                return;
        }
    }
}
