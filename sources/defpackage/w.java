package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class w extends dha {
    public final b1 U2;

    public w(b1 b1Var, Context context, String str, String str2, wqb wqbVar) {
        super(context, null, str, false, str2, false, wqbVar);
        this.U2 = b1Var;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.U2.D2;
        if (z) {
            d41 d41Var = new d41(frameLayout, this.J0);
            if (zj6Var.m() == 1) {
                long j = zj6Var.j(0);
                if (j == aec.h(this.a).n) {
                    v31 G = d41Var.G(2131624185, 5000, hm.S2(nd6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = N0.title;
                        }
                        v31 G2 = d41Var.G(2131624029, 5000, hm.S2(nd6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        v31 G3 = d41Var.G(2131624029, 5000, hm.S2(nd6.a0(null, null, 2131754968, ye7.t1(i3).Y1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                v31 Q = d41Var.Q(2131624029, 36, hm.S2(nd6.G(zj6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(zj6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                frameLayout.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }
}
