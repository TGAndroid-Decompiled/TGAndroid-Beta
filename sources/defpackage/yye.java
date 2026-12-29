package defpackage;
public final class yye implements Runnable {
    public final byte a;
    public final rze b;

    public yye(rze rzeVar, byte b) {
        this.a = b;
        this.b = rzeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rze rzeVar = this.b;
        switch (b) {
            case 0:
                if (rzeVar.i()) {
                    rzeVar.j();
                    return;
                }
                return;
            default:
                hze hzeVar = rzeVar.N;
                hzeVar.I1(true);
                fze fzeVar = rzeVar.y;
                fzeVar.I1(true);
                rzeVar.Q.a(true, true);
                nm.a4(fzeVar);
                nm.a4(hzeVar);
                return;
        }
    }
}
