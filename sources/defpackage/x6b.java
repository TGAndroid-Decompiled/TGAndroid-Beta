package defpackage;
public final class x6b implements Runnable {
    public final byte a;
    public final y6b b;
    public final long c;

    public x6b(y6b y6bVar, long j, byte b) {
        this.a = b;
        this.b = y6bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y6b y6bVar = this.b;
        switch (b) {
            case 0:
                y6bVar.q.c0(y6bVar.b, y6bVar.c, this.c, true, true, y6bVar.n);
                return;
            default:
                y6bVar.q.c0(y6bVar.b, y6bVar.c, this.c, true, true, y6bVar.n);
                return;
        }
    }
}
