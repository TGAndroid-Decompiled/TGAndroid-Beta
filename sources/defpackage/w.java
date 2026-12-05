package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class w extends fla {
    public final b1 Q2;

    public w(b1 b1Var, Context context, String str, String str2, hvb hvbVar) {
        super(context, null, str, false, str2, false, hvbVar);
        this.Q2 = b1Var;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.Q2.z2;
        if (z) {
            c41 c41Var = new c41(frameLayout, this.H0);
            if (lm6Var.m() == 1) {
                long j = lm6Var.j(0);
                if (j == nic.h(this.a).n) {
                    u31 G = c41Var.G(2131624187, 5000, pl.U2(ag6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = kh7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        u31 G2 = c41Var.G(2131624029, 5000, pl.U2(ag6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        u31 G3 = c41Var.G(2131624029, 5000, pl.U2(ag6.a0(null, null, 2131754968, kh7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                u31 Q = c41Var.Q(2131624029, 36, pl.U2(ag6.G(lm6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(lm6Var.m()))));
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
