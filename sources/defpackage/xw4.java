package defpackage;
public final class xw4 implements Runnable {
    public final byte a;
    public final ax4 b;

    public xw4(ax4 ax4Var, byte b) {
        this.a = b;
        this.b = ax4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ax4 ax4Var = this.b;
        switch (b) {
            case 0:
                ax4Var.dismiss();
                return;
            default:
                ax4Var.z0();
                return;
        }
    }
}
