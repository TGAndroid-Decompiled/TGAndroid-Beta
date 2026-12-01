package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class w extends jja {
    public final b1 Q2;

    public w(b1 b1Var, Context context, String str, String str2, atb atbVar) {
        super(context, null, str, false, str2, false, atbVar);
        this.Q2 = b1Var;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.Q2.z2;
        if (z) {
            p31 p31Var = new p31(frameLayout, this.H0);
            if (fl6Var.m() == 1) {
                long j = fl6Var.j(0);
                if (j == dgc.h(this.a).n) {
                    h31 G = p31Var.G(2131624187, 5000, gl.T2(ue6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        h31 G2 = p31Var.G(2131624029, 5000, gl.T2(ue6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        h31 G3 = p31Var.G(2131624029, 5000, gl.T2(ue6.a0(null, null, 2131754968, fg7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                h31 Q = p31Var.Q(2131624029, 36, gl.T2(ue6.G(fl6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(fl6Var.m()))));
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
