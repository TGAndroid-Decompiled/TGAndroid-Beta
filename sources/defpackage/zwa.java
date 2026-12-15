package defpackage;
public final class zwa implements Runnable {
    public final byte a;
    public final bxa b;

    public zwa(bxa bxaVar, byte b) {
        this.a = b;
        this.b = bxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bxa bxaVar = this.b;
        switch (b) {
            case 0:
                bxaVar.W0 = false;
                if (!bxaVar.Z0 && bxaVar.X0) {
                    bxaVar.y(true);
                    return;
                }
                return;
            case 1:
                bxaVar.W0 = false;
                return;
            case 2:
                bxaVar.Z0 = false;
                if (!bxaVar.W0 && bxaVar.X0) {
                    bxaVar.y(true);
                    return;
                }
                return;
            default:
                bxaVar.Z0 = false;
                return;
        }
    }
}
