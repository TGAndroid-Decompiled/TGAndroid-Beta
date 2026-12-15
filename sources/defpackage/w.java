package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class w extends tna {
    public final b1 Q2;

    public w(b1 b1Var, Context context, String str, String str2, yxb yxbVar) {
        super(context, null, str, false, str2, false, yxbVar);
        this.Q2 = b1Var;
    }

    @Override
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.Q2.z2;
        if (z) {
            m41 m41Var = new m41(frameLayout, this.H0);
            if (to6Var.m() == 1) {
                long j = to6Var.j(0);
                if (j == dlc.h(this.a).n) {
                    e41 G = m41Var.G(2131624188, 5000, bm.V2(hi6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = lj7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        e41 G2 = m41Var.G(2131624029, 5000, bm.V2(hi6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        e41 G3 = m41Var.G(2131624029, 5000, bm.V2(hi6.a0(null, null, 2131754968, lj7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                e41 Q = m41Var.Q(2131624029, 36, bm.V2(hi6.G(to6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(to6Var.m()))));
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
