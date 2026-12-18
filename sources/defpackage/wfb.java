package defpackage;
public final class wfb implements Runnable {
    public final byte a;
    public final Runnable b;
    public final Runnable c;

    public wfb(Runnable runnable, Runnable runnable2, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = runnable2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        Runnable runnable2 = this.b;
        switch (b) {
            case 0:
                runnable2.run();
                runnable.run();
                return;
            default:
                r5c.b(runnable2);
                if (runnable != null) {
                    cm.f3(runnable);
                    return;
                }
                return;
        }
    }
}
