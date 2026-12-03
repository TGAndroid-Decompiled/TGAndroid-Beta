package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xj3 extends dm3 {
    public final rl3 c0;
    public final sl3 d0;

    public xj3(sl3 sl3Var, sl3 sl3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, rl3 rl3Var) {
        super(sl3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = sl3Var;
        this.c0 = rl3Var;
    }

    @Override
    public final void K() {
        this.d0.presentFragment(new ps());
    }

    @Override
    public final void L() {
        int i;
        sl3 sl3Var = this.d0;
        qd qdVar = new qd(3, null, sl3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = sl3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = x07.j(0, "step");
            Boolean bool = sl3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            ij1 ij1Var = new ij1(j);
            ij1Var.v0 = new p(sl3Var, ij1Var, qdVar, (byte) 8);
            sl3Var.presentFragment(ij1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = sl3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{sl3Var.getUserConfig().e()} : new long[]{sl3Var.getUserConfig().e(), sl3Var.I});
            Boolean bool3 = sl3Var.H.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            tg5 tg5Var = new tg5(bundle);
            tg5Var.Z = new pk3(sl3Var, qdVar);
            sl3Var.presentFragment(tg5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        ah7.s1(i).H3(null, user, null, 0, null, false, false);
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
        int i2 = rl3.M;
        try {
            super.f();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        sl3 sl3Var = this.d0;
        if (sl3Var.T0 == 15) {
            r7 r7Var = sl3Var.k0;
            if (this.V) {
                i = 8;
            } else {
                i = 0;
            }
            r7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(nh3 nh3Var) {
        int i;
        if (nh3Var.getMessage() != null) {
            sl3 sl3Var = this.d0;
            i = ((e) sl3Var).currentAccount;
            TLRPC.TL_forumTopic f = sl3Var.getMessagesController().j4.f(-nh3Var.getDialogId(), u87.c2(i, nh3Var.getMessage().k, true, false));
            if (f != null) {
                if (sl3Var.n2) {
                    sl3Var.k3(nh3Var.getDialogId(), f.id, false, null);
                } else {
                    lr4.n(sl3Var, -nh3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override
    public final void v(nh3 nh3Var) {
        rl3 rl3Var = this.c0;
        rl3Var.a.getClass();
        this.d0.D4(nh3Var, RecyclerView.S(nh3Var), 0.0f, rl3Var.d);
    }
}
