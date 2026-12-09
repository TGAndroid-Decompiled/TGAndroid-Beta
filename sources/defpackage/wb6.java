package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class wb6 extends kw1 {
    public boolean Vd;
    public final TLRPC.User Wd;
    public final TLRPC.User[] Xd;
    public final long Yd;

    public wb6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Wd = user;
        this.Xd = userArr;
        this.Yd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Vd) {
            this.Vd = true;
            m41.b0(this).I(2131623990, kh6.a0(null, null, 2131751697, bkc.r(this.Wd)), bm.Q2(kh6.a0(null, null, 2131751698, bkc.r(this.Xd[0])), -1, 0, new gu(this, this.Yd, (byte) 18), null)).j();
        }
    }
}
