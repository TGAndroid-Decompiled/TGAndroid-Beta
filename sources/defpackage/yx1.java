package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yx1 implements Runnable {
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

    public yx1(w02 w02Var, Object obj, p07 p07Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = w02Var;
        this.b = obj;
        this.s = p07Var;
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
        ug7 threadMessage;
        ug7 threadMessage2;
        byc bycVar;
        CharSequence charSequence;
        ug7 threadMessage3;
        String str;
        ug7 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                qg7 qg7Var = (qg7) this.w;
                float f = ChatActivityEnterView.j9;
                ((ChatActivityEnterView) obj2).d1((TLRPC.Document) obj, this.n, qg7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                p07 p07Var = (p07) obj;
                ChatActivityEnterView chatActivityEnterView = ((w02) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                zw1 zw1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.c2(false, true, false, true);
                }
                c12 c12Var = chatActivityEnterView.R3;
                yla ylaVar = null;
                if (c12Var != null) {
                    storyItem = c12Var.x0();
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
                    if (p07Var != null) {
                        bycVar = p07Var.s;
                    } else {
                        bycVar = null;
                    }
                    if (bycVar != null && p07Var != null) {
                        bycVar.s = true;
                        boolean b2 = bycVar.b();
                        bycVar.s = false;
                        bycVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!p07Var.b && (str2 = p07Var.h) != null) {
                            obj5.c = str2;
                            if (p07Var.c()) {
                                obj5.y = p07Var.clone();
                            }
                        } else {
                            String str4 = p07Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = p07Var.c;
                        obj5.f = p07Var.g;
                        obj5.g = p07Var.e;
                        obj5.p = p07Var.d();
                        obj5.o = p07Var.b;
                        obj5.q = p07Var.i();
                        obj5.z = p07Var.m;
                        obj5.A = p07Var.P;
                        CharSequence charSequence2 = p07Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = p07Var.n;
                        obj5.j = p07Var.r;
                        obj5.h = p07Var.x;
                        obj5.k = p07Var.s;
                        obj5.r = p07Var.L;
                        obj5.t = noa.h(p07Var.a);
                        obj5.u = p07Var.M;
                        obj5.w = p07Var.N;
                        obj5.x = p07Var.c();
                        arrayList.add(obj5);
                        p07Var.e();
                        k5 a = k5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        ug7 ug7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        ow1 ow1Var = chatActivityEnterView.N3;
                        ug7 ug7Var2 = chatActivityEnterView.R2;
                        if (zw1Var != null) {
                            ylaVar = zw1Var.d7();
                        }
                        noa.W(a, arrayList, j, ug7Var, threadMessage4, null, ow1Var, false, false, ug7Var2, null, z5, i3, i2, false, null, ylaVar, chatActivityEnterView.y8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        noa B = noa.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        if (p07Var != null) {
                            charSequence = p07Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        ug7 ug7Var3 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        ow1 ow1Var2 = chatActivityEnterView.N3;
                        if (zw1Var != null) {
                            ylaVar = zw1Var.d7();
                        }
                        B.u0(document, str3, j2, charSequence, bycVar, ug7Var3, threadMessage3, storyItem2, ow1Var2, null, z5, i3, i2, false, obj4, ylaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        l47.d0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (gl3.B(chatActivityEnterView.I3)) {
                            ep7.s1(chatActivityEnterView.V.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            l47.d0(chatActivityEnterView.U).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (gl3.B(chatActivityEnterView.I3)) {
                                ep7.s1(chatActivityEnterView.V.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            zw1 zw1Var2 = chatActivityEnterView.H3;
                            k5 k5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            ug7 ug7Var4 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            ow1 ow1Var3 = chatActivityEnterView.N3;
                            if (zw1Var != null) {
                                ylaVar = zw1Var.d7();
                            }
                            noa.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, ow1Var3, ug7Var4, threadMessage2, ylaVar, hashMap, botInlineResult, null, zw1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            noa B2 = noa.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.I3;
                            ug7 ug7Var5 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            ow1 ow1Var4 = chatActivityEnterView.N3;
                            if (zw1Var != null) {
                                ylaVar = zw1Var.d7();
                            }
                            B2.t0(document2, str3, j4, ug7Var5, threadMessage, storyItem3, ow1Var4, null, z, i3, i2, false, obj4, ylaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.b2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                c12 c12Var2 = chatActivityEnterView.R3;
                if (c12Var2 != null) {
                    c12Var2.o(null, z, i3, 0, 0L);
                    return;
                }
                return;
        }
    }

    public yx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, qg7 qg7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = qg7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
