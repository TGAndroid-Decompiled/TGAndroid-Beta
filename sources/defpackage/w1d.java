package defpackage;
public final class w1d implements Runnable {
    public final byte a = 0;
    public final y1d b;
    public final x1d c;
    public final m1d d;

    public w1d(y1d y1dVar, m1d m1dVar, x1d x1dVar) {
        this.b = y1dVar;
        this.d = m1dVar;
        this.c = x1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m1d m1dVar = this.d;
        x1d x1dVar = this.c;
        y1d y1dVar = this.b;
        switch (b) {
            case 0:
                if (m1dVar != null) {
                    y1dVar.a(x1dVar, m1dVar);
                    return;
                } else if (x1dVar.e != null) {
                    y1dVar.c(x1dVar);
                    return;
                } else {
                    y1dVar.e(x1dVar);
                    return;
                }
            default:
                y1dVar.a(x1dVar, m1dVar);
                return;
        }
    }

    public w1d(y1d y1dVar, x1d x1dVar, m1d m1dVar) {
        this.b = y1dVar;
        this.c = x1dVar;
        this.d = m1dVar;
    }
}
