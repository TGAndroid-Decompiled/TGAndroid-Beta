package defpackage;
public final class xk9 implements Runnable {
    public final byte a;
    public final al9 b;

    public xk9(al9 al9Var, byte b) {
        this.a = b;
        this.b = al9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        al9 al9Var = this.b;
        switch (b) {
            case 0:
                al9Var.T0();
                return;
            default:
                al9Var.Z1.O(true);
                am.g3(new xk9(al9Var, (byte) 0), 150L);
                return;
        }
    }
}
