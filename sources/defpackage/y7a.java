package defpackage;
public final class y7a implements Runnable {
    public final byte a;
    public final d8a b;

    public y7a(d8a d8aVar, byte b) {
        this.a = b;
        this.b = d8aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d8a d8aVar = this.b;
        switch (b) {
            case 0:
                d8aVar.Y0(true);
                return;
            case 1:
                d8aVar.d1(true, false);
                return;
            case 2:
                d8aVar.T0();
                return;
            case 3:
                d8aVar.d1(true, false);
                return;
            case 4:
                d8aVar.d1(true, false);
                return;
            case 5:
                d8aVar.d1(true, false);
                return;
            case 6:
                d8aVar.V1.clear();
                d8aVar.W1.clear();
                d8aVar.dismiss();
                return;
            default:
                d8aVar.dismiss();
                return;
        }
    }
}
