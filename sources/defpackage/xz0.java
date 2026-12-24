package defpackage;
public final class xz0 implements Runnable {
    public final byte a;
    public final e5b b;

    public xz0(e5b e5bVar, byte b) {
        this.a = b;
        this.b = e5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e5b e5bVar = this.b;
        switch (b) {
            case 0:
                e5bVar.a(true);
                return;
            case 1:
                e5bVar.a(true);
                return;
            case 2:
                e5bVar.a(true);
                return;
            case 3:
                if (!e5bVar.L && e5bVar.c0) {
                    e5bVar.c();
                    return;
                }
                return;
            default:
                e5bVar.a(true);
                return;
        }
    }
}
