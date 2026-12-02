package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class yn0 extends ooc {
    public final byte a;
    public final Object b;
    public final Object c;

    public yn0(n5c n5cVar) {
        this.a = (byte) 9;
        this.c = n5cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new k5c(0));
        k5c k5cVar = new k5c(2);
        k5cVar.b = (byte) 0;
        arrayList.add(k5cVar);
        k5c k5cVar2 = new k5c(2);
        k5cVar2.b = (byte) 1;
        arrayList.add(k5cVar2);
        k5c k5cVar3 = new k5c(2);
        k5cVar3.b = (byte) 2;
        arrayList.add(k5cVar3);
        k5c k5cVar4 = new k5c(2);
        k5cVar4.b = (byte) 3;
        arrayList.add(k5cVar4);
        k5c k5cVar5 = new k5c(2);
        k5cVar5.b = (byte) 4;
        arrayList.add(k5cVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        kbb kbbVar;
        v05 v05Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                ds0 ds0Var = (ds0) view;
                qla qlaVar = (qla) obj;
                if (i == 0) {
                    kbbVar = qlaVar.e;
                } else {
                    kbbVar = (kbb) qlaVar.f.get(i - 1);
                }
                kbbVar.H(null);
                ds0Var.setList(kbbVar);
                ds0Var.setVisibleHeight(qlaVar.w);
                return;
            case 2:
                if (view instanceof jw1) {
                    ((jw1) view).a.rd(((bw1) obj).J3);
                }
                WeakHashMap weakHashMap = knc.a;
                anc.c(view);
                return;
            case 3:
                xq7 xq7Var = (xq7) obj;
                uq7[] uq7VarArr = xq7Var.b;
                uq7VarArr[i].g.g3.O(false);
                uq7 uq7Var = uq7VarArr[i];
                if (!uq7Var.t) {
                    boolean z = uq7Var.A;
                    if (!z) {
                        if ((i == 0 || i == 1) && !uq7Var.z && !z && !xq7Var.h) {
                            uq7Var.z = true;
                            pj7 messagesStorage = xq7Var.getMessagesStorage();
                            messagesStorage.a.c(new ea5(messagesStorage, i, new g71(xq7Var, uq7Var, i, (byte) 3), (byte) 15));
                        }
                    } else {
                        xq7Var.S0(i, false);
                    }
                }
                xq7Var.u1(i, false);
                return;
            case 4:
                return;
            case 5:
                ((xg9) view).a(i2);
                return;
            case 6:
                yk3 yk3Var = (yk3) obj;
                yk3Var.O(view, i, yk3Var.N0, true);
                return;
            case 7:
                q0b q0bVar = (q0b) obj;
                if (i2 == 0) {
                    q0bVar.m2(false);
                    v05Var = q0bVar.T1;
                    if (v05Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    q0bVar.m2(true);
                    v05Var = q0bVar.U1;
                    if (v05Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                dza dzaVar = v05Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                ol.C2(dzaVar);
                frameLayout.addView(dzaVar);
                return;
            case 8:
                return;
            case 9:
                n5c n5cVar = (n5c) obj;
                n5cVar.L(view, i, n5cVar.e0, true);
                return;
            case 10:
                joc jocVar = (joc) obj;
                SparseArray sparseArray = jocVar.a;
                hoc hocVar = (hoc) sparseArray.get(i);
                if (hocVar != null) {
                    eVar = hocVar.a;
                } else {
                    e a0 = jocVar.a0(i);
                    hoc hocVar2 = new hoc(a0);
                    sparseArray.put(i, hocVar2);
                    eVar = a0;
                    hocVar = hocVar2;
                }
                if (!hocVar.b) {
                    eVar.onFragmentCreate();
                    hocVar.b = true;
                }
                eVar.setParentLayout(jocVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(jocVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(jocVar.n, jocVar.r, jocVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                ol.C2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    vub.h(xtb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, tye.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    ol.C2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = knc.a;
                anc.c(frameLayout2);
                jocVar.checkSystemBarColors();
                jocVar.Z();
                return;
            default:
                ywc.g1((qfc) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        stb stbVar;
        stb stbVar2;
        dza dzaVar;
        uj4 uj4Var;
        int i2;
        int i3;
        int i4;
        stb stbVar3;
        int i5;
        e25 e25Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((xo0) obj2).b;
                }
                return ((e8a) obj).b;
            case 1:
                return new ds0((qla) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                bw1 bw1Var = (bw1) obj;
                if (i == 0) {
                    return new nv1(bw1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", bw1Var.J3);
                js1 js1Var = new js1(context, bw1Var.getParentLayout(), bundle, (byte) 0);
                js1Var.h = false;
                iw1 iw1Var = js1Var.a;
                iw1Var.N.a = bw1Var.N;
                iw1Var.Ba = bw1Var.Da;
                iw1Var.Ca = bw1Var;
                iw1Var.p9 = new ls9(this, (byte) 16);
                return js1Var;
            case 3:
                xq7 xq7Var = (xq7) obj;
                uq7 uq7Var = xq7Var.b[i];
                Context context2 = (Context) obj2;
                uq7Var.g = xq7Var.r0(context2, i);
                uq7Var.h = null;
                tq7 tq7Var = uq7Var.g;
                stbVar = ((e) xq7Var).resourceProvider;
                mq7 mq7Var = new mq7(this, (Context) obj2, tq7Var, stbVar, new ni7(this, i, (byte) 2), i);
                uq7Var.i = mq7Var;
                im0 im0Var = xq7Var.getBaseSimpleGlass().c;
                stbVar2 = ((e) xq7Var).resourceProvider;
                lm0 r = i0e.r(stbVar2);
                View view = mq7Var.d;
                view.setElevation(0.0f);
                gm0 c = im0Var.c(view, null, false);
                c.q(r);
                c.s(ol.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                mq7Var.setClipChildren(false);
                mq7Var.setClipToPadding(false);
                xq7Var.s0(context2, i);
                uq7Var.i.addView(uq7Var.j, tye.e(-2, 52, 49));
                xq7Var.v1(i);
                return uq7Var.i;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new ov7(this, (byte) 22));
                return frameLayout;
            case 5:
                return new xg9((yg9) obj, (Context) obj2);
            case 6:
                yk3 yk3Var = (yk3) obj;
                rl3 rl3Var = yk3Var.M0;
                if (i == 1) {
                    return yk3Var.a0;
                }
                if (i == 3) {
                    return yk3Var.i0;
                }
                if (i == 4) {
                    return yk3Var.n0;
                }
                if (i == 5) {
                    return yk3Var.u0;
                }
                if (i == 2) {
                    l1a l1aVar = new l1a(yk3Var.K0, rl3Var);
                    yk3Var.J0 = l1aVar;
                    l1aVar.b(yk3Var.X0, yk3Var.Y0, false);
                    yk3Var.J0.b.setClipToPadding(false);
                    yk3Var.J0.b.j(new x2a(this, (byte) 0));
                    yk3Var.J0.b.H0(new f1a(yk3Var, (byte) 3));
                    yk3Var.J0.setUiCallback(yk3Var);
                    return yk3Var.J0;
                } else if (i == 6) {
                    return yk3Var.s0;
                } else {
                    uj4 uj4Var2 = new uj4(rl3Var);
                    uj4Var2.setChatPreviewDelegate(yk3Var.S0);
                    uj4Var2.setUiCallback(yk3Var);
                    uj4Var2.j(yk3Var.X0, yk3Var.Y0, false);
                    im0 im0Var2 = yk3Var.a1;
                    if (im0Var2 != null) {
                        uj4Var2.setBlurredBackgroundDrawableFactory(im0Var2);
                    }
                    ru ruVar = uj4Var2.b;
                    ruVar.setClipToPadding(false);
                    ruVar.j(new x2a(this, (byte) 1));
                    ruVar.H0(new f1a(yk3Var, (byte) 3));
                    return uj4Var2;
                }
            case 7:
                q0b q0bVar = (q0b) obj;
                if (i == 0) {
                    q0bVar.m2(false);
                    v05 v05Var = q0bVar.T1;
                    if (v05Var == null) {
                        return null;
                    }
                    dzaVar = v05Var.P1;
                } else if (i == 1) {
                    dzaVar = q0bVar.P1;
                } else if (i != 2) {
                    return null;
                } else {
                    q0bVar.m2(true);
                    v05 v05Var2 = q0bVar.U1;
                    if (v05Var2 == null) {
                        return null;
                    }
                    dzaVar = v05Var2.P1;
                }
                ol.C2(dzaVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(dzaVar, tye.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new gya(this, (byte) 19));
                return frameLayout3;
            case 9:
                n5c n5cVar = (n5c) obj;
                r5c r5cVar = n5cVar.w0;
                if (i == 1) {
                    return n5cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) r5cVar).currentAccount;
                    l1a l1aVar2 = new l1a(i2, r5cVar);
                    l1aVar2.b.j(new m5c((byte) 0));
                    l1aVar2.setUiCallback(n5cVar);
                    uj4Var = l1aVar2;
                } else {
                    uj4 uj4Var3 = new uj4(r5cVar);
                    uj4Var3.setChatPreviewDelegate(n5cVar.u0);
                    uj4Var3.setUiCallback(n5cVar);
                    uj4Var3.b.j(new m5c((byte) 1));
                    uj4Var = uj4Var3;
                }
                return uj4Var;
            case 10:
                return new sw8((Context) obj2, (byte) 22);
            default:
                ywc ywcVar = (ywc) obj;
                qfc[] qfcVarArr = ywcVar.z0;
                qfc qfcVar = qfcVarArr[i];
                if (qfcVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) ywcVar).currentAccount;
                    i4 = ((e) ywcVar).classGuid;
                    d0 d0Var = new d0(this, i, (byte) 1);
                    hvc hvcVar = new hvc(ywcVar);
                    hvc hvcVar2 = new hvc(ywcVar);
                    stbVar3 = ((e) ywcVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    g54 g54Var = new g54(context3, i3, i4, false, d0Var, hvcVar, hvcVar2, stbVar3, i5, 1);
                    qfcVarArr[i] = g54Var;
                    ywcVar.h1(i);
                    e25Var = ((e) ywcVar).glassEngine;
                    e25Var.b(g54Var);
                    g54Var.setFocusableInTouchMode(false);
                    g54Var.setClipChildren(false);
                    g54Var.setClipToPadding(false);
                    if (i == 0) {
                        g54Var.y1();
                    } else {
                        g54Var.setSelectorType(9);
                        g54Var.setSelectorDrawableColor(0);
                    }
                    g54Var.g3.r = false;
                    g54Var.j(new kbc(this, i));
                    qfcVarArr[i] = g54Var;
                    return g54Var;
                }
                return qfcVar;
        }
    }

    @Override
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((qla) obj2).f.size() + 1;
            case 2:
                return 3;
            case 3:
            case 4:
                return 2;
            case 5:
                return 5;
            case 6:
                return ((ArrayList) obj).size();
            case 7:
                q0b q0bVar = (q0b) obj2;
                return (q0bVar.w1(true) ? 1 : 0) + (q0bVar.w1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((ywc) obj2).l0) {
                    return 1;
                }
                return 2;
        }
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((kbb) ((qla) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                if (i == 0) {
                    return pf6.M0(2131746424, null);
                }
                return p9c.F0(((kbb) ((qla) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return pf6.M0(2131745424, null);
                    }
                    return pf6.M0(2131745427, null);
                }
                return pf6.M0(2131745453, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((y2a) arrayList.get(i)).a == 0) {
                    return pf6.M0(2131745538, null);
                }
                if (((y2a) arrayList.get(i)).a == 1) {
                    return pf6.M0(2131752215, null);
                }
                if (((y2a) arrayList.get(i)).a == 4) {
                    return pf6.M0(2131754163, null);
                }
                if (((y2a) arrayList.get(i)).a == 6) {
                    return pf6.M0(2131745448, null);
                }
                if (((y2a) arrayList.get(i)).a == 2) {
                    return pf6.M0(2131751300, null);
                }
                if (((y2a) arrayList.get(i)).a == 5) {
                    return pf6.M0(2131746298, null);
                }
                kk4 kk4Var = mk4.k3[((y2a) arrayList.get(i)).b];
                String str = kk4Var.c;
                if (str != null) {
                    return str;
                }
                return pf6.M0(kk4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((k5c) arrayList2.get(i)).a == 0) {
                    return pf6.M0(2131745471, null);
                }
                if (((k5c) arrayList2.get(i)).a == 1) {
                    return pf6.M0(2131751300, null);
                }
                kk4 kk4Var2 = mk4.k3[((k5c) arrayList2.get(i)).b];
                String str2 = kk4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return pf6.M0(kk4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742540;
                } else {
                    i2 = 2131742807;
                }
                return pf6.M0(i2, null);
            default:
                return super.g(i);
        }
    }

    @Override
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 2:
            case 3:
                return i;
            case 1:
            case 4:
            case 8:
            case 10:
            default:
                return super.h(i);
            case 5:
                if (i == 0) {
                    return 0;
                }
                return 1;
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((y2a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((y2a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((y2a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((y2a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((y2a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((y2a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((y2a) arrayList.get(i)).a + i;
            case 7:
                return (i - (((q0b) this.c).w1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((k5c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((k5c) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((k5c) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new y2a(0));
        yk3 yk3Var = (yk3) this.c;
        if (yk3Var.W0 == 0) {
            if (yk3Var.t0) {
                arrayList.add(new y2a(5));
            }
            arrayList.add(new y2a(1));
            arrayList.add(new y2a(4));
            arrayList.add(new y2a(6));
            if (!yk3Var.R0) {
                y2a y2aVar = new y2a(3);
                y2aVar.b = (byte) 0;
                arrayList.add(y2aVar);
                jk3 jk3Var = yk3Var.d1.H3;
                if (jk3Var == null || !jk3Var.c()) {
                    arrayList.add(new y2a(2));
                }
                y2a y2aVar2 = new y2a(3);
                y2aVar2.b = (byte) 1;
                arrayList.add(y2aVar2);
                y2a y2aVar3 = new y2a(3);
                y2aVar3.b = (byte) 2;
                arrayList.add(y2aVar3);
                y2a y2aVar4 = new y2a(3);
                y2aVar4.b = (byte) 3;
                arrayList.add(y2aVar4);
                y2a y2aVar5 = new y2a(3);
                y2aVar5.b = (byte) 4;
                arrayList.add(y2aVar5);
            }
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public yn0(xo0 xo0Var, e8a e8aVar) {
        this.a = (byte) 0;
        this.b = xo0Var;
        this.c = e8aVar;
    }

    public yn0(yk3 yk3Var) {
        this.a = (byte) 6;
        this.c = yk3Var;
        this.b = new ArrayList();
        l();
    }

    public yn0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
