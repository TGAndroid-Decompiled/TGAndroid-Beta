package defpackage;
public final class xg2 implements Runnable {
    public final byte a;
    public final wh2 b;

    public xg2(wh2 wh2Var, byte b) {
        this.a = b;
        this.b = wh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wh2 wh2Var = this.b;
        switch (b) {
            case 0:
                wh2Var.u0();
                return;
            default:
                wh2Var.getMessagesController().e3(0, wh2Var.N, true);
                return;
        }
    }
}
