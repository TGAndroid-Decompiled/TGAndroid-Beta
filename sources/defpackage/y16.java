package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class y16 extends kw1 {
    public boolean Vd;
    public final boolean Wd;
    public final long Xd;
    public final z16 Yd;

    public y16(z16 z16Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Yd = z16Var;
        this.Wd = z;
        this.Xd = j;
        this.Vd = false;
    }

    public final void Jd(long j, TLRPC.Chat chat) {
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
        esb.c(parentActivity, i, j2, f, null, z, chat.creator, this.Yd.H0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Vd && this.Wd) {
            this.Vd = true;
            xi7 messagesController = getMessagesController();
            long j = this.Xd;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (we2.h(M0)) {
                e41 K = m41.b0(this).K(2131623990, kh6.M0(2131748809, null), kh6.M0(2131748808, null), new tg2(this, j, M0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            e41 Q = m41.b0(this).Q(2131623990, 36, kh6.M0(2131748809, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
