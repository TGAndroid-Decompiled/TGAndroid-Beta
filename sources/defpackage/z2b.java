package defpackage;
public final class z2b implements Runnable {
    public final byte a;
    public final a3b b;
    public final long c;

    public z2b(a3b a3bVar, long j, byte b) {
        this.a = b;
        this.b = a3bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a3b a3bVar = this.b;
        switch (b) {
            case 0:
                a3bVar.q.c0(a3bVar.b, a3bVar.c, this.c, true, true, a3bVar.n);
                return;
            default:
                a3bVar.q.c0(a3bVar.b, a3bVar.c, this.c, true, true, a3bVar.n);
                return;
        }
    }
}
