package defpackage;
public final class wua implements Runnable {
    public final byte a;
    public final yua b;

    public wua(yua yuaVar, byte b) {
        this.a = b;
        this.b = yuaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yua yuaVar = this.b;
        switch (b) {
            case 0:
                yuaVar.W0 = false;
                if (!yuaVar.Z0 && yuaVar.X0) {
                    yuaVar.y(true);
                    return;
                }
                return;
            case 1:
                yuaVar.W0 = false;
                return;
            case 2:
                yuaVar.Z0 = false;
                if (!yuaVar.W0 && yuaVar.X0) {
                    yuaVar.y(true);
                    return;
                }
                return;
            default:
                yuaVar.Z0 = false;
                return;
        }
    }
}
