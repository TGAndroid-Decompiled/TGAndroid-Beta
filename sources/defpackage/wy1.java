package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class wy1 implements cxc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wy1(nl8 nl8Var, boolean z, pl9 pl9Var, View view) {
        this.a = (byte) 2;
        this.c = nl8Var;
        this.b = z;
        this.d = pl9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        ll9 ll9Var;
        TLRPC.Document document;
        b61 b61Var;
        int i;
        int i2;
        String M0;
        byte b = this.a;
        TLObject tLObject = null;
        Object obj2 = this.e;
        boolean z = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                float f = ChatActivityEnterView.s9;
                ((ef) obj3).dismiss();
                b95 b95Var = new b95(chatActivityEnterView.getContext(), chatActivityEnterView.U, ((TLRPC.User) obj2).id, mq0.d(mq0.c(1, (List) obj)), null);
                b95Var.W0(z);
                b95Var.show();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                j31 j31Var = (j31) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                if (j31Var != null) {
                    j31Var.b();
                }
                if (l != null) {
                    tLObject = cq7.w1(launchActivity.S).f2(l.longValue());
                }
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (R != null && (R instanceof wx1)) {
                        ((wx1) R).bc();
                        return;
                    }
                    return;
                }
                b95 b95Var2 = new b95(launchActivity, iArr[0], l.longValue(), null, null);
                if (z) {
                    b95Var2.o2 = true;
                    b95Var2.S1.O(false);
                }
                b95Var2.show();
                return;
            case 2:
                nl8 nl8Var = (nl8) obj4;
                pl9 pl9Var = (pl9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                jm8 jm8Var = nl8Var.a;
                if (z && pl9Var.f != null) {
                    try {
                        jm8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ll9Var = new ll9(view.getContext(), null, jm8Var.J1, null, view, jm8Var.getMeasuredWidth() / 2.0f, jm8Var.getMeasuredHeight() / 2.0f, pl9Var, jm8Var.g2, 0, true);
                } else {
                    ll9Var = new ll9(view.getContext(), null, jm8Var.J1, null, view, jm8Var.getMeasuredWidth() / 2.0f, jm8Var.getMeasuredHeight() / 2.0f, pl9Var, jm8Var.g2, 2, true);
                    pl9Var = pl9Var;
                }
                ll9.B = ll9Var;
                il9 il9Var = ll9Var.i;
                il9Var.setTag(2131296593, 1);
                jm8Var.addView(il9Var);
                im8 im8Var = jm8Var.s1;
                ll9Var.s = true;
                ll9Var.y = System.currentTimeMillis();
                String str2 = pl9Var.f;
                int i3 = jm8Var.g2;
                if (str2 != null) {
                    document = i57.e0(i3).W(pl9Var.f);
                    cpa a = cpa.a(jm8Var.f1, pl9Var.f);
                    a.H = im8Var.a;
                    a.S = l2.longValue();
                    epa.B(jm8Var.g2).q0(a);
                } else {
                    TLRPC.Document e = rn.e(i3, pl9Var.g);
                    String W = qh7.W(e, null, null);
                    if (W == null) {
                        if (jm8Var.J1.getReactionsWindow() != null) {
                            jm8Var.J1.getReactionsWindow().e();
                        }
                        jm8Var.c0();
                        return;
                    }
                    cpa a2 = cpa.a(jm8Var.f1, W);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = pl9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = W.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = im8Var.a;
                    a2.S = l2.longValue();
                    epa.B(jm8Var.g2).q0(a2);
                    document = e;
                }
                if (l2.longValue() <= 0) {
                    u51 r = new b61(jm8Var.G0, jm8Var.f0).r(document, uo6.M0(2131745953, null), uo6.M0(2131742998, null), new p18(nl8Var, (byte) 25));
                    r.j = 5000;
                    r.j();
                }
                if (jm8Var.J1.getReactionsWindow() != null) {
                    jm8Var.J1.getReactionsWindow().e();
                }
                jm8Var.c0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                ab3 ab3Var = (ab3) obj2;
                jm8 jm8Var2 = ((em8) obj4).x;
                ql8 ql8Var = jm8Var2.G0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i4 = 2131623990;
                    if (jm8Var2.g1) {
                        b61 b61Var2 = new b61(ql8Var, ab3Var);
                        if (z) {
                            M0 = uo6.M0(2131744032, null);
                        } else {
                            i4 = 2131623980;
                            M0 = uo6.M0(2131744180, null);
                        }
                        b61Var2.Q(i4, 36, M0).j();
                        return;
                    } else if (z) {
                        new b61(ql8Var, ab3Var).I(2131623990, uo6.M0(2131744034, null), uo6.M0(2131744033, null)).j();
                        return;
                    } else {
                        b61Var = new b61(ql8Var, ab3Var);
                        i2 = 2131743904;
                    }
                } else {
                    b61Var = new b61(ql8Var, ab3Var);
                    i = 2131624012;
                    i2 = 2131743328;
                }
                yw2.v(null, i2, b61Var, i, 36);
                return;
        }
    }

    public wy1(em8 em8Var, TL_stories.StoryItem storyItem, boolean z, ab3 ab3Var) {
        this.a = (byte) 3;
        this.c = em8Var;
        this.d = storyItem;
        this.b = z;
        this.e = ab3Var;
    }

    public wy1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
