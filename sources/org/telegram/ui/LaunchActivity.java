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
import java.util.WeakHashMap;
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
public class LaunchActivity extends pi0 implements wv5, r18, vo3 {
    public static final String G1 = UUID.randomUUID().toString();
    public static final Pattern H1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean I1;
    public static int J1;
    public static boolean K1;
    public static LaunchActivity L1;
    public static Pattern M1;
    public static zt N1;
    public static LaunchActivity O1;
    public d01 A0;
    public boolean A1;
    public tw3 B0;
    public long B1;
    public oe8 C0;
    public int[] C1;
    public ValueAnimator D1;
    public v2c E0;
    public qxb E1;
    public sm0 F0;
    public int F1;
    public ee H0;
    public View I0;
    public ee J0;
    public boolean K0;
    public HashMap L0;
    public HashMap M0;
    public Intent N0;
    public boolean O0;
    public boolean P0;
    public boolean Q0;
    public boolean R0;
    public String S0;
    public String T0;
    public boolean U;
    public TLRPC.TL_wallPaper U0;
    public String V;
    public i6c V0;
    public String W;
    public TLRPC.TL_theme W0;
    public CharSequence X;
    public boolean X0;
    public ArrayList Y;
    public ee Y0;
    public ArrayList Z;
    public ArrayList a0;
    public boolean a1;
    public Uri b0;
    public nla b1;
    public String c0;
    public rz3 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public w84 h1;
    public vk i1;
    public and j1;
    public hf5 k0;
    public boolean k1;
    public ArrayList l0;
    public oz4 l1;
    public ArrayList m0;
    public xd6 m1;
    public String n0;
    public yd6 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public zpa p1;
    public l9c q0;
    public zpa q1;
    public d61 r0;
    public ActionBarLayout s0;
    public ed6 s1;
    public ActionBarLayout t0;
    public di2 t1;
    public ActionBarLayout u0;
    public boolean u1;
    public zd6 v0;
    public Runnable v1;
    public FrameLayout w0;
    public ViewGroup w1;
    public bb1 x0;
    public final g98 x1;
    public la6 y0;
    public ee y1;
    public vd6 z0;
    public ee z1;
    public final ArrayList T = new ArrayList();
    public final ArrayList h0 = new ArrayList();
    public final ArrayList i0 = new ArrayList();
    public final ArrayList j0 = new ArrayList();
    public final ArrayList D0 = new ArrayList();
    public final ArrayList G0 = new ArrayList();
    public boolean Z0 = false;
    public final ArrayList d1 = new ArrayList();
    public final SparseIntArray e1 = new SparseIntArray();
    public int f1 = 5934;
    public final td6 g1 = new Object();
    public boolean r1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.x1 = new g98(this);
        this.F1 = 0;
    }

    public static void C0(k5 k5Var, bp3 bp3Var, CharSequence charSequence, long j, ug7 ug7Var, long j2, boolean z, int i, int i2) {
        boolean z2;
        cwa cwaVar;
        cwa cwaVar2;
        int i3 = k5Var.a;
        if (bp3Var != null && (cwaVar2 = bp3Var.L2) != null && !cwaVar2.n) {
            z2 = false;
        } else {
            z2 = true;
        }
        TLRPC.WebPage webPage = null;
        if (z2 && bp3Var != null && (cwaVar = bp3Var.L2) != null) {
            webPage = cwaVar.getLoadedWebPage();
        }
        TLRPC.WebPage webPage2 = webPage;
        if (!TextUtils.isEmpty(charSequence)) {
            if (webPage2 == null && z2) {
                noa.Z(k5Var, charSequence, j, j2, z, i, i2);
                return;
            }
            CharSequence G = noa.G(charSequence);
            if (G != null && G.length() != 0) {
                CharSequence[] charSequenceArr = {G};
                noa.B(i3).q0(loa.b(charSequenceArr[0].toString(), j, ug7Var, ug7Var, webPage2, z2, l47.d0(i3).Y(charSequenceArr, true, true), null, null, z, i, i2, null, false));
            }
        }
    }

    public static void E(int i) {
        LaunchActivity launchActivity = O1;
        if (launchActivity != null) {
            launchActivity.D(i);
        }
    }

    public static void G0(LaunchActivity launchActivity, int i, TLRPC.TL_attachMenuBot tL_attachMenuBot, String str, boolean z) {
        String E1;
        org.telegram.ui.ActionBar.e Q = Q();
        if (Q != null) {
            long j = tL_attachMenuBot.bot_id;
            tkd b = tkd.b(i, j, j, tL_attachMenuBot.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.O() != null && launchActivity.O().l(b) != null) {
                return;
            }
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(tL_attachMenuBot.bot_id));
            if (X1 == null) {
                E1 = null;
            } else {
                E1 = ep7.s1(i).E1(X1.restriction_reason);
            }
            if (!TextUtils.isEmpty(E1)) {
                ep7.s1(i);
                ep7.g5(E1, Q);
                return;
            }
            ty0 ty0Var = new ty0(launchActivity, Q.getResourceProvider());
            ty0Var.F0 = false;
            ty0Var.B(z);
            ty0Var.p0 = launchActivity;
            ty0Var.x(Q, b);
            ty0Var.show();
        }
    }

    public static void K() {
        m84 m84Var;
        ArrayList<uh0> arrayList;
        org.telegram.ui.ActionBar.e S = S();
        if (S != null) {
            if (S.getParentLayout() instanceof ActionBarLayout) {
                m84Var = ((ActionBarLayout) S.getParentLayout()).u();
            } else {
                m84Var = null;
            }
            if (m84Var != null && (arrayList = m84Var.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    m84Var.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<uh0> arrayList2 = S.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    S.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = ty0.e1.iterator();
            while (it.hasNext()) {
                arrayList3.add((ty0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((ty0) obj).m(true);
            }
        }
    }

    public static org.telegram.ui.ActionBar.e M() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.q();
        }
        LaunchActivity launchActivity = L1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((ActionBarLayout) ((aw5) y40.g(1, L1.T))).q();
        }
        LaunchActivity launchActivity2 = L1;
        if (launchActivity2 != null && launchActivity2.N() != null) {
            return ((ActionBarLayout) L1.N()).q();
        }
        return null;
    }

    public static org.telegram.ui.ActionBar.e Q() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.getLastFragment();
        }
        LaunchActivity launchActivity = L1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((aw5) y40.g(1, L1.T)).getLastFragment();
        }
        LaunchActivity launchActivity2 = L1;
        if (launchActivity2 != null && launchActivity2.N() != null) {
            return L1.N().getLastFragment();
        }
        return null;
    }

    public static org.telegram.ui.ActionBar.e S() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.getSafeLastFragment();
        }
        LaunchActivity launchActivity = L1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((aw5) y40.g(1, L1.T)).getSafeLastFragment();
        }
        LaunchActivity launchActivity2 = L1;
        if (launchActivity2 != null && launchActivity2.N() != null) {
            return L1.N().getSafeLastFragment();
        }
        return null;
    }

    public static String T(int i, String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        if (str2 == null) {
            return on6.M0(i, str);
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
            Pattern pattern = M1;
            if (pattern == null) {
                pattern = Pattern.compile("^\\??(?:(\\d+)[dD])?(?:(\\d+)h)?(?:(\\d+)[mM])?(?:(\\d+)[sS])?$");
                M1 = pattern;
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
                        pj4.g(e, true);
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
        qxb qxbVar;
        LaunchActivity launchActivity = L1;
        if (launchActivity != null && (decorView = launchActivity.getWindow().getDecorView()) != null) {
            if (Build.VERSION.SDK_INT >= 33 && ((qxbVar = launchActivity.E1) == null || ((View) qxbVar.a) != decorView)) {
                launchActivity.E1 = new qxb(decorView);
            }
            qxb qxbVar2 = launchActivity.E1;
            if (qxbVar2 != null) {
                View view = (View) qxbVar2.a;
                ArrayList arrayList = qxbVar2.b;
                if (arrayList.size() < 7) {
                    float max = (Math.max(Math.max(cff.a(0.0f, 0.0f, f, f2), cff.a(view.getWidth(), 0.0f, f, f2)), Math.max(cff.a(0.0f, view.getHeight(), f, f2), cff.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (cm.p * 1200.0f);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                    pxb pxbVar = new pxb(f, f2, f3);
                    ofFloat.addUpdateListener(new umb(qxbVar2, pxbVar, (byte) 1));
                    ofFloat.addListener(new sf8(qxbVar2, pxbVar, (byte) 21));
                    ofFloat.setInterpolator(i83.g);
                    ofFloat.setDuration(max * 1000.0f);
                    arrayList.add(pxbVar);
                    qxbVar2.i();
                    ofFloat.start();
                }
            }
        }
    }

    public static ae6 c0() {
        LaunchActivity launchActivity = L1;
        if (launchActivity != null) {
            return new ae6(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        hj0 hj0Var;
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = g31.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        kj0 e = kj0.e();
        String str = e.a;
        if (str != null && (i = e.b) != 0) {
            hj0Var = new hj0(str, i, e.c);
        } else {
            hj0Var = null;
        }
        boolean z3 = this.r1;
        this.r1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        hm7 hm7Var = new hm7(this, z3, hj0Var, (byte) 27);
        ((ApplicationLoaderImpl) aVar).getClass();
        kj0.e().a(hm7Var, z);
    }

    public final void A0(android.net.Uri r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.A0(android.net.Uri):void");
    }

    public final void B() {
        if (this.S == ztc.w0 && this.p1 != null) {
            return;
        }
        zpa zpaVar = this.p1;
        if (zpaVar != null) {
            zpaVar.a();
            this.p1 = null;
        }
        int i = ztc.w0;
        this.S = i;
        zpa zpaVar2 = new zpa(v18.f(i), this);
        zpaVar2.c(v18.q3);
        zpaVar2.c(v18.J2);
        zpaVar2.c(v18.l0);
        zpaVar2.c(v18.b5);
        zpaVar2.c(v18.V1);
        zpaVar2.c(v18.O0);
        zpaVar2.c(v18.T0);
        zpaVar2.c(v18.e1);
        zpaVar2.c(v18.P);
        zpaVar2.c(v18.P0);
        zpaVar2.c(v18.a2);
        zpaVar2.c(v18.b2);
        zpaVar2.c(v18.x1);
        zpaVar2.c(v18.x2);
        zpaVar2.c(v18.z1);
        zpaVar2.c(v18.n5);
        zpaVar2.c(v18.k5);
        zpaVar2.c(v18.w5);
        zpaVar2.c(v18.V5);
        this.p1 = zpaVar2;
    }

    public final void B0(final int r66, final java.lang.String r67, final java.lang.String r68, final java.lang.String r69, final java.lang.String r70, final java.lang.String r71, final java.lang.String r72, final java.lang.String r73, final java.lang.String r74, final java.lang.String r75, final java.lang.String r76, final java.lang.String r77, final java.lang.String r78, final boolean r79, final java.lang.Integer r80, final java.lang.Long r81, final java.lang.Long r82, final java.lang.Integer r83, final java.lang.String r84, final java.util.HashMap r85, final java.lang.String r86, final java.lang.String r87, final java.lang.String r88, final java.lang.String r89, final org.telegram.tgnet.TLRPC.TL_wallPaper r90, final java.lang.String r91, final java.lang.String r92, final java.lang.String r93, final java.lang.String r94, final boolean r95, final java.lang.String r96, final int r97, final int r98, final java.lang.String r99, final java.lang.String r100, final java.lang.String r101, final java.lang.String r102, final java.lang.String r103, final defpackage.k21 r104, final boolean r105, final int r106, final boolean r107, final int r108, final int r109, final java.lang.String r110, final java.lang.String r111, final boolean r112, final java.lang.String r113, final boolean r114, final boolean r115, final boolean r116, final boolean r117, final boolean r118, final java.lang.String r119, final java.lang.Integer r120, final boolean r121, final byte[] r122) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.B0(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.String, java.util.HashMap, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$TL_wallPaper, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, k21, boolean, int, boolean, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.String, java.lang.Integer, boolean, byte[]):void");
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            oz4 oz4Var = this.l1;
            if (oz4Var == null && hwa.o) {
                oz4Var = oz4.a(this, this.y0);
                this.l1 = oz4Var;
            }
            if (oz4Var != null && !hwa.o) {
                oz4Var.b();
                this.l1 = null;
            }
        }
    }

    public final void D(int i) {
        O1 = this;
        Set set = n80.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - hwa.G) >= 86400) {
            hwa.G = currentTimeMillis;
            Utilities.f.b(new ce(currentTimeMillis, kj4.k(4), (byte) 6));
        }
        if (g31.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - hwa.H) >= 3600) {
                hwa.H = currentTimeMillis2;
                Utilities.f.b(new cy0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT >= 26 && i == 0) || this.A1) {
            return;
        }
        Utilities.e.c(new jy1(this, i, (byte) 2), 2000L);
    }

    public final void D0(int i) {
        this.B0.setInternalNavigationBarColor(i);
        vz0 O = O();
        if (O != null) {
            O.setNavigationBarColor(i);
        }
    }

    public final void E0() {
        ViewGroup view;
        int i;
        int indexOfChild = this.B0.indexOfChild(this.v0);
        tw3 tw3Var = this.B0;
        if (indexOfChild != -1) {
            view = this.v0;
        } else {
            view = this.s0.getView();
        }
        int indexOfChild2 = tw3Var.indexOfChild(view);
        if (indexOfChild2 != -1) {
            this.B0.removeViewAt(indexOfChild2);
        }
        if (cm.R1()) {
            getWindow().setSoftInputMode(16);
            zd6 zd6Var = new zd6(this, this);
            this.v0 = zd6Var;
            tw3 tw3Var2 = this.B0;
            if (indexOfChild2 != -1) {
                tw3Var2.addView(zd6Var, indexOfChild2, zdf.c(-1.0f, -1));
            } else {
                tw3Var2.addView(zd6Var, zdf.c(-1.0f, -1));
            }
            bb1 bb1Var = new bb1(this, null);
            this.x0 = bb1Var;
            bb1Var.setOccupyStatusBar(false);
            this.x0.O(j6c.p0());
            this.v0.addView(this.x0, zdf.w(-1, -1));
            ViewGroup viewGroup = (ViewGroup) this.s0.getView().getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.s0.getView());
            }
            this.v0.addView(this.s0.getView());
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.u0 = actionBarLayout;
            actionBarLayout.X0 = true;
            actionBarLayout.setFragmentStack(this.j0);
            this.u0.setDelegate(this);
            this.v0.addView(this.u0.getView());
            FrameLayout frameLayout = new FrameLayout(this);
            this.w0 = frameLayout;
            ArrayList arrayList = this.i0;
            int i2 = 8;
            if (arrayList.isEmpty()) {
                i = 8;
            } else {
                i = 0;
            }
            frameLayout.setVisibility(i);
            this.w0.setBackgroundColor(1056964608);
            this.v0.addView(this.w0);
            this.w0.setOnTouchListener(new c7(this, (byte) 8));
            this.w0.setOnClickListener(new p20((byte) 9));
            ActionBarLayout actionBarLayout2 = new ActionBarLayout(this, false);
            this.t0 = actionBarLayout2;
            actionBarLayout2.W0 = true;
            actionBarLayout2.setRemoveActionBarExtraHeight(true);
            this.t0.setBackgroundView(this.w0);
            this.t0.setUseAlphaAnimations(true);
            this.t0.setFragmentStack(arrayList);
            this.t0.setDelegate(this);
            this.t0.setDrawerLayoutContainer(this.B0);
            ViewGroup view2 = this.t0.getView();
            if (!arrayList.isEmpty()) {
                i2 = 0;
            }
            view2.setVisibility(i2);
            this.v0.addView(view2);
        } else {
            ViewGroup viewGroup2 = (ViewGroup) this.s0.getView().getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.s0.getView());
            }
            this.s0.setFragmentStack(this.h0);
            tw3 tw3Var3 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild2 != -1) {
                tw3Var3.addView(actionBarLayout3.getView(), indexOfChild2, new ViewGroup.LayoutParams(-1, -1));
            } else {
                tw3Var3.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        q8f.a(this, hwa.t1, false);
    }

    public final void F() {
        int i;
        boolean z;
        if (cm.R1() && this.u0 != null) {
            Boolean bool = cm.L;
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
            if (!cm.E && (!cm.Q1() || getResources().getConfiguration().orientation == 2)) {
                this.Q0 = false;
                List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    while (1 < fragmentStack.size()) {
                        org.telegram.ui.ActionBar.e eVar = fragmentStack.get(1);
                        if (eVar instanceof zw1) {
                            zw1 zw1Var = (zw1) eVar;
                            zw1Var.p5 = true;
                            zw1Var.q5 = true;
                        }
                        eVar.onPause();
                        eVar.onFragmentDestroy();
                        eVar.setParentLayout(null);
                        fragmentStack.remove(eVar);
                        this.u0.b(-1, eVar);
                    }
                    oe8 oe8Var = this.C0;
                    if (oe8Var == null || oe8Var.b.getVisibility() != 0) {
                        this.s0.V(true, true);
                        this.u0.V(true, true);
                    }
                }
                ViewGroup view = this.u0.getView();
                if (this.u0.getFragmentStack().isEmpty()) {
                    i = 8;
                } else {
                    i = 0;
                }
                view.setVisibility(i);
                bb1 bb1Var = this.x0;
                if (!this.u0.getFragmentStack().isEmpty()) {
                    i2 = 8;
                }
                bb1Var.setVisibility(i2);
                return;
            }
            this.Q0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = this.u0.getFragmentStack();
            if (!fragmentStack2.isEmpty()) {
                while (fragmentStack2.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar2 = fragmentStack2.get(0);
                    if (eVar2 instanceof zw1) {
                        zw1 zw1Var2 = (zw1) eVar2;
                        zw1Var2.p5 = true;
                        zw1Var2.q5 = true;
                    }
                    eVar2.onPause();
                    eVar2.onFragmentDestroy();
                    eVar2.setParentLayout(null);
                    fragmentStack2.remove(eVar2);
                    this.s0.b(-1, eVar2);
                }
                oe8 oe8Var2 = this.C0;
                if (oe8Var2 == null || oe8Var2.b.getVisibility() != 0) {
                    this.s0.V(true, true);
                }
            }
            this.u0.getView().setVisibility(8);
            bb1 bb1Var2 = this.x0;
            if (!this.s0.getFragmentStack().isEmpty()) {
                i2 = 8;
            }
            bb1Var2.setVisibility(i2);
        }
    }

    public final ee F0(AlertDialog$Builder alertDialog$Builder) {
        try {
            ee o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new cg(this, o, (byte) 10));
            this.G0.add(o);
            return o;
        } catch (Exception e) {
            pj4.g(e, true);
            return null;
        }
    }

    public final void G(boolean z, boolean z2, boolean z3) {
        org.telegram.ui.ActionBar.e eVar;
        int v0;
        xw1 xw1Var;
        boolean z4;
        ArrayList arrayList = this.h0;
        boolean z5 = true;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) y40.g(1, arrayList);
        } else {
            eVar = null;
        }
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            if (arrayList.size() > 1) {
                eVar = (org.telegram.ui.ActionBar.e) y40.g(2, arrayList);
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
                    if (actionBarLayout.u() != null && actionBarLayout.u().getLastSheet() != null) {
                        uh0 lastSheet = actionBarLayout.u().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.f();
                        }
                    } else {
                        ArrayList<uh0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            uh0 uh0Var = (uh0) y40.g(1, eVar.sheetsStack);
                            if (uh0Var.s()) {
                                z4 = uh0Var.f();
                            }
                        }
                    }
                }
            } else {
                z4 = lq2.h(j6c.v0(null, j6c.m8, true)) > 0.699999988079071d;
            }
            cm.n3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            if (eVar != null && z) {
                v0 = eVar.getNavigationBarColor();
            } else {
                v0 = j6c.v0(null, j6c.U6, true);
            }
            if (eVar instanceof zw1) {
                zw1 zw1Var = (zw1) eVar;
                if (!zw1Var.Jc || (zw1Var.w.s != 1 && ((xw1Var = zw1Var.Ka) == null || !xw1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (O() != null && O().L > 0) {
                c = 0;
            }
            if (this.s0.u() != null) {
                m84 u = this.s0.u();
                if (u.sheetsStack != null) {
                    for (int i = 0; i < u.sheetsStack.size(); i++) {
                        uh0 uh0Var2 = u.sheetsStack.get(i);
                        if (uh0Var2.w()) {
                            v0 = uh0Var2.e(v0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = ty0.e1.iterator();
            while (it.hasNext()) {
                v0 = ((ty0) it.next()).e(v0);
                c = 0;
            }
            D0(v0);
            if ((c != 0 || cm.B(v0) < 0.721f) && c != 1) {
                z5 = false;
            }
            cm.k3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    public final void H(boolean z) {
        bg2 bg2Var;
        long j;
        boolean z2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z3 = false;
        if (sharedInstance != null && (bg2Var = sharedInstance.groupCall) != null) {
            boolean z4 = this.p0;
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
                j = ztc.h(this.S).n;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) bg2Var.d.f(j);
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && groupCallParticipant.raise_hand_rating != 0) {
                z3 = true;
            }
            this.p0 = z3;
            if (!z && z4 && !z3 && !z2 && rk5.r5 == null) {
                M0(38);
                return;
            }
            return;
        }
        this.p0 = false;
    }

    public final void H0(u05 u05Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.i0;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) y40.g(1, arrayList);
        } else {
            ArrayList arrayList2 = this.j0;
            if (!arrayList2.isEmpty()) {
                eVar = (org.telegram.ui.ActionBar.e) y40.g(1, arrayList2);
            } else {
                ArrayList arrayList3 = this.h0;
                if (!arrayList3.isEmpty()) {
                    eVar = (org.telegram.ui.ActionBar.e) y40.g(1, arrayList3);
                } else {
                    eVar = null;
                }
            }
        }
        if (d51.a(eVar)) {
            u05Var.a(d51.b0(eVar)).j();
        }
    }

    @Override
    public final boolean I() {
        ArrayList arrayList = this.Y;
        if ((arrayList != null && arrayList.size() == 1) || this.V != null) {
            return true;
        }
        return false;
    }

    public final void I0() {
        String str;
        String str2;
        byte b;
        ln6 ln6Var;
        if (ztc.h(this.S).o()) {
            try {
                if (!this.K0 && !org.telegram.messenger.a.x) {
                    String string = ep7.e1().getString("language_showed2", "");
                    final String str3 = ep7.s1(this.S).y3;
                    if (string.equals(str3)) {
                        if (g31.a) {
                            pj4.b("alert already showed for ".concat(string));
                            return;
                        }
                        return;
                    }
                    final ln6[] ln6VarArr = new ln6[2];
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
                        if (i < on6.D0().J.size()) {
                            ln6 ln6Var2 = (ln6) on6.D0().J.get(i);
                            b = b2;
                            if (ln6Var2.c.equals("en")) {
                                ln6VarArr[b] = ln6Var2;
                            }
                            if (ln6Var2.c.replace("_", "-").equals(str3) || ln6Var2.c.equals(str) || ln6Var2.c.equals(str2)) {
                                ln6VarArr[1] = ln6Var2;
                            }
                            if (ln6VarArr[b] != null && ln6VarArr[1] != null) {
                                break;
                            }
                            i++;
                            b2 = b;
                        } else {
                            b = b2;
                            break;
                        }
                    }
                    ln6 ln6Var3 = ln6VarArr[b];
                    if (ln6Var3 != null && (ln6Var = ln6VarArr[1]) != null && ln6Var3 != ln6Var) {
                        if (g31.a) {
                            pj4.b("show lang alert for " + ln6VarArr[b].b() + " and " + ln6VarArr[1].b());
                        }
                        this.L0 = null;
                        this.M0 = null;
                        this.K0 = true;
                        TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                        tL_langpack_getStrings.lang_code = ln6VarArr[1].c();
                        tL_langpack_getStrings.keys.add("English");
                        tL_langpack_getStrings.keys.add("ChooseYourLanguage");
                        tL_langpack_getStrings.keys.add("ChooseYourLanguageOther");
                        tL_langpack_getStrings.keys.add("ChangeLanguageLater");
                        final byte b3 = b;
                        ConnectionsManager.getInstance(this.S).sendRequest(tL_langpack_getStrings, new RequestDelegate(this) {
                            public final LaunchActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                int i2 = 0;
                                switch (b3) {
                                    case 0:
                                        String str4 = LaunchActivity.G1;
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
                                        final ln6[] ln6VarArr2 = ln6VarArr;
                                        final String str5 = str3;
                                        cm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str6 = str5;
                                                ln6[] ln6VarArr3 = ln6VarArr2;
                                                HashMap hashMap2 = hashMap;
                                                LaunchActivity launchActivity2 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str7 = LaunchActivity.G1;
                                                        launchActivity2.M0 = hashMap2;
                                                        if (launchActivity2.L0 != null) {
                                                            launchActivity2.J0(ln6VarArr3[1], ln6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.G1;
                                                        launchActivity2.L0 = hashMap2;
                                                        if (launchActivity2.M0 != null) {
                                                            launchActivity2.J0(ln6VarArr3[1], ln6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        String str6 = LaunchActivity.G1;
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
                                        final ln6[] ln6VarArr3 = ln6VarArr;
                                        final String str7 = str3;
                                        cm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                ln6[] ln6VarArr32 = ln6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.G1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.J0(ln6VarArr32[1], ln6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.G1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.J0(ln6VarArr32[1], ln6VarArr32[0], str62);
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
                        tL_langpack_getStrings2.lang_code = ln6VarArr[b3].c();
                        tL_langpack_getStrings2.keys.add("English");
                        tL_langpack_getStrings2.keys.add("ChooseYourLanguage");
                        tL_langpack_getStrings2.keys.add("ChooseYourLanguageOther");
                        tL_langpack_getStrings2.keys.add("ChangeLanguageLater");
                        ConnectionsManager.getInstance(this.S).sendRequest(tL_langpack_getStrings2, new RequestDelegate(this) {
                            public final LaunchActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                int i2 = 0;
                                switch (b3) {
                                    case 0:
                                        String str4 = LaunchActivity.G1;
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
                                        final ln6[] ln6VarArr2 = ln6VarArr;
                                        final String str5 = str3;
                                        cm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str5;
                                                ln6[] ln6VarArr32 = ln6VarArr2;
                                                HashMap hashMap22 = hashMap;
                                                LaunchActivity launchActivity22 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.G1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.J0(ln6VarArr32[1], ln6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.G1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.J0(ln6VarArr32[1], ln6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        String str6 = LaunchActivity.G1;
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
                                        final ln6[] ln6VarArr3 = ln6VarArr;
                                        final String str7 = str3;
                                        cm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                ln6[] ln6VarArr32 = ln6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.G1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.J0(ln6VarArr32[1], ln6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.G1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.J0(ln6VarArr32[1], ln6VarArr32[0], str62);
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
                pj4.g(e, true);
            }
        }
    }

    public final void J() {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((org.telegram.ui.ActionBar.e) obj).onFragmentDestroy();
        }
        arrayList.clear();
        if (cm.R1()) {
            ArrayList arrayList2 = this.i0;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                ((org.telegram.ui.ActionBar.e) obj2).onFragmentDestroy();
            }
            arrayList2.clear();
            ArrayList arrayList3 = this.j0;
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                ((org.telegram.ui.ActionBar.e) obj3).onFragmentDestroy();
            }
            arrayList3.clear();
        }
    }

    public final void J0(defpackage.ln6 r18, defpackage.ln6 r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.J0(ln6, ln6, java.lang.String):void");
    }

    public final void K0(boolean z, boolean z2, int i, int i2, pi3 pi3Var) {
        if (this.B0 != null && !isFinishing()) {
            if (this.C0 == null) {
                this.C0 = new oe8(this);
            }
            hwa.w = true;
            int i3 = 0;
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
                PhotoViewer.q0().A(false, true);
            } else if (o.F() && o.u().Z) {
                o.u().l(false, true);
            }
            qtb.w();
            ug7 ug7Var = MediaController.x().y0;
            if (ug7Var != null && ug7Var.l4()) {
                MediaController.x().l(true, true, false, false);
            }
            this.C0.show();
            ne8 ne8Var = this.C0.b;
            ArrayList arrayList = this.D0;
            arrayList.isEmpty();
            ne8Var.m(z2, i, i2, new xb6(this, pi3Var, (byte) 4));
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                me8 me8Var = (me8) arrayList.get(i4);
                if (z) {
                    arrayList.size();
                }
                me8Var.m(z2, i, i2, null);
            }
            hwa.B = true;
            le leVar = new le(this, (byte) 4);
            this.C0.b.setDelegate(leVar);
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((me8) obj).setDelegate(leVar);
            }
            try {
                t38.n(ztc.w0).Y();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final java.util.ArrayList L(java.lang.String r18, java.lang.String r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.L(java.lang.String, java.lang.String):java.util.ArrayList");
    }

    public final void L0(int i, TLRPC.TL_help_termsOfService tL_help_termsOfService) {
        if (this.E0 == null) {
            final ?? frameLayout = new FrameLayout(this);
            m7c.h(j6c.X5, null, frameLayout);
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(2131231653);
            linearLayout.addView(imageView, zdf.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = j6c.A6;
            nk4.w(textView, i2, null, 1, 17.0f);
            textView.setText(on6.M0(2131746390, null));
            linearLayout.addView(textView, zdf.t(-2, -2, 3, 0, 20, 0, 0));
            mi6 mi6Var = new mi6(this, null);
            frameLayout.a = mi6Var;
            m7c.X(mi6Var, i2, null);
            m7c.G(mi6Var, j6c.D6, null);
            mi6Var.setTextSize(1, 15.0f);
            mi6Var.setOnLinkPressListener(new t09(frameLayout, (byte) 1));
            mi6Var.setGravity(51);
            mi6Var.setLineSpacing(cm.M(2.0f), 1.0f);
            linearLayout.addView(mi6Var, zdf.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            frameLayout.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            frameLayout.addView(scrollView, zdf.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            frameLayout.addView(linearLayout2, zdf.e(-1, -2, 80));
            f71 f71Var = new f71(null, this, true);
            f71Var.e();
            f71Var.setRoundRadius(24);
            f71Var.i(on6.M0(2131751563, null), false, true);
            linearLayout2.addView(f71Var, zdf.m(1.0f, 0, 48, 0, 8, 0));
            f71Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    v2c v2cVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = on6.M0(2131743718, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            alertDialog$Builder.j(on6.M0(2131751561, null), new t2c(v2cVar, (byte) 0));
                            alertDialog$Builder.g(on6.M0(2131753742, null), null);
                            eeVar.X = on6.M0(2131743497, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (v2cVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = on6.M0(2131743500, null);
                                ee eeVar2 = alertDialog$Builder2.a;
                                eeVar2.V = M02;
                                alertDialog$Builder2.j(on6.M0(2131754291, null), new t2c(v2cVar, (byte) 1));
                                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                eeVar2.X = on6.a0("TosAgeText", null, 2131743501, on6.G(v2cVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            v2cVar.a();
                            return;
                    }
                }
            });
            f71 f71Var2 = new f71(null, this, true);
            f71Var2.setRoundRadius(24);
            f71Var2.i(on6.M0(2131754712, null), false, true);
            linearLayout2.addView(f71Var2, zdf.m(1.0f, 0, 48, 8, 0, 0));
            f71Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    v2c v2cVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = on6.M0(2131743718, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            alertDialog$Builder.j(on6.M0(2131751561, null), new t2c(v2cVar, (byte) 0));
                            alertDialog$Builder.g(on6.M0(2131753742, null), null);
                            eeVar.X = on6.M0(2131743497, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (v2cVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = on6.M0(2131743500, null);
                                ee eeVar2 = alertDialog$Builder2.a;
                                eeVar2.V = M02;
                                alertDialog$Builder2.j(on6.M0(2131754291, null), new t2c(v2cVar, (byte) 1));
                                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                eeVar2.X = on6.a0("TosAgeText", null, 2131743501, on6.G(v2cVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            v2cVar.a();
                            return;
                    }
                }
            });
            View view = new View(this);
            m7c.h(j6c.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            frameLayout.addView(view, layoutParams);
            ou ouVar = new ou((Object) frameLayout, linearLayout2, layoutParams, view, (byte) 26);
            WeakHashMap weakHashMap = c2d.a;
            u1d.i(frameLayout, ouVar);
            this.E0 = frameLayout;
            frameLayout.setAlpha(0.0f);
            this.B0.addView(this.E0, zdf.c(-1.0f, -1));
            this.E0.setDelegate(new od6(this));
        }
        TLRPC.TL_help_termsOfService tL_help_termsOfService2 = ztc.h(i).d0;
        if (tL_help_termsOfService2 != tL_help_termsOfService && (tL_help_termsOfService2 == null || !tL_help_termsOfService2.id.data.equals(tL_help_termsOfService.id.data))) {
            ztc.h(i).d0 = tL_help_termsOfService;
            ztc.h(i).u(false);
        }
        v2c v2cVar = this.E0;
        if (v2cVar.getVisibility() != 0) {
            v2cVar.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_termsOfService.text);
        ug7.b(spannableStringBuilder, tL_help_termsOfService.entities, false, false, false, false, 0);
        int M = cm.M(10.0f);
        int M2 = cm.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        i31 i31Var = new i31(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(i31Var, i4, i5, 33);
                    }
                }
            }
        }
        v2cVar.a.setText(spannableStringBuilder);
        v2cVar.c = tL_help_termsOfService;
        v2cVar.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(cm.F).setListener(null).start();
    }

    public final void M0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !this.h0.isEmpty() && sharedInstance.groupCall != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            if (eVar instanceof iv6) {
                eVar = ((iv6) eVar).j0();
            }
            UndoView undoView = null;
            if (eVar instanceof zw1) {
                zw1 zw1Var = (zw1) eVar;
                if (chat != null && zw1Var.a() == (-chat.id)) {
                    chat = null;
                }
                zw1Var.o6();
                undoView = zw1Var.Q3;
            } else if (eVar instanceof bp3) {
                undoView = ((bp3) eVar).D3();
            } else if (eVar instanceof ProfileActivity) {
                undoView = ((ProfileActivity) eVar).P;
            }
            if (undoView != null) {
                undoView.m(0L, chat, i);
            }
            if (i == 38 && VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().playAllowTalkSound();
            }
        }
    }

    public final aw5 N() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        if (!arrayList.isEmpty()) {
            return (aw5) y40.g(1, arrayList);
        }
        return actionBarLayout;
    }

    public final void N0(int i) {
        O0(i, new wd5((byte) 21));
    }

    public final vz0 O() {
        ActionBarLayout actionBarLayout = this.u0;
        if (actionBarLayout != null && actionBarLayout.getBottomSheetTabs() != null) {
            return this.u0.getBottomSheetTabs();
        }
        ActionBarLayout actionBarLayout2 = this.s0;
        if (actionBarLayout2 != null && actionBarLayout2.getBottomSheetTabs() != null) {
            return this.s0.getBottomSheetTabs();
        }
        return null;
    }

    public final void O0(int i, h35 h35Var) {
        if (i != ztc.w0 && ztc.q(i)) {
            this.o1 = true;
            ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
            ztc.w0 = i;
            ztc.h(0).u(false);
            B();
            v18.e().k(v18.h4, Integer.valueOf(i));
            if (cm.R1()) {
                this.t0.Y();
                this.u0.Y();
                if (!this.Q0) {
                    if (this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                    }
                    this.u0.getView().setVisibility(8);
                }
                this.t0.getView().setVisibility(8);
            }
            this.s0.Y();
            this.s0.b(-3, (iv6) h35Var.m(null));
            this.s0.V(true, true);
            if (cm.R1()) {
                this.t0.V(true, true);
                this.u0.V(true, true);
            }
            if (!org.telegram.messenger.a.x) {
                ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
            }
            if (ztc.h(i).d0 != null) {
                L0(i, ztc.h(i).d0);
            }
            P0();
            this.o1 = false;
        }
    }

    public final org.telegram.ui.ActionBar.e P() {
        if (ut6.F1(this.S, false).getInt("currentViewNum", 0) != 0) {
            return new ut6();
        }
        return new o36();
    }

    public final void P0() {
        int i;
        String str;
        if (this.s0 != null) {
            int connectionState = ConnectionsManager.getInstance(this.S).getConnectionState();
            this.g0 = connectionState;
            sb6 sb6Var = null;
            if (connectionState == 2) {
                str = "WaitingForNetwork";
                i = 2131742730;
            } else if (connectionState == 5) {
                str = "Updating";
                i = 2131743332;
            } else if (connectionState == 4) {
                str = "ConnectingToProxyWithDots";
                i = 2131751764;
            } else if (connectionState == 1) {
                str = "Connecting";
                i = 2131751768;
            } else {
                i = 0;
                str = null;
            }
            if (connectionState == 1 || connectionState == 4) {
                sb6Var = new sb6(this, (byte) 10);
            }
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = sb6Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, sb6Var);
            }
        }
    }

    public final int R() {
        return this.h0.size();
    }

    public final boolean V(android.content.Intent r127, boolean r128, boolean r129, boolean r130, defpackage.k21 r131, boolean r132, boolean r133) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.V(android.content.Intent, boolean, boolean, boolean, k21, boolean, boolean):boolean");
    }

    public final void W() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void X(int i, TLRPC.User user, String str, k21 k21Var) {
        ep7 s1 = ep7.s1(i);
        TLRPC.TL_contacts_importNoPaidMessagesToken tL_contacts_importNoPaidMessagesToken = new TLRPC.TL_contacts_importNoPaidMessagesToken();
        tL_contacts_importNoPaidMessagesToken.user_id = s1.q1(user);
        tL_contacts_importNoPaidMessagesToken.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_contacts_importNoPaidMessagesToken, new tc((byte) 0), new bf5(this, k21Var, s1, i, user));
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.Z():void");
    }

    @Override
    public final void a(float f) {
        if (o.F() && o.u().Z) {
            o u = o.u();
            u.Q();
            o.e0(u);
            if (u.j0 != null) {
                u.y0[0].b.m1();
                u.y0[1].b.m1();
                u.j0.invalidate();
                u.u0.invalidate();
                if (f == 1.0f) {
                    u.y0[0].c.f();
                    u.y0[1].c.f();
                }
            }
        }
        if (PhotoViewer.C0()) {
            PhotoViewer.q0().G2();
        }
    }

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (cm.R1() && actionBarLayout == this.t0) {
            this.u0.V(z, z);
            this.s0.V(z, z);
        }
    }

    public final void b0() {
        aw5[] aw5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            aw5 aw5Var = aw5VarArr[i];
            if (aw5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) aw5Var).B();
            }
        }
    }

    public final boolean d0(boolean z) {
        boolean z2;
        bt4 bt4Var = q8f.a;
        if (bt4Var != null) {
            if (bt4Var.s) {
                if (z) {
                    bt4Var.c(false);
                }
            }
            return false;
        }
        oe8 oe8Var = this.C0;
        if (oe8Var != null && oe8Var.b.getVisibility() == 0) {
            if (z) {
                finish();
                return false;
            }
        } else {
            d01 d01Var = this.A0;
            if (d01Var != null && (z2 = d01Var.b0)) {
                if (z && z2) {
                    d01Var.a(false);
                    return false;
                }
            } else {
                ee eeVar = fda.L;
                if (eeVar != null) {
                    if (z) {
                        eeVar.dismiss();
                        fda.L = null;
                        return false;
                    }
                } else if (n03.g0 != null && n03.e().E) {
                    if (z) {
                        n03.e().c();
                        return false;
                    }
                } else if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    if (z) {
                        SecretMediaViewer.d().c(true, false);
                        return false;
                    }
                } else if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
                    if (z) {
                        PhotoViewer.q0().A(true, false);
                        return false;
                    }
                } else if (!o.F() || !o.u().Z) {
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
    public final void didReceivedNotification(int r23, int r24, java.lang.Object... r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final void e0() {
        HashSet hashSet;
        rz3 rz3Var = this.c1;
        if (rz3Var != null) {
            cm.r(rz3Var);
            this.c1 = null;
        }
        if (!this.U) {
            this.U = true;
            zpa zpaVar = this.p1;
            if (zpaVar != null) {
                zpaVar.a();
                this.p1 = null;
            }
            zpa zpaVar2 = this.q1;
            if (zpaVar2 != null) {
                zpaVar2.a();
                this.q1 = null;
            }
            ed6 ed6Var = this.s1;
            if (ed6Var != null && (hashSet = fk6.n) != null) {
                hashSet.remove(ed6Var);
            }
        }
    }

    public final void f0(Intent intent, k21 k21Var) {
        super.onNewIntent(intent);
        Z();
        F();
        V(intent, true, false, false, k21Var, true, false);
    }

    public final void g0() {
        if (this.c1 != null) {
            if (g31.a) {
                pj4.b("cancel lockRunnable onPasscodePause");
            }
            cm.r(this.c1);
            this.c1 = null;
        }
        if (hwa.r.length() != 0) {
            hwa.A = (int) (SystemClock.elapsedRealtime() / 1000);
            rz3 rz3Var = new rz3(this, (byte) 21);
            this.c1 = rz3Var;
            if (hwa.w) {
                cm.g3(rz3Var, 1000L);
                if (g31.a) {
                    pj4.b("schedule app lock in 1000");
                }
            } else if (hwa.x != 0) {
                if (g31.a) {
                    pj4.b("schedule app lock in " + ((hwa.x * 1000) + 1000));
                }
                cm.g3(this.c1, (hwa.x * 1000) + 1000);
            }
        } else {
            hwa.A = 0;
        }
        hwa.x();
    }

    @Override
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        boolean z;
        if (cm.R1()) {
            boolean z2 = eVar instanceof bp3;
            if (!z2 && !(eVar instanceof iv6)) {
                if ((eVar instanceof zw1) && !((zw1) eVar).a8()) {
                    if (!this.Q0) {
                        ActionBarLayout actionBarLayout2 = this.u0;
                        if (actionBarLayout != actionBarLayout2) {
                            actionBarLayout2.getView().setVisibility(0);
                            this.x0.setVisibility(8);
                            this.u0.Y();
                            this.u0.b(-1, eVar);
                            if (!this.t0.getFragmentStack().isEmpty()) {
                                while (true) {
                                    int size = this.t0.getFragmentStack().size() - 1;
                                    ActionBarLayout actionBarLayout3 = this.t0;
                                    if (size > 0) {
                                        actionBarLayout3.b0(actionBarLayout3.getFragmentStack().get(0), false);
                                    } else {
                                        actionBarLayout3.j(true, false);
                                        return false;
                                    }
                                }
                            }
                            return false;
                        }
                    } else {
                        ActionBarLayout actionBarLayout4 = this.s0;
                        if (actionBarLayout != actionBarLayout4) {
                            actionBarLayout4.b(-1, eVar);
                            if (!this.t0.getFragmentStack().isEmpty()) {
                                while (true) {
                                    int size2 = this.t0.getFragmentStack().size() - 1;
                                    ActionBarLayout actionBarLayout5 = this.t0;
                                    if (size2 > 0) {
                                        actionBarLayout5.b0(actionBarLayout5.getFragmentStack().get(0), false);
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
                    ActionBarLayout actionBarLayout6 = this.t0;
                    if (actionBarLayout != actionBarLayout6) {
                        actionBarLayout6.getView().setVisibility(0);
                        int i = 0;
                        while (true) {
                            if (i < 4) {
                                if (ztc.h(i).o()) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if ((eVar instanceof ut6) && i == -1) {
                            this.x0.setVisibility(0);
                            this.w0.setBackgroundColor(0);
                        } else {
                            this.w0.setBackgroundColor(2130706432);
                        }
                        this.t0.b(-1, eVar);
                        return false;
                    }
                }
            } else {
                if (actionBarLayout != this.s0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && z2 && !((bp3) eVar).R3()) {
                    z = false;
                }
                if (z) {
                    this.s0.Y();
                    this.s0.b(-1, eVar);
                    this.t0.Y();
                    this.t0.getView().setVisibility(8);
                    if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void h0() {
        if (this.c1 != null) {
            if (g31.a) {
                pj4.b("cancel lockRunnable onPasscodeResume");
            }
            cm.r(this.c1);
            this.c1 = null;
        }
        if (cm.q2(true)) {
            K0(true, false, -1, -1, null);
        }
        if (hwa.A != 0) {
            hwa.A = 0;
            hwa.x();
            if (g31.a) {
                pj4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    public final void i0() {
        ee eeVar = this.Y0;
        if (eeVar != null) {
            try {
                eeVar.dismiss();
            } finally {
                this.Y0 = null;
            }
        }
        this.T0 = null;
        this.U0 = null;
        this.V0 = null;
        this.S0 = null;
        this.W0 = null;
    }

    @Override
    public final boolean j() {
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(true, false);
            return true;
        } else if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
            PhotoViewer.q0().A(true, false);
            return true;
        } else if (!o.F() || !o.u().Z) {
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
        if (cm.R1()) {
            if (actionBarLayout == this.s0 && actionBarLayout.getFragmentStack().size() <= 1 && !this.o1) {
                e0();
                finish();
                return false;
            } else if (actionBarLayout == this.u0) {
                if (!this.Q0) {
                    this.x0.setVisibility(0);
                    return true;
                }
            } else if (actionBarLayout == this.t0 && this.s0.getFragmentStack().isEmpty() && this.t0.getFragmentStack().size() == 1) {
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
        ut6 ut6Var = new ut6();
        sb6 sb6Var = new sb6(this, (byte) 4);
        ut6Var.J = (byte) 3;
        ut6Var.a = 12;
        ut6Var.j0 = sb6Var;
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
                valueOf.setSpan(new b5c(obj, 0), indexOf, i, 0);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = valueOf;
            eeVar.X = on6.M0(2131751160, null);
            alertDialog$Builder.j(on6.M0(2131752523, null), new p34(this, ut6Var, (byte) 15));
            wz8.z(null, 2131752564, alertDialog$Builder, null);
            return;
        }
        t0(ut6Var);
    }

    @Override
    public final boolean l(org.telegram.ui.ActionBar.ActionBarLayout r13, defpackage.xv5 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.l(org.telegram.ui.ActionBar.ActionBarLayout, xv5):boolean");
    }

    public final void l0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num == null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            t0(lic.O0(this, bundle));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.channel = ep7.s1(this.S).h1(-j);
        tL_channels_getMessages.id.add(num);
        ConnectionsManager.getInstance(this.S).sendRequest(tL_channels_getMessages, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.G1;
                cm.f3(new yb6(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
            }
        });
    }

    public final void m0(int i, long j, TLRPC.TL_error tL_error) {
        zw1 zw1Var = new zw1(ny6.i(j, "user_id"));
        t0(zw1Var);
        cm.g3(new t46(tL_error, zw1Var, ep7.s1(i).X1(Long.valueOf(j))), 300L);
    }

    public final void n0(int i, String str, String str2, k21 k21Var) {
        if (k21Var != null) {
            k21Var.d();
        }
        ep7 s1 = ep7.s1(i);
        TLRPC.TL_contacts_importContactToken tL_contacts_importContactToken = new TLRPC.TL_contacts_importContactToken();
        tL_contacts_importContactToken.token = str;
        ConnectionsManager.getInstance(i).sendRequest(tL_contacts_importContactToken, new bw0(this, k21Var, s1, i, str2, (byte) 5));
    }

    public final void o0(int i, String str, String str2, k21 k21Var) {
        if (k21Var != null) {
            k21Var.d();
        }
        ep7 s1 = ep7.s1(i);
        s1.a2().a(str, null, new fd6(this, s1, k21Var, i, str2, (byte) 0));
    }

    @Override
    public final void onActionModeFinished(ActionMode actionMode) {
        super.onActionModeFinished(actionMode);
        if (this.o0 == actionMode) {
            this.o0 = null;
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(0);
            }
            actionBarLayout.G0 = false;
            if (cm.R1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                org.telegram.ui.ActionBar.a aVar2 = actionBarLayout2.H;
                if (aVar2 != null) {
                    aVar2.setVisibility(0);
                }
                actionBarLayout2.G0 = false;
                ActionBarLayout actionBarLayout3 = this.t0;
                org.telegram.ui.ActionBar.a aVar3 = actionBarLayout3.H;
                if (aVar3 != null) {
                    aVar3.setVisibility(0);
                }
                actionBarLayout3.G0 = false;
            }
        }
    }

    @Override
    public final void onActionModeStarted(ActionMode actionMode) {
        super.onActionModeStarted(actionMode);
        this.o0 = actionMode;
        try {
            Menu menu = actionMode.getMenu();
            if (menu != null && !this.s0.p(menu) && cm.R1() && !this.u0.p(menu)) {
                this.t0.p(menu);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.G0 = true;
            if (cm.R1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                org.telegram.ui.ActionBar.a aVar2 = actionBarLayout2.H;
                if (aVar2 != null) {
                    aVar2.setVisibility(8);
                }
                actionBarLayout2.G0 = true;
                ActionBarLayout actionBarLayout3 = this.t0;
                org.telegram.ui.ActionBar.a aVar3 = actionBarLayout3.H;
                if (aVar3 != null) {
                    aVar3.setVisibility(8);
                }
                actionBarLayout3.G0 = true;
            }
        }
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        xl8 currentPeerView;
        pp2 pp2Var;
        VoIPService sharedInstance;
        boolean z = false;
        if (hwa.r.length() != 0 && hwa.A != 0) {
            hwa.A = 0;
            if (g31.a) {
                pj4.b("reset lastPauseTime onActivityResult");
            }
            ztc.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                rk5 rk5Var = rk5.r5;
                if (rk5Var != null) {
                    rk5Var.C();
                }
                r7a r7aVar = r7a.T0;
                if (r7aVar != null) {
                    r7aVar.e();
                }
                cm.g3(new sb6(this, (byte) 6), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        String str = null;
        if (i >= 22336 && i <= 22399) {
            le5 le5Var = faf.b;
            if (le5Var != null && le5Var.e == this && le5Var.f && le5Var.g == i) {
                if (i2 != -1) {
                    str = "AUTH_CANCELED";
                }
                le5Var.c(str);
            }
        } else if (i == 520) {
            if (i2 == -1 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                VideoCapturerDevice.mediaProjectionPermissionResultData = intent;
                sharedInstance.createCaptureDevice(true);
            }
        } else if (i == 140) {
            jp6 f = jp6.f(this.S);
            if (i2 == -1) {
                z = true;
            }
            Utilities.d.b(new ytc((byte) 25, f, z));
        } else if (i == 521) {
            di2 di2Var = this.t1;
            if (di2Var != null) {
                if (i2 == -1) {
                    z = true;
                }
                di2Var.a(Boolean.valueOf(z));
                this.t1 = null;
            }
        } else {
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null && (pp2Var = themeEditorView.m) != null) {
                pp2Var.v(i, i2, intent);
            }
            ActionBarLayout actionBarLayout = this.s0;
            if (actionBarLayout != null && actionBarLayout.getFragmentStack().size() != 0) {
                org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
                eVar.onActivityResultFragment(i, i2, intent);
                if (eVar.getLastStoryViewer() != null && (currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView()) != null && i2 == -1) {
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
                                f61 f61Var = currentPeerView.m2;
                                if (f61Var != null) {
                                    f61Var.dismiss();
                                }
                                currentPeerView.U(true);
                            }
                        }
                    } else {
                        currentPeerView.d0();
                        f61 f61Var2 = currentPeerView.m2;
                        if (f61Var2 != null) {
                            f61Var2.s1.F0(i, intent, null);
                        }
                    }
                }
            }
            if (cm.R1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
                ActionBarLayout actionBarLayout3 = this.t0;
                if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
            }
            v18.e().k(v18.h5, Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
    }

    @Override
    public final void onBackPressed() {
        if (d0(true)) {
            if (cm.R1()) {
                ActionBarLayout actionBarLayout = this.t0;
                if (actionBarLayout != null && actionBarLayout.getView().getVisibility() == 0) {
                    this.t0.E();
                    return;
                }
                ActionBarLayout actionBarLayout2 = this.u0;
                if (actionBarLayout2 != null && actionBarLayout2.getView().getVisibility() == 0 && !this.u0.getFragmentStack().isEmpty()) {
                    org.telegram.ui.ActionBar.e eVar = this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1);
                    if (eVar.onBackPressed(true)) {
                        eVar.finishFragment();
                        return;
                    }
                    return;
                }
                this.s0.E();
                return;
            }
            this.s0.E();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        float f;
        int j;
        float f2;
        float f3;
        cm.v(this, configuration);
        this.x1.a();
        cm.u3(getWindow());
        super.onConfigurationChanged(configuration);
        vg3 c = vg3.c();
        ArrayList arrayList = (ArrayList) c.c;
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity == null || !cm.I1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                nt4 nt4Var = ((zt8) arrayList.get(i2)).e;
                if (nt4Var != null) {
                    boolean z = nt4Var.d;
                    if (nt4Var.k != null && !nt4Var.O) {
                        Activity activity = nt4Var.c;
                        cm.v(activity, activity.getResources().getConfiguration());
                        kt4.b = null;
                        kt4.c = null;
                        if (z) {
                            nt4Var.E = 1.0f;
                            i = nt4Var.B;
                            j = nt4Var.C;
                        } else {
                            Point point = cm.q;
                            nt4Var.E = (Math.min(point.x, point.y) - (nt4.n() * 2.0f)) / nt4Var.i();
                            i = (int) (nt4Var.i() * nt4Var.D);
                            wt8 wt8Var = nt4Var.b;
                            int V = wt8Var.V();
                            int i0 = wt8Var.i0();
                            if (V > 0 && i0 > 0) {
                                f = i0 / V;
                            } else {
                                f = 0.5625f;
                            }
                            j = (int) (((int) (nt4.j(f) * f)) * nt4Var.D);
                        }
                        if (nt4Var.B != i || nt4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = nt4Var.g;
                            nt4Var.B = i;
                            layoutParams.width = i;
                            nt4Var.C = j;
                            layoutParams.height = j;
                            nt4Var.v();
                        }
                        j7b j7bVar = nt4Var.H;
                        j7bVar.b = nt4Var.F;
                        j7bVar.c = true;
                        j7bVar.m.i = nt4.p(f2, nt4Var.B);
                        nt4Var.H.h();
                        j7b j7bVar2 = nt4Var.I;
                        j7bVar2.b = nt4Var.G;
                        j7bVar2.c = true;
                        j7bVar2.m.i = nt4.e(f3, nt4Var.C);
                        nt4Var.I.h();
                    }
                }
            }
        }
        cm.b3();
        Z();
        F();
        cm.f3(new sb6(this, (byte) 7));
        f14 f14Var = f14.Q1;
        if (f14Var != null) {
            f14Var.V(configuration);
        }
        cp0 cp0Var = cp0.n1;
        if (cp0Var != null) {
            cp0Var.V(configuration);
        }
        Drawable[] drawableArr = PhotoViewer.i9;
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
                pj4.g(e, true);
            }
        }
        if (j6c.o == 3) {
            j6c.B(false);
        }
    }

    @Override
    public final void onCreate(android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.onCreate(android.os.Bundle):void");
    }

    @Override
    public final void onDestroy() {
        oz4 oz4Var;
        ArrayList arrayList;
        la6 la6Var;
        Runnable runnable = this.v1;
        if (runnable != null) {
            runnable.run();
            this.v1 = null;
        }
        le5 le5Var = faf.b;
        if (le5Var != null && le5Var.e == this) {
            le5Var.c("AUTH_CANCELED");
            faf.b.e();
        }
        vg3 c = vg3.c();
        ArrayList arrayList2 = (ArrayList) c.c;
        if (((LaunchActivity) c.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((zt8) arrayList2.get(size)).b();
            }
            ((hzb) c.e).c();
            c.f = null;
            ((ArrayList) c.d).clear();
        }
        int i = 0;
        I1 = false;
        J1--;
        vk vkVar = this.i1;
        if (vkVar != null) {
            unregisterReceiver(vkVar);
            this.i1 = null;
        }
        if (J1 == 0) {
            if (PhotoViewer.p9 != null) {
                PhotoViewer.p9.K();
            }
            if (PhotoViewer.C0()) {
                PhotoViewer.q0().K();
            }
            if (SecretMediaViewer.e()) {
                SecretMediaViewer d = SecretMediaViewer.d();
                Runnable runnable2 = d.r1;
                if (runnable2 != null) {
                    runnable2.run();
                    d.r1 = null;
                }
                ae6 ae6Var = d.n1;
                if (ae6Var != null) {
                    ae6Var.a();
                    d.n1 = null;
                }
                v18.f(d.a).n(d, v18.v);
                v18.f(d.a).n(d, v18.n0);
                v18.f(d.a).n(d, v18.k0);
                d.s = false;
                d.P = null;
                sy5 sy5Var = d.k0;
                if (sy5Var != null) {
                    sy5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (la6Var = d.d) != null) {
                    try {
                        if (la6Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (o.F()) {
                o.u().q();
            }
            if (n03.g0 != null) {
                n03 e2 = n03.e();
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
                        pj4.g(e3, true);
                    }
                    n03.g0 = null;
                    v18.e().k(v18.m1, 8);
                }
            }
            rk5 rk5Var = rk5.r5;
            if (rk5Var != null) {
                rk5Var.C();
            }
            r7a r7aVar = r7a.T0;
            if (r7aVar != null) {
                r7aVar.e();
            }
            int i2 = j6c.a;
            f14 f14Var = f14.Q1;
            if (f14Var != null) {
                f14Var.y0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            bt4 bt4Var = q8f.a;
            if (bt4Var != null) {
                bt4Var.e.edit().putFloat("x", (float) bt4Var.c.m.i).putFloat("y", (float) bt4Var.d.m.i).commit();
            }
            q8f.a = null;
            SparseArray sparseArray = rm.r;
            if (sparseArray != null) {
                sparseArray.clear();
            }
        }
        MediaController x = MediaController.x();
        if (x.N0 == this) {
            x.N0 = null;
        }
        MediaController x2 = MediaController.x();
        if (x2.O0 == this.w1) {
            x2.O0 = null;
        }
        while (true) {
            try {
                int size2 = this.G0.size();
                arrayList = this.G0;
                if (i >= size2) {
                    break;
                }
                if (((Dialog) arrayList.get(i)).isShowing()) {
                    ((Dialog) this.G0.get(i)).dismiss();
                }
                i++;
            } catch (Exception e4) {
                pj4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            pj4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        w41.h(this.y0);
        VideoAds.dropCache();
        J();
        super.onDestroy();
        e0();
        w84 w84Var = this.h1;
        if (w84Var != null) {
            w84Var.h();
        }
        if (i3 >= 24 && (oz4Var = this.l1) != null) {
            oz4Var.b();
        }
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !hwa.B) {
            if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (o.F() && o.u().Z) {
                return super.onKeyUp(i, keyEvent);
            }
            if (cm.R1()) {
                if (this.t0.getView().getVisibility() == 0 && !this.t0.getFragmentStack().isEmpty()) {
                    this.t0.getView().onKeyUp(i, keyEvent);
                } else if (this.u0.getView().getVisibility() == 0 && !this.u0.getFragmentStack().isEmpty()) {
                    this.u0.getView().onKeyUp(i, keyEvent);
                } else {
                    this.s0.getView().onKeyUp(i, keyEvent);
                }
            } else {
                this.s0.getView().onKeyUp(i, keyEvent);
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override
    public final void onLowMemory() {
        super.onLowMemory();
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null) {
            actionBarLayout.J();
            if (cm.R1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                if (actionBarLayout2 != null) {
                    actionBarLayout2.J();
                }
                ActionBarLayout actionBarLayout3 = this.t0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.J();
                }
            }
        }
    }

    @Override
    public final void onMultiWindowModeChanged(boolean z) {
        cm.E = z;
        this.x1.a();
        F();
        super.onMultiWindowModeChanged(z);
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Z();
        F();
        V(intent, true, false, false, null, true, true);
    }

    @Override
    public final void onPause() {
        boolean z;
        VoIPService sharedInstance;
        nt4 nt4Var;
        au8 au8Var;
        super.onPause();
        K1 = false;
        amd.q(true);
        vg3 c = vg3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.b = false;
            hzb hzbVar = (hzb) c.e;
            LaunchActivity launchActivity = hzbVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && hzbVar.f == null && hzbVar.e != null && cm.I1(launchActivity)) {
                hzbVar.i(hzbVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                zt8 zt8Var = (zt8) arrayList.get(i);
                if (zt8Var.c == 1 && (nt4Var = zt8Var.e) != null && !nt4Var.h && (au8Var = nt4Var.m) != null && nt4Var.o != null && au8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = nt4Var.m.getBitmap();
                        if (bitmap != null) {
                            nt4Var.o.setImageBitmap(bitmap);
                            nt4Var.o.setVisibility(0);
                            nt4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        pj4.g(th, true);
                    }
                }
            }
        }
        v18.e().k(v18.l1, 4096);
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new cy0(this.S, (byte) 5));
        g0();
        this.s0.L();
        if (cm.R1()) {
            ActionBarLayout actionBarLayout = this.u0;
            if (actionBarLayout != null) {
                actionBarLayout.L();
            }
            ActionBarLayout actionBarLayout2 = this.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.L();
            }
        }
        oe8 oe8Var = this.C0;
        if (oe8Var != null) {
            oe8Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((me8) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
            PhotoViewer q0 = PhotoViewer.q0();
            if (q0.n2 != null) {
                q0.A(false, false);
            } else {
                b0d b0dVar = q0.J2;
                if (b0dVar != null && q0.c3) {
                    b0dVar.r0(cm.I1(q0.H));
                }
            }
        }
        qtb qtbVar = qtb.K2;
        if (qtbVar != null) {
            qtbVar.u(false);
            htb htbVar = qtbVar.g1;
            if (htbVar != null) {
                htbVar.f.u();
            }
            gtb gtbVar = qtbVar.b1;
            if (gtbVar != null) {
                gtbVar.x(0, true);
            }
        }
        a6d.a(this);
        i5d i5dVar = i5d.p1;
        if (i5dVar != null) {
            boolean isInteractive = ((PowerManager) i5dVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(i5dVar.b);
            if (!canDrawOverlays && !whf.a(i5dVar.b)) {
                z = false;
            } else {
                z = true;
            }
            if (i5dVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = i5d.p1.x0.getMeasuredHeight();
                i5d i5dVar2 = i5d.p1;
                a6d.f(i5dVar2.b, i5dVar2.a, i5dVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = i5d.p1.u0;
                if (windowInsets != null) {
                    a6d.Z = windowInsets.getSystemWindowInsetTop();
                    i5d.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (i5dVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (a6d.d() != null) {
                a6d.d().e();
            }
        } else if (a6d.d() != null) {
            a6d.d().e();
        }
        HashMap hashMap = a7b.n;
        if (hashMap != null) {
            for (a7b a7bVar : hashMap.values()) {
                z6b z6bVar = a7bVar.f;
                if (z6bVar != null) {
                    z6bVar.b = true;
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
        ((hzb) vg3.c().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((hzb) vg3.c().e).f(pictureInPictureUiState);
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (!w(i, strArr, iArr)) {
            return;
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (this.s0.getFragmentStack().size() != 0) {
            this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
        }
        if (cm.R1()) {
            if (this.u0.getFragmentStack().size() != 0) {
                this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            if (this.t0.getFragmentStack().size() != 0) {
                this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
        }
        i5d.h(iArr, i);
        qtb qtbVar = qtb.K2;
        if (qtbVar != null) {
            y93 y93Var = qtbVar.a;
            Activity activity = qtbVar.b;
            if (iArr != null && iArr.length == 1 && iArr[0] == 0) {
                z = true;
            } else {
                z = false;
            }
            if (i == 111) {
                qtbVar.w2 = !z;
                if (z && qtbVar.j0 == 0) {
                    qtbVar.E0.setCameraThumb(null);
                    if (CameraController.getInstance().isCameraInitied()) {
                        qtbVar.q();
                    } else {
                        CameraController.getInstance().initCamera(new zrb(qtbVar, (byte) 0));
                    }
                }
            } else if (i == 114) {
                if (z) {
                    MediaController.M();
                    qtbVar.d(true);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y93Var, activity);
                    int i2 = j6c.F5;
                    alertDialog$Builder.l(2131624138, 72, j6c.v0(null, i2, false), null);
                    alertDialog$Builder.m(i2, null);
                    SpannableStringBuilder V2 = cm.V2(on6.M0(2131746905, null));
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.X = V2;
                    alertDialog$Builder.j(on6.M0(2131746906, null), new fsb(qtbVar, (byte) 1));
                    alertDialog$Builder.g(on6.M0(2131751731, null), null);
                    eeVar.show();
                }
            } else if (i == 112) {
                if (!z) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, y93Var, activity);
                    int i3 = j6c.F5;
                    alertDialog$Builder2.l(2131624136, 72, j6c.v0(null, i3, false), null);
                    alertDialog$Builder2.m(i3, null);
                    SpannableStringBuilder V22 = cm.V2(on6.M0(2131746915, null));
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.X = V22;
                    alertDialog$Builder2.j(on6.M0(2131746906, null), new fsb(qtbVar, (byte) 3));
                    alertDialog$Builder2.g(on6.M0(2131751731, null), null);
                    eeVar2.show();
                }
            } else if (i == 115) {
                if (!z) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, y93Var, activity);
                    int i4 = j6c.F5;
                    alertDialog$Builder3.l(2131624138, 72, j6c.v0(null, i4, false), null);
                    alertDialog$Builder3.m(i4, null);
                    SpannableStringBuilder V23 = cm.V2(on6.M0(2131746919, null));
                    ee eeVar3 = alertDialog$Builder3.a;
                    eeVar3.X = V23;
                    alertDialog$Builder3.j(on6.M0(2131746906, null), new fsb(qtbVar, (byte) 6));
                    alertDialog$Builder3.g(on6.M0(2131751731, null), null);
                    eeVar3.show();
                } else {
                    k43 k43Var = qtbVar.C2;
                    if (k43Var != null) {
                        k43Var.run();
                    }
                }
                qtbVar.C2 = null;
            }
        }
        v18.e().k(v18.i5, Integer.valueOf(i), strArr, iArr);
        SparseIntArray sparseIntArray = this.e1;
        if (sparseIntArray.get(i, -1) >= 0) {
            int i5 = sparseIntArray.get(i, -1);
            sparseIntArray.delete(i);
            v18.e().k(v18.t5, Integer.valueOf(i5));
        }
        v18.e().k(v18.u5, Integer.valueOf(i), strArr, iArr);
    }

    @Override
    public final void onResume() {
        lq9 lq9Var;
        int i;
        boolean z;
        LaunchActivity launchActivity;
        super.onResume();
        amd.q(false);
        K1 = true;
        vg3 c = vg3.c();
        ArrayList arrayList = (ArrayList) c.c;
        ArrayList arrayList2 = (ArrayList) c.d;
        if (this == ((LaunchActivity) c.f)) {
            c.b = true;
            hzb hzbVar = (hzb) c.e;
            if (hzbVar.f != null && (launchActivity = hzbVar.b) != null && !cm.I1(launchActivity)) {
                hzbVar.d();
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                zt8 zt8Var = (zt8) arrayList.get(i2);
                nt4 nt4Var = zt8Var.e;
                if (nt4Var != null && zt8Var.c == 1 && nt4Var.i && !nt4Var.O) {
                    if (!nt4Var.d && nt4Var.b.t() && Settings.canDrawOverlays(nt4Var.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != nt4Var.h) {
                        nt4Var.m();
                        nt4Var.a();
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
            c.d();
        }
        if (j6c.o == 3) {
            j6c.B(false);
        }
        jp6[] jp6VarArr = jp6.S;
        int i4 = 0;
        while (true) {
            if (i4 >= 4) {
                break;
            }
            if (ztc.h(i4).o() && !jp6.f(i4).M.isEmpty()) {
                jp6.q();
                break;
            }
            i4++;
        }
        H(true);
        v18.e().k(v18.m1, 4096);
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.w1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        ep7.s1(this.S).i5(null);
        I0();
        Utilities.d.b(new ur3((byte) 21));
        D(0);
        t25 t25Var = t25.n;
        if (t25Var != null) {
            o01 o01Var = t25Var.l;
            if (t25Var.e) {
                cm.r(t25Var.k);
                if (!t25Var.i && o01Var.a < 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                o01Var.a = -1L;
                t25Var.i = false;
                t25Var.d(i, 0);
            }
        }
        h0();
        oe8 oe8Var = this.C0;
        if (oe8Var != null && oe8Var.b.getVisibility() == 0) {
            this.s0.l();
            if (cm.R1()) {
                ActionBarLayout actionBarLayout = this.u0;
                if (actionBarLayout != null) {
                    actionBarLayout.l();
                }
                ActionBarLayout actionBarLayout2 = this.t0;
                if (actionBarLayout2 != null) {
                    actionBarLayout2.l();
                }
            }
            this.C0.b.l();
            ArrayList arrayList4 = this.D0;
            int size2 = arrayList4.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList4.get(i5);
                i5++;
                ((me8) obj2).l();
            }
        } else {
            this.s0.M();
            if (cm.R1()) {
                ActionBarLayout actionBarLayout3 = this.u0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.M();
                }
                ActionBarLayout actionBarLayout4 = this.t0;
                if (actionBarLayout4 != null) {
                    actionBarLayout4.M();
                }
            }
        }
        ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        P0();
        if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
            PhotoViewer q0 = PhotoViewer.q0();
            ls8 ls8Var = q0.i0;
            if (ls8Var != null) {
                ls8Var.invalidate();
                cm.g3(new do7(q0, 0, (byte) 10), 100L);
            }
            b0d b0dVar = q0.J2;
            if (b0dVar != null) {
                b0dVar.o0(b0dVar.S() + 1);
                if (q0.c3) {
                    q0.J2.r0(true);
                }
            }
            sr8 sr8Var = q0.P1;
            if (sr8Var != null && (lq9Var = sr8Var.A0.d) != null) {
                lq9Var.postRunnable(lq9Var.x);
            }
        }
        qtb qtbVar = qtb.K2;
        if (qtbVar != null) {
            qtbVar.P();
        }
        if (ztc.h(ztc.w0).d0 != null) {
            int i6 = ztc.w0;
            L0(i6, ztc.h(i6).d0);
        } else {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = hwa.f1;
            if (tL_help_appUpdate != null && tL_help_appUpdate.can_not_skip) {
                int i7 = ztc.w0;
                if (this.F0 == null) {
                    ?? frameLayout = new FrameLayout(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = j6c.X5;
                    frameLayout.x = new GradientDrawable(orientation, new int[]{j6c.v0(null, i8, false), 0});
                    frameLayout.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{j6c.v0(null, i8, false), 0});
                    m7c.h(i8, null, frameLayout);
                    int i9 = (int) (cm.m / cm.p);
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, cm.M(176.0f) + cm.m));
                    ?? imageView = new ImageView(this);
                    imageView.f(2131624186, 108, 108, null);
                    imageView.d();
                    imageView.getAnimatedDrawable().G(1);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setPadding(0, 0, 0, cm.M(14.0f));
                    frameLayout2.addView((View) imageView, zdf.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    imageView.setOnClickListener(new rm0(frameLayout));
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    frameLayout.f = scrollView;
                    cm.x3(scrollView, j6c.v0(null, j6c.m8, false));
                    scrollView.setPadding(0, cm.M(16.0f), 0, cm.M(16.0f));
                    scrollView.setClipToPadding(false);
                    frameLayout.addView(scrollView, zdf.d(-1, -1.0f, 51, 27.0f, i9 + 178, 27.0f, 130.0f));
                    scrollView.addView(frameLayout3);
                    TextView textView = new TextView(this);
                    int i10 = j6c.A6;
                    m7c.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(cm.o());
                    textView.setText(on6.M0(2131743338, null));
                    frameLayout3.addView(textView, zdf.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    frameLayout.a = textView2;
                    m7c.X(textView2, i10, null);
                    m7c.G(textView2, j6c.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new yl((byte) 0));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(cm.M(2.0f), 1.0f);
                    frameLayout3.addView(textView2, zdf.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    ld ldVar = new ld(this, (byte) 3);
                    frameLayout.d = ldVar;
                    ldVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                    ldVar.setBackgroundDrawable(b6c.f(j6c.xi, 4.0f));
                    ldVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                    frameLayout.addView(ldVar, zdf.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    ldVar.setOnClickListener(new rm0(frameLayout, this));
                    TextView textView3 = new TextView(this);
                    frameLayout.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(cm.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    ldVar.addView(textView3, zdf.e(-2, -2, 17));
                    ld ldVar2 = new ld((byte) 4, this, (Object) frameLayout);
                    frameLayout.c = ldVar2;
                    ldVar2.setWillNotDraw(false);
                    ldVar2.setAlpha(0.0f);
                    ldVar2.setScaleX(0.1f);
                    ldVar2.setScaleY(0.1f);
                    ldVar2.setVisibility(4);
                    gi9 gi9Var = new gi9(ldVar2);
                    frameLayout.e = gi9Var;
                    gi9Var.d(null, true, false);
                    gi9Var.o = -1;
                    ldVar.addView(ldVar2, zdf.e(36, 36, 17));
                    this.F0 = frameLayout;
                    this.B0.addView((View) frameLayout, zdf.c(-1.0f, -1));
                }
                sm0 sm0Var = this.F0;
                sm0Var.w = 0;
                sm0Var.n = tL_help_appUpdate;
                sm0Var.s = i7;
                TLRPC.Document document = tL_help_appUpdate.document;
                if (document instanceof TLRPC.TL_document) {
                    sm0Var.r = kj4.s(null, document);
                }
                if (sm0Var.getVisibility() != 0) {
                    sm0Var.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_appUpdate.text);
                ug7.b(spannableStringBuilder, tL_help_appUpdate.entities, false, false, false, false, 0);
                sm0Var.a.setText(spannableStringBuilder);
                boolean z2 = tL_help_appUpdate.document instanceof TLRPC.TL_document;
                TextView textView4 = sm0Var.b;
                if (z2) {
                    textView4.setText(on6.M0(2131743344, null).concat(String.format(Locale.US, " (%1$s)", cm.j0(tL_help_appUpdate.document.size, false, false))));
                } else {
                    textView4.setText(on6.M0(2131743344, null));
                }
                v18.f(sm0Var.s).b(sm0Var, v18.a2);
                v18.f(sm0Var.s).b(sm0Var, v18.b2);
                v18.f(sm0Var.s).b(sm0Var, v18.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        a6d.a(this);
        i5d i5dVar = i5d.p1;
        if (i5dVar != null) {
            if (a6d.d() != null) {
                a6d.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                i5dVar.y();
            } else if (VoIPService.getSharedState() == null) {
                i5dVar.x0.b();
            }
            i5dVar.M0 = ((KeyguardManager) i5dVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (a6d.d() != null) {
                a6d.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (a6d.d() != null) {
            a6d.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        Z();
        HashMap hashMap = a7b.n;
        if (hashMap != null) {
            for (a7b a7bVar : hashMap.values()) {
                z6b z6bVar = a7bVar.f;
                if (z6bVar != null) {
                    z6bVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        zt ztVar = N1;
        if (ztVar != null) {
            ztVar.run();
            N1 = null;
        }
        ep7 s1 = ep7.s1(this.S);
        if (!s1.A3.contains("SETUP_LOGIN_EMAIL") && !s1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            return;
        }
        Utilities.d.b(new pm7(ep7.s1(this.S), (byte) 9));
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
        nt4 nt4Var;
        super.onStop();
        le5 le5Var = faf.b;
        if (le5Var != null && le5Var.e == this && Build.VERSION.SDK_INT < 30) {
            le5 le5Var2 = faf.b;
            if (!le5Var2.f) {
                le5Var2.c("AUTH_CANCELED");
                faf.b.e();
            }
        }
        this.u1 = false;
        vg3 c = vg3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.a = false;
            ((hzb) c.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                zt8 zt8Var = (zt8) arrayList.get(i);
                byte b = zt8Var.c;
                wt8 wt8Var = zt8Var.a;
                if (b == 1 && (nt4Var = zt8Var.e) != null && !nt4Var.h && wt8Var.x0()) {
                    wt8Var.a();
                    zt8Var.e();
                }
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
            PhotoViewer.q0().g1();
        }
        l21.z(this);
        org.telegram.messenger.a.y = true;
        yl5.k(this);
        rk5 rk5Var = rk5.r5;
        if (rk5Var != null) {
            rk5Var.h1();
        }
        r7a r7aVar = r7a.T0;
        if (r7aVar != null) {
            r7aVar.L0 = true;
            r7aVar.v();
        }
    }

    @Override
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override
    public final void onUserLeaveHint() {
        ((hzb) vg3.c().e).g();
        ArrayList arrayList = this.d1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null) {
            if (!actionBarLayout.Y0.isEmpty()) {
                ((org.telegram.ui.ActionBar.e) fr1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            l6 l6Var = actionBarLayout.K;
            if (l6Var != null) {
                l6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(long[] jArr, boolean z) {
        boolean z2;
        ArrayList arrayList;
        dob a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i < jArr2.length) {
                TLRPC.User X1 = ep7.s1(this.S).X1(Long.valueOf(jArr2[i]));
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
            vnb O12 = ep7.s1(this.S).O1();
            if (z2) {
                arrayList = O12.h;
            } else {
                arrayList = O12.g;
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            boolean z3 = z2;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            if (!z3) {
                ArrayList arrayList5 = new ArrayList();
                for (int i2 = 0; i2 < jArr2.length; i2++) {
                    TLRPC.User X12 = ep7.s1(this.S).X1(Long.valueOf(jArr2[i2]));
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
                    i4 = mke.f(i4, 1, jArr2[i4], arrayList4);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = mke.f(i4, 1, jArr2[i4], arrayList3);
                }
            }
            if (!arrayList4.isEmpty() && z) {
                ep7 s1 = ep7.s1(this.S);
                int[] iArr = {arrayList4.size()};
                t46 t46Var = new t46(this, iArr, jArr2, (byte) 7);
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    long longValue = ((Long) arrayList4.get(i5)).longValue();
                    TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
                    TLRPC.InputPeer j1 = s1.j1(longValue);
                    tL_stories_getPeerStories.peer = j1;
                    if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(tL_stories_getPeerStories, new vk7(s1, longValue, t46Var, (byte) 3));
                    }
                }
                return;
            }
            long e = ztc.h(this.S).e();
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                long n = gl3.n(((TL_stories.PeerStories) arrayList2.get(i6)).peer);
                if (n != e && !arrayList3.contains(Long.valueOf(n)) && O12.K(n)) {
                    arrayList3.add(Long.valueOf(n));
                }
            }
            if (!arrayList3.isEmpty()) {
                if (Q instanceof bp3) {
                    try {
                        a = dob.a(((bp3) Q).I0.h);
                    } catch (Exception unused) {
                    }
                    dob dobVar = a;
                    Q.getOrCreateStoryViewer().z();
                    Q.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, dobVar, false);
                }
                a = null;
                dob dobVar2 = a;
                Q.getOrCreateStoryViewer().z();
                Q.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, dobVar2, false);
            }
        }
    }

    public final void q0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        onb onbVar;
        onb z2;
        ug7 f;
        ug7 f2;
        TL_stories.StoryItem storyItem2;
        vnb O12 = ep7.s1(this.S).O1();
        TL_stories.PeerStories x = O12.x(j);
        dob dobVar = null;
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
                    if (Q instanceof bp3) {
                        try {
                            dobVar = dob.a(((bp3) Q).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    dob dobVar2 = dobVar;
                    Q.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        Q.getOrCreateStoryViewer().z1 = true;
                    }
                    Q.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, dobVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            onb z3 = O12.z(0, -1, j, true);
            if (z3 != null && (f2 = z3.f(i)) != null) {
                storyItem = f2.l;
            } else {
                z3 = null;
            }
            if (storyItem == null && (z2 = O12.z(1, -1, j, true)) != null && (f = z2.f(i)) != null) {
                storyItem = f.l;
                onbVar = z2;
            } else {
                onbVar = z3;
            }
            if (storyItem != null && onbVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e Q2 = Q();
                if (Q2 == null) {
                    return;
                }
                if (Q2 instanceof bp3) {
                    try {
                        dobVar = dob.a(((bp3) Q2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                dob dobVar3 = dobVar;
                Q2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    Q2.getOrCreateStoryViewer().z1 = true;
                }
                Q2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, onbVar, null, dobVar3, false);
                return;
            }
        }
        TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
        tL_stories_getStoriesByID.peer = ep7.s1(this.S).j1(j);
        tL_stories_getStoriesByID.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(tL_stories_getStoriesByID, new dd6(this, i, j, z));
    }

    public final void r0(TLRPC.TL_theme tL_theme, TLRPC.TL_wallPaper tL_wallPaper, i6c i6cVar) {
        int i = i6cVar.j0;
        boolean z = false;
        h6c d = i6cVar.d(tL_theme, this.S, 0);
        i6cVar.d0 = i6cVar.c0;
        i6cVar.u(d.a);
        d.s = tL_wallPaper;
        if (i != i6cVar.j0) {
            z = true;
        }
        t0(new f9c(i6cVar, z, 0, false, false));
    }

    public final void s0(final int r16, int r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, org.telegram.tgnet.TLRPC.TL_forumTopic r20, final java.lang.Runnable r21, final java.lang.String r22, final java.lang.Integer r23, final byte[] r24, final int r25, final java.util.ArrayList r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.s0(int, int, org.telegram.tgnet.TLRPC$Chat, int, org.telegram.tgnet.TLRPC$TL_forumTopic, java.lang.Runnable, java.lang.String, java.lang.Integer, byte[], int, java.util.ArrayList, int):void");
    }

    @Override
    public final void setRequestedOrientation(int i) {
        cm.g = -10;
        cm.h = -10;
        cm.i = null;
        super.setRequestedOrientation(i);
    }

    @Override
    public final boolean t(defpackage.bp3 r49, java.util.ArrayList r50, final java.lang.CharSequence r51, boolean r52, boolean r53, int r54, final int r55, defpackage.lic r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t(bp3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, lic):boolean");
    }

    public final void t0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) N()).R(eVar);
    }

    public final boolean u0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) N()).T(eVar, z, z2);
    }

    @Override
    public final boolean v(defpackage.bp3 r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.v(bp3):boolean");
    }

    public final void v0(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i < arrayList.size()) {
                if (arrayList.get(i) instanceof ty0) {
                    ty0 ty0Var = (ty0) arrayList.get(i);
                    if (ty0Var.isShowing() && ty0Var.M == j) {
                        return;
                    }
                }
                i++;
            } else {
                org.telegram.ui.ActionBar.e S = S();
                if (S != null && S.sheetsStack != null) {
                    for (int i2 = 0; i2 < S.sheetsStack.size(); i2++) {
                        if (S.sheetsStack.get(i2).s()) {
                            S.sheetsStack.get(i2);
                        }
                    }
                }
                m84 u = this.s0.u();
                if (u != null && u.sheetsStack != null) {
                    for (int i3 = 0; i3 < u.sheetsStack.size(); i3++) {
                        if (u.sheetsStack.get(i3).s()) {
                            u.sheetsStack.get(i3);
                        }
                    }
                }
                ed6 ed6Var = new ed6(this, (byte) 0);
                TLRPC.User X1 = ep7.s1(this.S).X1(Long.valueOf(j));
                if (X1 != null) {
                    ed6Var.a(X1);
                    return;
                } else {
                    sr7.a0(this.S).a.b(new ei2(this, j, ed6Var, (byte) 29));
                    return;
                }
            }
        }
    }

    public final void w0(Long l, xb6 xb6Var, k21 k21Var, bf2 bf2Var) {
        dj1 G0 = ep7.s1(this.S).G0();
        if (k21Var != null) {
            k21Var.d();
        }
        G0.a(l.longValue(), new kf5(this, k21Var, xb6Var, G0, l, bf2Var, (byte) 2));
    }

    public final void x0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final k21 k21Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final TLRPC.User user, final xb6 xb6Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        TLRPC.TL_messages_getBotApp tL_messages_getBotApp = new TLRPC.TL_messages_getBotApp();
        TLRPC.TL_inputBotAppShortName tL_inputBotAppShortName = new TLRPC.TL_inputBotAppShortName();
        tL_inputBotAppShortName.bot_id = ep7.s1(i).q1(user);
        tL_inputBotAppShortName.short_name = str26;
        tL_messages_getBotApp.app = tL_inputBotAppShortName;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getBotApp, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.G1;
                final k21 k21Var2 = k21Var;
                if (k21Var2 != null) {
                    k21Var2.b();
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
                    cm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            String str58 = LaunchActivity.G1;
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
                            launchActivity2.B0(i13, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, z24, num5, l5, l6, num6, str71, hashMap3, str72, str73, str74, str75, tL_wallPaper3, str76, str77, str78, str79, z25, str80, z26 ? 1 : 0, i8, str53, str54, str55, null, null, k21Var2, z13, i9, false, i10, i11, null, null, z20, str56, z14, z15, z16, z21, z22, str57, null, z23, null);
                        }
                    });
                    return;
                }
                final TLRPC.TL_messages_botApp tL_messages_botApp = (TLRPC.TL_messages_botApp) tLObject;
                final xb6 xb6Var2 = xb6Var;
                final TLRPC.User user2 = user;
                final String str58 = str27;
                final boolean z24 = z6;
                final boolean z25 = z5;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        e eVar;
                        String str59 = LaunchActivity.G1;
                        xb6Var2.run();
                        AtomicBoolean atomicBoolean = new AtomicBoolean();
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        ff5 ff5Var = null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            eVar = (e) y40.g(1, arrayList);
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
                        sc6 sc6Var = new sc6(launchActivity2, eVar, i13, user3, tL_messages_botApp2, atomicBoolean, str60, z26, z27, z28, z29);
                        if (z24) {
                            sc6Var.run();
                        } else if (tL_messages_botApp2.inactive && z25) {
                            gp3 gp3Var = new gp3(sc6Var, (byte) 21);
                            k21 k21Var3 = k21Var2;
                            if (k21Var3 != null) {
                                ff5Var = new ff5(k21Var3, (byte) 29);
                            }
                            qid.a(launchActivity2, gp3Var, ff5Var);
                        } else if (!tL_messages_botApp2.request_write_access && !z29) {
                            sc6Var.run();
                        } else {
                            ek.m(eVar, atomicBoolean, user3, sc6Var);
                        }
                    }
                });
            }
        });
    }

    public final void y0(boolean z) {
        ActionBarLayout actionBarLayout = this.t0;
        if (actionBarLayout != null) {
            actionBarLayout.V(z, z);
        } else {
            this.s0.V(z, z);
        }
    }

    public final void z(int i) {
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26) {
            return;
        }
        ValueAnimator valueAnimator = this.D1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.D1 = null;
        }
        if (i3 >= 26) {
            i2 = getWindow().getNavigationBarColor();
        } else {
            i2 = 0;
        }
        ValueAnimator ofArgb = ValueAnimator.ofArgb(i2, i);
        this.D1 = ofArgb;
        ofArgb.addUpdateListener(new cd6(this, (byte) 1));
        this.D1.addListener(new fo(this, i, (byte) 5));
        this.D1.setInterpolator(i83.h);
        this.D1.setDuration(320L);
        this.D1.start();
    }

    public final int z0(final int i, final xb6 xb6Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final TLRPC.Chat chat, final Runnable runnable, final String str, final int i2, final int i3) {
        int longValue;
        if (chat == null) {
            return 0;
        }
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = ep7.l1(chat);
        if (num2 != null) {
            longValue = num.intValue();
        } else {
            longValue = (int) l.longValue();
        }
        tL_messages_getDiscussionMessage.msg_id = longValue;
        return ConnectionsManager.getInstance(i).sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.G1;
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
                final xb6 xb6Var2 = xb6Var;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc6.run():void");
                    }
                });
            }
        });
    }

    @Override
    public final void e(int[] iArr) {
    }
}
