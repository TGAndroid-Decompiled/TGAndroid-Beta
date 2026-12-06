package org.telegram.ui;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.app.KeyguardManager;
import android.app.PictureInPictureUiState;
import android.content.ClipData;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class LaunchActivity extends xh0 implements bp5, ut7, rl3 {
    public static final String C1 = UUID.randomUUID().toString();
    public static final Pattern D1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean E1;
    public static int F1;
    public static boolean G1;
    public static LaunchActivity H1;
    public static Pattern I1;
    public static qt J1;
    public static LaunchActivity K1;
    public bnb A1;
    public gsb B0;
    public int B1;
    public wl0 C0;
    public wd E0;
    public View F0;
    public wd G0;
    public boolean H0;
    public HashMap I0;
    public HashMap J0;
    public Intent K0;
    public boolean L0;
    public boolean M0;
    public boolean N0;
    public boolean O0;
    public String P0;
    public String Q0;
    public boolean R;
    public TLRPC.TL_wallPaper R0;
    public String S;
    public rvb S0;
    public String T;
    public TLRPC.TL_theme T0;
    public CharSequence U;
    public boolean U0;
    public ArrayList V;
    public wd V0;
    public ArrayList W;
    public ArrayList X;
    public boolean X0;
    public Uri Y;
    public vba Y0;
    public String Z;
    public lw3 Z0;
    public ArrayList a0;
    public ArrayList b0;
    public Uri c0;
    public int d0;
    public k54 e1;
    public ok f1;
    public x9d g1;
    public s85 h0;
    public boolean h1;
    public ArrayList i0;
    public ru4 i1;
    public ArrayList j0;
    public m66 j1;
    public String k0;
    public n66 k1;
    public ActionMode l0;
    public boolean l1;
    public boolean m0;
    public zfa m1;
    public nyb n0;
    public zfa n1;
    public h51 o0;
    public ActionBarLayout p0;
    public v56 p1;
    public ActionBarLayout q0;
    public og2 q1;
    public ActionBarLayout r0;
    public boolean r1;
    public o66 s0;
    public ViewGroup s1;
    public FrameLayout t0;
    public final s08 t1;
    public ca1 u0;
    public wd u1;
    public p66 v0;
    public wd v1;
    public k66 w0;
    public boolean w1;
    public kz0 x0;
    public long x1;
    public kt3 y0;
    public int[] y1;
    public x58 z0;
    public ValueAnimator z1;
    public final ArrayList Q = new ArrayList();
    public final ArrayList e0 = new ArrayList();
    public final ArrayList f0 = new ArrayList();
    public final ArrayList g0 = new ArrayList();
    public final ArrayList A0 = new ArrayList();
    public final ArrayList D0 = new ArrayList();
    public boolean W0 = false;
    public final ArrayList a1 = new ArrayList();
    public final SparseIntArray b1 = new SparseIntArray();
    public int c1 = 5934;
    public final i66 d1 = new Object();
    public boolean o1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.t1 = new s08(this);
        this.B1 = 0;
    }

    public static void C0(k5 k5Var, xl3 xl3Var, CharSequence charSequence, long j, k97 k97Var, long j2, boolean z, int i, int i2) {
        boolean z2;
        zla zlaVar;
        zla zlaVar2;
        int i3 = k5Var.a;
        if (xl3Var != null && (zlaVar2 = xl3Var.I2) != null && !zlaVar2.n) {
            z2 = false;
        } else {
            z2 = true;
        }
        TLRPC.WebPage webPage = null;
        if (z2 && xl3Var != null && (zlaVar = xl3Var.I2) != null) {
            webPage = zlaVar.getLoadedWebPage();
        }
        TLRPC.WebPage webPage2 = webPage;
        if (!TextUtils.isEmpty(charSequence)) {
            if (webPage2 == null && z2) {
                vea.Z(k5Var, charSequence, j, j2, z, i, i2);
                return;
            }
            CharSequence G = vea.G(charSequence);
            if (G != null && G.length() != 0) {
                CharSequence[] charSequenceArr = {G};
                vea.B(i3).q0(tea.b(charSequenceArr[0].toString(), j, k97Var, k97Var, webPage2, z2, yw6.d0(i3).Y(charSequenceArr, true, true), null, null, z, i, i2, null, false));
            }
        }
    }

    public static void E(int i) {
        LaunchActivity launchActivity = K1;
        if (launchActivity != null) {
            launchActivity.D(i);
        }
    }

    public static void G0(LaunchActivity launchActivity, int i, TLRPC.TL_attachMenuBot tL_attachMenuBot, String str, boolean z) {
        String E12;
        org.telegram.ui.ActionBar.e Q = Q();
        if (Q != null) {
            long j = tL_attachMenuBot.bot_id;
            t7d b = t7d.b(i, j, j, tL_attachMenuBot.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.O() != null && launchActivity.O().l(b) != null) {
                return;
            }
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(tL_attachMenuBot.bot_id));
            if (X1 == null) {
                E12 = null;
            } else {
                E12 = qh7.s1(i).E1(X1.restriction_reason);
            }
            if (!TextUtils.isEmpty(E12)) {
                qh7.s1(i);
                qh7.g5(E12, Q);
                return;
            }
            ay0 ay0Var = new ay0(launchActivity, Q.getResourceProvider());
            ay0Var.C0 = false;
            ay0Var.B(z);
            ay0Var.m0 = launchActivity;
            ay0Var.x(Q, b);
            ay0Var.show();
        }
    }

    public static void K() {
        a54 a54Var;
        ArrayList<dh0> arrayList;
        org.telegram.ui.ActionBar.e S = S();
        if (S != null) {
            if (S.getParentLayout() instanceof ActionBarLayout) {
                a54Var = ((ActionBarLayout) S.getParentLayout()).v();
            } else {
                a54Var = null;
            }
            if (a54Var != null && (arrayList = a54Var.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    a54Var.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<dh0> arrayList2 = S.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    S.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = ay0.b1.iterator();
            while (it.hasNext()) {
                arrayList3.add((ay0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((ay0) obj).m(true);
            }
        }
    }

    public static org.telegram.ui.ActionBar.e M() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.b0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.T) != null) {
            return actionBarLayout.r();
        }
        LaunchActivity launchActivity = H1;
        if (launchActivity != null && !launchActivity.Q.isEmpty()) {
            return ((ActionBarLayout) ((fp5) f10.g(1, H1.Q))).r();
        }
        LaunchActivity launchActivity2 = H1;
        if (launchActivity2 != null && launchActivity2.N() != null) {
            return ((ActionBarLayout) H1.N()).r();
        }
        return null;
    }

    public static org.telegram.ui.ActionBar.e Q() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.b0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.T) != null) {
            return actionBarLayout.getLastFragment();
        }
        LaunchActivity launchActivity = H1;
        if (launchActivity != null && !launchActivity.Q.isEmpty()) {
            return ((fp5) f10.g(1, H1.Q)).getLastFragment();
        }
        LaunchActivity launchActivity2 = H1;
        if (launchActivity2 != null && launchActivity2.N() != null) {
            return H1.N().getLastFragment();
        }
        return null;
    }

    public static org.telegram.ui.ActionBar.e S() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.b0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.T) != null) {
            return actionBarLayout.getSafeLastFragment();
        }
        LaunchActivity launchActivity = H1;
        if (launchActivity != null && !launchActivity.Q.isEmpty()) {
            return ((fp5) f10.g(1, H1.Q)).getSafeLastFragment();
        }
        LaunchActivity launchActivity2 = H1;
        if (launchActivity2 != null && launchActivity2.N() != null) {
            return H1.N().getSafeLastFragment();
        }
        return null;
    }

    public static String T(int i, String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        if (str2 == null) {
            return fg6.M0(i, str);
        }
        return str2;
    }

    public static int U(Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        int parseInt;
        int parseInt2;
        int parseInt3;
        if (uri.getPathSegments().contains("video")) {
            str = uri.getQuery();
        } else if (uri.getQueryParameter("t") != null) {
            str = uri.getQueryParameter("t");
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            Pattern pattern = I1;
            if (pattern == null) {
                pattern = Pattern.compile("^\\??(?:(\\d+)[dD])?(?:(\\d+)h)?(?:(\\d+)[mM])?(?:(\\d+)[sS])?$");
                I1 = pattern;
            }
            try {
                Matcher matcher = pattern.matcher(str);
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    String group2 = matcher.group(2);
                    String group3 = matcher.group(3);
                    String group4 = matcher.group(4);
                    int i = 0;
                    if (TextUtils.isEmpty(group)) {
                        parseInt = 0;
                    } else {
                        parseInt = Integer.parseInt(group);
                    }
                    if (TextUtils.isEmpty(group2)) {
                        parseInt2 = 0;
                    } else {
                        parseInt2 = Integer.parseInt(group2);
                    }
                    if (TextUtils.isEmpty(group3)) {
                        parseInt3 = 0;
                    } else {
                        parseInt3 = Integer.parseInt(group3);
                    }
                    if (!TextUtils.isEmpty(group4)) {
                        i = Integer.parseInt(group4);
                    }
                    return (parseInt * 86400) + (parseInt2 * 3600) + (parseInt3 * 60) + i;
                }
            } catch (Throwable unused) {
            }
            try {
                return Integer.parseInt(str);
            } catch (Throwable unused2) {
                if (str.contains(":")) {
                    String[] split = str.split(":");
                    String str5 = "0";
                    if (split.length - 1 < 0) {
                        str2 = "0";
                    } else {
                        str2 = split[split.length - 1];
                    }
                    if (split.length - 2 < 0) {
                        str3 = "0";
                    } else {
                        str3 = split[split.length - 2];
                    }
                    if (split.length - 3 < 0) {
                        str4 = "0";
                    } else {
                        str4 = split[split.length - 3];
                    }
                    if (split.length - 4 >= 0) {
                        str5 = split[split.length - 4];
                    }
                    try {
                        int parseInt4 = Integer.parseInt(str2);
                        int parseInt5 = Integer.parseInt(str3);
                        return (Integer.parseInt(str5) * 86400) + (Integer.parseInt(str4) * 3600) + (parseInt5 * 60) + parseInt4;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return -1;
                    }
                }
                return -1;
            }
        }
        return -1;
    }

    public static void Y(View view) {
        if (view.getLayerType() != 0) {
            view.invalidate();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Y(viewGroup.getChildAt(i));
            }
        }
    }

    public static void a0(float f, float f2, float f3) {
        View decorView;
        bnb bnbVar;
        LaunchActivity launchActivity = H1;
        if (launchActivity != null && (decorView = launchActivity.getWindow().getDecorView()) != null) {
            if (Build.VERSION.SDK_INT >= 33 && ((bnbVar = launchActivity.A1) == null || ((View) bnbVar.a) != decorView)) {
                launchActivity.A1 = new bnb(decorView);
            }
            bnb bnbVar2 = launchActivity.A1;
            if (bnbVar2 != null) {
                View view = (View) bnbVar2.a;
                ArrayList arrayList = bnbVar2.b;
                if (arrayList.size() < 7) {
                    float max = (Math.max(Math.max(s1f.a(0.0f, 0.0f, f, f2), s1f.a(view.getWidth(), 0.0f, f, f2)), Math.max(s1f.a(0.0f, view.getHeight(), f, f2), s1f.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (ul.p * 1200.0f);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                    anb anbVar = new anb(f, f2, f3);
                    ofFloat.addUpdateListener(new scb(bnbVar2, anbVar, (byte) 1));
                    ofFloat.addListener(new li8(bnbVar2, anbVar, (byte) 20));
                    ofFloat.setInterpolator(n63.g);
                    ofFloat.setDuration(max * 1000.0f);
                    arrayList.add(anbVar);
                    bnbVar2.i();
                    ofFloat.start();
                }
            }
        }
    }

    public static q66 c0() {
        LaunchActivity launchActivity = H1;
        if (launchActivity != null) {
            return new q66(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        pi0 pi0Var;
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = j21.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        si0 e = si0.e();
        String str = e.a;
        if (str != null && (i = e.b) != 0) {
            pi0Var = new pi0(str, i, e.c);
        } else {
            pi0Var = null;
        }
        boolean z3 = this.o1;
        this.o1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        we7 we7Var = new we7(this, z3, pi0Var, (byte) 27);
        ((ApplicationLoaderImpl) aVar).getClass();
        si0.e().a(we7Var, z);
    }

    public final void A0(android.net.Uri r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.A0(android.net.Uri):void");
    }

    public final void B() {
        if (this.P == uic.t0 && this.m1 != null) {
            return;
        }
        zfa zfaVar = this.m1;
        if (zfaVar != null) {
            zfaVar.a();
            this.m1 = null;
        }
        int i = uic.t0;
        this.P = i;
        zfa zfaVar2 = new zfa(yt7.f(i), this);
        zfaVar2.b(yt7.q3);
        zfaVar2.b(yt7.J2);
        zfaVar2.b(yt7.l0);
        zfaVar2.b(yt7.b5);
        zfaVar2.b(yt7.V1);
        zfaVar2.b(yt7.O0);
        zfaVar2.b(yt7.T0);
        zfaVar2.b(yt7.e1);
        zfaVar2.b(yt7.P);
        zfaVar2.b(yt7.P0);
        zfaVar2.b(yt7.a2);
        zfaVar2.b(yt7.b2);
        zfaVar2.b(yt7.x1);
        zfaVar2.b(yt7.x2);
        zfaVar2.b(yt7.z1);
        zfaVar2.b(yt7.n5);
        zfaVar2.b(yt7.k5);
        zfaVar2.b(yt7.w5);
        zfaVar2.b(yt7.V5);
        this.m1 = zfaVar2;
    }

    public final void B0(final int r66, final java.lang.String r67, final java.lang.String r68, final java.lang.String r69, final java.lang.String r70, final java.lang.String r71, final java.lang.String r72, final java.lang.String r73, final java.lang.String r74, final java.lang.String r75, final java.lang.String r76, final java.lang.String r77, final java.lang.String r78, final boolean r79, final java.lang.Integer r80, final java.lang.Long r81, final java.lang.Long r82, final java.lang.Integer r83, final java.lang.String r84, final java.util.HashMap r85, final java.lang.String r86, final java.lang.String r87, final java.lang.String r88, final java.lang.String r89, final org.telegram.tgnet.TLRPC.TL_wallPaper r90, final java.lang.String r91, final java.lang.String r92, final java.lang.String r93, final java.lang.String r94, final boolean r95, final java.lang.String r96, final int r97, final int r98, final java.lang.String r99, final java.lang.String r100, final java.lang.String r101, final java.lang.String r102, final java.lang.String r103, final defpackage.p11 r104, final boolean r105, final int r106, final boolean r107, final int r108, final int r109, final java.lang.String r110, final java.lang.String r111, final boolean r112, final java.lang.String r113, final boolean r114, final boolean r115, final boolean r116, final boolean r117, final boolean r118, final java.lang.String r119, final java.lang.Integer r120, final boolean r121, final byte[] r122) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.B0(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.String, java.util.HashMap, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$TL_wallPaper, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, p11, boolean, int, boolean, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.String, java.lang.Integer, boolean, byte[]):void");
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            ru4 ru4Var = this.i1;
            if (ru4Var == null && fma.o) {
                ru4Var = ru4.a(this, this.v0);
                this.i1 = ru4Var;
            }
            if (ru4Var != null && !fma.o) {
                ru4Var.b();
                this.i1 = null;
            }
        }
    }

    public final void D(int i) {
        K1 = this;
        Set set = w70.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - fma.G) >= 86400) {
            fma.G = currentTimeMillis;
            Utilities.f.b(new ne(currentTimeMillis, df4.k(4), (byte) 5));
        }
        if (j21.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - fma.H) >= 3600) {
                fma.H = currentTimeMillis2;
                Utilities.f.b(new jx0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT >= 26 && i == 0) || this.w1) {
            return;
        }
        Utilities.e.c(new nx1(this, i, (byte) 2), 2000L);
    }

    public final void D0(int i) {
        this.y0.setInternalNavigationBarColor(i);
        cz0 O = O();
        if (O != null) {
            O.setNavigationBarColor(i);
        }
    }

    public final void E0() {
        ViewGroup view;
        int i;
        int indexOfChild = this.y0.indexOfChild(this.s0);
        kt3 kt3Var = this.y0;
        if (indexOfChild != -1) {
            view = this.s0;
        } else {
            view = this.p0.getView();
        }
        int indexOfChild2 = kt3Var.indexOfChild(view);
        if (indexOfChild2 != -1) {
            this.y0.removeViewAt(indexOfChild2);
        }
        if (ul.Q1()) {
            getWindow().setSoftInputMode(16);
            o66 o66Var = new o66(this, this);
            this.s0 = o66Var;
            kt3 kt3Var2 = this.y0;
            if (indexOfChild2 != -1) {
                kt3Var2.addView(o66Var, indexOfChild2, n0f.c(-1.0f, -1));
            } else {
                kt3Var2.addView(o66Var, n0f.c(-1.0f, -1));
            }
            ca1 ca1Var = new ca1(this, null);
            this.u0 = ca1Var;
            ca1Var.setOccupyStatusBar(false);
            this.u0.P(svb.r0());
            this.s0.addView(this.u0, n0f.w(-1, -1));
            ViewGroup viewGroup = (ViewGroup) this.p0.getView().getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.p0.getView());
            }
            this.s0.addView(this.p0.getView());
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.r0 = actionBarLayout;
            actionBarLayout.U0 = true;
            actionBarLayout.setFragmentStack(this.g0);
            this.r0.setDelegate(this);
            this.s0.addView(this.r0.getView());
            FrameLayout frameLayout = new FrameLayout(this);
            this.t0 = frameLayout;
            ArrayList arrayList = this.f0;
            int i2 = 8;
            if (arrayList.isEmpty()) {
                i = 8;
            } else {
                i = 0;
            }
            frameLayout.setVisibility(i);
            this.t0.setBackgroundColor(1056964608);
            this.s0.addView(this.t0);
            this.t0.setOnTouchListener(new c7(this, (byte) 9));
            this.t0.setOnClickListener(new b20((byte) 9));
            ActionBarLayout actionBarLayout2 = new ActionBarLayout(this, false);
            this.q0 = actionBarLayout2;
            actionBarLayout2.T0 = true;
            actionBarLayout2.setRemoveActionBarExtraHeight(true);
            this.q0.setBackgroundView(this.t0);
            this.q0.setUseAlphaAnimations(true);
            this.q0.setFragmentStack(arrayList);
            this.q0.setDelegate(this);
            this.q0.setDrawerLayoutContainer(this.y0);
            ViewGroup view2 = this.q0.getView();
            if (!arrayList.isEmpty()) {
                i2 = 0;
            }
            view2.setVisibility(i2);
            this.s0.addView(view2);
        } else {
            ViewGroup viewGroup2 = (ViewGroup) this.p0.getView().getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.p0.getView());
            }
            this.p0.setFragmentStack(this.e0);
            kt3 kt3Var3 = this.y0;
            ActionBarLayout actionBarLayout3 = this.p0;
            if (indexOfChild2 != -1) {
                kt3Var3.addView(actionBarLayout3.getView(), indexOfChild2, new ViewGroup.LayoutParams(-1, -1));
            } else {
                kt3Var3.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        mue.a(this, fma.s1, false);
    }

    @Override
    public final boolean F() {
        ArrayList arrayList = this.V;
        if ((arrayList != null && arrayList.size() == 1) || this.S != null) {
            return true;
        }
        return false;
    }

    public final wd F0(AlertDialog$Builder alertDialog$Builder) {
        try {
            wd o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new vf(this, o, (byte) 10));
            this.D0.add(o);
            return o;
        } catch (Exception e) {
            if4.g(e, true);
            return null;
        }
    }

    public final void G() {
        int i;
        boolean z;
        if (ul.Q1() && this.r0 != null) {
            Boolean bool = ul.L;
            int i2 = 0;
            if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                if (org.telegram.messenger.a.b != null && org.telegram.messenger.a.b.getResources().getBoolean(2131034114)) {
                    z = true;
                } else {
                    z = false;
                }
                if (booleanValue != z) {
                    return;
                }
            }
            if (!ul.E && (!ul.P1() || getResources().getConfiguration().orientation == 2)) {
                this.N0 = false;
                List<org.telegram.ui.ActionBar.e> fragmentStack = this.p0.getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    while (1 < fragmentStack.size()) {
                        org.telegram.ui.ActionBar.e eVar = fragmentStack.get(1);
                        if (eVar instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar;
                            gw1Var.m5 = true;
                            gw1Var.n5 = true;
                        }
                        eVar.onPause();
                        eVar.onFragmentDestroy();
                        eVar.setParentLayout(null);
                        fragmentStack.remove(eVar);
                        this.r0.b(-1, eVar);
                    }
                    x58 x58Var = this.z0;
                    if (x58Var == null || x58Var.b.getVisibility() != 0) {
                        this.p0.W(true, true);
                        this.r0.W(true, true);
                    }
                }
                ViewGroup view = this.r0.getView();
                if (this.r0.getFragmentStack().isEmpty()) {
                    i = 8;
                } else {
                    i = 0;
                }
                view.setVisibility(i);
                ca1 ca1Var = this.u0;
                if (!this.r0.getFragmentStack().isEmpty()) {
                    i2 = 8;
                }
                ca1Var.setVisibility(i2);
                return;
            }
            this.N0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = this.r0.getFragmentStack();
            if (!fragmentStack2.isEmpty()) {
                while (fragmentStack2.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar2 = fragmentStack2.get(0);
                    if (eVar2 instanceof gw1) {
                        gw1 gw1Var2 = (gw1) eVar2;
                        gw1Var2.m5 = true;
                        gw1Var2.n5 = true;
                    }
                    eVar2.onPause();
                    eVar2.onFragmentDestroy();
                    eVar2.setParentLayout(null);
                    fragmentStack2.remove(eVar2);
                    this.p0.b(-1, eVar2);
                }
                x58 x58Var2 = this.z0;
                if (x58Var2 == null || x58Var2.b.getVisibility() != 0) {
                    this.p0.W(true, true);
                }
            }
            this.r0.getView().setVisibility(8);
            ca1 ca1Var2 = this.u0;
            if (!this.p0.getFragmentStack().isEmpty()) {
                i2 = 8;
            }
            ca1Var2.setVisibility(i2);
        }
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        org.telegram.ui.ActionBar.e eVar;
        int x0;
        ew1 ew1Var;
        boolean z4;
        ArrayList arrayList = this.e0;
        boolean z5 = true;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) f10.g(1, arrayList);
        } else {
            eVar = null;
        }
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            if (arrayList.size() > 1) {
                eVar = (org.telegram.ui.ActionBar.e) f10.g(2, arrayList);
            } else {
                eVar = null;
            }
        }
        if (eVar != null) {
            eVar.hasForceLightStatusBar();
        }
        if (z2) {
            if (eVar != null) {
                z4 = eVar.isLightStatusBar();
                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                    ActionBarLayout actionBarLayout = (ActionBarLayout) eVar.getParentLayout();
                    if (actionBarLayout.v() != null && actionBarLayout.v().getLastSheet() != null) {
                        dh0 lastSheet = actionBarLayout.v().getLastSheet();
                        if (lastSheet.t()) {
                            z4 = lastSheet.f();
                        }
                    } else {
                        ArrayList<dh0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            dh0 dh0Var = (dh0) f10.g(1, eVar.sheetsStack);
                            if (dh0Var.t()) {
                                z4 = dh0Var.f();
                            }
                        }
                    }
                }
            } else {
                z4 = qo2.h(svb.x0(null, svb.s8, true)) > 0.699999988079071d;
            }
            ul.m3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            if (eVar != null && z) {
                x0 = eVar.getNavigationBarColor();
            } else {
                x0 = svb.x0(null, svb.a7, true);
            }
            if (eVar instanceof gw1) {
                gw1 gw1Var = (gw1) eVar;
                if (!gw1Var.Cc || (gw1Var.w.s != 1 && ((ew1Var = gw1Var.Da) == null || !ew1Var.q))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (O() != null && O().I > 0) {
                c = 0;
            }
            if (this.p0.v() != null) {
                a54 v = this.p0.v();
                if (v.sheetsStack != null) {
                    for (int i = 0; i < v.sheetsStack.size(); i++) {
                        dh0 dh0Var2 = v.sheetsStack.get(i);
                        if (dh0Var2.x()) {
                            x0 = dh0Var2.e(x0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = ay0.b1.iterator();
            while (it.hasNext()) {
                x0 = ((ay0) it.next()).e(x0);
                c = 0;
            }
            D0(x0);
            if ((c != 0 || ul.B(x0) < 0.721f) && c != 1) {
                z5 = false;
            }
            ul.j3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    public final void H0(xv4 xv4Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.f0;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) f10.g(1, arrayList);
        } else {
            ArrayList arrayList2 = this.g0;
            if (!arrayList2.isEmpty()) {
                eVar = (org.telegram.ui.ActionBar.e) f10.g(1, arrayList2);
            } else {
                ArrayList arrayList3 = this.e0;
                if (!arrayList3.isEmpty()) {
                    eVar = (org.telegram.ui.ActionBar.e) f10.g(1, arrayList3);
                } else {
                    eVar = null;
                }
            }
        }
        if (h41.a(eVar)) {
            xv4Var.a(h41.b0(eVar)).j();
        }
    }

    public final void I(boolean z) {
        qe2 qe2Var;
        long j;
        boolean z2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z3 = false;
        if (sharedInstance != null && (qe2Var = sharedInstance.groupCall) != null) {
            boolean z4 = this.m0;
            TLRPC.InputPeer groupCallPeer = sharedInstance.getGroupCallPeer();
            if (groupCallPeer != null) {
                j = groupCallPeer.user_id;
                if (j == 0) {
                    long j2 = groupCallPeer.chat_id;
                    if (j2 == 0) {
                        j2 = groupCallPeer.channel_id;
                    }
                    j = -j2;
                }
            } else {
                j = uic.h(this.P).n;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.d.f(j);
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && groupCallParticipant.raise_hand_rating != 0) {
                z3 = true;
            }
            this.m0 = z3;
            if (!z && z4 && !z3 && !z2 && td5.o5 == null) {
                M0(38);
                return;
            }
            return;
        }
        this.m0 = false;
    }

    public final void I0() {
        String str;
        String str2;
        byte b;
        cg6 cg6Var;
        if (uic.h(this.P).o()) {
            try {
                if (!this.H0 && !org.telegram.messenger.a.x) {
                    String string = qh7.e1().getString("language_showed2", "");
                    final String str3 = qh7.s1(this.P).v3;
                    if (string.equals(str3)) {
                        if (j21.a) {
                            if4.b("alert already showed for ".concat(string));
                            return;
                        }
                        return;
                    }
                    final cg6[] cg6VarArr = new cg6[2];
                    byte b2 = 0;
                    if (str3.contains("-")) {
                        str = str3.split("-")[0];
                    } else {
                        str = str3;
                    }
                    if ("in".equals(str)) {
                        str2 = "id";
                    } else if ("iw".equals(str)) {
                        str2 = "he";
                    } else if ("jw".equals(str)) {
                        str2 = "jv";
                    } else {
                        str2 = null;
                    }
                    int i = 0;
                    while (true) {
                        if (i < fg6.D0().J.size()) {
                            cg6 cg6Var2 = (cg6) fg6.D0().J.get(i);
                            b = b2;
                            if (cg6Var2.c.equals("en")) {
                                cg6VarArr[b] = cg6Var2;
                            }
                            if (cg6Var2.c.replace("_", "-").equals(str3) || cg6Var2.c.equals(str) || cg6Var2.c.equals(str2)) {
                                cg6VarArr[1] = cg6Var2;
                            }
                            if (cg6VarArr[b] != null && cg6VarArr[1] != null) {
                                break;
                            }
                            i++;
                            b2 = b;
                        } else {
                            b = b2;
                            break;
                        }
                    }
                    cg6 cg6Var3 = cg6VarArr[b];
                    if (cg6Var3 != null && (cg6Var = cg6VarArr[1]) != null && cg6Var3 != cg6Var) {
                        if (j21.a) {
                            if4.b("show lang alert for " + cg6VarArr[b].b() + " and " + cg6VarArr[1].b());
                        }
                        this.I0 = null;
                        this.J0 = null;
                        this.H0 = true;
                        TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                        tL_langpack_getStrings.lang_code = cg6VarArr[1].c();
                        tL_langpack_getStrings.keys.add("English");
                        tL_langpack_getStrings.keys.add("ChooseYourLanguage");
                        tL_langpack_getStrings.keys.add("ChooseYourLanguageOther");
                        tL_langpack_getStrings.keys.add("ChangeLanguageLater");
                        final byte b3 = b;
                        ConnectionsManager.getInstance(this.P).sendRequest(tL_langpack_getStrings, new RequestDelegate(this) {
                            public final LaunchActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                int i2 = 0;
                                switch (b3) {
                                    case 0:
                                        String str4 = LaunchActivity.C1;
                                        final HashMap hashMap = new HashMap();
                                        if (tLObject instanceof Vector) {
                                            Vector vector = (Vector) tLObject;
                                            while (i2 < vector.objects.size()) {
                                                TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(i2);
                                                hashMap.put(langPackString.key, langPackString.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity = this.b;
                                        final cg6[] cg6VarArr2 = cg6VarArr;
                                        final String str5 = str3;
                                        ul.e3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str6 = str5;
                                                cg6[] cg6VarArr3 = cg6VarArr2;
                                                HashMap hashMap2 = hashMap;
                                                LaunchActivity launchActivity2 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str7 = LaunchActivity.C1;
                                                        launchActivity2.I0 = hashMap2;
                                                        if (launchActivity2.J0 != null) {
                                                            launchActivity2.J0(cg6VarArr3[1], cg6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.C1;
                                                        launchActivity2.J0 = hashMap2;
                                                        if (launchActivity2.I0 != null) {
                                                            launchActivity2.J0(cg6VarArr3[1], cg6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        String str6 = LaunchActivity.C1;
                                        final HashMap hashMap2 = new HashMap();
                                        if (tLObject instanceof Vector) {
                                            Vector vector2 = (Vector) tLObject;
                                            while (i2 < vector2.objects.size()) {
                                                TLRPC.LangPackString langPackString2 = (TLRPC.LangPackString) vector2.objects.get(i2);
                                                hashMap2.put(langPackString2.key, langPackString2.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity2 = this.b;
                                        final cg6[] cg6VarArr3 = cg6VarArr;
                                        final String str7 = str3;
                                        ul.e3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                cg6[] cg6VarArr32 = cg6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.C1;
                                                        launchActivity22.I0 = hashMap22;
                                                        if (launchActivity22.J0 != null) {
                                                            launchActivity22.J0(cg6VarArr32[1], cg6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.C1;
                                                        launchActivity22.J0 = hashMap22;
                                                        if (launchActivity22.I0 != null) {
                                                            launchActivity22.J0(cg6VarArr32[1], cg6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        }, 8);
                        TLRPC.TL_langpack_getStrings tL_langpack_getStrings2 = new TLRPC.TL_langpack_getStrings();
                        tL_langpack_getStrings2.lang_code = cg6VarArr[b3].c();
                        tL_langpack_getStrings2.keys.add("English");
                        tL_langpack_getStrings2.keys.add("ChooseYourLanguage");
                        tL_langpack_getStrings2.keys.add("ChooseYourLanguageOther");
                        tL_langpack_getStrings2.keys.add("ChangeLanguageLater");
                        ConnectionsManager.getInstance(this.P).sendRequest(tL_langpack_getStrings2, new RequestDelegate(this) {
                            public final LaunchActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                int i2 = 0;
                                switch (b3) {
                                    case 0:
                                        String str4 = LaunchActivity.C1;
                                        final HashMap hashMap = new HashMap();
                                        if (tLObject instanceof Vector) {
                                            Vector vector = (Vector) tLObject;
                                            while (i2 < vector.objects.size()) {
                                                TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(i2);
                                                hashMap.put(langPackString.key, langPackString.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity = this.b;
                                        final cg6[] cg6VarArr2 = cg6VarArr;
                                        final String str5 = str3;
                                        ul.e3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str5;
                                                cg6[] cg6VarArr32 = cg6VarArr2;
                                                HashMap hashMap22 = hashMap;
                                                LaunchActivity launchActivity22 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.C1;
                                                        launchActivity22.I0 = hashMap22;
                                                        if (launchActivity22.J0 != null) {
                                                            launchActivity22.J0(cg6VarArr32[1], cg6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.C1;
                                                        launchActivity22.J0 = hashMap22;
                                                        if (launchActivity22.I0 != null) {
                                                            launchActivity22.J0(cg6VarArr32[1], cg6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        String str6 = LaunchActivity.C1;
                                        final HashMap hashMap2 = new HashMap();
                                        if (tLObject instanceof Vector) {
                                            Vector vector2 = (Vector) tLObject;
                                            while (i2 < vector2.objects.size()) {
                                                TLRPC.LangPackString langPackString2 = (TLRPC.LangPackString) vector2.objects.get(i2);
                                                hashMap2.put(langPackString2.key, langPackString2.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity2 = this.b;
                                        final cg6[] cg6VarArr3 = cg6VarArr;
                                        final String str7 = str3;
                                        ul.e3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                cg6[] cg6VarArr32 = cg6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.C1;
                                                        launchActivity22.I0 = hashMap22;
                                                        if (launchActivity22.J0 != null) {
                                                            launchActivity22.J0(cg6VarArr32[1], cg6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.C1;
                                                        launchActivity22.J0 = hashMap22;
                                                        if (launchActivity22.I0 != null) {
                                                            launchActivity22.J0(cg6VarArr32[1], cg6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        }, 8);
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public final void J() {
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((org.telegram.ui.ActionBar.e) obj).onFragmentDestroy();
        }
        arrayList.clear();
        if (ul.Q1()) {
            ArrayList arrayList2 = this.f0;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                ((org.telegram.ui.ActionBar.e) obj2).onFragmentDestroy();
            }
            arrayList2.clear();
            ArrayList arrayList3 = this.g0;
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                ((org.telegram.ui.ActionBar.e) obj3).onFragmentDestroy();
            }
            arrayList3.clear();
        }
    }

    public final void J0(defpackage.cg6 r18, defpackage.cg6 r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.J0(cg6, cg6, java.lang.String):void");
    }

    public final void K0(boolean z, boolean z2, int i, int i2, hf3 hf3Var) {
        if (this.y0 != null && !isFinishing()) {
            if (this.z0 == null) {
                this.z0 = new x58(this);
            }
            fma.w = true;
            int i3 = 0;
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                PhotoViewer.r0().B(false, true);
            } else if (o.F() && o.u().W) {
                o.u().l(false, true);
            }
            kjb.w();
            k97 k97Var = MediaController.z().v0;
            if (k97Var != null && k97Var.h4()) {
                MediaController.z().m(true, true, false, false);
            }
            this.z0.show();
            w58 w58Var = this.z0.b;
            ArrayList arrayList = this.A0;
            arrayList.isEmpty();
            w58Var.m(z2, i, i2, new uh5(this, hf3Var, (byte) 24));
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                v58 v58Var = (v58) arrayList.get(i4);
                if (z) {
                    arrayList.size();
                }
                v58Var.m(z2, i, i2, null);
            }
            fma.B = true;
            de deVar = new de(this, (byte) 4);
            this.z0.b.setDelegate(deVar);
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((v58) obj).setDelegate(deVar);
            }
            try {
                xv7.n(uic.t0).Y();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public final java.util.ArrayList L(java.lang.String r18, java.lang.String r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.L(java.lang.String, java.lang.String):java.util.ArrayList");
    }

    public final void L0(int i, TLRPC.TL_help_termsOfService tL_help_termsOfService) {
        float f;
        if (this.B0 == null) {
            final ?? frameLayout = new FrameLayout(this);
            qwb.h(svb.d6, null, frameLayout);
            int i2 = ul.m;
            if (i2 > 0) {
                View view = new View(this);
                view.setBackgroundColor(-16777216);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, i2));
            }
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(2131231651);
            linearLayout.addView(imageView, n0f.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i3 = svb.G6;
            xg4.w(textView, i3, null, 1, 17.0f);
            textView.setText(fg6.M0(2131746459, null));
            linearLayout.addView(textView, n0f.t(-2, -2, 3, 0, 20, 0, 0));
            TextView textView2 = new TextView(this);
            frameLayout.a = textView2;
            qwb.X(textView2, i3, null);
            qwb.G(textView2, svb.J6, null);
            textView2.setTextSize(1, 15.0f);
            textView2.setMovementMethod(new ql((byte) 0));
            textView2.setGravity(51);
            textView2.setLineSpacing(ul.M(2.0f), 1.0f);
            linearLayout.addView(textView2, n0f.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            f = 4.0f;
            scrollView.setPadding(ul.M(24.0f), i2, ul.M(24.0f), ul.M(75.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            frameLayout.addView(scrollView, n0f.o(-1, -2));
            TextView textView3 = new TextView(this);
            textView3.setText(fg6.M0(2131751562, null).toUpperCase());
            textView3.setGravity(17);
            textView3.setTypeface(ul.o());
            int i4 = svb.y6;
            qwb.X(textView3, i4, null);
            textView3.setTextSize(1, 14.0f);
            kg0 I0 = svb.I0(ul.M(3.0f), svb.x0(null, i4, false));
            mwb g = qwb.g(i4, 25);
            textView3.setBackground(I0);
            qwb.j(textView3, I0, null, g, null);
            textView3.setPadding(ul.M(20.0f), ul.M(10.0f), ul.M(20.0f), ul.M(10.0f));
            frameLayout.addView(textView3, n0f.d(-2, -2.0f, 83, 16.0f, 0.0f, 16.0f, 16.0f));
            textView3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    gsb gsbVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view2.getContext());
                            String M0 = fg6.M0(2131743793, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            alertDialog$Builder.j(fg6.M0(2131751560, null), new esb(gsbVar, (byte) 1));
                            alertDialog$Builder.g(fg6.M0(2131753741, null), null);
                            wdVar.U = fg6.M0(2131743572, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (gsbVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view2.getContext());
                                String M02 = fg6.M0(2131743575, null);
                                wd wdVar2 = alertDialog$Builder2.a;
                                wdVar2.S = M02;
                                alertDialog$Builder2.j(fg6.M0(2131754291, null), new esb(gsbVar, (byte) 0));
                                alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                                wdVar2.U = fg6.a0("TosAgeText", null, 2131743576, fg6.G(gsbVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            gsbVar.a();
                            return;
                    }
                }
            });
            TextView textView4 = new TextView(this);
            textView4.setText(fg6.M0(2131754712, null));
            textView4.setGravity(17);
            textView4.setTypeface(ul.o());
            textView4.setTextColor(-1);
            textView4.setTextSize(1, 14.0f);
            int M = ul.M(4.0f);
            textView4.setBackgroundDrawable(svb.i0(M, M, M, M, -11491093, -12346402, -12346402));
            textView4.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
            frameLayout.addView(textView4, n0f.d(-2, 42.0f, 85, 16.0f, 0.0f, 16.0f, 16.0f));
            textView4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    gsb gsbVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view2.getContext());
                            String M0 = fg6.M0(2131743793, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            alertDialog$Builder.j(fg6.M0(2131751560, null), new esb(gsbVar, (byte) 1));
                            alertDialog$Builder.g(fg6.M0(2131753741, null), null);
                            wdVar.U = fg6.M0(2131743572, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (gsbVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view2.getContext());
                                String M02 = fg6.M0(2131743575, null);
                                wd wdVar2 = alertDialog$Builder2.a;
                                wdVar2.S = M02;
                                alertDialog$Builder2.j(fg6.M0(2131754291, null), new esb(gsbVar, (byte) 0));
                                alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                                wdVar2.U = fg6.a0("TosAgeText", null, 2131743576, fg6.G(gsbVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            gsbVar.a();
                            return;
                    }
                }
            });
            View view2 = new View(this);
            qwb.h(svb.d7, null, view2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.bottomMargin = ul.M(75.0f);
            layoutParams.gravity = 80;
            frameLayout.addView(view2, layoutParams);
            this.B0 = frameLayout;
            frameLayout.setAlpha(0.0f);
            this.y0.addView(this.B0, n0f.c(-1.0f, -1));
            this.B0.setDelegate(new d66(this));
        } else {
            f = 4.0f;
        }
        TLRPC.TL_help_termsOfService tL_help_termsOfService2 = uic.h(i).a0;
        if (tL_help_termsOfService2 != tL_help_termsOfService && (tL_help_termsOfService2 == null || !tL_help_termsOfService2.id.data.equals(tL_help_termsOfService.id.data))) {
            uic.h(i).a0 = tL_help_termsOfService;
            uic.h(i).u(false);
        }
        gsb gsbVar = this.B0;
        if (gsbVar.getVisibility() != 0) {
            gsbVar.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_termsOfService.text);
        k97.b(spannableStringBuilder, tL_help_termsOfService.entities, false, false, false, false, 0);
        int M2 = ul.M(10.0f);
        int M3 = ul.M(f);
        int length = spannableStringBuilder.length() - 2;
        for (int i5 = 0; i5 < length; i5++) {
            if (spannableStringBuilder.charAt(i5) == '\n') {
                int i6 = i5 + 1;
                if (spannableStringBuilder.charAt(i6) == '-') {
                    int i7 = i5 + 2;
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        l21 l21Var = new l21(M2, M3);
                        spannableStringBuilder.replace(i6, i5 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(l21Var, i6, i7, 33);
                    }
                }
            }
        }
        gsbVar.a.setText(spannableStringBuilder);
        gsbVar.c = tL_help_termsOfService;
        gsbVar.d = i;
        this.B0.animate().alpha(1.0f).setDuration(150L).setInterpolator(ul.F).setListener(null).start();
    }

    public final void M0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !this.e0.isEmpty() && sharedInstance.groupCall != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            org.telegram.ui.ActionBar.e eVar = this.p0.getFragmentStack().get(this.p0.getFragmentStack().size() - 1);
            if (eVar instanceof wn6) {
                eVar = ((wn6) eVar).c0();
            }
            UndoView undoView = null;
            if (eVar instanceof gw1) {
                gw1 gw1Var = (gw1) eVar;
                if (chat != null && gw1Var.a() == (-chat.id)) {
                    chat = null;
                }
                gw1Var.i6();
                undoView = gw1Var.N3;
            } else if (eVar instanceof xl3) {
                undoView = ((xl3) eVar).v3();
            } else if (eVar instanceof ProfileActivity) {
                undoView = ((ProfileActivity) eVar).M;
            }
            if (undoView != null) {
                undoView.m(0L, chat, i);
            }
            if (i == 38 && VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().playAllowTalkSound();
            }
        }
    }

    public final fp5 N() {
        ActionBarLayout actionBarLayout = this.p0;
        ArrayList arrayList = this.Q;
        if (!arrayList.isEmpty()) {
            return (fp5) f10.g(1, arrayList);
        }
        return actionBarLayout;
    }

    public final void N0(int i) {
        O0(i, new ka5((byte) 17));
    }

    public final cz0 O() {
        ActionBarLayout actionBarLayout = this.r0;
        if (actionBarLayout != null && actionBarLayout.getBottomSheetTabs() != null) {
            return this.r0.getBottomSheetTabs();
        }
        ActionBarLayout actionBarLayout2 = this.p0;
        if (actionBarLayout2 != null && actionBarLayout2.getBottomSheetTabs() != null) {
            return this.p0.getBottomSheetTabs();
        }
        return null;
    }

    public final void O0(int i, ly4 ly4Var) {
        if (i != uic.t0 && uic.q(i)) {
            this.l1 = true;
            ConnectionsManager.getInstance(this.P).setAppPaused(true, false);
            uic.t0 = i;
            uic.h(0).u(false);
            B();
            yt7.e().k(yt7.h4, Integer.valueOf(i));
            if (ul.Q1()) {
                this.q0.Z();
                this.r0.Z();
                if (!this.N0) {
                    if (this.r0.getFragmentStack().isEmpty()) {
                        this.u0.setVisibility(0);
                    }
                    this.r0.getView().setVisibility(8);
                }
                this.q0.getView().setVisibility(8);
            }
            this.p0.Z();
            this.p0.b(-3, (wn6) ly4Var.l(null));
            this.p0.W(true, true);
            if (ul.Q1()) {
                this.q0.W(true, true);
                this.r0.W(true, true);
            }
            if (!org.telegram.messenger.a.x) {
                ConnectionsManager.getInstance(this.P).setAppPaused(false, false);
            }
            if (uic.h(i).a0 != null) {
                L0(i, uic.h(i).a0);
            }
            P0();
            this.l1 = false;
        }
    }

    public final org.telegram.ui.ActionBar.e P() {
        if (im6.x1(this.P, false).getInt("currentViewNum", 0) != 0) {
            return new im6();
        }
        return new hw5();
    }

    public final void P0() {
        int i;
        String str;
        if (this.p0 != null) {
            int connectionState = ConnectionsManager.getInstance(this.P).getConnectionState();
            this.d0 = connectionState;
            e46 e46Var = null;
            if (connectionState == 2) {
                str = "WaitingForNetwork";
                i = 2131742806;
            } else if (connectionState == 5) {
                str = "Updating";
                i = 2131743407;
            } else if (connectionState == 4) {
                str = "ConnectingToProxyWithDots";
                i = 2131751763;
            } else if (connectionState == 1) {
                str = "Connecting";
                i = 2131751767;
            } else {
                i = 0;
                str = null;
            }
            if (connectionState == 1 || connectionState == 4) {
                e46Var = new e46(this, (byte) 7);
            }
            ActionBarLayout actionBarLayout = this.p0;
            actionBarLayout.N0 = str;
            actionBarLayout.O0 = i;
            actionBarLayout.P0 = e46Var;
            for (int i2 = 0; i2 < actionBarLayout.V0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.V0.get(i2)).setTitleOverlayText(actionBarLayout.N0, actionBarLayout.O0, e46Var);
            }
        }
    }

    public final int R() {
        return this.e0.size();
    }

    public final boolean V(android.content.Intent r129, boolean r130, boolean r131, boolean r132, defpackage.p11 r133, boolean r134, boolean r135) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.V(android.content.Intent, boolean, boolean, boolean, p11, boolean, boolean):boolean");
    }

    public final void W() {
        ActionMode actionMode = this.l0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void X(int i, TLRPC.User user, String str, p11 p11Var) {
        qh7 s1 = qh7.s1(i);
        TLRPC.TL_contacts_importNoPaidMessagesToken tL_contacts_importNoPaidMessagesToken = new TLRPC.TL_contacts_importNoPaidMessagesToken();
        tL_contacts_importNoPaidMessagesToken.user_id = s1.q1(user);
        tL_contacts_importNoPaidMessagesToken.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_contacts_importNoPaidMessagesToken, new sc((byte) 0), new n85(this, p11Var, s1, i, user));
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.Z():void");
    }

    @Override
    public final void a(float f) {
        if (o.F() && o.u().W) {
            o u = o.u();
            u.Q();
            o.e0(u);
            if (u.g0 != null) {
                u.v0[0].b.m1();
                u.v0[1].b.m1();
                u.g0.invalidate();
                u.r0.invalidate();
                if (f == 1.0f) {
                    u.v0[0].c.f();
                    u.v0[1].c.f();
                }
            }
        }
        if (PhotoViewer.C0()) {
            PhotoViewer.r0().G2();
        }
    }

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (ul.Q1() && actionBarLayout == this.q0) {
            this.r0.W(z, z);
            this.p0.W(z, z);
        }
    }

    public final void b0() {
        fp5[] fp5VarArr = {this.p0, this.q0, this.r0};
        for (int i = 0; i < 3; i++) {
            fp5 fp5Var = fp5VarArr[i];
            if (fp5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) fp5Var).C();
            }
        }
    }

    public final boolean d0(boolean z) {
        boolean z2;
        oo4 oo4Var = mue.a;
        if (oo4Var != null) {
            if (oo4Var.s) {
                if (z) {
                    oo4Var.c(false);
                }
            }
            return false;
        }
        x58 x58Var = this.z0;
        if (x58Var != null && x58Var.b.getVisibility() == 0) {
            if (z) {
                finish();
                return false;
            }
        } else {
            kz0 kz0Var = this.x0;
            if (kz0Var != null && (z2 = kz0Var.V)) {
                if (z && z2) {
                    kz0Var.a(false);
                    return false;
                }
            } else {
                wd wdVar = r3a.I;
                if (wdVar != null) {
                    if (z) {
                        wdVar.dismiss();
                        r3a.I = null;
                        return false;
                    }
                } else if (ty2.g0 != null && ty2.e().E) {
                    if (z) {
                        ty2.e().c();
                        return false;
                    }
                } else if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    if (z) {
                        SecretMediaViewer.d().c(true, false);
                        return false;
                    }
                } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                    if (z) {
                        PhotoViewer.r0().B(true, false);
                        return false;
                    }
                } else if (!o.F() || !o.u().W) {
                    return true;
                } else {
                    if (z) {
                        o.u().l(true, false);
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int r24, int r25, java.lang.Object... r26) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final void e0() {
        HashSet hashSet;
        lw3 lw3Var = this.Z0;
        if (lw3Var != null) {
            ul.r(lw3Var);
            this.Z0 = null;
        }
        if (!this.R) {
            this.R = true;
            zfa zfaVar = this.m1;
            if (zfaVar != null) {
                zfaVar.a();
                this.m1 = null;
            }
            zfa zfaVar2 = this.n1;
            if (zfaVar2 != null) {
                zfaVar2.a();
                this.n1 = null;
            }
            v56 v56Var = this.p1;
            if (v56Var != null && (hashSet = wc6.n) != null) {
                hashSet.remove(v56Var);
            }
        }
    }

    public final void f0(Intent intent, p11 p11Var) {
        super.onNewIntent(intent);
        Z();
        G();
        V(intent, true, false, false, p11Var, true, false);
    }

    public final void g0() {
        if (this.Z0 != null) {
            if (j21.a) {
                if4.b("cancel lockRunnable onPasscodePause");
            }
            ul.r(this.Z0);
            this.Z0 = null;
        }
        if (fma.r.length() != 0) {
            fma.A = (int) (SystemClock.elapsedRealtime() / 1000);
            lw3 lw3Var = new lw3(this, (byte) 21);
            this.Z0 = lw3Var;
            if (fma.w) {
                ul.f3(lw3Var, 1000L);
                if (j21.a) {
                    if4.b("schedule app lock in 1000");
                }
            } else if (fma.x != 0) {
                if (j21.a) {
                    if4.b("schedule app lock in " + ((fma.x * 1000) + 1000));
                }
                ul.f3(this.Z0, (fma.x * 1000) + 1000);
            }
        } else {
            fma.A = 0;
        }
        fma.x();
    }

    @Override
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        boolean z;
        if (ul.Q1()) {
            boolean z2 = eVar instanceof xl3;
            if (!z2 && !(eVar instanceof wn6)) {
                if ((eVar instanceof gw1) && !((gw1) eVar).W7()) {
                    if (!this.N0) {
                        ActionBarLayout actionBarLayout2 = this.r0;
                        if (actionBarLayout != actionBarLayout2) {
                            actionBarLayout2.getView().setVisibility(0);
                            this.u0.setVisibility(8);
                            this.r0.Z();
                            this.r0.b(-1, eVar);
                            if (!this.q0.getFragmentStack().isEmpty()) {
                                while (true) {
                                    int size = this.q0.getFragmentStack().size() - 1;
                                    ActionBarLayout actionBarLayout3 = this.q0;
                                    if (size > 0) {
                                        actionBarLayout3.c0(actionBarLayout3.getFragmentStack().get(0), false);
                                    } else {
                                        actionBarLayout3.j(true, false);
                                        return false;
                                    }
                                }
                            }
                            return false;
                        }
                    } else {
                        ActionBarLayout actionBarLayout4 = this.p0;
                        if (actionBarLayout != actionBarLayout4) {
                            actionBarLayout4.b(-1, eVar);
                            if (!this.q0.getFragmentStack().isEmpty()) {
                                while (true) {
                                    int size2 = this.q0.getFragmentStack().size() - 1;
                                    ActionBarLayout actionBarLayout5 = this.q0;
                                    if (size2 > 0) {
                                        actionBarLayout5.c0(actionBarLayout5.getFragmentStack().get(0), false);
                                    } else {
                                        actionBarLayout5.j(true, false);
                                        return false;
                                    }
                                }
                            }
                            return false;
                        }
                    }
                } else {
                    ActionBarLayout actionBarLayout6 = this.q0;
                    if (actionBarLayout != actionBarLayout6) {
                        actionBarLayout6.getView().setVisibility(0);
                        int i = 0;
                        while (true) {
                            if (i < 4) {
                                if (uic.h(i).o()) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if ((eVar instanceof im6) && i == -1) {
                            this.u0.setVisibility(0);
                            this.t0.setBackgroundColor(0);
                        } else {
                            this.t0.setBackgroundColor(2130706432);
                        }
                        this.q0.b(-1, eVar);
                        return false;
                    }
                }
            } else {
                if (actionBarLayout != this.p0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && z2 && !((xl3) eVar).J3()) {
                    z = false;
                }
                if (z) {
                    this.p0.Z();
                    this.p0.b(-1, eVar);
                    this.q0.Z();
                    this.q0.getView().setVisibility(8);
                    if (!this.N0 && this.r0.getFragmentStack().isEmpty()) {
                        this.u0.setVisibility(0);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void h0() {
        if (this.Z0 != null) {
            if (j21.a) {
                if4.b("cancel lockRunnable onPasscodeResume");
            }
            ul.r(this.Z0);
            this.Z0 = null;
        }
        if (ul.p2(true)) {
            K0(true, false, -1, -1, null);
        }
        if (fma.A != 0) {
            fma.A = 0;
            fma.x();
            if (j21.a) {
                if4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    public final void i0() {
        wd wdVar = this.V0;
        if (wdVar != null) {
            try {
                wdVar.dismiss();
            } finally {
                this.V0 = null;
            }
        }
        this.Q0 = null;
        this.R0 = null;
        this.S0 = null;
        this.P0 = null;
        this.T0 = null;
    }

    @Override
    public final boolean j() {
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(true, false);
            return true;
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().B(true, false);
            return true;
        } else if (!o.F() || !o.u().W) {
            return false;
        } else {
            o.u().l(true, false);
            return true;
        }
    }

    public final void j0(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.j0(boolean):void");
    }

    @Override
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (ul.Q1()) {
            if (actionBarLayout == this.p0 && actionBarLayout.getFragmentStack().size() <= 1 && !this.l1) {
                e0();
                finish();
                return false;
            } else if (actionBarLayout == this.r0) {
                if (!this.N0) {
                    this.u0.setVisibility(0);
                    return true;
                }
            } else if (actionBarLayout == this.q0 && this.p0.getFragmentStack().isEmpty() && this.q0.getFragmentStack().size() == 1) {
                e0();
                finish();
                return false;
            }
        } else if (actionBarLayout.getFragmentStack().size() <= 1) {
            e0();
            finish();
            return false;
        }
        return true;
    }

    public final void k0(TL_account.Password password) {
        String str;
        im6 im6Var = new im6();
        e46 e46Var = new e46(this, (byte) 1);
        im6Var.G = (byte) 3;
        im6Var.a = 12;
        im6Var.e0 = e46Var;
        if (password != null && (str = password.login_email_pattern) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
            int indexOf = password.login_email_pattern.indexOf(42);
            int lastIndexOf = password.login_email_pattern.lastIndexOf(42);
            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                ?? obj = new Object();
                obj.a |= 256;
                obj.b = indexOf;
                int i = lastIndexOf + 1;
                obj.c = i;
                valueOf.setSpan(new kub(obj, 0), indexOf, i, 0);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = valueOf;
            wdVar.U = fg6.M0(2131751159, null);
            alertDialog$Builder.j(fg6.M0(2131752522, null), new c64(this, im6Var, (byte) 11));
            er8.y(null, 2131752563, alertDialog$Builder, null);
            return;
        }
        t0(im6Var);
    }

    @Override
    public final boolean l(org.telegram.ui.ActionBar.ActionBarLayout r13, defpackage.cp5 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.l(org.telegram.ui.ActionBar.ActionBarLayout, cp5):boolean");
    }

    public final void l0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num == null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            t0(l7c.G0(this, bundle));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.channel = qh7.s1(this.P).h1(-j);
        tL_channels_getMessages.id.add(num);
        ConnectionsManager.getInstance(this.P).sendRequest(tL_channels_getMessages, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.C1;
                ul.e3(new p46(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
            }
        });
    }

    public final void m0(int i, long j, TLRPC.TL_error tL_error) {
        gw1 gw1Var = new gw1(ez6.k(j, "user_id"));
        t0(gw1Var);
        ul.f3(new dx5(tL_error, gw1Var, qh7.s1(i).X1(Long.valueOf(j))), 300L);
    }

    public final void n0(int i, String str, String str2, p11 p11Var) {
        if (p11Var != null) {
            p11Var.d();
        }
        qh7 s1 = qh7.s1(i);
        TLRPC.TL_contacts_importContactToken tL_contacts_importContactToken = new TLRPC.TL_contacts_importContactToken();
        tL_contacts_importContactToken.token = str;
        ConnectionsManager.getInstance(i).sendRequest(tL_contacts_importContactToken, new iv0(this, p11Var, s1, i, str2, (byte) 5));
    }

    public final void o0(int i, String str, String str2, p11 p11Var) {
        if (p11Var != null) {
            p11Var.d();
        }
        qh7 s1 = qh7.s1(i);
        s1.a2().a(str, null, new w56(this, s1, p11Var, i, str2, (byte) 0));
    }

    @Override
    public final void onActionModeFinished(ActionMode actionMode) {
        super.onActionModeFinished(actionMode);
        if (this.l0 == actionMode) {
            this.l0 = null;
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.p0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.E;
            if (aVar != null) {
                aVar.setVisibility(0);
            }
            actionBarLayout.D0 = false;
            if (ul.Q1()) {
                ActionBarLayout actionBarLayout2 = this.r0;
                org.telegram.ui.ActionBar.a aVar2 = actionBarLayout2.E;
                if (aVar2 != null) {
                    aVar2.setVisibility(0);
                }
                actionBarLayout2.D0 = false;
                ActionBarLayout actionBarLayout3 = this.q0;
                org.telegram.ui.ActionBar.a aVar3 = actionBarLayout3.E;
                if (aVar3 != null) {
                    aVar3.setVisibility(0);
                }
                actionBarLayout3.D0 = false;
            }
        }
    }

    @Override
    public final void onActionModeStarted(ActionMode actionMode) {
        super.onActionModeStarted(actionMode);
        this.l0 = actionMode;
        try {
            Menu menu = actionMode.getMenu();
            if (menu != null && !this.p0.q(menu) && ul.Q1() && !this.r0.q(menu)) {
                this.q0.q(menu);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.p0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.E;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.D0 = true;
            if (ul.Q1()) {
                ActionBarLayout actionBarLayout2 = this.r0;
                org.telegram.ui.ActionBar.a aVar2 = actionBarLayout2.E;
                if (aVar2 != null) {
                    aVar2.setVisibility(8);
                }
                actionBarLayout2.D0 = true;
                ActionBarLayout actionBarLayout3 = this.q0;
                org.telegram.ui.ActionBar.a aVar3 = actionBarLayout3.E;
                if (aVar3 != null) {
                    aVar3.setVisibility(8);
                }
                actionBarLayout3.D0 = true;
            }
        }
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        dd8 currentPeerView;
        vn2 vn2Var;
        VoIPService sharedInstance;
        boolean z = false;
        if (fma.r.length() != 0 && fma.A != 0) {
            fma.A = 0;
            if (j21.a) {
                if4.b("reset lastPauseTime onActivityResult");
            }
            uic.h(this.P).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.G = canDrawOverlays;
            if (canDrawOverlays) {
                td5 td5Var = td5.o5;
                if (td5Var != null) {
                    td5Var.E();
                }
                hy9 hy9Var = hy9.Q0;
                if (hy9Var != null) {
                    hy9Var.e();
                }
                ul.f3(new e46(this, (byte) 4), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        String str = null;
        if (i >= 22336 && i <= 22399) {
            x75 x75Var = swe.b;
            if (x75Var != null && x75Var.e == this && x75Var.f && x75Var.g == i) {
                if (i2 != -1) {
                    str = "AUTH_CANCELED";
                }
                x75Var.c(str);
            }
        } else if (i == 520) {
            if (i2 == -1 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                VideoCapturerDevice.mediaProjectionPermissionResultData = intent;
                sharedInstance.createCaptureDevice(true);
            }
        } else if (i == 140) {
            zh6 f = zh6.f(this.P);
            if (i2 == -1) {
                z = true;
            }
            Utilities.d.b(new tic((byte) 25, f, z));
        } else if (i == 521) {
            og2 og2Var = this.q1;
            if (og2Var != null) {
                if (i2 == -1) {
                    z = true;
                }
                og2Var.a(Boolean.valueOf(z));
                this.q1 = null;
            }
        } else {
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null && (vn2Var = themeEditorView.m) != null) {
                vn2Var.w(i, i2, intent);
            }
            ActionBarLayout actionBarLayout = this.p0;
            if (actionBarLayout != null && actionBarLayout.getFragmentStack().size() != 0) {
                org.telegram.ui.ActionBar.e eVar = this.p0.getFragmentStack().get(this.p0.getFragmentStack().size() - 1);
                eVar.onActivityResultFragment(i, i2, intent);
                if (eVar.getLastStoryViewer() != null && (currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView()) != null && i2 == -1) {
                    if (i != 0 && i != 2) {
                        if (i == 21) {
                            if (intent == null) {
                                currentPeerView.O0();
                            } else {
                                if (intent.getData() != null) {
                                    currentPeerView.H0(intent.getData());
                                } else if (intent.getClipData() != null) {
                                    ClipData clipData = intent.getClipData();
                                    for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                                        currentPeerView.H0(clipData.getItemAt(i3).getUri());
                                    }
                                } else {
                                    currentPeerView.O0();
                                }
                                j51 j51Var = currentPeerView.i2;
                                if (j51Var != null) {
                                    j51Var.dismiss();
                                }
                                currentPeerView.U(true);
                            }
                        }
                    } else {
                        currentPeerView.d0();
                        j51 j51Var2 = currentPeerView.i2;
                        if (j51Var2 != null) {
                            j51Var2.p1.z0(i, intent, null);
                        }
                    }
                }
            }
            if (ul.Q1()) {
                ActionBarLayout actionBarLayout2 = this.r0;
                if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                    this.r0.getFragmentStack().get(this.r0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
                ActionBarLayout actionBarLayout3 = this.q0;
                if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                    this.q0.getFragmentStack().get(this.q0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
            }
            yt7.e().k(yt7.h5, Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
    }

    @Override
    public final void onBackPressed() {
        if (d0(true)) {
            if (ul.Q1()) {
                ActionBarLayout actionBarLayout = this.q0;
                if (actionBarLayout != null && actionBarLayout.getView().getVisibility() == 0) {
                    this.q0.G();
                    return;
                }
                ActionBarLayout actionBarLayout2 = this.r0;
                if (actionBarLayout2 != null && actionBarLayout2.getView().getVisibility() == 0 && !this.r0.getFragmentStack().isEmpty()) {
                    org.telegram.ui.ActionBar.e eVar = this.r0.getFragmentStack().get(this.r0.getFragmentStack().size() - 1);
                    if (eVar.onBackPressed(true)) {
                        eVar.finishFragment();
                        return;
                    }
                    return;
                }
                this.p0.G();
                return;
            }
            this.p0.G();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        float f;
        int j;
        float f2;
        float f3;
        ul.v(this, configuration);
        this.t1.a();
        ul.t3(getWindow());
        super.onConfigurationChanged(configuration);
        ke3 b = ke3.b();
        ArrayList arrayList = (ArrayList) b.c;
        LaunchActivity launchActivity = (LaunchActivity) b.f;
        if (launchActivity == null || !ul.H1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ap4 ap4Var = ((gl8) arrayList.get(i2)).e;
                if (ap4Var != null) {
                    boolean z = ap4Var.d;
                    if (ap4Var.j != null && !ap4Var.N) {
                        Activity activity = ap4Var.c;
                        ul.v(activity, activity.getResources().getConfiguration());
                        pm4.b = null;
                        pm4.c = null;
                        if (z) {
                            ap4Var.D = 1.0f;
                            i = ap4Var.A;
                            j = ap4Var.B;
                        } else {
                            Point point = ul.q;
                            ap4Var.D = (Math.min(point.x, point.y) - (ap4.n() * 2.0f)) / ap4Var.i();
                            i = (int) (ap4Var.i() * ap4Var.C);
                            dl8 dl8Var = ap4Var.b;
                            int Z = dl8Var.Z();
                            int x0 = dl8Var.x0();
                            if (Z > 0 && x0 > 0) {
                                f = x0 / Z;
                            } else {
                                f = 0.5625f;
                            }
                            j = (int) (((int) (ap4.j(f) * f)) * ap4Var.C);
                        }
                        if (ap4Var.A != i || ap4Var.B != j) {
                            WindowManager.LayoutParams layoutParams = ap4Var.f;
                            ap4Var.A = i;
                            layoutParams.width = i;
                            ap4Var.B = j;
                            layoutParams.height = j;
                            ap4Var.v();
                        }
                        jxa jxaVar = ap4Var.G;
                        jxaVar.b = ap4Var.E;
                        jxaVar.c = true;
                        jxaVar.m.i = ap4.p(f2, ap4Var.A);
                        ap4Var.G.h();
                        jxa jxaVar2 = ap4Var.H;
                        jxaVar2.b = ap4Var.F;
                        jxaVar2.c = true;
                        jxaVar2.m.i = ap4.e(f3, ap4Var.B);
                        ap4Var.H.h();
                    }
                }
            }
        }
        ul.a3();
        Z();
        G();
        ul.e3(new e46(this, (byte) 5));
        rx3 rx3Var = rx3.N1;
        if (rx3Var != null) {
            rx3Var.W(configuration);
        }
        go0 go0Var = go0.k1;
        if (go0Var != null) {
            go0Var.W(configuration);
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null) {
            int i3 = themeEditorView.l.getInt("sidex", 1);
            int i4 = themeEditorView.l.getInt("sidey", 0);
            float f4 = themeEditorView.l.getFloat("px", 0.0f);
            float f5 = themeEditorView.l.getFloat("py", 0.0f);
            themeEditorView.i.x = ThemeEditorView.b(f4, i3, themeEditorView.g, true);
            themeEditorView.i.y = ThemeEditorView.b(f5, i4, themeEditorView.h, false);
            try {
                if (themeEditorView.c.getParent() != null) {
                    themeEditorView.j.updateViewLayout(themeEditorView.c, themeEditorView.i);
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        if (svb.o == 3) {
            svb.E(false);
        }
    }

    @Override
    public final void onCreate(android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.onCreate(android.os.Bundle):void");
    }

    @Override
    public final void onDestroy() {
        ru4 ru4Var;
        ArrayList arrayList;
        p66 p66Var;
        x75 x75Var = swe.b;
        if (x75Var != null && x75Var.e == this) {
            x75Var.c("AUTH_CANCELED");
            swe.b.e();
        }
        ke3 b = ke3.b();
        ArrayList arrayList2 = (ArrayList) b.c;
        if (((LaunchActivity) b.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((gl8) arrayList2.get(size)).b();
            }
            ((pob) b.e).c();
            b.f = null;
            ((ArrayList) b.d).clear();
        }
        int i = 0;
        E1 = false;
        F1--;
        ok okVar = this.f1;
        if (okVar != null) {
            unregisterReceiver(okVar);
            this.f1 = null;
        }
        if (F1 == 0) {
            if (PhotoViewer.l9 != null) {
                PhotoViewer.l9.M();
            }
            if (PhotoViewer.C0()) {
                PhotoViewer.r0().M();
            }
            if (SecretMediaViewer.e()) {
                SecretMediaViewer d = SecretMediaViewer.d();
                Runnable runnable = d.o1;
                if (runnable != null) {
                    runnable.run();
                    d.o1 = null;
                }
                q66 q66Var = d.k1;
                if (q66Var != null) {
                    q66Var.a();
                    d.k1 = null;
                }
                yt7.f(d.a).n(d, yt7.v);
                yt7.f(d.a).n(d, yt7.n0);
                yt7.f(d.a).n(d, yt7.k0);
                d.s = false;
                d.M = null;
                vr5 vr5Var = d.h0;
                if (vr5Var != null) {
                    vr5Var.a();
                    d.h0 = null;
                }
                d.j();
                if (d.b != null && (p66Var = d.d) != null) {
                    try {
                        if (p66Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                SecretMediaViewer.w1 = null;
            }
            if (o.F()) {
                o.u().q();
            }
            if (ty2.g0 != null) {
                ty2 e2 = ty2.e();
                e2.E = false;
                e2.l = null;
                e2.W = null;
                e2.Y = null;
                e2.a0 = null;
                if (e2.w != null && e2.y != null) {
                    Bitmap bitmap = e2.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        e2.v = null;
                    }
                    e2.M = 0.0f;
                    e2.K = false;
                    try {
                        if (e2.y.getParent() != null) {
                            ((WindowManager) e2.w.getSystemService("window")).removeViewImmediate(e2.y);
                        }
                        e2.y = null;
                    } catch (Exception e3) {
                        if4.g(e3, true);
                    }
                    ty2.g0 = null;
                    yt7.e().k(yt7.m1, 8);
                }
            }
            td5 td5Var = td5.o5;
            if (td5Var != null) {
                td5Var.E();
            }
            hy9 hy9Var = hy9.Q0;
            if (hy9Var != null) {
                hy9Var.e();
            }
            int i2 = svb.a;
            rx3 rx3Var = rx3.N1;
            if (rx3Var != null) {
                rx3Var.z0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            oo4 oo4Var = mue.a;
            if (oo4Var != null) {
                oo4Var.e.edit().putFloat("x", (float) oo4Var.c.m.i).putFloat("y", (float) oo4Var.d.m.i).commit();
            }
            mue.a = null;
            SparseArray sparseArray = jm.r;
            if (sparseArray != null) {
                sparseArray.clear();
            }
        }
        MediaController z = MediaController.z();
        if (z.K0 == this) {
            z.K0 = null;
        }
        MediaController z2 = MediaController.z();
        if (z2.L0 == this.s1) {
            z2.L0 = null;
        }
        while (true) {
            try {
                int size2 = this.D0.size();
                arrayList = this.D0;
                if (i >= size2) {
                    break;
                }
                if (((Dialog) arrayList.get(i)).isShowing()) {
                    ((Dialog) this.D0.get(i)).dismiss();
                }
                i++;
            } catch (Exception e4) {
                if4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.h0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.h0);
            }
        } catch (Exception e5) {
            if4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.j1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.j1);
            }
        } else if (i3 >= 33 && this.j1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.k1);
        }
        z31.h(this.v0);
        VideoAds.dropCache();
        J();
        super.onDestroy();
        e0();
        k54 k54Var = this.e1;
        if (k54Var != null) {
            k54Var.g();
        }
        if (i3 >= 24 && (ru4Var = this.i1) != null) {
            ru4Var.b();
        }
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !fma.B) {
            if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (o.F() && o.u().W) {
                return super.onKeyUp(i, keyEvent);
            }
            if (ul.Q1()) {
                if (this.q0.getView().getVisibility() == 0 && !this.q0.getFragmentStack().isEmpty()) {
                    this.q0.getView().onKeyUp(i, keyEvent);
                } else if (this.r0.getView().getVisibility() == 0 && !this.r0.getFragmentStack().isEmpty()) {
                    this.r0.getView().onKeyUp(i, keyEvent);
                } else {
                    this.p0.getView().onKeyUp(i, keyEvent);
                }
            } else {
                this.p0.getView().onKeyUp(i, keyEvent);
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override
    public final void onLowMemory() {
        super.onLowMemory();
        ActionBarLayout actionBarLayout = this.p0;
        if (actionBarLayout != null) {
            actionBarLayout.K();
            if (ul.Q1()) {
                ActionBarLayout actionBarLayout2 = this.r0;
                if (actionBarLayout2 != null) {
                    actionBarLayout2.K();
                }
                ActionBarLayout actionBarLayout3 = this.q0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.K();
                }
            }
        }
    }

    @Override
    public final void onMultiWindowModeChanged(boolean z) {
        ul.E = z;
        this.t1.a();
        G();
        super.onMultiWindowModeChanged(z);
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Z();
        G();
        V(intent, true, false, false, null, true, true);
    }

    @Override
    public final void onPause() {
        boolean z;
        VoIPService sharedInstance;
        ap4 ap4Var;
        hl8 hl8Var;
        super.onPause();
        G1 = false;
        z8d.q(true);
        ke3 b = ke3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.b = false;
            pob pobVar = (pob) b.e;
            LaunchActivity launchActivity = pobVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && pobVar.f == null && pobVar.e != null && ul.H1(launchActivity)) {
                pobVar.i(pobVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                gl8 gl8Var = (gl8) arrayList.get(i);
                if (gl8Var.c == 1 && (ap4Var = gl8Var.e) != null && !ap4Var.g && (hl8Var = ap4Var.l) != null && ap4Var.n != null && hl8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = ap4Var.l.getBitmap();
                        if (bitmap != null) {
                            ap4Var.n.setImageBitmap(bitmap);
                            ap4Var.n.setVisibility(0);
                            ap4Var.l.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        if4.g(th, true);
                    }
                }
            }
        }
        yt7.e().k(yt7.l1, 4096);
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new jx0(this.P, (byte) 5));
        g0();
        this.p0.M();
        if (ul.Q1()) {
            ActionBarLayout actionBarLayout = this.r0;
            if (actionBarLayout != null) {
                actionBarLayout.M();
            }
            ActionBarLayout actionBarLayout2 = this.q0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.M();
            }
        }
        x58 x58Var = this.z0;
        if (x58Var != null) {
            x58Var.b.k();
        }
        ArrayList arrayList2 = this.A0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((v58) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.P).setAppPaused(true, false);
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer r0 = PhotoViewer.r0();
            if (r0.k2 != null) {
                r0.B(false, false);
            } else {
                inc incVar = r0.G2;
                if (incVar != null && r0.Z2) {
                    incVar.r0(ul.H1(r0.E));
                }
            }
        }
        kjb kjbVar = kjb.H2;
        if (kjbVar != null) {
            kjbVar.u(false);
            ajb ajbVar = kjbVar.d1;
            if (ajbVar != null) {
                ajbVar.f.u();
            }
            zib zibVar = kjbVar.Y0;
            if (zibVar != null) {
                zibVar.x(0, true);
            }
        }
        dtc.a(this);
        msc mscVar = msc.m1;
        if (mscVar != null) {
            boolean isInteractive = ((PowerManager) mscVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(mscVar.b);
            if (!canDrawOverlays && !j4f.a(mscVar.b)) {
                z = false;
            } else {
                z = true;
            }
            if (mscVar.D0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = msc.m1.u0.getMeasuredHeight();
                msc mscVar2 = msc.m1;
                dtc.f(mscVar2.b, mscVar2.a, mscVar2.u0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = msc.m1.r0;
                if (windowInsets != null) {
                    dtc.W = windowInsets.getSystemWindowInsetTop();
                    msc.m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (mscVar.n0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (dtc.d() != null) {
                dtc.d().e();
            }
        } else if (dtc.d() != null) {
            dtc.d().e();
        }
        HashMap hashMap = zwa.n;
        if (hashMap != null) {
            for (zwa zwaVar : hashMap.values()) {
                ywa ywaVar = zwaVar.f;
                if (ywaVar != null) {
                    ywaVar.b = true;
                }
            }
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean r6, android.content.res.Configuration r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.onPictureInPictureModeChanged(boolean, android.content.res.Configuration):void");
    }

    @Override
    public final boolean onPictureInPictureRequested() {
        ((pob) ke3.b().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((pob) ke3.b().e).f(pictureInPictureUiState);
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (!w(i, strArr, iArr)) {
            return;
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (this.p0.getFragmentStack().size() != 0) {
            this.p0.getFragmentStack().get(this.p0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
        }
        if (ul.Q1()) {
            if (this.r0.getFragmentStack().size() != 0) {
                this.r0.getFragmentStack().get(this.r0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            if (this.q0.getFragmentStack().size() != 0) {
                this.q0.getFragmentStack().get(this.q0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
        }
        msc.h(iArr, i);
        kjb kjbVar = kjb.H2;
        if (kjbVar != null) {
            b83 b83Var = kjbVar.a;
            Activity activity = kjbVar.b;
            if (iArr != null && iArr.length == 1 && iArr[0] == 0) {
                z = true;
            } else {
                z = false;
            }
            if (i == 111) {
                kjbVar.t2 = !z;
                if (z && kjbVar.g0 == 0) {
                    kjbVar.B0.setCameraThumb(null);
                    if (CameraController.getInstance().isCameraInitied()) {
                        kjbVar.q();
                    } else {
                        CameraController.getInstance().initCamera(new thb(kjbVar, (byte) 0));
                    }
                }
            } else if (i == 114) {
                if (z) {
                    MediaController.R();
                    kjbVar.d(true);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b83Var, activity);
                    int i2 = svb.L5;
                    alertDialog$Builder.l(2131624122, 72, svb.x0(null, i2, false), null);
                    alertDialog$Builder.m(i2, null);
                    SpannableStringBuilder U2 = ul.U2(fg6.M0(2131746974, null));
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.U = U2;
                    alertDialog$Builder.j(fg6.M0(2131746975, null), new aib(kjbVar, (byte) 1));
                    alertDialog$Builder.g(fg6.M0(2131751730, null), null);
                    wdVar.show();
                }
            } else if (i == 112) {
                if (!z) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, b83Var, activity);
                    int i3 = svb.L5;
                    alertDialog$Builder2.l(2131624120, 72, svb.x0(null, i3, false), null);
                    alertDialog$Builder2.m(i3, null);
                    SpannableStringBuilder U22 = ul.U2(fg6.M0(2131746984, null));
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.U = U22;
                    alertDialog$Builder2.j(fg6.M0(2131746975, null), new aib(kjbVar, (byte) 3));
                    alertDialog$Builder2.g(fg6.M0(2131751730, null), null);
                    wdVar2.show();
                }
            } else if (i == 115) {
                if (!z) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, b83Var, activity);
                    int i4 = svb.L5;
                    alertDialog$Builder3.l(2131624122, 72, svb.x0(null, i4, false), null);
                    alertDialog$Builder3.m(i4, null);
                    SpannableStringBuilder U23 = ul.U2(fg6.M0(2131746988, null));
                    wd wdVar3 = alertDialog$Builder3.a;
                    wdVar3.U = U23;
                    alertDialog$Builder3.j(fg6.M0(2131746975, null), new aib(kjbVar, (byte) 6));
                    alertDialog$Builder3.g(fg6.M0(2131751730, null), null);
                    wdVar3.show();
                } else {
                    kn3 kn3Var = kjbVar.z2;
                    if (kn3Var != null) {
                        kn3Var.run();
                    }
                }
                kjbVar.z2 = null;
            }
        }
        yt7.e().k(yt7.i5, Integer.valueOf(i), strArr, iArr);
        SparseIntArray sparseIntArray = this.b1;
        if (sparseIntArray.get(i, -1) >= 0) {
            int i5 = sparseIntArray.get(i, -1);
            sparseIntArray.delete(i);
            yt7.e().k(yt7.t5, Integer.valueOf(i5));
        }
        yt7.e().k(yt7.u5, Integer.valueOf(i), strArr, iArr);
    }

    @Override
    public final void onResume() {
        nh9 nh9Var;
        int i;
        boolean z;
        LaunchActivity launchActivity;
        super.onResume();
        z8d.q(false);
        G1 = true;
        ke3 b = ke3.b();
        ArrayList arrayList = (ArrayList) b.c;
        ArrayList arrayList2 = (ArrayList) b.d;
        if (this == ((LaunchActivity) b.f)) {
            b.b = true;
            pob pobVar = (pob) b.e;
            if (pobVar.f != null && (launchActivity = pobVar.b) != null && !ul.H1(launchActivity)) {
                pobVar.d();
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                gl8 gl8Var = (gl8) arrayList.get(i2);
                ap4 ap4Var = gl8Var.e;
                if (ap4Var != null && gl8Var.c == 1 && ap4Var.h && !ap4Var.N) {
                    if (!ap4Var.d && ap4Var.b.I() && Settings.canDrawOverlays(ap4Var.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != ap4Var.g) {
                        ap4Var.m();
                        ap4Var.a();
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size = arrayList3.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList3.get(i3);
                    i3++;
                    ((Runnable) obj).run();
                }
            }
            b.d();
        }
        if (svb.o == 3) {
            svb.E(false);
        }
        zh6[] zh6VarArr = zh6.P;
        int i4 = 0;
        while (true) {
            if (i4 >= 4) {
                break;
            }
            if (uic.h(i4).o() && !zh6.f(i4).J.isEmpty()) {
                zh6.q();
                break;
            }
            i4++;
        }
        I(true);
        yt7.e().k(yt7.m1, 4096);
        MediaController z2 = MediaController.z();
        ViewGroup view = this.p0.getView();
        this.s1 = view;
        z2.L0 = view;
        org.telegram.messenger.a.x = false;
        qh7.s1(this.P).i5(null);
        I0();
        Utilities.d.b(new no3((byte) 21));
        D(0);
        xx4 xx4Var = xx4.n;
        if (xx4Var != null) {
            vz0 vz0Var = xx4Var.l;
            if (xx4Var.e) {
                ul.r(xx4Var.k);
                if (!xx4Var.i && vz0Var.a < 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                vz0Var.a = -1L;
                xx4Var.i = false;
                xx4Var.d(i, 0);
            }
        }
        h0();
        x58 x58Var = this.z0;
        if (x58Var != null && x58Var.b.getVisibility() == 0) {
            this.p0.l();
            if (ul.Q1()) {
                ActionBarLayout actionBarLayout = this.r0;
                if (actionBarLayout != null) {
                    actionBarLayout.l();
                }
                ActionBarLayout actionBarLayout2 = this.q0;
                if (actionBarLayout2 != null) {
                    actionBarLayout2.l();
                }
            }
            this.z0.b.l();
            ArrayList arrayList4 = this.A0;
            int size2 = arrayList4.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList4.get(i5);
                i5++;
                ((v58) obj2).l();
            }
        } else {
            this.p0.N();
            if (ul.Q1()) {
                ActionBarLayout actionBarLayout3 = this.r0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.N();
                }
                ActionBarLayout actionBarLayout4 = this.q0;
                if (actionBarLayout4 != null) {
                    actionBarLayout4.N();
                }
            }
        }
        ConnectionsManager.getInstance(this.P).setAppPaused(false, false);
        P0();
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer r0 = PhotoViewer.r0();
            sj8 sj8Var = r0.f0;
            if (sj8Var != null) {
                sj8Var.invalidate();
                ul.f3(new ej7(r0, 0, (byte) 9), 100L);
            }
            inc incVar = r0.G2;
            if (incVar != null) {
                incVar.o0(incVar.S() + 1);
                if (r0.Z2) {
                    r0.G2.r0(true);
                }
            }
            zi8 zi8Var = r0.M1;
            if (zi8Var != null && (nh9Var = zi8Var.w0.d) != null) {
                nh9Var.postRunnable(nh9Var.x);
            }
        }
        kjb kjbVar = kjb.H2;
        if (kjbVar != null) {
            kjbVar.P();
        }
        if (uic.h(uic.t0).a0 != null) {
            int i6 = uic.t0;
            L0(i6, uic.h(i6).a0);
        } else {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = fma.e1;
            if (tL_help_appUpdate != null && tL_help_appUpdate.can_not_skip) {
                int i7 = uic.t0;
                if (this.C0 == null) {
                    ?? frameLayout = new FrameLayout(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = svb.d6;
                    frameLayout.x = new GradientDrawable(orientation, new int[]{svb.x0(null, i8, false), 0});
                    frameLayout.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{svb.x0(null, i8, false), 0});
                    qwb.h(i8, null, frameLayout);
                    int i9 = (int) (ul.m / ul.p);
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, ul.M(176.0f) + ul.m));
                    ?? imageView = new ImageView(this);
                    imageView.f(2131624170, 108, 108, null);
                    imageView.d();
                    imageView.getAnimatedDrawable().G(1);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setPadding(0, 0, 0, ul.M(14.0f));
                    frameLayout2.addView((View) imageView, n0f.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    imageView.setOnClickListener(new vl0(frameLayout));
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    frameLayout.f = scrollView;
                    ul.w3(scrollView, svb.x0(null, svb.s8, false));
                    scrollView.setPadding(0, ul.M(16.0f), 0, ul.M(16.0f));
                    scrollView.setClipToPadding(false);
                    frameLayout.addView(scrollView, n0f.d(-1, -1.0f, 51, 27.0f, i9 + 178, 27.0f, 130.0f));
                    scrollView.addView(frameLayout3);
                    TextView textView = new TextView(this);
                    int i10 = svb.G6;
                    qwb.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(ul.o());
                    textView.setText(fg6.M0(2131743413, null));
                    frameLayout3.addView(textView, n0f.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    frameLayout.a = textView2;
                    qwb.X(textView2, i10, null);
                    qwb.G(textView2, svb.J6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new ql((byte) 0));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(ul.M(2.0f), 1.0f);
                    frameLayout3.addView(textView2, n0f.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    ld ldVar = new ld(this, (byte) 3);
                    frameLayout.d = ldVar;
                    ldVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                    ldVar.setBackgroundDrawable(jvb.f(svb.Di, 4.0f));
                    ldVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                    frameLayout.addView(ldVar, n0f.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    ldVar.setOnClickListener(new vl0(frameLayout, this));
                    TextView textView3 = new TextView(this);
                    frameLayout.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(ul.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    ldVar.addView(textView3, n0f.e(-2, -2, 17));
                    ld ldVar2 = new ld((byte) 4, this, (Object) frameLayout);
                    frameLayout.c = ldVar2;
                    ldVar2.setWillNotDraw(false);
                    ldVar2.setAlpha(0.0f);
                    ldVar2.setScaleX(0.1f);
                    ldVar2.setScaleY(0.1f);
                    ldVar2.setVisibility(4);
                    i99 i99Var = new i99(ldVar2);
                    frameLayout.e = i99Var;
                    i99Var.d(null, true, false);
                    i99Var.o = -1;
                    ldVar.addView(ldVar2, n0f.e(36, 36, 17));
                    this.C0 = frameLayout;
                    this.y0.addView((View) frameLayout, n0f.c(-1.0f, -1));
                }
                wl0 wl0Var = this.C0;
                wl0Var.w = 0;
                wl0Var.n = tL_help_appUpdate;
                wl0Var.s = i7;
                TLRPC.Document document = tL_help_appUpdate.document;
                if (document instanceof TLRPC.TL_document) {
                    wl0Var.r = df4.s(null, document);
                }
                if (wl0Var.getVisibility() != 0) {
                    wl0Var.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_appUpdate.text);
                k97.b(spannableStringBuilder, tL_help_appUpdate.entities, false, false, false, false, 0);
                wl0Var.a.setText(spannableStringBuilder);
                boolean z3 = tL_help_appUpdate.document instanceof TLRPC.TL_document;
                TextView textView4 = wl0Var.b;
                if (z3) {
                    textView4.setText(fg6.M0(2131743419, null).concat(String.format(Locale.US, " (%1$s)", ul.j0(tL_help_appUpdate.document.size, false, false))));
                } else {
                    textView4.setText(fg6.M0(2131743419, null));
                }
                yt7.f(wl0Var.s).b(wl0Var, yt7.a2);
                yt7.f(wl0Var.s).b(wl0Var, yt7.b2);
                yt7.f(wl0Var.s).b(wl0Var, yt7.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.G = Settings.canDrawOverlays(this);
        dtc.a(this);
        msc mscVar = msc.m1;
        if (mscVar != null) {
            if (dtc.d() != null) {
                dtc.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                mscVar.y();
            } else if (VoIPService.getSharedState() == null) {
                mscVar.u0.b();
            }
            mscVar.J0 = ((KeyguardManager) mscVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (dtc.d() != null) {
                dtc.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (dtc.d() != null) {
            dtc.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        Z();
        HashMap hashMap = zwa.n;
        if (hashMap != null) {
            for (zwa zwaVar : hashMap.values()) {
                ywa ywaVar = zwaVar.f;
                if (ywaVar != null) {
                    ywaVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        qt qtVar = J1;
        if (qtVar != null) {
            qtVar.run();
            J1 = null;
        }
        qh7 s1 = qh7.s1(this.P);
        if (!s1.x3.contains("SETUP_LOGIN_EMAIL") && !s1.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            return;
        }
        Utilities.d.b(new ef7(qh7.s1(this.P), (byte) 9));
    }

    @Override
    public final void onSaveInstanceState(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.onSaveInstanceState(android.os.Bundle):void");
    }

    @Override
    public final void onStart() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.onStart():void");
    }

    @Override
    public final void onStop() {
        ap4 ap4Var;
        super.onStop();
        x75 x75Var = swe.b;
        if (x75Var != null && x75Var.e == this && Build.VERSION.SDK_INT < 30) {
            x75 x75Var2 = swe.b;
            if (!x75Var2.f) {
                x75Var2.c("AUTH_CANCELED");
                swe.b.e();
            }
        }
        this.r1 = false;
        ke3 b = ke3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.a = false;
            ((pob) b.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                gl8 gl8Var = (gl8) arrayList.get(i);
                byte b2 = gl8Var.c;
                dl8 dl8Var = gl8Var.a;
                if (b2 == 1 && (ap4Var = gl8Var.e) != null && !ap4Var.g && dl8Var.H0()) {
                    dl8Var.b();
                    gl8Var.e();
                }
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().g1();
        }
        q11.z(this);
        org.telegram.messenger.a.y = true;
        af5.k(this);
        td5 td5Var = td5.o5;
        if (td5Var != null) {
            td5Var.h1();
        }
        hy9 hy9Var = hy9.Q0;
        if (hy9Var != null) {
            hy9Var.I0 = true;
            hy9Var.v();
        }
    }

    @Override
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.h1 = false;
    }

    @Override
    public final void onUserLeaveHint() {
        ((pob) ke3.b().e).g();
        ArrayList arrayList = this.a1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        ActionBarLayout actionBarLayout = this.p0;
        if (actionBarLayout != null) {
            if (!actionBarLayout.V0.isEmpty()) {
                ((org.telegram.ui.ActionBar.e) iq1.o(1, actionBarLayout.V0)).onUserLeaveHint();
            }
            l6 l6Var = actionBarLayout.H;
            if (l6Var != null) {
                l6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(long[] jArr, boolean z) {
        boolean z2;
        ArrayList arrayList;
        deb a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i < jArr2.length) {
                TLRPC.User X1 = qh7.s1(this.P).X1(Long.valueOf(jArr2[i]));
                if (X1 != null && !X1.stories_hidden) {
                    z2 = false;
                    break;
                }
                i++;
            } else {
                z2 = true;
                break;
            }
        }
        org.telegram.ui.ActionBar.e Q = Q();
        if (Q != null) {
            vdb O1 = qh7.s1(this.P).O1();
            if (z2) {
                arrayList = O1.h;
            } else {
                arrayList = O1.g;
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            boolean z3 = z2;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            if (!z3) {
                ArrayList arrayList5 = new ArrayList();
                for (int i2 = 0; i2 < jArr2.length; i2++) {
                    TLRPC.User X12 = qh7.s1(this.P).X1(Long.valueOf(jArr2[i2]));
                    if (X12 == null || !X12.stories_hidden) {
                        arrayList5.add(Long.valueOf(jArr2[i2]));
                    }
                }
                Object[] array = arrayList5.toArray();
                int length = array.length;
                long[] jArr3 = new long[length];
                for (int i3 = 0; i3 < length; i3++) {
                    Object obj = array[i3];
                    obj.getClass();
                    jArr3[i3] = ((Number) obj).longValue();
                }
                jArr2 = jArr3;
            }
            int i4 = 0;
            if (z) {
                while (i4 < jArr2.length) {
                    i4 = o7f.c(i4, 1, jArr2[i4], arrayList4);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = o7f.c(i4, 1, jArr2[i4], arrayList3);
                }
            }
            if (!arrayList4.isEmpty() && z) {
                qh7 s1 = qh7.s1(this.P);
                int[] iArr = {arrayList4.size()};
                dx5 dx5Var = new dx5(this, iArr, jArr2, (byte) 8);
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    long longValue = ((Long) arrayList4.get(i5)).longValue();
                    TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
                    TLRPC.InputPeer j1 = s1.j1(longValue);
                    tL_stories_getPeerStories.peer = j1;
                    if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.P).sendRequest(tL_stories_getPeerStories, new jd7(s1, longValue, dx5Var, (byte) 3));
                    }
                }
                return;
            }
            long e = uic.h(this.P).e();
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                long n = ai3.n(((TL_stories.PeerStories) arrayList2.get(i6)).peer);
                if (n != e && !arrayList3.contains(Long.valueOf(n)) && O1.K(n)) {
                    arrayList3.add(Long.valueOf(n));
                }
            }
            if (!arrayList3.isEmpty()) {
                if (Q instanceof xl3) {
                    try {
                        a = deb.a(((xl3) Q).F0.h);
                    } catch (Exception unused) {
                    }
                    deb debVar = a;
                    Q.getOrCreateStoryViewer().z();
                    Q.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, debVar, false);
                }
                a = null;
                deb debVar2 = a;
                Q.getOrCreateStoryViewer().z();
                Q.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, debVar2, false);
            }
        }
    }

    public final void q0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        odb odbVar;
        odb z2;
        k97 f;
        k97 f2;
        TL_stories.StoryItem storyItem2;
        vdb O1 = qh7.s1(this.P).O1();
        TL_stories.PeerStories x = O1.x(j);
        deb debVar = null;
        if (x != null) {
            int i2 = 0;
            while (true) {
                if (i2 < x.stories.size()) {
                    if (x.stories.get(i2).id == i) {
                        storyItem2 = x.stories.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    storyItem2 = null;
                    break;
                }
            }
            if (storyItem2 != null) {
                storyItem2.dialogId = j;
                org.telegram.ui.ActionBar.e Q = Q();
                if (Q != null) {
                    if (Q instanceof xl3) {
                        try {
                            debVar = deb.a(((xl3) Q).F0.h);
                        } catch (Exception unused) {
                        }
                    }
                    deb debVar2 = debVar;
                    Q.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        Q.getOrCreateStoryViewer().w1 = true;
                    }
                    Q.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, debVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            odb z3 = O1.z(0, -1, j, true);
            if (z3 != null && (f2 = z3.f(i)) != null) {
                storyItem = f2.l;
            } else {
                z3 = null;
            }
            if (storyItem == null && (z2 = O1.z(1, -1, j, true)) != null && (f = z2.f(i)) != null) {
                storyItem = f.l;
                odbVar = z2;
            } else {
                odbVar = z3;
            }
            if (storyItem != null && odbVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e Q2 = Q();
                if (Q2 == null) {
                    return;
                }
                if (Q2 instanceof xl3) {
                    try {
                        debVar = deb.a(((xl3) Q2).F0.h);
                    } catch (Exception unused2) {
                    }
                }
                deb debVar3 = debVar;
                Q2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    Q2.getOrCreateStoryViewer().w1 = true;
                }
                Q2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, odbVar, null, debVar3, false);
                return;
            }
        }
        TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
        tL_stories_getStoriesByID.peer = qh7.s1(this.P).j1(j);
        tL_stories_getStoriesByID.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.P).sendRequest(tL_stories_getStoriesByID, new u56(this, i, j, z));
    }

    public final void r0(TLRPC.TL_theme tL_theme, TLRPC.TL_wallPaper tL_wallPaper, rvb rvbVar) {
        int i = rvbVar.g0;
        boolean z = false;
        qvb d = rvbVar.d(tL_theme, this.P, 0);
        rvbVar.a0 = rvbVar.Z;
        rvbVar.u(d.a);
        d.s = tL_wallPaper;
        if (i != rvbVar.g0) {
            z = true;
        }
        t0(new jyb(rvbVar, z, 0, false, false));
    }

    @Override
    public final boolean s(defpackage.xl3 r49, java.util.ArrayList r50, final java.lang.CharSequence r51, boolean r52, boolean r53, int r54, final int r55, defpackage.l7c r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.s(xl3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, l7c):boolean");
    }

    public final void s0(final int r16, int r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, org.telegram.tgnet.TLRPC.TL_forumTopic r20, final java.lang.Runnable r21, final java.lang.String r22, final java.lang.Integer r23, final byte[] r24, final int r25, final java.util.ArrayList r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.s0(int, int, org.telegram.tgnet.TLRPC$Chat, int, org.telegram.tgnet.TLRPC$TL_forumTopic, java.lang.Runnable, java.lang.String, java.lang.Integer, byte[], int, java.util.ArrayList, int):void");
    }

    @Override
    public final void setRequestedOrientation(int i) {
        ul.g = -10;
        ul.h = -10;
        ul.i = null;
        super.setRequestedOrientation(i);
    }

    public final void t0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) N()).S(eVar);
    }

    @Override
    public final boolean u(defpackage.xl3 r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.u(xl3):boolean");
    }

    public final boolean u0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) N()).U(eVar, z, z2);
    }

    public final void v0(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i < arrayList.size()) {
                if (arrayList.get(i) instanceof ay0) {
                    ay0 ay0Var = (ay0) arrayList.get(i);
                    if (ay0Var.isShowing() && ay0Var.J == j) {
                        return;
                    }
                }
                i++;
            } else {
                org.telegram.ui.ActionBar.e S = S();
                if (S != null && S.sheetsStack != null) {
                    for (int i2 = 0; i2 < S.sheetsStack.size(); i2++) {
                        if (S.sheetsStack.get(i2).t()) {
                            S.sheetsStack.get(i2);
                        }
                    }
                }
                a54 v = this.p0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).t()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                v56 v56Var = new v56(this, (byte) 0);
                TLRPC.User X1 = qh7.s1(this.P).X1(Long.valueOf(j));
                if (X1 != null) {
                    v56Var.a(X1);
                    return;
                } else {
                    gk7.a0(this.P).a.b(new pg2(this, j, v56Var, (byte) 27));
                    return;
                }
            }
        }
    }

    public final void w0(Long l, uh5 uh5Var, p11 p11Var, qd2 qd2Var) {
        ei1 G0 = qh7.s1(this.P).G0();
        if (p11Var != null) {
            p11Var.d();
        }
        G0.a(l.longValue(), new v85(this, p11Var, uh5Var, G0, l, qd2Var, (byte) 2));
    }

    public final void x0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final p11 p11Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final TLRPC.User user, final uh5 uh5Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        TLRPC.TL_messages_getBotApp tL_messages_getBotApp = new TLRPC.TL_messages_getBotApp();
        TLRPC.TL_inputBotAppShortName tL_inputBotAppShortName = new TLRPC.TL_inputBotAppShortName();
        tL_inputBotAppShortName.bot_id = qh7.s1(i).q1(user);
        tL_inputBotAppShortName.short_name = str26;
        tL_messages_getBotApp.app = tL_inputBotAppShortName;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getBotApp, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.C1;
                final p11 p11Var2 = p11Var;
                if (p11Var2 != null) {
                    p11Var2.b();
                }
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i7 = i;
                final boolean z13 = z3;
                final boolean z14 = z7;
                final boolean z15 = z8;
                final boolean z16 = z9;
                if (tL_error != null) {
                    final String str31 = str;
                    final String str32 = str2;
                    final String str33 = str3;
                    final String str34 = str4;
                    final String str35 = str5;
                    final String str36 = str6;
                    final String str37 = str7;
                    final String str38 = str8;
                    final String str39 = str9;
                    final String str40 = str10;
                    final String str41 = str11;
                    final String str42 = str12;
                    final boolean z17 = z;
                    final Integer num3 = num;
                    final Long l3 = l;
                    final Long l4 = l2;
                    final Integer num4 = num2;
                    final String str43 = str13;
                    final HashMap hashMap2 = hashMap;
                    final String str44 = str14;
                    final String str45 = str15;
                    final String str46 = str16;
                    final String str47 = str17;
                    final TLRPC.TL_wallPaper tL_wallPaper2 = tL_wallPaper;
                    final String str48 = str18;
                    final String str49 = str19;
                    final String str50 = str20;
                    final String str51 = str21;
                    final boolean z18 = z2;
                    final String str52 = str22;
                    boolean z19 = i2;
                    final int i8 = i3;
                    final String str53 = str23;
                    final String str54 = str24;
                    final String str55 = str25;
                    final int i9 = i4;
                    final int i10 = i5;
                    final int i11 = i6;
                    final boolean z20 = z4;
                    final String str56 = str28;
                    final boolean z21 = z10;
                    final boolean z22 = z11;
                    final String str57 = str29;
                    final boolean z23 = z12;
                    final int i12 = z19 ? 1 : 0;
                    ul.e3(new Runnable() {
                        @Override
                        public final void run() {
                            String str58 = LaunchActivity.C1;
                            LaunchActivity launchActivity2 = LaunchActivity.this;
                            int i13 = i7;
                            String str59 = str31;
                            String str60 = str32;
                            String str61 = str33;
                            String str62 = str34;
                            String str63 = str35;
                            String str64 = str36;
                            String str65 = str37;
                            String str66 = str38;
                            String str67 = str39;
                            String str68 = str40;
                            String str69 = str41;
                            String str70 = str42;
                            boolean z24 = z17;
                            Integer num5 = num3;
                            Long l5 = l3;
                            Long l6 = l4;
                            Integer num6 = num4;
                            String str71 = str43;
                            HashMap hashMap3 = hashMap2;
                            String str72 = str44;
                            String str73 = str45;
                            String str74 = str46;
                            String str75 = str47;
                            TLRPC.TL_wallPaper tL_wallPaper3 = tL_wallPaper2;
                            String str76 = str48;
                            String str77 = str49;
                            String str78 = str50;
                            String str79 = str51;
                            boolean z25 = z18;
                            String str80 = str52;
                            boolean z26 = i12;
                            launchActivity2.B0(i13, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, z24, num5, l5, l6, num6, str71, hashMap3, str72, str73, str74, str75, tL_wallPaper3, str76, str77, str78, str79, z25, str80, z26 ? 1 : 0, i8, str53, str54, str55, null, null, p11Var2, z13, i9, false, i10, i11, null, null, z20, str56, z14, z15, z16, z21, z22, str57, null, z23, null);
                        }
                    });
                    return;
                }
                final TLRPC.TL_messages_botApp tL_messages_botApp = (TLRPC.TL_messages_botApp) tLObject;
                final uh5 uh5Var2 = uh5Var;
                final TLRPC.User user2 = user;
                final String str58 = str27;
                final boolean z24 = z6;
                final boolean z25 = z5;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        e eVar;
                        String str59 = LaunchActivity.C1;
                        uh5Var2.run();
                        AtomicBoolean atomicBoolean = new AtomicBoolean();
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.e0;
                        dd5 dd5Var = null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            eVar = (e) f10.g(1, arrayList);
                        } else {
                            eVar = null;
                        }
                        int i13 = i7;
                        TLRPC.User user3 = user2;
                        TLRPC.TL_messages_botApp tL_messages_botApp2 = tL_messages_botApp;
                        String str60 = str58;
                        boolean z26 = z14;
                        boolean z27 = z15;
                        boolean z28 = z16;
                        boolean z29 = z13;
                        i56 i56Var = new i56(launchActivity2, eVar, i13, user3, tL_messages_botApp2, atomicBoolean, str60, z26, z27, z28, z29);
                        if (z24) {
                            i56Var.run();
                        } else if (tL_messages_botApp2.inactive && z25) {
                            cm3 cm3Var = new cm3(i56Var, (byte) 20);
                            p11 p11Var3 = p11Var2;
                            if (p11Var3 != null) {
                                dd5Var = new dd5(p11Var3, (byte) 26);
                            }
                            s5d.a(launchActivity2, cm3Var, dd5Var);
                        } else if (!tL_messages_botApp2.request_write_access && !z29) {
                            i56Var.run();
                        } else {
                            xj.m(eVar, atomicBoolean, user3, i56Var);
                        }
                    }
                });
            }
        });
    }

    public final void y0(boolean z) {
        ActionBarLayout actionBarLayout = this.q0;
        if (actionBarLayout != null) {
            actionBarLayout.W(z, z);
        } else {
            this.p0.W(z, z);
        }
    }

    public final void z(int i) {
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26) {
            return;
        }
        ValueAnimator valueAnimator = this.z1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.z1 = null;
        }
        if (i3 >= 26) {
            i2 = getWindow().getNavigationBarColor();
        } else {
            i2 = 0;
        }
        ValueAnimator ofArgb = ValueAnimator.ofArgb(i2, i);
        this.z1 = ofArgb;
        ofArgb.addUpdateListener(new t56(this, (byte) 1));
        this.z1.addListener(new vn(this, i, (byte) 5));
        this.z1.setInterpolator(n63.h);
        this.z1.setDuration(320L);
        this.z1.start();
    }

    public final int z0(final int i, final uh5 uh5Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final TLRPC.Chat chat, final Runnable runnable, final String str, final int i2, final int i3) {
        int longValue;
        if (chat == null) {
            return 0;
        }
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = qh7.l1(chat);
        if (num2 != null) {
            longValue = num.intValue();
        } else {
            longValue = (int) l.longValue();
        }
        tL_messages_getDiscussionMessage.msg_id = longValue;
        return ConnectionsManager.getInstance(i).sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.C1;
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i4 = i;
                final TLRPC.Chat chat2 = chat;
                final Long l2 = l;
                final Integer num4 = num2;
                final Integer num5 = num;
                final Runnable runnable2 = runnable;
                final String str3 = str;
                final Integer num6 = num3;
                final byte[] bArr2 = bArr;
                final int i5 = i2;
                final int i6 = i3;
                final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = tL_messages_getDiscussionMessage;
                final uh5 uh5Var2 = uh5Var;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.w46.run():void");
                    }
                });
            }
        });
    }

    @Override
    public final void e(int[] iArr) {
    }
}
