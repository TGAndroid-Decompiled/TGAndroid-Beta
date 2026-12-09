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
public class LaunchActivity extends ci0 implements fq5, zu7, vl3 {
    public static final String C1 = UUID.randomUUID().toString();
    public static final Pattern D1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean E1;
    public static int F1;
    public static boolean G1;
    public static LaunchActivity H1;
    public static Pattern I1;
    public static wt J1;
    public static LaunchActivity K1;
    public xnb A1;
    public ctb B0;
    public int B1;
    public bm0 C0;
    public de E0;
    public View F0;
    public de G0;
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
    public mwb S0;
    public String T;
    public TLRPC.TL_theme T0;
    public CharSequence U;
    public boolean U0;
    public ArrayList V;
    public de V0;
    public ArrayList W;
    public ArrayList X;
    public boolean X0;
    public Uri Y;
    public pca Y0;
    public String Z;
    public qw3 Z0;
    public ArrayList a0;
    public ArrayList b0;
    public Uri c0;
    public int d0;
    public o54 e1;
    public uk f1;
    public qad g1;
    public x95 h0;
    public boolean h1;
    public ArrayList i0;
    public wu4 i1;
    public ArrayList j0;
    public u76 j1;
    public String k0;
    public v76 k1;
    public ActionMode l0;
    public boolean l1;
    public boolean m0;
    public t7d m1;
    public hzb n0;
    public t7d n1;
    public m51 o0;
    public ActionBarLayout p0;
    public c76 p1;
    public ActionBarLayout q0;
    public sg2 q1;
    public ActionBarLayout r0;
    public boolean r1;
    public w76 s0;
    public ViewGroup s1;
    public FrameLayout t0;
    public final x18 t1;
    public ha1 u0;
    public de u1;
    public i46 v0;
    public de v1;
    public s76 w0;
    public boolean w1;
    public pz0 x0;
    public long x1;
    public ot3 y0;
    public int[] y1;
    public d78 z0;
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
    public final q76 d1 = new Object();
    public boolean o1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.t1 = new x18(this);
        this.B1 = 0;
    }

    public static void C0(k5 k5Var, bm3 bm3Var, CharSequence charSequence, long j, pa7 pa7Var, long j2, boolean z, int i, int i2) {
        boolean z2;
        vma vmaVar;
        vma vmaVar2;
        int i3 = k5Var.a;
        if (bm3Var != null && (vmaVar2 = bm3Var.I2) != null && !vmaVar2.n) {
            z2 = false;
        } else {
            z2 = true;
        }
        TLRPC.WebPage webPage = null;
        if (z2 && bm3Var != null && (vmaVar = bm3Var.I2) != null) {
            webPage = vmaVar.getLoadedWebPage();
        }
        TLRPC.WebPage webPage2 = webPage;
        if (!TextUtils.isEmpty(charSequence)) {
            if (webPage2 == null && z2) {
                qfa.Z(k5Var, charSequence, j, j2, z, i, i2);
                return;
            }
            CharSequence G = qfa.G(charSequence);
            if (G != null && G.length() != 0) {
                CharSequence[] charSequenceArr = {G};
                qfa.B(i3).q0(ofa.b(charSequenceArr[0].toString(), j, pa7Var, pa7Var, webPage2, z2, dy6.d0(i3).Y(charSequenceArr, true, true), null, null, z, i, i2, null, false));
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
            n8d b = n8d.b(i, j, j, tL_attachMenuBot.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.O() != null && launchActivity.O().l(b) != null) {
                return;
            }
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(tL_attachMenuBot.bot_id));
            if (X1 == null) {
                E12 = null;
            } else {
                E12 = xi7.s1(i).E1(X1.restriction_reason);
            }
            if (!TextUtils.isEmpty(E12)) {
                xi7.s1(i);
                xi7.g5(E12, Q);
                return;
            }
            fy0 fy0Var = new fy0(launchActivity, Q.getResourceProvider());
            fy0Var.C0 = false;
            fy0Var.B(z);
            fy0Var.m0 = launchActivity;
            fy0Var.x(Q, b);
            fy0Var.show();
        }
    }

    public static void K() {
        e54 e54Var;
        ArrayList<ih0> arrayList;
        org.telegram.ui.ActionBar.e S = S();
        if (S != null) {
            if (S.getParentLayout() instanceof ActionBarLayout) {
                e54Var = ((ActionBarLayout) S.getParentLayout()).v();
            } else {
                e54Var = null;
            }
            if (e54Var != null && (arrayList = e54Var.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    e54Var.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<ih0> arrayList2 = S.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    S.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = fy0.b1.iterator();
            while (it.hasNext()) {
                arrayList3.add((fy0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((fy0) obj).m(true);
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
            return ((ActionBarLayout) ((jq5) k10.g(1, H1.Q))).r();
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
            return ((jq5) k10.g(1, H1.Q)).getLastFragment();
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
            return ((jq5) k10.g(1, H1.Q)).getSafeLastFragment();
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
            return kh6.M0(i, str);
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
                        mf4.g(e, true);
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
        xnb xnbVar;
        LaunchActivity launchActivity = H1;
        if (launchActivity != null && (decorView = launchActivity.getWindow().getDecorView()) != null) {
            if (Build.VERSION.SDK_INT >= 33 && ((xnbVar = launchActivity.A1) == null || ((View) xnbVar.a) != decorView)) {
                launchActivity.A1 = new xnb(decorView);
            }
            xnb xnbVar2 = launchActivity.A1;
            if (xnbVar2 != null) {
                View view = (View) xnbVar2.a;
                ArrayList arrayList = xnbVar2.b;
                if (arrayList.size() < 7) {
                    float max = (Math.max(Math.max(n2f.a(0.0f, 0.0f, f, f2), n2f.a(view.getWidth(), 0.0f, f, f2)), Math.max(n2f.a(0.0f, view.getHeight(), f, f2), n2f.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (bm.p * 1200.0f);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                    wnb wnbVar = new wnb(f, f2, f3);
                    ofFloat.addUpdateListener(new odb(xnbVar2, wnbVar, (byte) 1));
                    ofFloat.addListener(new qj8(xnbVar2, wnbVar, (byte) 20));
                    ofFloat.setInterpolator(t63.g);
                    ofFloat.setDuration(max * 1000.0f);
                    arrayList.add(wnbVar);
                    xnbVar2.i();
                    ofFloat.start();
                }
            }
        }
    }

    public static x76 c0() {
        LaunchActivity launchActivity = H1;
        if (launchActivity != null) {
            return new x76(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        ui0 ui0Var;
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = o21.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        xi0 e = xi0.e();
        String str = e.a;
        if (str != null && (i = e.b) != 0) {
            ui0Var = new ui0(str, i, e.c);
        } else {
            ui0Var = null;
        }
        boolean z3 = this.o1;
        this.o1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        bg7 bg7Var = new bg7(this, z3, ui0Var, (byte) 27);
        ((ApplicationLoaderImpl) aVar).getClass();
        xi0.e().a(bg7Var, z);
    }

    public final void A0(android.net.Uri r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.A0(android.net.Uri):void");
    }

    public final void B() {
        if (this.P == njc.t0 && this.m1 != null) {
            return;
        }
        t7d t7dVar = this.m1;
        if (t7dVar != null) {
            t7dVar.a();
            this.m1 = null;
        }
        int i = njc.t0;
        this.P = i;
        t7d t7dVar2 = new t7d(dv7.f(i), this);
        t7dVar2.b(dv7.q3);
        t7dVar2.b(dv7.J2);
        t7dVar2.b(dv7.l0);
        t7dVar2.b(dv7.b5);
        t7dVar2.b(dv7.V1);
        t7dVar2.b(dv7.O0);
        t7dVar2.b(dv7.T0);
        t7dVar2.b(dv7.e1);
        t7dVar2.b(dv7.P);
        t7dVar2.b(dv7.P0);
        t7dVar2.b(dv7.a2);
        t7dVar2.b(dv7.b2);
        t7dVar2.b(dv7.x1);
        t7dVar2.b(dv7.x2);
        t7dVar2.b(dv7.z1);
        t7dVar2.b(dv7.n5);
        t7dVar2.b(dv7.k5);
        t7dVar2.b(dv7.w5);
        t7dVar2.b(dv7.V5);
        this.m1 = t7dVar2;
    }

    public final void B0(final int r66, final java.lang.String r67, final java.lang.String r68, final java.lang.String r69, final java.lang.String r70, final java.lang.String r71, final java.lang.String r72, final java.lang.String r73, final java.lang.String r74, final java.lang.String r75, final java.lang.String r76, final java.lang.String r77, final java.lang.String r78, final boolean r79, final java.lang.Integer r80, final java.lang.Long r81, final java.lang.Long r82, final java.lang.Integer r83, final java.lang.String r84, final java.util.HashMap r85, final java.lang.String r86, final java.lang.String r87, final java.lang.String r88, final java.lang.String r89, final org.telegram.tgnet.TLRPC.TL_wallPaper r90, final java.lang.String r91, final java.lang.String r92, final java.lang.String r93, final java.lang.String r94, final boolean r95, final java.lang.String r96, final int r97, final int r98, final java.lang.String r99, final java.lang.String r100, final java.lang.String r101, final java.lang.String r102, final java.lang.String r103, final defpackage.u11 r104, final boolean r105, final int r106, final boolean r107, final int r108, final int r109, final java.lang.String r110, final java.lang.String r111, final boolean r112, final java.lang.String r113, final boolean r114, final boolean r115, final boolean r116, final boolean r117, final boolean r118, final java.lang.String r119, final java.lang.Integer r120, final boolean r121, final byte[] r122) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.B0(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.String, java.util.HashMap, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$TL_wallPaper, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, u11, boolean, int, boolean, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.String, java.lang.Integer, boolean, byte[]):void");
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            wu4 wu4Var = this.i1;
            if (wu4Var == null && bna.o) {
                wu4Var = wu4.a(this, this.v0);
                this.i1 = wu4Var;
            }
            if (wu4Var != null && !bna.o) {
                wu4Var.b();
                this.i1 = null;
            }
        }
    }

    public final void D(int i) {
        K1 = this;
        Set set = b80.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - bna.G) >= 86400) {
            bna.G = currentTimeMillis;
            Utilities.f.b(new be(currentTimeMillis, hf4.k(4), (byte) 6));
        }
        if (o21.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - bna.H) >= 3600) {
                bna.H = currentTimeMillis2;
                Utilities.f.b(new ox0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT >= 26 && i == 0) || this.w1) {
            return;
        }
        Utilities.e.c(new rx1(this, i, (byte) 2), 2000L);
    }

    public final void D0(int i) {
        this.y0.setInternalNavigationBarColor(i);
        hz0 O = O();
        if (O != null) {
            O.setNavigationBarColor(i);
        }
    }

    public final void E0() {
        ViewGroup view;
        int i;
        int indexOfChild = this.y0.indexOfChild(this.s0);
        ot3 ot3Var = this.y0;
        if (indexOfChild != -1) {
            view = this.s0;
        } else {
            view = this.p0.getView();
        }
        int indexOfChild2 = ot3Var.indexOfChild(view);
        if (indexOfChild2 != -1) {
            this.y0.removeViewAt(indexOfChild2);
        }
        if (bm.R1()) {
            getWindow().setSoftInputMode(16);
            w76 w76Var = new w76(this, this);
            this.s0 = w76Var;
            ot3 ot3Var2 = this.y0;
            if (indexOfChild2 != -1) {
                ot3Var2.addView(w76Var, indexOfChild2, k1f.c(-1.0f, -1));
            } else {
                ot3Var2.addView(w76Var, k1f.c(-1.0f, -1));
            }
            ha1 ha1Var = new ha1(this, null);
            this.u0 = ha1Var;
            ha1Var.setOccupyStatusBar(false);
            this.u0.P(nwb.r0());
            this.s0.addView(this.u0, k1f.w(-1, -1));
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
            this.t0.setOnClickListener(new g20((byte) 9));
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
            ot3 ot3Var3 = this.y0;
            ActionBarLayout actionBarLayout3 = this.p0;
            if (indexOfChild2 != -1) {
                ot3Var3.addView(actionBarLayout3.getView(), indexOfChild2, new ViewGroup.LayoutParams(-1, -1));
            } else {
                ot3Var3.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        fve.a(this, bna.s1, false);
    }

    public final void F() {
        int i;
        boolean z;
        if (bm.R1() && this.r0 != null) {
            Boolean bool = bm.L;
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
            if (!bm.E && (!bm.Q1() || getResources().getConfiguration().orientation == 2)) {
                this.N0 = false;
                List<org.telegram.ui.ActionBar.e> fragmentStack = this.p0.getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    while (1 < fragmentStack.size()) {
                        org.telegram.ui.ActionBar.e eVar = fragmentStack.get(1);
                        if (eVar instanceof kw1) {
                            kw1 kw1Var = (kw1) eVar;
                            kw1Var.m5 = true;
                            kw1Var.n5 = true;
                        }
                        eVar.onPause();
                        eVar.onFragmentDestroy();
                        eVar.setParentLayout(null);
                        fragmentStack.remove(eVar);
                        this.r0.b(-1, eVar);
                    }
                    d78 d78Var = this.z0;
                    if (d78Var == null || d78Var.b.getVisibility() != 0) {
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
                ha1 ha1Var = this.u0;
                if (!this.r0.getFragmentStack().isEmpty()) {
                    i2 = 8;
                }
                ha1Var.setVisibility(i2);
                return;
            }
            this.N0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = this.r0.getFragmentStack();
            if (!fragmentStack2.isEmpty()) {
                while (fragmentStack2.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar2 = fragmentStack2.get(0);
                    if (eVar2 instanceof kw1) {
                        kw1 kw1Var2 = (kw1) eVar2;
                        kw1Var2.m5 = true;
                        kw1Var2.n5 = true;
                    }
                    eVar2.onPause();
                    eVar2.onFragmentDestroy();
                    eVar2.setParentLayout(null);
                    fragmentStack2.remove(eVar2);
                    this.p0.b(-1, eVar2);
                }
                d78 d78Var2 = this.z0;
                if (d78Var2 == null || d78Var2.b.getVisibility() != 0) {
                    this.p0.W(true, true);
                }
            }
            this.r0.getView().setVisibility(8);
            ha1 ha1Var2 = this.u0;
            if (!this.p0.getFragmentStack().isEmpty()) {
                i2 = 8;
            }
            ha1Var2.setVisibility(i2);
        }
    }

    public final de F0(AlertDialog$Builder alertDialog$Builder) {
        try {
            de o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new bg(this, o, (byte) 10));
            this.D0.add(o);
            return o;
        } catch (Exception e) {
            mf4.g(e, true);
            return null;
        }
    }

    @Override
    public final boolean G() {
        ArrayList arrayList = this.V;
        if ((arrayList != null && arrayList.size() == 1) || this.S != null) {
            return true;
        }
        return false;
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        org.telegram.ui.ActionBar.e eVar;
        int x0;
        iw1 iw1Var;
        boolean z4;
        ArrayList arrayList = this.e0;
        boolean z5 = true;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) k10.g(1, arrayList);
        } else {
            eVar = null;
        }
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            if (arrayList.size() > 1) {
                eVar = (org.telegram.ui.ActionBar.e) k10.g(2, arrayList);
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
                        ih0 lastSheet = actionBarLayout.v().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.f();
                        }
                    } else {
                        ArrayList<ih0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            ih0 ih0Var = (ih0) k10.g(1, eVar.sheetsStack);
                            if (ih0Var.s()) {
                                z4 = ih0Var.f();
                            }
                        }
                    }
                }
            } else {
                z4 = vo2.h(nwb.x0(null, nwb.s8, true)) > 0.699999988079071d;
            }
            bm.n3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            if (eVar != null && z) {
                x0 = eVar.getNavigationBarColor();
            } else {
                x0 = nwb.x0(null, nwb.a7, true);
            }
            if (eVar instanceof kw1) {
                kw1 kw1Var = (kw1) eVar;
                if (!kw1Var.Cc || (kw1Var.w.s != 1 && ((iw1Var = kw1Var.Da) == null || !iw1Var.q))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (O() != null && O().I > 0) {
                c = 0;
            }
            if (this.p0.v() != null) {
                e54 v = this.p0.v();
                if (v.sheetsStack != null) {
                    for (int i = 0; i < v.sheetsStack.size(); i++) {
                        ih0 ih0Var2 = v.sheetsStack.get(i);
                        if (ih0Var2.x()) {
                            x0 = ih0Var2.e(x0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = fy0.b1.iterator();
            while (it.hasNext()) {
                x0 = ((fy0) it.next()).e(x0);
                c = 0;
            }
            D0(x0);
            if ((c != 0 || bm.B(x0) < 0.721f) && c != 1) {
                z5 = false;
            }
            bm.k3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    public final void H0(cw4 cw4Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.f0;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) k10.g(1, arrayList);
        } else {
            ArrayList arrayList2 = this.g0;
            if (!arrayList2.isEmpty()) {
                eVar = (org.telegram.ui.ActionBar.e) k10.g(1, arrayList2);
            } else {
                ArrayList arrayList3 = this.e0;
                if (!arrayList3.isEmpty()) {
                    eVar = (org.telegram.ui.ActionBar.e) k10.g(1, arrayList3);
                } else {
                    eVar = null;
                }
            }
        }
        if (m41.a(eVar)) {
            cw4Var.a(m41.b0(eVar)).j();
        }
    }

    public final void I(boolean z) {
        ue2 ue2Var;
        long j;
        boolean z2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z3 = false;
        if (sharedInstance != null && (ue2Var = sharedInstance.groupCall) != null) {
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
                j = njc.h(this.P).n;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ue2Var.d.f(j);
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && groupCallParticipant.raise_hand_rating != 0) {
                z3 = true;
            }
            this.m0 = z3;
            if (!z && z4 && !z3 && !z2 && xe5.o5 == null) {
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
        hh6 hh6Var;
        if (njc.h(this.P).o()) {
            try {
                if (!this.H0 && !org.telegram.messenger.a.x) {
                    String string = xi7.e1().getString("language_showed2", "");
                    final String str3 = xi7.s1(this.P).v3;
                    if (string.equals(str3)) {
                        if (o21.a) {
                            mf4.b("alert already showed for ".concat(string));
                            return;
                        }
                        return;
                    }
                    final hh6[] hh6VarArr = new hh6[2];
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
                        if (i < kh6.D0().J.size()) {
                            hh6 hh6Var2 = (hh6) kh6.D0().J.get(i);
                            b = b2;
                            if (hh6Var2.c.equals("en")) {
                                hh6VarArr[b] = hh6Var2;
                            }
                            if (hh6Var2.c.replace("_", "-").equals(str3) || hh6Var2.c.equals(str) || hh6Var2.c.equals(str2)) {
                                hh6VarArr[1] = hh6Var2;
                            }
                            if (hh6VarArr[b] != null && hh6VarArr[1] != null) {
                                break;
                            }
                            i++;
                            b2 = b;
                        } else {
                            b = b2;
                            break;
                        }
                    }
                    hh6 hh6Var3 = hh6VarArr[b];
                    if (hh6Var3 != null && (hh6Var = hh6VarArr[1]) != null && hh6Var3 != hh6Var) {
                        if (o21.a) {
                            mf4.b("show lang alert for " + hh6VarArr[b].b() + " and " + hh6VarArr[1].b());
                        }
                        this.I0 = null;
                        this.J0 = null;
                        this.H0 = true;
                        TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                        tL_langpack_getStrings.lang_code = hh6VarArr[1].c();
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
                                        final hh6[] hh6VarArr2 = hh6VarArr;
                                        final String str5 = str3;
                                        bm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str6 = str5;
                                                hh6[] hh6VarArr3 = hh6VarArr2;
                                                HashMap hashMap2 = hashMap;
                                                LaunchActivity launchActivity2 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str7 = LaunchActivity.C1;
                                                        launchActivity2.I0 = hashMap2;
                                                        if (launchActivity2.J0 != null) {
                                                            launchActivity2.J0(hh6VarArr3[1], hh6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.C1;
                                                        launchActivity2.J0 = hashMap2;
                                                        if (launchActivity2.I0 != null) {
                                                            launchActivity2.J0(hh6VarArr3[1], hh6VarArr3[0], str6);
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
                                        final hh6[] hh6VarArr3 = hh6VarArr;
                                        final String str7 = str3;
                                        bm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                hh6[] hh6VarArr32 = hh6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.C1;
                                                        launchActivity22.I0 = hashMap22;
                                                        if (launchActivity22.J0 != null) {
                                                            launchActivity22.J0(hh6VarArr32[1], hh6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.C1;
                                                        launchActivity22.J0 = hashMap22;
                                                        if (launchActivity22.I0 != null) {
                                                            launchActivity22.J0(hh6VarArr32[1], hh6VarArr32[0], str62);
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
                        tL_langpack_getStrings2.lang_code = hh6VarArr[b3].c();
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
                                        final hh6[] hh6VarArr2 = hh6VarArr;
                                        final String str5 = str3;
                                        bm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str5;
                                                hh6[] hh6VarArr32 = hh6VarArr2;
                                                HashMap hashMap22 = hashMap;
                                                LaunchActivity launchActivity22 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.C1;
                                                        launchActivity22.I0 = hashMap22;
                                                        if (launchActivity22.J0 != null) {
                                                            launchActivity22.J0(hh6VarArr32[1], hh6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.C1;
                                                        launchActivity22.J0 = hashMap22;
                                                        if (launchActivity22.I0 != null) {
                                                            launchActivity22.J0(hh6VarArr32[1], hh6VarArr32[0], str62);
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
                                        final hh6[] hh6VarArr3 = hh6VarArr;
                                        final String str7 = str3;
                                        bm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                hh6[] hh6VarArr32 = hh6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.C1;
                                                        launchActivity22.I0 = hashMap22;
                                                        if (launchActivity22.J0 != null) {
                                                            launchActivity22.J0(hh6VarArr32[1], hh6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.C1;
                                                        launchActivity22.J0 = hashMap22;
                                                        if (launchActivity22.I0 != null) {
                                                            launchActivity22.J0(hh6VarArr32[1], hh6VarArr32[0], str62);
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
                mf4.g(e, true);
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
        if (bm.R1()) {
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

    public final void J0(defpackage.hh6 r18, defpackage.hh6 r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.J0(hh6, hh6, java.lang.String):void");
    }

    public final void K0(boolean z, boolean z2, int i, int i2, ed3 ed3Var) {
        if (this.y0 != null && !isFinishing()) {
            if (this.z0 == null) {
                this.z0 = new d78(this);
            }
            bna.w = true;
            int i3 = 0;
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                PhotoViewer.r0().B(false, true);
            } else if (o.F() && o.u().W) {
                o.u().l(false, true);
            }
            gkb.w();
            pa7 pa7Var = MediaController.z().v0;
            if (pa7Var != null && pa7Var.h4()) {
                MediaController.z().m(true, true, false, false);
            }
            this.z0.show();
            c78 c78Var = this.z0.b;
            ArrayList arrayList = this.A0;
            arrayList.isEmpty();
            c78Var.m(z2, i, i2, new ui5(this, ed3Var, (byte) 27));
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                b78 b78Var = (b78) arrayList.get(i4);
                if (z) {
                    arrayList.size();
                }
                b78Var.m(z2, i, i2, null);
            }
            bna.B = true;
            ke keVar = new ke(this, (byte) 4);
            this.z0.b.setDelegate(keVar);
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((b78) obj).setDelegate(keVar);
            }
            try {
                cx7.n(njc.t0).Y();
            } catch (Exception e) {
                mf4.g(e, true);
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
            lxb.h(nwb.d6, null, frameLayout);
            int i2 = bm.m;
            if (i2 > 0) {
                View view = new View(this);
                view.setBackgroundColor(-16777216);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, i2));
            }
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(2131231651);
            linearLayout.addView(imageView, k1f.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i3 = nwb.G6;
            bh4.w(textView, i3, null, 1, 17.0f);
            textView.setText(kh6.M0(2131746450, null));
            linearLayout.addView(textView, k1f.t(-2, -2, 3, 0, 20, 0, 0));
            TextView textView2 = new TextView(this);
            frameLayout.a = textView2;
            lxb.X(textView2, i3, null);
            lxb.G(textView2, nwb.J6, null);
            textView2.setTextSize(1, 15.0f);
            textView2.setMovementMethod(new xl((byte) 0));
            textView2.setGravity(51);
            textView2.setLineSpacing(bm.M(2.0f), 1.0f);
            linearLayout.addView(textView2, k1f.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            f = 4.0f;
            scrollView.setPadding(bm.M(24.0f), i2, bm.M(24.0f), bm.M(75.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            frameLayout.addView(scrollView, k1f.o(-1, -2));
            TextView textView3 = new TextView(this);
            textView3.setText(kh6.M0(2131751562, null).toUpperCase());
            textView3.setGravity(17);
            textView3.setTypeface(bm.o());
            int i4 = nwb.y6;
            lxb.X(textView3, i4, null);
            textView3.setTextSize(1, 14.0f);
            pg0 I0 = nwb.I0(bm.M(3.0f), nwb.x0(null, i4, false));
            hxb g = lxb.g(i4, 25);
            textView3.setBackground(I0);
            lxb.j(textView3, I0, null, g, null);
            textView3.setPadding(bm.M(20.0f), bm.M(10.0f), bm.M(20.0f), bm.M(10.0f));
            frameLayout.addView(textView3, k1f.d(-2, -2.0f, 83, 16.0f, 0.0f, 16.0f, 16.0f));
            textView3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ctb ctbVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view2.getContext());
                            String M0 = kh6.M0(2131743784, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            alertDialog$Builder.j(kh6.M0(2131751560, null), new atb(ctbVar, (byte) 1));
                            alertDialog$Builder.g(kh6.M0(2131753741, null), null);
                            deVar.U = kh6.M0(2131743563, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (ctbVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view2.getContext());
                                String M02 = kh6.M0(2131743566, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                alertDialog$Builder2.j(kh6.M0(2131754291, null), new atb(ctbVar, (byte) 0));
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                deVar2.U = kh6.a0("TosAgeText", null, 2131743567, kh6.G(ctbVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            ctbVar.a();
                            return;
                    }
                }
            });
            TextView textView4 = new TextView(this);
            textView4.setText(kh6.M0(2131754712, null));
            textView4.setGravity(17);
            textView4.setTypeface(bm.o());
            textView4.setTextColor(-1);
            textView4.setTextSize(1, 14.0f);
            int M = bm.M(4.0f);
            textView4.setBackgroundDrawable(nwb.i0(M, M, M, M, -11491093, -12346402, -12346402));
            textView4.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
            frameLayout.addView(textView4, k1f.d(-2, 42.0f, 85, 16.0f, 0.0f, 16.0f, 16.0f));
            textView4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ctb ctbVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view2.getContext());
                            String M0 = kh6.M0(2131743784, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            alertDialog$Builder.j(kh6.M0(2131751560, null), new atb(ctbVar, (byte) 1));
                            alertDialog$Builder.g(kh6.M0(2131753741, null), null);
                            deVar.U = kh6.M0(2131743563, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (ctbVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view2.getContext());
                                String M02 = kh6.M0(2131743566, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                alertDialog$Builder2.j(kh6.M0(2131754291, null), new atb(ctbVar, (byte) 0));
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                deVar2.U = kh6.a0("TosAgeText", null, 2131743567, kh6.G(ctbVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            ctbVar.a();
                            return;
                    }
                }
            });
            View view2 = new View(this);
            lxb.h(nwb.d7, null, view2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.bottomMargin = bm.M(75.0f);
            layoutParams.gravity = 80;
            frameLayout.addView(view2, layoutParams);
            this.B0 = frameLayout;
            frameLayout.setAlpha(0.0f);
            this.y0.addView(this.B0, k1f.c(-1.0f, -1));
            this.B0.setDelegate(new l76(this));
        } else {
            f = 4.0f;
        }
        TLRPC.TL_help_termsOfService tL_help_termsOfService2 = njc.h(i).a0;
        if (tL_help_termsOfService2 != tL_help_termsOfService && (tL_help_termsOfService2 == null || !tL_help_termsOfService2.id.data.equals(tL_help_termsOfService.id.data))) {
            njc.h(i).a0 = tL_help_termsOfService;
            njc.h(i).u(false);
        }
        ctb ctbVar = this.B0;
        if (ctbVar.getVisibility() != 0) {
            ctbVar.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_termsOfService.text);
        pa7.b(spannableStringBuilder, tL_help_termsOfService.entities, false, false, false, false, 0);
        int M2 = bm.M(10.0f);
        int M3 = bm.M(f);
        int length = spannableStringBuilder.length() - 2;
        for (int i5 = 0; i5 < length; i5++) {
            if (spannableStringBuilder.charAt(i5) == '\n') {
                int i6 = i5 + 1;
                if (spannableStringBuilder.charAt(i6) == '-') {
                    int i7 = i5 + 2;
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        q21 q21Var = new q21(M2, M3);
                        spannableStringBuilder.replace(i6, i5 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(q21Var, i6, i7, 33);
                    }
                }
            }
        }
        ctbVar.a.setText(spannableStringBuilder);
        ctbVar.c = tL_help_termsOfService;
        ctbVar.d = i;
        this.B0.animate().alpha(1.0f).setDuration(150L).setInterpolator(bm.F).setListener(null).start();
    }

    public final void M0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !this.e0.isEmpty() && sharedInstance.groupCall != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            org.telegram.ui.ActionBar.e eVar = this.p0.getFragmentStack().get(this.p0.getFragmentStack().size() - 1);
            if (eVar instanceof cp6) {
                eVar = ((cp6) eVar).c0();
            }
            UndoView undoView = null;
            if (eVar instanceof kw1) {
                kw1 kw1Var = (kw1) eVar;
                if (chat != null && kw1Var.a() == (-chat.id)) {
                    chat = null;
                }
                kw1Var.i6();
                undoView = kw1Var.N3;
            } else if (eVar instanceof bm3) {
                undoView = ((bm3) eVar).v3();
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

    public final jq5 N() {
        ActionBarLayout actionBarLayout = this.p0;
        ArrayList arrayList = this.Q;
        if (!arrayList.isEmpty()) {
            return (jq5) k10.g(1, arrayList);
        }
        return actionBarLayout;
    }

    public final void N0(int i) {
        O0(i, new pb5((byte) 17));
    }

    public final hz0 O() {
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

    public final void O0(int i, py4 py4Var) {
        if (i != njc.t0 && njc.q(i)) {
            this.l1 = true;
            ConnectionsManager.getInstance(this.P).setAppPaused(true, false);
            njc.t0 = i;
            njc.h(0).u(false);
            B();
            dv7.e().k(dv7.h4, Integer.valueOf(i));
            if (bm.R1()) {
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
            this.p0.b(-3, (cp6) py4Var.h(null));
            this.p0.W(true, true);
            if (bm.R1()) {
                this.q0.W(true, true);
                this.r0.W(true, true);
            }
            if (!org.telegram.messenger.a.x) {
                ConnectionsManager.getInstance(this.P).setAppPaused(false, false);
            }
            if (njc.h(i).a0 != null) {
                L0(i, njc.h(i).a0);
            }
            P0();
            this.l1 = false;
        }
    }

    public final org.telegram.ui.ActionBar.e P() {
        if (nn6.x1(this.P, false).getInt("currentViewNum", 0) != 0) {
            return new nn6();
        }
        return new mx5();
    }

    public final void P0() {
        int i;
        String str;
        if (this.p0 != null) {
            int connectionState = ConnectionsManager.getInstance(this.P).getConnectionState();
            this.d0 = connectionState;
            k56 k56Var = null;
            if (connectionState == 2) {
                str = "WaitingForNetwork";
                i = 2131742797;
            } else if (connectionState == 5) {
                str = "Updating";
                i = 2131743398;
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
                k56Var = new k56(this, (byte) 7);
            }
            ActionBarLayout actionBarLayout = this.p0;
            actionBarLayout.N0 = str;
            actionBarLayout.O0 = i;
            actionBarLayout.P0 = k56Var;
            for (int i2 = 0; i2 < actionBarLayout.V0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.V0.get(i2)).setTitleOverlayText(actionBarLayout.N0, actionBarLayout.O0, k56Var);
            }
        }
    }

    public final int R() {
        return this.e0.size();
    }

    public final boolean V(android.content.Intent r129, boolean r130, boolean r131, boolean r132, defpackage.u11 r133, boolean r134, boolean r135) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.V(android.content.Intent, boolean, boolean, boolean, u11, boolean, boolean):boolean");
    }

    public final void W() {
        ActionMode actionMode = this.l0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void X(int i, TLRPC.User user, String str, u11 u11Var) {
        xi7 s1 = xi7.s1(i);
        TLRPC.TL_contacts_importNoPaidMessagesToken tL_contacts_importNoPaidMessagesToken = new TLRPC.TL_contacts_importNoPaidMessagesToken();
        tL_contacts_importNoPaidMessagesToken.user_id = s1.q1(user);
        tL_contacts_importNoPaidMessagesToken.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_contacts_importNoPaidMessagesToken, new tc((byte) 0), new s95(this, u11Var, s1, i, user));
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
        if (bm.R1() && actionBarLayout == this.q0) {
            this.r0.W(z, z);
            this.p0.W(z, z);
        }
    }

    public final void b0() {
        jq5[] jq5VarArr = {this.p0, this.q0, this.r0};
        for (int i = 0; i < 3; i++) {
            jq5 jq5Var = jq5VarArr[i];
            if (jq5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) jq5Var).C();
            }
        }
    }

    public final boolean d0(boolean z) {
        boolean z2;
        uo4 uo4Var = fve.a;
        if (uo4Var != null) {
            if (uo4Var.s) {
                if (z) {
                    uo4Var.c(false);
                }
            }
            return false;
        }
        d78 d78Var = this.z0;
        if (d78Var != null && d78Var.b.getVisibility() == 0) {
            if (z) {
                finish();
                return false;
            }
        } else {
            pz0 pz0Var = this.x0;
            if (pz0Var != null && (z2 = pz0Var.V)) {
                if (z && z2) {
                    pz0Var.a(false);
                    return false;
                }
            } else {
                de deVar = m4a.I;
                if (deVar != null) {
                    if (z) {
                        deVar.dismiss();
                        m4a.I = null;
                        return false;
                    }
                } else if (yy2.g0 != null && yy2.e().E) {
                    if (z) {
                        yy2.e().c();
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
    public final void didReceivedNotification(int r23, int r24, java.lang.Object... r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final void e0() {
        HashSet hashSet;
        qw3 qw3Var = this.Z0;
        if (qw3Var != null) {
            bm.r(qw3Var);
            this.Z0 = null;
        }
        if (!this.R) {
            this.R = true;
            t7d t7dVar = this.m1;
            if (t7dVar != null) {
                t7dVar.a();
                this.m1 = null;
            }
            t7d t7dVar2 = this.n1;
            if (t7dVar2 != null) {
                t7dVar2.a();
                this.n1 = null;
            }
            c76 c76Var = this.p1;
            if (c76Var != null && (hashSet = be6.n) != null) {
                hashSet.remove(c76Var);
            }
        }
    }

    public final void f0(Intent intent, u11 u11Var) {
        super.onNewIntent(intent);
        Z();
        F();
        V(intent, true, false, false, u11Var, true, false);
    }

    public final void g0() {
        if (this.Z0 != null) {
            if (o21.a) {
                mf4.b("cancel lockRunnable onPasscodePause");
            }
            bm.r(this.Z0);
            this.Z0 = null;
        }
        if (bna.r.length() != 0) {
            bna.A = (int) (SystemClock.elapsedRealtime() / 1000);
            qw3 qw3Var = new qw3(this, (byte) 21);
            this.Z0 = qw3Var;
            if (bna.w) {
                bm.g3(qw3Var, 1000L);
                if (o21.a) {
                    mf4.b("schedule app lock in 1000");
                }
            } else if (bna.x != 0) {
                if (o21.a) {
                    mf4.b("schedule app lock in " + ((bna.x * 1000) + 1000));
                }
                bm.g3(this.Z0, (bna.x * 1000) + 1000);
            }
        } else {
            bna.A = 0;
        }
        bna.x();
    }

    @Override
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        boolean z;
        if (bm.R1()) {
            boolean z2 = eVar instanceof bm3;
            if (!z2 && !(eVar instanceof cp6)) {
                if ((eVar instanceof kw1) && !((kw1) eVar).W7()) {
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
                                if (njc.h(i).o()) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if ((eVar instanceof nn6) && i == -1) {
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
                if (z && z2 && !((bm3) eVar).J3()) {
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
            if (o21.a) {
                mf4.b("cancel lockRunnable onPasscodeResume");
            }
            bm.r(this.Z0);
            this.Z0 = null;
        }
        if (bm.q2(true)) {
            K0(true, false, -1, -1, null);
        }
        if (bna.A != 0) {
            bna.A = 0;
            bna.x();
            if (o21.a) {
                mf4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    public final void i0() {
        de deVar = this.V0;
        if (deVar != null) {
            try {
                deVar.dismiss();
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
        if (bm.R1()) {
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
        nn6 nn6Var = new nn6();
        k56 k56Var = new k56(this, (byte) 1);
        nn6Var.G = (byte) 3;
        nn6Var.a = 12;
        nn6Var.g0 = k56Var;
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
                valueOf.setSpan(new gvb(obj, 0), indexOf, i, 0);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            de deVar = alertDialog$Builder.a;
            deVar.S = valueOf;
            deVar.U = kh6.M0(2131751159, null);
            alertDialog$Builder.j(kh6.M0(2131752522, null), new g64(this, nn6Var, (byte) 11));
            js8.y(null, 2131752563, alertDialog$Builder, null);
            return;
        }
        t0(nn6Var);
    }

    @Override
    public final boolean l(org.telegram.ui.ActionBar.ActionBarLayout r13, defpackage.gq5 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.l(org.telegram.ui.ActionBar.ActionBarLayout, gq5):boolean");
    }

    public final void l0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num == null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            t0(f8c.G0(this, bundle));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.channel = xi7.s1(this.P).h1(-j);
        tL_channels_getMessages.id.add(num);
        ConnectionsManager.getInstance(this.P).sendRequest(tL_channels_getMessages, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.C1;
                bm.f3(new v56(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
            }
        });
    }

    public final void m0(int i, long j, TLRPC.TL_error tL_error) {
        kw1 kw1Var = new kw1(j07.k(j, "user_id"));
        t0(kw1Var);
        bm.g3(new ry5(tL_error, kw1Var, xi7.s1(i).X1(Long.valueOf(j))), 300L);
    }

    public final void n0(int i, String str, String str2, u11 u11Var) {
        if (u11Var != null) {
            u11Var.d();
        }
        xi7 s1 = xi7.s1(i);
        TLRPC.TL_contacts_importContactToken tL_contacts_importContactToken = new TLRPC.TL_contacts_importContactToken();
        tL_contacts_importContactToken.token = str;
        ConnectionsManager.getInstance(i).sendRequest(tL_contacts_importContactToken, new nv0(this, u11Var, s1, i, str2, (byte) 5));
    }

    public final void o0(int i, String str, String str2, u11 u11Var) {
        if (u11Var != null) {
            u11Var.d();
        }
        xi7 s1 = xi7.s1(i);
        s1.a2().a(str, null, new d76(this, s1, u11Var, i, str2, (byte) 0));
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
            if (bm.R1()) {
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
            if (menu != null && !this.p0.q(menu) && bm.R1() && !this.r0.q(menu)) {
                this.q0.q(menu);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.p0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.E;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.D0 = true;
            if (bm.R1()) {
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
        ie8 currentPeerView;
        ao2 ao2Var;
        VoIPService sharedInstance;
        boolean z = false;
        if (bna.r.length() != 0 && bna.A != 0) {
            bna.A = 0;
            if (o21.a) {
                mf4.b("reset lastPauseTime onActivityResult");
            }
            njc.h(this.P).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.G = canDrawOverlays;
            if (canDrawOverlays) {
                xe5 xe5Var = xe5.o5;
                if (xe5Var != null) {
                    xe5Var.F();
                }
                dz9 dz9Var = dz9.Q0;
                if (dz9Var != null) {
                    dz9Var.e();
                }
                bm.g3(new k56(this, (byte) 4), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        String str = null;
        if (i >= 22336 && i <= 22399) {
            c95 c95Var = mxe.b;
            if (c95Var != null && c95Var.e == this && c95Var.f && c95Var.g == i) {
                if (i2 != -1) {
                    str = "AUTH_CANCELED";
                }
                c95Var.c(str);
            }
        } else if (i == 520) {
            if (i2 == -1 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                VideoCapturerDevice.mediaProjectionPermissionResultData = intent;
                sharedInstance.createCaptureDevice(true);
            }
        } else if (i == 140) {
            ej6 f = ej6.f(this.P);
            if (i2 == -1) {
                z = true;
            }
            Utilities.d.b(new mjc((byte) 25, f, z));
        } else if (i == 521) {
            sg2 sg2Var = this.q1;
            if (sg2Var != null) {
                if (i2 == -1) {
                    z = true;
                }
                sg2Var.a(Boolean.valueOf(z));
                this.q1 = null;
            }
        } else {
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null && (ao2Var = themeEditorView.m) != null) {
                ao2Var.x(i, i2, intent);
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
                                o51 o51Var = currentPeerView.i2;
                                if (o51Var != null) {
                                    o51Var.dismiss();
                                }
                                currentPeerView.U(true);
                            }
                        }
                    } else {
                        currentPeerView.d0();
                        o51 o51Var2 = currentPeerView.i2;
                        if (o51Var2 != null) {
                            o51Var2.p1.z0(i, intent, null);
                        }
                    }
                }
            }
            if (bm.R1()) {
                ActionBarLayout actionBarLayout2 = this.r0;
                if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                    this.r0.getFragmentStack().get(this.r0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
                ActionBarLayout actionBarLayout3 = this.q0;
                if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                    this.q0.getFragmentStack().get(this.q0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
            }
            dv7.e().k(dv7.h5, Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
    }

    @Override
    public final void onBackPressed() {
        if (d0(true)) {
            if (bm.R1()) {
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
        bm.v(this, configuration);
        this.t1.a();
        bm.u3(getWindow());
        super.onConfigurationChanged(configuration);
        pe3 b = pe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        LaunchActivity launchActivity = (LaunchActivity) b.f;
        if (launchActivity == null || !bm.I1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                gp4 gp4Var = ((nm8) arrayList.get(i2)).e;
                if (gp4Var != null) {
                    boolean z = gp4Var.d;
                    if (gp4Var.j != null && !gp4Var.N) {
                        Activity activity = gp4Var.c;
                        bm.v(activity, activity.getResources().getConfiguration());
                        tm4.c = null;
                        tm4.d = null;
                        if (z) {
                            gp4Var.D = 1.0f;
                            i = gp4Var.A;
                            j = gp4Var.B;
                        } else {
                            Point point = bm.q;
                            gp4Var.D = (Math.min(point.x, point.y) - (gp4.n() * 2.0f)) / gp4Var.i();
                            i = (int) (gp4Var.i() * gp4Var.C);
                            km8 km8Var = gp4Var.b;
                            int Z = km8Var.Z();
                            int x0 = km8Var.x0();
                            if (Z > 0 && x0 > 0) {
                                f = x0 / Z;
                            } else {
                                f = 0.5625f;
                            }
                            j = (int) (((int) (gp4.j(f) * f)) * gp4Var.C);
                        }
                        if (gp4Var.A != i || gp4Var.B != j) {
                            WindowManager.LayoutParams layoutParams = gp4Var.f;
                            gp4Var.A = i;
                            layoutParams.width = i;
                            gp4Var.B = j;
                            layoutParams.height = j;
                            gp4Var.v();
                        }
                        fya fyaVar = gp4Var.G;
                        fyaVar.b = gp4Var.E;
                        fyaVar.c = true;
                        fyaVar.m.i = gp4.p(f2, gp4Var.A);
                        gp4Var.G.h();
                        fya fyaVar2 = gp4Var.H;
                        fyaVar2.b = gp4Var.F;
                        fyaVar2.c = true;
                        fyaVar2.m.i = gp4.e(f3, gp4Var.B);
                        gp4Var.H.h();
                    }
                }
            }
        }
        bm.b3();
        Z();
        F();
        bm.f3(new k56(this, (byte) 5));
        wx3 wx3Var = wx3.N1;
        if (wx3Var != null) {
            wx3Var.W(configuration);
        }
        lo0 lo0Var = lo0.k1;
        if (lo0Var != null) {
            lo0Var.W(configuration);
        }
        Drawable[] drawableArr = PhotoViewer.f9;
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
                mf4.g(e, true);
            }
        }
        if (nwb.o == 3) {
            nwb.E(false);
        }
    }

    @Override
    public final void onCreate(android.os.Bundle r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.onCreate(android.os.Bundle):void");
    }

    @Override
    public final void onDestroy() {
        wu4 wu4Var;
        ArrayList arrayList;
        i46 i46Var;
        c95 c95Var = mxe.b;
        if (c95Var != null && c95Var.e == this) {
            c95Var.c("AUTH_CANCELED");
            mxe.b.e();
        }
        pe3 b = pe3.b();
        ArrayList arrayList2 = (ArrayList) b.c;
        if (((LaunchActivity) b.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((nm8) arrayList2.get(size)).b();
            }
            ((lpb) b.e).c();
            b.f = null;
            ((ArrayList) b.d).clear();
        }
        int i = 0;
        E1 = false;
        F1--;
        uk ukVar = this.f1;
        if (ukVar != null) {
            unregisterReceiver(ukVar);
            this.f1 = null;
        }
        if (F1 == 0) {
            if (PhotoViewer.m9 != null) {
                PhotoViewer.m9.M();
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
                x76 x76Var = d.k1;
                if (x76Var != null) {
                    x76Var.a();
                    d.k1 = null;
                }
                dv7.f(d.a).n(d, dv7.v);
                dv7.f(d.a).n(d, dv7.n0);
                dv7.f(d.a).n(d, dv7.k0);
                d.s = false;
                d.M = null;
                zs5 zs5Var = d.h0;
                if (zs5Var != null) {
                    zs5Var.a();
                    d.h0 = null;
                }
                d.j();
                if (d.b != null && (i46Var = d.d) != null) {
                    try {
                        if (i46Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
                SecretMediaViewer.w1 = null;
            }
            if (o.F()) {
                o.u().q();
            }
            if (yy2.g0 != null) {
                yy2 e2 = yy2.e();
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
                        mf4.g(e3, true);
                    }
                    yy2.g0 = null;
                    dv7.e().k(dv7.m1, 8);
                }
            }
            xe5 xe5Var = xe5.o5;
            if (xe5Var != null) {
                xe5Var.F();
            }
            dz9 dz9Var = dz9.Q0;
            if (dz9Var != null) {
                dz9Var.e();
            }
            int i2 = nwb.a;
            wx3 wx3Var = wx3.N1;
            if (wx3Var != null) {
                wx3Var.z0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            uo4 uo4Var = fve.a;
            if (uo4Var != null) {
                uo4Var.e.edit().putFloat("x", (float) uo4Var.c.m.i).putFloat("y", (float) uo4Var.d.m.i).commit();
            }
            fve.a = null;
            SparseArray sparseArray = qm.r;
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
                mf4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.h0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.h0);
            }
        } catch (Exception e5) {
            mf4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.j1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.j1);
            }
        } else if (i3 >= 33 && this.j1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.k1);
        }
        e41.h(this.v0);
        VideoAds.dropCache();
        J();
        super.onDestroy();
        e0();
        o54 o54Var = this.e1;
        if (o54Var != null) {
            o54Var.g();
        }
        if (i3 >= 24 && (wu4Var = this.i1) != null) {
            wu4Var.b();
        }
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !bna.B) {
            if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (o.F() && o.u().W) {
                return super.onKeyUp(i, keyEvent);
            }
            if (bm.R1()) {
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
            if (bm.R1()) {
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
        bm.E = z;
        this.t1.a();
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
        gp4 gp4Var;
        om8 om8Var;
        super.onPause();
        G1 = false;
        s9d.q(true);
        pe3 b = pe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.b = false;
            lpb lpbVar = (lpb) b.e;
            LaunchActivity launchActivity = lpbVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && lpbVar.f == null && lpbVar.e != null && bm.I1(launchActivity)) {
                lpbVar.i(lpbVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                nm8 nm8Var = (nm8) arrayList.get(i);
                if (nm8Var.c == 1 && (gp4Var = nm8Var.e) != null && !gp4Var.g && (om8Var = gp4Var.l) != null && gp4Var.n != null && om8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = gp4Var.l.getBitmap();
                        if (bitmap != null) {
                            gp4Var.n.setImageBitmap(bitmap);
                            gp4Var.n.setVisibility(0);
                            gp4Var.l.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        mf4.g(th, true);
                    }
                }
            }
        }
        dv7.e().k(dv7.l1, 4096);
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new ox0(this.P, (byte) 5));
        g0();
        this.p0.M();
        if (bm.R1()) {
            ActionBarLayout actionBarLayout = this.r0;
            if (actionBarLayout != null) {
                actionBarLayout.M();
            }
            ActionBarLayout actionBarLayout2 = this.q0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.M();
            }
        }
        d78 d78Var = this.z0;
        if (d78Var != null) {
            d78Var.b.k();
        }
        ArrayList arrayList2 = this.A0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((b78) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.P).setAppPaused(true, false);
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer r0 = PhotoViewer.r0();
            if (r0.k2 != null) {
                r0.B(false, false);
            } else {
                doc docVar = r0.G2;
                if (docVar != null && r0.Z2) {
                    docVar.r0(bm.I1(r0.E));
                }
            }
        }
        gkb gkbVar = gkb.H2;
        if (gkbVar != null) {
            gkbVar.u(false);
            wjb wjbVar = gkbVar.d1;
            if (wjbVar != null) {
                wjbVar.f.u();
            }
            vjb vjbVar = gkbVar.Y0;
            if (vjbVar != null) {
                vjbVar.x(0, true);
            }
        }
        vtc.a(this);
        etc etcVar = etc.m1;
        if (etcVar != null) {
            boolean isInteractive = ((PowerManager) etcVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(etcVar.b);
            if (!canDrawOverlays && !g5f.a(etcVar.b)) {
                z = false;
            } else {
                z = true;
            }
            if (etcVar.D0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = etc.m1.u0.getMeasuredHeight();
                etc etcVar2 = etc.m1;
                vtc.f(etcVar2.b, etcVar2.a, etcVar2.u0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = etc.m1.r0;
                if (windowInsets != null) {
                    vtc.W = windowInsets.getSystemWindowInsetTop();
                    etc.m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (etcVar.n0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (vtc.d() != null) {
                vtc.d().e();
            }
        } else if (vtc.d() != null) {
            vtc.d().e();
        }
        HashMap hashMap = vxa.n;
        if (hashMap != null) {
            for (vxa vxaVar : hashMap.values()) {
                uxa uxaVar = vxaVar.f;
                if (uxaVar != null) {
                    uxaVar.b = true;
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
        ((lpb) pe3.b().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((lpb) pe3.b().e).f(pictureInPictureUiState);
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
        if (bm.R1()) {
            if (this.r0.getFragmentStack().size() != 0) {
                this.r0.getFragmentStack().get(this.r0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            if (this.q0.getFragmentStack().size() != 0) {
                this.q0.getFragmentStack().get(this.q0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
        }
        etc.h(iArr, i);
        gkb gkbVar = gkb.H2;
        if (gkbVar != null) {
            g83 g83Var = gkbVar.a;
            Activity activity = gkbVar.b;
            if (iArr != null && iArr.length == 1 && iArr[0] == 0) {
                z = true;
            } else {
                z = false;
            }
            if (i == 111) {
                gkbVar.t2 = !z;
                if (z && gkbVar.g0 == 0) {
                    gkbVar.B0.setCameraThumb(null);
                    if (CameraController.getInstance().isCameraInitied()) {
                        gkbVar.q();
                    } else {
                        CameraController.getInstance().initCamera(new pib(gkbVar, (byte) 0));
                    }
                }
            } else if (i == 114) {
                if (z) {
                    MediaController.R();
                    gkbVar.d(true);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g83Var, activity);
                    int i2 = nwb.L5;
                    alertDialog$Builder.l(2131624122, 72, nwb.x0(null, i2, false), null);
                    alertDialog$Builder.m(i2, null);
                    SpannableStringBuilder V2 = bm.V2(kh6.M0(2131746965, null));
                    de deVar = alertDialog$Builder.a;
                    deVar.U = V2;
                    alertDialog$Builder.j(kh6.M0(2131746966, null), new wib(gkbVar, (byte) 1));
                    alertDialog$Builder.g(kh6.M0(2131751730, null), null);
                    deVar.show();
                }
            } else if (i == 112) {
                if (!z) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, g83Var, activity);
                    int i3 = nwb.L5;
                    alertDialog$Builder2.l(2131624120, 72, nwb.x0(null, i3, false), null);
                    alertDialog$Builder2.m(i3, null);
                    SpannableStringBuilder V22 = bm.V2(kh6.M0(2131746975, null));
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.U = V22;
                    alertDialog$Builder2.j(kh6.M0(2131746966, null), new wib(gkbVar, (byte) 3));
                    alertDialog$Builder2.g(kh6.M0(2131751730, null), null);
                    deVar2.show();
                }
            } else if (i == 115) {
                if (!z) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, g83Var, activity);
                    int i4 = nwb.L5;
                    alertDialog$Builder3.l(2131624122, 72, nwb.x0(null, i4, false), null);
                    alertDialog$Builder3.m(i4, null);
                    SpannableStringBuilder V23 = bm.V2(kh6.M0(2131746979, null));
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.U = V23;
                    alertDialog$Builder3.j(kh6.M0(2131746966, null), new wib(gkbVar, (byte) 6));
                    alertDialog$Builder3.g(kh6.M0(2131751730, null), null);
                    deVar3.show();
                } else {
                    v23 v23Var = gkbVar.z2;
                    if (v23Var != null) {
                        v23Var.run();
                    }
                }
                gkbVar.z2 = null;
            }
        }
        dv7.e().k(dv7.i5, Integer.valueOf(i), strArr, iArr);
        SparseIntArray sparseIntArray = this.b1;
        if (sparseIntArray.get(i, -1) >= 0) {
            int i5 = sparseIntArray.get(i, -1);
            sparseIntArray.delete(i);
            dv7.e().k(dv7.t5, Integer.valueOf(i5));
        }
        dv7.e().k(dv7.u5, Integer.valueOf(i), strArr, iArr);
    }

    @Override
    public final void onResume() {
        qi9 qi9Var;
        int i;
        boolean z;
        LaunchActivity launchActivity;
        super.onResume();
        s9d.q(false);
        G1 = true;
        pe3 b = pe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        ArrayList arrayList2 = (ArrayList) b.d;
        if (this == ((LaunchActivity) b.f)) {
            b.b = true;
            lpb lpbVar = (lpb) b.e;
            if (lpbVar.f != null && (launchActivity = lpbVar.b) != null && !bm.I1(launchActivity)) {
                lpbVar.d();
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                nm8 nm8Var = (nm8) arrayList.get(i2);
                gp4 gp4Var = nm8Var.e;
                if (gp4Var != null && nm8Var.c == 1 && gp4Var.h && !gp4Var.N) {
                    if (!gp4Var.d && gp4Var.b.I() && Settings.canDrawOverlays(gp4Var.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != gp4Var.g) {
                        gp4Var.m();
                        gp4Var.a();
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
        if (nwb.o == 3) {
            nwb.E(false);
        }
        ej6[] ej6VarArr = ej6.P;
        int i4 = 0;
        while (true) {
            if (i4 >= 4) {
                break;
            }
            if (njc.h(i4).o() && !ej6.f(i4).J.isEmpty()) {
                ej6.q();
                break;
            }
            i4++;
        }
        I(true);
        dv7.e().k(dv7.m1, 4096);
        MediaController z2 = MediaController.z();
        ViewGroup view = this.p0.getView();
        this.s1 = view;
        z2.L0 = view;
        org.telegram.messenger.a.x = false;
        xi7.s1(this.P).i5(null);
        I0();
        Utilities.d.b(new qo3((byte) 22));
        D(0);
        by4 by4Var = by4.n;
        if (by4Var != null) {
            a01 a01Var = by4Var.l;
            if (by4Var.e) {
                bm.r(by4Var.k);
                if (!by4Var.i && a01Var.a < 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                a01Var.a = -1L;
                by4Var.i = false;
                by4Var.d(i, 0);
            }
        }
        h0();
        d78 d78Var = this.z0;
        if (d78Var != null && d78Var.b.getVisibility() == 0) {
            this.p0.l();
            if (bm.R1()) {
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
                ((b78) obj2).l();
            }
        } else {
            this.p0.N();
            if (bm.R1()) {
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
            zk8 zk8Var = r0.f0;
            if (zk8Var != null) {
                zk8Var.invalidate();
                bm.g3(new xh7(r0, 0, (byte) 10), 100L);
            }
            doc docVar = r0.G2;
            if (docVar != null) {
                docVar.o0(docVar.S() + 1);
                if (r0.Z2) {
                    r0.G2.r0(true);
                }
            }
            ek8 ek8Var = r0.M1;
            if (ek8Var != null && (qi9Var = ek8Var.w0.d) != null) {
                qi9Var.postRunnable(qi9Var.x);
            }
        }
        gkb gkbVar = gkb.H2;
        if (gkbVar != null) {
            gkbVar.P();
        }
        if (njc.h(njc.t0).a0 != null) {
            int i6 = njc.t0;
            L0(i6, njc.h(i6).a0);
        } else {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = bna.e1;
            if (tL_help_appUpdate != null && tL_help_appUpdate.can_not_skip) {
                int i7 = njc.t0;
                if (this.C0 == null) {
                    ?? frameLayout = new FrameLayout(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = nwb.d6;
                    frameLayout.x = new GradientDrawable(orientation, new int[]{nwb.x0(null, i8, false), 0});
                    frameLayout.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{nwb.x0(null, i8, false), 0});
                    lxb.h(i8, null, frameLayout);
                    int i9 = (int) (bm.m / bm.p);
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, bm.M(176.0f) + bm.m));
                    ?? imageView = new ImageView(this);
                    imageView.f(2131624170, 108, 108, null);
                    imageView.d();
                    imageView.getAnimatedDrawable().G(1);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setPadding(0, 0, 0, bm.M(14.0f));
                    frameLayout2.addView((View) imageView, k1f.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    imageView.setOnClickListener(new am0(frameLayout));
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    frameLayout.f = scrollView;
                    bm.x3(scrollView, nwb.x0(null, nwb.s8, false));
                    scrollView.setPadding(0, bm.M(16.0f), 0, bm.M(16.0f));
                    scrollView.setClipToPadding(false);
                    frameLayout.addView(scrollView, k1f.d(-1, -1.0f, 51, 27.0f, i9 + 178, 27.0f, 130.0f));
                    scrollView.addView(frameLayout3);
                    TextView textView = new TextView(this);
                    int i10 = nwb.G6;
                    lxb.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(bm.o());
                    textView.setText(kh6.M0(2131743404, null));
                    frameLayout3.addView(textView, k1f.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    frameLayout.a = textView2;
                    lxb.X(textView2, i10, null);
                    lxb.G(textView2, nwb.J6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new xl((byte) 0));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                    frameLayout3.addView(textView2, k1f.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    kd kdVar = new kd(this, (byte) 3);
                    frameLayout.d = kdVar;
                    kdVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    kdVar.setBackgroundDrawable(ewb.f(nwb.Di, 4.0f));
                    kdVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    frameLayout.addView(kdVar, k1f.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    kdVar.setOnClickListener(new am0(frameLayout, this));
                    TextView textView3 = new TextView(this);
                    frameLayout.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(bm.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    kdVar.addView(textView3, k1f.e(-2, -2, 17));
                    kd kdVar2 = new kd((byte) 4, this, (Object) frameLayout);
                    frameLayout.c = kdVar2;
                    kdVar2.setWillNotDraw(false);
                    kdVar2.setAlpha(0.0f);
                    kdVar2.setScaleX(0.1f);
                    kdVar2.setScaleY(0.1f);
                    kdVar2.setVisibility(4);
                    na9 na9Var = new na9(kdVar2);
                    frameLayout.e = na9Var;
                    na9Var.d(null, true, false);
                    na9Var.o = -1;
                    kdVar.addView(kdVar2, k1f.e(36, 36, 17));
                    this.C0 = frameLayout;
                    this.y0.addView((View) frameLayout, k1f.c(-1.0f, -1));
                }
                bm0 bm0Var = this.C0;
                bm0Var.w = 0;
                bm0Var.n = tL_help_appUpdate;
                bm0Var.s = i7;
                TLRPC.Document document = tL_help_appUpdate.document;
                if (document instanceof TLRPC.TL_document) {
                    bm0Var.r = hf4.s(null, document);
                }
                if (bm0Var.getVisibility() != 0) {
                    bm0Var.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_appUpdate.text);
                pa7.b(spannableStringBuilder, tL_help_appUpdate.entities, false, false, false, false, 0);
                bm0Var.a.setText(spannableStringBuilder);
                boolean z3 = tL_help_appUpdate.document instanceof TLRPC.TL_document;
                TextView textView4 = bm0Var.b;
                if (z3) {
                    textView4.setText(kh6.M0(2131743410, null).concat(String.format(Locale.US, " (%1$s)", bm.j0(tL_help_appUpdate.document.size, false, false))));
                } else {
                    textView4.setText(kh6.M0(2131743410, null));
                }
                dv7.f(bm0Var.s).b(bm0Var, dv7.a2);
                dv7.f(bm0Var.s).b(bm0Var, dv7.b2);
                dv7.f(bm0Var.s).b(bm0Var, dv7.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.G = Settings.canDrawOverlays(this);
        vtc.a(this);
        etc etcVar = etc.m1;
        if (etcVar != null) {
            if (vtc.d() != null) {
                vtc.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                etcVar.y();
            } else if (VoIPService.getSharedState() == null) {
                etcVar.u0.b();
            }
            etcVar.J0 = ((KeyguardManager) etcVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (vtc.d() != null) {
                vtc.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (vtc.d() != null) {
            vtc.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        Z();
        HashMap hashMap = vxa.n;
        if (hashMap != null) {
            for (vxa vxaVar : hashMap.values()) {
                uxa uxaVar = vxaVar.f;
                if (uxaVar != null) {
                    uxaVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        wt wtVar = J1;
        if (wtVar != null) {
            wtVar.run();
            J1 = null;
        }
        xi7 s1 = xi7.s1(this.P);
        if (!s1.x3.contains("SETUP_LOGIN_EMAIL") && !s1.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            return;
        }
        Utilities.d.b(new kg7(xi7.s1(this.P), (byte) 9));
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
        gp4 gp4Var;
        super.onStop();
        c95 c95Var = mxe.b;
        if (c95Var != null && c95Var.e == this && Build.VERSION.SDK_INT < 30) {
            c95 c95Var2 = mxe.b;
            if (!c95Var2.f) {
                c95Var2.c("AUTH_CANCELED");
                mxe.b.e();
            }
        }
        this.r1 = false;
        pe3 b = pe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.a = false;
            ((lpb) b.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                nm8 nm8Var = (nm8) arrayList.get(i);
                byte b2 = nm8Var.c;
                km8 km8Var = nm8Var.a;
                if (b2 == 1 && (gp4Var = nm8Var.e) != null && !gp4Var.g && km8Var.H0()) {
                    km8Var.b();
                    nm8Var.e();
                }
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().g1();
        }
        v11.z(this);
        org.telegram.messenger.a.y = true;
        fg5.k(this);
        xe5 xe5Var = xe5.o5;
        if (xe5Var != null) {
            xe5Var.h1();
        }
        dz9 dz9Var = dz9.Q0;
        if (dz9Var != null) {
            dz9Var.I0 = true;
            dz9Var.v();
        }
    }

    @Override
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.h1 = false;
    }

    @Override
    public final void onUserLeaveHint() {
        ((lpb) pe3.b().e).g();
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
                ((org.telegram.ui.ActionBar.e) nq1.o(1, actionBarLayout.V0)).onUserLeaveHint();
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
        zeb a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i < jArr2.length) {
                TLRPC.User X1 = xi7.s1(this.P).X1(Long.valueOf(jArr2[i]));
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
            reb O1 = xi7.s1(this.P).O1();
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
                    TLRPC.User X12 = xi7.s1(this.P).X1(Long.valueOf(jArr2[i2]));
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
                    i4 = i8f.c(i4, 1, jArr2[i4], arrayList4);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = i8f.c(i4, 1, jArr2[i4], arrayList3);
                }
            }
            if (!arrayList4.isEmpty() && z) {
                xi7 s1 = xi7.s1(this.P);
                int[] iArr = {arrayList4.size()};
                ry5 ry5Var = new ry5(this, iArr, jArr2, (byte) 7);
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    long longValue = ((Long) arrayList4.get(i5)).longValue();
                    TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
                    TLRPC.InputPeer j1 = s1.j1(longValue);
                    tL_stories_getPeerStories.peer = j1;
                    if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.P).sendRequest(tL_stories_getPeerStories, new pe7(s1, longValue, ry5Var, (byte) 3));
                    }
                }
                return;
            }
            long e = njc.h(this.P).e();
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                long n = gi3.n(((TL_stories.PeerStories) arrayList2.get(i6)).peer);
                if (n != e && !arrayList3.contains(Long.valueOf(n)) && O1.K(n)) {
                    arrayList3.add(Long.valueOf(n));
                }
            }
            if (!arrayList3.isEmpty()) {
                if (Q instanceof bm3) {
                    try {
                        a = zeb.a(((bm3) Q).F0.h);
                    } catch (Exception unused) {
                    }
                    zeb zebVar = a;
                    Q.getOrCreateStoryViewer().z();
                    Q.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, zebVar, false);
                }
                a = null;
                zeb zebVar2 = a;
                Q.getOrCreateStoryViewer().z();
                Q.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, zebVar2, false);
            }
        }
    }

    public final void q0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        keb kebVar;
        keb z2;
        pa7 f;
        pa7 f2;
        TL_stories.StoryItem storyItem2;
        reb O1 = xi7.s1(this.P).O1();
        TL_stories.PeerStories x = O1.x(j);
        zeb zebVar = null;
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
                    if (Q instanceof bm3) {
                        try {
                            zebVar = zeb.a(((bm3) Q).F0.h);
                        } catch (Exception unused) {
                        }
                    }
                    zeb zebVar2 = zebVar;
                    Q.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        Q.getOrCreateStoryViewer().w1 = true;
                    }
                    Q.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, zebVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            keb z3 = O1.z(0, -1, j, true);
            if (z3 != null && (f2 = z3.f(i)) != null) {
                storyItem = f2.l;
            } else {
                z3 = null;
            }
            if (storyItem == null && (z2 = O1.z(1, -1, j, true)) != null && (f = z2.f(i)) != null) {
                storyItem = f.l;
                kebVar = z2;
            } else {
                kebVar = z3;
            }
            if (storyItem != null && kebVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e Q2 = Q();
                if (Q2 == null) {
                    return;
                }
                if (Q2 instanceof bm3) {
                    try {
                        zebVar = zeb.a(((bm3) Q2).F0.h);
                    } catch (Exception unused2) {
                    }
                }
                zeb zebVar3 = zebVar;
                Q2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    Q2.getOrCreateStoryViewer().w1 = true;
                }
                Q2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, kebVar, null, zebVar3, false);
                return;
            }
        }
        TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
        tL_stories_getStoriesByID.peer = xi7.s1(this.P).j1(j);
        tL_stories_getStoriesByID.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.P).sendRequest(tL_stories_getStoriesByID, new b76(this, i, j, z));
    }

    @Override
    public final boolean r(defpackage.bm3 r49, java.util.ArrayList r50, final java.lang.CharSequence r51, boolean r52, boolean r53, int r54, final int r55, defpackage.f8c r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.r(bm3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, f8c):boolean");
    }

    public final void r0(TLRPC.TL_theme tL_theme, TLRPC.TL_wallPaper tL_wallPaper, mwb mwbVar) {
        int i = mwbVar.g0;
        boolean z = false;
        lwb d = mwbVar.d(tL_theme, this.P, 0);
        mwbVar.a0 = mwbVar.Z;
        mwbVar.u(d.a);
        d.s = tL_wallPaper;
        if (i != mwbVar.g0) {
            z = true;
        }
        t0(new dzb(mwbVar, z, 0, false, false));
    }

    public final void s0(final int r16, int r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, org.telegram.tgnet.TLRPC.TL_forumTopic r20, final java.lang.Runnable r21, final java.lang.String r22, final java.lang.Integer r23, final byte[] r24, final int r25, final java.util.ArrayList r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.s0(int, int, org.telegram.tgnet.TLRPC$Chat, int, org.telegram.tgnet.TLRPC$TL_forumTopic, java.lang.Runnable, java.lang.String, java.lang.Integer, byte[], int, java.util.ArrayList, int):void");
    }

    @Override
    public final void setRequestedOrientation(int i) {
        bm.g = -10;
        bm.h = -10;
        bm.i = null;
        super.setRequestedOrientation(i);
    }

    public final void t0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) N()).S(eVar);
    }

    @Override
    public final boolean u(defpackage.bm3 r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.u(bm3):boolean");
    }

    public final boolean u0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) N()).U(eVar, z, z2);
    }

    public final void v0(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i < arrayList.size()) {
                if (arrayList.get(i) instanceof fy0) {
                    fy0 fy0Var = (fy0) arrayList.get(i);
                    if (fy0Var.isShowing() && fy0Var.J == j) {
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
                e54 v = this.p0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                c76 c76Var = new c76(this, (byte) 0);
                TLRPC.User X1 = xi7.s1(this.P).X1(Long.valueOf(j));
                if (X1 != null) {
                    c76Var.a(X1);
                    return;
                } else {
                    ml7.a0(this.P).a.b(new tg2(this, j, c76Var, (byte) 27));
                    return;
                }
            }
        }
    }

    public final void w0(Long l, g76 g76Var, u11 u11Var, vd2 vd2Var) {
        ii1 G0 = xi7.s1(this.P).G0();
        if (u11Var != null) {
            u11Var.d();
        }
        G0.a(l.longValue(), new aa5(this, u11Var, g76Var, G0, l, vd2Var, (byte) 2));
    }

    public final void x0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final u11 u11Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final TLRPC.User user, final g76 g76Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        TLRPC.TL_messages_getBotApp tL_messages_getBotApp = new TLRPC.TL_messages_getBotApp();
        TLRPC.TL_inputBotAppShortName tL_inputBotAppShortName = new TLRPC.TL_inputBotAppShortName();
        tL_inputBotAppShortName.bot_id = xi7.s1(i).q1(user);
        tL_inputBotAppShortName.short_name = str26;
        tL_messages_getBotApp.app = tL_inputBotAppShortName;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getBotApp, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.C1;
                final u11 u11Var2 = u11Var;
                if (u11Var2 != null) {
                    u11Var2.b();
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
                    bm.f3(new Runnable() {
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
                            launchActivity2.B0(i13, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, z24, num5, l5, l6, num6, str71, hashMap3, str72, str73, str74, str75, tL_wallPaper3, str76, str77, str78, str79, z25, str80, z26 ? 1 : 0, i8, str53, str54, str55, null, null, u11Var2, z13, i9, false, i10, i11, null, null, z20, str56, z14, z15, z16, z21, z22, str57, null, z23, null);
                        }
                    });
                    return;
                }
                final TLRPC.TL_messages_botApp tL_messages_botApp = (TLRPC.TL_messages_botApp) tLObject;
                final g76 g76Var2 = g76Var;
                final TLRPC.User user2 = user;
                final String str58 = str27;
                final boolean z24 = z6;
                final boolean z25 = z5;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        e eVar;
                        String str59 = LaunchActivity.C1;
                        g76Var2.run();
                        AtomicBoolean atomicBoolean = new AtomicBoolean();
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.e0;
                        l66 l66Var = null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            eVar = (e) k10.g(1, arrayList);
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
                        p66 p66Var = new p66(launchActivity2, eVar, i13, user3, tL_messages_botApp2, atomicBoolean, str60, z26, z27, z28, z29);
                        if (z24) {
                            p66Var.run();
                        } else if (tL_messages_botApp2.inactive && z25) {
                            gm3 gm3Var = new gm3(p66Var, (byte) 20);
                            u11 u11Var3 = u11Var2;
                            if (u11Var3 != null) {
                                l66Var = new l66(u11Var3, (byte) 0);
                            }
                            l6d.a(launchActivity2, gm3Var, l66Var);
                        } else if (!tL_messages_botApp2.request_write_access && !z29) {
                            p66Var.run();
                        } else {
                            dk.m(eVar, atomicBoolean, user3, p66Var);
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
        ofArgb.addUpdateListener(new a76(this, (byte) 1));
        this.z1.addListener(new co(this, i, (byte) 5));
        this.z1.setInterpolator(t63.h);
        this.z1.setDuration(320L);
        this.z1.start();
    }

    public final int z0(final int i, final g76 g76Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final TLRPC.Chat chat, final Runnable runnable, final String str, final int i2, final int i3) {
        int longValue;
        if (chat == null) {
            return 0;
        }
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = xi7.l1(chat);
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
                final g76 g76Var2 = g76Var;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.c66.run():void");
                    }
                });
            }
        });
    }

    @Override
    public final void e(int[] iArr) {
    }
}
