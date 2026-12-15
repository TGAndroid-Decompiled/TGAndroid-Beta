package defpackage;
public final class x9a implements Runnable {
    public final byte a;
    public final y9a b;

    public x9a(y9a y9aVar, byte b) {
        this.a = b;
        this.b = y9aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y9a y9aVar = this.b;
        switch (b) {
            case 0:
                y9aVar.dismiss();
                return;
            default:
                y9aVar.b();
                return;
        }
    }
}
