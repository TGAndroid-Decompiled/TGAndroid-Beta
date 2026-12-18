package defpackage;
public final class xlb implements Runnable {
    public final byte a;
    public final lmb b;

    public xlb(lmb lmbVar, byte b) {
        this.a = b;
        this.b = lmbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lmb lmbVar = this.b;
        switch (b) {
            case 0:
                lmbVar.m1.f();
                return;
            case 1:
                lmbVar.m1.f();
                return;
            case 2:
                lmbVar.dismiss();
                l47.d0(lmbVar.a).i2(lmbVar.getContext(), lmbVar.L1, 1, lmbVar.E1, false, false);
                return;
            case 3:
                ep7.s1(lmbVar.a).I3("stickers", lmbVar.E1, 1, null);
                return;
            default:
                lmbVar.dismiss();
                l47.d0(lmbVar.a).i2(lmbVar.getContext(), lmbVar.L1, 1, lmbVar.E1, false, false);
                return;
        }
    }
}
