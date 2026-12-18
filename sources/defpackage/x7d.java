package defpackage;
public final class x7d implements Runnable {
    public final byte a;
    public final c8d b;
    public final int c;

    public x7d(c8d c8dVar, int i, byte b) {
        this.a = b;
        this.b = c8dVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        c8d c8dVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new x7d(c8dVar, i, (byte) 2));
                return;
            case 1:
                cm.f3(new x7d(c8dVar, i, (byte) 3));
                return;
            case 2:
                c8dVar.c(i);
                return;
            default:
                c8dVar.a(i);
                return;
        }
    }
}
