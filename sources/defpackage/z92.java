package defpackage;
public final class z92 implements Runnable {
    public final byte a;
    public final ha2 b;

    public z92(ha2 ha2Var, byte b) {
        this.a = b;
        this.b = ha2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ha2 ha2Var = this.b;
        switch (b) {
            case 0:
                ha2Var.h.requestFocus();
                return;
            case 1:
                ha2Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                ha2Var.finishFragment();
                return;
            case 3:
                if (ha2Var.Q && !ha2Var.P) {
                    ha2Var.P = true;
                    rt7.e().k(101, 512);
                    ha2Var.c.setVisibility(0);
                    ha2Var.c.setLayerType(2, null);
                    ha2Var.j0(ha2Var.R.e);
                    ha2Var.R.a(true, true);
                    return;
                }
                return;
            case 4:
                l11.u(ha2Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                l11.u(ha2Var.getParentActivity(), ag6.M0(2131752373, null));
                return;
            default:
                ha2Var.e0(false);
                return;
        }
    }
}
