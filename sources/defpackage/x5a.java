package defpackage;
public final class x5a implements Runnable {
    public final byte a;
    public final y5a b;

    public x5a(y5a y5aVar, byte b) {
        this.a = b;
        this.b = y5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                y5aVar.dismiss();
                return;
            default:
                y5aVar.b();
                return;
        }
    }
}
