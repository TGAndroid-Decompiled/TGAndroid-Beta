package defpackage;

import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class vy8 implements wjf, xjf {
    public final cz8 a;

    public vy8(cz8 cz8Var) {
        this.a = cz8Var;
    }

    @Override
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        cz8 cz8Var;
        etc etcVar;
        x15 x15Var;
        final cz8 cz8Var2;
        final etc etcVar2;
        x15 x15Var2;
        ?? r9;
        String str;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        String str2;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        String M0;
        int i5;
        x15 x15Var3;
        int i6;
        boolean z6;
        etc etcVar3;
        cz8 cz8Var3 = this.a;
        int i7 = cz8Var3.b;
        sja sjaVar = cz8Var3.a;
        boolean z7 = false;
        if (cz8Var3.e != null) {
            if (view instanceof x15) {
                Object obj = affVar.H;
                if (obj instanceof etc) {
                    x15 x15Var4 = (x15) view;
                    etc etcVar4 = (etc) obj;
                    e eVar = sjaVar.a;
                    b0b b0bVar = sjaVar.e;
                    ?? L = wx5.L(eVar, view);
                    sjaVar.N = L;
                    if (b0bVar.h()) {
                        if (!cz8Var3.d) {
                            b0bVar.d().size();
                        }
                        ?? M = L.M();
                        M.b(2131231249, rf6.M0(2131753710, null), new po1(L, (byte) 3), false);
                        M.k();
                        mk3 mk3Var = new mk3(cz8Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(cz8Var3.getContext());
                        mk3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(mk3Var, g2i.o(-1, -2));
                        if (b0bVar.d().size() + 1 < gg7.w1(i7).r4.G.f()) {
                            c8 c8Var = new c8(0, cz8Var3.c, cz8Var3.getContext(), false, false);
                            c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                            int i8 = ave.y8;
                            c8Var.c(i8, ave.z8);
                            c8Var.i(0.12f, i8);
                            c8Var.k(rf6.M0(2131749976, null), 2131231838, null);
                            c8Var.setOnClickListener(new v05(cz8Var3, L, etcVar4, (byte) 17));
                            linearLayout.addView(c8Var, g2i.o(-1, -2));
                        }
                        ArrayList d = b0bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            kxc kxcVar = (kxc) d.get(i9);
                            ?? r11 = b0bVar.e(kxcVar.collection_id).l;
                            int size2 = r11.size();
                            int i11 = z7;
                            while (true) {
                                if (i11 < size2) {
                                    Object obj2 = r11.get(i11);
                                    int i12 = i11 + 1;
                                    x15Var3 = x15Var4;
                                    if (l0b.h((etc) obj2, etcVar4)) {
                                        i6 = size;
                                        z6 = z8;
                                        break;
                                    }
                                    x15Var4 = x15Var3;
                                    i11 = i12;
                                } else {
                                    x15Var3 = x15Var4;
                                    i6 = size;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, cz8Var3.c, cz8Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            cz8 cz8Var4 = cz8Var3;
                            c8Var2.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                            int i13 = ave.y8;
                            c8Var2.c(i13, ave.z8);
                            c8Var2.i(0.12f, i13);
                            if (kxcVar.icon != null) {
                                en enVar = new en(3, i7, kxcVar.icon);
                                ImageView imageView = c8Var2.getImageView();
                                etcVar3 = etcVar4;
                                imageView.addOnAttachStateChangeListener(new ie(enVar, z8 ? (byte) 1 : (byte) 0));
                                c8Var2.k(kxcVar.title, 0, enVar);
                            } else {
                                etcVar3 = etcVar4;
                                c8Var2.k(kxcVar.title, 2131232171, null);
                            }
                            ArrayList arrayList = d;
                            int i14 = i6;
                            LinearLayout linearLayout2 = linearLayout;
                            etc etcVar5 = etcVar3;
                            c8Var2.setOnClickListener(new l87(cz8Var4, z6, kxcVar, etcVar5, L, (byte) 1));
                            linearLayout2.addView(c8Var2, g2i.o(-1, -2));
                            cz8Var3 = cz8Var4;
                            etcVar4 = etcVar5;
                            d = arrayList;
                            i9 = i10;
                            size = i14;
                            z8 = true;
                            z7 = false;
                            linearLayout = linearLayout2;
                            x15Var4 = x15Var3;
                        }
                        cz8Var = cz8Var3;
                        etcVar = etcVar4;
                        x15Var = x15Var4;
                        L.b(2131232061, rf6.M0(2131750275, null), new y20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        cz8Var = cz8Var3;
                        etcVar = etcVar4;
                        x15Var = x15Var4;
                    }
                    if (etcVar.gift instanceof nxc) {
                        if (sjaVar.c() && !cz8Var.d && (!etcVar.unsaved || !etcVar.pinned_to_top)) {
                            if (etcVar.pinned_to_top) {
                                str = null;
                                M0 = rf6.M0(2131749750, null);
                                i5 = 2131232428;
                            } else {
                                str = null;
                                M0 = rf6.M0(2131749955, null);
                                i5 = 2131232308;
                            }
                            cz8 cz8Var5 = cz8Var;
                            int i15 = i5;
                            cz8Var2 = cz8Var5;
                            etcVar2 = etcVar;
                            x15Var2 = x15Var;
                            z3 = true;
                            L.b(i15, M0, new pu8(cz8Var2, etcVar2, x15Var2, view, (byte) 6), false);
                            L.l(2131232813, rf6.M0(2131749910, str), new sy8(cz8Var2, (byte) 0), etcVar2.pinned_to_top);
                        } else {
                            cz8Var2 = cz8Var;
                            etcVar2 = etcVar;
                            x15Var2 = x15Var;
                            z3 = true;
                            z3 = true;
                            z3 = true;
                            str = null;
                            if (sjaVar.c() && cz8Var2.d) {
                                L.b(2131232813, rf6.M0(2131749910, null), new sy8(cz8Var2, (byte) 1), false);
                            }
                        }
                        fwc fwcVar = etcVar2.gift;
                        nxc nxcVar = (nxc) fwcVar;
                        if (fwcVar.slug != null) {
                            str2 = gg7.w1(i7).S2 + "/nft/" + etcVar2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (zxa.H1(i7, nth.n(nxcVar.owner_id))) {
                            if (zxa.J1(i7, nxcVar)) {
                                i3 = 2131231915;
                                i4 = 2131749745;
                            } else {
                                i3 = 2131231937;
                                i4 = 2131749708;
                            }
                            L.b(i3, rf6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    etc etcVar6 = etcVar2;
                                    switch (b) {
                                        case 0:
                                            cz8 cz8Var6 = cz8Var2;
                                            bz8 bz8Var = new bz8(cz8Var6, cz8Var6.getContext(), cz8Var6.b, cz8Var6.a.c, cz8Var6.c, (byte) 0);
                                            bz8Var.n2(etcVar6, null);
                                            bz8Var.F2(false);
                                            return;
                                        case 1:
                                            cz8 cz8Var7 = cz8Var2;
                                            bz8 bz8Var2 = new bz8(cz8Var7, cz8Var7.getContext(), cz8Var7.b, cz8Var7.a.c, cz8Var7.c, (byte) 1);
                                            bz8Var2.n2(etcVar6, null);
                                            bz8Var2.O1();
                                            return;
                                        default:
                                            cz8 cz8Var8 = cz8Var2;
                                            bz8 bz8Var3 = new bz8(cz8Var8, cz8Var8.getContext(), cz8Var8.b, cz8Var8.a.c, cz8Var8.c, (byte) 2);
                                            bz8Var3.n2(etcVar6, null);
                                            bz8Var3.b2();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (str2 != null) {
                            z4 = z3 ? 1 : 0;
                        } else {
                            z4 = false;
                        }
                        L.l(2131232219, rf6.M0(2131751685, str), new as8(cz8Var2, str2, (byte) 26), z4);
                        if (str2 != null) {
                            z5 = z3 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = rf6.M0(2131744982, str);
                        final byte b = z3 ? (byte) 1 : (byte) 0;
                        L.l(2131232378, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                etc etcVar6 = etcVar2;
                                switch (b2) {
                                    case 0:
                                        cz8 cz8Var6 = cz8Var2;
                                        bz8 bz8Var = new bz8(cz8Var6, cz8Var6.getContext(), cz8Var6.b, cz8Var6.a.c, cz8Var6.c, (byte) 0);
                                        bz8Var.n2(etcVar6, null);
                                        bz8Var.F2(false);
                                        return;
                                    case 1:
                                        cz8 cz8Var7 = cz8Var2;
                                        bz8 bz8Var2 = new bz8(cz8Var7, cz8Var7.getContext(), cz8Var7.b, cz8Var7.a.c, cz8Var7.c, (byte) 1);
                                        bz8Var2.n2(etcVar6, null);
                                        bz8Var2.O1();
                                        return;
                                    default:
                                        cz8 cz8Var8 = cz8Var2;
                                        bz8 bz8Var3 = new bz8(cz8Var8, cz8Var8.getContext(), cz8Var8.b, cz8Var8.a.c, cz8Var8.c, (byte) 2);
                                        bz8Var3.n2(etcVar6, null);
                                        bz8Var3.b2();
                                        return;
                                }
                            }
                        }, z5);
                        r9 = z3;
                    } else {
                        cz8Var2 = cz8Var;
                        etcVar2 = etcVar;
                        x15Var2 = x15Var;
                        r9 = 1;
                        r9 = 1;
                        r9 = 1;
                        str = null;
                        if (sjaVar.c() && cz8Var2.d) {
                            L.b(2131232813, rf6.M0(2131749910, null), new sy8(cz8Var2, (byte) 3), false);
                        }
                    }
                    if (zxa.H1(i7, sjaVar.c)) {
                        if (etcVar2.unsaved) {
                            i = 2131232239;
                            i2 = 2131749847;
                        } else {
                            i = 2131231845;
                            i2 = 2131750065;
                        }
                        z = false;
                        L.b(i, rf6.M0(i2, str), new yy8(cz8Var2, etcVar2, x15Var2, (byte) 0), false);
                    } else {
                        z = false;
                    }
                    fwc fwcVar2 = etcVar2.gift;
                    if (fwcVar2 instanceof nxc) {
                        if (nth.n(((nxc) fwcVar2).owner_id) == zhf.h(i7).e()) {
                            z2 = r9;
                        } else {
                            z2 = z;
                        }
                        L.l(2131231919, rf6.M0(2131749784, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                etc etcVar6 = etcVar2;
                                switch (b2) {
                                    case 0:
                                        cz8 cz8Var6 = cz8Var2;
                                        bz8 bz8Var = new bz8(cz8Var6, cz8Var6.getContext(), cz8Var6.b, cz8Var6.a.c, cz8Var6.c, (byte) 0);
                                        bz8Var.n2(etcVar6, null);
                                        bz8Var.F2(false);
                                        return;
                                    case 1:
                                        cz8 cz8Var7 = cz8Var2;
                                        bz8 bz8Var2 = new bz8(cz8Var7, cz8Var7.getContext(), cz8Var7.b, cz8Var7.a.c, cz8Var7.c, (byte) 1);
                                        bz8Var2.n2(etcVar6, null);
                                        bz8Var2.O1();
                                        return;
                                    default:
                                        cz8 cz8Var8 = cz8Var2;
                                        bz8 bz8Var3 = new bz8(cz8Var8, cz8Var8.getContext(), cz8Var8.b, cz8Var8.a.c, cz8Var8.c, (byte) 2);
                                        bz8Var3.n2(etcVar6, null);
                                        bz8Var3.b2();
                                        return;
                                }
                            }
                        }, z2);
                    }
                    if (b0bVar.h() && cz8Var2.d) {
                        L.b(2131232344, rf6.M0(2131749916, str), new yy8(cz8Var2, etcVar2, L, r9), r9);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = r9;
                        L.v = r9;
                        L.S = r9;
                        Point point = pm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - pm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = r9;
                        L.o0 = r9;
                        L.c0();
                        x15Var2.H.getImageReceiver().u0(r9);
                        z7 = r9;
                    }
                    z7 = z;
                }
            }
            z = false;
            z7 = z;
        }
        return Boolean.valueOf(z7);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        aff affVar = (aff) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        cz8 cz8Var = this.a;
        sja sjaVar = cz8Var.a;
        int i = cz8Var.b;
        if (cz8Var.e != null) {
            Object obj3 = affVar.H;
            if (obj3 instanceof etc) {
                etc etcVar = (etc) obj3;
                if (cz8Var.h) {
                    if (!cz8Var.d && (etcVar.gift instanceof nxc)) {
                        boolean z = etcVar.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && etcVar.unsaved) {
                            etcVar.unsaved = false;
                            ?? tLMethod = new TLMethod();
                            tLMethod.stargift = cz8Var.e.h(etcVar);
                            tLMethod.unsave = etcVar.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod, null, 64);
                        }
                        if (cz8Var.e.r(etcVar, z2, true)) {
                            j41.b0(sjaVar.a).Q(2131623982, 36, rf6.H(',', "GiftsPinLimit", gg7.w1(i).r4.b2.f())).j();
                        }
                        if (!z) {
                            cz8Var.f.B0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                zxa zxaVar = new zxa(cz8Var.getContext(), cz8Var.b, sjaVar.c, cz8Var.c, null);
                zxaVar.o3 = new sy8(cz8Var, (byte) 2);
                zxaVar.O2 = new ga8(cz8Var, etcVar, (byte) 19);
                zxaVar.n2(etcVar, cz8Var.e);
                zxaVar.show();
            }
        }
    }
}
