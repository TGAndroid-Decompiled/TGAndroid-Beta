package defpackage;
public final class z9b implements Runnable {
    public final byte a;
    public final nab b;

    public z9b(nab nabVar, byte b) {
        this.a = b;
        this.b = nabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nab nabVar = this.b;
        switch (b) {
            case 0:
                nabVar.j1.f();
                return;
            case 1:
                nabVar.j1.f();
                return;
            case 2:
                nabVar.dismiss();
                hw6.d0(nabVar.a).i2(nabVar.getContext(), nabVar.I1, 1, nabVar.B1, false, false);
                return;
            case 3:
                zg7.s1(nabVar.a).G3("stickers", nabVar.B1, 1, null);
                return;
            default:
                nabVar.dismiss();
                hw6.d0(nabVar.a).i2(nabVar.getContext(), nabVar.I1, 1, nabVar.B1, false, false);
                return;
        }
    }
}
