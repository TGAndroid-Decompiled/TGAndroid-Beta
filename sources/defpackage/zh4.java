package defpackage;
public final class zh4 implements Runnable {
    public final byte a;
    public final ei4 b;

    public zh4(ei4 ei4Var, byte b) {
        this.a = b;
        this.b = ei4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ei4 ei4Var = this.b;
        switch (b) {
            case 0:
                ei4Var.a0 = false;
                ei4Var.W = true;
                ei4Var.g();
                return;
            default:
                ei4Var.post(new zh4(ei4Var, (byte) 0));
                return;
        }
    }
}
