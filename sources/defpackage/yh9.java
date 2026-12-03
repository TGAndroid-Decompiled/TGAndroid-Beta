package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class yh9 extends cw1 {
    public boolean Qd;
    public final TL_stars.TL_starGiftUnique Rd;
    public final long Sd;

    public yh9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Rd = tL_starGiftUnique;
        this.Sd = j;
        this.Qd = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Qd) {
            this.Qd = true;
            u31 O = c41.b0(this).O(this.Rd.getDocument(), qf6.M0(2131752858, null), qf6.a0(null, null, 2131752859, vh3.r(this.currentAccount, this.Sd)));
            O.s = false;
            O.j();
            mm4 mm4Var = this.L9;
            if (mm4Var != null) {
                mm4Var.c(true);
            }
        }
    }
}
