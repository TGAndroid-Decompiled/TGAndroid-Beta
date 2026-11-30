package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class w extends xga {
    public final b1 U2;

    public w(b1 b1Var, Context context, String str, String str2, kqb kqbVar) {
        super(context, null, str, false, str2, false, kqbVar);
        this.U2 = b1Var;
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.U2.D2;
        if (z) {
            e31 e31Var = new e31(frameLayout, this.J0);
            if (ej6Var.m() == 1) {
                long j = ej6Var.j(0);
                if (j == pdc.h(this.a).n) {
                    w21 G = e31Var.G(2131624187, 5000, gl.T2(sc6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = ce7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        w21 G2 = e31Var.G(2131624029, 5000, gl.T2(sc6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w21 G3 = e31Var.G(2131624029, 5000, gl.T2(sc6.a0(null, null, 2131754968, ce7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w21 Q = e31Var.Q(2131624029, 36, gl.T2(sc6.G(ej6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(ej6Var.m()))));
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
