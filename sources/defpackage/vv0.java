package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class vv0 extends gw1 {
    public boolean Vd;
    public final TLRPC.User Wd;
    public final long Xd;
    public final uw0 Yd;

    public vv0(uw0 uw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Yd = uw0Var;
        this.Wd = user;
        this.Xd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Vd) {
            this.Vd = true;
            h41.b0(this).I(2131623990, fg6.a0(null, null, 2131751697, ijc.r(this.Wd)), ul.P2(fg6.a0(null, null, 2131751698, ijc.r(this.Yd.V)), -1, 0, new bu(this, this.Xd, (byte) 3), null)).j();
        }
    }
}
