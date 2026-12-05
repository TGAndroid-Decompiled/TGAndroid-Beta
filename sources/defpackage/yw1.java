package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yw1 implements fkc {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yw1(zb8 zb8Var, boolean z, nb9 nb9Var, View view) {
        this.c = zb8Var;
        this.b = z;
        this.d = nb9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        jb9 jb9Var;
        TLRPC.Document e;
        c41 c41Var;
        int i;
        int i2;
        String M0;
        byte b = this.a;
        Object obj2 = this.e;
        boolean z = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                int i3 = ChatActivityEnterView.Y7;
                ((qd) obj3).dismiss();
                q15 q15Var = new q15(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, mo0.d(mo0.c(1, (List) obj)), null);
                q15Var.V0(z);
                q15Var.show();
                return;
            case 1:
                zb8 zb8Var = (zb8) obj4;
                nb9 nb9Var = (nb9) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                wc8 wc8Var = zb8Var.a;
                if (z && nb9Var.f != null) {
                    try {
                        wc8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    jb9Var = new jb9(view.getContext(), null, wc8Var.Z1, null, view, wc8Var.getMeasuredWidth() / 2.0f, wc8Var.getMeasuredHeight() / 2.0f, nb9Var, wc8Var.w2, 0, true);
                } else {
                    jb9Var = new jb9(view.getContext(), null, wc8Var.Z1, null, view, wc8Var.getMeasuredWidth() / 2.0f, wc8Var.getMeasuredHeight() / 2.0f, nb9Var, wc8Var.w2, 2, true);
                }
                jb9.B = jb9Var;
                gb9 gb9Var = jb9Var.i;
                gb9Var.setTag(2131296593, 1);
                wc8Var.addView(gb9Var);
                vc8 vc8Var = wc8Var.I1;
                jb9Var.s = true;
                jb9Var.y = System.currentTimeMillis();
                String str = nb9Var.f;
                int i4 = wc8Var.w2;
                if (str != null) {
                    e = sw6.d0(i4).V(nb9Var.f);
                    iea a = iea.a(wc8Var.v1, nb9Var.f);
                    a.H = vc8Var.a;
                    a.Q = l.longValue();
                    kea.B(wc8Var.w2).q0(a);
                } else {
                    e = em.e(i4, nb9Var.g);
                    String V = e97.V(e, null, null);
                    if (V == null) {
                        if (wc8Var.Z1.getReactionsWindow() != null) {
                            wc8Var.Z1.getReactionsWindow().e();
                        }
                        wc8Var.k0();
                        return;
                    }
                    iea a2 = iea.a(wc8Var.v1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = nb9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = vc8Var.a;
                    a2.Q = l.longValue();
                    kea.B(wc8Var.w2).q0(a2);
                }
                if (l.longValue() <= 0) {
                    u31 r = new c41(wc8Var.W0, wc8Var.v0).r(e, ag6.M0(2131746063, null), ag6.M0(2131743145, null), new s58(zb8Var, (byte) 10));
                    r.j = 5000;
                    r.j();
                }
                if (wc8Var.Z1.getReactionsWindow() != null) {
                    wc8Var.Z1.getReactionsWindow().e();
                }
                wc8Var.k0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                w73 w73Var = (w73) obj2;
                wc8 wc8Var2 = ((rc8) obj4).x;
                dc8 dc8Var = wc8Var2.W0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (wc8Var2.w1) {
                        c41 c41Var2 = new c41(dc8Var, w73Var);
                        if (z) {
                            M0 = ag6.M0(2131744177, null);
                        } else {
                            i5 = 2131623980;
                            M0 = ag6.M0(2131744325, null);
                        }
                        c41Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new c41(dc8Var, w73Var).I(2131623990, ag6.M0(2131744179, null), ag6.M0(2131744178, null)).j();
                        return;
                    } else {
                        c41Var = new c41(dc8Var, w73Var);
                        i2 = 2131744049;
                    }
                } else {
                    c41Var = new c41(dc8Var, w73Var);
                    i = 2131624012;
                    i2 = 2131743475;
                }
                zt2.u(null, i2, c41Var, i, 36);
                return;
        }
    }

    public yw1(rc8 rc8Var, TL_stories.StoryItem storyItem, boolean z, w73 w73Var) {
        this.c = rc8Var;
        this.d = storyItem;
        this.b = z;
        this.e = w73Var;
    }

    public yw1(ChatActivityEnterView chatActivityEnterView, qd qdVar, TLRPC.User user, boolean z) {
        this.c = chatActivityEnterView;
        this.d = qdVar;
        this.e = user;
        this.b = z;
    }
}
