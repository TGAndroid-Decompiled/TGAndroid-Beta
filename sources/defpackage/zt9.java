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
public class zt9 extends e implements r28 {
    public static final ArrayList V = new ArrayList();
    public float H;
    public ns4 I;
    public int J;
    public int K;
    public final ys9 L;
    public jg9 M;
    public int N;
    public final ArrayList O;
    public TL_stars.StarGiftAttribute P;
    public long Q;
    public xg8 R;
    public Uri S;
    public boolean T;
    public tj6 U;
    public final long a;
    public final long b;
    public final String c;
    public final ot9 d;
    public boolean e;
    public cxc f;
    public za h;
    public View n;
    public FrameLayout r;
    public dl2 s;
    public gt9 w;
    public boolean x;
    public q65 y;

    public zt9(int i, long j) {
        super(null);
        this.L = new ys9(this);
        this.O = new ArrayList();
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        ot9 ot9Var = new ot9(this.currentAccount, 0L, new vs9(this, (byte) 2));
        this.d = ot9Var;
        ot9Var.b.clear();
        ot9Var.p();
        ot9Var.q(false);
    }

    public static double F0(long j) {
        if (j <= 0) {
            return -1.0d;
        }
        double c = jl.h(j, kl.a).e(kl.b).c();
        if (c <= 0.0d) {
            return -1.0d;
        }
        return c;
    }

    public static String s0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet t0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String s0 = s0(str2);
                if (!s0.isEmpty()) {
                    hashSet.add(s0);
                }
            }
        }
        return hashSet;
    }

    public static void w0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            boolean p = b98.p(tL_starGiftUnique);
            ArrayList arrayList = V;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                WeakReference weakReference = (WeakReference) obj;
                ot9 ot9Var = (ot9) weakReference.get();
                if (ot9Var == null) {
                    arrayList.remove(weakReference);
                } else {
                    ArrayList arrayList3 = ot9Var.e;
                    if (ot9Var.a == i && (ot9Var.b.isEmpty() || ot9Var.k(tL_starGiftUnique.gift_id))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList3.size()) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                                if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                    i3++;
                                } else if (b98.p(tL_starGiftUnique2)) {
                                    if (!p) {
                                        ot9Var.s(tL_starGiftUnique2);
                                    } else {
                                        arrayList3.set(i3, tL_starGiftUnique);
                                        cxc cxcVar = ot9Var.d;
                                        if (cxcVar != null) {
                                            cxcVar.a(Boolean.FALSE);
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

    public final void A0() {
        if (getParentActivity() == null) {
            return;
        }
        q65 q65Var = this.y;
        if (q65Var != null) {
            q65Var.i(q65Var.m.getText().toString().trim());
        }
        new vtc(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public final HashSet B0() {
        HashSet hashSet = new HashSet();
        ot9 ot9Var = this.d;
        if (!ot9Var.m.isEmpty()) {
            ArrayList arrayList = ot9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                if (!ot9Var.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    hashSet.add(Long.valueOf(stargiftattributebackdrop.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet C0() {
        HashSet hashSet = new HashSet();
        ot9 ot9Var = this.d;
        if (!ot9Var.l.isEmpty()) {
            ArrayList arrayList = ot9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !ot9Var.l.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet D0() {
        HashSet hashSet = new HashSet();
        ot9 ot9Var = this.d;
        if (!ot9Var.n.isEmpty()) {
            ArrayList arrayList = ot9Var.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !ot9Var.n.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void E0(g65 g65Var, Runnable runnable) {
        n65 n65Var;
        this.N = m0();
        jg9 jg9Var = new jg9(g65Var, runnable, (byte) 20);
        this.M = jg9Var;
        q65 q65Var = this.y;
        jg9 jg9Var2 = new jg9(this, jg9Var, (byte) 21);
        fld fldVar = q65Var.G;
        q65Var.G = null;
        final jn4 jn4Var = new jn4(fldVar, jg9Var2, (byte) 21);
        g65Var.T0 = true;
        g65Var.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                jn4 jn4Var2 = jn4Var;
                switch (b) {
                    case 0:
                        jn4Var2.run();
                        return;
                    default:
                        jn4Var2.run();
                        return;
                }
            }
        };
        if (q65Var.b.showDialog(g65Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                jn4 jn4Var2 = jn4Var;
                switch (b) {
                    case 0:
                        jn4Var2.run();
                        return;
                    default:
                        jn4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.M == jg9Var) {
                this.M = null;
            }
        } else if (fldVar != null && (n65Var = (n65) fldVar.e) != null) {
            n65Var.b(true);
        }
    }

    public final CharSequence G0(boolean z) {
        String str;
        int i = this.d.g;
        if (z) {
            str = "GiftUnlistedOnly";
        } else {
            str = "GiftUnlistedMore";
        }
        return TextUtils.concat(uo6.H(',', str, i), " ", cn.H2(cn.m2(uo6.M0(2131749252, null), new s69(this, (byte) 25)), true));
    }

    public final void H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt9.H0():void");
    }

    public final void I0(boolean z) {
        float f;
        float f2;
        gt9 gt9Var = this.w;
        if (gt9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        gt9Var.setVisibility(0);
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
        scaleX.scaleY(f3).setInterpolator(k93.h).setDuration(320L).setListener(new wp4((byte) 26, this, z)).start();
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt9.J0():void");
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 8));
        this.simpleActionBar.setTitle(uo6.M0(2131742485, null));
        zfb.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        f8c.h(d7c.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za(this, this, new my8(this, (byte) 10), new us9(this), new qe8(this, (byte) 28), (byte) 4);
        this.h = zaVar;
        zaVar.j3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new wm3((byte) 10));
        this.h.l(new wj7(this, (byte) 15));
        frameLayout.addView(this.h, eff.e(-1, -1, 119));
        gt9 gt9Var = new gt9(context, new View.OnClickListener(this) {
            public final zt9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zt9 zt9Var = this.b;
                switch (b) {
                    case 0:
                        ot9 ot9Var = zt9Var.d;
                        if (!zt9Var.o0() && TextUtils.isEmpty(ot9Var.c)) {
                            ot9Var.t = ot9Var.g();
                            ot9Var.u = ot9Var.h();
                            ot9Var.v = true;
                        } else {
                            ot9Var.j();
                        }
                        zt9Var.j0();
                        return;
                    default:
                        ot9 ot9Var2 = zt9Var.d;
                        if (ot9Var2.o()) {
                            ot9Var2.u(true, true, true);
                        } else {
                            ot9Var2.u(true, false, false);
                        }
                        zt9Var.J0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.w = gt9Var;
        this.x = false;
        gt9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, eff.e(-1, -1, 119));
        ot9 ot9Var = this.d;
        if (ot9Var.e.isEmpty() && !ot9Var.z && ot9Var.A) {
            I0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, eff.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        q65 q65Var = new q65(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = q65Var;
        this.simpleActionBar.addView(q65Var.g, eff.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(cn.M(4.0f), 0, cn.M(15.0f), 0);
        linearLayout.setOrientation(0);
        dl2 dl2Var = new dl2(24, this.resourceProvider, context);
        this.s = dl2Var;
        dl2Var.b(d7c.b7, d7c.d7, d7c.e7);
        dl2Var.setDrawUnchecked(true);
        dl2Var.a(ot9Var.o(), false);
        dl2Var.setDrawBackgroundAsArc(10);
        dl2Var.setTranslationX(cn.M(4.0f));
        dl2Var.setScaleX(0.8f);
        dl2Var.setScaleY(0.8f);
        linearLayout.addView(dl2Var, eff.r(26, 26, 16));
        TextView textView = new TextView(context);
        f8c.X(textView, d7c.A6, this.resourceProvider);
        yw2.q(14.0f, 1, 2131749299, textView, null);
        linearLayout.addView(textView, eff.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        FrameLayout frameLayout3 = this.r;
        ho0 c = baseSimpleGlass.c.c(frameLayout3, null, false);
        c.q(che.m(this.resourceProvider));
        c.r(cn.M(8.0f));
        c.s(cn.M(20.0f));
        frameLayout3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final zt9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                zt9 zt9Var = this.b;
                switch (b) {
                    case 0:
                        ot9 ot9Var2 = zt9Var.d;
                        if (!zt9Var.o0() && TextUtils.isEmpty(ot9Var2.c)) {
                            ot9Var2.t = ot9Var2.g();
                            ot9Var2.u = ot9Var2.h();
                            ot9Var2.v = true;
                        } else {
                            ot9Var2.j();
                        }
                        zt9Var.j0();
                        return;
                    default:
                        ot9 ot9Var22 = zt9Var.d;
                        if (ot9Var22.o()) {
                            ot9Var22.u(true, true, true);
                        } else {
                            ot9Var22.u(true, false, false);
                        }
                        zt9Var.J0();
                        return;
                }
            }
        });
        this.r.addView(linearLayout, eff.c(-1.0f, -2));
        slf.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, eff.e(-2, 56, 81));
        if (!ot9Var.g() || (!ot9Var.h() && !ot9Var.f())) {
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
        ns4 ns4Var = new ns4(getParentActivity());
        this.I = ns4Var;
        frameLayout.addView(ns4Var, eff.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        J0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.L3;
        if (i == i3 && this.S != null && !zfb.v(this.currentAccount, false).H.isEmpty()) {
            Uri uri = this.S;
            this.S = null;
            g0(uri);
        }
        q65 q65Var = this.y;
        if (q65Var != null) {
            if (i == v28.E3) {
                q65Var.k();
            } else if (i == i3) {
                J0();
            }
        }
    }

    public final void g0(Uri uri) {
        HashSet t0 = t0(uri.getQueryParameter("collection"));
        if (!t0.isEmpty() && zfb.v(this.currentAccount, false).H.isEmpty()) {
            this.S = uri;
            return;
        }
        ot9 ot9Var = this.d;
        ot9Var.D = true;
        if (!t0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList n0 = n0();
            int size = n0.size();
            int i = 0;
            while (i < size) {
                Object obj = n0.get(i);
                i++;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                String str = starGift.title;
                if (str != null && t0.contains(s0(str))) {
                    arrayList.add(Long.valueOf(starGift.id));
                }
            }
            int f = cq7.w1(this.currentAccount).r4.x.f();
            while (arrayList.size() > f) {
                pl4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                ot9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            ot9Var.w(nt9.d);
        } else if ("price_asc".equals(queryParameter)) {
            ot9Var.w(nt9.b);
        } else if ("price_desc".equals(queryParameter)) {
            ot9Var.w(nt9.c);
        } else if ("number".equals(queryParameter)) {
            ot9Var.w(nt9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            ot9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            ot9Var.u(true, true, true);
        }
        HashSet t02 = t0(uri.getQueryParameter("model"));
        HashSet t03 = t0(uri.getQueryParameter("backdrop"));
        HashSet t04 = t0(uri.getQueryParameter("symbol"));
        xg8 xg8Var = new xg8(t02, t03, t04, false, (byte) 4);
        if (!t02.isEmpty() || !t03.isEmpty() || !t04.isEmpty()) {
            this.R = xg8Var;
        }
        ot9Var.D = false;
        if (ot9Var.E) {
            ot9Var.r();
        }
    }

    public final boolean h0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        ot9 ot9Var = this.d;
        int i = 0;
        if (z6) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = ot9Var.h;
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
            ArrayList arrayList2 = ot9Var.h;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        ot9Var.l.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = ot9Var.i;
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
            ArrayList arrayList4 = ot9Var.i;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    ot9Var.m.add(Integer.valueOf(i5));
                }
            }
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
            return false;
        } else {
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = ot9Var.j;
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
            ArrayList arrayList6 = ot9Var.j;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        ot9Var.n.add(Long.valueOf(j2));
                    }
                }
            }
        }
        ot9Var.r();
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
        if ((getLastStoryViewer() == null || getLastStoryViewer().K0) && mr2.h(getThemedColor(d7c.U6)) > 0.699999988079071d) {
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
        q65 q65Var = this.y;
        if (q65Var != null) {
            q65Var.j();
        }
        ot9 ot9Var = this.d;
        ot9Var.l.clear();
        ot9Var.m.clear();
        ot9Var.n.clear();
        HashSet hashSet = new HashSet(ot9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(ot9Var.c);
        ot9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            ot9Var.t(arrayList2);
        } else if (isEmpty) {
            ot9Var.r();
        }
        J0();
    }

    public final ArrayList k0() {
        ArrayList arrayList = new ArrayList();
        ArrayList n0 = n0();
        int size = n0.size();
        int i = 0;
        while (i < size) {
            Object obj = n0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            c65 c65Var = new c65();
            c65Var.a = starGift.id;
            c65Var.b = starGift.title;
            c65Var.d = starGift;
            c65Var.e = starGift.getDocument();
            c65Var.c = (int) starGift.availability_resale;
            c65Var.i = F0(starGift.resell_min_stars);
            c65Var.k = starGift.is_new;
            arrayList.add(c65Var);
        }
        return arrayList;
    }

    public final void l0(ArrayList arrayList) {
        ot9 ot9Var = this.d;
        ArrayList arrayList2 = ot9Var.e;
        ArrayList arrayList3 = ot9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(t85.i(0, (TL_stars.TL_starGiftUnique) obj, false, false, false, true, false));
        }
        CharSequence charSequence = null;
        if (!ot9Var.z && ot9Var.A) {
            if (ot9Var.g > 0 && !arrayList3.isEmpty()) {
                if (this.U == null) {
                    tj6 tj6Var = new tj6(getParentActivity(), null);
                    this.U = tj6Var;
                    f8c.X(tj6Var, d7c.u6, this.resourceProvider);
                    f8c.G(this.U, d7c.Rc, this.resourceProvider);
                    this.U.setTextSize(1, 14.0f);
                    this.U.setGravity(17);
                    this.U.setPadding(cn.M(48.0f), cn.M(20.0f), cn.M(48.0f), cn.M(20.0f));
                }
                this.U.setText(G0(false));
                arrayList.add(yrc.j(-16, this.U));
            }
        } else {
            yrc q = yrc.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            yrc q2 = yrc.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            yrc q3 = yrc.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                yrc q4 = yrc.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                yrc q5 = yrc.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                yrc q6 = yrc.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                yrc q7 = yrc.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                yrc q8 = yrc.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                yrc q9 = yrc.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                yrc q10 = yrc.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                yrc q11 = yrc.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                yrc q12 = yrc.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                yrc q13 = yrc.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                yrc q14 = yrc.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                yrc q15 = yrc.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        }
        gt9 gt9Var = this.w;
        if (gt9Var != null) {
            if (ot9Var.g > 0) {
                charSequence = G0(true);
            }
            gt9Var.setUnlisted(charSequence);
        }
        if (arrayList.isEmpty() && !ot9Var.z) {
            z = true;
        }
        I0(z);
    }

    public final int m0() {
        ot9 ot9Var = this.d;
        int size = ot9Var.i.size();
        int size2 = ot9Var.j.size();
        int hashCode = ot9Var.o.hashCode();
        int hashCode2 = ot9Var.p.hashCode();
        return ot9Var.q.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (ot9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList n0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = zfb.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new iv7((byte) 21));
        return arrayList;
    }

    public final boolean o0() {
        ot9 ot9Var = this.d;
        HashSet hashSet = new HashSet(ot9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && ot9Var.l.isEmpty() && ot9Var.m.isEmpty() && ot9Var.n.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        q65 q65Var = this.y;
        if (q65Var != null && q65Var.m.hasFocus()) {
            if (z) {
                q65 q65Var2 = this.y;
                if (q65Var2.m.hasFocus()) {
                    cn.x1(q65Var2.m);
                    q65Var2.g();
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
        getNotificationCenter().a(this, v28.E3);
        getNotificationCenter().a(this, v28.L3);
        zfb.v(this.currentAccount, false).m();
        zfb.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.d.i();
        i0();
        this.M = null;
        this.P = null;
        this.R = null;
        this.T = true;
        getNotificationCenter().n(this, v28.E3);
        getNotificationCenter().n(this, v28.L3);
        q65 q65Var = this.y;
        if (q65Var != null) {
            cn.r(q65Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null && v3bVar.getOccupyStatusBar()) {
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
        H0();
    }

    public final boolean p0() {
        int M0;
        ot9 ot9Var = this.d;
        if (!ot9Var.z && !ot9Var.A && (this.h.getLayoutManager() instanceof bi6) && (M0 = ((bi6) this.h.getLayoutManager()).M0()) != -1 && M0 >= ot9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void q0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == yuc.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            b61 b0 = b61.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = uo6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            u51 O = b0.O(document, M0, uo6.a0(null, null, 2131752831, jz6.l(tL_starGiftUnique.num, ',', sb)));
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
        zs9 zs9Var = new zs9(bundle, tL_starGiftUnique, j);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof h01) && z) {
                ((h01) dialog).P0 = true;
            }
            finishFragment();
            e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(zs9Var, false, z);
            }
        } else {
            presentFragment(zs9Var, true, z);
        }
        cxc cxcVar = this.f;
        if (cxcVar != null) {
            cxcVar.a(Boolean.valueOf(z));
        }
    }

    public final void r0(HashSet hashSet) {
        ot9 ot9Var = this.d;
        if (hashSet.equals(new HashSet(ot9Var.b))) {
            return;
        }
        this.P = null;
        this.R = null;
        ArrayList n0 = n0();
        ArrayList arrayList = new ArrayList();
        int size = n0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = n0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (hashSet.contains(Long.valueOf(starGift.id))) {
                arrayList.add(Long.valueOf(starGift.id));
            }
        }
        if (n0.size() > 1 && arrayList.size() == n0.size()) {
            arrayList.clear();
        }
        int f = cq7.w1(this.currentAccount).r4.x.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                pl4.v(1, arrayList);
            }
            b61.b0(this).Q(2131623982, 36, uo6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!ot9Var.b.contains(l)) {
                this.y.x.F0(longValue);
            }
        }
        ot9Var.t(arrayList);
        J0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(yrc yrcVar) {
        Object obj = yrcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            ndb ndbVar = new ndb(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            ndbVar.q2();
            ndbVar.g2 = this.e;
            ndbVar.Q2 = new us9(this);
            q65 q65Var = this.y;
            if (q65Var != null) {
                q65Var.i(q65Var.m.getText().toString().trim());
            }
            ndbVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            ndbVar.O2 = new us9(this);
            showDialog(ndbVar);
        }
    }

    public final void x0(int i) {
        boolean z;
        int i2;
        int i3;
        HashSet D0;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        Activity parentActivity = getParentActivity();
        if (z) {
            i2 = 2131749331;
        } else {
            i2 = 2131749312;
        }
        String M0 = uo6.M0(i2, null);
        if (z) {
            i3 = 2131749605;
        } else {
            i3 = 2131749602;
        }
        String M02 = uo6.M0(i3, null);
        if (z) {
            D0 = B0();
        } else {
            D0 = D0();
        }
        g65 g65Var = new g65(parentActivity, i, M0, M02, D0, new va((byte) 6, this, z), this.resourceProvider);
        r47 r47Var = new r47(this, z, g65Var, (byte) 18);
        r47Var.run();
        E0(g65Var, r47Var);
    }

    public final void y0() {
        g65 g65Var = new g65(getParentActivity(), 0, uo6.M0(2131749612, null), uo6.M0(2131745398, null), new HashSet(this.d.b), new vs9(this, (byte) 1), this.resourceProvider);
        int f = cq7.w1(this.currentAccount).r4.x.f();
        String H = uo6.H(',', "Gift2ResaleCollectionsLimit", f);
        g65Var.p1 = Math.max(1, f);
        g65Var.q1 = H;
        g65Var.F0(k0());
        E0(g65Var, new jg9(this, g65Var, (byte) 19));
    }

    public final void z0() {
        ot9 ot9Var = this.d;
        if (ot9Var.m()) {
            yw2.v(null, 2131749608, b61.b0(this), 2131624084, 36);
            return;
        }
        long longValue = ((Long) ot9Var.b.get(0)).longValue();
        g65 g65Var = new g65(getParentActivity(), 1, uo6.M0(2131749314, null), uo6.M0(2131749603, null), C0(), new vs9(this, (byte) 0), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        ig9 ig9Var = new ig9(this, hashMap, g65Var, (byte) 4);
        TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts = new TLMethod_payments_getResaleStarGifts();
        tLMethod_payments_getResaleStarGifts.gift_id = longValue;
        tLMethod_payments_getResaleStarGifts.offset = "";
        tLMethod_payments_getResaleStarGifts.limit = 100;
        tLMethod_payments_getResaleStarGifts.sort_by_price = true;
        ot9Var.x(tLMethod_payments_getResaleStarGifts);
        this.O.add(Integer.valueOf(getConnectionsManager().sendRequest(tLMethod_payments_getResaleStarGifts, new vw0(hashMap, zArr, g65Var, ig9Var, (byte) 18))));
        g65Var.o1 = new pr1(this, zArr, g65Var, longValue, hashMap, (byte) 1);
        ig9Var.run();
        E0(g65Var, ig9Var);
    }

    public zt9(long j, String str, long j2, z6c z6cVar) {
        super(null);
        this.L = new ys9(this);
        this.O = new ArrayList();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = z6cVar;
        ot9 ot9Var = new ot9(this.currentAccount, j2, new vs9(this, (byte) 2));
        this.d = ot9Var;
        ot9Var.q(false);
    }
}
