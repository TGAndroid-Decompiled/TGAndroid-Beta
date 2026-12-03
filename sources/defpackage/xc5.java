package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class xc5 extends kd5 {
    public final byte h = 1;
    public final kc9 n;

    public xc5(mf5 mf5Var, Context context) {
        super(context, true);
        this.n = mf5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        kc9 kc9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                dd5 dd5Var = ((yc5) kc9Var).N;
                if (dd5Var.F1.getVisibility() == 0 && dd5Var.B4) {
                    dd5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                mf5 mf5Var = (mf5) kc9Var;
                if (mf5Var.r && getParticipant() != null) {
                    mf5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        kc9 kc9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                dd5 dd5Var = ((yc5) kc9Var).N;
                dd5 dd5Var2 = dd5.o5;
                dd5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((mf5) kc9Var).E(this, false);
                return;
        }
    }

    public xc5(yc5 yc5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = yc5Var;
    }
}
