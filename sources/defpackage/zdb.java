package defpackage;
public final class zdb implements Runnable {
    public final byte a;
    public final meb b;

    public zdb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.j1.f();
                return;
            case 1:
                mebVar.j1.f();
                return;
            case 2:
                mebVar.dismiss();
                my6.d0(mebVar.a).i2(mebVar.getContext(), mebVar.I1, 1, mebVar.B1, false, false);
                return;
            case 3:
                ij7.s1(mebVar.a).I3("stickers", mebVar.B1, 1, null);
                return;
            default:
                mebVar.dismiss();
                my6.d0(mebVar.a).i2(mebVar.getContext(), mebVar.I1, 1, mebVar.B1, false, false);
                return;
        }
    }
}
