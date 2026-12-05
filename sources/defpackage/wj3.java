package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wj3 extends cm3 {
    public final ql3 c0;
    public final rl3 d0;

    public wj3(rl3 rl3Var, rl3 rl3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, ql3 ql3Var) {
        super(rl3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = rl3Var;
        this.c0 = ql3Var;
    }

    @Override
    public final void K() {
        this.d0.presentFragment(new ps());
    }

    @Override
    public final void L() {
        int i;
        rl3 rl3Var = this.d0;
        qd qdVar = new qd(3, null, rl3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = rl3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = wx6.j(0, "step");
            Boolean bool = rl3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            hj1 hj1Var = new hj1(j);
            hj1Var.v0 = new p(rl3Var, hj1Var, qdVar, (byte) 8);
            rl3Var.presentFragment(hj1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = rl3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{rl3Var.getUserConfig().e()} : new long[]{rl3Var.getUserConfig().e(), rl3Var.I});
            Boolean bool3 = rl3Var.H.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            ah5 ah5Var = new ah5(bundle);
            ah5Var.Z = new ok3(rl3Var, qdVar);
            rl3Var.presentFragment(ah5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        kh7.s1(i).H3(null, user, null, 0, null, false, false);
    }

    @Override
    public final boolean O() {
        if (this.d0.T0 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        int i;
        b();
        int i2 = ql3.M;
        try {
            super.f();
        } catch (Exception e) {
            ef4.g(e, true);
        }
        rl3 rl3Var = this.d0;
        if (rl3Var.T0 == 15) {
            s7 s7Var = rl3Var.k0;
            if (this.V) {
                i = 8;
            } else {
                i = 0;
            }
            s7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(mh3 mh3Var) {
        int i;
        if (mh3Var.getMessage() != null) {
            rl3 rl3Var = this.d0;
            i = ((e) rl3Var).currentAccount;
            TLRPC.TL_forumTopic f = rl3Var.getMessagesController().j4.f(-mh3Var.getDialogId(), e97.c2(i, mh3Var.getMessage().k, true, false));
            if (f != null) {
                if (rl3Var.n2) {
                    rl3Var.k3(mh3Var.getDialogId(), f.id, false, null);
                } else {
                    tr4.n(rl3Var, -mh3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override
    public final void v(mh3 mh3Var) {
        ql3 ql3Var = this.c0;
        ql3Var.a.getClass();
        this.d0.D4(mh3Var, RecyclerView.S(mh3Var), 0.0f, ql3Var.d);
    }
}
