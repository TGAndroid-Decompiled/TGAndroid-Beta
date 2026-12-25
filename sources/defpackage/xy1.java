package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xy1 implements Runnable {
    public final byte a = 0;
    public final Object b;
    public final boolean c;
    public final int d;
    public final int e;
    public final boolean f;
    public final Long h;
    public final String n;
    public final Object r;
    public final Object s;
    public final Object w;

    public xy1(s12 s12Var, Object obj, l17 l17Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = s12Var;
        this.b = obj;
        this.s = l17Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.h = l;
        this.n = str;
        this.w = obj2;
    }

    @Override
    public final void run() {
        TL_stories.StoryItem storyItem;
        boolean z;
        qh7 threadMessage;
        qh7 threadMessage2;
        bzc bzcVar;
        CharSequence charSequence;
        qh7 threadMessage3;
        String str;
        qh7 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                mh7 mh7Var = (mh7) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).h1((TLRPC.Document) obj, this.n, mh7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                l17 l17Var = (l17) obj;
                ChatActivityEnterView chatActivityEnterView = ((s12) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                wx1 wx1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.z();
                    }
                    chatActivityEnterView.g2(false, true, false, true);
                }
                y12 y12Var = chatActivityEnterView.R3;
                pma pmaVar = null;
                if (y12Var != null) {
                    storyItem = y12Var.x0();
                } else {
                    storyItem = null;
                }
                Object obj3 = this.b;
                boolean z4 = obj3 instanceof TLRPC.Document;
                boolean z5 = this.c;
                int i = this.d;
                int i2 = this.e;
                Long l = this.h;
                int i3 = i;
                String str3 = this.n;
                Object obj4 = this.w;
                if (z4) {
                    TLRPC.Document document = (TLRPC.Document) obj3;
                    if (l17Var != null) {
                        bzcVar = l17Var.s;
                    } else {
                        bzcVar = null;
                    }
                    if (bzcVar != null && l17Var != null) {
                        bzcVar.s = true;
                        boolean b2 = bzcVar.b();
                        bzcVar.s = false;
                        bzcVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!l17Var.b && (str2 = l17Var.h) != null) {
                            obj5.c = str2;
                            if (l17Var.c()) {
                                obj5.y = l17Var.clone();
                            }
                        } else {
                            String str4 = l17Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = l17Var.c;
                        obj5.f = l17Var.g;
                        obj5.g = l17Var.e;
                        obj5.p = l17Var.d();
                        obj5.o = l17Var.b;
                        obj5.q = l17Var.i();
                        obj5.z = l17Var.m;
                        obj5.A = l17Var.P;
                        CharSequence charSequence2 = l17Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = l17Var.n;
                        obj5.j = l17Var.r;
                        obj5.h = l17Var.x;
                        obj5.k = l17Var.s;
                        obj5.r = l17Var.L;
                        obj5.t = epa.h(l17Var.a);
                        obj5.u = l17Var.M;
                        obj5.w = l17Var.N;
                        obj5.x = l17Var.c();
                        arrayList.add(obj5);
                        l17Var.e();
                        k5 a = k5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        qh7 qh7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        lx1 lx1Var = chatActivityEnterView.N3;
                        qh7 qh7Var2 = chatActivityEnterView.R2;
                        if (wx1Var != null) {
                            pmaVar = wx1Var.e7();
                        }
                        epa.W(a, arrayList, j, qh7Var, threadMessage4, null, lx1Var, false, false, qh7Var2, null, z5, i3, i2, false, null, pmaVar, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        epa B = epa.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        if (l17Var != null) {
                            charSequence = l17Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        qh7 qh7Var3 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        lx1 lx1Var2 = chatActivityEnterView.N3;
                        if (wx1Var != null) {
                            pmaVar = wx1Var.e7();
                        }
                        B.u0(document, str3, j2, charSequence, bzcVar, qh7Var3, threadMessage3, storyItem2, lx1Var2, null, z5, i3, i2, false, obj4, pmaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        i57.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (im3.B(chatActivityEnterView.I3)) {
                            cq7.w1(chatActivityEnterView.V.a).K4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            i57.e0(chatActivityEnterView.U).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (im3.B(chatActivityEnterView.I3)) {
                                cq7.w1(chatActivityEnterView.V.a).K4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            wx1 wx1Var2 = chatActivityEnterView.H3;
                            k5 k5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            qh7 qh7Var4 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            lx1 lx1Var3 = chatActivityEnterView.N3;
                            if (wx1Var != null) {
                                pmaVar = wx1Var.e7();
                            }
                            epa.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, lx1Var3, qh7Var4, threadMessage2, pmaVar, hashMap, botInlineResult, null, wx1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            epa B2 = epa.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.I3;
                            qh7 qh7Var5 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            lx1 lx1Var4 = chatActivityEnterView.N3;
                            if (wx1Var != null) {
                                pmaVar = wx1Var.e7();
                            }
                            B2.t0(document2, str3, j4, qh7Var5, threadMessage, storyItem3, lx1Var4, null, z, i3, i2, false, obj4, pmaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.z();
                        }
                    }
                }
                y12 y12Var2 = chatActivityEnterView.R3;
                if (y12Var2 != null) {
                    y12Var2.p(null, z, i3, 0, 0L);
                    return;
                }
                return;
        }
    }

    public xy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, mh7 mh7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = mh7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
