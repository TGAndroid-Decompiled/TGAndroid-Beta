package defpackage;
public final class ytc implements Runnable {
    public final exb a;

    public ytc(exb exbVar) {
        this.a = exbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
