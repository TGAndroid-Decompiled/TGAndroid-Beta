package defpackage;
public final class y9b implements Runnable {
    public final byte a;
    public final mab b;

    public y9b(mab mabVar, byte b) {
        this.a = b;
        this.b = mabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mab mabVar = this.b;
        switch (b) {
            case 0:
                mabVar.j1.f();
                return;
            case 1:
                mabVar.j1.f();
                return;
            case 2:
                mabVar.dismiss();
                gw6.d0(mabVar.a).i2(mabVar.getContext(), mabVar.I1, 1, mabVar.B1, false, false);
                return;
            case 3:
                yg7.s1(mabVar.a).G3("stickers", mabVar.B1, 1, null);
                return;
            default:
                mabVar.dismiss();
                gw6.d0(mabVar.a).i2(mabVar.getContext(), mabVar.I1, 1, mabVar.B1, false, false);
                return;
        }
    }
}
