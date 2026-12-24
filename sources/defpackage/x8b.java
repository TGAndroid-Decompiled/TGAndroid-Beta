package defpackage;
public final class x8b implements Runnable {
    public final byte a;
    public final y8b b;
    public final long c;

    public x8b(y8b y8bVar, long j, byte b) {
        this.a = b;
        this.b = y8bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y8b y8bVar = this.b;
        switch (b) {
            case 0:
                y8bVar.q.c0(y8bVar.b, y8bVar.c, this.c, true, true, y8bVar.n);
                return;
            default:
                y8bVar.q.c0(y8bVar.b, y8bVar.c, this.c, true, true, y8bVar.n);
                return;
        }
    }
}
