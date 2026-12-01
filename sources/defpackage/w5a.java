package defpackage;
public final class w5a implements Runnable {
    public final byte a;
    public final x5a b;

    public w5a(x5a x5aVar, byte b) {
        this.a = b;
        this.b = x5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x5a x5aVar = this.b;
        switch (b) {
            case 0:
                x5aVar.dismiss();
                return;
            default:
                x5aVar.b();
                return;
        }
    }
}
