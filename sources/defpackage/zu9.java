package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getResaleStarGifts;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class zu9 extends e implements f38 {
    public static final ArrayList U = new ArrayList();
    public float H;
    public ps4 I;
    public int J;
    public int K;
    public final zt9 L;
    public bh9 M;
    public int N;
    public final ArrayList O;
    public TL_stars.StarGiftAttribute P;
    public long Q;
    public xh8 R;
    public boolean S;
    public vj6 T;
    public final long a;
    public final long b;
    public final String c;
    public final pu9 d;
    public boolean e;
    public kyc f;
    public za h;
    public View n;
    public FrameLayout r;
    public fl2 s;
    public hu9 w;
    public boolean x;
    public t65 y;

    public zu9(int i, long j, ou9 ou9Var) {
        super(null);
        this.L = new zt9(this);
        this.O = new ArrayList();
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        pu9 pu9Var = new pu9(this.currentAccount, 0L, new vt9(this, (byte) 2));
        this.d = pu9Var;
        pu9Var.b.clear();
        pu9Var.r = ou9Var;
        pu9Var.p();
        pu9Var.q(false);
    }

    public static Runnable A0(int i, boolean z, kyc kycVar) {
        zu9 l0 = l0(i, z);
        if (l0 != null) {
            kycVar.a(l0);
            return new wd((byte) 10);
        }
        j38 f = j38.f(i);
        yt9 yt9Var = new yt9(f, i, z, kycVar);
        f.a(yt9Var, j38.L3);
        return new bh9(f, yt9Var, (byte) 26);
    }

    public static double H0(long j) {
        if (j <= 0) {
            return -1.0d;
        }
        double c = jl.h(j, kl.a).e(kl.b).c();
        if (c <= 0.0d) {
            return -1.0d;
        }
        return c;
    }

    public static zu9 l0(int i, boolean z) {
        ou9 ou9Var;
        int i2 = 0;
        ygb v = ygb.v(i, false);
        ArrayList arrayList = v.H;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && starGift.availability_resale > 0) {
                long e = hwc.h(i).e();
                if (z) {
                    ou9Var = ou9.d;
                } else {
                    ou9Var = ou9.b;
                }
                zu9 zu9Var = new zu9(i, e, ou9Var);
                zu9Var.e = true;
                return zu9Var;
            }
        }
        v.U();
        return null;
    }

    public static String t0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet u0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String t0 = t0(str2);
                if (!t0.isEmpty()) {
                    hashSet.add(t0);
                }
            }
        }
        return hashSet;
    }

    public static void x0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            boolean p = z98.p(tL_starGiftUnique);
            ArrayList arrayList = U;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                WeakReference weakReference = (WeakReference) obj;
                pu9 pu9Var = (pu9) weakReference.get();
                if (pu9Var == null) {
                    arrayList.remove(weakReference);
                } else {
                    ArrayList arrayList3 = pu9Var.e;
                    if (pu9Var.a == i && (pu9Var.b.isEmpty() || pu9Var.k(tL_starGiftUnique.gift_id))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList3.size()) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                                if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                    i3++;
                                } else if (z98.p(tL_starGiftUnique2)) {
                                    if (!p) {
                                        pu9Var.s(tL_starGiftUnique2);
                                    } else {
                                        arrayList3.set(i3, tL_starGiftUnique);
                                        kyc kycVar = pu9Var.d;
                                        if (kycVar != null) {
                                            kycVar.a(Boolean.FALSE);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void B0() {
        pu9 pu9Var = this.d;
        if (pu9Var.m()) {
            ax2.v(null, 2131749609, d61.b0(this), 2131624084, 36);
            return;
        }
        long longValue = ((Long) pu9Var.b.get(0)).longValue();
        j65 j65Var = new j65(getParentActivity(), 1, xo6.M0(2131749311, null), xo6.M0(2131749604, null), E0(), new vt9(this, (byte) 0), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        dd9 dd9Var = new dd9(this, hashMap, j65Var, (byte) 5);
        TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts = new TLMethod_payments_getResaleStarGifts();
        tLMethod_payments_getResaleStarGifts.gift_id = longValue;
        tLMethod_payments_getResaleStarGifts.offset = "";
        tLMethod_payments_getResaleStarGifts.limit = 100;
        tLMethod_payments_getResaleStarGifts.sort_by_price = true;
        pu9Var.x(tLMethod_payments_getResaleStarGifts);
        this.O.add(Integer.valueOf(getConnectionsManager().sendRequest(tLMethod_payments_getResaleStarGifts, new ww0(hashMap, zArr, j65Var, dd9Var, (byte) 18))));
        j65Var.o1 = new rr1(this, zArr, j65Var, longValue, hashMap, (byte) 1);
        dd9Var.run();
        G0(j65Var, dd9Var);
    }

    public final void C0() {
        if (getParentActivity() == null) {
            return;
        }
        t65 t65Var = this.y;
        if (t65Var != null) {
            t65Var.i(t65Var.m.getText().toString().trim());
        }
        new evc(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public final HashSet D0() {
        HashSet hashSet = new HashSet();
        pu9 pu9Var = this.d;
        if (!pu9Var.m.isEmpty()) {
            ArrayList arrayList = pu9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                if (!pu9Var.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    hashSet.add(Long.valueOf(stargiftattributebackdrop.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet E0() {
        HashSet hashSet = new HashSet();
        pu9 pu9Var = this.d;
        if (!pu9Var.l.isEmpty()) {
            ArrayList arrayList = pu9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !pu9Var.l.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet F0() {
        HashSet hashSet = new HashSet();
        pu9 pu9Var = this.d;
        if (!pu9Var.n.isEmpty()) {
            ArrayList arrayList = pu9Var.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !pu9Var.n.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void G0(j65 j65Var, Runnable runnable) {
        q65 q65Var;
        this.N = n0();
        bh9 bh9Var = new bh9(j65Var, runnable, (byte) 23);
        this.M = bh9Var;
        t65 t65Var = this.y;
        bh9 bh9Var2 = new bh9(this, bh9Var, (byte) 24);
        omd omdVar = t65Var.G;
        t65Var.G = null;
        final ln4 ln4Var = new ln4(omdVar, bh9Var2, (byte) 21);
        j65Var.T0 = true;
        j65Var.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                ln4 ln4Var2 = ln4Var;
                switch (b) {
                    case 0:
                        ln4Var2.run();
                        return;
                    default:
                        ln4Var2.run();
                        return;
                }
            }
        };
        if (t65Var.b.showDialog(j65Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                ln4 ln4Var2 = ln4Var;
                switch (b) {
                    case 0:
                        ln4Var2.run();
                        return;
                    default:
                        ln4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.M == bh9Var) {
                this.M = null;
            }
        } else if (omdVar != null && (q65Var = (q65) omdVar.e) != null) {
            q65Var.b(true);
        }
    }

    public final CharSequence I0(boolean z) {
        String str;
        int i = this.d.g;
        if (z) {
            str = "GiftUnlistedOnly";
        } else {
            str = "GiftUnlistedMore";
        }
        return TextUtils.concat(xo6.H(',', str, i), " ", cn.H2(cn.m2(xo6.M0(2131749249, null), new h99(this, (byte) 23)), true));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu9.J0():void");
    }

    public final void K0(boolean z) {
        float f;
        float f2;
        hu9 hu9Var = this.w;
        if (hu9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        hu9Var.setVisibility(0);
        ViewPropertyAnimator animate = this.w.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.95f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.95f;
        }
        scaleX.scaleY(f3).setInterpolator(m93.h).setDuration(320L).setListener(new yp4((byte) 26, this, z)).start();
    }

    public final void L0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu9.L0():void");
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 9));
        this.simpleActionBar.setTitle(xo6.M0(2131742482, null));
        ygb.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        n9c.h(l8c.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za(this, this, new mz8(this, (byte) 10), new ut9(this), new qf8(this, (byte) 28), (byte) 4);
        this.h = zaVar;
        zaVar.j3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new ym3((byte) 10));
        this.h.l(new lk7(this, (byte) 15));
        frameLayout.addView(this.h, mgf.e(-1, -1, 119));
        hu9 hu9Var = new hu9(context, new View.OnClickListener(this) {
            public final zu9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zu9 zu9Var = this.b;
                switch (b) {
                    case 0:
                        pu9 pu9Var = zu9Var.d;
                        if (!zu9Var.p0() && TextUtils.isEmpty(pu9Var.c)) {
                            pu9Var.t = pu9Var.g();
                            pu9Var.u = pu9Var.h();
                            pu9Var.v = true;
                        } else {
                            pu9Var.j();
                        }
                        zu9Var.j0();
                        return;
                    default:
                        pu9 pu9Var2 = zu9Var.d;
                        if (pu9Var2.o()) {
                            pu9Var2.u(true, true, true);
                        } else {
                            pu9Var2.u(true, false, false);
                        }
                        zu9Var.L0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.w = hu9Var;
        this.x = false;
        hu9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, mgf.e(-1, -1, 119));
        pu9 pu9Var = this.d;
        if (pu9Var.e.isEmpty() && !pu9Var.z && pu9Var.A) {
            K0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, mgf.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        t65 t65Var = new t65(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = t65Var;
        this.simpleActionBar.addView(t65Var.g, mgf.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(cn.M(4.0f), 0, cn.M(15.0f), 0);
        linearLayout.setOrientation(0);
        fl2 fl2Var = new fl2(24, this.resourceProvider, context);
        this.s = fl2Var;
        fl2Var.b(l8c.b7, l8c.d7, l8c.e7);
        fl2Var.setDrawUnchecked(true);
        fl2Var.a(pu9Var.o(), false);
        fl2Var.setDrawBackgroundAsArc(10);
        fl2Var.setTranslationX(cn.M(4.0f));
        fl2Var.setScaleX(0.8f);
        fl2Var.setScaleY(0.8f);
        linearLayout.addView(fl2Var, mgf.r(26, 26, 16));
        TextView textView = new TextView(context);
        n9c.X(textView, l8c.A6, this.resourceProvider);
        ax2.q(14.0f, 1, 2131749296, textView, null);
        linearLayout.addView(textView, mgf.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        FrameLayout frameLayout3 = this.r;
        io0 c = baseSimpleGlass.c.c(frameLayout3, null, false);
        c.q(fie.m(this.resourceProvider));
        c.r(cn.M(8.0f));
        c.s(cn.M(20.0f));
        frameLayout3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final zu9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                zu9 zu9Var = this.b;
                switch (b) {
                    case 0:
                        pu9 pu9Var2 = zu9Var.d;
                        if (!zu9Var.p0() && TextUtils.isEmpty(pu9Var2.c)) {
                            pu9Var2.t = pu9Var2.g();
                            pu9Var2.u = pu9Var2.h();
                            pu9Var2.v = true;
                        } else {
                            pu9Var2.j();
                        }
                        zu9Var.j0();
                        return;
                    default:
                        pu9 pu9Var22 = zu9Var.d;
                        if (pu9Var22.o()) {
                            pu9Var22.u(true, true, true);
                        } else {
                            pu9Var22.u(true, false, false);
                        }
                        zu9Var.L0();
                        return;
                }
            }
        });
        this.r.addView(linearLayout, mgf.c(-1.0f, -2));
        anf.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, mgf.e(-2, 56, 81));
        if (!pu9Var.g() || (!pu9Var.h() && !pu9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = cn.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        ps4 ps4Var = new ps4(getParentActivity());
        this.I = ps4Var;
        frameLayout.addView(ps4Var, mgf.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        L0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t65 t65Var = this.y;
        if (t65Var != null) {
            if (i == j38.E3) {
                t65Var.k();
            } else if (i == j38.L3) {
                L0();
            }
        }
    }

    public final void g0(Uri uri) {
        pu9 pu9Var = this.d;
        pu9Var.D = true;
        HashSet u0 = u0(uri.getQueryParameter("collection"));
        if (!u0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList o0 = o0();
            int size = o0.size();
            int i = 0;
            while (i < size) {
                Object obj = o0.get(i);
                i++;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                String str = starGift.title;
                if (str != null && u0.contains(t0(str))) {
                    arrayList.add(Long.valueOf(starGift.id));
                }
            }
            int f = pq7.v1(this.currentAccount).r4.w.f();
            while (arrayList.size() > f) {
                rl4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                pu9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            pu9Var.w(ou9.d);
        } else if ("price_asc".equals(queryParameter)) {
            pu9Var.w(ou9.b);
        } else if ("price_desc".equals(queryParameter)) {
            pu9Var.w(ou9.c);
        } else if ("number".equals(queryParameter)) {
            pu9Var.w(ou9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            pu9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            pu9Var.u(true, true, true);
        }
        HashSet u02 = u0(uri.getQueryParameter("model"));
        HashSet u03 = u0(uri.getQueryParameter("backdrop"));
        HashSet u04 = u0(uri.getQueryParameter("symbol"));
        xh8 xh8Var = new xh8(u02, u03, u04, false, (byte) 4);
        if (!u02.isEmpty() || !u03.isEmpty() || !u04.isEmpty()) {
            this.R = xh8Var;
        }
        pu9Var.D = false;
        if (pu9Var.E) {
            pu9Var.r();
        }
    }

    public final boolean h0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        pu9 pu9Var = this.d;
        int i = 0;
        if (z6) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = pu9Var.h;
                int size = arrayList.size();
                z4 = false;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    TLRPC.Document document2 = ((TL_stars.starGiftAttributeModel) obj).document;
                    if (document2 != null && document2.id == document.id) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z4 |= z5;
                }
            } else {
                z4 = false;
            }
            if (!z4) {
                return false;
            }
            ArrayList arrayList2 = pu9Var.h;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        pu9Var.l.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = pu9Var.i;
            int size3 = arrayList3.size();
            boolean z7 = false;
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                if (((TL_stars.starGiftAttributeBackdrop) obj3).backdrop_id == i3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z7 |= z3;
            }
            if (!z7) {
                return false;
            }
            ArrayList arrayList4 = pu9Var.i;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    pu9Var.m.add(Integer.valueOf(i5));
                }
            }
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
            return false;
        } else {
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = pu9Var.j;
                int size5 = arrayList5.size();
                z = false;
                int i6 = 0;
                while (i6 < size5) {
                    Object obj5 = arrayList5.get(i6);
                    i6++;
                    TLRPC.Document document5 = ((TL_stars.starGiftAttributePattern) obj5).document;
                    if (document5 != null && document5.id == document4.id) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z |= z2;
                }
            } else {
                z = false;
            }
            if (!z) {
                return false;
            }
            ArrayList arrayList6 = pu9Var.j;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        pu9Var.n.add(Long.valueOf(j2));
                    }
                }
            }
        }
        pu9Var.r();
        return true;
    }

    public final void i0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getConnectionsManager().cancelRequest(((Integer) obj).intValue(), true);
        }
        arrayList.clear();
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().K0) && or2.h(getThemedColor(l8c.U6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.P = null;
        this.R = null;
        t65 t65Var = this.y;
        if (t65Var != null) {
            t65Var.j();
        }
        pu9 pu9Var = this.d;
        pu9Var.l.clear();
        pu9Var.m.clear();
        pu9Var.n.clear();
        HashSet hashSet = new HashSet(pu9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(pu9Var.c);
        pu9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            pu9Var.t(arrayList2);
        } else if (isEmpty) {
            pu9Var.r();
        }
        L0();
    }

    public final ArrayList k0() {
        ArrayList arrayList = new ArrayList();
        ArrayList o0 = o0();
        int size = o0.size();
        int i = 0;
        while (i < size) {
            Object obj = o0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            f65 f65Var = new f65();
            f65Var.a = starGift.id;
            f65Var.b = starGift.title;
            f65Var.d = starGift.getDocument();
            f65Var.c = (int) starGift.availability_resale;
            f65Var.h = H0(starGift.resell_min_stars);
            f65Var.j = starGift.is_new;
            arrayList.add(f65Var);
        }
        return arrayList;
    }

    public final void m0(ArrayList arrayList) {
        pu9 pu9Var = this.d;
        ArrayList arrayList2 = pu9Var.e;
        ArrayList arrayList3 = pu9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(v85.i(0, (TL_stars.TL_starGiftUnique) obj, false, false, false, true, false));
        }
        CharSequence charSequence = null;
        if (!pu9Var.z && pu9Var.A) {
            if (pu9Var.g > 0 && !arrayList3.isEmpty()) {
                if (this.T == null) {
                    vj6 vj6Var = new vj6(getParentActivity(), null);
                    this.T = vj6Var;
                    n9c.X(vj6Var, l8c.u6, this.resourceProvider);
                    n9c.G(this.T, l8c.Rc, this.resourceProvider);
                    this.T.setTextSize(1, 14.0f);
                    this.T.setGravity(17);
                    this.T.setPadding(cn.M(48.0f), cn.M(20.0f), cn.M(48.0f), cn.M(20.0f));
                }
                this.T.setText(I0(false));
                arrayList.add(htc.j(-16, this.T));
            }
        } else {
            htc q = htc.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            htc q2 = htc.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            htc q3 = htc.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                htc q4 = htc.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                htc q5 = htc.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                htc q6 = htc.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                htc q7 = htc.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                htc q8 = htc.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                htc q9 = htc.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                htc q10 = htc.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                htc q11 = htc.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                htc q12 = htc.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                htc q13 = htc.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                htc q14 = htc.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                htc q15 = htc.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        }
        hu9 hu9Var = this.w;
        if (hu9Var != null) {
            if (pu9Var.g > 0) {
                charSequence = I0(true);
            }
            hu9Var.setUnlisted(charSequence);
        }
        if (arrayList.isEmpty() && !pu9Var.z) {
            z = true;
        }
        K0(z);
    }

    public final int n0() {
        pu9 pu9Var = this.d;
        int size = pu9Var.i.size();
        int size2 = pu9Var.j.size();
        int hashCode = pu9Var.o.hashCode();
        int hashCode2 = pu9Var.p.hashCode();
        return pu9Var.q.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (pu9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList o0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = ygb.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new wv7((byte) 21));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        t65 t65Var = this.y;
        if (t65Var != null && t65Var.m.hasFocus()) {
            if (z) {
                t65 t65Var2 = this.y;
                if (t65Var2.m.hasFocus()) {
                    cn.x1(t65Var2.m);
                    t65Var2.g();
                    return false;
                }
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, j38.E3);
        getNotificationCenter().a(this, j38.L3);
        ygb.v(this.currentAccount, false).m();
        ygb.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.d.i();
        i0();
        this.M = null;
        this.P = null;
        this.R = null;
        this.S = true;
        getNotificationCenter().n(this, j38.E3);
        getNotificationCenter().n(this, j38.L3);
        t65 t65Var = this.y;
        if (t65Var != null) {
            cn.r(t65Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null && v4bVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, cn.m);
        }
        this.J = i2;
        this.K = Math.max(i4, cn.n);
        if (this.h == null) {
            return;
        }
        int M = cn.M(83.0f) + zi0.h(this.J);
        int i5 = -zi0.g(this.J);
        int i6 = -zi0.g(this.K);
        cn.z3(this.h, cn.M(8.67f), i5, cn.M(8.67f), i6);
        this.h.setPadding(0, (cn.M(10.0f) + M) - i5, 0, (cn.M(56.0f) + this.K) - i6);
        cn.z3(this.w, 0, M, 0, 0);
        cn.z3(this.r, 0, 0, 0, this.K);
        J0();
    }

    public final boolean p0() {
        pu9 pu9Var = this.d;
        HashSet hashSet = new HashSet(pu9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && pu9Var.l.isEmpty() && pu9Var.m.isEmpty() && pu9Var.n.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean q0() {
        int M0;
        pu9 pu9Var = this.d;
        if (!pu9Var.z && !pu9Var.A && (this.h.getLayoutManager() instanceof di6) && (M0 = ((di6) this.h.getLayoutManager()).M0()) != -1 && M0 >= pu9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void r0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == hwc.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            d61 b0 = d61.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = xo6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            w51 O = b0.O(document, M0, xo6.a0(null, null, 2131752831, yz6.k(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
            this.I.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        au9 au9Var = new au9(bundle, tL_starGiftUnique, j);
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof i01) && z) {
                ((i01) dialog).P0 = true;
            }
            finishFragment();
            e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(au9Var, false, z);
            }
        } else {
            presentFragment(au9Var, true, z);
        }
        kyc kycVar = this.f;
        if (kycVar != null) {
            kycVar.a(Boolean.valueOf(z));
        }
    }

    public final void s0(HashSet hashSet) {
        pu9 pu9Var = this.d;
        if (hashSet.equals(new HashSet(pu9Var.b))) {
            return;
        }
        this.P = null;
        this.R = null;
        ArrayList o0 = o0();
        ArrayList arrayList = new ArrayList();
        int size = o0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = o0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (hashSet.contains(Long.valueOf(starGift.id))) {
                arrayList.add(Long.valueOf(starGift.id));
            }
        }
        if (o0.size() > 1 && arrayList.size() == o0.size()) {
            arrayList.clear();
        }
        int f = pq7.v1(this.currentAccount).r4.w.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                rl4.v(1, arrayList);
            }
            d61.b0(this).Q(2131623982, 36, xo6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!pu9Var.b.contains(l)) {
                this.y.x.F0(longValue);
            }
        }
        pu9Var.t(arrayList);
        L0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(htc htcVar) {
        Object obj = htcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            meb mebVar = new meb(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            mebVar.q2();
            mebVar.g2 = this.e;
            mebVar.Q2 = new ut9(this);
            t65 t65Var = this.y;
            if (t65Var != null) {
                t65Var.i(t65Var.m.getText().toString().trim());
            }
            mebVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            mebVar.O2 = new ut9(this);
            showDialog(mebVar);
        }
    }

    public final void y0(int i) {
        boolean z;
        int i2;
        int i3;
        HashSet F0;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        Activity parentActivity = getParentActivity();
        if (z) {
            i2 = 2131749328;
        } else {
            i2 = 2131749309;
        }
        String M0 = xo6.M0(i2, null);
        if (z) {
            i3 = 2131749606;
        } else {
            i3 = 2131749603;
        }
        String M02 = xo6.M0(i3, null);
        if (z) {
            F0 = D0();
        } else {
            F0 = F0();
        }
        j65 j65Var = new j65(parentActivity, i, M0, M02, F0, new va((byte) 6, this, z), this.resourceProvider);
        f57 f57Var = new f57(this, z, j65Var, (byte) 18);
        f57Var.run();
        G0(j65Var, f57Var);
    }

    public final void z0() {
        j65 j65Var = new j65(getParentActivity(), 0, xo6.M0(2131749613, null), xo6.M0(2131745395, null), new HashSet(this.d.b), new vt9(this, (byte) 1), this.resourceProvider);
        int f = pq7.v1(this.currentAccount).r4.w.f();
        String H = xo6.H(',', "Gift2ResaleCollectionsLimit", f);
        j65Var.q1 = Math.max(1, f);
        j65Var.r1 = H;
        j65Var.E0(k0());
        G0(j65Var, new bh9(this, j65Var, (byte) 22));
    }

    public zu9(long j, String str, long j2, h8c h8cVar) {
        super(null);
        this.L = new zt9(this);
        this.O = new ArrayList();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = h8cVar;
        pu9 pu9Var = new pu9(this.currentAccount, j2, new vt9(this, (byte) 2));
        this.d = pu9Var;
        pu9Var.q(false);
    }
}
