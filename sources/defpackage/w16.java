package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class w16 extends hw1 {
    public boolean Zd;
    public final boolean ae;
    public final long be;
    public final x16 ce;

    public w16(x16 x16Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.ce = x16Var;
        this.ae = z;
        this.be = j;
        this.Zd = false;
    }

    public final void Kd(long j, TLRPC.Chat chat) {
        boolean z;
        if (!am.F1(getParentActivity())) {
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
        asb.c(parentActivity, i, j2, f, null, z, chat.creator, this.ce.H0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Zd && this.ae) {
            this.Zd = true;
            li7 messagesController = getMessagesController();
            long j = this.be;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (ve2.h(M0)) {
                e41 K = m41.b0(this).K(2131623990, jh6.M0(2131748801, null), jh6.M0(2131748800, null), new sg2(this, j, M0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            e41 Q = m41.b0(this).Q(2131623990, 36, jh6.M0(2131748801, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
