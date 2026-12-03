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
public final class yn0 extends noc {
    public final byte a;
    public final Object b;
    public final Object c;

    public yn0(m5c m5cVar) {
        this.a = (byte) 9;
        this.c = m5cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new j5c(0));
        j5c j5cVar = new j5c(2);
        j5cVar.b = (byte) 0;
        arrayList.add(j5cVar);
        j5c j5cVar2 = new j5c(2);
        j5cVar2.b = (byte) 1;
        arrayList.add(j5cVar2);
        j5c j5cVar3 = new j5c(2);
        j5cVar3.b = (byte) 2;
        arrayList.add(j5cVar3);
        j5c j5cVar4 = new j5c(2);
        j5cVar4.b = (byte) 3;
        arrayList.add(j5cVar4);
        j5c j5cVar5 = new j5c(2);
        j5cVar5.b = (byte) 4;
        arrayList.add(j5cVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        jbb jbbVar;
        u05 u05Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                ds0 ds0Var = (ds0) view;
                pla plaVar = (pla) obj;
                if (i == 0) {
                    jbbVar = plaVar.e;
                } else {
                    jbbVar = (jbb) plaVar.f.get(i - 1);
                }
                jbbVar.H(null);
                ds0Var.setList(jbbVar);
                ds0Var.setVisibleHeight(plaVar.w);
                return;
            case 2:
                if (view instanceof jw1) {
                    ((jw1) view).a.rd(((bw1) obj).J3);
                }
                WeakHashMap weakHashMap = jnc.a;
                zmc.c(view);
                return;
            case 3:
                wq7 wq7Var = (wq7) obj;
                tq7[] tq7VarArr = wq7Var.b;
                tq7VarArr[i].g.g3.O(false);
                tq7 tq7Var = tq7VarArr[i];
                if (!tq7Var.t) {
                    boolean z = tq7Var.A;
                    if (!z) {
                        if ((i == 0 || i == 1) && !tq7Var.z && !z && !wq7Var.h) {
                            tq7Var.z = true;
                            oj7 messagesStorage = wq7Var.getMessagesStorage();
                            messagesStorage.a.c(new da5(messagesStorage, i, new g71(wq7Var, tq7Var, i, (byte) 3), (byte) 15));
                        }
                    } else {
                        wq7Var.S0(i, false);
                    }
                }
                wq7Var.u1(i, false);
                return;
            case 4:
                return;
            case 5:
                ((wg9) view).a(i2);
                return;
            case 6:
                yk3 yk3Var = (yk3) obj;
                yk3Var.O(view, i, yk3Var.N0, true);
                return;
            case 7:
                p0b p0bVar = (p0b) obj;
                if (i2 == 0) {
                    p0bVar.m2(false);
                    u05Var = p0bVar.T1;
                    if (u05Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    p0bVar.m2(true);
                    u05Var = p0bVar.U1;
                    if (u05Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                cza czaVar = u05Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                ol.C2(czaVar);
                frameLayout.addView(czaVar);
                return;
            case 8:
                return;
            case 9:
                m5c m5cVar = (m5c) obj;
                m5cVar.L(view, i, m5cVar.e0, true);
                return;
            case 10:
                ioc iocVar = (ioc) obj;
                SparseArray sparseArray = iocVar.a;
                goc gocVar = (goc) sparseArray.get(i);
                if (gocVar != null) {
                    eVar = gocVar.a;
                } else {
                    e a0 = iocVar.a0(i);
                    goc gocVar2 = new goc(a0);
                    sparseArray.put(i, gocVar2);
                    eVar = a0;
                    gocVar = gocVar2;
                }
                if (!gocVar.b) {
                    eVar.onFragmentCreate();
                    gocVar.b = true;
                }
                eVar.setParentLayout(iocVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(iocVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(iocVar.n, iocVar.r, iocVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                ol.C2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    uub.h(wtb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, sye.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    ol.C2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = jnc.a;
                zmc.c(frameLayout2);
                iocVar.checkSystemBarColors();
                iocVar.Z();
                return;
            default:
                xwc.g1((pfc) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        rtb rtbVar;
        rtb rtbVar2;
        cza czaVar;
        tj4 tj4Var;
        int i2;
        int i3;
        int i4;
        rtb rtbVar3;
        int i5;
        d25 d25Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((xo0) obj2).b;
                }
                return ((d8a) obj).b;
            case 1:
                return new ds0((pla) obj, (Context) obj2);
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
                iw1Var.p9 = new ks9(this, (byte) 16);
                return js1Var;
            case 3:
                wq7 wq7Var = (wq7) obj;
                tq7 tq7Var = wq7Var.b[i];
                Context context2 = (Context) obj2;
                tq7Var.g = wq7Var.r0(context2, i);
                tq7Var.h = null;
                sq7 sq7Var = tq7Var.g;
                rtbVar = ((e) wq7Var).resourceProvider;
                lq7 lq7Var = new lq7(this, (Context) obj2, sq7Var, rtbVar, new mi7(this, i, (byte) 2), i);
                tq7Var.i = lq7Var;
                im0 im0Var = wq7Var.getBaseSimpleGlass().c;
                rtbVar2 = ((e) wq7Var).resourceProvider;
                lm0 r = h0e.r(rtbVar2);
                View view = lq7Var.d;
                view.setElevation(0.0f);
                gm0 c = im0Var.c(view, null, false);
                c.q(r);
                c.s(ol.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                lq7Var.setClipChildren(false);
                lq7Var.setClipToPadding(false);
                wq7Var.s0(context2, i);
                tq7Var.i.addView(tq7Var.j, sye.e(-2, 52, 49));
                wq7Var.v1(i);
                return tq7Var.i;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new nv7(this, (byte) 22));
                return frameLayout;
            case 5:
                return new wg9((xg9) obj, (Context) obj2);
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
                    k1a k1aVar = new k1a(yk3Var.K0, rl3Var);
                    yk3Var.J0 = k1aVar;
                    k1aVar.b(yk3Var.X0, yk3Var.Y0, false);
                    yk3Var.J0.b.setClipToPadding(false);
                    yk3Var.J0.b.j(new w2a(this, (byte) 0));
                    yk3Var.J0.b.H0(new e1a(yk3Var, (byte) 3));
                    yk3Var.J0.setUiCallback(yk3Var);
                    return yk3Var.J0;
                } else if (i == 6) {
                    return yk3Var.s0;
                } else {
                    tj4 tj4Var2 = new tj4(rl3Var);
                    tj4Var2.setChatPreviewDelegate(yk3Var.S0);
                    tj4Var2.setUiCallback(yk3Var);
                    tj4Var2.j(yk3Var.X0, yk3Var.Y0, false);
                    im0 im0Var2 = yk3Var.a1;
                    if (im0Var2 != null) {
                        tj4Var2.setBlurredBackgroundDrawableFactory(im0Var2);
                    }
                    ru ruVar = tj4Var2.b;
                    ruVar.setClipToPadding(false);
                    ruVar.j(new w2a(this, (byte) 1));
                    ruVar.H0(new e1a(yk3Var, (byte) 3));
                    return tj4Var2;
                }
            case 7:
                p0b p0bVar = (p0b) obj;
                if (i == 0) {
                    p0bVar.m2(false);
                    u05 u05Var = p0bVar.T1;
                    if (u05Var == null) {
                        return null;
                    }
                    czaVar = u05Var.P1;
                } else if (i == 1) {
                    czaVar = p0bVar.P1;
                } else if (i != 2) {
                    return null;
                } else {
                    p0bVar.m2(true);
                    u05 u05Var2 = p0bVar.U1;
                    if (u05Var2 == null) {
                        return null;
                    }
                    czaVar = u05Var2.P1;
                }
                ol.C2(czaVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(czaVar, sye.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new fya(this, (byte) 19));
                return frameLayout3;
            case 9:
                m5c m5cVar = (m5c) obj;
                q5c q5cVar = m5cVar.w0;
                if (i == 1) {
                    return m5cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) q5cVar).currentAccount;
                    k1a k1aVar2 = new k1a(i2, q5cVar);
                    k1aVar2.b.j(new l5c((byte) 0));
                    k1aVar2.setUiCallback(m5cVar);
                    tj4Var = k1aVar2;
                } else {
                    tj4 tj4Var3 = new tj4(q5cVar);
                    tj4Var3.setChatPreviewDelegate(m5cVar.u0);
                    tj4Var3.setUiCallback(m5cVar);
                    tj4Var3.b.j(new l5c((byte) 1));
                    tj4Var = tj4Var3;
                }
                return tj4Var;
            case 10:
                return new rw8((Context) obj2, (byte) 22);
            default:
                xwc xwcVar = (xwc) obj;
                pfc[] pfcVarArr = xwcVar.z0;
                pfc pfcVar = pfcVarArr[i];
                if (pfcVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) xwcVar).currentAccount;
                    i4 = ((e) xwcVar).classGuid;
                    d0 d0Var = new d0(this, i, (byte) 1);
                    gvc gvcVar = new gvc(xwcVar);
                    gvc gvcVar2 = new gvc(xwcVar);
                    rtbVar3 = ((e) xwcVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    g54 g54Var = new g54(context3, i3, i4, false, d0Var, gvcVar, gvcVar2, rtbVar3, i5, 1);
                    pfcVarArr[i] = g54Var;
                    xwcVar.h1(i);
                    d25Var = ((e) xwcVar).glassEngine;
                    d25Var.b(g54Var);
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
                    g54Var.j(new jbc(this, i));
                    pfcVarArr[i] = g54Var;
                    return g54Var;
                }
                return pfcVar;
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
                return ((pla) obj2).f.size() + 1;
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
                p0b p0bVar = (p0b) obj2;
                return (p0bVar.w1(true) ? 1 : 0) + (p0bVar.w1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((xwc) obj2).l0) {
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
                return ((jbb) ((pla) this.c).f.get(i - 1)).E.hashCode();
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
                    return of6.M0(2131746424, null);
                }
                return o9c.F0(((jbb) ((pla) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return of6.M0(2131745424, null);
                    }
                    return of6.M0(2131745427, null);
                }
                return of6.M0(2131745453, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((x2a) arrayList.get(i)).a == 0) {
                    return of6.M0(2131745538, null);
                }
                if (((x2a) arrayList.get(i)).a == 1) {
                    return of6.M0(2131752215, null);
                }
                if (((x2a) arrayList.get(i)).a == 4) {
                    return of6.M0(2131754163, null);
                }
                if (((x2a) arrayList.get(i)).a == 6) {
                    return of6.M0(2131745448, null);
                }
                if (((x2a) arrayList.get(i)).a == 2) {
                    return of6.M0(2131751300, null);
                }
                if (((x2a) arrayList.get(i)).a == 5) {
                    return of6.M0(2131746298, null);
                }
                jk4 jk4Var = lk4.k3[((x2a) arrayList.get(i)).b];
                String str = jk4Var.c;
                if (str != null) {
                    return str;
                }
                return of6.M0(jk4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((j5c) arrayList2.get(i)).a == 0) {
                    return of6.M0(2131745471, null);
                }
                if (((j5c) arrayList2.get(i)).a == 1) {
                    return of6.M0(2131751300, null);
                }
                jk4 jk4Var2 = lk4.k3[((j5c) arrayList2.get(i)).b];
                String str2 = jk4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return of6.M0(jk4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742540;
                } else {
                    i2 = 2131742807;
                }
                return of6.M0(i2, null);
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
                if (((x2a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((x2a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((x2a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((x2a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((x2a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((x2a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((x2a) arrayList.get(i)).a + i;
            case 7:
                return (i - (((p0b) this.c).w1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((j5c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((j5c) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((j5c) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new x2a(0));
        yk3 yk3Var = (yk3) this.c;
        if (yk3Var.W0 == 0) {
            if (yk3Var.t0) {
                arrayList.add(new x2a(5));
            }
            arrayList.add(new x2a(1));
            arrayList.add(new x2a(4));
            arrayList.add(new x2a(6));
            if (!yk3Var.R0) {
                x2a x2aVar = new x2a(3);
                x2aVar.b = (byte) 0;
                arrayList.add(x2aVar);
                jk3 jk3Var = yk3Var.d1.H3;
                if (jk3Var == null || !jk3Var.c()) {
                    arrayList.add(new x2a(2));
                }
                x2a x2aVar2 = new x2a(3);
                x2aVar2.b = (byte) 1;
                arrayList.add(x2aVar2);
                x2a x2aVar3 = new x2a(3);
                x2aVar3.b = (byte) 2;
                arrayList.add(x2aVar3);
                x2a x2aVar4 = new x2a(3);
                x2aVar4.b = (byte) 3;
                arrayList.add(x2aVar4);
                x2a x2aVar5 = new x2a(3);
                x2aVar5.b = (byte) 4;
                arrayList.add(x2aVar5);
            }
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public yn0(xo0 xo0Var, d8a d8aVar) {
        this.a = (byte) 0;
        this.b = xo0Var;
        this.c = d8aVar;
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
