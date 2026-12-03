package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zcc extends kc9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public zcc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 0) {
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
    public final void t(od9 od9Var, int i) {
        int i2;
        int i3;
        int i4 = od9Var.f;
        View view = od9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                frb frbVar = (frb) view;
                if (i == twoStepVerificationActivity.Q) {
                    frbVar.setText(of6.M0(2131745263, null));
                    return;
                } else if (i == twoStepVerificationActivity.T) {
                    frbVar.setText(of6.M0(2131751099, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        nsb nsbVar = (nsb) view;
        int i5 = wtb.G6;
        nsbVar.setTag(Integer.valueOf(i5));
        uub.X(nsbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            nsbVar.b(of6.M0(2131752514, null), true);
        } else if (i != twoStepVerificationActivity.P) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                nsbVar.b(of6.M0(2131743583, null), true);
            } else if (i == twoStepVerificationActivity.S) {
                nsbVar.b(of6.M0(2131752504, null), false);
            } else if (i == twoStepVerificationActivity.R) {
                nsbVar.b(of6.M0(2131745230, null), false);
            }
        } else {
            nsbVar.b(of6.M0(2131745264, null), true);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View nsbVar;
        Context context = this.c;
        if (i != 0) {
            nsbVar = new frb(context);
        } else {
            nsbVar = new nsb(context);
            uub.h(wtb.d6, null, nsbVar);
        }
        return new od9(nsbVar);
    }
}
