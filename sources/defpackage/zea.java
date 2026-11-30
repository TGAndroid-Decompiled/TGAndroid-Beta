package defpackage;
public final class zea implements Runnable {
    public final byte a;
    public final afa b;

    public zea(afa afaVar, byte b) {
        this.a = b;
        this.b = afaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        afa afaVar = this.b;
        switch (b) {
            case 0:
                if (afaVar.x) {
                    afaVar.d();
                    return;
                }
                return;
            default:
                afaVar.invalidateSelf();
                return;
        }
    }
}
