package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class wd2 extends to9 {
    public final xd2 c;

    public wd2(xd2 xd2Var) {
        this.c = xd2Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.l3.R.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i <= this.c.l3.R.size()) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3;
        xd2 xd2Var = this.c;
        yd2 yd2Var = xd2Var.l3;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        if (i4 != 0) {
            boolean z = true;
            if (i4 != 1) {
                if (i4 == 2) {
                    s5c s5cVar = (s5c) view;
                    if (yd2Var.u0) {
                        i3 = 2131752370;
                    } else {
                        i3 = 2131743089;
                    }
                    s5cVar.setText(xo6.M0(i3, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) yd2Var.R.get(i - 1);
            wh1 wh1Var = (wh1) view;
            if (wh1Var.M) {
                yd2Var.S = null;
            }
            wh1Var.I = !yd2Var.u0;
            if (i >= yd2Var.R.size()) {
                z = false;
            }
            wh1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                yd2Var.S = wh1Var;
                return;
            }
            return;
        }
        xr5 xr5Var = (xr5) view;
        n9c.h(l8c.X5, xd2Var.r2, xr5Var);
        if (yd2Var.u0) {
            i2 = 2131752371;
        } else {
            i2 = 2131743090;
        }
        xr5Var.setText(xo6.M0(i2, null));
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        xd2 xd2Var = this.c;
        h8c h8cVar = xd2Var.r2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new vp9(new s5c(12, h8cVar, xd2Var.getContext()));
            }
            return new vp9(new sh1(this, xd2Var.getContext(), h8cVar));
        }
        return new vp9(new xr5(xd2Var.getContext(), h8cVar));
    }
}
