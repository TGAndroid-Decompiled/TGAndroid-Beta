package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;
public final class yia extends e implements ut7, hs5, vn6, wa4 {
    public p66 E;
    public ria F;
    public uc0 G;
    public gf0 H;
    public FrameLayout I;
    public FrameLayout J;
    public ImageView K;
    public TextView L;
    public TextView M;
    public TextView N;
    public boolean O;
    public View P;
    public View Q;
    public int R;
    public zfa S;
    public int T;
    public boolean U;
    public ValueAnimator V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public final in0 a;
    public float a0;
    public ca1 b;
    public float b0;
    public mhc c;
    public final ArrayList c0;
    public hta d;
    public int d0;
    public hta e;
    public int e0;
    public qia f;
    public int f0;
    public boolean g0;
    public is5 h;
    public AnimatorSet n;
    public eg5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public yia(Bundle bundle) {
        super(bundle);
        this.a = new in0(0, this, n63.h, 350L, false);
        this.R = 0;
        this.Y = -1.0f;
        this.c0 = new ArrayList();
        this.f0 = -1;
        this.g0 = true;
    }

    public static t25 Z(yia yiaVar) {
        return yiaVar.glassEngine;
    }

    @Override
    public final q35 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void I(float f) {
        eg5 eg5Var = this.r;
        if (eg5Var == null) {
            return;
        }
        eg5Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        eg5 eg5Var = this.r;
        if (eg5Var == null) {
            return;
        }
        eg5Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ul.e3(new fj1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 6));
    }

    public final void a0() {
        ata ataVar;
        boolean z;
        int i;
        int i2;
        if (this.O && (z = (ataVar = this.simpleActionBar).N) != this.g0) {
            this.g0 = z;
            if (z) {
                i = 2131231246;
            } else {
                i = 2131232509;
            }
            ataVar.setBackButtonImageAnimated(i);
            ata ataVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746175;
            }
            ataVar2.setBackButtonContentDescription(fg6.M0(i2, null));
        }
    }

    public final void b0(ArrayList arrayList) {
        boolean z;
        CharSequence charSequence;
        int i;
        String str;
        int i2;
        String str2;
        int i3 = 0;
        if (this.d.x()) {
            arrayList.add(yfc.E(a.getCurrentActionBarHeight()));
            qia qiaVar = this.f;
            ArrayList arrayList2 = qiaVar.d;
            ArrayList arrayList3 = qiaVar.w;
            if (qiaVar.x) {
                ArrayList arrayList4 = qiaVar.r;
                int size = arrayList4.size();
                int i4 = 0;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList4.get(i5);
                    i5++;
                    int i6 = hja.b;
                    yfc L = yfc.L(hja.class);
                    L.m = (CharSequence) qiaVar.n.get(i4);
                    L.H = (fz8) obj;
                    arrayList.add(L);
                    i4++;
                }
                if (!qiaVar.s.isEmpty()) {
                    arrayList.add(yfc.s(fg6.M0(2131745155, null)));
                    ArrayList arrayList5 = qiaVar.s;
                    int size2 = arrayList5.size();
                    while (i3 < size2) {
                        Object obj2 = arrayList5.get(i3);
                        i3++;
                        int i7 = hja.b;
                        yfc L2 = yfc.L(hja.class);
                        L2.m = (CharSequence) qiaVar.n.get(i4);
                        L2.H = (dh7) obj2;
                        arrayList.add(L2);
                        i4++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(yfc.s(fg6.M0(2131745142, null)));
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (obj3 instanceof fz8) {
                        fz8 fz8Var = (fz8) obj3;
                        String str3 = fz8Var.a;
                        int i9 = hja.b;
                        yfc L3 = yfc.L(hja.class);
                        L3.m = str3;
                        L3.H = fz8Var;
                        arrayList.add(L3);
                    } else if (obj3 instanceof dh7) {
                        dh7 dh7Var = (dh7) obj3;
                        String str4 = dh7Var.a;
                        int i10 = hja.b;
                        yfc L4 = yfc.L(hja.class);
                        L4.m = str4;
                        L4.H = dh7Var;
                        arrayList.add(L4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(yfc.s(fg6.M0(2131745155, null)));
                int size4 = arrayList2.size();
                while (i3 < size4) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    dh7 dh7Var2 = (dh7) obj4;
                    String str5 = dh7Var2.a;
                    int i11 = hja.b;
                    yfc L5 = yfc.L(hja.class);
                    L5.m = str5;
                    L5.H = dh7Var2;
                    arrayList.add(L5);
                }
                return;
            }
            return;
        }
        arrayList.add(yfc.n(this.x, 188));
        this.c0.clear();
        for (int i12 = 0; i12 < 4; i12++) {
            if (uic.h(i12).o() && this.currentAccount != i12) {
                this.c0.add(Integer.valueOf(i12));
            }
        }
        Collections.sort(this.c0, new ir7((byte) 27));
        Set set = getMessagesController().x3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(wia.i(fg6.M0(2131749290, null), fg6.M0(2131749291, null), null, null, fg6.M0(2131749292, null), new oia(this, (byte) 0)));
            arrayList.add(yfc.D(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(wia.i(fg6.a0(null, null, 2131752114, pvb.k(new StringBuilder("+"), getUserConfig().f().phone, ud8.g())), ul.P2(fg6.M0(2131752113, null), -1, 0, new nia(this, (byte) 1), null), fg6.M0(2131752111, null), new oia(this, (byte) 1), m2b.f2(fg6.M0(2131752109, null)), new oia(this, (byte) 2)));
            arrayList.add(yfc.D(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(wia.i(fg6.M0(2131742303, null), fg6.M0(2131742302, null), fg6.M0(2131742301, null), new oia(this, (byte) 3), fg6.M0(2131742300, null), new oia(this, (byte) 4)));
            arrayList.add(yfc.D(null));
        }
        if (this.c0.size() > 0) {
            arrayList.add(yfc.v(fg6.M0(2131745165, null)));
            for (int i13 = 0; i13 < this.c0.size(); i13++) {
                int intValue = ((Integer) this.c0.get(i13)).intValue();
                int i14 = sia.b;
                yfc L6 = yfc.L(sia.class);
                L6.d = i13;
                L6.A = intValue;
                arrayList.add(L6);
            }
            arrayList.add(yfc.D(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().n4.x0.f) {
            c D = c.D(this.currentAccount);
            if (svb.I.o()) {
                i2 = 2131232744;
            } else {
                i2 = 2131232743;
            }
            String M0 = fg6.M0(2131742787, null);
            int i15 = ksb.W;
            String str6 = M0;
            if (ConnectionsManager.getInstance(uic.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = ksb.b(M0);
            }
            String str7 = str6;
            if (D.A() > 0) {
                str2 = c.s(D.A(), false);
            } else {
                str2 = null;
            }
            arrayList.add(uia.i(25, 0, 0, i2, str7, null, str2));
            arrayList.add(yfc.D(null));
        }
        arrayList.add(uia.i(1, -14899731, -15431455, 2131232720, fg6.M0(2131745167, null), fg6.M0(2131745166, null), null));
        arrayList.add(uia.i(2, -1007845, -1996271, 2131232726, fg6.M0(2131745163, null), fg6.M0(2131745162, null), null));
        arrayList.add(uia.i(3, -11154873, -14175180, 2131232740, fg6.M0(2131745144, null), fg6.M0(2131745143, null), null));
        arrayList.add(uia.i(5, -765355, -2148011, 2131232741, fg6.M0(2131745148, null), fg6.M0(2131745147, null), null));
        arrayList.add(uia.i(6, -11565578, -13276952, 2131232727, fg6.M0(2131745161, null), fg6.M0(2131745160, null), null));
        arrayList.add(uia.i(7, -14899731, -15497247, 2131232731, fg6.M0(2131745154, null), fg6.M0(2131745153, null), null));
        arrayList.add(uia.i(8, -13451058, -14836538, 2131232728, fg6.M0(2131745158, null), fg6.M0(2131745157, null), null));
        arrayList.add(uia.i(9, -881871, -1940716, 2131232738, fg6.M0(2131745146, null), fg6.M0(2131745145, null), null));
        arrayList.add(uia.i(10, -3903756, -6335009, 2131232736, fg6.M0(2131745151, null), fg6.j0(), null));
        arrayList.add(yfc.D(null));
        if (!z && getMessagesController().n4.x0.f) {
            c D2 = c.D(this.currentAccount);
            if (svb.I.o()) {
                i = 2131232744;
            } else {
                i = 2131232743;
            }
            String M02 = fg6.M0(2131742787, null);
            int i16 = ksb.W;
            String str8 = M02;
            if (ConnectionsManager.getInstance(uic.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str8 = ksb.b(M02);
            }
            String str9 = str8;
            if (D2.A() > 0) {
                str = c.s(D2.A(), false);
            } else {
                str = null;
            }
            arrayList.add(uia.i(25, 0, 0, i, str9, null, str));
            arrayList.add(yfc.D(null));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(uia.i(11, -4826625, -10388225, 2131232739, fg6.M0(2131743826, null), null, null));
        }
        if (getMessagesController().j5()) {
            x4b v = x4b.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = fg6.M0(2131743810, null);
            if (v.e && j > 0) {
                charSequence = c7b.H0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(uia.i(12, -1071598, -1608430, 2131232742, M03, null, charSequence));
        }
        x4b v2 = x4b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(uia.i(13, -14965523, -15431455, 2131231130, fg6.M0(2131749279, null), null, c7b.H0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(uia.i(15, -765355, -2148011, 2131232723, fg6.M0(2131743847, null), null, null));
        }
        if (!getMessagesController().O3()) {
            arrayList.add(uia.i(16, -816335, -1940716, 2131232732, fg6.M0(2131745312, null), null, null));
        }
        if (((yfc) f10.g(1, arrayList)).a != 7) {
            arrayList.add(yfc.D(null));
        }
        arrayList.add(yfc.v(fg6.M0(2131745152, null)));
        arrayList.add(uia.i(17, -1007845, -1996271, 2131232722, fg6.M0(2131753971, null), null, null));
        arrayList.add(uia.i(18, -14965523, -15431455, 2131232729, fg6.M0(2131743837, null), null, null));
        arrayList.add(uia.i(23, -3903756, -6335009, 2131232730, fg6.M0(2131743834, null), null, null));
        arrayList.add(uia.i(19, -11154873, -14175180, 2131232737, fg6.M0(2131746460, null), null, null));
        if (j21.a) {
            arrayList.add(yfc.D(null));
            arrayList.add(yfc.v(fg6.M0(2131745159, null)));
            arrayList.add(uia.i(20, -11154873, -14175180, 0, fg6.M0(2131751571, null), null, null));
            arrayList.add(uia.i(21, -11154873, -14175180, 0, fg6.M0(2131751572, null), null, null));
            arrayList.add(uia.i(22, -765355, -2148011, 0, fg6.M0(2131751608, null), null, null));
        }
        arrayList.add(yfc.m(this.N));
    }

    public final void c0() {
        qh7.s1(this.currentAccount).j0(null);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new ca1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.g0 = true;
        this.simpleActionBar.setTitle(fg6.M0(2131745168, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 14));
        this.simpleActionBar.setBackground(null);
        gta D = this.simpleActionBar.D();
        hta a = D.a(0, 2131232510);
        a.N();
        a.E0 = new u20(this, (byte) 23);
        this.d = a;
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        hta a2 = D.a(1, 2131231250);
        this.e = a2;
        a2.setContentDescription(fg6.M0(2131754834, null));
        this.e.e(2, 2131232203, fg6.M0(2131748487, null));
        qia qiaVar = new qia(this, this, context);
        this.f = qiaVar;
        qiaVar.H();
        mhc mhcVar = new mhc(this, new hp8(this, (byte) 23), new pia(this), new pia(this));
        this.c = mhcVar;
        mhcVar.setCaptureSectionsDecoratorAllowed(true);
        mhc mhcVar2 = this.c;
        mhcVar2.h3.r = false;
        mhcVar2.y1();
        this.c.setSectionsDrawBackground(true);
        hh0.i(this.c, 0, 0, ul.M(12.0f), this.e0);
        this.c.setClipToPadding(false);
        this.c.j(new wr7(this, (byte) 23));
        this.b.addView(this.c, n0f.e(-1, -1, 119));
        View view = new View(context);
        this.Q = view;
        view.setBackground(getBaseSimpleGlass().b(this.Q));
        this.b.addView(this.Q, n0f.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, n0f.e(-1, -2, 55));
        is5 is5Var = new is5(0, true, true);
        this.h = is5Var;
        is5Var.I = true;
        is5Var.a = this;
        is5Var.b = this;
        this.x = new FrameLayout(context);
        p66 p66Var = new p66((byte) 23, context, this);
        this.E = p66Var;
        this.x.addView(p66Var, n0f.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.E.setOnClickListener(new oia(this, (byte) 5));
        b7f.a(this.E);
        this.x.addOnLayoutChangeListener(new wl1(this, (byte) 9));
        this.F = new l19(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        frameLayout.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.F.addView(this.y, n0f.e(90, 90, 51));
        ca1 ca1Var = this.b;
        ca1Var.addView(this.F, ca1Var.indexOfChild(this.c) + 1, n0f.c(-1.0f, -1));
        this.G = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.H = gf0Var;
        gf0Var.setRoundRadius(ul.M(90.0f));
        this.y.addView(this.H, n0f.c(-1.0f, -1));
        eg5 eg5Var = new eg5(this, context);
        this.r = eg5Var;
        eg5Var.setSize(ul.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, n0f.c(-1.0f, -1));
        n0(false, false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        int M = ul.M(32.0f);
        int i = svb.a7;
        ShapeDrawable K = svb.K(M, getThemedColor(i));
        mwb M2 = qwb.M(i);
        nvb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(K);
        qwb.j(frameLayout2, K, M2, null, resourceProvider);
        this.I.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.J = frameLayout3;
        int M3 = ul.M(30.0f);
        int i2 = svb.Di;
        ShapeDrawable K2 = svb.K(M3, getThemedColor(i2));
        mwb M4 = qwb.M(i2);
        nvb resourceProvider2 = getResourceProvider();
        frameLayout3.setBackground(K2);
        qwb.j(frameLayout3, K2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.K.setImageResource(2131231151);
        this.J.addView(this.K, n0f.e(22, 22, 17));
        this.I.addView(this.J, n0f.c(30.0f, 30));
        this.I.setPivotX(0.0f);
        this.I.setPivotY(0.0f);
        ca1 ca1Var2 = this.b;
        ca1Var2.addView(this.I, ca1Var2.indexOfChild(this.F) + 1, n0f.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 22.0f);
        this.L.setTypeface(ul.o());
        this.L.setGravity(17);
        this.L.setSingleLine();
        TextView textView2 = this.L;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView l = er8.l(this.x, this.L, n0f.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        this.M.setGravity(17);
        this.M.setSingleLine();
        this.M.setEllipsize(truncateAt);
        TextView l2 = er8.l(this.x, this.M, n0f.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.N = l2;
        l2.setTextSize(1, 14.0f);
        qwb.X(this.N, svb.B6, getResourceProvider());
        this.N.setPadding(ul.M(21.0f), ul.M(10.0f), ul.M(21.0f), ul.M(10.0f));
        this.N.setGravity(17);
        TextView textView3 = this.N;
        int i3 = svb.i6;
        qwb.R(textView3, svb.f0(getThemedColor(i3), 2, -1), null, qwb.M(i3), getResourceProvider());
        this.N.setOnClickListener(new oia(this, (byte) 6));
        this.P = new View(context);
        o0(true, false);
        this.c.h3.O(false);
        m0(getUserConfig().f());
        q0();
        a0();
        this.simpleActionBar.setBackground(null);
        int i4 = this.mSystemInsets.b;
        if (this.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i4;
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                this.Q.setLayoutParams(layoutParams);
            }
        }
        o0(true, false);
        ca1 ca1Var3 = this.b;
        pia piaVar = new pia(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(ca1Var3, piaVar);
        ca1 ca1Var4 = this.b;
        this.fragmentView = ca1Var4;
        return ca1Var4;
    }

    public final void d0() {
        boolean z;
        TLRPC.User X1 = qh7.s1(this.currentAccount).X1(Long.valueOf(uic.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = uic.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        is5 is5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        is5Var.n(z, new nia(this, (byte) 0), new h5((byte) 6), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mhc mhcVar;
        if (i == yt7.B3) {
            m0(getUserConfig().f());
            mhc mhcVar2 = this.c;
            if (mhcVar2 != null) {
                mhcVar2.h3.O(true);
            }
        } else if (i == 2) {
            m0(getUserConfig().f());
        } else if (i == yt7.u1 && (mhcVar = this.c) != null) {
            mhcVar.h3.O(true);
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void e0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        TLRPC.VideoSize y;
        this.f0 = -1;
        if (tL_error == null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getUserConfig().e()));
            if (X1 == null) {
                X1 = getUserConfig().f();
                if (X1 == null) {
                    return;
                }
                getMessagesController().j4(X1, false, false);
            } else {
                getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = df4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = df4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = df4.y(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            X1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (x != null) {
                tL_userProfilePhoto.photo_small = x.location;
            }
            if (x2 != null) {
                tL_userProfilePhoto.photo_big = x2.location;
            }
            if (x != null && this.s != null) {
                df4.H(this.currentAccount);
                File L = df4.L(x, null, true, true);
                df4.H(this.currentAccount);
                df4.L(this.s, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String l = to9.l(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                rr5.z().P(l, to9.l(sb2, x.location.local_id, "@90_90"), sr5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                df4.H(this.currentAccount);
                new File(str).renameTo(df4.L(y, "mp4", true, true));
            } else if (x2 != null && this.w != null) {
                df4.H(this.currentAccount);
                File L2 = df4.L(x2, null, true, true);
                df4.H(this.currentAccount);
                df4.L(this.w, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().o1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().m2(Y1, false);
            }
            m0(X1);
        }
        this.s = null;
        this.w = null;
        n0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(qh7.w5));
        getNotificationCenter().k(yt7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void f0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.H.n(sr5.e(fileLocation), "90_90", this.G, null);
            n0(true, false);
        } else if (this.s == null) {
            return;
        } else {
            TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
            if (inputFile != null) {
                tL_photos_uploadProfilePhoto.file = inputFile;
                tL_photos_uploadProfilePhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tL_photos_uploadProfilePhoto.video = inputFile2;
                int i = tL_photos_uploadProfilePhoto.flags;
                tL_photos_uploadProfilePhoto.video_start_ts = d;
                tL_photos_uploadProfilePhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
                tL_photos_uploadProfilePhoto.flags |= 16;
            }
            this.f0 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new iq7(this, str, (byte) 26));
        }
        this.simpleActionBar.D().requestLayout();
    }

    public final void g0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
        yw6 d0 = yw6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new nc7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    @Override
    public final xj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = qh7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new iq7(this, tL_attachMenuBot, (byte) 25), 66);
    }

    public final void i0(yfc yfcVar) {
        Object obj = yfcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
                LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
            } else {
                s5d.a(getParentActivity(), new iy9(this, tL_attachMenuBot, (byte) 5), null);
            }
        } else if (yfcVar.I(sia.class)) {
            int i = yfcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        } else if (yfcVar.I(hja.class)) {
            Object obj2 = yfcVar.H;
            if (obj2 instanceof fz8) {
                fz8 fz8Var = (fz8) obj2;
                fp5 parentLayout = getParentLayout();
                fz8Var.b.run();
                ul.h3(parentLayout, fz8Var.c);
            } else if (obj2 instanceof dh7) {
                yt7.f(this.currentAccount).k(yt7.e1, this.f.F, ((dh7) obj2).c);
            }
            Object obj3 = yfcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (yfcVar.d) {
                case 1:
                    k0(new UserInfoActivity());
                    return;
                case 2:
                    k0(new ThemeActivity(0));
                    return;
                case 3:
                    k0(new PrivacySettingsActivity());
                    return;
                case 4:
                case 14:
                case 24:
                default:
                    return;
                case 5:
                    k0(new NotificationsSettingsActivity());
                    return;
                case 6:
                    k0(new DataSettingsActivity());
                    return;
                case 7:
                    k0(new FiltersSetupActivity());
                    return;
                case 8:
                    k0(new SessionsActivity(0));
                    return;
                case 9:
                    k0(new ed6());
                    return;
                case 10:
                    k0(new LanguageSelectActivity());
                    return;
                case 11:
                    k0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    k0(new c7b());
                    return;
                case 13:
                    k0(new kpb());
                    return;
                case 15:
                    k0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    z05.a1(false, tk0.a(uic.t0).b());
                    return;
                case 17:
                    showDialog(xj.R(this, this.resourceProvider));
                    return;
                case 18:
                    q11.u(getParentActivity(), fg6.M0(2131743835, null));
                    return;
                case 19:
                    q11.u(getParentActivity(), fg6.M0(2131746458, null));
                    return;
                case 20:
                    ProfileActivity.w3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.w3(getParentActivity(), true);
                    return;
                case 22:
                    if4.a();
                    return;
                case 23:
                    if (qh7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    } else {
                        q11.u(getParentActivity(), fg6.M0(2131743833, null));
                        return;
                    }
                case 25:
                    k0(new wyc());
                    return;
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.a.f;
    }

    @Override
    public final q35 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(yfc yfcVar, View view) {
        String str;
        Object obj = yfcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            ay0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new nia(this, (byte) 2));
            return true;
        }
        if (yfcVar.I(hja.class)) {
            Object obj2 = yfcVar.H;
            if (obj2 instanceof fz8) {
                str = ((fz8) obj2).h;
            } else if (obj2 instanceof dh7) {
                str = ((dh7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                sy5 K = sy5.K(this, view);
                K.b(2131232212, fg6.M0(2131751720, null), new b4a(this, str, (byte) 15), false);
                K.Z(this.c.a1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void k0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (ul.Q1() && (launchActivity = LaunchActivity.H1) != null && (actionBarLayout = launchActivity.r0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.j(false, false);
            }
            cp5 cp5Var = new cp5(eVar);
            cp5Var.c = true;
            cp5Var.g = true;
            actionBarLayout.R(cp5Var);
            return;
        }
        presentFragment(eVar);
    }

    public final void l0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.Q;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void m0(TLRPC.User user) {
        String str;
        if (this.H == null || this.f0 != -1) {
            return;
        }
        this.G.q(user);
        this.H.g(user, this.G);
        this.L.setText(ijc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(ud8.g().f("+" + user.phone));
        }
        String p = ijc.p(user);
        if (p != null) {
            sb.append(" • @");
            sb.append(p);
        }
        this.M.setText(sb);
        TextView textView = this.N;
        String str2 = null;
        try {
            PackageInfo packageInfo = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0);
            int i = packageInfo.versionCode;
            int i2 = i / 10;
            int i3 = i % 10;
            if (i3 != 1 && i3 != 2) {
                org.telegram.messenger.a.t();
                str = "universal " + Build.CPU_ABI + " " + Build.CPU_ABI2;
            } else {
                str = "store bundled " + Build.CPU_ABI + " " + Build.CPU_ABI2;
            }
            Locale locale = Locale.US;
            str2 = fg6.a0(null, null, 2131743805, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            if4.g(e, true);
        }
        textView.setText(str2);
    }

    public final void n0(boolean z, boolean z2) {
        if (this.r == null) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.n = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.n = animatorSet2;
            eg5 eg5Var = this.r;
            if (z) {
                eg5Var.setVisibility(0);
                this.n.playTogether(ObjectAnimator.ofFloat(this.r, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(eg5Var, View.ALPHA, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new m8a((byte) 1, this, z));
            this.n.start();
            return;
        }
        eg5 eg5Var2 = this.r;
        if (z) {
            eg5Var2.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        eg5Var2.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void o0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yia.o0(boolean, boolean):void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ata ataVar = this.simpleActionBar;
        if (ataVar.N) {
            if (z) {
                ataVar.x(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        zfa zfaVar = this.S;
        if (zfaVar != null) {
            zfaVar.a();
            this.S = null;
        }
        yt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zfa zfaVar2 = new zfa(notificationCenter, this);
        zfaVar2.b(2);
        zfaVar2.b(yt7.B3);
        zfaVar2.b(yt7.u1);
        this.S = zfaVar2;
        Bundle bundle = this.arguments;
        int i = 0;
        if (bundle != null) {
            this.O = bundle.getBoolean("hasMainTabs", false);
        }
        if (this.O) {
            i = ul.M(72.0f);
        }
        this.e0 = i;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        zfa zfaVar = this.S;
        if (zfaVar != null) {
            zfaVar.a();
            this.S = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        hhc hhcVar = this.c.h3;
        if (hhcVar != null) {
            hhcVar.O(false);
        }
    }

    public final void p0() {
        if (this.F != null && this.y != null) {
            float height = this.E.getHeight() / 2.0f;
            View view = this.E;
            float f = 1.0f;
            while (view != null && view != this.fragmentView && (view.getParent() instanceof View)) {
                height += view.getY();
                f *= view.getAlpha();
                view = (View) view.getParent();
            }
            if (view == this.fragmentView && this.E.isAttachedToWindow() && this.E.getHeight() != 0) {
                float f2 = 0.0f;
                for (View view2 = this.x; view2 != null && view2 != this.c && (view2.getParent() instanceof View); view2 = (View) view2.getParent()) {
                    f2 += view2.getY();
                }
                float paddingTop = (height - f2) + this.c.getPaddingTop();
                ria riaVar = this.F;
                float f3 = -ul.M(16.0f);
                jt7 jt7Var = riaVar.n;
                if (jt7Var != null && jt7Var.c) {
                    f3 = jt7Var.e.centerY();
                }
                float a = t1f.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
                float max = Math.max(height, f3);
                this.Z = height;
                this.a0 = paddingTop;
                this.b0 = f3;
                float M = ul.M(90.0f);
                float scaleX = this.E.getScaleX() * (ul.T1(ul.M(this.F.getHiddenAvatarSizeDp()), M, a) / M);
                float f4 = (M * scaleX) / 2.0f;
                float width = (this.F.getWidth() / 2.0f) - f4;
                if (max != this.W || scaleX != this.X || a != this.Y || f != this.F.getAlpha() || width != this.y.getTranslationX()) {
                    this.W = max;
                    this.X = scaleX;
                    this.Y = a;
                    this.F.setAlpha(f);
                    this.y.setScaleX(scaleX);
                    this.y.setScaleY(scaleX);
                    this.y.setTranslationX(width);
                    float f5 = max - f4;
                    this.y.setTranslationY(f5);
                    this.I.setAlpha(t1f.a(ul.z1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
                    this.I.setScaleX(scaleX);
                    this.I.setScaleY(scaleX);
                    this.I.setTranslationX((ul.M(60.0f) * scaleX) + width);
                    this.I.setTranslationY((ul.M(60.0f) * scaleX) + f5);
                    this.F.setHideProgress(1.0f - a);
                }
            } else if (this.Y != 0.0f) {
                this.Y = 0.0f;
                this.F.setHideProgress(1.0f);
                this.I.setAlpha(0.0f);
            }
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            a0();
        }
    }

    public final void q0() {
        this.L.setTextColor(getThemedColor(svb.G6));
        this.M.setTextColor(getThemedColor(svb.y6));
        this.d.V();
        int themedColor = getThemedColor(svb.d6);
        if (this.P.getBackground() == null || themedColor != this.T) {
            this.T = themedColor;
            this.P.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.r1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void w() {
        this.c.C0(0);
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void G() {
    }

    @Override
    public final void U() {
    }

    public yia() {
        this(null);
    }

    @Override
    public final void J(float f, int i) {
    }
}
