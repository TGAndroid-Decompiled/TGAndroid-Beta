package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class yla implements ko9 {
    public final lwb a;
    public final mma b;

    public yla(mma mmaVar, lwb lwbVar) {
        this.b = mmaVar;
        this.a = lwbVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final pq7 v1;
        final TLRPC.User a2;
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
        mma mmaVar = this.b;
        cb3 cb3Var = mmaVar.s;
        int i2 = mmaVar.w;
        if (view instanceof zk9) {
            final zk9 zk9Var = (zk9) view;
            lwb lwbVar = this.a;
            if (lwbVar.w != null && (storyView = ((fma) mmaVar.x.c.get(i)).b) != null && (a2 = (v1 = pq7.v1(i2)).a2(Long.valueOf(storyView.user_id))) != null) {
                if (v1.C0.indexOfKey(a2.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!a2.contact && j03.r(i2).j0.get(Long.valueOf(a2.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = mmaVar.b(storyView);
                boolean M = v1.R1().M(storyView);
                boolean D = uwc.D(a2);
                if (TextUtils.isEmpty(a2.first_name)) {
                    if (TextUtils.isEmpty(a2.last_name)) {
                        str = "";
                    } else {
                        str = a2.last_name;
                    }
                } else {
                    str = a2.first_name;
                }
                int indexOf = str.indexOf(" ");
                if (indexOf > 2) {
                    str = str.substring(0, indexOf);
                }
                if (!D) {
                    g76 I = g76.I(lwbVar.w, cb3Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(l8c.u0(l8c.b5, cb3Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232403, xo6.a0(null, null, 2131744109, str), new Runnable(this) {
                        public final yla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            zk9 zk9Var2 = zk9Var;
                            String str3 = str2;
                            TLRPC.User user = a2;
                            pq7 pq7Var = v1;
                            yla ylaVar = this.b;
                            switch (b2) {
                                case 0:
                                    pq7Var.R1().m0(user.id, true, true);
                                    mma mmaVar2 = ylaVar.b;
                                    new d61(mmaVar2, mmaVar2.s).Q(2131624066, 36, xo6.a0(null, null, 2131744110, str3)).j();
                                    if (mmaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    zk9Var2.a(true, f);
                                    return;
                                default:
                                    pq7Var.R1().m0(user.id, false, true);
                                    mma mmaVar3 = ylaVar.b;
                                    new d61(mmaVar3, mmaVar3.s).Q(2131623990, 36, xo6.a0(null, null, 2131743908, str3)).j();
                                    if (mmaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    zk9Var2.a(true, f);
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
                    I.l(2131232238, xo6.a0(null, null, 2131743909, str2), new Runnable(this) {
                        public final yla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            zk9 zk9Var2 = zk9Var;
                            String str3 = str2;
                            TLRPC.User user = a2;
                            pq7 pq7Var = v1;
                            yla ylaVar = this.b;
                            switch (b2) {
                                case 0:
                                    pq7Var.R1().m0(user.id, true, true);
                                    mma mmaVar2 = ylaVar.b;
                                    new d61(mmaVar2, mmaVar2.s).Q(2131624066, 36, xo6.a0(null, null, 2131744110, str3)).j();
                                    if (mmaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    zk9Var2.a(true, f);
                                    return;
                                default:
                                    pq7Var.R1().m0(user.id, false, true);
                                    mma mmaVar3 = ylaVar.b;
                                    new d61(mmaVar3, mmaVar3.s).Q(2131623990, 36, xo6.a0(null, null, 2131743908, str3)).j();
                                    if (mmaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    zk9Var2.a(true, f);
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
                        public final yla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            zk9 zk9Var2 = zk9Var;
                            TLRPC.User user = a2;
                            pq7 pq7Var = v1;
                            yla ylaVar = this.b;
                            switch (b2) {
                                case 0:
                                    pq7Var.u(user.id);
                                    mma mmaVar2 = ylaVar.b;
                                    new d61(mmaVar2, mmaVar2.s).e(true).j();
                                    if (mmaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    zk9Var2.a(true, f);
                                    return;
                                default:
                                    pq7Var.R1().m0(user.id, false, true);
                                    pq7Var.y5(null, user.id);
                                    mma mmaVar3 = ylaVar.b;
                                    new d61(mmaVar3, mmaVar3.s).e(false).j();
                                    if (mmaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    zk9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, xo6.M0(2131753646, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232082, xo6.M0(2131743357, null), new Runnable(this) {
                        public final yla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            zk9 zk9Var2 = zk9Var;
                            TLRPC.User user = a2;
                            pq7 pq7Var = v1;
                            yla ylaVar = this.b;
                            switch (b2) {
                                case 0:
                                    pq7Var.u(user.id);
                                    mma mmaVar2 = ylaVar.b;
                                    new d61(mmaVar2, mmaVar2.s).e(true).j();
                                    if (mmaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    zk9Var2.a(true, f);
                                    return;
                                default:
                                    pq7Var.R1().m0(user.id, false, true);
                                    pq7Var.y5(null, user.id);
                                    mma mmaVar3 = ylaVar.b;
                                    new d61(mmaVar3, mmaVar3.s).e(false).j();
                                    if (mmaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    zk9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232430, new tz7(this, a2, str2, zk9Var, storyView, (byte) 22), xo6.M0(2131744134, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = rn.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        bh7 bh7Var = new bh7(mmaVar.w, 3, cb3Var, mmaVar.getContext(), arrayList);
                        bh7Var.setOnClickListener(new r75(this, arrayList, I, (byte) 21));
                        I.q(bh7Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        mmaVar.performHapticFeedback(0, 1);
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
