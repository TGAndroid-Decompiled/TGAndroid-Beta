package defpackage;
public final class zpe implements Runnable {
    public final qqd a;

    public zpe(qqd qqdVar) {
        this.a = qqdVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
