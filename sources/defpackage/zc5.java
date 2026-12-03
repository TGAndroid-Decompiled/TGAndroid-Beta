package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class zc5 extends md5 {
    public final byte h = 0;
    public final lc9 n;

    public zc5(of5 of5Var, Context context) {
        super(context, true);
        this.n = of5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        lc9 lc9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                fd5 fd5Var = ((ad5) lc9Var).N;
                if (fd5Var.F1.getVisibility() == 0 && fd5Var.B4) {
                    fd5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                of5 of5Var = (of5) lc9Var;
                if (of5Var.r && getParticipant() != null) {
                    of5Var.E(this, true);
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
                fd5 fd5Var = ((ad5) lc9Var).N;
                fd5 fd5Var2 = fd5.o5;
                fd5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((of5) lc9Var).E(this, false);
                return;
        }
    }

    public zc5(ad5 ad5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = ad5Var;
    }
}
