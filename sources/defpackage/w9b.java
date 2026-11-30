package defpackage;
public final class w9b implements Runnable {
    public final byte a;
    public final y9b b;

    public w9b(y9b y9bVar, byte b) {
        this.a = b;
        this.b = y9bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y9b y9bVar = this.b;
        switch (b) {
            case 0:
                y9bVar.e();
                return;
            default:
                y9bVar.b();
                return;
        }
    }
}
