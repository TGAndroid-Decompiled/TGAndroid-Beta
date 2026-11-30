package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yac extends qa9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public yac(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (!twoStepVerificationActivity.H && twoStepVerificationActivity.J != null) {
            return twoStepVerificationActivity.U;
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i != twoStepVerificationActivity.Q && i != twoStepVerificationActivity.T) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2;
        int i3;
        int i4 = ub9Var.f;
        View view = ub9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                fpb fpbVar = (fpb) view;
                if (i == twoStepVerificationActivity.Q) {
                    fpbVar.setText(xd6.M0(2131745268, null));
                    return;
                } else if (i == twoStepVerificationActivity.T) {
                    fpbVar.setText(xd6.M0(2131751099, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        oqb oqbVar = (oqb) view;
        int i5 = xrb.G6;
        oqbVar.setTag(Integer.valueOf(i5));
        vsb.X(oqbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            oqbVar.b(xd6.M0(2131752514, null), true);
        } else if (i != twoStepVerificationActivity.P) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                oqbVar.b(xd6.M0(2131743589, null), true);
            } else if (i == twoStepVerificationActivity.S) {
                oqbVar.b(xd6.M0(2131752504, null), false);
            } else if (i == twoStepVerificationActivity.R) {
                oqbVar.b(xd6.M0(2131745235, null), false);
            }
        } else {
            oqbVar.b(xd6.M0(2131745269, null), true);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View oqbVar;
        Context context = this.c;
        if (i != 0) {
            oqbVar = new fpb(context);
        } else {
            oqbVar = new oqb(context);
            vsb.h(xrb.d6, null, oqbVar);
        }
        return new ub9(oqbVar);
    }
}
