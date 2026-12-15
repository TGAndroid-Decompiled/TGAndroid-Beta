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
public final class z29 implements xmc, ymc {
    public final g39 a;

    public z29(g39 g39Var) {
        this.a = g39Var;
    }

    @Override
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        g39 g39Var;
        final TL_stars.SavedStarGift savedStarGift;
        k35 k35Var;
        final g39 g39Var2;
        k35 k35Var2;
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
        k35 k35Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift2;
        g39 g39Var3 = this.a;
        int i6 = g39Var3.b;
        mpa mpaVar = g39Var3.a;
        boolean z7 = false;
        if (g39Var3.e != null) {
            if (view instanceof k35) {
                Object obj = iicVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    k35 k35Var4 = (k35) view;
                    TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
                    e eVar = mpaVar.a;
                    u6b u6bVar = mpaVar.e;
                    t06 L = t06.L(eVar, view);
                    mpaVar.K = L;
                    if (u6bVar.h()) {
                        if (!g39Var3.d) {
                            u6bVar.d().size();
                        }
                        t06 M = L.M();
                        M.b(2131231246, ii6.M0(2131753742, null), new uo1(L, (byte) 2), false);
                        M.k();
                        ol3 ol3Var = new ol3(g39Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(g39Var3.getContext());
                        ol3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(ol3Var, j3f.o(-1, -2));
                        if (u6bVar.d().size() + 1 < mj7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, g39Var3.c, g39Var3.getContext(), false, false);
                            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i7 = eyb.y8;
                            c8Var.c(i7, eyb.z8);
                            c8Var.i(0.12f, i7);
                            c8Var.k(ii6.M0(2131750047, null), 2131231833, null);
                            c8Var.setOnClickListener(new ux4(g39Var3, L, savedStarGift3, (byte) 18));
                            linearLayout.addView(c8Var, j3f.o(-1, -2));
                        }
                        ArrayList d = u6bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = u6bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    k35Var3 = k35Var4;
                                    if (e7b.h((TL_stars.SavedStarGift) obj2, savedStarGift3)) {
                                        z6 = z8;
                                        break;
                                    }
                                    k35Var4 = k35Var3;
                                    i10 = i11;
                                } else {
                                    k35Var3 = k35Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, g39Var3.c, g39Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            g39 g39Var4 = g39Var3;
                            c8Var2.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i12 = eyb.y8;
                            c8Var2.c(i12, eyb.z8);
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
                            c8Var2.setOnClickListener(new pb7(g39Var4, z6, tL_starGiftCollection, savedStarGift4, L, (byte) 1));
                            linearLayout2.addView(c8Var2, j3f.o(-1, -2));
                            linearLayout = linearLayout2;
                            savedStarGift3 = savedStarGift4;
                            g39Var3 = g39Var4;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            k35Var4 = k35Var3;
                            z8 = true;
                            z7 = false;
                        }
                        g39Var = g39Var3;
                        savedStarGift = savedStarGift3;
                        k35Var = k35Var4;
                        L.b(2131232056, ii6.M0(2131750346, null), new j20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        g39Var = g39Var3;
                        savedStarGift = savedStarGift3;
                        k35Var = k35Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (mpaVar.c() && !g39Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = ii6.M0(2131749821, null);
                                i5 = 2131232423;
                            } else {
                                str = null;
                                M0 = ii6.M0(2131750026, null);
                                i5 = 2131232303;
                            }
                            g39 g39Var5 = g39Var;
                            int i13 = i5;
                            g39Var2 = g39Var5;
                            k35Var2 = k35Var;
                            L.b(i13, M0, new gy8(g39Var2, savedStarGift, k35Var2, view, (byte) 6), false);
                            L.l(2131232808, ii6.M0(2131749981, str), new w29(g39Var2, (byte) 0), savedStarGift.pinned_to_top);
                        } else {
                            g39Var2 = g39Var;
                            k35Var2 = k35Var;
                            str = null;
                            if (mpaVar.c() && g39Var2.d) {
                                L.b(2131232808, ii6.M0(2131749981, null), new w29(g39Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = mj7.s1(i6).P2 + "/nft/" + savedStarGift.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (t4b.D1(i6, si3.n(tL_starGiftUnique.owner_id))) {
                            if (t4b.F1(i6, tL_starGiftUnique)) {
                                i3 = 2131231910;
                                i4 = 2131749816;
                            } else {
                                i3 = 2131231932;
                                i4 = 2131749779;
                            }
                            L.b(i3, ii6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                    switch (b) {
                                        case 0:
                                            g39 g39Var6 = g39Var2;
                                            f39 f39Var = new f39(g39Var6, g39Var6.getContext(), g39Var6.b, g39Var6.a.c, eyb.a1(g39Var6.c), (byte) 0);
                                            f39Var.j2(savedStarGift5, null);
                                            f39Var.x2(false);
                                            return;
                                        case 1:
                                            g39 g39Var7 = g39Var2;
                                            f39 f39Var2 = new f39(g39Var7, g39Var7.getContext(), g39Var7.b, g39Var7.a.c, eyb.a1(g39Var7.c), (byte) 1);
                                            f39Var2.j2(savedStarGift5, null);
                                            f39Var2.K1();
                                            return;
                                        default:
                                            g39 g39Var8 = g39Var2;
                                            f39 f39Var3 = new f39(g39Var8, g39Var8.getContext(), g39Var8.b, g39Var8.a.c, eyb.a1(g39Var8.c), (byte) 2);
                                            f39Var3.j2(savedStarGift5, null);
                                            f39Var3.X1();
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
                        L.l(2131232214, ii6.M0(2131751721, str), new xz8(g39Var2, str2, (byte) 7), z4);
                        if (str2 != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        L.l(2131232373, ii6.M0(2131745093, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        g39 g39Var6 = g39Var2;
                                        f39 f39Var = new f39(g39Var6, g39Var6.getContext(), g39Var6.b, g39Var6.a.c, eyb.a1(g39Var6.c), (byte) 0);
                                        f39Var.j2(savedStarGift5, null);
                                        f39Var.x2(false);
                                        return;
                                    case 1:
                                        g39 g39Var7 = g39Var2;
                                        f39 f39Var2 = new f39(g39Var7, g39Var7.getContext(), g39Var7.b, g39Var7.a.c, eyb.a1(g39Var7.c), (byte) 1);
                                        f39Var2.j2(savedStarGift5, null);
                                        f39Var2.K1();
                                        return;
                                    default:
                                        g39 g39Var8 = g39Var2;
                                        f39 f39Var3 = new f39(g39Var8, g39Var8.getContext(), g39Var8.b, g39Var8.a.c, eyb.a1(g39Var8.c), (byte) 2);
                                        f39Var3.j2(savedStarGift5, null);
                                        f39Var3.X1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        g39Var2 = g39Var;
                        k35Var2 = k35Var;
                        str = null;
                        if (mpaVar.c() && g39Var2.d) {
                            L.b(2131232808, ii6.M0(2131749981, null), new w29(g39Var2, (byte) 3), false);
                        }
                    }
                    if (t4b.D1(i6, mpaVar.c)) {
                        if (savedStarGift.unsaved) {
                            i = 2131232234;
                            i2 = 2131749918;
                        } else {
                            i = 2131231840;
                            i2 = 2131750136;
                        }
                        z = false;
                        L.b(i, ii6.M0(i2, str), new va8(g39Var2, savedStarGift, k35Var2, (byte) 20), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (si3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == glc.h(i6).e()) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231914, ii6.M0(2131749855, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        g39 g39Var6 = g39Var2;
                                        f39 f39Var = new f39(g39Var6, g39Var6.getContext(), g39Var6.b, g39Var6.a.c, eyb.a1(g39Var6.c), (byte) 0);
                                        f39Var.j2(savedStarGift5, null);
                                        f39Var.x2(false);
                                        return;
                                    case 1:
                                        g39 g39Var7 = g39Var2;
                                        f39 f39Var2 = new f39(g39Var7, g39Var7.getContext(), g39Var7.b, g39Var7.a.c, eyb.a1(g39Var7.c), (byte) 1);
                                        f39Var2.j2(savedStarGift5, null);
                                        f39Var2.K1();
                                        return;
                                    default:
                                        g39 g39Var8 = g39Var2;
                                        f39 f39Var3 = new f39(g39Var8, g39Var8.getContext(), g39Var8.b, g39Var8.a.c, eyb.a1(g39Var8.c), (byte) 2);
                                        f39Var3.j2(savedStarGift5, null);
                                        f39Var3.X1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (u6bVar.h() && g39Var2.d) {
                        z2 = true;
                        L.b(2131232339, ii6.M0(2131749987, str), new va8(g39Var2, savedStarGift, L, (byte) 21), true);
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
                        k35Var2.E.getImageReceiver().w0(true);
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
        iic iicVar = (iic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        g39 g39Var = this.a;
        mpa mpaVar = g39Var.a;
        int i = g39Var.b;
        if (g39Var.e != null) {
            Object obj3 = iicVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (g39Var.h) {
                    if (!g39Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = g39Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (g39Var.e.r(savedStarGift, z2, true)) {
                            m41.b0(mpaVar.a).Q(2131623982, 36, ii6.H(',', "GiftsPinLimit", mj7.s1(i).n4.S1.f())).j();
                        }
                        if (!z) {
                            g39Var.f.A0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                t4b t4bVar = new t4b(g39Var.getContext(), g39Var.b, mpaVar.c, eyb.a1(g39Var.c), null);
                t4bVar.i3 = new w29(g39Var, (byte) 2);
                t4bVar.L2 = new qe8(g39Var, savedStarGift, (byte) 16);
                t4bVar.j2(savedStarGift, g39Var.e);
                t4bVar.show();
            }
        }
    }
}
