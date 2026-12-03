package defpackage;
public final class y2b implements Runnable {
    public final byte a;
    public final z2b b;
    public final long c;

    public y2b(z2b z2bVar, long j, byte b) {
        this.a = b;
        this.b = z2bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z2b z2bVar = this.b;
        switch (b) {
            case 0:
                z2bVar.q.c0(z2bVar.b, z2bVar.c, this.c, true, true, z2bVar.n);
                return;
            default:
                z2bVar.q.c0(z2bVar.b, z2bVar.c, this.c, true, true, z2bVar.n);
                return;
        }
    }
}
