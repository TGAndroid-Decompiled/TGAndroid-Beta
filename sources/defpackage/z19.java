package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z19 extends nma {
    public final e Q2;
    public final goa R2;

    public z19(goa goaVar, Context context, String str, String str2, iwb iwbVar, e eVar) {
        super(context, null, str, false, str2, false, iwbVar);
        this.R2 = goaVar;
        this.Q2 = eVar;
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        m41 b0;
        String str;
        if (z && (b0 = m41.b0(this.Q2)) != null) {
            if (wn6Var.m() == 1) {
                long j = wn6Var.j(0);
                if (j == njc.h(this.a).n) {
                    e41 G = b0.G(2131624188, 5000, bm.V2(kh6.a0(null, null, 2131749742, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        e41 G2 = b0.G(2131624029, 5000, bm.V2(kh6.a0(null, null, 2131749746, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        e41 G3 = b0.G(2131624029, 5000, bm.V2(kh6.a0(null, null, 2131749746, xi7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                e41 Q = b0.Q(2131624029, 36, bm.V2(kh6.G(wn6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(wn6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                this.R2.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }
}
