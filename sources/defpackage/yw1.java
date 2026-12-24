package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yw1 implements Runnable {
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

    public yw1(qz1 qz1Var, Object obj, xv6 xv6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = qz1Var;
        this.b = obj;
        this.s = xv6Var;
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
        fc7 threadMessage;
        fc7 threadMessage2;
        fsc fscVar;
        CharSequence charSequence;
        fc7 threadMessage3;
        String str;
        fc7 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                bc7 bc7Var = (bc7) this.w;
                int i = ChatActivityEnterView.V7;
                ((ChatActivityEnterView) obj2).b1((TLRPC.Document) obj, this.n, bc7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                xv6 xv6Var = (xv6) obj;
                ChatActivityEnterView chatActivityEnterView = ((qz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                zv1 zv1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.a2(false, true, false, true);
                }
                xz1 xz1Var = chatActivityEnterView.O3;
                zfa zfaVar = null;
                if (xz1Var != null) {
                    storyItem = xz1Var.o0();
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
                    if (xv6Var != null) {
                        fscVar = xv6Var.s;
                    } else {
                        fscVar = null;
                    }
                    if (fscVar != null && xv6Var != null) {
                        fscVar.s = true;
                        boolean b2 = fscVar.b();
                        fscVar.s = false;
                        fscVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!xv6Var.b && (str2 = xv6Var.h) != null) {
                            obj5.c = str2;
                            if (xv6Var.c()) {
                                obj5.y = xv6Var.clone();
                            }
                        } else {
                            String str4 = xv6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = xv6Var.c;
                        obj5.f = xv6Var.g;
                        obj5.g = xv6Var.e;
                        obj5.p = xv6Var.d();
                        obj5.o = xv6Var.b;
                        obj5.q = xv6Var.i();
                        obj5.z = xv6Var.m;
                        obj5.A = xv6Var.P;
                        CharSequence charSequence2 = xv6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = xv6Var.n;
                        obj5.j = xv6Var.r;
                        obj5.h = xv6Var.x;
                        obj5.k = xv6Var.s;
                        obj5.r = xv6Var.L;
                        obj5.t = pia.h(xv6Var.a);
                        obj5.u = xv6Var.M;
                        obj5.w = xv6Var.N;
                        obj5.x = xv6Var.c();
                        arrayList.add(obj5);
                        xv6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        fc7 fc7Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        ov1 ov1Var = chatActivityEnterView.K3;
                        fc7 fc7Var2 = chatActivityEnterView.O2;
                        if (zv1Var != null) {
                            zfaVar = zv1Var.W6();
                        }
                        pia.W(a, arrayList, j, fc7Var, threadMessage4, null, ov1Var, false, false, fc7Var2, null, z5, i4, i3, false, null, zfaVar, chatActivityEnterView.l7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        pia B = pia.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        if (xv6Var != null) {
                            charSequence = xv6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        fc7 fc7Var3 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        ov1 ov1Var2 = chatActivityEnterView.K3;
                        if (zv1Var != null) {
                            zfaVar = zv1Var.W6();
                        }
                        B.u0(document, str3, j2, charSequence, fscVar, fc7Var3, threadMessage3, storyItem2, ov1Var2, null, z5, i4, i3, false, obj4, zfaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        uz6.e0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (qi3.B(chatActivityEnterView.F3)) {
                            pk7.u1(chatActivityEnterView.S.a).H4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            uz6.e0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (qi3.B(chatActivityEnterView.F3)) {
                                pk7.u1(chatActivityEnterView.S.a).H4(obj4, botInlineResult.document);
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
                            fc7 fc7Var4 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            ov1 ov1Var3 = chatActivityEnterView.K3;
                            if (zv1Var != null) {
                                zfaVar = zv1Var.W6();
                            }
                            pia.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, ov1Var3, fc7Var4, threadMessage2, zfaVar, hashMap, botInlineResult, null, zv1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            pia B2 = pia.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            fc7 fc7Var5 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            ov1 ov1Var4 = chatActivityEnterView.K3;
                            if (zv1Var != null) {
                                zfaVar = zv1Var.W6();
                            }
                            B2.t0(document2, str3, j4, fc7Var5, threadMessage, storyItem3, ov1Var4, null, z, i4, i3, false, obj4, zfaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.z();
                        }
                    }
                }
                xz1 xz1Var2 = chatActivityEnterView.O3;
                if (xz1Var2 != null) {
                    xz1Var2.u(null, z, i4, 0, 0L);
                    return;
                }
                return;
        }
    }

    public yw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, bc7 bc7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = bc7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
