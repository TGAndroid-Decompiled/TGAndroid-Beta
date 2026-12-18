package defpackage;
public final class yn1 implements Runnable {
    public final byte a;
    public final zw1 b;
    public final int c;

    public yn1(zw1 zw1Var, int i, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.e9(i);
                return;
            case 1:
                zw1Var.f9(i);
                return;
            case 2:
                zw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.l(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                zw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                zw1Var.G8(i);
                return;
            case 6:
                zw1Var.F8(i);
                return;
            case 7:
                zw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                zw1Var.K9(i);
                return;
            default:
                zw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
