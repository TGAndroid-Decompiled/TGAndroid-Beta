package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class w extends qla {
    public final b1 Q2;

    public w(b1 b1Var, Context context, String str, String str2, nvb nvbVar) {
        super(context, null, str, false, str2, false, nvbVar);
        this.Q2 = b1Var;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.Q2.z2;
        if (z) {
            h41 h41Var = new h41(frameLayout, this.H0);
            if (qm6Var.m() == 1) {
                long j = qm6Var.j(0);
                if (j == uic.h(this.a).n) {
                    z31 G = h41Var.G(2131624188, 5000, ul.U2(fg6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        z31 G2 = h41Var.G(2131624029, 5000, ul.U2(fg6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        z31 G3 = h41Var.G(2131624029, 5000, ul.U2(fg6.a0(null, null, 2131754968, qh7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                z31 Q = h41Var.Q(2131624029, 36, ul.U2(fg6.G(qm6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(qm6Var.m()))));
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
