package defpackage;
public final class woc implements Runnable {
    public final fsb a;

    public woc(fsb fsbVar) {
        this.a = fsbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
