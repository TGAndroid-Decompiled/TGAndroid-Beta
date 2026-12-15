package defpackage;
public final class vwa implements Runnable {
    public final byte a;
    public final xwa b;

    public vwa(xwa xwaVar, byte b) {
        this.a = b;
        this.b = xwaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xwa xwaVar = this.b;
        switch (b) {
            case 0:
                xwaVar.W0 = false;
                if (!xwaVar.Z0 && xwaVar.X0) {
                    xwaVar.y(true);
                    return;
                }
                return;
            case 1:
                xwaVar.W0 = false;
                return;
            case 2:
                xwaVar.Z0 = false;
                if (!xwaVar.W0 && xwaVar.X0) {
                    xwaVar.y(true);
                    return;
                }
                return;
            default:
                xwaVar.Z0 = false;
                return;
        }
    }
}
