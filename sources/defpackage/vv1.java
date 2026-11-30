package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vv1 implements Runnable {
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

    public vv1(ty1 ty1Var, Object obj, uq6 uq6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = ty1Var;
        this.b = obj;
        this.s = uq6Var;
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
        a77 threadMessage;
        a77 threadMessage2;
        nic nicVar;
        CharSequence charSequence;
        a77 threadMessage3;
        String str;
        a77 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                w67 w67Var = (w67) this.w;
                int i = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj2).b1((TLRPC.Document) obj, this.n, w67Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                uq6 uq6Var = (uq6) obj;
                ChatActivityEnterView chatActivityEnterView = ((ty1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                cv1 cv1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.y();
                    }
                    chatActivityEnterView.a2(false, true, false, true);
                }
                az1 az1Var = chatActivityEnterView.O3;
                u8a u8aVar = null;
                if (az1Var != null) {
                    storyItem = az1Var.F0();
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
                    if (uq6Var != null) {
                        nicVar = uq6Var.s;
                    } else {
                        nicVar = null;
                    }
                    if (nicVar != null && uq6Var != null) {
                        nicVar.s = true;
                        boolean b2 = nicVar.b();
                        nicVar.s = false;
                        nicVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!uq6Var.b && (str2 = uq6Var.h) != null) {
                            obj5.c = str2;
                            if (uq6Var.c()) {
                                obj5.y = uq6Var.clone();
                            }
                        } else {
                            String str4 = uq6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = uq6Var.c;
                        obj5.f = uq6Var.g;
                        obj5.g = uq6Var.e;
                        obj5.p = uq6Var.d();
                        obj5.o = uq6Var.b;
                        obj5.q = uq6Var.i();
                        obj5.z = uq6Var.m;
                        obj5.A = uq6Var.P;
                        CharSequence charSequence2 = uq6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = uq6Var.n;
                        obj5.j = uq6Var.r;
                        obj5.h = uq6Var.x;
                        obj5.k = uq6Var.s;
                        obj5.r = uq6Var.L;
                        obj5.t = kba.h(uq6Var.a);
                        obj5.u = uq6Var.M;
                        obj5.w = uq6Var.N;
                        obj5.x = uq6Var.c();
                        arrayList.add(obj5);
                        uq6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        a77 a77Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        ru1 ru1Var = chatActivityEnterView.K3;
                        a77 a77Var2 = chatActivityEnterView.O2;
                        if (cv1Var != null) {
                            u8aVar = cv1Var.W6();
                        }
                        kba.W(a, arrayList, j, a77Var, threadMessage4, null, ru1Var, false, false, a77Var2, null, z5, i4, i3, false, null, u8aVar, chatActivityEnterView.o7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        kba B = kba.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        if (uq6Var != null) {
                            charSequence = uq6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        a77 a77Var3 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        ru1 ru1Var2 = chatActivityEnterView.K3;
                        if (cv1Var != null) {
                            u8aVar = cv1Var.W6();
                        }
                        B.u0(document, str3, j2, charSequence, nicVar, a77Var3, threadMessage3, storyItem2, ru1Var2, null, z5, i4, i3, false, obj4, u8aVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        qu6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (ig3.B(chatActivityEnterView.F3)) {
                            ef7.s1(chatActivityEnterView.S.a).E4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            qu6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (ig3.B(chatActivityEnterView.F3)) {
                                ef7.s1(chatActivityEnterView.S.a).E4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            cv1 cv1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            a77 a77Var4 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            ru1 ru1Var3 = chatActivityEnterView.K3;
                            if (cv1Var != null) {
                                u8aVar = cv1Var.W6();
                            }
                            kba.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, ru1Var3, a77Var4, threadMessage2, u8aVar, hashMap, botInlineResult, null, cv1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            kba B2 = kba.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            a77 a77Var5 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            ru1 ru1Var4 = chatActivityEnterView.K3;
                            if (cv1Var != null) {
                                u8aVar = cv1Var.W6();
                            }
                            B2.t0(document2, str3, j4, a77Var5, threadMessage, storyItem3, ru1Var4, null, z, i4, i3, false, obj4, u8aVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.y();
                        }
                    }
                }
                az1 az1Var2 = chatActivityEnterView.O3;
                if (az1Var2 != null) {
                    az1Var2.x(null, z, i4, 0, 0L);
                    return;
                }
                return;
        }
    }

    public vv1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, w67 w67Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = w67Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
