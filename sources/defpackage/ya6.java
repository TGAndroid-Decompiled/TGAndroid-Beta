package defpackage;

import android.view.View;
public final class ya6 implements View.OnClickListener {
    public final byte a;
    public final zb6 b;

    public ya6(zb6 zb6Var, byte b) {
        this.a = b;
        this.b = zb6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zb6 zb6Var = this.b;
        switch (b) {
            case 0:
                if (zb6Var.x0) {
                    zb6Var.n0(null, true);
                    return;
                } else {
                    zb6Var.y0(0);
                    return;
                }
            case 1:
                int i = zb6Var.K0;
                zb6Var.y0(1);
                zb6Var.postDelayed(new cb6(zb6Var, (byte) 1), 350L);
                nb6 nb6Var = new nb6(zb6Var, zb6Var.getContext(), zb6Var.v1);
                zb6Var.F1 = nb6Var;
                nb6Var.x1 = new fb6(zb6Var);
                nb6Var.F0(new c52(zb6Var, (byte) 4));
                nb6Var.setOnDismissListener(new hb6(zb6Var, nb6Var, i, (byte) 0));
                nb6Var.show();
                zb6Var.k0(true);
                return;
            case 2:
                zb6Var.a0();
                o8 o8Var = zb6Var.w1;
                if (o8Var != null && o8Var.isShowing()) {
                    zb6Var.w1.d(true);
                    return;
                }
                return;
            case 3:
                zb6Var.h0();
                return;
            default:
                zb6Var.y0(2);
                if (!(zb6Var.w0 instanceof d6c)) {
                    zb6Var.Z(true);
                    return;
                }
                return;
        }
    }
}
