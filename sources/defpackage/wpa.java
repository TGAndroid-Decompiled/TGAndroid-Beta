package defpackage;
public final class wpa implements Runnable {
    public final byte a;
    public final ypa b;

    public wpa(ypa ypaVar, byte b) {
        this.a = b;
        this.b = ypaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ypa ypaVar = this.b;
        switch (b) {
            case 0:
                ypaVar.W0 = false;
                if (!ypaVar.Z0 && ypaVar.X0) {
                    ypaVar.x(true);
                    return;
                }
                return;
            case 1:
                ypaVar.W0 = false;
                return;
            case 2:
                ypaVar.Z0 = false;
                if (!ypaVar.W0 && ypaVar.X0) {
                    ypaVar.x(true);
                    return;
                }
                return;
            default:
                ypaVar.Z0 = false;
                return;
        }
    }
}
