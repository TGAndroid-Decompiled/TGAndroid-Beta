package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class zy1 implements Runnable {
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

    public zy1(u12 u12Var, Object obj, a27 a27Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = u12Var;
        this.b = obj;
        this.s = a27Var;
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
        fi7 threadMessage;
        fi7 threadMessage2;
        n0d n0dVar;
        CharSequence charSequence;
        fi7 threadMessage3;
        String str;
        fi7 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                bi7 bi7Var = (bi7) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).h1((TLRPC.Document) obj, this.n, bi7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                a27 a27Var = (a27) obj;
                ChatActivityEnterView chatActivityEnterView = ((u12) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                yx1 yx1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.z();
                    }
                    chatActivityEnterView.g2(false, true, false, true);
                }
                a22 a22Var = chatActivityEnterView.R3;
                pna pnaVar = null;
                if (a22Var != null) {
                    storyItem = a22Var.y0();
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
                    if (a27Var != null) {
                        n0dVar = a27Var.s;
                    } else {
                        n0dVar = null;
                    }
                    if (n0dVar != null && a27Var != null) {
                        n0dVar.s = true;
                        boolean b2 = n0dVar.b();
                        n0dVar.s = false;
                        n0dVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!a27Var.b && (str2 = a27Var.h) != null) {
                            obj5.c = str2;
                            if (a27Var.c()) {
                                obj5.y = a27Var.clone();
                            }
                        } else {
                            String str4 = a27Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = a27Var.c;
                        obj5.f = a27Var.g;
                        obj5.g = a27Var.e;
                        obj5.p = a27Var.d();
                        obj5.o = a27Var.b;
                        obj5.q = a27Var.i();
                        obj5.z = a27Var.m;
                        obj5.A = a27Var.P;
                        CharSequence charSequence2 = a27Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = a27Var.n;
                        obj5.j = a27Var.r;
                        obj5.h = a27Var.x;
                        obj5.k = a27Var.s;
                        obj5.r = a27Var.L;
                        obj5.t = eqa.h(a27Var.a);
                        obj5.u = a27Var.M;
                        obj5.w = a27Var.N;
                        obj5.x = a27Var.c();
                        arrayList.add(obj5);
                        a27Var.e();
                        k5 a = k5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        fi7 fi7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        nx1 nx1Var = chatActivityEnterView.N3;
                        fi7 fi7Var2 = chatActivityEnterView.R2;
                        if (yx1Var != null) {
                            pnaVar = yx1Var.e7();
                        }
                        eqa.W(a, arrayList, j, fi7Var, threadMessage4, null, nx1Var, false, false, fi7Var2, null, z5, i3, i2, false, null, pnaVar, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        eqa B = eqa.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        if (a27Var != null) {
                            charSequence = a27Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        fi7 fi7Var3 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        nx1 nx1Var2 = chatActivityEnterView.N3;
                        if (yx1Var != null) {
                            pnaVar = yx1Var.e7();
                        }
                        B.u0(document, str3, j2, charSequence, n0dVar, fi7Var3, threadMessage3, storyItem2, nx1Var2, null, z5, i3, i2, false, obj4, pnaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        x57.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (km3.B(chatActivityEnterView.I3)) {
                            pq7.v1(chatActivityEnterView.V.a).J4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            x57.e0(chatActivityEnterView.U).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (km3.B(chatActivityEnterView.I3)) {
                                pq7.v1(chatActivityEnterView.V.a).J4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            yx1 yx1Var2 = chatActivityEnterView.H3;
                            k5 k5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            fi7 fi7Var4 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            nx1 nx1Var3 = chatActivityEnterView.N3;
                            if (yx1Var != null) {
                                pnaVar = yx1Var.e7();
                            }
                            eqa.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, nx1Var3, fi7Var4, threadMessage2, pnaVar, hashMap, botInlineResult, null, yx1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            eqa B2 = eqa.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.I3;
                            fi7 fi7Var5 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            nx1 nx1Var4 = chatActivityEnterView.N3;
                            if (yx1Var != null) {
                                pnaVar = yx1Var.e7();
                            }
                            B2.t0(document2, str3, j4, fi7Var5, threadMessage, storyItem3, nx1Var4, null, z, i3, i2, false, obj4, pnaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.z();
                        }
                    }
                }
                a22 a22Var2 = chatActivityEnterView.R3;
                if (a22Var2 != null) {
                    a22Var2.p(null, z, i3, 0, 0L);
                    return;
                }
                return;
        }
    }

    public zy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, bi7 bi7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = bi7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
