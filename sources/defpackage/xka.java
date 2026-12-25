package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class xka implements kn9 {
    public final nvb a;
    public final mla b;

    public xka(mla mlaVar, nvb nvbVar) {
        this.b = mlaVar;
        this.a = nvbVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final cq7 w1;
        final TLRPC.User b2;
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
        mla mlaVar = this.b;
        ab3 ab3Var = mlaVar.s;
        int i2 = mlaVar.w;
        if (view instanceof yj9) {
            final yj9 yj9Var = (yj9) view;
            nvb nvbVar = this.a;
            if (nvbVar.w != null && (storyView = ((fla) mlaVar.x.c.get(i)).b) != null && (b2 = (w1 = cq7.w1(i2)).b2(Long.valueOf(storyView.user_id))) != null) {
                if (w1.C0.indexOfKey(b2.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!b2.contact && h03.r(i2).j0.get(Long.valueOf(b2.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = mlaVar.b(storyView);
                boolean M = w1.S1().M(storyView);
                boolean D = lvc.D(b2);
                if (TextUtils.isEmpty(b2.first_name)) {
                    if (TextUtils.isEmpty(b2.last_name)) {
                        str = "";
                    } else {
                        str = b2.last_name;
                    }
                } else {
                    str = b2.first_name;
                }
                int indexOf = str.indexOf(" ");
                if (indexOf > 2) {
                    str = str.substring(0, indexOf);
                }
                if (!D) {
                    d76 I = d76.I(nvbVar.w, ab3Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(d7c.u0(d7c.b5, ab3Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232403, uo6.a0(null, null, 2131744112, str), new Runnable(this) {
                        public final xka b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            yj9 yj9Var2 = yj9Var;
                            String str3 = str2;
                            TLRPC.User user = b2;
                            cq7 cq7Var = w1;
                            xka xkaVar = this.b;
                            switch (b3) {
                                case 0:
                                    cq7Var.S1().m0(user.id, true, true);
                                    mla mlaVar2 = xkaVar.b;
                                    new b61(mlaVar2, mlaVar2.s).Q(2131624066, 36, uo6.a0(null, null, 2131744113, str3)).j();
                                    if (mlaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    yj9Var2.a(true, f);
                                    return;
                                default:
                                    cq7Var.S1().m0(user.id, false, true);
                                    mla mlaVar3 = xkaVar.b;
                                    new b61(mlaVar3, mlaVar3.s).Q(2131623990, 36, uo6.a0(null, null, 2131743911, str3)).j();
                                    if (mlaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    yj9Var2.a(true, f);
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
                    I.l(2131232238, uo6.a0(null, null, 2131743912, str2), new Runnable(this) {
                        public final xka b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            yj9 yj9Var2 = yj9Var;
                            String str3 = str2;
                            TLRPC.User user = b2;
                            cq7 cq7Var = w1;
                            xka xkaVar = this.b;
                            switch (b3) {
                                case 0:
                                    cq7Var.S1().m0(user.id, true, true);
                                    mla mlaVar2 = xkaVar.b;
                                    new b61(mlaVar2, mlaVar2.s).Q(2131624066, 36, uo6.a0(null, null, 2131744113, str3)).j();
                                    if (mlaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    yj9Var2.a(true, f);
                                    return;
                                default:
                                    cq7Var.S1().m0(user.id, false, true);
                                    mla mlaVar3 = xkaVar.b;
                                    new b61(mlaVar3, mlaVar3.s).Q(2131623990, 36, uo6.a0(null, null, 2131743911, str3)).j();
                                    if (mlaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    yj9Var2.a(true, f);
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
                    I.m(2131232430, new Runnable(this) {
                        public final xka b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            yj9 yj9Var2 = yj9Var;
                            TLRPC.User user = b2;
                            cq7 cq7Var = w1;
                            xka xkaVar = this.b;
                            switch (b3) {
                                case 0:
                                    cq7Var.u(user.id);
                                    mla mlaVar2 = xkaVar.b;
                                    new b61(mlaVar2, mlaVar2.s).e(true).j();
                                    if (mlaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    yj9Var2.a(true, f);
                                    return;
                                default:
                                    cq7Var.S1().m0(user.id, false, true);
                                    cq7Var.z5(null, user.id);
                                    mla mlaVar3 = xkaVar.b;
                                    new b61(mlaVar3, mlaVar3.s).e(false).j();
                                    if (mlaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    yj9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, uo6.M0(2131753646, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232082, uo6.M0(2131743360, null), new Runnable(this) {
                        public final xka b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            yj9 yj9Var2 = yj9Var;
                            TLRPC.User user = b2;
                            cq7 cq7Var = w1;
                            xka xkaVar = this.b;
                            switch (b3) {
                                case 0:
                                    cq7Var.u(user.id);
                                    mla mlaVar2 = xkaVar.b;
                                    new b61(mlaVar2, mlaVar2.s).e(true).j();
                                    if (mlaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    yj9Var2.a(true, f);
                                    return;
                                default:
                                    cq7Var.S1().m0(user.id, false, true);
                                    cq7Var.z5(null, user.id);
                                    mla mlaVar3 = xkaVar.b;
                                    new b61(mlaVar3, mlaVar3.s).e(false).j();
                                    if (mlaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    yj9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232430, new fz7(this, b2, str2, yj9Var, storyView, (byte) 22), uo6.M0(2131744137, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = rn.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        mg7 mg7Var = new mg7(mlaVar.w, 3, ab3Var, mlaVar.getContext(), arrayList);
                        mg7Var.setOnClickListener(new o75(this, arrayList, I, (byte) 21));
                        I.q(mg7Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        mlaVar.performHapticFeedback(0, 1);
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
