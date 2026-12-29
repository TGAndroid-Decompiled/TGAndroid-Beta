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
                mebVar.m1.f();
                return;
            case 1:
                mebVar.m1.f();
                return;
            case 2:
                mebVar.dismiss();
                zz6.e0(mebVar.a).j2(mebVar.getContext(), mebVar.L1, 1, mebVar.E1, false, false);
                return;
            case 3:
                mk7.w1(mebVar.a).M3("stickers", mebVar.E1, 1, null);
                return;
            default:
                mebVar.dismiss();
                zz6.e0(mebVar.a).j2(mebVar.getContext(), mebVar.L1, 1, mebVar.E1, false, false);
                return;
        }
    }
}
