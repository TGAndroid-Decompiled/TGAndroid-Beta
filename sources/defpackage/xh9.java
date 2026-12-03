package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class xh9 extends bw1 {
    public boolean Nd;
    public final TL_stars.TL_starGiftUnique Od;
    public final long Pd;

    public xh9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Od = tL_starGiftUnique;
        this.Pd = j;
        this.Nd = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Nd) {
            this.Nd = true;
            t31 O = b41.b0(this).O(this.Od.getDocument(), of6.M0(2131752858, null), of6.a0(null, null, 2131752859, uh3.r(this.currentAccount, this.Pd)));
            O.s = false;
            O.j();
            lm4 lm4Var = this.L9;
            if (lm4Var != null) {
                lm4Var.c(true);
            }
        }
    }
}
