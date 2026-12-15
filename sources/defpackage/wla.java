package defpackage;
public final class wla implements Runnable {
    public final byte a;
    public final xla b;

    public wla(xla xlaVar, byte b) {
        this.a = b;
        this.b = xlaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xla xlaVar = this.b;
        switch (b) {
            case 0:
                if (xlaVar.x) {
                    xlaVar.d();
                    return;
                }
                return;
            default:
                xlaVar.invalidateSelf();
                return;
        }
    }
}
