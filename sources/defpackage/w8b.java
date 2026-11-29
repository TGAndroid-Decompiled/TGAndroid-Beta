package defpackage;
public final class w8b implements Runnable {
    public final byte a;
    public final y8b b;

    public w8b(y8b y8bVar, byte b) {
        this.a = b;
        this.b = y8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y8b y8bVar = this.b;
        switch (b) {
            case 0:
                y8bVar.e();
                return;
            default:
                y8bVar.b();
                return;
        }
    }
}
