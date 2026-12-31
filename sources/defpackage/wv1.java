package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class wv1 implements Runnable {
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

    public wv1(ry1 ry1Var, Object obj, ds6 ds6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = ry1Var;
        this.b = obj;
        this.s = ds6Var;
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
        e0d e0dVar;
        boolean z;
        z77 threadMessage;
        z77 threadMessage2;
        bmf bmfVar;
        CharSequence charSequence;
        z77 threadMessage3;
        String str;
        z77 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                v77 v77Var = (v77) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).i1((TLRPC.Document) obj, this.n, v77Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                ds6 ds6Var = (ds6) obj;
                ChatActivityEnterView chatActivityEnterView = ((ry1) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                wu1 wu1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.h2(false, true, false, true);
                }
                vy1 vy1Var = chatActivityEnterView.R3;
                v8a v8aVar = null;
                if (vy1Var != null) {
                    e0dVar = vy1Var.r0();
                } else {
                    e0dVar = null;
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
                    if (ds6Var != null) {
                        bmfVar = ds6Var.s;
                    } else {
                        bmfVar = null;
                    }
                    if (bmfVar != null && ds6Var != null) {
                        bmfVar.s = true;
                        boolean b2 = bmfVar.b();
                        bmfVar.s = false;
                        bmfVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!ds6Var.b && (str2 = ds6Var.h) != null) {
                            obj5.c = str2;
                            if (ds6Var.c()) {
                                obj5.y = ds6Var.clone();
                            }
                        } else {
                            String str4 = ds6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = ds6Var.c;
                        obj5.f = ds6Var.g;
                        obj5.g = ds6Var.e;
                        obj5.p = ds6Var.d();
                        obj5.o = ds6Var.b;
                        obj5.q = ds6Var.i();
                        obj5.z = ds6Var.m;
                        obj5.A = ds6Var.P;
                        CharSequence charSequence2 = ds6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = ds6Var.n;
                        obj5.j = ds6Var.r;
                        obj5.h = ds6Var.x;
                        obj5.k = ds6Var.s;
                        obj5.r = ds6Var.L;
                        obj5.t = hba.h(ds6Var.a);
                        obj5.u = ds6Var.M;
                        obj5.w = ds6Var.N;
                        obj5.x = ds6Var.c();
                        arrayList.add(obj5);
                        ds6Var.e();
                        l5 a = l5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        z77 z77Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        nu1 nu1Var = chatActivityEnterView.N3;
                        z77 z77Var2 = chatActivityEnterView.R2;
                        if (wu1Var != null) {
                            v8aVar = wu1Var.h7();
                        }
                        hba.W(a, arrayList, j, z77Var, threadMessage4, null, nu1Var, false, false, z77Var2, null, z5, i3, i2, false, null, v8aVar, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        hba B = hba.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        if (ds6Var != null) {
                            charSequence = ds6Var.a;
                        } else {
                            charSequence = null;
                        }
                        e0d e0dVar2 = e0dVar;
                        z77 z77Var3 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        nu1 nu1Var2 = chatActivityEnterView.N3;
                        if (wu1Var != null) {
                            v8aVar = wu1Var.h7();
                        }
                        B.u0(document, str3, j2, charSequence, bmfVar, z77Var3, threadMessage3, e0dVar2, nu1Var2, null, z5, i3, i2, false, obj4, v8aVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        cw6.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (nth.B(chatActivityEnterView.I3)) {
                            gg7.w1(chatActivityEnterView.V.a).J4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    e0d e0dVar3 = e0dVar;
                    if (obj3 instanceof pmb) {
                        pmb pmbVar = (pmb) obj3;
                        if (pmbVar.document != null) {
                            cw6.e0(chatActivityEnterView.U).c(pmbVar.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (nth.B(chatActivityEnterView.I3)) {
                                gg7.w1(chatActivityEnterView.V.a).J4(obj4, pmbVar.document);
                            }
                        }
                        s8d s8dVar = (s8d) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", pmbVar.id);
                        hashMap.put("query_id", String.valueOf(pmbVar.query_id));
                        hashMap.put("force_gif", "1");
                        if (e0dVar3 == null) {
                            wu1 wu1Var2 = chatActivityEnterView.H3;
                            l5 l5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            z77 z77Var4 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            nu1 nu1Var3 = chatActivityEnterView.N3;
                            if (wu1Var != null) {
                                v8aVar = wu1Var.h7();
                            }
                            hba.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), l5Var, nu1Var3, z77Var4, threadMessage2, v8aVar, pmbVar, null, hashMap, wu1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            hba B2 = hba.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = pmbVar.document;
                            long j4 = chatActivityEnterView.I3;
                            z77 z77Var5 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            nu1 nu1Var4 = chatActivityEnterView.N3;
                            if (wu1Var != null) {
                                v8aVar = wu1Var.h7();
                            }
                            B2.t0(document2, str3, j4, z77Var5, threadMessage, e0dVar3, nu1Var4, null, z, i3, i2, false, obj4, v8aVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.g2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                vy1 vy1Var2 = chatActivityEnterView.R3;
                if (vy1Var2 != null) {
                    vy1Var2.K(null, z, i3, 0, 0L);
                    return;
                }
                return;
        }
    }

    public wv1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, v77 v77Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = v77Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
