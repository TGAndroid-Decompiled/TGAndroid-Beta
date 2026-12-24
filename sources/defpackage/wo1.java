package defpackage;
public final class wo1 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final int c;

    public wo1(yx1 yx1Var, int i, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.h9(i);
                return;
            case 1:
                yx1Var.i9(i);
                return;
            case 2:
                yx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.l(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                yx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                yx1Var.J8(i);
                return;
            case 6:
                yx1Var.I8(i);
                return;
            case 7:
                yx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                yx1Var.N9(i);
                return;
            default:
                yx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
