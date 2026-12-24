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
public final class yy1 implements kyc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yy1(nm8 nm8Var, boolean z, pm9 pm9Var, View view) {
        this.a = (byte) 2;
        this.c = nm8Var;
        this.b = z;
        this.d = pm9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        lm9 lm9Var;
        TLRPC.Document document;
        d61 d61Var;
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
                c95 c95Var = new c95(chatActivityEnterView.getContext(), chatActivityEnterView.U, ((TLRPC.User) obj2).id, nq0.d(nq0.c(1, (List) obj)), null);
                c95Var.W0(z);
                c95Var.show();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                l31 l31Var = (l31) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.J1;
                if (l31Var != null) {
                    l31Var.b();
                }
                if (l != null) {
                    tLObject = pq7.v1(launchActivity.S).e2(l.longValue());
                }
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (R != null && (R instanceof yx1)) {
                        ((yx1) R).ac();
                        return;
                    }
                    return;
                }
                c95 c95Var2 = new c95(launchActivity, iArr[0], l.longValue(), null, null);
                if (z) {
                    c95Var2.o2 = true;
                    c95Var2.S1.O(false);
                }
                c95Var2.show();
                return;
            case 2:
                nm8 nm8Var = (nm8) obj4;
                pm9 pm9Var = (pm9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                jn8 jn8Var = nm8Var.a;
                if (z && pm9Var.f != null) {
                    try {
                        jn8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    lm9Var = new lm9(view.getContext(), null, jn8Var.J1, null, view, jn8Var.getMeasuredWidth() / 2.0f, jn8Var.getMeasuredHeight() / 2.0f, pm9Var, jn8Var.g2, 0, true);
                } else {
                    lm9Var = new lm9(view.getContext(), null, jn8Var.J1, null, view, jn8Var.getMeasuredWidth() / 2.0f, jn8Var.getMeasuredHeight() / 2.0f, pm9Var, jn8Var.g2, 2, true);
                    pm9Var = pm9Var;
                }
                lm9.B = lm9Var;
                im9 im9Var = lm9Var.i;
                im9Var.setTag(2131296593, 1);
                jn8Var.addView(im9Var);
                in8 in8Var = jn8Var.s1;
                lm9Var.s = true;
                lm9Var.y = System.currentTimeMillis();
                String str2 = pm9Var.f;
                int i3 = jn8Var.g2;
                if (str2 != null) {
                    document = x57.e0(i3).W(pm9Var.f);
                    cqa a = cqa.a(jn8Var.f1, pm9Var.f);
                    a.H = in8Var.a;
                    a.S = l2.longValue();
                    eqa.B(jn8Var.g2).q0(a);
                } else {
                    TLRPC.Document e = rn.e(i3, pm9Var.g);
                    String W = fi7.W(e, null, null);
                    if (W == null) {
                        if (jn8Var.J1.getReactionsWindow() != null) {
                            jn8Var.J1.getReactionsWindow().e();
                        }
                        jn8Var.c0();
                        return;
                    }
                    cqa a2 = cqa.a(jn8Var.f1, W);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = pm9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = W.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = in8Var.a;
                    a2.S = l2.longValue();
                    eqa.B(jn8Var.g2).q0(a2);
                    document = e;
                }
                if (l2.longValue() <= 0) {
                    w51 r = new d61(jn8Var.G0, jn8Var.f0).r(document, xo6.M0(2131745950, null), xo6.M0(2131742995, null), new x28(nm8Var, (byte) 23));
                    r.j = 5000;
                    r.j();
                }
                if (jn8Var.J1.getReactionsWindow() != null) {
                    jn8Var.J1.getReactionsWindow().e();
                }
                jn8Var.c0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                cb3 cb3Var = (cb3) obj2;
                jn8 jn8Var2 = ((en8) obj4).x;
                qm8 qm8Var = jn8Var2.G0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i4 = 2131623990;
                    if (jn8Var2.g1) {
                        d61 d61Var2 = new d61(qm8Var, cb3Var);
                        if (z) {
                            M0 = xo6.M0(2131744029, null);
                        } else {
                            i4 = 2131623980;
                            M0 = xo6.M0(2131744177, null);
                        }
                        d61Var2.Q(i4, 36, M0).j();
                        return;
                    } else if (z) {
                        new d61(qm8Var, cb3Var).I(2131623990, xo6.M0(2131744031, null), xo6.M0(2131744030, null)).j();
                        return;
                    } else {
                        d61Var = new d61(qm8Var, cb3Var);
                        i2 = 2131743901;
                    }
                } else {
                    d61Var = new d61(qm8Var, cb3Var);
                    i = 2131624012;
                    i2 = 2131743325;
                }
                ax2.v(null, i2, d61Var, i, 36);
                return;
        }
    }

    public yy1(en8 en8Var, TL_stories.StoryItem storyItem, boolean z, cb3 cb3Var) {
        this.a = (byte) 3;
        this.c = en8Var;
        this.d = storyItem;
        this.b = z;
        this.e = cb3Var;
    }

    public yy1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
