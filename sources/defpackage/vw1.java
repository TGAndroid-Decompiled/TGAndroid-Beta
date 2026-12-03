package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vw1 implements Runnable {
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

    public vw1(tz1 tz1Var, Object obj, ms6 ms6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = tz1Var;
        this.b = obj;
        this.s = ms6Var;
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
        u87 threadMessage;
        u87 threadMessage2;
        pkc pkcVar;
        CharSequence charSequence;
        u87 threadMessage3;
        String str;
        u87 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                q87 q87Var = (q87) this.w;
                int i = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, q87Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                ms6 ms6Var = (ms6) obj;
                ChatActivityEnterView chatActivityEnterView = ((tz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                cw1 cw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.y();
                    }
                    chatActivityEnterView.Z1(false, true, false, true);
                }
                a02 a02Var = chatActivityEnterView.O3;
                naa naaVar = null;
                if (a02Var != null) {
                    storyItem = a02Var.E0();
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
                    if (ms6Var != null) {
                        pkcVar = ms6Var.s;
                    } else {
                        pkcVar = null;
                    }
                    if (pkcVar != null && ms6Var != null) {
                        pkcVar.s = true;
                        boolean b2 = pkcVar.b();
                        pkcVar.s = false;
                        pkcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!ms6Var.b && (str2 = ms6Var.h) != null) {
                            obj5.c = str2;
                            if (ms6Var.c()) {
                                obj5.y = ms6Var.clone();
                            }
                        } else {
                            String str4 = ms6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = ms6Var.c;
                        obj5.f = ms6Var.g;
                        obj5.g = ms6Var.e;
                        obj5.p = ms6Var.d();
                        obj5.o = ms6Var.b;
                        obj5.q = ms6Var.i();
                        obj5.z = ms6Var.m;
                        obj5.A = ms6Var.P;
                        CharSequence charSequence2 = ms6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = ms6Var.n;
                        obj5.j = ms6Var.r;
                        obj5.h = ms6Var.x;
                        obj5.k = ms6Var.s;
                        obj5.r = ms6Var.L;
                        obj5.t = dda.h(ms6Var.a);
                        obj5.u = ms6Var.M;
                        obj5.w = ms6Var.N;
                        obj5.x = ms6Var.c();
                        arrayList.add(obj5);
                        ms6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        u87 u87Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        rv1 rv1Var = chatActivityEnterView.K3;
                        u87 u87Var2 = chatActivityEnterView.O2;
                        if (cw1Var != null) {
                            naaVar = cw1Var.X6();
                        }
                        dda.W(a, arrayList, j, u87Var, threadMessage4, null, rv1Var, false, false, u87Var2, null, z5, i4, i3, false, null, naaVar, chatActivityEnterView.p7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        dda B = dda.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        if (ms6Var != null) {
                            charSequence = ms6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        u87 u87Var3 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        rv1 rv1Var2 = chatActivityEnterView.K3;
                        if (cw1Var != null) {
                            naaVar = cw1Var.X6();
                        }
                        B.u0(document, str3, j2, charSequence, pkcVar, u87Var3, threadMessage3, storyItem2, rv1Var2, null, z5, i4, i3, false, obj4, naaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        iw6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (vh3.B(chatActivityEnterView.F3)) {
                            ah7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            iw6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (vh3.B(chatActivityEnterView.F3)) {
                                ah7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            cw1 cw1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            u87 u87Var4 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            rv1 rv1Var3 = chatActivityEnterView.K3;
                            if (cw1Var != null) {
                                naaVar = cw1Var.X6();
                            }
                            dda.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, rv1Var3, u87Var4, threadMessage2, naaVar, hashMap, botInlineResult, null, cw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            dda B2 = dda.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            u87 u87Var5 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            rv1 rv1Var4 = chatActivityEnterView.K3;
                            if (cw1Var != null) {
                                naaVar = cw1Var.X6();
                            }
                            B2.t0(document2, str3, j4, u87Var5, threadMessage, storyItem3, rv1Var4, null, z, i4, i3, false, obj4, naaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.y();
                        }
                    }
                }
                a02 a02Var2 = chatActivityEnterView.O3;
                if (a02Var2 != null) {
                    a02Var2.w(null, z, i4, 0, 0L);
                    return;
                }
                return;
        }
    }

    public vw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, q87 q87Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = q87Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
