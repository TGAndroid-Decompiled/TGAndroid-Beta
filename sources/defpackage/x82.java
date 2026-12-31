package defpackage;
public final class x82 implements Runnable {
    public final byte a;
    public final f92 b;

    public x82(f92 f92Var, byte b) {
        this.a = b;
        this.b = f92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f92 f92Var = this.b;
        switch (b) {
            case 0:
                f92Var.h.requestFocus();
                return;
            case 1:
                f92Var.l0(false);
                return;
            case 2:
                f92Var.h.setFocusableInTouchMode(true);
                return;
            case 3:
                f92Var.finishFragment();
                return;
            case 4:
                if (f92Var.T && !f92Var.S) {
                    f92Var.S = true;
                    ws7.e().k(101, 512);
                    f92Var.c.setVisibility(0);
                    f92Var.c.setLayerType(2, null);
                    f92Var.q0(f92Var.U.e);
                    f92Var.U.a(true, true);
                    return;
                }
                return;
            case 5:
                j4h.u(f92Var.getParentActivity(), "https://t.me/stickers");
                return;
            default:
                j4h.u(f92Var.getParentActivity(), rf6.M0(2131752340, null));
                return;
        }
    }
}
