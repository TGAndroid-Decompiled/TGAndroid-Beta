package defpackage;
public final class x5d implements Runnable {
    public final byte a = 0;
    public final z5d b;
    public final y5d c;
    public final n5d d;

    public x5d(z5d z5dVar, n5d n5dVar, y5d y5dVar) {
        this.b = z5dVar;
        this.d = n5dVar;
        this.c = y5dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n5d n5dVar = this.d;
        y5d y5dVar = this.c;
        z5d z5dVar = this.b;
        switch (b) {
            case 0:
                if (n5dVar != null) {
                    z5dVar.a(y5dVar, n5dVar);
                    return;
                } else if (y5dVar.e != null) {
                    z5dVar.c(y5dVar);
                    return;
                } else {
                    z5dVar.e(y5dVar);
                    return;
                }
            default:
                z5dVar.a(y5dVar, n5dVar);
                return;
        }
    }

    public x5d(z5d z5dVar, y5d y5dVar, n5d n5dVar) {
        this.b = z5dVar;
        this.c = y5dVar;
        this.d = n5dVar;
    }
}
