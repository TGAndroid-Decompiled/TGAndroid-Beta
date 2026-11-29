package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ww1 implements Runnable {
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

    public ww1(qz1 qz1Var, Object obj, lq6 lq6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = qz1Var;
        this.b = obj;
        this.s = lq6Var;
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
        s67 threadMessage;
        s67 threadMessage2;
        qhc qhcVar;
        CharSequence charSequence;
        s67 threadMessage3;
        String str;
        s67 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                o67 o67Var = (o67) this.w;
                int i = ChatActivityEnterView.f8;
                ((ChatActivityEnterView) obj2).d1((TLRPC.Document) obj, this.n, o67Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                lq6 lq6Var = (lq6) obj;
                ChatActivityEnterView chatActivityEnterView = ((qz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                zv1 zv1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.y();
                    }
                    chatActivityEnterView.c2(false, true, false, true);
                }
                xz1 xz1Var = chatActivityEnterView.O3;
                u7a u7aVar = null;
                if (xz1Var != null) {
                    storyItem = xz1Var.E0();
                } else {
                    storyItem = null;
                }
                Object obj3 = this.b;
                boolean z4 = obj3 instanceof TLRPC.Document;
                boolean z5 = this.c;
                int i2 = this.d;
                int i3 = this.e;
                Long l = this.h;
                int i4 = i2;
                String str3 = this.n;
                Object obj4 = this.w;
                if (z4) {
                    TLRPC.Document document = (TLRPC.Document) obj3;
                    if (lq6Var != null) {
                        qhcVar = lq6Var.s;
                    } else {
                        qhcVar = null;
                    }
                    if (qhcVar != null && lq6Var != null) {
                        qhcVar.s = true;
                        boolean b2 = qhcVar.b();
                        qhcVar.s = false;
                        qhcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!lq6Var.b && (str2 = lq6Var.h) != null) {
                            obj5.c = str2;
                            if (lq6Var.c()) {
                                obj5.y = lq6Var.clone();
                            }
                        } else {
                            String str4 = lq6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = lq6Var.c;
                        obj5.f = lq6Var.g;
                        obj5.g = lq6Var.e;
                        obj5.p = lq6Var.d();
                        obj5.o = lq6Var.b;
                        obj5.q = lq6Var.i();
                        obj5.z = lq6Var.m;
                        obj5.A = lq6Var.P;
                        CharSequence charSequence2 = lq6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = lq6Var.n;
                        obj5.j = lq6Var.r;
                        obj5.h = lq6Var.x;
                        obj5.k = lq6Var.s;
                        obj5.r = lq6Var.L;
                        obj5.t = jaa.h(lq6Var.a);
                        obj5.u = lq6Var.M;
                        obj5.w = lq6Var.N;
                        obj5.x = lq6Var.c();
                        arrayList.add(obj5);
                        lq6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        s67 s67Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        ov1 ov1Var = chatActivityEnterView.K3;
                        s67 s67Var2 = chatActivityEnterView.O2;
                        if (zv1Var != null) {
                            u7aVar = zv1Var.X6();
                        }
                        jaa.W(a, arrayList, j, s67Var, threadMessage4, null, ov1Var, false, false, s67Var2, null, z5, i4, i3, false, null, u7aVar, chatActivityEnterView.w7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        jaa B = jaa.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        if (lq6Var != null) {
                            charSequence = lq6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        s67 s67Var3 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        ov1 ov1Var2 = chatActivityEnterView.K3;
                        if (zv1Var != null) {
                            u7aVar = zv1Var.X6();
                        }
                        B.u0(document, str3, j2, charSequence, qhcVar, s67Var3, threadMessage3, storyItem2, ov1Var2, null, z5, i4, i3, false, obj4, u7aVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        iu6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (fh3.B(chatActivityEnterView.F3)) {
                            ye7.t1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            iu6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (fh3.B(chatActivityEnterView.F3)) {
                                ye7.t1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            zv1 zv1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            s67 s67Var4 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            ov1 ov1Var3 = chatActivityEnterView.K3;
                            if (zv1Var != null) {
                                u7aVar = zv1Var.X6();
                            }
                            jaa.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, ov1Var3, s67Var4, threadMessage2, u7aVar, hashMap, botInlineResult, null, zv1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            jaa B2 = jaa.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            s67 s67Var5 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            ov1 ov1Var4 = chatActivityEnterView.K3;
                            if (zv1Var != null) {
                                u7aVar = zv1Var.X6();
                            }
                            B2.t0(document2, str3, j4, s67Var5, threadMessage, storyItem3, ov1Var4, null, z, i4, i3, false, obj4, u7aVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.b2(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.y();
                        }
                    }
                }
                xz1 xz1Var2 = chatActivityEnterView.O3;
                if (xz1Var2 != null) {
                    xz1Var2.w(null, z, i4, 0, 0L);
                    return;
                }
                return;
        }
    }

    public ww1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, o67 o67Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = o67Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
