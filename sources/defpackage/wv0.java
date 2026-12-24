package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class wv0 extends zv1 {
    public boolean be;
    public final TLRPC.User ce;
    public final long de;
    public final vw0 ee;

    public wv0(vw0 vw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.ee = vw0Var;
        this.ce = user;
        this.de = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.be) {
            this.be = true;
            j41.b0(this).I(2131623990, wi6.a0(null, null, 2131751695, moc.r(this.ce)), bm.R2(wi6.a0(null, null, 2131751696, moc.r(this.ee.V)), -1, 0, new hu(this, this.de, (byte) 3), null)).j();
        }
    }
}
