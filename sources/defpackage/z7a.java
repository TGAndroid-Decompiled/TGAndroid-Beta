package defpackage;
public final class z7a implements Runnable {
    public final byte a;
    public final e8a b;

    public z7a(e8a e8aVar, byte b) {
        this.a = b;
        this.b = e8aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                e8aVar.Y0(true);
                return;
            case 1:
                e8aVar.d1(true, false);
                return;
            case 2:
                e8aVar.T0();
                return;
            case 3:
                e8aVar.d1(true, false);
                return;
            case 4:
                e8aVar.d1(true, false);
                return;
            case 5:
                e8aVar.d1(true, false);
                return;
            case 6:
                e8aVar.V1.clear();
                e8aVar.W1.clear();
                e8aVar.dismiss();
                return;
            default:
                e8aVar.dismiss();
                return;
        }
    }
}
