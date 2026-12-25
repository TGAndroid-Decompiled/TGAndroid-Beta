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
public final class zp0 extends g4d {
    public final byte a;
    public final Object b;
    public final Object c;

    public zp0(cjc cjcVar) {
        this.a = (byte) 9;
        this.c = cjcVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new ajc(0));
        ajc ajcVar = new ajc(2);
        ajcVar.b = (byte) 0;
        arrayList.add(ajcVar);
        ajc ajcVar2 = new ajc(2);
        ajcVar2.b = (byte) 1;
        arrayList.add(ajcVar2);
        ajc ajcVar3 = new ajc(2);
        ajcVar3.b = (byte) 2;
        arrayList.add(ajcVar3);
        ajc ajcVar4 = new ajc(2);
        ajcVar4.b = (byte) 3;
        arrayList.add(ajcVar4);
        ajc ajcVar5 = new ajc(2);
        ajcVar5.b = (byte) 4;
        arrayList.add(ajcVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        hob hobVar;
        o85 o85Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                cu0 cu0Var = (cu0) view;
                cya cyaVar = (cya) obj;
                if (i == 0) {
                    hobVar = cyaVar.e;
                } else {
                    hobVar = (hob) cyaVar.f.get(i - 1);
                }
                hobVar.H(null);
                cu0Var.setList(hobVar);
                cu0Var.setVisibleHeight(cyaVar.w);
                return;
            case 2:
                if (view instanceof fy1) {
                    ((fy1) view).a.Gd(((wx1) obj).N3);
                }
                WeakHashMap weakHashMap = b3d.a;
                r2d.c(view);
                return;
            case 3:
                o08 o08Var = (o08) obj;
                k08[] k08VarArr = o08Var.b;
                k08VarArr[i].h.j3.O(false);
                k08 k08Var = k08VarArr[i];
                if (!k08Var.u) {
                    boolean z = k08Var.E;
                    if (!z) {
                        if ((i == 0 || i == 1) && !k08Var.D && !z && !o08Var.h) {
                            k08Var.D = true;
                            qs7 messagesStorage = o08Var.getMessagesStorage();
                            messagesStorage.a.b(new tf5(messagesStorage, i, new j91(o08Var, k08Var, i, (byte) 3), (byte) 17));
                        }
                    } else {
                        o08Var.y1(i, false);
                    }
                }
                o08Var.j2(i, false);
                return;
            case 4:
                return;
            case 5:
                ((fs9) view).a(i2);
                return;
            case 6:
                lp3 lp3Var = (lp3) obj;
                lp3Var.P(view, i, lp3Var.Q0, true);
                return;
            case 7:
                ndb ndbVar = (ndb) obj;
                if (i2 == 0) {
                    ndbVar.s2(false);
                    o85Var = ndbVar.W1;
                    if (o85Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    ndbVar.s2(true);
                    o85Var = ndbVar.X1;
                    if (o85Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                zbb zbbVar = o85Var.S1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                cn.F2(zbbVar);
                frameLayout.addView(zbbVar);
                return;
            case 8:
                return;
            case 9:
                cjc cjcVar = (cjc) obj;
                cjcVar.M(view, i, cjcVar.h0, true);
                return;
            case 10:
                b4d b4dVar = (b4d) obj;
                SparseArray sparseArray = b4dVar.a;
                z3d z3dVar = (z3d) sparseArray.get(i);
                if (z3dVar != null) {
                    eVar = z3dVar.a;
                } else {
                    e h0 = b4dVar.h0(i);
                    z3d z3dVar2 = new z3d(h0);
                    sparseArray.put(i, z3dVar2);
                    eVar = h0;
                    z3dVar = z3dVar2;
                }
                if (!z3dVar.b) {
                    eVar.onFragmentCreate();
                    z3dVar.b = true;
                }
                eVar.setParentLayout(b4dVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(b4dVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(b4dVar.n, b4dVar.r, b4dVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                cn.F2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    f8c.h(d7c.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, eff.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().O) {
                    cn.F2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = b3d.a;
                r2d.c(frameLayout2);
                b4dVar.checkSystemBarColors();
                b4dVar.g0();
                return;
            default:
                ycd.r1((ptc) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        zbb zbbVar;
        vp4 vp4Var;
        int i2;
        int i3;
        int i4;
        z6c z6cVar;
        int i5;
        ia5 ia5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((yq0) obj2).b;
                }
                return ((fka) obj).b;
            case 1:
                return new cu0((cya) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                wx1 wx1Var = (wx1) obj;
                if (i == 0) {
                    return new ix1(wx1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", wx1Var.N3);
                fu1 fu1Var = new fu1(context, wx1Var.getParentLayout(), bundle, (byte) 0);
                fu1Var.h = false;
                ey1 ey1Var = fu1Var.a;
                ey1Var.R.a = wx1Var.R;
                ey1Var.Ka = wx1Var.Ma;
                ey1Var.La = wx1Var;
                ey1Var.v9 = new m3a(this, (byte) 18);
                return fu1Var;
            case 3:
                o08 o08Var = (o08) obj;
                k08 k08Var = o08Var.b[i];
                Context context2 = (Context) obj2;
                k08Var.h = o08Var.I0(context2, i);
                k08Var.i = null;
                d08 d08Var = new d08(this, (Context) obj2, k08Var.h, o08.h0(o08Var), new pr7(this, i, (byte) 2), i);
                k08Var.j = d08Var;
                jo0 jo0Var = o08Var.getBaseSimpleGlass().c;
                mo0 s = che.s(o08.i0(o08Var));
                View view = d08Var.d;
                view.setElevation(0.0f);
                ho0 c = jo0Var.c(view, null, false);
                c.q(s);
                c.s(cn.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                d08Var.setClipChildren(false);
                d08Var.setClipToPadding(false);
                o08Var.J0(context2, i);
                k08Var.j.addView(k08Var.k, eff.e(-2, 60, 49));
                o08Var.k2(i);
                return k08Var.j;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new tw6(this, (byte) 29));
                return frameLayout;
            case 5:
                return new fs9((gs9) obj, (Context) obj2);
            case 6:
                lp3 lp3Var = (lp3) obj;
                eq3 eq3Var = lp3Var.P0;
                if (i == 1) {
                    return lp3Var.d0;
                }
                if (i == 3) {
                    return lp3Var.l0;
                }
                if (i == 4) {
                    return lp3Var.q0;
                }
                if (i == 5) {
                    return lp3Var.x0;
                }
                if (i == 2) {
                    gda gdaVar = new gda(lp3Var.N0, eq3Var);
                    lp3Var.M0 = gdaVar;
                    gdaVar.b(lp3Var.Z0, lp3Var.a1, false);
                    lp3Var.M0.b.setClipToPadding(false);
                    lp3Var.M0.b.l(new qea(this, (byte) 0));
                    lp3Var.M0.b.J0(new ov9(lp3Var, (byte) 23));
                    lp3Var.M0.setUiCallback(lp3Var);
                    return lp3Var.M0;
                } else if (i == 6) {
                    return lp3Var.v0;
                } else {
                    vp4 vp4Var2 = new vp4(eq3Var);
                    vp4Var2.setChatPreviewDelegate(lp3Var.V0);
                    vp4Var2.setUiCallback(lp3Var);
                    vp4Var2.j(lp3Var.Z0, lp3Var.a1, false);
                    jo0 jo0Var2 = lp3Var.c1;
                    if (jo0Var2 != null) {
                        vp4Var2.setBlurredBackgroundDrawableFactory(jo0Var2);
                    }
                    ew ewVar = vp4Var2.b;
                    ewVar.setClipToPadding(false);
                    ewVar.l(new qea(this, (byte) 1));
                    ewVar.J0(new ov9(lp3Var, (byte) 23));
                    return vp4Var2;
                }
            case 7:
                ndb ndbVar = (ndb) obj;
                if (i == 0) {
                    ndbVar.s2(false);
                    o85 o85Var = ndbVar.W1;
                    if (o85Var == null) {
                        return null;
                    }
                    zbbVar = o85Var.S1;
                } else if (i == 1) {
                    zbbVar = ndbVar.S1;
                } else if (i != 2) {
                    return null;
                } else {
                    ndbVar.s2(true);
                    o85 o85Var2 = ndbVar.X1;
                    if (o85Var2 == null) {
                        return null;
                    }
                    zbbVar = o85Var2.S1;
                }
                cn.F2(zbbVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(zbbVar, eff.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new usa(this, (byte) 27));
                return frameLayout3;
            case 9:
                cjc cjcVar = (cjc) obj;
                gjc gjcVar = cjcVar.z0;
                if (i == 1) {
                    return cjcVar.c0;
                }
                if (i == 2) {
                    i2 = ((e) gjcVar).currentAccount;
                    gda gdaVar2 = new gda(i2, gjcVar);
                    gdaVar2.setUiCallback(cjcVar);
                    vp4Var = gdaVar2;
                } else {
                    vp4 vp4Var3 = new vp4(gjcVar);
                    vp4Var3.setChatPreviewDelegate(cjcVar.x0);
                    vp4Var3.setUiCallback(cjcVar);
                    vp4Var = vp4Var3;
                }
                return vp4Var;
            case 10:
                return new s79((Context) obj2, (byte) 22);
            default:
                ycd ycdVar = (ycd) obj;
                ptc[] ptcVarArr = ycdVar.C0;
                ptc ptcVar = ptcVarArr[i];
                if (ptcVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) ycdVar).currentAccount;
                    i4 = ((e) ycdVar).classGuid;
                    c0 c0Var = new c0(this, i, (byte) 2);
                    hbd hbdVar = new hbd(ycdVar);
                    hbd hbdVar2 = new hbd(ycdVar);
                    z6cVar = ((e) ycdVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    ca4 ca4Var = new ca4(context3, i3, i4, false, c0Var, hbdVar, hbdVar2, z6cVar, i5, 1);
                    ptcVarArr[i] = ca4Var;
                    ycdVar.s1(i);
                    ia5Var = ((e) ycdVar).glassEngine;
                    ia5Var.b(ca4Var);
                    ca4Var.setFocusableInTouchMode(false);
                    ca4Var.setClipChildren(false);
                    ca4Var.setClipToPadding(false);
                    if (i == 0) {
                        ca4Var.z1();
                    } else {
                        ca4Var.setSelectorType(9);
                        ca4Var.setSelectorDrawableColor(0);
                    }
                    ca4Var.j3.r = false;
                    ca4Var.l(new jpc(this, i));
                    ptcVarArr[i] = ca4Var;
                    return ca4Var;
                }
                return ptcVar;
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
                return ((cya) obj2).f.size() + 1;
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
                ndb ndbVar = (ndb) obj2;
                return (ndbVar.B1(true) ? 1 : 0) + (ndbVar.B1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((ycd) obj2).o0) {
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
                return ((hob) ((cya) this.c).f.get(i - 1)).E.hashCode();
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
                    return uo6.M0(2131746274, null);
                }
                return onc.H0(((hob) ((cya) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return uo6.M0(2131745271, null);
                    }
                    return uo6.M0(2131745274, null);
                }
                return uo6.M0(2131745300, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((rea) arrayList.get(i)).a == 0) {
                    return uo6.M0(2131745385, null);
                }
                if (((rea) arrayList.get(i)).a == 1) {
                    return uo6.M0(2131752182, null);
                }
                if (((rea) arrayList.get(i)).a == 4) {
                    return uo6.M0(2131754131, null);
                }
                if (((rea) arrayList.get(i)).a == 6) {
                    return uo6.M0(2131745295, null);
                }
                if (((rea) arrayList.get(i)).a == 2) {
                    return uo6.M0(2131751266, null);
                }
                if (((rea) arrayList.get(i)).a == 5) {
                    return uo6.M0(2131746148, null);
                }
                lq4 lq4Var = nq4.n3[((rea) arrayList.get(i)).b];
                String str = lq4Var.c;
                if (str != null) {
                    return str;
                }
                return uo6.M0(lq4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((ajc) arrayList2.get(i)).a == 0) {
                    return uo6.M0(2131745318, null);
                }
                if (((ajc) arrayList2.get(i)).a == 1) {
                    return uo6.M0(2131751266, null);
                }
                lq4 lq4Var2 = nq4.n3[((ajc) arrayList2.get(i)).b];
                String str2 = lq4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return uo6.M0(lq4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742342;
                } else {
                    i2 = 2131742613;
                }
                return uo6.M0(i2, null);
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
                if (((rea) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((rea) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((rea) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((rea) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((rea) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((rea) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((rea) arrayList.get(i)).a + i;
            case 7:
                return (i - (((ndb) this.c).B1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((ajc) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((ajc) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((ajc) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new rea(0));
        lp3 lp3Var = (lp3) this.c;
        if (lp3Var.Y0 == 0) {
            if (lp3Var.w0) {
                arrayList.add(new rea(5));
            }
            arrayList.add(new rea(1));
            arrayList.add(new rea(4));
            arrayList.add(new rea(6));
            if (!lp3Var.U0) {
                rea reaVar = new rea(3);
                reaVar.b = (byte) 0;
                arrayList.add(reaVar);
                wo3 wo3Var = lp3Var.f1.K3;
                if (wo3Var == null || !wo3Var.c()) {
                    arrayList.add(new rea(2));
                }
                rea reaVar2 = new rea(3);
                reaVar2.b = (byte) 1;
                arrayList.add(reaVar2);
                rea reaVar3 = new rea(3);
                reaVar3.b = (byte) 2;
                arrayList.add(reaVar3);
                rea reaVar4 = new rea(3);
                reaVar4.b = (byte) 3;
                arrayList.add(reaVar4);
                rea reaVar5 = new rea(3);
                reaVar5.b = (byte) 4;
                arrayList.add(reaVar5);
            }
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public zp0(yq0 yq0Var, fka fkaVar) {
        this.a = (byte) 0;
        this.b = yq0Var;
        this.c = fkaVar;
    }

    public zp0(lp3 lp3Var) {
        this.a = (byte) 6;
        this.c = lp3Var;
        this.b = new ArrayList();
        l();
    }

    public zp0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
