package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wec extends be9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public wec(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 0) {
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
    public final void t(ef9 ef9Var, int i) {
        int i2;
        int i3;
        int i4 = ef9Var.f;
        View view = ef9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                atb atbVar = (atb) view;
                if (i == twoStepVerificationActivity.Q) {
                    atbVar.setText(fg6.M0(2131745221, null));
                    return;
                } else if (i == twoStepVerificationActivity.T) {
                    atbVar.setText(fg6.M0(2131751100, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        iub iubVar = (iub) view;
        int i5 = svb.G6;
        iubVar.setTag(Integer.valueOf(i5));
        qwb.X(iubVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            iubVar.b(fg6.M0(2131752515, null), true);
        } else if (i != twoStepVerificationActivity.P) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                iubVar.b(fg6.M0(2131743539, null), true);
            } else if (i == twoStepVerificationActivity.S) {
                iubVar.b(fg6.M0(2131752505, null), false);
            } else if (i == twoStepVerificationActivity.R) {
                iubVar.b(fg6.M0(2131745188, null), false);
            }
        } else {
            iubVar.b(fg6.M0(2131745222, null), true);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View iubVar;
        Context context = this.c;
        if (i != 0) {
            iubVar = new atb(context);
        } else {
            iubVar = new iub(context);
            qwb.h(svb.d6, null, iubVar);
        }
        return new ef9(iubVar);
    }
}
