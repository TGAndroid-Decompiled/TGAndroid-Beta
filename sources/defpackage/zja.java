package defpackage;
public final class zja implements Runnable {
    public final byte a;
    public final fka b;

    public zja(fka fkaVar, byte b) {
        this.a = b;
        this.b = fkaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fka fkaVar = this.b;
        switch (b) {
            case 0:
                fkaVar.Z0(true);
                return;
            case 1:
                fkaVar.e1(true, false);
                return;
            case 2:
                fkaVar.U0();
                return;
            case 3:
                fkaVar.e1(true, false);
                return;
            case 4:
                fkaVar.e1(true, false);
                return;
            case 5:
                fkaVar.e1(true, false);
                return;
            case 6:
                fkaVar.Y1.clear();
                fkaVar.Z1.clear();
                fkaVar.dismiss();
                return;
            default:
                fkaVar.dismiss();
                return;
        }
    }
}
