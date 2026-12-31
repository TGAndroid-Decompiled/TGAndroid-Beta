package defpackage;
public final class y0g implements Runnable {
    public final byte a;
    public final b1g b;

    public y0g(b1g b1gVar, byte b) {
        this.a = b;
        this.b = b1gVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b1g b1gVar = this.b;
        switch (b) {
            case 0:
                b1gVar.i();
                return;
            default:
                Runnable runnable = b1gVar.g0;
                b1gVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
