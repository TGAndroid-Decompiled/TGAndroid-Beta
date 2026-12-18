package defpackage;
public final class w7a implements Runnable {
    public final byte a;
    public final d8a b;
    public final Runnable c;

    public w7a(d8a d8aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = d8aVar;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        d8a d8aVar = this.b;
        switch (b) {
            case 0:
                if (!d8aVar.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!d8aVar.h) {
                    d8aVar.h = true;
                    d8aVar.e.C();
                    d8aVar.b.removeCallbacks(d8aVar.n);
                    vc4 vc4Var = d8aVar.f;
                    if (vc4Var != null) {
                        vc4Var.h1();
                        d8aVar.f = null;
                    }
                    d8aVar.g = null;
                    d8aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
