package defpackage;
public final class yha implements Runnable {
    public final byte a;
    public final zha b;

    public yha(zha zhaVar, byte b) {
        this.a = b;
        this.b = zhaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zha zhaVar = this.b;
        switch (b) {
            case 0:
                if (zhaVar.x) {
                    zhaVar.d();
                    return;
                }
                return;
            default:
                zhaVar.invalidateSelf();
                return;
        }
    }
}
