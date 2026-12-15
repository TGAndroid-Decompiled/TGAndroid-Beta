package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class x26 extends gw1 {
    public boolean Yd;
    public final boolean Zd;
    public final long ae;
    public final y26 be;

    public x26(y26 y26Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.be = y26Var;
        this.Zd = z;
        this.ae = j;
        this.Yd = false;
    }

    public final void Id(long j, TLRPC.Chat chat) {
        boolean z;
        if (!bm.F1(getParentActivity())) {
            return;
        }
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        long j2 = -j;
        TLRPC.User f = getUserConfig().f();
        if (chat.admin_rights != null) {
            z = true;
        } else {
            z = false;
        }
        ztb.c(parentActivity, i, j2, f, null, z, chat.creator, this.be.H0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Yd && this.Zd) {
            this.Yd = true;
            oj7 messagesController = getMessagesController();
            long j = this.ae;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (bf2.h(M0)) {
                e41 K = m41.b0(this).K(2131623990, ki6.M0(2131748792, null), ki6.M0(2131748791, null), new bh2(this, j, M0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            e41 Q = m41.b0(this).Q(2131623990, 36, ki6.M0(2131748792, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
