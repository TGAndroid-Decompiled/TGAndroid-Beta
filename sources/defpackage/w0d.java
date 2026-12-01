package defpackage;
public final class w0d implements Runnable {
    public final byte a = 0;
    public final y0d b;
    public final x0d c;
    public final n0d d;

    public w0d(y0d y0dVar, n0d n0dVar, x0d x0dVar) {
        this.b = y0dVar;
        this.d = n0dVar;
        this.c = x0dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n0d n0dVar = this.d;
        x0d x0dVar = this.c;
        y0d y0dVar = this.b;
        switch (b) {
            case 0:
                if (n0dVar != null) {
                    y0dVar.a(x0dVar, n0dVar);
                    return;
                } else if (x0dVar.e != null) {
                    y0dVar.c(x0dVar);
                    return;
                } else {
                    y0dVar.e(x0dVar);
                    return;
                }
            default:
                y0dVar.a(x0dVar, n0dVar);
                return;
        }
    }

    public w0d(y0d y0dVar, x0d x0dVar, n0d n0dVar) {
        this.b = y0dVar;
        this.c = x0dVar;
        this.d = n0dVar;
    }
}
