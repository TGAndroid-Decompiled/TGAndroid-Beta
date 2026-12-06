package defpackage;
public final class zzc implements Runnable {
    public final byte a;
    public final c0d b;

    public zzc(c0d c0dVar, byte b) {
        this.a = b;
        this.b = c0dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c0d c0dVar = this.b;
        switch (b) {
            case 0:
                c0dVar.i();
                return;
            default:
                Runnable runnable = c0dVar.d0;
                c0dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
