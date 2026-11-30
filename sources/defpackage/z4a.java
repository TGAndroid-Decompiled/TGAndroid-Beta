package defpackage;
public final class z4a implements Runnable {
    public final byte a;
    public final e5a b;

    public z4a(e5a e5aVar, byte b) {
        this.a = b;
        this.b = e5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e5a e5aVar = this.b;
        switch (b) {
            case 0:
                e5aVar.e1(true);
                return;
            case 1:
                e5aVar.j1(true, false);
                return;
            case 2:
                e5aVar.Z0();
                return;
            case 3:
                e5aVar.j1(true, false);
                return;
            case 4:
                e5aVar.j1(true, false);
                return;
            case 5:
                e5aVar.j1(true, false);
                return;
            case 6:
                e5aVar.Z1.clear();
                e5aVar.a2.clear();
                e5aVar.dismiss();
                return;
            default:
                e5aVar.dismiss();
                return;
        }
    }
}
