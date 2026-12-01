package defpackage;
public final class wr0 implements Runnable {
    public final byte a;
    public final cs0 b;

    public wr0(cs0 cs0Var, byte b) {
        this.a = b;
        this.b = cs0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cs0 cs0Var = this.b;
        switch (b) {
            case 0:
                cs0Var.k0();
                return;
            default:
                cs0Var.getSendMessagesHelper().q0(ica.b("/start", cs0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
        }
    }
}
