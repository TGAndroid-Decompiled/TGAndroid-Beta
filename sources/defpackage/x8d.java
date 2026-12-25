package defpackage;
public final class x8d implements Runnable {
    public final byte a;
    public final c9d b;
    public final int c;

    public x8d(c9d c9dVar, int i, byte b) {
        this.a = b;
        this.b = c9dVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        c9d c9dVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new x8d(c9dVar, i, (byte) 2));
                return;
            case 1:
                cn.g3(new x8d(c9dVar, i, (byte) 3));
                return;
            case 2:
                c9dVar.c(i);
                return;
            default:
                c9dVar.a(i);
                return;
        }
    }
}
