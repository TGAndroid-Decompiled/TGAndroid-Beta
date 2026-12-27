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
public final class wp0 extends xoe {
    public final byte a;
    public final Object b;
    public final Object c;

    public wp0(q3e q3eVar) {
        this.a = (byte) 9;
        this.c = q3eVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new o3e(0));
        o3e o3eVar = new o3e(2);
        o3eVar.b = (byte) 0;
        arrayList.add(o3eVar);
        o3e o3eVar2 = new o3e(2);
        o3eVar2.b = (byte) 1;
        arrayList.add(o3eVar2);
        o3e o3eVar3 = new o3e(2);
        o3eVar3.b = (byte) 2;
        arrayList.add(o3eVar3);
        o3e o3eVar4 = new o3e(2);
        o3eVar4.b = (byte) 3;
        arrayList.add(o3eVar4);
        o3e o3eVar5 = new o3e(2);
        o3eVar5.b = (byte) 4;
        arrayList.add(o3eVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        zob zobVar;
        l85 l85Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                yt0 yt0Var = (yt0) view;
                tya tyaVar = (tya) obj;
                if (i == 0) {
                    zobVar = tyaVar.e;
                } else {
                    zobVar = (zob) tyaVar.f.get(i - 1);
                }
                zobVar.H(null);
                yt0Var.setList(zobVar);
                yt0Var.setVisibleHeight(tyaVar.w);
                return;
            case 2:
                if (view instanceof ay1) {
                    ((ay1) view).a.Kd(((rx1) obj).N3);
                }
                WeakHashMap weakHashMap = sne.a;
                ine.c(view);
                return;
            case 3:
                y08 y08Var = (y08) obj;
                u08[] u08VarArr = y08Var.b;
                u08VarArr[i].h.j3.O(false);
                u08 u08Var = u08VarArr[i];
                if (!u08Var.u) {
                    boolean z = u08Var.E;
                    if (!z) {
                        if ((i == 0 || i == 1) && !u08Var.D && !z && !y08Var.h) {
                            u08Var.D = true;
                            at7 messagesStorage = y08Var.getMessagesStorage();
                            messagesStorage.a.b(new pf5(messagesStorage, i, new f91(y08Var, u08Var, i, (byte) 3), (byte) 17));
                        }
                    } else {
                        y08Var.y1(i, false);
                    }
                }
                y08Var.j2(i, false);
                return;
            case 4:
                return;
            case 5:
                ((ys9) view).a(i2);
                return;
            case 6:
                gp3 gp3Var = (gp3) obj;
                gp3Var.P(view, i, gp3Var.Q0, true);
                return;
            case 7:
                geb gebVar = (geb) obj;
                if (i2 == 0) {
                    gebVar.s2(false);
                    l85Var = gebVar.W1;
                    if (l85Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    gebVar.s2(true);
                    l85Var = gebVar.X1;
                    if (l85Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                qcb qcbVar = l85Var.S1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                an.F2(qcbVar);
                frameLayout.addView(qcbVar);
                return;
            case 8:
                return;
            case 9:
                q3e q3eVar = (q3e) obj;
                q3eVar.M(view, i, q3eVar.h0, true);
                return;
            case 10:
                soe soeVar = (soe) obj;
                SparseArray sparseArray = soeVar.a;
                qoe qoeVar = (qoe) sparseArray.get(i);
                if (qoeVar != null) {
                    eVar = qoeVar.a;
                } else {
                    e i0 = soeVar.i0(i);
                    qoe qoeVar2 = new qoe(i0);
                    sparseArray.put(i, qoeVar2);
                    eVar = i0;
                    qoeVar = qoeVar2;
                }
                if (!qoeVar.b) {
                    eVar.onFragmentCreate();
                    qoeVar.b = true;
                }
                eVar.setParentLayout(soeVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(soeVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(soeVar.n, soeVar.r, soeVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                an.F2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    qsd.h(ord.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, tzg.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().O) {
                    an.F2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = sne.a;
                ine.c(frameLayout2);
                soeVar.checkSystemBarColors();
                soeVar.h0();
                return;
            default:
                pxe.r1((cee) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        qcb qcbVar;
        op4 op4Var;
        int i2;
        int i3;
        int i4;
        krd krdVar;
        int i5;
        ea5 ea5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((vq0) obj2).b;
                }
                return ((yka) obj).b;
            case 1:
                return new yt0((tya) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                rx1 rx1Var = (rx1) obj;
                if (i == 0) {
                    return new dx1(rx1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", rx1Var.N3);
                au1 au1Var = new au1(context, rx1Var.getParentLayout(), bundle, (byte) 0);
                au1Var.h = false;
                zx1 zx1Var = au1Var.a;
                zx1Var.R.a = rx1Var.R;
                zx1Var.La = rx1Var.Na;
                zx1Var.Ma = rx1Var;
                zx1Var.w9 = new g4a(this, (byte) 18);
                return au1Var;
            case 3:
                y08 y08Var = (y08) obj;
                u08 u08Var = y08Var.b[i];
                Context context2 = (Context) obj2;
                u08Var.h = y08Var.I0(context2, i);
                u08Var.i = null;
                n08 n08Var = new n08(this, (Context) obj2, u08Var.h, y08.i0(y08Var), new xr7(this, i, (byte) 2), i);
                u08Var.j = n08Var;
                go0 go0Var = y08Var.getBaseSimpleGlass().c;
                jo0 s = r1g.s(y08.j0(y08Var));
                View view = n08Var.d;
                view.setElevation(0.0f);
                eo0 c = go0Var.c(view, null, false);
                c.q(s);
                c.s(an.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                n08Var.setClipChildren(false);
                n08Var.setClipToPadding(false);
                y08Var.J0(context2, i);
                u08Var.j.addView(u08Var.k, tzg.e(-2, 60, 49));
                y08Var.k2(i);
                return u08Var.j;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new pw6(this, (byte) 29));
                return frameLayout;
            case 5:
                return new ys9((zs9) obj, (Context) obj2);
            case 6:
                gp3 gp3Var = (gp3) obj;
                zp3 zp3Var = gp3Var.P0;
                if (i == 1) {
                    return gp3Var.d0;
                }
                if (i == 3) {
                    return gp3Var.l0;
                }
                if (i == 4) {
                    return gp3Var.q0;
                }
                if (i == 5) {
                    return gp3Var.x0;
                }
                if (i == 2) {
                    yda ydaVar = new yda(gp3Var.N0, zp3Var);
                    gp3Var.M0 = ydaVar;
                    ydaVar.b(gp3Var.Z0, gp3Var.a1, false);
                    gp3Var.M0.b.setClipToPadding(false);
                    gp3Var.M0.b.l(new ifa(this, (byte) 0));
                    gp3Var.M0.b.J0(new ay9(gp3Var, (byte) 21));
                    gp3Var.M0.setUiCallback(gp3Var);
                    return gp3Var.M0;
                } else if (i == 6) {
                    return gp3Var.v0;
                } else {
                    op4 op4Var2 = new op4(zp3Var);
                    op4Var2.setChatPreviewDelegate(gp3Var.V0);
                    op4Var2.setUiCallback(gp3Var);
                    op4Var2.j(gp3Var.Z0, gp3Var.a1, false);
                    go0 go0Var2 = gp3Var.c1;
                    if (go0Var2 != null) {
                        op4Var2.setBlurredBackgroundDrawableFactory(go0Var2);
                    }
                    cw cwVar = op4Var2.b;
                    cwVar.setClipToPadding(false);
                    cwVar.l(new ifa(this, (byte) 1));
                    cwVar.J0(new ay9(gp3Var, (byte) 21));
                    return op4Var2;
                }
            case 7:
                geb gebVar = (geb) obj;
                if (i == 0) {
                    gebVar.s2(false);
                    l85 l85Var = gebVar.W1;
                    if (l85Var == null) {
                        return null;
                    }
                    qcbVar = l85Var.S1;
                } else if (i == 1) {
                    qcbVar = gebVar.S1;
                } else if (i != 2) {
                    return null;
                } else {
                    gebVar.s2(true);
                    l85 l85Var2 = gebVar.X1;
                    if (l85Var2 == null) {
                        return null;
                    }
                    qcbVar = l85Var2.S1;
                }
                an.F2(qcbVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(qcbVar, tzg.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new nta(this, (byte) 27));
                return frameLayout3;
            case 9:
                q3e q3eVar = (q3e) obj;
                u3e u3eVar = q3eVar.z0;
                if (i == 1) {
                    return q3eVar.c0;
                }
                if (i == 2) {
                    i2 = ((e) u3eVar).currentAccount;
                    yda ydaVar2 = new yda(i2, u3eVar);
                    ydaVar2.setUiCallback(q3eVar);
                    op4Var = ydaVar2;
                } else {
                    op4 op4Var3 = new op4(u3eVar);
                    op4Var3.setChatPreviewDelegate(q3eVar.x0);
                    op4Var3.setUiCallback(q3eVar);
                    op4Var = op4Var3;
                }
                return op4Var;
            case 10:
                return new k79((Context) obj2, (byte) 23);
            default:
                pxe pxeVar = (pxe) obj;
                cee[] ceeVarArr = pxeVar.C0;
                cee ceeVar = ceeVarArr[i];
                if (ceeVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) pxeVar).currentAccount;
                    i4 = ((e) pxeVar).classGuid;
                    c0 c0Var = new c0(this, i, (byte) 2);
                    yve yveVar = new yve(pxeVar);
                    yve yveVar2 = new yve(pxeVar);
                    krdVar = ((e) pxeVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    y94 y94Var = new y94(context3, i3, i4, false, c0Var, yveVar, yveVar2, krdVar, i5, 1);
                    ceeVarArr[i] = y94Var;
                    pxeVar.s1(i);
                    ea5Var = ((e) pxeVar).glassEngine;
                    ea5Var.b(y94Var);
                    y94Var.setFocusableInTouchMode(false);
                    y94Var.setClipChildren(false);
                    y94Var.setClipToPadding(false);
                    if (i == 0) {
                        y94Var.z1();
                    } else {
                        y94Var.setSelectorType(9);
                        y94Var.setSelectorDrawableColor(0);
                    }
                    y94Var.j3.r = false;
                    y94Var.l(new w9e(this, i));
                    ceeVarArr[i] = y94Var;
                    return y94Var;
                }
                return ceeVar;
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
                return ((tya) obj2).f.size() + 1;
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
                geb gebVar = (geb) obj2;
                return (gebVar.B1(true) ? 1 : 0) + (gebVar.B1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((pxe) obj2).o0) {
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
                return ((zob) ((tya) this.c).f.get(i - 1)).E.hashCode();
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
                    return qo6.M0(2131746274, null);
                }
                return a8e.H0(((zob) ((tya) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return qo6.M0(2131745271, null);
                    }
                    return qo6.M0(2131745274, null);
                }
                return qo6.M0(2131745300, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((jfa) arrayList.get(i)).a == 0) {
                    return qo6.M0(2131745385, null);
                }
                if (((jfa) arrayList.get(i)).a == 1) {
                    return qo6.M0(2131752182, null);
                }
                if (((jfa) arrayList.get(i)).a == 4) {
                    return qo6.M0(2131754131, null);
                }
                if (((jfa) arrayList.get(i)).a == 6) {
                    return qo6.M0(2131745295, null);
                }
                if (((jfa) arrayList.get(i)).a == 2) {
                    return qo6.M0(2131751266, null);
                }
                if (((jfa) arrayList.get(i)).a == 5) {
                    return qo6.M0(2131746148, null);
                }
                eq4 eq4Var = gq4.n3[((jfa) arrayList.get(i)).b];
                String str = eq4Var.c;
                if (str != null) {
                    return str;
                }
                return qo6.M0(eq4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((o3e) arrayList2.get(i)).a == 0) {
                    return qo6.M0(2131745318, null);
                }
                if (((o3e) arrayList2.get(i)).a == 1) {
                    return qo6.M0(2131751266, null);
                }
                eq4 eq4Var2 = gq4.n3[((o3e) arrayList2.get(i)).b];
                String str2 = eq4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return qo6.M0(eq4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742342;
                } else {
                    i2 = 2131742613;
                }
                return qo6.M0(i2, null);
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
                if (((jfa) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((jfa) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((jfa) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((jfa) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((jfa) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((jfa) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((jfa) arrayList.get(i)).a + i;
            case 7:
                return (i - (((geb) this.c).B1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((o3e) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((o3e) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((o3e) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new jfa(0));
        gp3 gp3Var = (gp3) this.c;
        if (gp3Var.Y0 == 0) {
            if (gp3Var.w0) {
                arrayList.add(new jfa(5));
            }
            arrayList.add(new jfa(1));
            arrayList.add(new jfa(4));
            arrayList.add(new jfa(6));
            if (!gp3Var.U0) {
                jfa jfaVar = new jfa(3);
                jfaVar.b = (byte) 0;
                arrayList.add(jfaVar);
                ro3 ro3Var = gp3Var.f1.K3;
                if (ro3Var == null || !ro3Var.c()) {
                    arrayList.add(new jfa(2));
                }
                jfa jfaVar2 = new jfa(3);
                jfaVar2.b = (byte) 1;
                arrayList.add(jfaVar2);
                jfa jfaVar3 = new jfa(3);
                jfaVar3.b = (byte) 2;
                arrayList.add(jfaVar3);
                jfa jfaVar4 = new jfa(3);
                jfaVar4.b = (byte) 3;
                arrayList.add(jfaVar4);
                jfa jfaVar5 = new jfa(3);
                jfaVar5.b = (byte) 4;
                arrayList.add(jfaVar5);
            }
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public wp0(vq0 vq0Var, yka ykaVar) {
        this.a = (byte) 0;
        this.b = vq0Var;
        this.c = ykaVar;
    }

    public wp0(gp3 gp3Var) {
        this.a = (byte) 6;
        this.c = gp3Var;
        this.b = new ArrayList();
        l();
    }

    public wp0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
