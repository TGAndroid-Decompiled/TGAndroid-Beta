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

    public yw1(sz1 sz1Var, Object obj, uu6 uu6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = sz1Var;
        this.b = obj;
        this.s = uu6Var;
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
        xa7 threadMessage;
        xa7 threadMessage2;
        daf dafVar;
        CharSequence charSequence;
        xa7 threadMessage3;
        String str;
        xa7 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                sa7 sa7Var = (sa7) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).h1((TLRPC.Document) obj, this.n, sa7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                uu6 uu6Var = (uu6) obj;
                ChatActivityEnterView chatActivityEnterView = ((sz1) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                yv1 yv1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.g2(false, true, false, true);
                }
                yz1 yz1Var = chatActivityEnterView.R3;
                fda fdaVar = null;
                if (yz1Var != null) {
                    storyItem = yz1Var.j0();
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
                    if (uu6Var != null) {
                        dafVar = uu6Var.s;
                    } else {
                        dafVar = null;
                    }
                    if (dafVar != null && uu6Var != null) {
                        dafVar.s = true;
                        boolean b2 = dafVar.b();
                        dafVar.s = false;
                        dafVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!uu6Var.b && (str2 = uu6Var.h) != null) {
                            obj5.c = str2;
                            if (uu6Var.c()) {
                                obj5.y = uu6Var.clone();
                            }
                        } else {
                            String str4 = uu6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = uu6Var.c;
                        obj5.f = uu6Var.g;
                        obj5.g = uu6Var.e;
                        obj5.p = uu6Var.d();
                        obj5.o = uu6Var.b;
                        obj5.q = uu6Var.i();
                        obj5.z = uu6Var.m;
                        obj5.A = uu6Var.P;
                        CharSequence charSequence2 = uu6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = uu6Var.n;
                        obj5.j = uu6Var.r;
                        obj5.h = uu6Var.x;
                        obj5.k = uu6Var.s;
                        obj5.r = uu6Var.L;
                        obj5.t = vfa.h(uu6Var.a);
                        obj5.u = uu6Var.M;
                        obj5.w = uu6Var.N;
                        obj5.x = uu6Var.c();
                        arrayList.add(obj5);
                        uu6Var.e();
                        j5 a = j5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        xa7 xa7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        pv1 pv1Var = chatActivityEnterView.N3;
                        xa7 xa7Var2 = chatActivityEnterView.R2;
                        if (yv1Var != null) {
                            fdaVar = yv1Var.h7();
                        }
                        vfa.W(a, arrayList, j, xa7Var, threadMessage4, null, pv1Var, false, false, xa7Var2, null, z5, i3, i2, false, null, fdaVar, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        vfa B = vfa.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        if (uu6Var != null) {
                            charSequence = uu6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        xa7 xa7Var3 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        pv1 pv1Var2 = chatActivityEnterView.N3;
                        if (yv1Var != null) {
                            fdaVar = yv1Var.h7();
                        }
                        B.u0(document, str3, j2, charSequence, dafVar, xa7Var3, threadMessage3, storyItem2, pv1Var2, null, z5, i3, i2, false, obj4, fdaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        sy6.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (fj3.B(chatActivityEnterView.I3)) {
                            gj7.w1(chatActivityEnterView.V.a).L4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof frb) {
                        frb frbVar = (frb) obj3;
                        if (frbVar.document != null) {
                            sy6.e0(chatActivityEnterView.U).c(frbVar.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (fj3.B(chatActivityEnterView.I3)) {
                                gj7.w1(chatActivityEnterView.V.a).L4(obj4, frbVar.document);
                            }
                        }
                        qzc qzcVar = (qzc) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", frbVar.id);
                        hashMap.put("query_id", String.valueOf(frbVar.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            yv1 yv1Var2 = chatActivityEnterView.H3;
                            j5 j5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            xa7 xa7Var4 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            pv1 pv1Var3 = chatActivityEnterView.N3;
                            if (yv1Var != null) {
                                fdaVar = yv1Var.h7();
                            }
                            vfa.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), j5Var, pv1Var3, xa7Var4, threadMessage2, fdaVar, frbVar, hashMap, null, yv1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            vfa B2 = vfa.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = frbVar.document;
                            long j4 = chatActivityEnterView.I3;
                            xa7 xa7Var5 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            pv1 pv1Var4 = chatActivityEnterView.N3;
                            if (yv1Var != null) {
                                fdaVar = yv1Var.h7();
                            }
                            B2.t0(document2, str3, j4, xa7Var5, threadMessage, storyItem3, pv1Var4, null, z, i3, i2, false, obj4, fdaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                yz1 yz1Var2 = chatActivityEnterView.R3;
                if (yz1Var2 != null) {
                    yz1Var2.o(null, z, i3, 0, 0L);
                    return;
                }
                return;
        }
    }

    public yw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, sa7 sa7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = sa7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
