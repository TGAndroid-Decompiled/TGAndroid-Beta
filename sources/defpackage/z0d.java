package defpackage;
public final class z0d implements Runnable {
    public final byte a = 1;
    public final b1d b;
    public final a1d c;
    public final q0d d;

    public z0d(b1d b1dVar, q0d q0dVar, a1d a1dVar) {
        this.b = b1dVar;
        this.d = q0dVar;
        this.c = a1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q0d q0dVar = this.d;
        a1d a1dVar = this.c;
        b1d b1dVar = this.b;
        switch (b) {
            case 0:
                if (q0dVar != null) {
                    b1dVar.a(a1dVar, q0dVar);
                    return;
                } else if (a1dVar.e != null) {
                    b1dVar.c(a1dVar);
                    return;
                } else {
                    b1dVar.e(a1dVar);
                    return;
                }
            default:
                b1dVar.a(a1dVar, q0dVar);
                return;
        }
    }

    public z0d(b1d b1dVar, a1d a1dVar, q0d q0dVar) {
        this.b = b1dVar;
        this.c = a1dVar;
        this.d = q0dVar;
    }
}
