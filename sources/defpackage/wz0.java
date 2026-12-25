package defpackage;
public final class wz0 implements Runnable {
    public final byte a;
    public final e4b b;

    public wz0(e4b e4bVar, byte b) {
        this.a = b;
        this.b = e4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e4b e4bVar = this.b;
        switch (b) {
            case 0:
                e4bVar.a(true);
                return;
            case 1:
                e4bVar.a(true);
                return;
            case 2:
                e4bVar.a(true);
                return;
            case 3:
                if (!e4bVar.L && e4bVar.c0) {
                    e4bVar.e();
                    return;
                }
                return;
            default:
                e4bVar.a(true);
                return;
        }
    }
}
