package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class w8a implements cc9 {
    public final hib a;
    public final k9a b;

    public w8a(k9a k9aVar, hib hibVar) {
        this.b = k9aVar;
        this.a = hibVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final zg7 s1;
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
        k9a k9aVar = this.b;
        w73 w73Var = k9aVar.s;
        int i2 = k9aVar.w;
        if (view instanceof n89) {
            final n89 n89Var = (n89) view;
            hib hibVar = this.a;
            if (hibVar.w != null && (storyView = ((d9a) k9aVar.x.c.get(i)).b) != null && (X1 = (s1 = zg7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
                if (s1.x0.indexOfKey(X1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!X1.contact && ix2.r(i2).g0.get(Long.valueOf(X1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = k9aVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = mhc.D(X1);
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
                    cy5 I = cy5.I(hibVar.w, w73Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(xtb.v0(xtb.h5, w73Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232396, pf6.a0(null, null, 2131744302, str), new Runnable(this) {
                        public final w8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            n89 n89Var2 = n89Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            zg7 zg7Var = s1;
                            w8a w8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    zg7Var.O1().m0(user.id, true, true);
                                    k9a k9aVar2 = w8aVar.b;
                                    new b41(k9aVar2, k9aVar2.s).Q(2131624050, 36, pf6.a0(null, null, 2131744303, str3)).j();
                                    if (k9aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    n89Var2.a(true, f);
                                    return;
                                default:
                                    zg7Var.O1().m0(user.id, false, true);
                                    k9a k9aVar3 = w8aVar.b;
                                    new b41(k9aVar3, k9aVar3.s).Q(2131623990, 36, pf6.a0(null, null, 2131744101, str3)).j();
                                    if (k9aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    n89Var2.a(true, f);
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
                    I.l(2131232231, pf6.a0(null, null, 2131744102, str2), new Runnable(this) {
                        public final w8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            n89 n89Var2 = n89Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            zg7 zg7Var = s1;
                            w8a w8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    zg7Var.O1().m0(user.id, true, true);
                                    k9a k9aVar2 = w8aVar.b;
                                    new b41(k9aVar2, k9aVar2.s).Q(2131624050, 36, pf6.a0(null, null, 2131744303, str3)).j();
                                    if (k9aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    n89Var2.a(true, f);
                                    return;
                                default:
                                    zg7Var.O1().m0(user.id, false, true);
                                    k9a k9aVar3 = w8aVar.b;
                                    new b41(k9aVar3, k9aVar3.s).Q(2131623990, 36, pf6.a0(null, null, 2131744101, str3)).j();
                                    if (k9aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    n89Var2.a(true, f);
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
                        public final w8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            n89 n89Var2 = n89Var;
                            TLRPC.User user = X1;
                            zg7 zg7Var = s1;
                            w8a w8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    zg7Var.u(user.id);
                                    k9a k9aVar2 = w8aVar.b;
                                    new b41(k9aVar2, k9aVar2.s).e(true).j();
                                    if (k9aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    n89Var2.a(true, f);
                                    return;
                                default:
                                    zg7Var.O1().m0(user.id, false, true);
                                    zg7Var.s5(null, user.id);
                                    k9a k9aVar3 = w8aVar.b;
                                    new b41(k9aVar3, k9aVar3.s).e(false).j();
                                    if (k9aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    n89Var2.a(true, f);
                                    return;
                            }
                        }
                    }, pf6.M0(2131753677, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232075, pf6.M0(2131743552, null), new Runnable(this) {
                        public final w8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            n89 n89Var2 = n89Var;
                            TLRPC.User user = X1;
                            zg7 zg7Var = s1;
                            w8a w8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    zg7Var.u(user.id);
                                    k9a k9aVar2 = w8aVar.b;
                                    new b41(k9aVar2, k9aVar2.s).e(true).j();
                                    if (k9aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    n89Var2.a(true, f);
                                    return;
                                default:
                                    zg7Var.O1().m0(user.id, false, true);
                                    zg7Var.s5(null, user.id);
                                    k9a k9aVar3 = w8aVar.b;
                                    new b41(k9aVar3, k9aVar3.s).e(false).j();
                                    if (k9aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    n89Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232423, new zt7(this, X1, str2, n89Var, storyView, (byte) 20), pf6.M0(2131744327, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = dm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        o77 o77Var = new o77(k9aVar.w, 3, w73Var, k9aVar.getContext(), arrayList);
                        o77Var.setOnClickListener(new uz4(this, arrayList, I, (byte) 21));
                        I.q(o77Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        k9aVar.performHapticFeedback(0, 1);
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
