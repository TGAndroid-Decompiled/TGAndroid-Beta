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

    public yw1(tz1 tz1Var, Object obj, bw6 bw6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = tz1Var;
        this.b = obj;
        this.s = bw6Var;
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
        dc7 threadMessage;
        dc7 threadMessage2;
        ydf ydfVar;
        CharSequence charSequence;
        dc7 threadMessage3;
        String str;
        dc7 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                yb7 yb7Var = (yb7) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).h1((TLRPC.Document) obj, this.n, yb7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                bw6 bw6Var = (bw6) obj;
                ChatActivityEnterView chatActivityEnterView = ((tz1) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                yv1 yv1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.g2(false, true, false, true);
                }
                zz1 zz1Var = chatActivityEnterView.R3;
                zea zeaVar = null;
                if (zz1Var != null) {
                    storyItem = zz1Var.k0();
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
                    if (bw6Var != null) {
                        ydfVar = bw6Var.s;
                    } else {
                        ydfVar = null;
                    }
                    if (ydfVar != null && bw6Var != null) {
                        ydfVar.s = true;
                        boolean b2 = ydfVar.b();
                        ydfVar.s = false;
                        ydfVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!bw6Var.b && (str2 = bw6Var.h) != null) {
                            obj5.c = str2;
                            if (bw6Var.c()) {
                                obj5.y = bw6Var.clone();
                            }
                        } else {
                            String str4 = bw6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = bw6Var.c;
                        obj5.f = bw6Var.g;
                        obj5.g = bw6Var.e;
                        obj5.p = bw6Var.d();
                        obj5.o = bw6Var.b;
                        obj5.q = bw6Var.i();
                        obj5.z = bw6Var.m;
                        obj5.A = bw6Var.P;
                        CharSequence charSequence2 = bw6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = bw6Var.n;
                        obj5.j = bw6Var.r;
                        obj5.h = bw6Var.x;
                        obj5.k = bw6Var.s;
                        obj5.r = bw6Var.L;
                        obj5.t = oha.h(bw6Var.a);
                        obj5.u = bw6Var.M;
                        obj5.w = bw6Var.N;
                        obj5.x = bw6Var.c();
                        arrayList.add(obj5);
                        bw6Var.e();
                        j5 a = j5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        dc7 dc7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        pv1 pv1Var = chatActivityEnterView.N3;
                        dc7 dc7Var2 = chatActivityEnterView.R2;
                        if (yv1Var != null) {
                            zeaVar = yv1Var.h7();
                        }
                        oha.W(a, arrayList, j, dc7Var, threadMessage4, null, pv1Var, false, false, dc7Var2, null, z5, i3, i2, false, null, zeaVar, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        oha B = oha.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        if (bw6Var != null) {
                            charSequence = bw6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        dc7 dc7Var3 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        pv1 pv1Var2 = chatActivityEnterView.N3;
                        if (yv1Var != null) {
                            zeaVar = yv1Var.h7();
                        }
                        B.u0(document, str3, j2, charSequence, ydfVar, dc7Var3, threadMessage3, storyItem2, pv1Var2, null, z5, i3, i2, false, obj4, zeaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        zz6.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (gj3.B(chatActivityEnterView.I3)) {
                            mk7.w1(chatActivityEnterView.V.a).J4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof ntb) {
                        ntb ntbVar = (ntb) obj3;
                        if (ntbVar.document != null) {
                            zz6.e0(chatActivityEnterView.U).c(ntbVar.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (gj3.B(chatActivityEnterView.I3)) {
                                mk7.w1(chatActivityEnterView.V.a).J4(obj4, ntbVar.document);
                            }
                        }
                        k2d k2dVar = (k2d) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", ntbVar.id);
                        hashMap.put("query_id", String.valueOf(ntbVar.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            yv1 yv1Var2 = chatActivityEnterView.H3;
                            j5 j5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            dc7 dc7Var4 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            pv1 pv1Var3 = chatActivityEnterView.N3;
                            if (yv1Var != null) {
                                zeaVar = yv1Var.h7();
                            }
                            oha.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), j5Var, pv1Var3, dc7Var4, threadMessage2, zeaVar, ntbVar, hashMap, null, yv1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            oha B2 = oha.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = ntbVar.document;
                            long j4 = chatActivityEnterView.I3;
                            dc7 dc7Var5 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            pv1 pv1Var4 = chatActivityEnterView.N3;
                            if (yv1Var != null) {
                                zeaVar = yv1Var.h7();
                            }
                            B2.t0(document2, str3, j4, dc7Var5, threadMessage, storyItem3, pv1Var4, null, z, i3, i2, false, obj4, zeaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                zz1 zz1Var2 = chatActivityEnterView.R3;
                if (zz1Var2 != null) {
                    zz1Var2.o(null, z, i3, 0, 0L);
                    return;
                }
                return;
        }
    }

    public yw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, yb7 yb7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = yb7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
