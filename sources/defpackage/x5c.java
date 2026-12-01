package defpackage;
public final class x5c implements Runnable {
    public final byte a;
    public final o6c b;

    public x5c(o6c o6cVar, byte b) {
        this.a = b;
        this.b = o6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o6c o6cVar = this.b;
        switch (b) {
            case 0:
                if (o6cVar.i()) {
                    o6cVar.j();
                    return;
                }
                return;
            default:
                e6c e6cVar = o6cVar.K;
                e6cVar.F1(true);
                c6c c6cVar = o6cVar.y;
                c6cVar.F1(true);
                o6cVar.N.a(true, true);
                gl.W3(c6cVar);
                gl.W3(e6cVar);
                return;
        }
    }
}
