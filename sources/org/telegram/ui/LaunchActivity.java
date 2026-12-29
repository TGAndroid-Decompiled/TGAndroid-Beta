package org.telegram.ui;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.Dialog;
import android.app.KeyguardManager;
import android.app.PictureInPictureUiState;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.StrictMode;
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
import android.view.ViewTreeObserver;
import android.view.Window;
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
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class LaunchActivity extends ti0 implements hr5, ax7, um3 {
    public static final String I1 = UUID.randomUUID().toString();
    public static final Pattern J1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean K1;
    public static int L1;
    public static boolean M1;
    public static LaunchActivity N1;
    public static Pattern O1;
    public static ju P1;
    public static LaunchActivity Q1;
    public xz0 A0;
    public ze A1;
    public vu3 B0;
    public ze B1;
    public u98 C0;
    public boolean C1;
    public long D1;
    public jie E0;
    public int[] E1;
    public tm0 F0;
    public ValueAnimator F1;
    public wpb G1;
    public ze H0;
    public int H1;
    public View I0;
    public ze J0;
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
    public q4d U0;
    public String V;
    public xle V0;
    public String W;
    public TLRPC.TL_theme W0;
    public CharSequence X;
    public boolean X0;
    public ArrayList Y;
    public ze Y0;
    public ArrayList Z;
    public ArrayList a0;
    public boolean a1;
    public Uri b0;
    public oea b1;
    public String c0;
    public ru3 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public i64 h1;
    public gl i1;
    public y2g j1;
    public fc5 k0;
    public boolean k1;
    public ArrayList l0;
    public ow4 l1;
    public ArrayList m0;
    public z86 m1;
    public String n0;
    public a96 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public Dialog p1;
    public uoe q0;
    public v51 r0;
    public boolean r1;
    public ActionBarLayout s0;
    public zia s1;
    public ActionBarLayout t0;
    public zia t1;
    public ActionBarLayout u0;
    public c96 v0;
    public k86 v1;
    public FrameLayout w0;
    public ng2 w1;
    public qa1 x0;
    public boolean x1;
    public tx5 y0;
    public ViewGroup y1;
    public x86 z0;
    public final r48 z1;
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
    public final v86 g1 = new Object();
    public int q1 = -1;
    public boolean u1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.z1 = new r48(this);
        this.H1 = 0;
    }

    public static void D0(j5 j5Var, an3 an3Var, CharSequence charSequence, long j, dc7 dc7Var, long j2, boolean z, int i, int i2) {
        boolean z2;
        voa voaVar;
        voa voaVar2;
        int i3 = j5Var.a;
        if (an3Var != null && (voaVar2 = an3Var.L2) != null && !voaVar2.n) {
            z2 = false;
        } else {
            z2 = true;
        }
        d5d d5dVar = null;
        if (z2 && an3Var != null && (voaVar = an3Var.L2) != null) {
            d5dVar = voaVar.getLoadedWebPage();
        }
        d5d d5dVar2 = d5dVar;
        if (!TextUtils.isEmpty(charSequence)) {
            if (d5dVar2 == null && z2) {
                oha.Z(j5Var, charSequence, j, j2, z, i, i2);
                return;
            }
            CharSequence G = oha.G(charSequence);
            if (G != null && G.length() != 0) {
                CharSequence[] charSequenceArr = {G};
                oha.B(i3).q0(mha.c(charSequenceArr[0].toString(), j, dc7Var, dc7Var, d5dVar2, z2, zz6.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
            }
        }
    }

    public static void E(int i) {
        LaunchActivity launchActivity = Q1;
        if (launchActivity != null) {
            launchActivity.D(i);
        }
    }

    public static void H0(LaunchActivity launchActivity, int i, wrb wrbVar, String str, boolean z) {
        String I12;
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            long j = wrbVar.bot_id;
            t0g b = t0g.b(i, j, j, wrbVar.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() != null && launchActivity.P().m(b) != null) {
                return;
            }
            k2d b2 = mk7.w1(i).b2(Long.valueOf(wrbVar.bot_id));
            if (b2 == null) {
                I12 = null;
            } else {
                I12 = mk7.w1(i).I1(b2.restriction_reason);
            }
            if (!TextUtils.isEmpty(I12)) {
                mk7.w1(i);
                mk7.k5(I12, R);
                return;
            }
            ny0 ny0Var = new ny0(launchActivity, R.getResourceProvider());
            ny0Var.F0 = false;
            ny0Var.B(z);
            ny0Var.p0 = launchActivity;
            ny0Var.x(R, b);
            ny0Var.show();
        }
    }

    public static void L() {
        y54 y54Var;
        ArrayList<zh0> arrayList;
        org.telegram.ui.ActionBar.e T = T();
        if (T != null) {
            if (T.getParentLayout() instanceof ActionBarLayout) {
                y54Var = ((ActionBarLayout) T.getParentLayout()).v();
            } else {
                y54Var = null;
            }
            if (y54Var != null && (arrayList = y54Var.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    y54Var.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<zh0> arrayList2 = T.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    T.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = ny0.e1.iterator();
            while (it.hasNext()) {
                arrayList3.add((ny0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((ny0) obj).m(true);
            }
        }
    }

    public static org.telegram.ui.ActionBar.e N() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.r();
        }
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((ActionBarLayout) ((lr5) h50.g(1, N1.T))).r();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 != null && launchActivity2.O() != null) {
            return ((ActionBarLayout) N1.O()).r();
        }
        return null;
    }

    public static org.telegram.ui.ActionBar.e R() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.getLastFragment();
        }
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((lr5) h50.g(1, N1.T)).getLastFragment();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 != null && launchActivity2.O() != null) {
            return N1.O().getLastFragment();
        }
        return null;
    }

    public static org.telegram.ui.ActionBar.e T() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.getSafeLastFragment();
        }
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((lr5) h50.g(1, N1.T)).getSafeLastFragment();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 != null && launchActivity2.O() != null) {
            return N1.O().getSafeLastFragment();
        }
        return null;
    }

    public static String U(int i, String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        if (str2 == null) {
            return fj6.M0(i, str);
        }
        return str2;
    }

    public static int V(Uri uri) {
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
            Pattern pattern = O1;
            if (pattern == null) {
                pattern = Pattern.compile("^\\??(?:(\\d+)[dD])?(?:(\\d+)h)?(?:(\\d+)[mM])?(?:(\\d+)[sS])?$");
                O1 = pattern;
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
                        ug4.g(e, true);
                        return -1;
                    }
                }
                return -1;
            }
        }
        return -1;
    }

    public static void Z(View view) {
        if (view.getLayerType() != 0) {
            view.invalidate();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Z(viewGroup.getChildAt(i));
            }
        }
    }

    public static void b0(float f, float f2, float f3) {
        View decorView;
        wpb wpbVar;
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && (decorView = launchActivity.getWindow().getDecorView()) != null) {
            if (Build.VERSION.SDK_INT >= 33 && ((wpbVar = launchActivity.G1) == null || ((View) wpbVar.a) != decorView)) {
                launchActivity.G1 = new wpb(decorView);
            }
            wpb wpbVar2 = launchActivity.G1;
            if (wpbVar2 != null) {
                View view = (View) wpbVar2.a;
                ArrayList arrayList = wpbVar2.b;
                if (arrayList.size() < 7) {
                    float max = (Math.max(Math.max(lvh.a(0.0f, 0.0f, f, f2), lvh.a(view.getWidth(), 0.0f, f, f2)), Math.max(lvh.a(0.0f, view.getHeight(), f, f2), lvh.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (nm.p * 1200.0f);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                    vpb vpbVar = new vpb(f, f2, f3);
                    ofFloat.addUpdateListener(new ueb(wpbVar2, vpbVar, (byte) 1));
                    ofFloat.addListener(new wa8(wpbVar2, vpbVar, (byte) 22));
                    ofFloat.setInterpolator(i63.g);
                    ofFloat.setDuration(max * 1000.0f);
                    arrayList.add(vpbVar);
                    wpbVar2.i();
                    ofFloat.start();
                }
            }
        }
    }

    public static d96 d0() {
        LaunchActivity launchActivity = N1;
        if (launchActivity != null) {
            return new d96(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        lj0 lj0Var;
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = z21.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        oj0 e = oj0.e();
        String str = e.a;
        if (str != null && (i = e.b) != 0) {
            lj0Var = new lj0(str, i, e.c);
        } else {
            lj0Var = null;
        }
        boolean z3 = this.u1;
        this.u1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        lh7 lh7Var = new lh7(this, z3, lj0Var, (byte) 28);
        ((ApplicationLoaderImpl) aVar).getClass();
        oj0.e().a(lh7Var, z);
    }

    public final int A0(final int i, final m66 m66Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final bxb bxbVar, final Runnable runnable, final String str, final int i2, final int i3) {
        int longValue;
        if (bxbVar == null) {
            return 0;
        }
        final ?? tLMethod = new TLMethod();
        tLMethod.peer = mk7.o1(bxbVar);
        if (num2 != null) {
            longValue = num.intValue();
        } else {
            longValue = (int) l.longValue();
        }
        tLMethod.msg_id = longValue;
        return ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.I1;
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i4 = i;
                final bxb bxbVar2 = bxbVar;
                final Long l2 = l;
                final Integer num4 = num2;
                final Integer num5 = num;
                final Runnable runnable2 = runnable;
                final String str3 = str;
                final Integer num6 = num3;
                final byte[] bArr2 = bArr;
                final int i5 = i2;
                final int i6 = i3;
                final w0e w0eVar = tLMethod;
                final m66 m66Var2 = m66Var;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.m76.run():void");
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.S == t9f.w0 && this.s1 != null) {
            return;
        }
        zia ziaVar = this.s1;
        if (ziaVar != null) {
            ziaVar.a();
            this.s1 = null;
        }
        int i = t9f.w0;
        this.S = i;
        zia ziaVar2 = new zia(ex7.f(i), this);
        ziaVar2.b(ex7.t3);
        ziaVar2.b(ex7.J2);
        ziaVar2.b(ex7.l0);
        ziaVar2.b(ex7.f5);
        ziaVar2.b(ex7.V1);
        ziaVar2.b(ex7.O0);
        ziaVar2.b(ex7.h3);
        ziaVar2.b(ex7.i3);
        ziaVar2.b(ex7.j3);
        ziaVar2.b(ex7.T0);
        ziaVar2.b(ex7.e1);
        ziaVar2.b(ex7.P);
        ziaVar2.b(ex7.P0);
        ziaVar2.b(ex7.a2);
        ziaVar2.b(ex7.b2);
        ziaVar2.b(ex7.x1);
        ziaVar2.b(ex7.x2);
        ziaVar2.b(ex7.z1);
        ziaVar2.b(ex7.r5);
        ziaVar2.b(ex7.o5);
        ziaVar2.b(ex7.A5);
        ziaVar2.b(ex7.Z5);
        this.s1 = ziaVar2;
    }

    public final void B0(android.net.Uri r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.B0(android.net.Uri):void");
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            ow4 ow4Var = this.l1;
            if (ow4Var == null && apa.n) {
                ow4Var = ow4.a(this, this.y0);
                this.l1 = ow4Var;
            }
            if (ow4Var != null && !apa.n) {
                ow4Var.b();
                this.l1 = null;
            }
        }
    }

    public final void C0(final int r66, final java.lang.String r67, final java.lang.String r68, final java.lang.String r69, final java.lang.String r70, final java.lang.String r71, final java.lang.String r72, final java.lang.String r73, final java.lang.String r74, final java.lang.String r75, final java.lang.String r76, final java.lang.String r77, final java.lang.String r78, final boolean r79, final java.lang.Integer r80, final java.lang.Long r81, final java.lang.Long r82, final java.lang.Integer r83, final java.lang.String r84, final java.util.HashMap r85, final java.lang.String r86, final java.lang.String r87, final java.lang.String r88, final java.lang.String r89, final defpackage.q4d r90, final java.lang.String r91, final java.lang.String r92, final java.lang.String r93, final java.lang.String r94, final boolean r95, final java.lang.String r96, final int r97, final int r98, final java.lang.String r99, final java.lang.String r100, final java.lang.String r101, final java.lang.String r102, final java.lang.String r103, final defpackage.e21 r104, final boolean r105, final int r106, final boolean r107, final int r108, final int r109, final java.lang.String r110, final java.lang.String r111, final boolean r112, final java.lang.String r113, final boolean r114, final boolean r115, final boolean r116, final boolean r117, final boolean r118, final java.lang.String r119, final java.lang.Integer r120, final boolean r121, final byte[] r122) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.C0(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.String, java.util.HashMap, java.lang.String, java.lang.String, java.lang.String, java.lang.String, q4d, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, e21, boolean, int, boolean, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.String, java.lang.Integer, boolean, byte[]):void");
    }

    public final void D(int i) {
        Q1 = this;
        Set set = v80.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - apa.F) >= 86400) {
            apa.F = currentTimeMillis;
            Utilities.f.b(new xe(currentTimeMillis, pg4.k(4), (byte) 6));
        }
        if (z21.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - apa.G) >= 3600) {
                apa.G = currentTimeMillis2;
                Utilities.f.b(new wx0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT >= 26 && i == 0) || this.C1) {
            return;
        }
        Utilities.e.c(new jx1(this, i, (byte) 2), 2000L);
    }

    public final void E0(int i) {
        this.B0.setInternalNavigationBarColor(i);
        oz0 P = P();
        if (P != null) {
            P.setNavigationBarColor(i);
        }
    }

    public final void F() {
        int i;
        boolean z;
        if (nm.S1() && this.u0 != null) {
            Boolean bool = nm.L;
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
            if (!nm.E && (!nm.R1() || getResources().getConfiguration().orientation == 2)) {
                this.Q0 = false;
                List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    while (1 < fragmentStack.size()) {
                        org.telegram.ui.ActionBar.e eVar = fragmentStack.get(1);
                        if (eVar instanceof yv1) {
                            yv1 yv1Var = (yv1) eVar;
                            yv1Var.r5 = true;
                            yv1Var.s5 = true;
                        }
                        eVar.onPause();
                        eVar.onFragmentDestroy();
                        eVar.setParentLayout(null);
                        fragmentStack.remove(eVar);
                        this.u0.b(-1, eVar);
                    }
                    u98 u98Var = this.C0;
                    if (u98Var == null || u98Var.b.getVisibility() != 0) {
                        this.s0.W(true, true);
                        this.u0.W(true, true);
                    }
                }
                ViewGroup view = this.u0.getView();
                if (this.u0.getFragmentStack().isEmpty()) {
                    i = 8;
                } else {
                    i = 0;
                }
                view.setVisibility(i);
                qa1 qa1Var = this.x0;
                if (!this.u0.getFragmentStack().isEmpty()) {
                    i2 = 8;
                }
                qa1Var.setVisibility(i2);
                return;
            }
            this.Q0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = this.u0.getFragmentStack();
            if (!fragmentStack2.isEmpty()) {
                while (fragmentStack2.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar2 = fragmentStack2.get(0);
                    if (eVar2 instanceof yv1) {
                        yv1 yv1Var2 = (yv1) eVar2;
                        yv1Var2.r5 = true;
                        yv1Var2.s5 = true;
                    }
                    eVar2.onPause();
                    eVar2.onFragmentDestroy();
                    eVar2.setParentLayout(null);
                    fragmentStack2.remove(eVar2);
                    this.s0.b(-1, eVar2);
                }
                u98 u98Var2 = this.C0;
                if (u98Var2 == null || u98Var2.b.getVisibility() != 0) {
                    this.s0.W(true, true);
                }
            }
            this.u0.getView().setVisibility(8);
            qa1 qa1Var2 = this.x0;
            if (!this.s0.getFragmentStack().isEmpty()) {
                i2 = 8;
            }
            qa1Var2.setVisibility(i2);
        }
    }

    public final void F0() {
        ViewGroup view;
        int i;
        int indexOfChild = this.B0.indexOfChild(this.v0);
        vu3 vu3Var = this.B0;
        if (indexOfChild != -1) {
            view = this.v0;
        } else {
            view = this.s0.getView();
        }
        int indexOfChild2 = vu3Var.indexOfChild(view);
        if (indexOfChild2 != -1) {
            this.B0.removeViewAt(indexOfChild2);
        }
        if (nm.S1()) {
            getWindow().setSoftInputMode(16);
            c96 c96Var = new c96(this, this);
            this.v0 = c96Var;
            vu3 vu3Var2 = this.B0;
            if (indexOfChild2 != -1) {
                vu3Var2.addView(c96Var, indexOfChild2, euh.c(-1.0f, -1));
            } else {
                vu3Var2.addView(c96Var, euh.c(-1.0f, -1));
            }
            qa1 qa1Var = new qa1(this, null);
            this.x0 = qa1Var;
            qa1Var.setOccupyStatusBar(false);
            this.x0.O(yle.q0());
            this.v0.addView(this.x0, euh.w(-1, -1));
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
            this.w0.setOnTouchListener(new b7(this, (byte) 8));
            this.w0.setOnClickListener(new z20((byte) 9));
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
            vu3 vu3Var3 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild2 != -1) {
                vu3Var3.addView(actionBarLayout3.getView(), indexOfChild2, new ViewGroup.LayoutParams(-1, -1));
            } else {
                vu3Var3.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        woh.a(this, apa.t1, false);
    }

    public final void G() {
        boolean z;
        org.telegram.ui.ActionBar.e yq6Var;
        ActionBarLayout actionBarLayout;
        if (this.s0 != null && !this.o1 && t9f.h(this.S).o()) {
            boolean z2 = yua.n(this.S).a;
            List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
            if (!fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof rua)) {
                z = true;
            } else {
                z = false;
            }
            if (!z && nm.S1() && (actionBarLayout = this.t0) != null) {
                List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
                if (fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof rua)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z2 != z) {
                if (nm.S1()) {
                    this.t0.Z();
                    this.u0.Z();
                    if (!this.Q0) {
                        if (this.u0.getFragmentStack().isEmpty()) {
                            this.x0.setVisibility(0);
                        }
                        this.u0.getView().setVisibility(8);
                    }
                    this.t0.getView().setVisibility(8);
                }
                this.s0.Z();
                ActionBarLayout actionBarLayout2 = this.s0;
                if (z2) {
                    yq6Var = new org.telegram.ui.ActionBar.e(null);
                } else {
                    yq6Var = new yq6();
                }
                actionBarLayout2.b(-3, yq6Var);
                this.s0.W(true, true);
                if (nm.S1()) {
                    this.t0.W(true, true);
                    this.u0.W(true, true);
                }
            }
        }
    }

    public final ze G0(AlertDialog$Builder alertDialog$Builder) {
        try {
            ze o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new yg(this, o, (byte) 10));
            this.G0.add(o);
            return o;
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        org.telegram.ui.ActionBar.e eVar;
        int v0;
        wv1 wv1Var;
        boolean z4;
        ArrayList arrayList = this.h0;
        boolean z5 = true;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList);
        } else {
            eVar = null;
        }
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            if (arrayList.size() > 1) {
                eVar = (org.telegram.ui.ActionBar.e) h50.g(2, arrayList);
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
                        zh0 lastSheet = actionBarLayout.v().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.f();
                        }
                    } else {
                        ArrayList<zh0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            zh0 zh0Var = (zh0) h50.g(1, eVar.sheetsStack);
                            if (zh0Var.s()) {
                                z4 = zh0Var.f();
                            }
                        }
                    }
                }
            } else {
                z4 = so2.h(yle.v0(null, yle.m8, true)) > 0.699999988079071d;
            }
            nm.p3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            if (eVar != null && z) {
                v0 = eVar.getNavigationBarColor();
            } else {
                v0 = yle.v0(null, yle.U6, true);
            }
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                if (!yv1Var.Oc || (yv1Var.w.s != 1 && ((wv1Var = yv1Var.Na) == null || !wv1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (P() != null && P().L > 0) {
                c = 0;
            }
            if (this.s0.v() != null) {
                y54 v = this.s0.v();
                if (v.sheetsStack != null) {
                    for (int i = 0; i < v.sheetsStack.size(); i++) {
                        zh0 zh0Var2 = v.sheetsStack.get(i);
                        if (zh0Var2.w()) {
                            v0 = zh0Var2.e(v0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = ny0.e1.iterator();
            while (it.hasNext()) {
                v0 = ((ny0) it.next()).e(v0);
                c = 0;
            }
            E0(v0);
            if ((c != 0 || nm.B(v0) < 0.721f) && c != 1) {
                z5 = false;
            }
            nm.m3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    public final void I(boolean z) {
        oe2 oe2Var;
        long j;
        boolean z2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z3 = false;
        if (sharedInstance != null && (oe2Var = sharedInstance.groupCall) != null) {
            boolean z4 = this.p0;
            g8c groupCallPeer = sharedInstance.getGroupCallPeer();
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
                j = t9f.h(this.S).n;
            }
            u3c u3cVar = (u3c) oe2Var.d.f(j);
            if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && u3cVar.raise_hand_rating != 0) {
                z3 = true;
            }
            this.p0 = z3;
            if (!z && z4 && !z3 && !z2 && og5.r5 == null) {
                O0(38);
                return;
            }
            return;
        }
        this.p0 = false;
    }

    public final void I0(ux4 ux4Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.i0;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList);
        } else {
            ArrayList arrayList2 = this.j0;
            if (!arrayList2.isEmpty()) {
                eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList2);
            } else {
                ArrayList arrayList3 = this.h0;
                if (!arrayList3.isEmpty()) {
                    eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList3);
                } else {
                    eVar = null;
                }
            }
        }
        if (v41.a(eVar)) {
            ux4Var.a(v41.b0(eVar)).j();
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
        if (nm.S1()) {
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

    public final void J0() {
        boolean z;
        String str;
        String str2;
        byte b;
        boolean z2;
        cj6 cj6Var;
        if (t9f.h(this.S).o()) {
            try {
                if (!this.K0 && !org.telegram.messenger.a.x) {
                    String string = mk7.g1().getString("language_showed2", "");
                    final String str3 = mk7.w1(this.S).y3;
                    if (string.equals(str3)) {
                        if (z21.a) {
                            ug4.b("alert already showed for ".concat(string));
                            return;
                        }
                        return;
                    }
                    final cj6[] cj6VarArr = new cj6[2];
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
                        if (i < fj6.D0().J.size()) {
                            try {
                                cj6 cj6Var2 = (cj6) fj6.D0().J.get(i);
                                b = b2;
                                z2 = true;
                                z2 = true;
                                try {
                                    if (cj6Var2.c.equals("en")) {
                                        cj6VarArr[b] = cj6Var2;
                                    }
                                    if (cj6Var2.c.replace("_", "-").equals(str3) || cj6Var2.c.equals(str) || cj6Var2.c.equals(str2)) {
                                        cj6VarArr[1] = cj6Var2;
                                    }
                                    if (cj6VarArr[b] != null && cj6VarArr[1] != null) {
                                        break;
                                    }
                                    i++;
                                    b2 = b;
                                } catch (Exception e) {
                                    e = e;
                                    z = z2;
                                    ug4.g(e, z);
                                    return;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z2 = true;
                                z = z2;
                                ug4.g(e, z);
                                return;
                            }
                        } else {
                            b = b2;
                            z2 = true;
                            break;
                        }
                    }
                    cj6 cj6Var3 = cj6VarArr[b];
                    if (cj6Var3 != null && (cj6Var = cj6VarArr[z2 ? 1 : 0]) != null && cj6Var3 != cj6Var) {
                        if (z21.a) {
                            ug4.b("show lang alert for " + cj6VarArr[b].b() + " and " + cj6VarArr[z2 ? 1 : 0].b());
                        }
                        this.L0 = null;
                        this.M0 = null;
                        boolean z3 = z2 ? 1 : 0;
                        this.K0 = z3;
                        fyd fydVar = new fyd();
                        fydVar.lang_pack = "android";
                        fydVar.lang_code = cj6VarArr[z3 ? 1 : 0].c();
                        fydVar.keys.add("English");
                        fydVar.keys.add("ChooseYourLanguage");
                        fydVar.keys.add("ChooseYourLanguageOther");
                        fydVar.keys.add("ChangeLanguageLater");
                        final byte b3 = b;
                        ConnectionsManager.getInstance(this.S).sendRequest(fydVar, new RequestDelegate(this) {
                            public final LaunchActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                int i2 = 0;
                                switch (b3) {
                                    case 0:
                                        String str4 = LaunchActivity.I1;
                                        final HashMap hashMap = new HashMap();
                                        if (tLObject instanceof Vector) {
                                            Vector vector = (Vector) tLObject;
                                            while (i2 < vector.objects.size()) {
                                                gdc gdcVar = (gdc) vector.objects.get(i2);
                                                hashMap.put(gdcVar.key, gdcVar.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity = this.b;
                                        final cj6[] cj6VarArr2 = cj6VarArr;
                                        final String str5 = str3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str6 = str5;
                                                cj6[] cj6VarArr3 = cj6VarArr2;
                                                HashMap hashMap2 = hashMap;
                                                LaunchActivity launchActivity2 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str7 = LaunchActivity.I1;
                                                        launchActivity2.M0 = hashMap2;
                                                        if (launchActivity2.L0 != null) {
                                                            launchActivity2.K0(cj6VarArr3[1], cj6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity2.L0 = hashMap2;
                                                        if (launchActivity2.M0 != null) {
                                                            launchActivity2.K0(cj6VarArr3[1], cj6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        String str6 = LaunchActivity.I1;
                                        final HashMap hashMap2 = new HashMap();
                                        if (tLObject instanceof Vector) {
                                            Vector vector2 = (Vector) tLObject;
                                            while (i2 < vector2.objects.size()) {
                                                gdc gdcVar2 = (gdc) vector2.objects.get(i2);
                                                hashMap2.put(gdcVar2.key, gdcVar2.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity2 = this.b;
                                        final cj6[] cj6VarArr3 = cj6VarArr;
                                        final String str7 = str3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                cj6[] cj6VarArr32 = cj6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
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
                        fyd fydVar2 = new fyd();
                        fydVar2.lang_pack = "android";
                        fydVar2.lang_code = cj6VarArr[b3].c();
                        fydVar2.keys.add("English");
                        fydVar2.keys.add("ChooseYourLanguage");
                        fydVar2.keys.add("ChooseYourLanguageOther");
                        fydVar2.keys.add("ChangeLanguageLater");
                        ConnectionsManager.getInstance(this.S).sendRequest(fydVar2, new RequestDelegate(this) {
                            public final LaunchActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                int i2 = 0;
                                switch (b3) {
                                    case 0:
                                        String str4 = LaunchActivity.I1;
                                        final HashMap hashMap = new HashMap();
                                        if (tLObject instanceof Vector) {
                                            Vector vector = (Vector) tLObject;
                                            while (i2 < vector.objects.size()) {
                                                gdc gdcVar = (gdc) vector.objects.get(i2);
                                                hashMap.put(gdcVar.key, gdcVar.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity = this.b;
                                        final cj6[] cj6VarArr2 = cj6VarArr;
                                        final String str5 = str3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str5;
                                                cj6[] cj6VarArr32 = cj6VarArr2;
                                                HashMap hashMap22 = hashMap;
                                                LaunchActivity launchActivity22 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        String str6 = LaunchActivity.I1;
                                        final HashMap hashMap2 = new HashMap();
                                        if (tLObject instanceof Vector) {
                                            Vector vector2 = (Vector) tLObject;
                                            while (i2 < vector2.objects.size()) {
                                                gdc gdcVar2 = (gdc) vector2.objects.get(i2);
                                                hashMap2.put(gdcVar2.key, gdcVar2.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity2 = this.b;
                                        final cj6[] cj6VarArr3 = cj6VarArr;
                                        final String str7 = str3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                cj6[] cj6VarArr32 = cj6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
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
            } catch (Exception e3) {
                e = e3;
                z = true;
            }
        }
    }

    @Override
    public final boolean K() {
        ArrayList arrayList = this.Y;
        if ((arrayList != null && arrayList.size() == 1) || this.V != null) {
            return true;
        }
        return false;
    }

    public final void K0(defpackage.cj6 r18, defpackage.cj6 r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.K0(cj6, cj6, java.lang.String):void");
    }

    public final void L0(boolean z, boolean z2, int i, int i2, fd3 fd3Var) {
        if (this.B0 != null && !isFinishing()) {
            if (this.C0 == null) {
                this.C0 = new u98(this);
            }
            apa.v = true;
            int i3 = 0;
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                PhotoViewer.s0().A(false, true);
            } else if (l.F() && l.u().Z) {
                l.u().l(false, true);
            }
            rlb.w();
            dc7 dc7Var = MediaController.x().y0;
            if (dc7Var != null && dc7Var.u4()) {
                MediaController.x().l(true, true, false, false);
            }
            this.C0.show();
            t98 t98Var = this.C0.b;
            ArrayList arrayList = this.D0;
            arrayList.isEmpty();
            t98Var.m(z2, i, i2, new m66(this, fd3Var, (byte) 5));
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                r98 r98Var = (r98) arrayList.get(i4);
                if (z) {
                    arrayList.size();
                }
                r98Var.m(z2, i, i2, null);
            }
            apa.A = true;
            gf gfVar = new gf(this, (byte) 4);
            this.C0.b.setDelegate(gfVar);
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((r98) obj).setDelegate(gfVar);
            }
            try {
                dz7.n(t9f.w0).Y();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final java.util.ArrayList M(java.lang.String r18, java.lang.String r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.M(java.lang.String, java.lang.String):java.util.ArrayList");
    }

    public final void M0() {
        String str;
        Dialog showDialog;
        Dialog dialog = this.p1;
        if ((dialog == null || !dialog.isShowing()) && !apa.A) {
            int i = this.S;
            yua n = yua.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T != null && T.getParentActivity() != null && !(T instanceof rua)) {
                k2d f = t9f.h(i).f();
                if (f != null && !TextUtils.isEmpty(f.phone)) {
                    str = mob.l(new StringBuilder("+"), f.phone, kh8.g());
                } else {
                    str = "";
                }
                if (n.p() && !this.r1) {
                    this.r1 = true;
                    this.p1 = rua.k0(T);
                    return;
                }
                int B = n.B();
                if (B == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder.a.V = fj6.M0(2131744832, null);
                    alertDialog$Builder.a.X = nm.X2(fj6.a0(null, null, 2131744833, str));
                    alertDialog$Builder.j(fj6.M0(2131744834, null), new g86(this, i, (byte) 1));
                    alertDialog$Builder.g(fj6.M0(2131744839, null), null);
                    showDialog = T.showDialog(alertDialog$Builder.a);
                    this.p1 = showDialog;
                } else if (B == 1) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder2.a.V = fj6.M0(2131744823, null);
                    alertDialog$Builder2.a.X = fj6.M0(2131744824, null);
                    alertDialog$Builder2.j(fj6.M0(2131744819, null), new h6(T, (byte) 4));
                    alertDialog$Builder2.g(fj6.M0(2131744839, null), null);
                    showDialog = T.showDialog(alertDialog$Builder2.a);
                    this.p1 = showDialog;
                } else {
                    return;
                }
                if (showDialog != null) {
                    n.M = false;
                    n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                    Utilities.d.b(new tua(n, (byte) 12));
                }
            }
        }
    }

    public final void N0(int i, icd icdVar) {
        if (this.E0 == null) {
            final ?? frameLayout = new FrameLayout(this);
            ane.h(yle.X5, null, frameLayout);
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(2131231654);
            linearLayout.addView(imageView, euh.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = yle.A6;
            sh4.w(textView, i2, null, 1, 17.0f);
            textView.setText(fj6.M0(2131746315, null));
            linearLayout.addView(textView, euh.t(-2, -2, 3, 0, 20, 0, 0));
            od6 od6Var = new od6(this, null);
            frameLayout.a = od6Var;
            ane.X(od6Var, i2, null);
            ane.G(od6Var, yle.D6, null);
            od6Var.setTextSize(1, 15.0f);
            od6Var.setOnLinkPressListener(new lv8(frameLayout, (byte) 1));
            od6Var.setGravity(51);
            od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
            linearLayout.addView(od6Var, euh.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            frameLayout.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            frameLayout.addView(scrollView, euh.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            frameLayout.addView(linearLayout2, euh.e(-1, -2, 80));
            w61 w61Var = new w61(null, this, true);
            w61Var.e();
            w61Var.setRoundRadius(24);
            w61Var.i(fj6.M0(2131751527, null), false, true);
            linearLayout2.addView(w61Var, euh.m(1.0f, 0, 48, 0, 8, 0));
            w61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    jie jieVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = fj6.M0(2131743613, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            alertDialog$Builder.j(fj6.M0(2131751525, null), new hie(jieVar, (byte) 0));
                            alertDialog$Builder.g(fj6.M0(2131753710, null), null);
                            zeVar.X = fj6.M0(2131743390, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (jieVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = fj6.M0(2131743393, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                alertDialog$Builder2.j(fj6.M0(2131754259, null), new hie(jieVar, (byte) 1));
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                zeVar2.X = fj6.a0("TosAgeText", null, 2131743394, fj6.G(jieVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            jieVar.a();
                            return;
                    }
                }
            });
            w61 w61Var2 = new w61(null, this, true);
            w61Var2.setRoundRadius(24);
            w61Var2.i(fj6.M0(2131754712, null), false, true);
            linearLayout2.addView(w61Var2, euh.m(1.0f, 0, 48, 8, 0, 0));
            w61Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    jie jieVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = fj6.M0(2131743613, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            alertDialog$Builder.j(fj6.M0(2131751525, null), new hie(jieVar, (byte) 0));
                            alertDialog$Builder.g(fj6.M0(2131753710, null), null);
                            zeVar.X = fj6.M0(2131743390, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (jieVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = fj6.M0(2131743393, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                alertDialog$Builder2.j(fj6.M0(2131754259, null), new hie(jieVar, (byte) 1));
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                zeVar2.X = fj6.a0("TosAgeText", null, 2131743394, fj6.G(jieVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            jieVar.a();
                            return;
                    }
                }
            });
            View view = new View(this);
            ane.h(yle.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            frameLayout.addView(view, layoutParams);
            yu yuVar = new yu((Object) frameLayout, linearLayout2, layoutParams, view, (byte) 26);
            WeakHashMap weakHashMap = cif.a;
            uhf.i(frameLayout, yuVar);
            this.E0 = frameLayout;
            frameLayout.setAlpha(0.0f);
            this.B0.addView(this.E0, euh.c(-1.0f, -1));
            this.E0.setDelegate(new be3(this, (byte) 17));
        }
        icd icdVar2 = t9f.h(i).d0;
        if (icdVar2 != icdVar && (icdVar2 == null || !icdVar2.id.data.equals(icdVar.id.data))) {
            t9f.h(i).d0 = icdVar;
            t9f.h(i).u(false);
        }
        jie jieVar = this.E0;
        if (jieVar.getVisibility() != 0) {
            jieVar.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(icdVar.text);
        dc7.b(spannableStringBuilder, icdVar.entities, false, false, false, false, 0);
        int M = nm.M(10.0f);
        int M2 = nm.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        b31 b31Var = new b31(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(b31Var, i4, i5, 33);
                    }
                }
            }
        }
        jieVar.a.setText(spannableStringBuilder);
        jieVar.c = icdVar;
        jieVar.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(nm.F).setListener(null).start();
    }

    public final lr5 O() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        if (!arrayList.isEmpty()) {
            return (lr5) h50.g(1, arrayList);
        }
        return actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !this.h0.isEmpty() && sharedInstance.groupCall != null) {
            bxb chat = sharedInstance.getChat();
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            if (eVar instanceof yq6) {
                eVar = ((yq6) eVar).k0();
            }
            UndoView undoView = null;
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                if (chat != null && yv1Var.a() == (-chat.id)) {
                    chat = null;
                }
                yv1Var.o6();
                undoView = yv1Var.R3;
            } else if (eVar instanceof an3) {
                undoView = ((an3) eVar).D3();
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

    public final oz0 P() {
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

    public final void P0(int i) {
        Q0(i, new wa5((byte) 21));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        if (kp6.N1(this.S, false).getInt("currentViewNum", 0) != 0) {
            return new kp6();
        }
        return new bz5();
    }

    public final void Q0(int i, g05 g05Var) {
        if (i != t9f.w0 && t9f.q(i)) {
            this.o1 = true;
            ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
            t9f.w0 = i;
            t9f.h(0).u(false);
            B();
            ex7.e().k(ex7.l4, Integer.valueOf(i));
            if (nm.S1()) {
                this.t0.Z();
                this.u0.Z();
                if (!this.Q0) {
                    if (this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                    }
                    this.u0.getView().setVisibility(8);
                }
                this.t0.getView().setVisibility(8);
            }
            this.s0.Z();
            this.s0.b(-3, (yq6) g05Var.k(null));
            this.s0.W(true, true);
            if (nm.S1()) {
                this.t0.W(true, true);
                this.u0.W(true, true);
            }
            if (!org.telegram.messenger.a.x) {
                ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
            }
            if (t9f.h(i).d0 != null) {
                N0(i, t9f.h(i).d0);
            }
            R0();
            this.o1 = false;
            G();
            M0();
        }
    }

    public final void R0() {
        int i;
        String str;
        if (this.s0 != null) {
            int connectionState = ConnectionsManager.getInstance(this.S).getConnectionState();
            this.g0 = connectionState;
            t66 t66Var = null;
            if (connectionState == 2) {
                str = "WaitingForNetwork";
                i = 2131742622;
            } else if (connectionState == 5) {
                str = "Updating";
                i = 2131743225;
            } else if (connectionState == 4) {
                str = "ConnectingToProxyWithDots";
                i = 2131751728;
            } else if (connectionState == 1) {
                str = "Connecting";
                i = 2131751732;
            } else {
                i = 0;
                str = null;
            }
            if (connectionState == 1 || connectionState == 4) {
                t66Var = new t66(this, (byte) 8);
            }
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = t66Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, t66Var);
            }
        }
    }

    public final int S() {
        return this.h0.size();
    }

    public final boolean W(android.content.Intent r130, boolean r131, boolean r132, boolean r133, defpackage.e21 r134, boolean r135, boolean r136) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, e21, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, k2d k2dVar, String str, e21 e21Var) {
        mk7 w1 = mk7.w1(i);
        ?? tLMethod = new TLMethod();
        tLMethod.user_id = w1.u1(k2dVar);
        tLMethod.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new ac5(this, e21Var, w1, i, k2dVar));
    }

    @Override
    public final void a(float f) {
        if (l.F() && l.u().Z) {
            l u = l.u();
            u.Q();
            l.e0(u);
            if (u.j0 != null) {
                u.y0[0].b.n1();
                u.y0[1].b.n1();
                u.j0.invalidate();
                u.u0.invalidate();
                if (f == 1.0f) {
                    u.y0[0].c.f();
                    u.y0[1].c.f();
                }
            }
        }
        if (PhotoViewer.D0()) {
            PhotoViewer.s0().H2();
        }
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.a0():void");
    }

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (nm.S1() && actionBarLayout == this.t0) {
            this.u0.W(z, z);
            this.s0.W(z, z);
        }
    }

    public final void c0() {
        lr5[] lr5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            lr5 lr5Var = lr5VarArr[i];
            if (lr5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) lr5Var).C();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r22, int r23, java.lang.Object... r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final boolean e0(boolean z) {
        boolean z2;
        dq4 dq4Var = woh.a;
        if (dq4Var != null) {
            if (dq4Var.s) {
                if (z) {
                    dq4Var.c(false);
                }
            }
            return false;
        }
        u98 u98Var = this.C0;
        if (u98Var != null && u98Var.b.getVisibility() == 0) {
            if (z) {
                finish();
                return false;
            }
        } else {
            xz0 xz0Var = this.A0;
            if (xz0Var != null && (z2 = xz0Var.b0)) {
                if (z && z2) {
                    xz0Var.a(false);
                    return false;
                }
            } else {
                ze zeVar = m6a.L;
                if (zeVar != null) {
                    if (z) {
                        zeVar.dismiss();
                        m6a.L = null;
                        return false;
                    }
                } else if (oy2.g0 != null && oy2.e().E) {
                    if (z) {
                        oy2.e().c();
                        return false;
                    }
                } else if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    if (z) {
                        SecretMediaViewer.d().c(true, false);
                        return false;
                    }
                } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                    if (z) {
                        PhotoViewer.s0().A(true, false);
                        return false;
                    }
                } else if (!l.F() || !l.u().Z) {
                    return true;
                } else {
                    if (z) {
                        l.u().l(true, false);
                    }
                }
            }
        }
        return false;
    }

    public final void f0() {
        HashSet hashSet;
        ru3 ru3Var = this.c1;
        if (ru3Var != null) {
            nm.r(ru3Var);
            this.c1 = null;
        }
        if (!this.U) {
            this.U = true;
            zia ziaVar = this.s1;
            if (ziaVar != null) {
                ziaVar.a();
                this.s1 = null;
            }
            zia ziaVar2 = this.t1;
            if (ziaVar2 != null) {
                ziaVar2.a();
                this.t1 = null;
            }
            k86 k86Var = this.v1;
            if (k86Var != null && (hashSet = tuh.n) != null) {
                hashSet.remove(k86Var);
            }
        }
    }

    public final void g0(Intent intent, e21 e21Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, e21Var, true, false);
    }

    @Override
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        boolean z;
        if (nm.S1()) {
            boolean z2 = eVar instanceof an3;
            if (!z2 && !(eVar instanceof yq6)) {
                if ((eVar instanceof yv1) && !((yv1) eVar).f8()) {
                    if (!this.Q0) {
                        ActionBarLayout actionBarLayout2 = this.u0;
                        if (actionBarLayout != actionBarLayout2) {
                            actionBarLayout2.getView().setVisibility(0);
                            this.x0.setVisibility(8);
                            this.u0.Z();
                            this.u0.b(-1, eVar);
                            if (!this.t0.getFragmentStack().isEmpty()) {
                                while (true) {
                                    int size = this.t0.getFragmentStack().size() - 1;
                                    ActionBarLayout actionBarLayout3 = this.t0;
                                    if (size > 0) {
                                        actionBarLayout3.c0(actionBarLayout3.getFragmentStack().get(0), false);
                                    } else {
                                        actionBarLayout3.k(true, false);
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
                                        actionBarLayout5.c0(actionBarLayout5.getFragmentStack().get(0), false);
                                    } else {
                                        actionBarLayout5.k(true, false);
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
                                if (t9f.h(i).o()) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if ((eVar instanceof kp6) && i == -1) {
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
                if (z && z2 && !((an3) eVar).R3()) {
                    z = false;
                }
                if (z) {
                    this.s0.Z();
                    this.s0.b(-1, eVar);
                    this.t0.Z();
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
            if (z21.a) {
                ug4.b("cancel lockRunnable onPasscodePause");
            }
            nm.r(this.c1);
            this.c1 = null;
        }
        if (apa.q.length() != 0) {
            apa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            ru3 ru3Var = new ru3(this, (byte) 24);
            this.c1 = ru3Var;
            if (apa.v) {
                nm.i3(ru3Var, 1000L);
                if (z21.a) {
                    ug4.b("schedule app lock in 1000");
                }
            } else if (apa.w != 0) {
                if (z21.a) {
                    ug4.b("schedule app lock in " + ((apa.w * 1000) + 1000));
                }
                nm.i3(this.c1, (apa.w * 1000) + 1000);
            }
        } else {
            apa.z = 0;
        }
        apa.z();
    }

    public final void i0() {
        if (this.c1 != null) {
            if (z21.a) {
                ug4.b("cancel lockRunnable onPasscodeResume");
            }
            nm.r(this.c1);
            this.c1 = null;
        }
        if (nm.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (apa.z != 0) {
            apa.z = 0;
            apa.z();
            if (z21.a) {
                ug4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    @Override
    public final boolean j() {
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(true, false);
            return true;
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(true, false);
            return true;
        } else if (!l.F() || !l.u().Z) {
            return false;
        } else {
            l.u().l(true, false);
            return true;
        }
    }

    public final void j0() {
        ze zeVar = this.Y0;
        if (zeVar != null) {
            try {
                zeVar.dismiss();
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
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (nm.S1()) {
            if (actionBarLayout == this.s0 && actionBarLayout.getFragmentStack().size() <= 1 && !this.o1) {
                f0();
                finish();
                return false;
            } else if (actionBarLayout == this.u0) {
                if (!this.Q0) {
                    this.x0.setVisibility(0);
                    return true;
                }
            } else if (actionBarLayout == this.t0 && this.s0.getFragmentStack().isEmpty() && this.t0.getFragmentStack().size() == 1) {
                f0();
                finish();
                return false;
            }
        } else if (actionBarLayout.getFragmentStack().size() <= 1) {
            f0();
            finish();
            return false;
        }
        return true;
    }

    public final void k0(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.k0(boolean):void");
    }

    @Override
    public final boolean l(org.telegram.ui.ActionBar.ActionBarLayout r13, defpackage.ir5 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.l(org.telegram.ui.ActionBar.ActionBarLayout, ir5):boolean");
    }

    public final void l0(j6d j6dVar) {
        String str;
        kp6 kp6Var = new kp6();
        t66 t66Var = new t66(this, (byte) 3);
        kp6Var.J = (byte) 3;
        kp6Var.a = 12;
        kp6Var.j0 = t66Var;
        if (j6dVar != null && (str = j6dVar.login_email_pattern) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
            int indexOf = j6dVar.login_email_pattern.indexOf(42);
            int lastIndexOf = j6dVar.login_email_pattern.lastIndexOf(42);
            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                ?? obj = new Object();
                obj.a |= 256;
                obj.b = indexOf;
                int i = lastIndexOf + 1;
                obj.c = i;
                valueOf.setSpan(new pke(obj, 0), indexOf, i, 0);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = valueOf;
            zeVar.X = fj6.M0(2131751124, null);
            alertDialog$Builder.j(fj6.M0(2131752491, null), new jx3(this, kp6Var, (byte) 16));
            nu8.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        u0(kp6Var);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num == null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            u0(xxe.O0(this, bundle));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        std stdVar = new std();
        stdVar.channel = mk7.w1(this.S).j1(-j);
        stdVar.id.add(mk7.l1(num.intValue()));
        ConnectionsManager.getInstance(this.S).sendRequest(stdVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.I1;
                nm.h3(new n76(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
            }
        });
    }

    public final void n0(int i, long j, TLRPC.TL_error tL_error) {
        yv1 yv1Var = new yv1(zt6.k(j, "user_id"));
        u0(yv1Var);
        nm.i3(new hz5(tL_error, yv1Var, mk7.w1(i).b2(Long.valueOf(j)), (byte) 9), 300L);
    }

    public final void o0(int i, String str, String str2, e21 e21Var) {
        if (e21Var != null) {
            e21Var.d();
        }
        mk7 w1 = mk7.w1(i);
        ?? tLMethod = new TLMethod();
        tLMethod.token = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vv0(this, e21Var, w1, i, str2, (byte) 5));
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
            if (nm.S1()) {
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
            if (menu != null && !this.s0.q(menu) && nm.S1() && !this.u0.q(menu)) {
                this.t0.q(menu);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.G0 = true;
            if (nm.S1()) {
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
        tg8 currentPeerView;
        vn2 vn2Var;
        VoIPService sharedInstance;
        boolean z = false;
        if (apa.q.length() != 0 && apa.z != 0) {
            apa.z = 0;
            if (z21.a) {
                ug4.b("reset lastPauseTime onActivityResult");
            }
            t9f.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                og5 og5Var = og5.r5;
                if (og5Var != null) {
                    og5Var.C();
                }
                d1a d1aVar = d1a.T0;
                if (d1aVar != null) {
                    d1aVar.e();
                }
                nm.i3(new t66(this, (byte) 5), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        String str = null;
        if (i >= 22336 && i <= 22399) {
            kb5 kb5Var = oqh.b;
            if (kb5Var != null && kb5Var.e == this && kb5Var.f && kb5Var.g == i) {
                if (i2 != -1) {
                    str = "AUTH_CANCELED";
                }
                kb5Var.c(str);
            }
        } else if (i == 520) {
            if (i2 == -1 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                VideoCapturerDevice.mediaProjectionPermissionResultData = intent;
                sharedInstance.createCaptureDevice(true);
            }
        } else if (i == 140) {
            zk6 f = zk6.f(this.S);
            if (i2 == -1) {
                z = true;
            }
            Utilities.d.b(new s9f(f, z, (byte) 26));
        } else if (i == 521) {
            ng2 ng2Var = this.w1;
            if (ng2Var != null) {
                if (i2 == -1) {
                    z = true;
                }
                ng2Var.a(Boolean.valueOf(z));
                this.w1 = null;
            }
        } else {
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null && (vn2Var = themeEditorView.m) != null) {
                vn2Var.x(i, i2, intent);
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
                                x51 x51Var = currentPeerView.m2;
                                if (x51Var != null) {
                                    x51Var.dismiss();
                                }
                                currentPeerView.U(true);
                            }
                        }
                    } else {
                        currentPeerView.d0();
                        x51 x51Var2 = currentPeerView.m2;
                        if (x51Var2 != null) {
                            x51Var2.s1.F0(i, intent, null);
                        }
                    }
                }
            }
            if (nm.S1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
                ActionBarLayout actionBarLayout3 = this.t0;
                if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
            }
            ex7.e().k(ex7.l5, Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
    }

    @Override
    public final void onBackPressed() {
        if (e0(true)) {
            if (nm.S1()) {
                ActionBarLayout actionBarLayout = this.t0;
                if (actionBarLayout != null && actionBarLayout.getView().getVisibility() == 0) {
                    this.t0.F();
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
                this.s0.F();
                return;
            }
            this.s0.F();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        float f;
        int j;
        float f2;
        float f3;
        nm.v(this, configuration);
        this.z1.a();
        nm.w3(getWindow());
        super.onConfigurationChanged(configuration);
        xe3 b = xe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        LaunchActivity launchActivity = (LaunchActivity) b.f;
        if (launchActivity == null || !nm.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                pq4 pq4Var = ((po8) arrayList.get(i2)).e;
                if (pq4Var != null) {
                    boolean z = pq4Var.d;
                    if (pq4Var.k != null && !pq4Var.O) {
                        Activity activity = pq4Var.c;
                        nm.v(activity, activity.getResources().getConfiguration());
                        mq4.b = null;
                        mq4.c = null;
                        if (z) {
                            pq4Var.E = 1.0f;
                            i = pq4Var.B;
                            j = pq4Var.C;
                        } else {
                            Point point = nm.q;
                            pq4Var.E = (Math.min(point.x, point.y) - (pq4.n() * 2.0f)) / pq4Var.i();
                            i = (int) (pq4Var.i() * pq4Var.D);
                            mo8 mo8Var = pq4Var.b;
                            int L = mo8Var.L();
                            int a0 = mo8Var.a0();
                            if (L > 0 && a0 > 0) {
                                f = a0 / L;
                            } else {
                                f = 0.5625f;
                            }
                            j = (int) (((int) (pq4.j(f) * f)) * pq4Var.D);
                        }
                        if (pq4Var.B != i || pq4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = pq4Var.g;
                            pq4Var.B = i;
                            layoutParams.width = i;
                            pq4Var.C = j;
                            layoutParams.height = j;
                            pq4Var.v();
                        }
                        sza szaVar = pq4Var.H;
                        szaVar.b = pq4Var.F;
                        szaVar.c = true;
                        szaVar.m.i = pq4.p(f2, pq4Var.B);
                        pq4Var.H.h();
                        sza szaVar2 = pq4Var.I;
                        szaVar2.b = pq4Var.G;
                        szaVar2.c = true;
                        szaVar2.m.i = pq4.e(f3, pq4Var.C);
                        pq4Var.I.h();
                    }
                }
            }
        }
        nm.d3();
        a0();
        F();
        nm.h3(new t66(this, (byte) 6));
        hz3 hz3Var = hz3.Q1;
        if (hz3Var != null) {
            hz3Var.X(configuration);
        }
        bp0 bp0Var = bp0.n1;
        if (bp0Var != null) {
            bp0Var.X(configuration);
        }
        Drawable[] drawableArr = PhotoViewer.m9;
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
                ug4.g(e, true);
            }
        }
        if (yle.o == 3) {
            yle.B(false);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int i;
        String valueOf;
        hn4 hn4Var;
        String str;
        String str2;
        String str3;
        ActionBarLayout actionBarLayout;
        Intent intent;
        Uri data;
        K1 = true;
        L1++;
        boolean z = z21.a;
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(StrictMode.getVmPolicy()).detectLeakedClosableObjects().penaltyLog().build());
        N1 = this;
        org.telegram.messenger.a.v();
        nm.v(this, getResources().getConfiguration());
        this.S = t9f.w0;
        this.i1 = new gl(this, (byte) 6);
        IntentFilter intentFilter = new IntentFilter("org.telegram.messenger.DEBUG_THEME");
        int i2 = Build.VERSION.SDK_INT;
        gl glVar = this.i1;
        if (i2 >= 33) {
            registerReceiver(glVar, intentFilter, 2);
        } else {
            registerReceiver(glVar, intentFilter);
        }
        if (!t9f.h(this.S).o() && (intent = getIntent()) != null && intent.getAction() != null) {
            if (!"android.intent.action.SEND".equals(intent.getAction()) && !"android.intent.action.SEND_MULTIPLE".equals(intent.getAction())) {
                if ("android.intent.action.VIEW".equals(intent.getAction()) && (data = intent.getData()) != null) {
                    String lowerCase = data.toString().toLowerCase();
                    if (!lowerCase.startsWith("tg:proxy") && !lowerCase.startsWith("tg://proxy") && !lowerCase.startsWith("tg:webproxy") && !lowerCase.startsWith("tg://webproxy") && !lowerCase.startsWith("tg:socks")) {
                        lowerCase.startsWith("tg://socks");
                    }
                }
            } else {
                super.onCreate(bundle);
                finish();
                return;
            }
        }
        requestWindowFeature(1);
        setTheme(2131755318);
        boolean z2 = false;
        try {
            setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, yle.v0(null, yle.m8, false) | (-16777216)));
        } catch (Throwable unused) {
        }
        getWindow().setBackgroundDrawable(new z9((byte) 0));
        getWindow().setFormat(-1);
        i64 i64Var = new i64(getWindow(), new wa5((byte) 22));
        this.h1 = i64Var;
        i64Var.a();
        super.onCreate(bundle);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 24) {
            nm.E = isInMultiWindowMode();
        }
        yle.M();
        yle.Q(this);
        if (apa.q.length() != 0 && apa.v) {
            apa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = nm.a;
        this.s0 = new ActionBarLayout(this, true);
        tx5 tx5Var = new tx5((byte) 3, this, this);
        this.y0 = tx5Var;
        tx5Var.setClipToPadding(false);
        this.y0.setClipChildren(false);
        setContentView(this.y0);
        this.j1 = new y2g(this.y0);
        xe3 b = xe3.b();
        d96 d96Var = new d96(this, false);
        LaunchActivity launchActivity = (LaunchActivity) b.f;
        if (launchActivity != null && launchActivity != this) {
            ((lrb) b.e).c();
        }
        b.f = this;
        b.a = false;
        b.b = false;
        lrb lrbVar = (lrb) b.e;
        lrbVar.b = this;
        lrbVar.d = d96Var;
        lrbVar.n = null;
        lrbVar.c = new orb(this);
        ((ViewGroup) getWindow().getDecorView()).addView(lrbVar.c);
        Context context = org.telegram.messenger.a.b;
        final zh8 zh8Var = new zh8(b, (byte) 19);
        if (jyh.a == null) {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            final String packageName = context.getPackageName();
            ?? r14 = new AppOpsManager.OnOpChangedListener() {
                @Override
                public final void onOpChanged(String str4, String str5) {
                    if (packageName.equals(str5)) {
                        nm.h3(zh8Var);
                    }
                }
            };
            jyh.a = r14;
            try {
                appOpsManager.startWatchingMode("android:system_alert_window", packageName, r14);
                if (i3 >= 26) {
                    appOpsManager.startWatchingMode("android:picture_in_picture", packageName, jyh.a);
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        uoe uoeVar = new uoe(this);
        this.q0 = uoeVar;
        uoeVar.setVisibility(8);
        vu3 vu3Var = new vu3(this);
        this.B0 = vu3Var;
        vu3Var.setActionBarLayout(this.s0);
        this.B0.addOnLayoutChangeListener(new Object());
        this.B0.setClipChildren(false);
        this.B0.setClipToPadding(false);
        this.y0.addView(this.B0, euh.c(-1.0f, -1));
        v51 v51Var = new v51(this, (byte) 4);
        this.r0 = v51Var;
        v51Var.setScaleType(ImageView.ScaleType.CENTER);
        this.y0.addView(this.r0, euh.c(48.0f, 48));
        this.r0.setVisibility(8);
        tx5 tx5Var2 = this.y0;
        xz0 xz0Var = new xz0(this);
        this.A0 = xz0Var;
        tx5Var2.addView(xz0Var);
        tx5 tx5Var3 = this.y0;
        ?? mo4Var = new mo4(this);
        mo4Var.setVisibility(8);
        this.z0 = mo4Var;
        tx5Var3.addView(mo4Var);
        F0();
        this.B0.setParentActionBarLayout(this.s0);
        this.s0.setDrawerLayoutContainer(this.B0);
        this.s0.setFragmentStack(this.h0);
        this.s0.setFragmentStackChangedListener(new t66(this, (byte) 9));
        this.s0.setDelegate(this);
        yle.n1(true);
        B();
        R0();
        ex7 e2 = ex7.e();
        int i4 = ex7.t4;
        e2.k(i4, this);
        this.g0 = ConnectionsManager.getInstance(this.S).getConnectionState();
        zia ziaVar = this.t1;
        if (ziaVar != null) {
            ziaVar.a();
            this.t1 = null;
        }
        zia ziaVar2 = new zia(ex7.e(), this);
        ziaVar2.b(ex7.O0);
        ziaVar2.b(ex7.G4);
        ziaVar2.b(ex7.H4);
        ziaVar2.b(ex7.w4);
        ziaVar2.b(ex7.C4);
        ziaVar2.b(ex7.A4);
        ziaVar2.b(i4);
        ziaVar2.b(ex7.p0);
        ziaVar2.b(ex7.I4);
        ziaVar2.b(ex7.T4);
        ziaVar2.b(ex7.Y4);
        ziaVar2.b(ex7.w5);
        ziaVar2.b(ex7.t5);
        ziaVar2.b(ex7.V5);
        ziaVar2.b(ex7.W5);
        this.t1 = ziaVar2;
        k86 k86Var = new k86(this, (byte) 1);
        this.v1 = k86Var;
        tuh.a(k86Var);
        if (this.s0.getFragmentStack().isEmpty() && ((actionBarLayout = this.t0) == null || actionBarLayout.getFragmentStack().isEmpty())) {
            if (!t9f.h(this.S).o()) {
                this.s0.b(-1, Q());
            } else {
                this.s0.b(-1, new yq6());
            }
            if (bundle != null) {
                try {
                    String string = bundle.getString("fragment");
                    if (string != null) {
                        Bundle bundle2 = bundle.getBundle("args");
                        switch (string.hashCode()) {
                            case -1529105743:
                                if (string.equals("wallpapers")) {
                                    WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(0);
                                    this.s0.b(-1, wallpapersListActivity);
                                    wallpapersListActivity.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case -1349522494:
                                if (string.equals("chat_profile") && bundle2 != null) {
                                    ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                    if (this.s0.b(-1, profileActivity)) {
                                        profileActivity.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 3052376:
                                if (string.equals("chat") && bundle2 != null) {
                                    yv1 yv1Var = new yv1(bundle2);
                                    long j = bundle.getLong("topic_id");
                                    long j2 = bundle2.getLong("chat_id");
                                    if (j != 0 && j2 != 0) {
                                        bxb O0 = mk7.w1(this.S).O0(Long.valueOf(j2));
                                        if (qe2.c0(O0) && !qe2.a(O0) && !qe2.u0(O0)) {
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("chat_id", j2);
                                            org.telegram.ui.ActionBar.e O02 = xxe.O0(this, bundle3);
                                            if (O02 instanceof xxe) {
                                                this.s0.b(-1, O02);
                                            }
                                        }
                                        lt4.a(yv1Var, bn7.a(-j2, j));
                                    }
                                    if (this.s0.b(-1, yv1Var)) {
                                        yv1Var.u8 = bundle.getString("path");
                                        break;
                                    }
                                }
                                break;
                            case 98629247:
                                if (string.equals("group") && bundle2 != null) {
                                    pj5 pj5Var = new pj5(bundle2);
                                    if (this.s0.b(-1, pj5Var)) {
                                        pj5Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 738950403:
                                if (string.equals("channel") && bundle2 != null) {
                                    vj1 vj1Var = new vj1(bundle2);
                                    if (this.s0.b(-1, vj1Var)) {
                                        vj1Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 1434631203:
                                if (string.equals("settings")) {
                                    bundle2.putLong("user_id", t9f.h(this.S).n);
                                    ProfileActivity profileActivity2 = new ProfileActivity(bundle2, null);
                                    this.s0.b(-1, profileActivity2);
                                    profileActivity2.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case 1523894383:
                                if (string.equals("settings2")) {
                                    this.s0.b(-1, new ula(null));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
            }
        }
        F();
        H(false, true, !this.Z0);
        Intent intent2 = getIntent();
        if (bundle != null) {
            z2 = true;
        }
        W(intent2, false, z2, false, null, true, true);
        try {
            String str4 = Build.DISPLAY;
            String str5 = Build.USER;
            String str6 = "";
            if (str4 == null) {
                str3 = "";
            } else {
                str3 = str4.toLowerCase();
            }
            if (str5 != null) {
                str6 = str3.toLowerCase();
            }
            if (z21.a) {
                ug4.b("OS name " + str3 + " " + str6);
            }
            if ((str3.contains("flyme") || str6.contains("flyme")) && Build.VERSION.SDK_INT <= 24) {
                nm.y = true;
                View rootView = getWindow().getDecorView().getRootView();
                ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                fc5 fc5Var = new fc5(rootView, (byte) 2);
                this.k0 = fc5Var;
                viewTreeObserver.addOnGlobalLayoutListener(fc5Var);
            }
        } catch (Exception e4) {
            ug4.g(e4, true);
        }
        MediaController.x().N0 = this;
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        try {
            boolean z3 = z21.a;
            valueOf = String.valueOf(t9f.h(t9f.w0).n);
            if (t9f.h(t9f.w0).f() != null) {
                String p = faf.p(t9f.h(t9f.w0).f());
                if (!TextUtils.isEmpty(p)) {
                    valueOf = "@" + p;
                }
            }
            if (ConnectionsManager.getInstance(t9f.w0).isTestBackend()) {
                valueOf = valueOf.concat(" [TEST SERVER]");
            }
            hn4Var = (hn4) en4.c().b(hn4.class);
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        if (hn4Var != null) {
            qe1 qe1Var = hn4Var.a;
            ((e23) ((d57) qe1Var.n).b).a(new zw2(qe1Var, valueOf, (byte) 6));
            hn4Var.b("version", "public");
            hn4Var.b("model", Build.MODEL);
            hn4Var.b("manufacturer", Build.MANUFACTURER);
            if (Build.VERSION.SDK_INT >= 31) {
                str = Build.SOC_MODEL;
                hn4Var.b("soc_model", str);
                str2 = Build.SOC_MANUFACTURER;
                hn4Var.b("soc_manufacturer", str2);
            }
            hn4Var.b("device", Build.DEVICE);
            hn4Var.b("product", Build.PRODUCT);
            hn4Var.b("hardware", Build.HARDWARE);
            hn4Var.b("user", Build.USER);
            hn4Var.a();
            roh.b(true);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 28 && ((ActivityManager) getSystemService("activity")).isBackgroundRestricted() && System.currentTimeMillis() - d1i.a.getLong("last_checked", 0L) >= 86400000 && d1i.a.getInt("dismissed_count", 0) < 3) {
                Pattern pattern = qk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                alertDialog$Builder.a.V = fj6.M0(2131754236, null);
                if (oxh.a()) {
                    if (i5 >= 31) {
                        i = 2131754234;
                    } else {
                        i = 2131754233;
                    }
                } else {
                    i = 2131754235;
                }
                alertDialog$Builder.a.X = nm.X2(fj6.M0(i, null));
                int i6 = yle.F5;
                alertDialog$Builder.l(2131624136, 72, yle.v0(null, i6, false), null);
                alertDialog$Builder.m(i6, null);
                alertDialog$Builder.j(fj6.M0(2131746832, null), new gf(this, (byte) 0));
                alertDialog$Builder.g(fj6.M0(2131751695, null), null);
                alertDialog$Builder.a.setOnDismissListener(new h5((byte) 2));
                alertDialog$Builder.a.show();
                d1i.a.edit().putLong("last_checked", System.currentTimeMillis()).apply();
            }
            if (i5 >= 31) {
                getWindow().getDecorView().addOnAttachStateChangeListener(new y86(this));
            }
            o41.a(this.y0, new o00((byte) 8));
            getWindow().getDecorView().setSystemUiVisibility(1792);
            Window window = getWindow();
            try {
                nm.T(window);
                if (i5 >= 28) {
                    window.setNavigationBarDividerColor(0);
                }
            } catch (Throwable th2) {
                ug4.g(th2, true);
            }
            BackupAgent.a();
            zn9.h0(false);
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 34) {
                if (this.m1 == null) {
                    this.m1 = new z86(this);
                }
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.m1);
            } else if (i7 >= 33) {
                if (this.n1 == null) {
                    this.n1 = new a96(this);
                }
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.n1);
            }
            C();
            return;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    @Override
    public final void onDestroy() {
        ow4 ow4Var;
        ArrayList arrayList;
        tx5 tx5Var;
        kb5 kb5Var = oqh.b;
        if (kb5Var != null && kb5Var.e == this) {
            kb5Var.c("AUTH_CANCELED");
            oqh.b.e();
        }
        xe3 b = xe3.b();
        ArrayList arrayList2 = (ArrayList) b.c;
        if (((LaunchActivity) b.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((po8) arrayList2.get(size)).b();
            }
            ((lrb) b.e).c();
            b.f = null;
            ((ArrayList) b.d).clear();
        }
        int i = 0;
        K1 = false;
        L1--;
        gl glVar = this.i1;
        if (glVar != null) {
            unregisterReceiver(glVar);
            this.i1 = null;
        }
        if (L1 == 0) {
            if (PhotoViewer.t9 != null) {
                PhotoViewer.t9.L();
            }
            if (PhotoViewer.D0()) {
                PhotoViewer.s0().L();
            }
            if (SecretMediaViewer.e()) {
                SecretMediaViewer d = SecretMediaViewer.d();
                Runnable runnable = d.r1;
                if (runnable != null) {
                    runnable.run();
                    d.r1 = null;
                }
                d96 d96Var = d.n1;
                if (d96Var != null) {
                    d96Var.a();
                    d.n1 = null;
                }
                ex7.f(d.a).n(d, ex7.v);
                ex7.f(d.a).n(d, ex7.n0);
                ex7.f(d.a).n(d, ex7.k0);
                d.s = false;
                d.P = null;
                cu5 cu5Var = d.k0;
                if (cu5Var != null) {
                    cu5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (tx5Var = d.d) != null) {
                    try {
                        if (tx5Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (l.F()) {
                l.u().q();
            }
            if (oy2.g0 != null) {
                oy2 e2 = oy2.e();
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
                        ug4.g(e3, true);
                    }
                    oy2.g0 = null;
                    ex7.e().k(ex7.m1, 8);
                }
            }
            og5 og5Var = og5.r5;
            if (og5Var != null) {
                og5Var.C();
            }
            d1a d1aVar = d1a.T0;
            if (d1aVar != null) {
                d1aVar.e();
            }
            int i2 = yle.a;
            hz3 hz3Var = hz3.Q1;
            if (hz3Var != null) {
                hz3Var.A0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            dq4 dq4Var = woh.a;
            if (dq4Var != null) {
                dq4Var.e.edit().putFloat("x", (float) dq4Var.c.m.i).putFloat("y", (float) dq4Var.d.m.i).commit();
            }
            woh.a = null;
            SparseArray sparseArray = cn.r;
            if (sparseArray != null) {
                sparseArray.clear();
            }
        }
        MediaController x = MediaController.x();
        if (x.N0 == this) {
            x.N0 = null;
        }
        MediaController x2 = MediaController.x();
        if (x2.O0 == this.y1) {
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
                ug4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            ug4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        o41.h(this.y0);
        VideoAds.dropCache();
        J();
        super.onDestroy();
        f0();
        i64 i64Var = this.h1;
        if (i64Var != null) {
            i64Var.g();
        }
        if (i3 >= 24 && (ow4Var = this.l1) != null) {
            ow4Var.b();
        }
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !apa.A) {
            if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (l.F() && l.u().Z) {
                return super.onKeyUp(i, keyEvent);
            }
            if (nm.S1()) {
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
            actionBarLayout.K();
            if (nm.S1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                if (actionBarLayout2 != null) {
                    actionBarLayout2.K();
                }
                ActionBarLayout actionBarLayout3 = this.t0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.K();
                }
            }
        }
    }

    @Override
    public final void onMultiWindowModeChanged(boolean z) {
        nm.E = z;
        this.z1.a();
        F();
        super.onMultiWindowModeChanged(z);
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, null, true, true);
    }

    @Override
    public final void onPause() {
        boolean z;
        VoIPService sharedInstance;
        pq4 pq4Var;
        qo8 qo8Var;
        super.onPause();
        M1 = false;
        z1g.q(true);
        xe3 b = xe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.b = false;
            lrb lrbVar = (lrb) b.e;
            LaunchActivity launchActivity = lrbVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && lrbVar.f == null && lrbVar.e != null && nm.J1(launchActivity)) {
                lrbVar.i(lrbVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                po8 po8Var = (po8) arrayList.get(i);
                if (po8Var.c == 1 && (pq4Var = po8Var.e) != null && !pq4Var.h && (qo8Var = pq4Var.m) != null && pq4Var.o != null && qo8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = pq4Var.m.getBitmap();
                        if (bitmap != null) {
                            pq4Var.o.setImageBitmap(bitmap);
                            pq4Var.o.setVisibility(0);
                            pq4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        ug4.g(th, true);
                    }
                }
            }
        }
        ex7.e().k(ex7.l1, 4096);
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new wx0(this.S, (byte) 5));
        h0();
        this.s0.M();
        if (nm.S1()) {
            ActionBarLayout actionBarLayout = this.u0;
            if (actionBarLayout != null) {
                actionBarLayout.M();
            }
            ActionBarLayout actionBarLayout2 = this.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.M();
            }
        }
        u98 u98Var = this.C0;
        if (u98Var != null) {
            u98Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((r98) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            if (s0.n2 != null) {
                s0.A(false, false);
            } else {
                yff yffVar = s0.J2;
                if (yffVar != null && s0.c3) {
                    yffVar.r0(nm.J1(s0.H));
                }
            }
        }
        rlb rlbVar = rlb.K2;
        if (rlbVar != null) {
            rlbVar.u(false);
            ilb ilbVar = rlbVar.g1;
            if (ilbVar != null) {
                ilbVar.f.u();
            }
            hlb hlbVar = rlbVar.b1;
            if (hlbVar != null) {
                hlbVar.x(0, true);
            }
        }
        amf.a(this);
        jlf jlfVar = jlf.p1;
        if (jlfVar != null) {
            boolean isInteractive = ((PowerManager) jlfVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(jlfVar.b);
            if (!canDrawOverlays && !jyh.a(jlfVar.b)) {
                z = false;
            } else {
                z = true;
            }
            if (jlfVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = jlf.p1.x0.getMeasuredHeight();
                jlf jlfVar2 = jlf.p1;
                amf.f(jlfVar2.b, jlfVar2.a, jlfVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = jlf.p1.u0;
                if (windowInsets != null) {
                    amf.Z = windowInsets.getSystemWindowInsetTop();
                    jlf.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (jlfVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (amf.d() != null) {
                amf.d().e();
            }
        } else if (amf.d() != null) {
            amf.d().e();
        }
        HashMap hashMap = jza.n;
        if (hashMap != null) {
            for (jza jzaVar : hashMap.values()) {
                iza izaVar = jzaVar.f;
                if (izaVar != null) {
                    izaVar.b = true;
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
        ((lrb) xe3.b().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((lrb) xe3.b().e).f(pictureInPictureUiState);
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z2 = false;
        if (i == 240) {
            int i2 = this.q1;
            if (i2 >= 0) {
                yua n = yua.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z2 = true;
                }
                Utilities.d.b(new f18(n, z2, (byte) 12));
                this.q1 = -1;
            }
        } else if (!v(i, strArr, iArr)) {
        } else {
            org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
            if (this.s0.getFragmentStack().size() != 0) {
                this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            if (nm.S1()) {
                if (this.u0.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
                if (this.t0.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
            }
            jlf.h(iArr, i);
            rlb rlbVar = rlb.K2;
            if (rlbVar != null) {
                y73 y73Var = rlbVar.a;
                Activity activity = rlbVar.b;
                if (iArr != null && iArr.length == 1 && iArr[0] == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i == 111) {
                    rlbVar.w2 = !z;
                    if (z && rlbVar.j0 == 0) {
                        rlbVar.E0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            rlbVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new bkb(rlbVar, (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z) {
                        MediaController.M();
                        rlbVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y73Var, activity);
                        int i3 = yle.F5;
                        alertDialog$Builder.l(2131624139, 72, yle.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.X = nm.X2(fj6.M0(2131746831, null));
                        alertDialog$Builder.j(fj6.M0(2131746832, null), new ikb(rlbVar, (byte) 1));
                        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, y73Var, activity);
                        int i4 = yle.F5;
                        alertDialog$Builder2.l(2131624137, 72, yle.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.X = nm.X2(fj6.M0(2131746841, null));
                        alertDialog$Builder2.j(fj6.M0(2131746832, null), new ikb(rlbVar, (byte) 3));
                        alertDialog$Builder2.g(fj6.M0(2131751695, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, y73Var, activity);
                        int i5 = yle.F5;
                        alertDialog$Builder3.l(2131624139, 72, yle.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.X = nm.X2(fj6.M0(2131746845, null));
                        alertDialog$Builder3.j(fj6.M0(2131746832, null), new ikb(rlbVar, (byte) 6));
                        alertDialog$Builder3.g(fj6.M0(2131751695, null), null);
                        alertDialog$Builder3.a.show();
                    } else {
                        l23 l23Var = rlbVar.C2;
                        if (l23Var != null) {
                            l23Var.run();
                        }
                    }
                    rlbVar.C2 = null;
                }
            }
            ex7.e().k(ex7.m5, Integer.valueOf(i), strArr, iArr);
            if (this.e1.get(i, -1) >= 0) {
                int i6 = this.e1.get(i, -1);
                this.e1.delete(i);
                ex7.e().k(ex7.x5, Integer.valueOf(i6));
            }
            ex7.e().k(ex7.y5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        kk9 kk9Var;
        int i;
        boolean z;
        LaunchActivity launchActivity;
        super.onResume();
        z1g.q(false);
        M1 = true;
        xe3 b = xe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        ArrayList arrayList2 = (ArrayList) b.d;
        if (this == ((LaunchActivity) b.f)) {
            b.b = true;
            lrb lrbVar = (lrb) b.e;
            if (lrbVar.f != null && (launchActivity = lrbVar.b) != null && !nm.J1(launchActivity)) {
                lrbVar.d();
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                po8 po8Var = (po8) arrayList.get(i2);
                pq4 pq4Var = po8Var.e;
                if (pq4Var != null && po8Var.c == 1 && pq4Var.i && !pq4Var.O) {
                    if (!pq4Var.d && pq4Var.b.u() && Settings.canDrawOverlays(pq4Var.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != pq4Var.h) {
                        pq4Var.m();
                        pq4Var.a();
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
        if (yle.o == 3) {
            yle.B(false);
        }
        zk6[] zk6VarArr = zk6.S;
        int i4 = 0;
        while (true) {
            if (i4 >= 4) {
                break;
            }
            if (t9f.h(i4).o() && !zk6.f(i4).M.isEmpty()) {
                zk6.q();
                break;
            }
            i4++;
        }
        I(true);
        ex7.e().k(ex7.m1, 4096);
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.y1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        mk7.w1(this.S).m5(null);
        J0();
        Utilities.d.b(new xq3((byte) 19));
        D(0);
        sz4 sz4Var = sz4.n;
        if (sz4Var != null) {
            h01 h01Var = sz4Var.l;
            if (sz4Var.e) {
                nm.r(sz4Var.k);
                if (!sz4Var.i && h01Var.a < 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                h01Var.a = -1L;
                sz4Var.i = false;
                sz4Var.d(i, 0);
            }
        }
        i0();
        u98 u98Var = this.C0;
        if (u98Var != null && u98Var.b.getVisibility() == 0) {
            this.s0.m();
            if (nm.S1()) {
                ActionBarLayout actionBarLayout = this.u0;
                if (actionBarLayout != null) {
                    actionBarLayout.m();
                }
                ActionBarLayout actionBarLayout2 = this.t0;
                if (actionBarLayout2 != null) {
                    actionBarLayout2.m();
                }
            }
            this.C0.b.l();
            ArrayList arrayList4 = this.D0;
            int size2 = arrayList4.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList4.get(i5);
                i5++;
                ((r98) obj2).l();
            }
        } else {
            this.s0.N();
            if (nm.S1()) {
                ActionBarLayout actionBarLayout3 = this.u0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.N();
                }
                ActionBarLayout actionBarLayout4 = this.t0;
                if (actionBarLayout4 != null) {
                    actionBarLayout4.N();
                }
            }
        }
        ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        R0();
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            bn8 bn8Var = s0.i0;
            if (bn8Var != null) {
                bn8Var.invalidate();
                nm.i3(new yl7(s0, 0, (byte) 9), 100L);
            }
            yff yffVar = s0.J2;
            if (yffVar != null) {
                yffVar.o0(yffVar.S() + 1);
                if (s0.c3) {
                    s0.J2.r0(true);
                }
            }
            jm8 jm8Var = s0.P1;
            if (jm8Var != null && (kk9Var = jm8Var.A0.d) != null) {
                kk9Var.postRunnable(kk9Var.x);
            }
        }
        rlb rlbVar = rlb.K2;
        if (rlbVar != null) {
            rlbVar.P();
        }
        G();
        if (t9f.h(t9f.w0).d0 != null) {
            int i6 = t9f.w0;
            N0(i6, t9f.h(i6).d0);
        } else {
            ibd ibdVar = apa.f1;
            if (ibdVar != null && ibdVar.can_not_skip) {
                int i7 = t9f.w0;
                if (this.F0 == null) {
                    ?? frameLayout = new FrameLayout(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = yle.X5;
                    frameLayout.x = new GradientDrawable(orientation, new int[]{yle.v0(null, i8, false), 0});
                    frameLayout.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yle.v0(null, i8, false), 0});
                    ane.h(i8, null, frameLayout);
                    int i9 = (int) (nm.m / nm.p);
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, nm.M(176.0f) + nm.m));
                    ?? imageView = new ImageView(this);
                    imageView.f(2131624187, 108, 108, null);
                    imageView.d();
                    imageView.getAnimatedDrawable().G(1);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setPadding(0, 0, 0, nm.M(14.0f));
                    frameLayout2.addView((View) imageView, euh.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    imageView.setOnClickListener(new sm0(frameLayout));
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    frameLayout.f = scrollView;
                    nm.z3(scrollView, yle.v0(null, yle.m8, false));
                    scrollView.setPadding(0, nm.M(16.0f), 0, nm.M(16.0f));
                    scrollView.setClipToPadding(false);
                    frameLayout.addView(scrollView, euh.d(-1, -1.0f, 51, 27.0f, i9 + 178, 27.0f, 130.0f));
                    scrollView.addView(frameLayout3);
                    TextView textView = new TextView(this);
                    int i10 = yle.A6;
                    ane.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(nm.o());
                    textView.setText(fj6.M0(2131743231, null));
                    frameLayout3.addView(textView, euh.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    frameLayout.a = textView2;
                    ane.X(textView2, i10, null);
                    ane.G(textView2, yle.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new jm((byte) 0));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                    frameLayout3.addView(textView2, euh.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    ie ieVar = new ie(this, (byte) 3);
                    frameLayout.d = ieVar;
                    ieVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    ieVar.setBackgroundDrawable(qle.f(yle.xi, 4.0f));
                    ieVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    frameLayout.addView(ieVar, euh.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    ieVar.setOnClickListener(new sm0(frameLayout, this));
                    TextView textView3 = new TextView(this);
                    frameLayout.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(nm.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    ieVar.addView(textView3, euh.e(-2, -2, 17));
                    ie ieVar2 = new ie((byte) 4, this, (Object) frameLayout);
                    frameLayout.c = ieVar2;
                    ieVar2.setWillNotDraw(false);
                    ieVar2.setAlpha(0.0f);
                    ieVar2.setScaleX(0.1f);
                    ieVar2.setScaleY(0.1f);
                    ieVar2.setVisibility(4);
                    nc9 nc9Var = new nc9(ieVar2);
                    frameLayout.e = nc9Var;
                    nc9Var.d(null, true, false);
                    nc9Var.o = -1;
                    ieVar.addView(ieVar2, euh.e(36, 36, 17));
                    this.F0 = frameLayout;
                    this.B0.addView((View) frameLayout, euh.c(-1.0f, -1));
                }
                tm0 tm0Var = this.F0;
                tm0Var.w = 0;
                tm0Var.n = ibdVar;
                tm0Var.s = i7;
                TLRPC.Document document = ibdVar.document;
                if (document instanceof TLRPC.TL_document) {
                    tm0Var.r = pg4.t(null, document);
                }
                if (tm0Var.getVisibility() != 0) {
                    tm0Var.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ibdVar.text);
                dc7.b(spannableStringBuilder, ibdVar.entities, false, false, false, false, 0);
                tm0Var.a.setText(spannableStringBuilder);
                boolean z2 = ibdVar.document instanceof TLRPC.TL_document;
                TextView textView4 = tm0Var.b;
                if (z2) {
                    textView4.setText(fj6.M0(2131743237, null).concat(String.format(Locale.US, " (%1$s)", nm.j0(ibdVar.document.size, false, false))));
                } else {
                    textView4.setText(fj6.M0(2131743237, null));
                }
                ex7.f(tm0Var.s).b(tm0Var, ex7.a2);
                ex7.f(tm0Var.s).b(tm0Var, ex7.b2);
                ex7.f(tm0Var.s).b(tm0Var, ex7.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        amf.a(this);
        jlf jlfVar = jlf.p1;
        if (jlfVar != null) {
            if (amf.d() != null) {
                amf.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                jlfVar.y();
            } else if (VoIPService.getSharedState() == null) {
                jlfVar.x0.b();
            }
            jlfVar.M0 = ((KeyguardManager) jlfVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (amf.d() != null) {
                amf.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (amf.d() != null) {
            amf.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = jza.n;
        if (hashMap != null) {
            for (jza jzaVar : hashMap.values()) {
                iza izaVar = jzaVar.f;
                if (izaVar != null) {
                    izaVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ju juVar = P1;
        if (juVar != null) {
            juVar.run();
            P1 = null;
        }
        mk7 w1 = mk7.w1(this.S);
        if (!w1.A3.contains("SETUP_LOGIN_EMAIL") && !w1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            return;
        }
        Utilities.d.b(new ei7(mk7.w1(this.S), (byte) 9));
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
        pq4 pq4Var;
        super.onStop();
        kb5 kb5Var = oqh.b;
        if (kb5Var != null && kb5Var.e == this && Build.VERSION.SDK_INT < 30) {
            kb5 kb5Var2 = oqh.b;
            if (!kb5Var2.f) {
                kb5Var2.c("AUTH_CANCELED");
                oqh.b.e();
            }
        }
        this.x1 = false;
        xe3 b = xe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.a = false;
            ((lrb) b.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                po8 po8Var = (po8) arrayList.get(i);
                byte b2 = po8Var.c;
                mo8 mo8Var = po8Var.a;
                if (b2 == 1 && (pq4Var = po8Var.e) != null && !pq4Var.h && mo8Var.k0()) {
                    mo8Var.b();
                    po8Var.e();
                }
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().h1();
        }
        f21.z(this);
        org.telegram.messenger.a.y = true;
        th5.k(this);
        og5 og5Var = og5.r5;
        if (og5Var != null) {
            og5Var.i1();
        }
        d1a d1aVar = d1a.T0;
        if (d1aVar != null) {
            d1aVar.L0 = true;
            d1aVar.v();
        }
    }

    @Override
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override
    public final void onUserLeaveHint() {
        ((lrb) xe3.b().e).g();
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
                ((org.telegram.ui.ActionBar.e) oq1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            k6 k6Var = actionBarLayout.K;
            if (k6Var != null) {
                k6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, e21 e21Var) {
        if (e21Var != null) {
            e21Var.d();
        }
        mk7 w1 = mk7.w1(i);
        w1.e2().a(str, null, new l86((byte) 0, i, this, w1, e21Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        ArrayList arrayList;
        fgb a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i < jArr2.length) {
                k2d b2 = mk7.w1(this.S).b2(Long.valueOf(jArr2[i]));
                if (b2 != null && !b2.stories_hidden) {
                    z2 = false;
                    break;
                }
                i++;
            } else {
                z2 = true;
                break;
            }
        }
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            xfb S1 = mk7.w1(this.S).S1();
            if (z2) {
                arrayList = S1.h;
            } else {
                arrayList = S1.g;
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            boolean z3 = z2;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            if (!z3) {
                ArrayList arrayList5 = new ArrayList();
                for (int i2 = 0; i2 < jArr2.length; i2++) {
                    k2d b22 = mk7.w1(this.S).b2(Long.valueOf(jArr2[i2]));
                    if (b22 == null || !b22.stories_hidden) {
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
                    i4 = zkg.f(i4, 1, jArr2[i4], arrayList4);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = zkg.f(i4, 1, jArr2[i4], arrayList3);
                }
            }
            if (!arrayList4.isEmpty() && z) {
                mk7 w1 = mk7.w1(this.S);
                int[] iArr = {arrayList4.size()};
                hz5 hz5Var = new hz5(this, iArr, jArr2, (byte) 11);
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    long longValue = ((Long) arrayList4.get(i5)).longValue();
                    ?? tLMethod = new TLMethod();
                    g8c n1 = w1.n1(longValue);
                    tLMethod.peer = n1;
                    if (n1 instanceof o8c) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod, new eg7(w1, longValue, hz5Var, (byte) 3));
                    }
                }
                return;
            }
            long e = t9f.h(this.S).e();
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                long n = gj3.n(((flc) arrayList2.get(i6)).peer);
                if (n != e && !arrayList3.contains(Long.valueOf(n)) && S1.K(n)) {
                    arrayList3.add(Long.valueOf(n));
                }
            }
            if (!arrayList3.isEmpty()) {
                if (R instanceof an3) {
                    try {
                        a = fgb.a(((an3) R).I0.h);
                    } catch (Exception unused) {
                    }
                    fgb fgbVar = a;
                    R.getOrCreateStoryViewer().z();
                    R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, fgbVar, false);
                }
                a = null;
                fgb fgbVar2 = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, fgbVar2, false);
            }
        }
    }

    public final void r0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        pfb pfbVar;
        pfb z2;
        dc7 f;
        dc7 f2;
        TL_stories.StoryItem storyItem2;
        xfb S1 = mk7.w1(this.S).S1();
        flc x = S1.x(j);
        fgb fgbVar = null;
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
                org.telegram.ui.ActionBar.e R = R();
                if (R != null) {
                    if (R instanceof an3) {
                        try {
                            fgbVar = fgb.a(((an3) R).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    fgb fgbVar2 = fgbVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().z1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, fgbVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            pfb z3 = S1.z(0, -1, j, true);
            if (z3 != null && (f2 = z3.f(i)) != null) {
                storyItem = f2.l;
            } else {
                z3 = null;
            }
            if (storyItem == null && (z2 = S1.z(1, -1, j, true)) != null && (f = z2.f(i)) != null) {
                storyItem = f.l;
                pfbVar = z2;
            } else {
                pfbVar = z3;
            }
            if (storyItem != null && pfbVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof an3) {
                    try {
                        fgbVar = fgb.a(((an3) R2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                fgb fgbVar3 = fgbVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().z1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, pfbVar, null, fgbVar3, false);
                return;
            }
        }
        kde kdeVar = new kde();
        kdeVar.peer = mk7.w1(this.S).n1(j);
        kdeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(kdeVar, new j86(this, i, j, z));
    }

    public final void s0(TLRPC.TL_theme tL_theme, q4d q4dVar, xle xleVar) {
        int i = xleVar.j0;
        boolean z = false;
        wle d = xleVar.d(tL_theme, this.S, 0);
        xleVar.d0 = xleVar.c0;
        xleVar.u(d.a);
        d.s = q4dVar;
        if (i != xleVar.j0) {
            z = true;
        }
        u0(new ooe(xleVar, z, 0, false, false));
    }

    @Override
    public final void setRequestedOrientation(int i) {
        nm.g = -10;
        nm.h = -10;
        nm.i = null;
        super.setRequestedOrientation(i);
    }

    @Override
    public final boolean t(defpackage.an3 r49, java.util.ArrayList r50, final java.lang.CharSequence r51, boolean r52, boolean r53, int r54, final int r55, defpackage.xxe r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t(an3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, xxe):boolean");
    }

    public final void t0(final int r16, int r17, final defpackage.bxb r18, final int r19, org.telegram.tgnet.TLRPC.TL_forumTopic r20, final java.lang.Runnable r21, final java.lang.String r22, final java.lang.Integer r23, final byte[] r24, final int r25, final java.util.ArrayList r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t0(int, int, bxb, int, org.telegram.tgnet.TLRPC$TL_forumTopic, java.lang.Runnable, java.lang.String, java.lang.Integer, byte[], int, java.util.ArrayList, int):void");
    }

    public final void u0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) O()).S(eVar);
    }

    public final boolean v0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) O()).U(eVar, z, z2);
    }

    @Override
    public final boolean w(defpackage.an3 r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.w(an3):boolean");
    }

    public final void w0(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i < arrayList.size()) {
                if (arrayList.get(i) instanceof ny0) {
                    ny0 ny0Var = (ny0) arrayList.get(i);
                    if (ny0Var.isShowing() && ny0Var.M == j) {
                        return;
                    }
                }
                i++;
            } else {
                org.telegram.ui.ActionBar.e T = T();
                if (T != null && T.sheetsStack != null) {
                    for (int i2 = 0; i2 < T.sheetsStack.size(); i2++) {
                        if (T.sheetsStack.get(i2).s()) {
                            T.sheetsStack.get(i2);
                        }
                    }
                }
                y54 v = this.s0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                k86 k86Var = new k86(this, (byte) 0);
                k2d b2 = mk7.w1(this.S).b2(Long.valueOf(j));
                if (b2 != null) {
                    k86Var.a(b2);
                    return;
                } else {
                    cn7.c0(this.S).a.b(new og2(this, j, k86Var, (byte) 29));
                    return;
                }
            }
        }
    }

    public final void x0(Long l, m66 m66Var, e21 e21Var, pd2 pd2Var) {
        li1 I0 = mk7.w1(this.S).I0();
        if (e21Var != null) {
            e21Var.d();
        }
        I0.a(l.longValue(), new ic5(this, e21Var, m66Var, I0, l, pd2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final q4d q4dVar, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final e21 e21Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final k2d k2dVar, final m66 m66Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.bot_id = mk7.w1(i).u1(k2dVar);
        tLObject.short_name = str26;
        tLMethod.app = tLObject;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.I1;
                final e21 e21Var2 = e21Var;
                if (e21Var2 != null) {
                    e21Var2.b();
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
                    final q4d q4dVar2 = q4dVar;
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
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            String str58 = LaunchActivity.I1;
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
                            q4d q4dVar3 = q4dVar2;
                            String str76 = str48;
                            String str77 = str49;
                            String str78 = str50;
                            String str79 = str51;
                            boolean z25 = z18;
                            String str80 = str52;
                            boolean z26 = i12;
                            launchActivity2.C0(i13, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, z24, num5, l5, l6, num6, str71, hashMap3, str72, str73, str74, str75, q4dVar3, str76, str77, str78, str79, z25, str80, z26 ? 1 : 0, i8, str53, str54, str55, null, null, e21Var2, z13, i9, false, i10, i11, null, null, z20, str56, z14, z15, z16, z21, z22, str57, null, z23, null);
                        }
                    });
                    return;
                }
                final cdd cddVar = (cdd) tLObject2;
                final m66 m66Var2 = m66Var;
                final k2d k2dVar2 = k2dVar;
                final String str58 = str27;
                final boolean z24 = z6;
                final boolean z25 = z5;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        e eVar;
                        String str59 = LaunchActivity.I1;
                        m66Var2.run();
                        AtomicBoolean atomicBoolean = new AtomicBoolean();
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        yy5 yy5Var = null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            eVar = (e) h50.g(1, arrayList);
                        } else {
                            eVar = null;
                        }
                        int i13 = i7;
                        k2d k2dVar3 = k2dVar2;
                        cdd cddVar2 = cddVar;
                        String str60 = str58;
                        boolean z26 = z14;
                        boolean z27 = z15;
                        boolean z28 = z16;
                        boolean z29 = z13;
                        y76 y76Var = new y76(launchActivity2, eVar, i13, k2dVar3, cddVar2, atomicBoolean, str60, z26, z27, z28, z29);
                        if (z24) {
                            y76Var.run();
                        } else if (cddVar2.inactive && z25) {
                            fn3 fn3Var = new fn3(y76Var, (byte) 22);
                            e21 e21Var3 = e21Var2;
                            if (e21Var3 != null) {
                                yy5Var = new yy5(e21Var3, (byte) 7);
                            }
                            cc7.S(launchActivity2, fn3Var, yy5Var);
                        } else if (!cddVar2.request_write_access && !z29) {
                            y76Var.run();
                        } else {
                            qk.n(eVar, atomicBoolean, k2dVar3, y76Var);
                        }
                    }
                });
            }
        });
    }

    public final void z(int i) {
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26) {
            return;
        }
        ValueAnimator valueAnimator = this.F1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F1 = null;
        }
        if (i3 >= 26) {
            i2 = getWindow().getNavigationBarColor();
        } else {
            i2 = 0;
        }
        ValueAnimator ofArgb = ValueAnimator.ofArgb(i2, i);
        this.F1 = ofArgb;
        ofArgb.addUpdateListener(new i86(this, (byte) 1));
        this.F1.addListener(new qo(this, i, (byte) 5));
        this.F1.setInterpolator(i63.h);
        this.F1.setDuration(320L);
        this.F1.start();
    }

    public final void z0(boolean z) {
        ActionBarLayout actionBarLayout = this.t0;
        if (actionBarLayout != null) {
            actionBarLayout.W(z, z);
        } else {
            this.s0.W(z, z);
        }
    }

    @Override
    public final void e(int[] iArr) {
    }
}
