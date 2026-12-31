package defpackage;

import android.app.Activity;
import android.os.Bundle;
public final class vz5 extends wu1 {
    public boolean je;
    public final boolean ke;
    public final long le;
    public final wz5 me;

    public vz5(wz5 wz5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.me = wz5Var;
        this.ke = z;
        this.le = j;
        this.je = false;
    }

    public final void ce(long j, iqb iqbVar) {
        boolean z;
        if (!pm.G1(getParentActivity())) {
            return;
        }
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        long j2 = -j;
        s8d f = getUserConfig().f();
        if (iqbVar.admin_rights != null) {
            z = true;
        } else {
            z = false;
        }
        sqe.c(parentActivity, i, j2, f, null, z, iqbVar.creator, this.me.K0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je && this.ke) {
            this.je = true;
            gg7 messagesController = getMessagesController();
            long j = this.le;
            iqb O0 = messagesController.O0(Long.valueOf(j));
            if (gd2.h(O0)) {
                c41 K = j41.b0(this).K(2131623990, rf6.M0(2131748713, null), rf6.M0(2131748712, null), new bf2(this, j, O0, (byte) 27));
                K.s = false;
                K.k(true);
                return;
            }
            c41 Q = j41.b0(this).Q(2131623990, 36, rf6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
