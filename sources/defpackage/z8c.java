package defpackage;
public final class z8c implements Runnable {
    public final byte a;
    public final r9c b;

    public z8c(r9c r9cVar, byte b) {
        this.a = b;
        this.b = r9cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r9c r9cVar = this.b;
        switch (b) {
            case 0:
                if (r9cVar.i()) {
                    r9cVar.j();
                    return;
                }
                return;
            default:
                h9c h9cVar = r9cVar.K;
                h9cVar.G1(true);
                f9c f9cVar = r9cVar.y;
                f9cVar.G1(true);
                r9cVar.N.a(true, true);
                am.Y3(f9cVar);
                am.Y3(h9cVar);
                return;
        }
    }
}
