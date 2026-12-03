package defpackage;
public final class xm1 implements Runnable {
    public final byte a;
    public final cw1 b;
    public final int c;

    public xm1(cw1 cw1Var, int i, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.a9(i);
                return;
            case 1:
                cw1Var.b9(i);
                return;
            case 2:
                cw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                cw1Var.C8(i);
                return;
            case 5:
                cw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 6:
                cw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 7:
                cw1Var.B8(i);
                return;
            case 8:
                cw1Var.G9(i);
                return;
            default:
                cw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
