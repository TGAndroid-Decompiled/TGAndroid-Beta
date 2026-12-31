package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.ui.ActionBar.e;
public final class ws implements fb9 {
    public final byte a;
    public final ss7 b;
    public final Object c;
    public final Object d;

    public ws(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (ss7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void f(int i, View view) {
        b7a b7aVar;
        s8d user;
        tcd tcdVar;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        ss7 ss7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                ct ctVar = (ct) ss7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                bt btVar = (bt) view;
                u56 u56Var = (u56) ctVar.i3.get(i);
                if (u56Var.e && !zhf.n()) {
                    eVar.showDialog(new gq8(eVar, 10, true));
                    return;
                } else if (!f2i.a(u56Var)) {
                    m86 m86Var = new m86(context);
                    m86Var.a = i;
                    ctVar.j3.v0(m86Var);
                    f2i.b(u56Var);
                    int i3 = bt.h;
                    btVar.b(true, true);
                    for (int i4 = 0; i4 < ctVar.getChildCount(); i4++) {
                        bt btVar2 = (bt) ctVar.getChildAt(i4);
                        if (btVar2 != btVar) {
                            btVar2.b(false, true);
                        }
                    }
                    ws7.e().k(302, 5, u56Var);
                    return;
                } else {
                    return;
                }
            case 1:
                i15 i15Var = (i15) ss7Var;
                LinkedHashMap linkedHashMap = i15Var.Y1;
                p39 p39Var = (p39) obj;
                oh2 oh2Var = (oh2) obj2;
                jy0 jy0Var = i15Var.c;
                aff G = i15Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        sk.l(i15Var.getContext(), rf6.M0(2131751161, null), rf6.M0(2131751166, null), null, new a15(i15Var, (byte) 0), new z05(i15Var, (byte) 1), false, false, i15Var.K0).u();
                        return;
                    } else if (p39Var != null) {
                        if (G.J(g15.class)) {
                            i15Var.e1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof s8d) {
                            i15Var.e1(((s8d) obj3).id);
                            return;
                        } else if (obj3 instanceof iqb) {
                            i15Var.e1(-((iqb) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof s8d) {
                            if (oh2Var != null) {
                                s8d s8dVar = (s8d) obj4;
                                rb9 rb9Var = i15Var.m1;
                                if (linkedHashMap.remove(Long.valueOf(s8dVar.id)) == null) {
                                    int size = linkedHashMap.size();
                                    i15Var.T1.getClass();
                                    if (size >= 10) {
                                        new j41(jy0Var, i15Var.K0).Q(2131623982, 36, rf6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            jy0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(s8dVar.id), s8dVar);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(s8dVar.id));
                                for (int i5 = 0; i5 < i15Var.h2.H.size(); i5++) {
                                    aff G2 = i15Var.h2.G(i5);
                                    if (G2 != null && (G2.H instanceof s8d) && G2.y == s8dVar.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < rb9Var.getChildCount(); i6++) {
                                    View childAt = rb9Var.getChildAt(i6);
                                    if ((childAt instanceof b7a) && (user = (b7aVar = (b7a) childAt).getUser()) != null && user.id == s8dVar.id) {
                                        b7aVar.c(containsKey, true);
                                    }
                                }
                                k61 k61Var = i15Var.Z1;
                                if (k61Var != null) {
                                    k61Var.c(linkedHashMap.size(), true);
                                    k61Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            s8d s8dVar2 = (s8d) obj4;
                            pm.x1(i15Var.o2);
                            if (i15Var.R1) {
                                y1b y1bVar = new y1b(i15Var.getContext(), i15Var.K0, s8dVar2, new z05(i15Var, (byte) 2));
                                if (!pm.S1()) {
                                    y1bVar.U(i15Var.i1);
                                }
                                y1bVar.show();
                                return;
                            } else if (iif.b(s8dVar2.id)) {
                                c50.w(rf6.a0(null, null, 2131743155, nth.s(s8dVar2.id)), new j41(jy0Var, i15Var.K0), 2131624012, 36);
                                return;
                            } else {
                                d25 d25Var = new d25(i15Var.getContext(), i15Var.a, s8dVar2.id, fp0.d(fp0.c(1, i15Var.g2)), new a15(i15Var, (byte) 2));
                                long j = s8dVar2.id;
                                r7g r7gVar = i15Var.S1;
                                if (r7gVar != null && r7gVar.j(j)) {
                                    z = true;
                                }
                                d25Var.W0(z);
                                d25Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                ra8 ra8Var = (ra8) ss7Var;
                tc6 tc6Var = (tc6) view;
                yc6 yc6Var = tc6Var.O;
                wx5 I = wx5.I((ueb) obj, new j63(), view);
                I.p(15, -1, rf6.a0(null, null, 2131748444, rf6.x(yc6Var.d, true)));
                I.k();
                I.b(2131232281, rf6.M0(2131747318, null), new b36((efb) obj2, yc6Var, (byte) 19), false);
                I.l(2131232118, rf6.M0(2131751690, null), new b36(ra8Var, tc6Var, (byte) 20), !yc6Var.e);
                I.l(2131232123, rf6.M0(2131751521, null), new b36(ra8Var, yc6Var, (byte) 21), (ra8Var.Q == zhf.h(ra8Var.R).e() || ra8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((d09) ss7Var).v0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                u5a u5aVar = (u5a) ss7Var;
                yjf yjfVar = (yjf) obj;
                j63 j63Var = (j63) obj2;
                if (view instanceof mia) {
                    z77 message = ((mia) view).getMessage();
                    if (message != null) {
                        ls3.q(u5aVar.a).v(u5aVar);
                        if (u5aVar.a2 != null) {
                            le4.I(u5aVar.a).g(u5aVar.a2.I0());
                            u5aVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                u5aVar.a2 = message;
                                ls3.q(u5aVar.a).a(W0, message, u5aVar);
                                le4.I(u5aVar.a).a0(message.I0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        u5aVar.Z1.a(message);
                        u5a u5aVar2 = u5aVar.U1;
                        if (u5aVar2 != null) {
                            u5aVar2.dismiss();
                        }
                        u5aVar.dismiss();
                        return;
                    }
                    return;
                }
                aff G3 = u5aVar.i2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new u5a(u5aVar.getContext(), true, u5aVar, yjfVar, j63Var).show();
                        return;
                    } else if (i7 == 2) {
                        u5aVar.Y1.b();
                        return;
                    } else if (i7 == 3) {
                        u5aVar.Y0();
                        return;
                    } else if (i7 == 4) {
                        u5aVar.X0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                qbb qbbVar = (qbb) ss7Var;
                Context context2 = (Context) obj2;
                deb debVar = (deb) obj;
                zv3 zv3Var = qbbVar.T1;
                zv3 zv3Var2 = qbbVar.S1;
                aff G4 = qbbVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(obb.class) && (tcdVar = qbbVar.a2) != null && !qbb.X0(tcdVar)) {
                        kbb kbbVar = new kbb(context2, qbbVar.a);
                        r96 r96Var = new r96();
                        r96Var.c = zv3Var2.d.getText().toString();
                        if (qbbVar.g2) {
                            str = zv3Var.d.getText().toString();
                        }
                        r96Var.b = str;
                        tcd tcdVar2 = qbbVar.a2;
                        r96Var.d = tcdVar2;
                        r96Var.e = qbbVar.i2;
                        r96Var.f = qbbVar.h2;
                        pk9 pk9Var = new pk9(qbbVar, (byte) 20);
                        kbbVar.K = r96Var;
                        if (tcdVar2 != null && (tcdVar2.photo != null || z77.Y4(tcdVar2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        x87 x87Var = kbbVar.y;
                        x87Var.setVisibility(i2);
                        kbbVar.f.b(kbbVar.a, r96Var, false);
                        kbbVar.x.a(!r96Var.f, false);
                        x87Var.a(!r96Var.e, false);
                        kbbVar.L = pk9Var;
                        kbbVar.e.setImageDrawable(new vj5(debVar, (byte) 7));
                        kbbVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof vre)) {
                        boolean z3 = !qbbVar.g2;
                        qbbVar.g2 = z3;
                        ((vre) view).setChecked(z3);
                        qbbVar.R1.O(true);
                        if (qbbVar.g2) {
                            zv3Var.requestFocus();
                            return;
                        } else {
                            zv3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ws(ss7 ss7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = ss7Var;
        this.d = context;
        this.c = obj;
    }
}
