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

    public vv1(ty1 ty1Var, Object obj, rp6 rp6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = ty1Var;
        this.b = obj;
        this.s = rp6Var;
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
        y57 threadMessage;
        y57 threadMessage2;
        fhc fhcVar;
        CharSequence charSequence;
        y57 threadMessage3;
        String str;
        y57 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                u57 u57Var = (u57) this.w;
                int i = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj2).b1((TLRPC.Document) obj, this.n, u57Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                rp6 rp6Var = (rp6) obj;
                ChatActivityEnterView chatActivityEnterView = ((ty1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                cv1 cv1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.a2(false, true, false, true);
                }
                az1 az1Var = chatActivityEnterView.O3;
                n7a n7aVar = null;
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
                    if (rp6Var != null) {
                        fhcVar = rp6Var.s;
                    } else {
                        fhcVar = null;
                    }
                    if (fhcVar != null && rp6Var != null) {
                        fhcVar.s = true;
                        boolean b2 = fhcVar.b();
                        fhcVar.s = false;
                        fhcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!rp6Var.b && (str2 = rp6Var.h) != null) {
                            obj5.c = str2;
                            if (rp6Var.c()) {
                                obj5.y = rp6Var.clone();
                            }
                        } else {
                            String str4 = rp6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = rp6Var.c;
                        obj5.f = rp6Var.g;
                        obj5.g = rp6Var.e;
                        obj5.p = rp6Var.d();
                        obj5.o = rp6Var.b;
                        obj5.q = rp6Var.j();
                        obj5.z = rp6Var.m;
                        obj5.A = rp6Var.P;
                        CharSequence charSequence2 = rp6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = rp6Var.n;
                        obj5.j = rp6Var.r;
                        obj5.h = rp6Var.x;
                        obj5.k = rp6Var.s;
                        obj5.r = rp6Var.L;
                        obj5.t = eaa.h(rp6Var.a);
                        obj5.u = rp6Var.M;
                        obj5.w = rp6Var.N;
                        obj5.x = rp6Var.c();
                        arrayList.add(obj5);
                        rp6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        y57 y57Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        ru1 ru1Var = chatActivityEnterView.K3;
                        y57 y57Var2 = chatActivityEnterView.O2;
                        if (cv1Var != null) {
                            n7aVar = cv1Var.W6();
                        }
                        eaa.W(a, arrayList, j, y57Var, threadMessage4, null, ru1Var, false, false, y57Var2, null, z5, i4, i3, false, null, n7aVar, chatActivityEnterView.o7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        eaa B = eaa.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        if (rp6Var != null) {
                            charSequence = rp6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        y57 y57Var3 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        ru1 ru1Var2 = chatActivityEnterView.K3;
                        if (cv1Var != null) {
                            n7aVar = cv1Var.W6();
                        }
                        B.u0(document, str3, j2, charSequence, fhcVar, y57Var3, threadMessage3, storyItem2, ru1Var2, null, z5, i4, i3, false, obj4, n7aVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        ot6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (fg3.B(chatActivityEnterView.F3)) {
                            ce7.s1(chatActivityEnterView.S.a).E4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            ot6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (fg3.B(chatActivityEnterView.F3)) {
                                ce7.s1(chatActivityEnterView.S.a).E4(obj4, botInlineResult.document);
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
                            y57 y57Var4 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            ru1 ru1Var3 = chatActivityEnterView.K3;
                            if (cv1Var != null) {
                                n7aVar = cv1Var.W6();
                            }
                            eaa.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, ru1Var3, y57Var4, threadMessage2, n7aVar, hashMap, botInlineResult, null, cv1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            eaa B2 = eaa.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            y57 y57Var5 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            ru1 ru1Var4 = chatActivityEnterView.K3;
                            if (cv1Var != null) {
                                n7aVar = cv1Var.W6();
                            }
                            B2.t0(document2, str3, j4, y57Var5, threadMessage, storyItem3, ru1Var4, null, z, i4, i3, false, obj4, n7aVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.z();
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

    public vv1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, u57 u57Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = u57Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
