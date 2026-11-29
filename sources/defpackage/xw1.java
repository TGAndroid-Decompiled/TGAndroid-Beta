package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xw1 implements rfc {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xw1(z78 z78Var, boolean z, l79 l79Var, View view) {
        this.c = z78Var;
        this.b = z;
        this.d = l79Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        h79 h79Var;
        TLRPC.Document e;
        d41 d41Var;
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
                int i3 = ChatActivityEnterView.f8;
                ((ie) obj3).dismiss();
                rz4 rz4Var = new rz4(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, oo0.d(oo0.c(1, (List) obj)), null);
                rz4Var.b1(z);
                rz4Var.show();
                return;
            case 1:
                z78 z78Var = (z78) obj4;
                l79 l79Var = (l79) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                x88 x88Var = z78Var.a;
                if (z && l79Var.f != null) {
                    try {
                        x88Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    h79Var = new h79(view.getContext(), null, x88Var.V1, null, view, x88Var.getMeasuredWidth() / 2.0f, x88Var.getMeasuredHeight() / 2.0f, l79Var, x88Var.s2, 0, true);
                } else {
                    h79Var = new h79(view.getContext(), null, x88Var.V1, null, view, x88Var.getMeasuredWidth() / 2.0f, x88Var.getMeasuredHeight() / 2.0f, l79Var, x88Var.s2, 2, true);
                }
                h79.B = h79Var;
                e79 e79Var = h79Var.i;
                e79Var.setTag(2131296593, 1);
                x88Var.addView(e79Var);
                w88 w88Var = x88Var.E1;
                h79Var.s = true;
                h79Var.y = System.currentTimeMillis();
                String str = l79Var.f;
                int i4 = x88Var.s2;
                if (str != null) {
                    e = iu6.d0(i4).V(l79Var.f);
                    haa a = haa.a(x88Var.r1, l79Var.f);
                    a.H = w88Var.a;
                    a.Q = l.longValue();
                    jaa.B(x88Var.s2).q0(a);
                } else {
                    e = wm.e(i4, l79Var.g);
                    String V = s67.V(e, null, null);
                    if (V == null) {
                        if (x88Var.V1.getReactionsWindow() != null) {
                            x88Var.V1.getReactionsWindow().e();
                        }
                        x88Var.i0();
                        return;
                    }
                    haa a2 = haa.a(x88Var.r1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = l79Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = w88Var.a;
                    a2.Q = l.longValue();
                    jaa.B(x88Var.s2).q0(a2);
                }
                if (l.longValue() <= 0) {
                    v31 r = new d41(x88Var.S0, x88Var.r0).r(e, nd6.M0(2131746084, null), nd6.M0(2131743172, null), new z48(z78Var, (byte) 4));
                    r.j = 5000;
                    r.j();
                }
                if (x88Var.V1.getReactionsWindow() != null) {
                    x88Var.V1.getReactionsWindow().e();
                }
                x88Var.i0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                f73 f73Var = (f73) obj2;
                x88 x88Var2 = ((r88) obj4).x;
                c88 c88Var = x88Var2.S0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (x88Var2.s1) {
                        d41 d41Var2 = new d41(c88Var, f73Var);
                        if (z) {
                            M0 = nd6.M0(2131744204, null);
                        } else {
                            i5 = 2131623980;
                            M0 = nd6.M0(2131744352, null);
                        }
                        d41Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new d41(c88Var, f73Var).I(2131623990, nd6.M0(2131744206, null), nd6.M0(2131744205, null)).j();
                        return;
                    } else {
                        d41Var = new d41(c88Var, f73Var);
                        i2 = 2131744076;
                    }
                } else {
                    d41Var = new d41(c88Var, f73Var);
                    i = 2131624012;
                    i2 = 2131743502;
                }
                ht2.v(null, i2, d41Var, i, 36);
                return;
        }
    }

    public xw1(r88 r88Var, TL_stories.StoryItem storyItem, boolean z, f73 f73Var) {
        this.c = r88Var;
        this.d = storyItem;
        this.b = z;
        this.e = f73Var;
    }

    public xw1(ChatActivityEnterView chatActivityEnterView, ie ieVar, TLRPC.User user, boolean z) {
        this.c = chatActivityEnterView;
        this.d = ieVar;
        this.e = user;
        this.b = z;
    }
}
