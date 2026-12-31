package defpackage;
public final class z6b implements Runnable {
    public final byte a;
    public final l7b b;

    public z6b(l7b l7bVar, byte b) {
        this.a = b;
        this.b = l7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l7b l7bVar = this.b;
        switch (b) {
            case 0:
                l7bVar.m1.f();
                return;
            case 1:
                l7bVar.m1.f();
                return;
            case 2:
                l7bVar.dismiss();
                cw6.e0(l7bVar.a).j2(l7bVar.getContext(), l7bVar.L1, 1, l7bVar.E1, false, false);
                return;
            case 3:
                gg7.w1(l7bVar.a).M3("stickers", l7bVar.E1, 1, null);
                return;
            default:
                l7bVar.dismiss();
                cw6.e0(l7bVar.a).j2(l7bVar.getContext(), l7bVar.L1, 1, l7bVar.E1, false, false);
                return;
        }
    }
}
