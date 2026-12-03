package defpackage;
public final class zha implements Runnable {
    public final byte a;
    public final aia b;

    public zha(aia aiaVar, byte b) {
        this.a = b;
        this.b = aiaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aia aiaVar = this.b;
        switch (b) {
            case 0:
                if (aiaVar.x) {
                    aiaVar.d();
                    return;
                }
                return;
            default:
                aiaVar.invalidateSelf();
                return;
        }
    }
}
