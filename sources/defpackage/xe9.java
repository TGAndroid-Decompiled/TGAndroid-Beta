package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class xe9 extends cv1 {
    public boolean Kd;
    public final TL_stars.TL_starGiftUnique Ld;
    public final long Md;

    public xe9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Ld = tL_starGiftUnique;
        this.Md = j;
        this.Kd = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Kd) {
            this.Kd = true;
            w21 O = e31.b0(this).O(this.Ld.getDocument(), sc6.M0(2131752858, null), sc6.a0(null, null, 2131752859, fg3.r(this.currentAccount, this.Md)));
            O.s = false;
            O.j();
            pk4 pk4Var = this.K9;
            if (pk4Var != null) {
                pk4Var.c(true);
            }
        }
    }
}
