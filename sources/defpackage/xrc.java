package defpackage;
public final class xrc implements Runnable {
    public final kvb a;

    public xrc(kvb kvbVar) {
        this.a = kvbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
