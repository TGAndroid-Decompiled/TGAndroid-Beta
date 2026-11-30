package defpackage;
public final class wl1 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final int c;

    public wl1(cv1 cv1Var, int i, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.a9(i);
                return;
            case 1:
                cv1Var.b9(i);
                return;
            case 2:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.I(this.c, 0, 0, 0, false, true);
                return;
            case 4:
                cv1Var.C8(i);
                return;
            case 5:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 6:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 7:
                cv1Var.B8(i);
                return;
            case 8:
                cv1Var.G9(i);
                return;
            default:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
