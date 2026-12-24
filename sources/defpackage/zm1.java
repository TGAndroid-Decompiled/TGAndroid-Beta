package defpackage;
public final class zm1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final int c;

    public zm1(zv1 zv1Var, int i, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.Z8(i);
                return;
            case 1:
                zv1Var.a9(i);
                return;
            case 2:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                zv1Var.B8(i);
                return;
            case 6:
                zv1Var.A8(i);
                return;
            case 7:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                zv1Var.F9(i);
                return;
            default:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
