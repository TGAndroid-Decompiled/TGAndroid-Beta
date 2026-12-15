package defpackage;

import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class y29 implements vmc, wmc {
    public final f39 a;

    public y29(f39 f39Var) {
        this.a = f39Var;
    }

    @Override
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        f39 f39Var;
        final TL_stars.SavedStarGift savedStarGift;
        j35 j35Var;
        final f39 f39Var2;
        j35 j35Var2;
        String str;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        String str2;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        String M0;
        int i5;
        j35 j35Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift2;
        f39 f39Var3 = this.a;
        int i6 = f39Var3.b;
        lpa lpaVar = f39Var3.a;
        boolean z7 = false;
        if (f39Var3.e != null) {
            if (view instanceof j35) {
                Object obj = gicVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    j35 j35Var4 = (j35) view;
                    TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
                    e eVar = lpaVar.a;
                    t6b t6bVar = lpaVar.e;
                    s06 L = s06.L(eVar, view);
                    lpaVar.K = L;
                    if (t6bVar.h()) {
                        if (!f39Var3.d) {
                            t6bVar.d().size();
                        }
                        s06 M = L.M();
                        M.b(2131231246, hi6.M0(2131753742, null), new uo1(L, (byte) 2), false);
                        M.k();
                        ol3 ol3Var = new ol3(f39Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(f39Var3.getContext());
                        ol3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(ol3Var, h3f.o(-1, -2));
                        if (t6bVar.d().size() + 1 < lj7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, f39Var3.c, f39Var3.getContext(), false, false);
                            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i7 = cyb.y8;
                            c8Var.c(i7, cyb.z8);
                            c8Var.i(0.12f, i7);
                            c8Var.k(hi6.M0(2131750047, null), 2131231833, null);
                            c8Var.setOnClickListener(new tx4(f39Var3, L, savedStarGift3, (byte) 18));
                            linearLayout.addView(c8Var, h3f.o(-1, -2));
                        }
                        ArrayList d = t6bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = t6bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    j35Var3 = j35Var4;
                                    if (d7b.h((TL_stars.SavedStarGift) obj2, savedStarGift3)) {
                                        z6 = z8;
                                        break;
                                    }
                                    j35Var4 = j35Var3;
                                    i10 = i11;
                                } else {
                                    j35Var3 = j35Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, f39Var3.c, f39Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            f39 f39Var4 = f39Var3;
                            c8Var2.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i12 = cyb.y8;
                            c8Var2.c(i12, cyb.z8);
                            c8Var2.i(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                qm qmVar = new qm(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift2 = savedStarGift3;
                                imageView.addOnAttachStateChangeListener(new id(qmVar, z8 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, qmVar);
                            } else {
                                savedStarGift2 = savedStarGift3;
                                c8Var2.k(tL_starGiftCollection.title, 2131232166, null);
                            }
                            ArrayList arrayList = d;
                            LinearLayout linearLayout2 = linearLayout;
                            TL_stars.SavedStarGift savedStarGift4 = savedStarGift2;
                            c8Var2.setOnClickListener(new ob7(f39Var4, z6, tL_starGiftCollection, savedStarGift4, L, (byte) 1));
                            linearLayout2.addView(c8Var2, h3f.o(-1, -2));
                            linearLayout = linearLayout2;
                            savedStarGift3 = savedStarGift4;
                            f39Var3 = f39Var4;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            j35Var4 = j35Var3;
                            z8 = true;
                            z7 = false;
                        }
                        f39Var = f39Var3;
                        savedStarGift = savedStarGift3;
                        j35Var = j35Var4;
                        L.b(2131232056, hi6.M0(2131750346, null), new j20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        f39Var = f39Var3;
                        savedStarGift = savedStarGift3;
                        j35Var = j35Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (lpaVar.c() && !f39Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = hi6.M0(2131749821, null);
                                i5 = 2131232423;
                            } else {
                                str = null;
                                M0 = hi6.M0(2131750026, null);
                                i5 = 2131232303;
                            }
                            f39 f39Var5 = f39Var;
                            int i13 = i5;
                            f39Var2 = f39Var5;
                            j35Var2 = j35Var;
                            L.b(i13, M0, new fy8(f39Var2, savedStarGift, j35Var2, view, (byte) 6), false);
                            L.l(2131232808, hi6.M0(2131749981, str), new v29(f39Var2, (byte) 0), savedStarGift.pinned_to_top);
                        } else {
                            f39Var2 = f39Var;
                            j35Var2 = j35Var;
                            str = null;
                            if (lpaVar.c() && f39Var2.d) {
                                L.b(2131232808, hi6.M0(2131749981, null), new v29(f39Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = lj7.s1(i6).P2 + "/nft/" + savedStarGift.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (s4b.D1(i6, si3.n(tL_starGiftUnique.owner_id))) {
                            if (s4b.F1(i6, tL_starGiftUnique)) {
                                i3 = 2131231910;
                                i4 = 2131749816;
                            } else {
                                i3 = 2131231932;
                                i4 = 2131749779;
                            }
                            L.b(i3, hi6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                    switch (b) {
                                        case 0:
                                            f39 f39Var6 = f39Var2;
                                            e39 e39Var = new e39(f39Var6, f39Var6.getContext(), f39Var6.b, f39Var6.a.c, cyb.a1(f39Var6.c), (byte) 0);
                                            e39Var.j2(savedStarGift5, null);
                                            e39Var.x2(false);
                                            return;
                                        case 1:
                                            f39 f39Var7 = f39Var2;
                                            e39 e39Var2 = new e39(f39Var7, f39Var7.getContext(), f39Var7.b, f39Var7.a.c, cyb.a1(f39Var7.c), (byte) 1);
                                            e39Var2.j2(savedStarGift5, null);
                                            e39Var2.K1();
                                            return;
                                        default:
                                            f39 f39Var8 = f39Var2;
                                            e39 e39Var3 = new e39(f39Var8, f39Var8.getContext(), f39Var8.b, f39Var8.a.c, cyb.a1(f39Var8.c), (byte) 2);
                                            e39Var3.j2(savedStarGift5, null);
                                            e39Var3.X1();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (str2 != null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        L.l(2131232214, hi6.M0(2131751721, str), new wz8(f39Var2, str2, (byte) 7), z4);
                        if (str2 != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        L.l(2131232373, hi6.M0(2131745093, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        f39 f39Var6 = f39Var2;
                                        e39 e39Var = new e39(f39Var6, f39Var6.getContext(), f39Var6.b, f39Var6.a.c, cyb.a1(f39Var6.c), (byte) 0);
                                        e39Var.j2(savedStarGift5, null);
                                        e39Var.x2(false);
                                        return;
                                    case 1:
                                        f39 f39Var7 = f39Var2;
                                        e39 e39Var2 = new e39(f39Var7, f39Var7.getContext(), f39Var7.b, f39Var7.a.c, cyb.a1(f39Var7.c), (byte) 1);
                                        e39Var2.j2(savedStarGift5, null);
                                        e39Var2.K1();
                                        return;
                                    default:
                                        f39 f39Var8 = f39Var2;
                                        e39 e39Var3 = new e39(f39Var8, f39Var8.getContext(), f39Var8.b, f39Var8.a.c, cyb.a1(f39Var8.c), (byte) 2);
                                        e39Var3.j2(savedStarGift5, null);
                                        e39Var3.X1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        f39Var2 = f39Var;
                        j35Var2 = j35Var;
                        str = null;
                        if (lpaVar.c() && f39Var2.d) {
                            L.b(2131232808, hi6.M0(2131749981, null), new v29(f39Var2, (byte) 3), false);
                        }
                    }
                    if (s4b.D1(i6, lpaVar.c)) {
                        if (savedStarGift.unsaved) {
                            i = 2131232234;
                            i2 = 2131749918;
                        } else {
                            i = 2131231840;
                            i2 = 2131750136;
                        }
                        z = false;
                        L.b(i, hi6.M0(i2, str), new ua8(f39Var2, savedStarGift, j35Var2, (byte) 20), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (si3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == dlc.h(i6).e()) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231914, hi6.M0(2131749855, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        f39 f39Var6 = f39Var2;
                                        e39 e39Var = new e39(f39Var6, f39Var6.getContext(), f39Var6.b, f39Var6.a.c, cyb.a1(f39Var6.c), (byte) 0);
                                        e39Var.j2(savedStarGift5, null);
                                        e39Var.x2(false);
                                        return;
                                    case 1:
                                        f39 f39Var7 = f39Var2;
                                        e39 e39Var2 = new e39(f39Var7, f39Var7.getContext(), f39Var7.b, f39Var7.a.c, cyb.a1(f39Var7.c), (byte) 1);
                                        e39Var2.j2(savedStarGift5, null);
                                        e39Var2.K1();
                                        return;
                                    default:
                                        f39 f39Var8 = f39Var2;
                                        e39 e39Var3 = new e39(f39Var8, f39Var8.getContext(), f39Var8.b, f39Var8.a.c, cyb.a1(f39Var8.c), (byte) 2);
                                        e39Var3.j2(savedStarGift5, null);
                                        e39Var3.X1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (t6bVar.h() && f39Var2.d) {
                        z2 = true;
                        L.b(2131232339, hi6.M0(2131749987, str), new ua8(f39Var2, savedStarGift, L, (byte) 21), true);
                        L.H();
                        L.u();
                    } else {
                        z2 = true;
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = bm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - bm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = true;
                        L.o0 = true;
                        L.c0();
                        j35Var2.E.getImageReceiver().w0(true);
                        z7 = true;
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
        gic gicVar = (gic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        f39 f39Var = this.a;
        lpa lpaVar = f39Var.a;
        int i = f39Var.b;
        if (f39Var.e != null) {
            Object obj3 = gicVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (f39Var.h) {
                    if (!f39Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = f39Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (f39Var.e.r(savedStarGift, z2, true)) {
                            m41.b0(lpaVar.a).Q(2131623982, 36, hi6.H(',', "GiftsPinLimit", lj7.s1(i).n4.S1.f())).j();
                        }
                        if (!z) {
                            f39Var.f.A0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                s4b s4bVar = new s4b(f39Var.getContext(), f39Var.b, lpaVar.c, cyb.a1(f39Var.c), null);
                s4bVar.i3 = new v29(f39Var, (byte) 2);
                s4bVar.L2 = new pe8(f39Var, savedStarGift, (byte) 16);
                s4bVar.j2(savedStarGift, f39Var.e);
                s4bVar.show();
            }
        }
    }
}
