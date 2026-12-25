package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class zs9 extends wx1 {
    public boolean ie;
    public final TL_stars.TL_starGiftUnique je;
    public final long ke;

    public zs9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.je = tL_starGiftUnique;
        this.ke = j;
        this.ie = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.ie) {
            this.ie = true;
            u51 O = b61.b0(this).O(this.je.getDocument(), uo6.M0(2131752828, null), uo6.a0(null, null, 2131752829, im3.r(this.currentAccount, this.ke)));
            O.s = false;
            O.j();
            ns4 ns4Var = this.R9;
            if (ns4Var != null) {
                ns4Var.c(true);
            }
        }
    }
}
