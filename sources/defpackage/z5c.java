package defpackage;
public final class z5c implements Runnable {
    public final byte a;
    public final q6c b;

    public z5c(q6c q6cVar, byte b) {
        this.a = b;
        this.b = q6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q6c q6cVar = this.b;
        switch (b) {
            case 0:
                if (q6cVar.i()) {
                    q6cVar.j();
                    return;
                }
                return;
            default:
                g6c g6cVar = q6cVar.K;
                g6cVar.F1(true);
                e6c e6cVar = q6cVar.y;
                e6cVar.F1(true);
                q6cVar.N.a(true, true);
                gl.W3(e6cVar);
                gl.W3(g6cVar);
                return;
        }
    }
}
