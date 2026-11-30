package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class w5a implements b99 {
    public final cfb a;
    public final k6a b;

    public w5a(k6a k6aVar, cfb cfbVar) {
        this.b = k6aVar;
        this.a = cfbVar;
    }

    @Override
    public final boolean e(int i, View view) {
        final TL_stories.StoryView storyView;
        final ce7 s1;
        final TLRPC.User X1;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.InputStickerSet c;
        k6a k6aVar = this.b;
        g63 g63Var = k6aVar.s;
        int i2 = k6aVar.w;
        if (view instanceof m59) {
            final m59 m59Var = (m59) view;
            cfb cfbVar = this.a;
            if (cfbVar.w != null && (storyView = ((d6a) k6aVar.x.c.get(i)).b) != null && (X1 = (s1 = ce7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
                if (s1.x0.indexOfKey(X1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!X1.contact && uv2.r(i2).g0.get(Long.valueOf(X1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = k6aVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = cec.D(X1);
                if (TextUtils.isEmpty(X1.first_name)) {
                    if (TextUtils.isEmpty(X1.last_name)) {
                        str = "";
                    } else {
                        str = X1.last_name;
                    }
                } else {
                    str = X1.first_name;
                }
                int indexOf = str.indexOf(" ");
                if (indexOf > 2) {
                    str = str.substring(0, indexOf);
                }
                if (!D) {
                    gv5 I = gv5.I(cfbVar.w, g63Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(pqb.v0(pqb.h5, g63Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232396, sc6.a0(null, null, 2131744308, str), new Runnable(this) {
                        public final w5a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            m59 m59Var2 = m59Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            ce7 ce7Var = s1;
                            w5a w5aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ce7Var.O1().m0(user.id, true, true);
                                    k6a k6aVar2 = w5aVar.b;
                                    new e31(k6aVar2, k6aVar2.s).Q(2131624050, 36, sc6.a0(null, null, 2131744309, str3)).j();
                                    if (k6aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m59Var2.a(true, f);
                                    return;
                                default:
                                    ce7Var.O1().m0(user.id, false, true);
                                    k6a k6aVar3 = w5aVar.b;
                                    new e31(k6aVar3, k6aVar3.s).Q(2131623990, 36, sc6.a0(null, null, 2131744107, str3)).j();
                                    if (k6aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m59Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z3);
                    I.H();
                    I.u();
                    if (M && !z && !D) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    I.l(2131232231, sc6.a0(null, null, 2131744108, str2), new Runnable(this) {
                        public final w5a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            m59 m59Var2 = m59Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            ce7 ce7Var = s1;
                            w5a w5aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ce7Var.O1().m0(user.id, true, true);
                                    k6a k6aVar2 = w5aVar.b;
                                    new e31(k6aVar2, k6aVar2.s).Q(2131624050, 36, sc6.a0(null, null, 2131744309, str3)).j();
                                    if (k6aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m59Var2.a(true, f);
                                    return;
                                default:
                                    ce7Var.O1().m0(user.id, false, true);
                                    k6a k6aVar3 = w5aVar.b;
                                    new e31(k6aVar3, k6aVar3.s).Q(2131623990, 36, sc6.a0(null, null, 2131744107, str3)).j();
                                    if (k6aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m59Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z4);
                    I.H();
                    I.u();
                    if (!z2 && !z && !D) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    I.m(2131232423, new Runnable(this) {
                        public final w5a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            m59 m59Var2 = m59Var;
                            TLRPC.User user = X1;
                            ce7 ce7Var = s1;
                            w5a w5aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ce7Var.u(user.id);
                                    k6a k6aVar2 = w5aVar.b;
                                    new e31(k6aVar2, k6aVar2.s).e(true).j();
                                    if (k6aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m59Var2.a(true, f);
                                    return;
                                default:
                                    ce7Var.O1().m0(user.id, false, true);
                                    ce7Var.t5(null, user.id);
                                    k6a k6aVar3 = w5aVar.b;
                                    new e31(k6aVar3, k6aVar3.s).e(false).j();
                                    if (k6aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m59Var2.a(true, f);
                                    return;
                            }
                        }
                    }, sc6.M0(2131753677, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232075, sc6.M0(2131743558, null), new Runnable(this) {
                        public final w5a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            m59 m59Var2 = m59Var;
                            TLRPC.User user = X1;
                            ce7 ce7Var = s1;
                            w5a w5aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ce7Var.u(user.id);
                                    k6a k6aVar2 = w5aVar.b;
                                    new e31(k6aVar2, k6aVar2.s).e(true).j();
                                    if (k6aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m59Var2.a(true, f);
                                    return;
                                default:
                                    ce7Var.O1().m0(user.id, false, true);
                                    ce7Var.t5(null, user.id);
                                    k6a k6aVar3 = w5aVar.b;
                                    new e31(k6aVar3, k6aVar3.s).e(false).j();
                                    if (k6aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m59Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232423, new xq7(this, X1, str2, m59Var, storyView, (byte) 20), sc6.M0(2131744333, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = vl.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        u47 u47Var = new u47(k6aVar.w, 3, g63Var, k6aVar.getContext(), arrayList);
                        u47Var.setOnClickListener(new ix4(this, arrayList, I, (byte) 21));
                        I.q(u47Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        k6aVar.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
