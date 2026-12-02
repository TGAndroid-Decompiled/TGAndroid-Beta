package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class yc5 extends ld5 {
    public final byte h = 1;
    public final lc9 n;

    public yc5(nf5 nf5Var, Context context) {
        super(context, true);
        this.n = nf5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        lc9 lc9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                ed5 ed5Var = ((zc5) lc9Var).N;
                if (ed5Var.F1.getVisibility() == 0 && ed5Var.B4) {
                    ed5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                nf5 nf5Var = (nf5) lc9Var;
                if (nf5Var.r && getParticipant() != null) {
                    nf5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        lc9 lc9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                ed5 ed5Var = ((zc5) lc9Var).N;
                ed5 ed5Var2 = ed5.o5;
                ed5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((nf5) lc9Var).E(this, false);
                return;
        }
    }

    public yc5(zc5 zc5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = zc5Var;
    }
}
