package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class xa5 extends kb5 {
    public final byte h = 1;
    public final t99 n;

    public xa5(md5 md5Var, Context context) {
        super(context, true);
        this.n = md5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        t99 t99Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                db5 db5Var = ((ya5) t99Var).N;
                if (db5Var.J1.getVisibility() == 0 && db5Var.F4) {
                    db5Var.F0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                md5 md5Var = (md5) t99Var;
                if (md5Var.r && getParticipant() != null) {
                    md5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        t99 t99Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                db5 db5Var = ((ya5) t99Var).N;
                db5 db5Var2 = db5.s5;
                db5Var.F0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((md5) t99Var).E(this, false);
                return;
        }
    }

    public xa5(ya5 ya5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = ya5Var;
    }
}
