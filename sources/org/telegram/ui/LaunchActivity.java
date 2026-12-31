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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class LaunchActivity extends ni0 implements bo5, ss7, dl3 {
    public static final String I1 = UUID.randomUUID().toString();
    public static final Pattern J1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean K1;
    public static int L1;
    public static boolean M1;
    public static LaunchActivity N1;
    public static Pattern O1;
    public static ku P1;
    public static LaunchActivity Q1;
    public mz0 A0;
    public bf A1;
    public ft3 B0;
    public bf B1;
    public j58 C0;
    public boolean C1;
    public long D1;
    public lre E0;
    public int[] E1;
    public nm0 F0;
    public ValueAnimator F1;
    public lib G1;
    public bf H0;
    public int H1;
    public View I0;
    public bf J0;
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
    public mbd U0;
    public String V;
    public zue V0;
    public String W;
    public c1d W0;
    public CharSequence X;
    public boolean X0;
    public ArrayList Y;
    public bf Y0;
    public ArrayList Z;
    public ArrayList a0;
    public boolean a1;
    public Uri b0;
    public m8a b1;
    public String c0;
    public bt3 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public k44 h1;
    public il i1;
    public oag j1;
    public l95 k0;
    public boolean k1;
    public ArrayList l0;
    public yt4 l1;
    public ArrayList m0;
    public o56 m1;
    public String n0;
    public p56 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public Dialog p1;
    public qxe q0;
    public j51 r0;
    public boolean r1;
    public ActionBarLayout s0;
    public r7g s1;
    public ActionBarLayout t0;
    public r7g t1;
    public ActionBarLayout u0;
    public r56 v0;
    public a56 v1;
    public FrameLayout w0;
    public af2 w1;
    public ca1 x0;
    public boolean x1;
    public ju5 y0;
    public ViewGroup y1;
    public m56 z0;
    public final h08 z1;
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
    public final k56 g1 = new Object();
    public int q1 = -1;
    public boolean u1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.z1 = new h08(this);
        this.H1 = 0;
    }

    public static void D0(l5 l5Var, jl3 jl3Var, CharSequence charSequence, long j, z77 z77Var, long j2, boolean z, int i, int i2) {
        boolean z2;
        jia jiaVar;
        jia jiaVar2;
        int i3 = l5Var.a;
        if (jl3Var != null && (jiaVar2 = jl3Var.L2) != null && !jiaVar2.n) {
            z2 = false;
        } else {
            z2 = true;
        }
        tcd tcdVar = null;
        if (z2 && jl3Var != null && (jiaVar = jl3Var.L2) != null) {
            tcdVar = jiaVar.getLoadedWebPage();
        }
        tcd tcdVar2 = tcdVar;
        if (!TextUtils.isEmpty(charSequence)) {
            if (tcdVar2 == null && z2) {
                hba.Z(l5Var, charSequence, j, j2, z, i, i2);
                return;
            }
            CharSequence G = hba.G(charSequence);
            if (G != null && G.length() != 0) {
                CharSequence[] charSequenceArr = {G};
                hba.B(i3).q0(fba.d(charSequenceArr[0].toString(), j, z77Var, z77Var, tcdVar2, z2, cw6.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
            }
        }
    }

    public static void E(int i) {
        LaunchActivity launchActivity = Q1;
        if (launchActivity != null) {
            launchActivity.D(i);
        }
    }

    public static void H0(LaunchActivity launchActivity, int i, mkb mkbVar, String str, boolean z) {
        String I12;
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            long j = mkbVar.bot_id;
            m8g b = m8g.b(i, j, j, mkbVar.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() != null && launchActivity.P().m(b) != null) {
                return;
            }
            s8d b2 = gg7.w1(i).b2(Long.valueOf(mkbVar.bot_id));
            if (b2 == null) {
                I12 = null;
            } else {
                I12 = gg7.w1(i).I1(b2.restriction_reason);
            }
            if (!TextUtils.isEmpty(I12)) {
                gg7.w1(i);
                gg7.k5(I12, R);
                return;
            }
            cy0 cy0Var = new cy0(launchActivity, R.getResourceProvider());
            cy0Var.F0 = false;
            cy0Var.B(z);
            cy0Var.p0 = launchActivity;
            cy0Var.x(R, b);
            cy0Var.show();
        }
    }

    public static void L() {
        a44 a44Var;
        ArrayList<th0> arrayList;
        org.telegram.ui.ActionBar.e T = T();
        if (T != null) {
            if (T.getParentLayout() instanceof ActionBarLayout) {
                a44Var = ((ActionBarLayout) T.getParentLayout()).v();
            } else {
                a44Var = null;
            }
            if (a44Var != null && (arrayList = a44Var.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    a44Var.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<th0> arrayList2 = T.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    T.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = cy0.e1.iterator();
            while (it.hasNext()) {
                arrayList3.add((cy0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((cy0) obj).m(true);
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
            return ((ActionBarLayout) ((fo5) c50.g(1, N1.T))).r();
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
            return ((fo5) c50.g(1, N1.T)).getLastFragment();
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
            return ((fo5) c50.g(1, N1.T)).getSafeLastFragment();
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
            return rf6.M0(i, str);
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
                        qe4.g(e, true);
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
        lib libVar;
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && (decorView = launchActivity.getWindow().getDecorView()) != null) {
            if (Build.VERSION.SDK_INT >= 33 && ((libVar = launchActivity.G1) == null || ((View) libVar.a) != decorView)) {
                launchActivity.G1 = new lib(decorView);
            }
            lib libVar2 = launchActivity.G1;
            if (libVar2 != null) {
                View view = (View) libVar2.a;
                ArrayList arrayList = libVar2.b;
                if (arrayList.size() < 7) {
                    float max = (Math.max(Math.max(n3i.a(0.0f, 0.0f, f, f2), n3i.a(view.getWidth(), 0.0f, f, f2)), Math.max(n3i.a(0.0f, view.getHeight(), f, f2), n3i.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (pm.p * 1200.0f);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                    kib kibVar = new kib(f, f2, f3);
                    ofFloat.addUpdateListener(new r7b(libVar2, kibVar, (byte) 1));
                    ofFloat.addListener(new j68(libVar2, kibVar, (byte) 22));
                    ofFloat.setInterpolator(t43.g);
                    ofFloat.setDuration(max * 1000.0f);
                    arrayList.add(kibVar);
                    libVar2.i();
                    ofFloat.start();
                }
            }
        }
    }

    public static s56 d0() {
        LaunchActivity launchActivity = N1;
        if (launchActivity != null) {
            return new s56(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        fj0 fj0Var;
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = n21.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        ij0 e = ij0.e();
        String str = e.a;
        if (str != null && (i = e.b) != 0) {
            fj0Var = new fj0(str, i, e.c);
        } else {
            fj0Var = null;
        }
        boolean z3 = this.u1;
        this.u1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        kd7 kd7Var = new kd7(this, z3, fj0Var, (byte) 28);
        ((ApplicationLoaderImpl) aVar).getClass();
        ij0.e().a(kd7Var, z);
    }

    public final int A0(final int i, final b36 b36Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final iqb iqbVar, final Runnable runnable, final String str, final int i2, final int i3) {
        int longValue;
        if (iqbVar == null) {
            return 0;
        }
        final ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.o1(iqbVar);
        if (num2 != null) {
            longValue = num.intValue();
        } else {
            longValue = (int) l.longValue();
        }
        tLMethod.msg_id = longValue;
        return ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, jxb jxbVar) {
                String str2 = LaunchActivity.I1;
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i4 = i;
                final iqb iqbVar2 = iqbVar;
                final Long l2 = l;
                final Integer num4 = num2;
                final Integer num5 = num;
                final Runnable runnable2 = runnable;
                final String str3 = str;
                final Integer num6 = num3;
                final byte[] bArr2 = bArr;
                final int i5 = i2;
                final int i6 = i3;
                final x9e x9eVar = tLMethod;
                final b36 b36Var2 = b36Var;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.x36.run():void");
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.S == zhf.w0 && this.s1 != null) {
            return;
        }
        r7g r7gVar = this.s1;
        if (r7gVar != null) {
            r7gVar.a();
            this.s1 = null;
        }
        int i = zhf.w0;
        this.S = i;
        r7g r7gVar2 = new r7g(ws7.f(i), this);
        r7gVar2.b(ws7.t3);
        r7gVar2.b(ws7.J2);
        r7gVar2.b(ws7.l0);
        r7gVar2.b(ws7.f5);
        r7gVar2.b(ws7.V1);
        r7gVar2.b(ws7.O0);
        r7gVar2.b(ws7.h3);
        r7gVar2.b(ws7.i3);
        r7gVar2.b(ws7.j3);
        r7gVar2.b(ws7.T0);
        r7gVar2.b(ws7.e1);
        r7gVar2.b(ws7.P);
        r7gVar2.b(ws7.P0);
        r7gVar2.b(ws7.a2);
        r7gVar2.b(ws7.b2);
        r7gVar2.b(ws7.x1);
        r7gVar2.b(ws7.x2);
        r7gVar2.b(ws7.z1);
        r7gVar2.b(ws7.r5);
        r7gVar2.b(ws7.o5);
        r7gVar2.b(ws7.A5);
        r7gVar2.b(ws7.Z5);
        this.s1 = r7gVar2;
    }

    public final void B0(android.net.Uri r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.B0(android.net.Uri):void");
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            yt4 yt4Var = this.l1;
            if (yt4Var == null && oia.n) {
                yt4Var = yt4.a(this, this.y0);
                this.l1 = yt4Var;
            }
            if (yt4Var != null && !oia.n) {
                yt4Var.b();
                this.l1 = null;
            }
        }
    }

    public final void C0(final int r66, final java.lang.String r67, final java.lang.String r68, final java.lang.String r69, final java.lang.String r70, final java.lang.String r71, final java.lang.String r72, final java.lang.String r73, final java.lang.String r74, final java.lang.String r75, final java.lang.String r76, final java.lang.String r77, final java.lang.String r78, final boolean r79, final java.lang.Integer r80, final java.lang.Long r81, final java.lang.Long r82, final java.lang.Integer r83, final java.lang.String r84, final java.util.HashMap r85, final java.lang.String r86, final java.lang.String r87, final java.lang.String r88, final java.lang.String r89, final defpackage.mbd r90, final java.lang.String r91, final java.lang.String r92, final java.lang.String r93, final java.lang.String r94, final boolean r95, final java.lang.String r96, final int r97, final int r98, final java.lang.String r99, final java.lang.String r100, final java.lang.String r101, final java.lang.String r102, final java.lang.String r103, final defpackage.t11 r104, final boolean r105, final int r106, final boolean r107, final int r108, final int r109, final java.lang.String r110, final java.lang.String r111, final boolean r112, final java.lang.String r113, final boolean r114, final boolean r115, final boolean r116, final boolean r117, final boolean r118, final java.lang.String r119, final java.lang.Integer r120, final boolean r121, final byte[] r122) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.C0(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.String, java.util.HashMap, java.lang.String, java.lang.String, java.lang.String, java.lang.String, mbd, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, t11, boolean, int, boolean, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.String, java.lang.Integer, boolean, byte[]):void");
    }

    public final void D(int i) {
        Q1 = this;
        Set set = q80.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - oia.F) >= 86400) {
            oia.F = currentTimeMillis;
            Utilities.f.b(new ze(currentTimeMillis, le4.k(4), (byte) 6));
        }
        if (n21.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - oia.G) >= 3600) {
                oia.G = currentTimeMillis2;
                Utilities.f.b(new lx0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT >= 26 && i == 0) || this.C1) {
            return;
        }
        Utilities.e.c(new hw1(this, i, (byte) 2), 2000L);
    }

    public final void E0(int i) {
        this.B0.setInternalNavigationBarColor(i);
        dz0 P = P();
        if (P != null) {
            P.setNavigationBarColor(i);
        }
    }

    public final void F() {
        int i;
        boolean z;
        if (pm.S1() && this.u0 != null) {
            Boolean bool = pm.L;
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
            if (!pm.E && (!pm.R1() || getResources().getConfiguration().orientation == 2)) {
                this.Q0 = false;
                List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    while (1 < fragmentStack.size()) {
                        org.telegram.ui.ActionBar.e eVar = fragmentStack.get(1);
                        if (eVar instanceof wu1) {
                            wu1 wu1Var = (wu1) eVar;
                            wu1Var.r5 = true;
                            wu1Var.s5 = true;
                        }
                        eVar.onPause();
                        eVar.onFragmentDestroy();
                        eVar.setParentLayout(null);
                        fragmentStack.remove(eVar);
                        this.u0.b(-1, eVar);
                    }
                    j58 j58Var = this.C0;
                    if (j58Var == null || j58Var.b.getVisibility() != 0) {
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
                ca1 ca1Var = this.x0;
                if (!this.u0.getFragmentStack().isEmpty()) {
                    i2 = 8;
                }
                ca1Var.setVisibility(i2);
                return;
            }
            this.Q0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = this.u0.getFragmentStack();
            if (!fragmentStack2.isEmpty()) {
                while (fragmentStack2.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar2 = fragmentStack2.get(0);
                    if (eVar2 instanceof wu1) {
                        wu1 wu1Var2 = (wu1) eVar2;
                        wu1Var2.r5 = true;
                        wu1Var2.s5 = true;
                    }
                    eVar2.onPause();
                    eVar2.onFragmentDestroy();
                    eVar2.setParentLayout(null);
                    fragmentStack2.remove(eVar2);
                    this.s0.b(-1, eVar2);
                }
                j58 j58Var2 = this.C0;
                if (j58Var2 == null || j58Var2.b.getVisibility() != 0) {
                    this.s0.W(true, true);
                }
            }
            this.u0.getView().setVisibility(8);
            ca1 ca1Var2 = this.x0;
            if (!this.s0.getFragmentStack().isEmpty()) {
                i2 = 8;
            }
            ca1Var2.setVisibility(i2);
        }
    }

    public final void F0() {
        ViewGroup view;
        int i;
        int indexOfChild = this.B0.indexOfChild(this.v0);
        ft3 ft3Var = this.B0;
        if (indexOfChild != -1) {
            view = this.v0;
        } else {
            view = this.s0.getView();
        }
        int indexOfChild2 = ft3Var.indexOfChild(view);
        if (indexOfChild2 != -1) {
            this.B0.removeViewAt(indexOfChild2);
        }
        if (pm.S1()) {
            getWindow().setSoftInputMode(16);
            r56 r56Var = new r56(this, this);
            this.v0 = r56Var;
            ft3 ft3Var2 = this.B0;
            if (indexOfChild2 != -1) {
                ft3Var2.addView(r56Var, indexOfChild2, g2i.c(-1.0f, -1));
            } else {
                ft3Var2.addView(r56Var, g2i.c(-1.0f, -1));
            }
            ca1 ca1Var = new ca1(this, null);
            this.x0 = ca1Var;
            ca1Var.setOccupyStatusBar(false);
            this.x0.O(ave.q0());
            this.v0.addView(this.x0, g2i.w(-1, -1));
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
            this.w0.setOnTouchListener(new d7(this, (byte) 8));
            this.w0.setOnClickListener(new u20((byte) 9));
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
            ft3 ft3Var3 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild2 != -1) {
                ft3Var3.addView(actionBarLayout3.getView(), indexOfChild2, new ViewGroup.LayoutParams(-1, -1));
            } else {
                ft3Var3.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        ixh.a(this, oia.t1, false);
    }

    public final void G() {
        boolean z;
        org.telegram.ui.ActionBar.e hn6Var;
        ActionBarLayout actionBarLayout;
        if (this.s0 != null && !this.o1 && zhf.h(this.S).o()) {
            boolean z2 = hoa.n(this.S).a;
            List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
            if (!fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof aoa)) {
                z = true;
            } else {
                z = false;
            }
            if (!z && pm.S1() && (actionBarLayout = this.t0) != null) {
                List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
                if (fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof aoa)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z2 != z) {
                if (pm.S1()) {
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
                    hn6Var = new org.telegram.ui.ActionBar.e(null);
                } else {
                    hn6Var = new hn6();
                }
                actionBarLayout2.b(-3, hn6Var);
                this.s0.W(true, true);
                if (pm.S1()) {
                    this.t0.W(true, true);
                    this.u0.W(true, true);
                }
            }
        }
    }

    public final bf G0(AlertDialog$Builder alertDialog$Builder) {
        try {
            bf o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new ah(this, o, (byte) 10));
            this.G0.add(o);
            return o;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        org.telegram.ui.ActionBar.e eVar;
        int v0;
        uu1 uu1Var;
        boolean z4;
        ArrayList arrayList = this.h0;
        boolean z5 = true;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) c50.g(1, arrayList);
        } else {
            eVar = null;
        }
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            if (arrayList.size() > 1) {
                eVar = (org.telegram.ui.ActionBar.e) c50.g(2, arrayList);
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
                        th0 lastSheet = actionBarLayout.v().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.f();
                        }
                    } else {
                        ArrayList<th0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            th0 th0Var = (th0) c50.g(1, eVar.sheetsStack);
                            if (th0Var.s()) {
                                z4 = th0Var.f();
                            }
                        }
                    }
                }
            } else {
                z4 = en2.h(ave.v0(null, ave.m8, true)) > 0.699999988079071d;
            }
            pm.p3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            if (eVar != null && z) {
                v0 = eVar.getNavigationBarColor();
            } else {
                v0 = ave.v0(null, ave.U6, true);
            }
            if (eVar instanceof wu1) {
                wu1 wu1Var = (wu1) eVar;
                if (!wu1Var.Oc || (wu1Var.w.s != 1 && ((uu1Var = wu1Var.Na) == null || !uu1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (P() != null && P().L > 0) {
                c = 0;
            }
            if (this.s0.v() != null) {
                a44 v = this.s0.v();
                if (v.sheetsStack != null) {
                    for (int i = 0; i < v.sheetsStack.size(); i++) {
                        th0 th0Var2 = v.sheetsStack.get(i);
                        if (th0Var2.w()) {
                            v0 = th0Var2.e(v0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = cy0.e1.iterator();
            while (it.hasNext()) {
                v0 = ((cy0) it.next()).e(v0);
                c = 0;
            }
            E0(v0);
            if ((c != 0 || pm.B(v0) < 0.721f) && c != 1) {
                z5 = false;
            }
            pm.m3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    public final void I(boolean z) {
        ed2 ed2Var;
        long j;
        boolean z2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z3 = false;
        if (sharedInstance != null && (ed2Var = sharedInstance.groupCall) != null) {
            boolean z4 = this.p0;
            h4c groupCallPeer = sharedInstance.getGroupCallPeer();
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
                j = zhf.h(this.S).n;
            }
            xyb xybVar = (xyb) ed2Var.d.f(j);
            if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && xybVar.raise_hand_rating != 0) {
                z3 = true;
            }
            this.p0 = z3;
            if (!z && z4 && !z3 && !z2 && rd5.r5 == null) {
                O0(38);
                return;
            }
            return;
        }
        this.p0 = false;
    }

    public final void I0(ev4 ev4Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.i0;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) c50.g(1, arrayList);
        } else {
            ArrayList arrayList2 = this.j0;
            if (!arrayList2.isEmpty()) {
                eVar = (org.telegram.ui.ActionBar.e) c50.g(1, arrayList2);
            } else {
                ArrayList arrayList3 = this.h0;
                if (!arrayList3.isEmpty()) {
                    eVar = (org.telegram.ui.ActionBar.e) c50.g(1, arrayList3);
                } else {
                    eVar = null;
                }
            }
        }
        if (j41.a(eVar)) {
            ev4Var.a(j41.b0(eVar)).j();
        }
    }

    @Override
    public final boolean J() {
        ArrayList arrayList = this.Y;
        if ((arrayList != null && arrayList.size() == 1) || this.V != null) {
            return true;
        }
        return false;
    }

    public final void J0() {
        boolean z;
        String str;
        String str2;
        byte b;
        boolean z2;
        of6 of6Var;
        if (zhf.h(this.S).o()) {
            try {
                if (!this.K0 && !org.telegram.messenger.a.x) {
                    String string = gg7.g1().getString("language_showed2", "");
                    final String str3 = gg7.w1(this.S).y3;
                    if (string.equals(str3)) {
                        if (n21.a) {
                            qe4.b("alert already showed for ".concat(string));
                            return;
                        }
                        return;
                    }
                    final of6[] of6VarArr = new of6[2];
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
                        if (i < rf6.D0().J.size()) {
                            try {
                                of6 of6Var2 = (of6) rf6.D0().J.get(i);
                                b = b2;
                                z2 = true;
                                z2 = true;
                                try {
                                    if (of6Var2.c.equals("en")) {
                                        of6VarArr[b] = of6Var2;
                                    }
                                    if (of6Var2.c.replace("_", "-").equals(str3) || of6Var2.c.equals(str) || of6Var2.c.equals(str2)) {
                                        of6VarArr[1] = of6Var2;
                                    }
                                    if (of6VarArr[b] != null && of6VarArr[1] != null) {
                                        break;
                                    }
                                    i++;
                                    b2 = b;
                                } catch (Exception e) {
                                    e = e;
                                    z = z2;
                                    qe4.g(e, z);
                                    return;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z2 = true;
                                z = z2;
                                qe4.g(e, z);
                                return;
                            }
                        } else {
                            b = b2;
                            z2 = true;
                            break;
                        }
                    }
                    of6 of6Var3 = of6VarArr[b];
                    if (of6Var3 != null && (of6Var = of6VarArr[z2 ? 1 : 0]) != null && of6Var3 != of6Var) {
                        if (n21.a) {
                            qe4.b("show lang alert for " + of6VarArr[b].b() + " and " + of6VarArr[z2 ? 1 : 0].b());
                        }
                        this.L0 = null;
                        this.M0 = null;
                        boolean z3 = z2 ? 1 : 0;
                        this.K0 = z3;
                        g7e g7eVar = new g7e();
                        g7eVar.lang_pack = "android";
                        g7eVar.lang_code = of6VarArr[z3 ? 1 : 0].c();
                        g7eVar.keys.add("English");
                        g7eVar.keys.add("ChooseYourLanguage");
                        g7eVar.keys.add("ChooseYourLanguageOther");
                        g7eVar.keys.add("ChangeLanguageLater");
                        final byte b3 = b;
                        ConnectionsManager.getInstance(this.S).sendRequest(g7eVar, new RequestDelegate(this) {
                            public final LaunchActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(TLObject tLObject, jxb jxbVar) {
                                int i2 = 0;
                                switch (b3) {
                                    case 0:
                                        String str4 = LaunchActivity.I1;
                                        final HashMap hashMap = new HashMap();
                                        if (tLObject instanceof Vector) {
                                            Vector vector = (Vector) tLObject;
                                            while (i2 < vector.objects.size()) {
                                                l9c l9cVar = (l9c) vector.objects.get(i2);
                                                hashMap.put(l9cVar.key, l9cVar.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity = this.b;
                                        final of6[] of6VarArr2 = of6VarArr;
                                        final String str5 = str3;
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str6 = str5;
                                                of6[] of6VarArr3 = of6VarArr2;
                                                HashMap hashMap2 = hashMap;
                                                LaunchActivity launchActivity2 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str7 = LaunchActivity.I1;
                                                        launchActivity2.L0 = hashMap2;
                                                        if (launchActivity2.M0 != null) {
                                                            launchActivity2.K0(of6VarArr3[1], of6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity2.M0 = hashMap2;
                                                        if (launchActivity2.L0 != null) {
                                                            launchActivity2.K0(of6VarArr3[1], of6VarArr3[0], str6);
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
                                                l9c l9cVar2 = (l9c) vector2.objects.get(i2);
                                                hashMap2.put(l9cVar2.key, l9cVar2.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity2 = this.b;
                                        final of6[] of6VarArr3 = of6VarArr;
                                        final String str7 = str3;
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                of6[] of6VarArr32 = of6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(of6VarArr32[1], of6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(of6VarArr32[1], of6VarArr32[0], str62);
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
                        g7e g7eVar2 = new g7e();
                        g7eVar2.lang_pack = "android";
                        g7eVar2.lang_code = of6VarArr[b3].c();
                        g7eVar2.keys.add("English");
                        g7eVar2.keys.add("ChooseYourLanguage");
                        g7eVar2.keys.add("ChooseYourLanguageOther");
                        g7eVar2.keys.add("ChangeLanguageLater");
                        ConnectionsManager.getInstance(this.S).sendRequest(g7eVar2, new RequestDelegate(this) {
                            public final LaunchActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(TLObject tLObject, jxb jxbVar) {
                                int i2 = 0;
                                switch (b3) {
                                    case 0:
                                        String str4 = LaunchActivity.I1;
                                        final HashMap hashMap = new HashMap();
                                        if (tLObject instanceof Vector) {
                                            Vector vector = (Vector) tLObject;
                                            while (i2 < vector.objects.size()) {
                                                l9c l9cVar = (l9c) vector.objects.get(i2);
                                                hashMap.put(l9cVar.key, l9cVar.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity = this.b;
                                        final of6[] of6VarArr2 = of6VarArr;
                                        final String str5 = str3;
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str5;
                                                of6[] of6VarArr32 = of6VarArr2;
                                                HashMap hashMap22 = hashMap;
                                                LaunchActivity launchActivity22 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(of6VarArr32[1], of6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(of6VarArr32[1], of6VarArr32[0], str62);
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
                                                l9c l9cVar2 = (l9c) vector2.objects.get(i2);
                                                hashMap2.put(l9cVar2.key, l9cVar2.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity2 = this.b;
                                        final of6[] of6VarArr3 = of6VarArr;
                                        final String str7 = str3;
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                of6[] of6VarArr32 = of6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(of6VarArr32[1], of6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(of6VarArr32[1], of6VarArr32[0], str62);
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

    public final void K() {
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
        if (pm.S1()) {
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

    public final void K0(defpackage.of6 r18, defpackage.of6 r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.K0(of6, of6, java.lang.String):void");
    }

    public final void L0(boolean z, boolean z2, int i, int i2, qb3 qb3Var) {
        if (this.B0 != null && !isFinishing()) {
            if (this.C0 == null) {
                this.C0 = new j58(this);
            }
            oia.v = true;
            int i3 = 0;
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
                PhotoViewer.q0().A(false, true);
            } else if (l.F() && l.u().Z) {
                l.u().l(false, true);
            }
            neb.w();
            z77 z77Var = MediaController.x().y0;
            if (z77Var != null && z77Var.u4()) {
                MediaController.x().l(true, true, false, false);
            }
            this.C0.show();
            i58 i58Var = this.C0.b;
            ArrayList arrayList = this.D0;
            arrayList.isEmpty();
            i58Var.m(z2, i, i2, new b36(this, qb3Var, (byte) 6));
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                g58 g58Var = (g58) arrayList.get(i4);
                if (z) {
                    arrayList.size();
                }
                g58Var.m(z2, i, i2, null);
            }
            oia.A = true;
            jf jfVar = new jf(this, (byte) 4);
            this.C0.b.setDelegate(jfVar);
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((g58) obj).setDelegate(jfVar);
            }
            try {
                vu7.o(zhf.w0).b0();
            } catch (Exception e) {
                qe4.g(e, true);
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
        if ((dialog == null || !dialog.isShowing()) && !oia.A) {
            int i = this.S;
            hoa n = hoa.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T != null && T.getParentActivity() != null && !(T instanceof aoa)) {
                s8d f = zhf.h(i).f();
                if (f != null && !TextUtils.isEmpty(f.phone)) {
                    str = loa.m(new StringBuilder("+"), f.phone, oc8.g());
                } else {
                    str = "";
                }
                if (n.p() && !this.r1) {
                    this.r1 = true;
                    this.p1 = aoa.j0(T);
                    return;
                }
                int B = n.B();
                if (B == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder.a.V = rf6.M0(2131744832, null);
                    alertDialog$Builder.a.X = pm.X2(rf6.a0(null, null, 2131744833, str));
                    alertDialog$Builder.j(rf6.M0(2131744834, null), new w46(this, i, (byte) 1));
                    alertDialog$Builder.g(rf6.M0(2131744839, null), null);
                    showDialog = T.showDialog(alertDialog$Builder.a);
                    this.p1 = showDialog;
                } else if (B == 1) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder2.a.V = rf6.M0(2131744823, null);
                    alertDialog$Builder2.a.X = rf6.M0(2131744824, null);
                    alertDialog$Builder2.j(rf6.M0(2131744819, null), new j6(T, (byte) 4));
                    alertDialog$Builder2.g(rf6.M0(2131744839, null), null);
                    showDialog = T.showDialog(alertDialog$Builder2.a);
                    this.p1 = showDialog;
                } else {
                    return;
                }
                if (showDialog != null) {
                    n.M = false;
                    n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                    Utilities.d.b(new coa(n, (byte) 12));
                }
            }
        }
    }

    public final void N0(int i, okd okdVar) {
        if (this.E0 == null) {
            final ?? frameLayout = new FrameLayout(this);
            bwe.h(ave.X5, null, frameLayout);
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(2131231654);
            linearLayout.addView(imageView, g2i.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = ave.A6;
            of4.x(textView, i2, null, 1, 17.0f);
            textView.setText(rf6.M0(2131746315, null));
            linearLayout.addView(textView, g2i.t(-2, -2, 3, 0, 20, 0, 0));
            aa6 aa6Var = new aa6(this, null);
            frameLayout.a = aa6Var;
            bwe.X(aa6Var, i2, null);
            bwe.G(aa6Var, ave.D6, null);
            aa6Var.setTextSize(1, 15.0f);
            aa6Var.setOnLinkPressListener(new nq8(frameLayout, (byte) 1));
            aa6Var.setGravity(51);
            aa6Var.setLineSpacing(pm.M(2.0f), 1.0f);
            linearLayout.addView(aa6Var, g2i.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            frameLayout.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            frameLayout.addView(scrollView, g2i.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            frameLayout.addView(linearLayout2, g2i.e(-1, -2, 80));
            k61 k61Var = new k61(null, this, true);
            k61Var.e();
            k61Var.setRoundRadius(24);
            k61Var.i(rf6.M0(2131751527, null), false, true);
            linearLayout2.addView(k61Var, g2i.m(1.0f, 0, 48, 0, 8, 0));
            k61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    lre lreVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = rf6.M0(2131743611, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            alertDialog$Builder.j(rf6.M0(2131751525, null), new jre(lreVar, (byte) 0));
                            alertDialog$Builder.g(rf6.M0(2131753710, null), null);
                            bfVar.X = rf6.M0(2131743388, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (lreVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = rf6.M0(2131743391, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M02;
                                alertDialog$Builder2.j(rf6.M0(2131754259, null), new jre(lreVar, (byte) 1));
                                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                bfVar2.X = rf6.a0("TosAgeText", null, 2131743392, rf6.G(lreVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            lreVar.a();
                            return;
                    }
                }
            });
            k61 k61Var2 = new k61(null, this, true);
            k61Var2.setRoundRadius(24);
            k61Var2.i(rf6.M0(2131754712, null), false, true);
            linearLayout2.addView(k61Var2, g2i.m(1.0f, 0, 48, 8, 0, 0));
            k61Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    lre lreVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = rf6.M0(2131743611, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            alertDialog$Builder.j(rf6.M0(2131751525, null), new jre(lreVar, (byte) 0));
                            alertDialog$Builder.g(rf6.M0(2131753710, null), null);
                            bfVar.X = rf6.M0(2131743388, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (lreVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = rf6.M0(2131743391, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M02;
                                alertDialog$Builder2.j(rf6.M0(2131754259, null), new jre(lreVar, (byte) 1));
                                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                bfVar2.X = rf6.a0("TosAgeText", null, 2131743392, rf6.G(lreVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            lreVar.a();
                            return;
                    }
                }
            });
            View view = new View(this);
            bwe.h(ave.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            frameLayout.addView(view, layoutParams);
            zu zuVar = new zu((Object) frameLayout, linearLayout2, layoutParams, view, (byte) 26);
            WeakHashMap weakHashMap = fqf.a;
            xpf.i(frameLayout, zuVar);
            this.E0 = frameLayout;
            frameLayout.setAlpha(0.0f);
            this.B0.addView(this.E0, g2i.c(-1.0f, -1));
            this.E0.setDelegate(new lh3(this, (byte) 17));
        }
        okd okdVar2 = zhf.h(i).d0;
        if (okdVar2 != okdVar && (okdVar2 == null || !okdVar2.id.data.equals(okdVar.id.data))) {
            zhf.h(i).d0 = okdVar;
            zhf.h(i).u(false);
        }
        lre lreVar = this.E0;
        if (lreVar.getVisibility() != 0) {
            lreVar.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(okdVar.text);
        z77.b(spannableStringBuilder, okdVar.entities, false, false, false, false, 0);
        int M = pm.M(10.0f);
        int M2 = pm.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        p21 p21Var = new p21(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(p21Var, i4, i5, 33);
                    }
                }
            }
        }
        lreVar.a.setText(spannableStringBuilder);
        lreVar.c = okdVar;
        lreVar.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(pm.F).setListener(null).start();
    }

    public final fo5 O() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        if (!arrayList.isEmpty()) {
            return (fo5) c50.g(1, arrayList);
        }
        return actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !this.h0.isEmpty() && sharedInstance.groupCall != null) {
            iqb chat = sharedInstance.getChat();
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            if (eVar instanceof hn6) {
                eVar = ((hn6) eVar).j0();
            }
            UndoView undoView = null;
            if (eVar instanceof wu1) {
                wu1 wu1Var = (wu1) eVar;
                if (chat != null && wu1Var.a() == (-chat.id)) {
                    chat = null;
                }
                wu1Var.o6();
                undoView = wu1Var.R3;
            } else if (eVar instanceof jl3) {
                undoView = ((jl3) eVar).D3();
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

    public final dz0 P() {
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
        Q0(i, new c85((byte) 21));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        if (tl6.N1(this.S, false).getInt("currentViewNum", 0) != 0) {
            return new tl6();
        }
        return new pv5();
    }

    public final void Q0(int i, qx4 qx4Var) {
        if (i != zhf.w0 && zhf.q(i)) {
            this.o1 = true;
            ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
            zhf.w0 = i;
            zhf.h(0).u(false);
            B();
            ws7.e().k(ws7.l4, Integer.valueOf(i));
            if (pm.S1()) {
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
            this.s0.b(-3, (hn6) qx4Var.k(null));
            this.s0.W(true, true);
            if (pm.S1()) {
                this.t0.W(true, true);
                this.u0.W(true, true);
            }
            if (!org.telegram.messenger.a.x) {
                ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
            }
            if (zhf.h(i).d0 != null) {
                N0(i, zhf.h(i).d0);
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
            i36 i36Var = null;
            if (connectionState == 2) {
                str = "WaitingForNetwork";
                i = 2131742620;
            } else if (connectionState == 5) {
                str = "Updating";
                i = 2131743223;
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
                i36Var = new i36(this, (byte) 8);
            }
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = i36Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, i36Var);
            }
        }
    }

    public final int S() {
        return this.h0.size();
    }

    public final boolean W(android.content.Intent r130, boolean r131, boolean r132, boolean r133, defpackage.t11 r134, boolean r135, boolean r136) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, t11, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, s8d s8dVar, String str, t11 t11Var) {
        gg7 w1 = gg7.w1(i);
        ?? tLMethod = new TLMethod();
        tLMethod.user_id = w1.u1(s8dVar);
        tLMethod.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc((byte) 0), new g95(this, t11Var, w1, i, s8dVar));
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
        if (PhotoViewer.B0()) {
            PhotoViewer.q0().H2();
        }
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.a0():void");
    }

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (pm.S1() && actionBarLayout == this.t0) {
            this.u0.W(z, z);
            this.s0.W(z, z);
        }
    }

    public final void c0() {
        fo5[] fo5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            fo5 fo5Var = fo5VarArr[i];
            if (fo5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) fo5Var).C();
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
        rn4 rn4Var = ixh.a;
        if (rn4Var != null) {
            if (rn4Var.s) {
                if (z) {
                    rn4Var.c(false);
                }
            }
            return false;
        }
        j58 j58Var = this.C0;
        if (j58Var != null && j58Var.b.getVisibility() == 0) {
            if (z) {
                finish();
                return false;
            }
        } else {
            mz0 mz0Var = this.A0;
            if (mz0Var != null && (z2 = mz0Var.b0)) {
                if (z && z2) {
                    mz0Var.a(false);
                    return false;
                }
            } else {
                bf bfVar = n0a.L;
                if (bfVar != null) {
                    if (z) {
                        bfVar.dismiss();
                        n0a.L = null;
                        return false;
                    }
                } else if (zw2.g0 != null && zw2.e().E) {
                    if (z) {
                        zw2.e().c();
                        return false;
                    }
                } else if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    if (z) {
                        SecretMediaViewer.d().c(true, false);
                        return false;
                    }
                } else if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
                    if (z) {
                        PhotoViewer.q0().A(true, false);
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
        bt3 bt3Var = this.c1;
        if (bt3Var != null) {
            pm.r(bt3Var);
            this.c1 = null;
        }
        if (!this.U) {
            this.U = true;
            r7g r7gVar = this.s1;
            if (r7gVar != null) {
                r7gVar.a();
                this.s1 = null;
            }
            r7g r7gVar2 = this.t1;
            if (r7gVar2 != null) {
                r7gVar2.a();
                this.t1 = null;
            }
            a56 a56Var = this.v1;
            if (a56Var != null && (hashSet = a3i.n) != null) {
                hashSet.remove(a56Var);
            }
        }
    }

    public final void g0(Intent intent, t11 t11Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, t11Var, true, false);
    }

    @Override
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        boolean z;
        if (pm.S1()) {
            boolean z2 = eVar instanceof jl3;
            if (!z2 && !(eVar instanceof hn6)) {
                if ((eVar instanceof wu1) && !((wu1) eVar).f8()) {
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
                                if (zhf.h(i).o()) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if ((eVar instanceof tl6) && i == -1) {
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
                if (z && z2 && !((jl3) eVar).R3()) {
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
            if (n21.a) {
                qe4.b("cancel lockRunnable onPasscodePause");
            }
            pm.r(this.c1);
            this.c1 = null;
        }
        if (oia.q.length() != 0) {
            oia.z = (int) (SystemClock.elapsedRealtime() / 1000);
            bt3 bt3Var = new bt3(this, (byte) 24);
            this.c1 = bt3Var;
            if (oia.v) {
                pm.i3(bt3Var, 1000L);
                if (n21.a) {
                    qe4.b("schedule app lock in 1000");
                }
            } else if (oia.w != 0) {
                if (n21.a) {
                    qe4.b("schedule app lock in " + ((oia.w * 1000) + 1000));
                }
                pm.i3(this.c1, (oia.w * 1000) + 1000);
            }
        } else {
            oia.z = 0;
        }
        oia.z();
    }

    public final void i0() {
        if (this.c1 != null) {
            if (n21.a) {
                qe4.b("cancel lockRunnable onPasscodeResume");
            }
            pm.r(this.c1);
            this.c1 = null;
        }
        if (pm.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (oia.z != 0) {
            oia.z = 0;
            oia.z();
            if (n21.a) {
                qe4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    @Override
    public final boolean j() {
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(true, false);
            return true;
        } else if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
            PhotoViewer.q0().A(true, false);
            return true;
        } else if (!l.F() || !l.u().Z) {
            return false;
        } else {
            l.u().l(true, false);
            return true;
        }
    }

    public final void j0() {
        bf bfVar = this.Y0;
        if (bfVar != null) {
            try {
                bfVar.dismiss();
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
        if (pm.S1()) {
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
    public final boolean l(org.telegram.ui.ActionBar.ActionBarLayout r13, defpackage.co5 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.l(org.telegram.ui.ActionBar.ActionBarLayout, co5):boolean");
    }

    public final void l0(led ledVar) {
        String str;
        tl6 tl6Var = new tl6();
        i36 i36Var = new i36(this, (byte) 3);
        tl6Var.J = (byte) 3;
        tl6Var.a = 12;
        tl6Var.j0 = i36Var;
        if (ledVar != null && (str = ledVar.login_email_pattern) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
            int indexOf = ledVar.login_email_pattern.indexOf(42);
            int lastIndexOf = ledVar.login_email_pattern.lastIndexOf(42);
            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                ?? obj = new Object();
                obj.a |= 256;
                obj.b = indexOf;
                int i = lastIndexOf + 1;
                obj.c = i;
                valueOf.setSpan(new rte(obj, 0), indexOf, i, 0);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = valueOf;
            bfVar.X = rf6.M0(2131751124, null);
            alertDialog$Builder.j(rf6.M0(2131752491, null), new sv3(this, tl6Var, (byte) 16));
            qp8.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        u0(tl6Var);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num == null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            u0(l6f.O0(this, bundle));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        u2e u2eVar = new u2e();
        u2eVar.channel = gg7.w1(this.S).j1(-j);
        u2eVar.id.add(gg7.l1(num.intValue()));
        ConnectionsManager.getInstance(this.S).sendRequest(u2eVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, jxb jxbVar) {
                String str2 = LaunchActivity.I1;
                pm.h3(new c46(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
            }
        });
    }

    public final void n0(int i, long j, jxb jxbVar) {
        wu1 wu1Var = new wu1(dd8.i(j, "user_id"));
        u0(wu1Var);
        pm.i3(new vv5(jxbVar, wu1Var, gg7.w1(i).b2(Long.valueOf(j)), (byte) 7), 300L);
    }

    public final void o0(int i, String str, String str2, t11 t11Var) {
        if (t11Var != null) {
            t11Var.d();
        }
        gg7 w1 = gg7.w1(i);
        ?? tLMethod = new TLMethod();
        tLMethod.token = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new kv0(this, t11Var, w1, i, str2, (byte) 5));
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
            if (pm.S1()) {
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
            if (menu != null && !this.s0.q(menu) && pm.S1() && !this.u0.q(menu)) {
                this.t0.q(menu);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.G0 = true;
            if (pm.S1()) {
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
        xb8 currentPeerView;
        hm2 hm2Var;
        VoIPService sharedInstance;
        boolean z = false;
        if (oia.q.length() != 0 && oia.z != 0) {
            oia.z = 0;
            if (n21.a) {
                qe4.b("reset lastPauseTime onActivityResult");
            }
            zhf.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                rd5 rd5Var = rd5.r5;
                if (rd5Var != null) {
                    rd5Var.C();
                }
                ev9 ev9Var = ev9.T0;
                if (ev9Var != null) {
                    ev9Var.e();
                }
                pm.i3(new i36(this, (byte) 5), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        String str = null;
        if (i >= 22336 && i <= 22399) {
            q85 q85Var = syh.b;
            if (q85Var != null && q85Var.e == this && q85Var.f && q85Var.g == i) {
                if (i2 != -1) {
                    str = "AUTH_CANCELED";
                }
                q85Var.c(str);
            }
        } else if (i == 520) {
            if (i2 == -1 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                VideoCapturerDevice.mediaProjectionPermissionResultData = intent;
                sharedInstance.createCaptureDevice(true);
            }
        } else if (i == 140) {
            ih6 f = ih6.f(this.S);
            if (i2 == -1) {
                z = true;
            }
            Utilities.d.b(new yhf(f, z, (byte) 26));
        } else if (i == 521) {
            af2 af2Var = this.w1;
            if (af2Var != null) {
                if (i2 == -1) {
                    z = true;
                }
                af2Var.a(Boolean.valueOf(z));
                this.w1 = null;
            }
        } else {
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null && (hm2Var = themeEditorView.m) != null) {
                hm2Var.A(i, i2, intent);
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
                                l51 l51Var = currentPeerView.m2;
                                if (l51Var != null) {
                                    l51Var.dismiss();
                                }
                                currentPeerView.U(true);
                            }
                        }
                    } else {
                        currentPeerView.d0();
                        l51 l51Var2 = currentPeerView.m2;
                        if (l51Var2 != null) {
                            l51Var2.s1.E0(i, intent, null);
                        }
                    }
                }
            }
            if (pm.S1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
                ActionBarLayout actionBarLayout3 = this.t0;
                if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
            }
            ws7.e().k(ws7.l5, Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
    }

    @Override
    public final void onBackPressed() {
        if (e0(true)) {
            if (pm.S1()) {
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
        pm.v(this, configuration);
        this.z1.a();
        pm.w3(getWindow());
        super.onConfigurationChanged(configuration);
        gd3 c = gd3.c();
        ArrayList arrayList = (ArrayList) c.c;
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity == null || !pm.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                do4 do4Var = ((vj8) arrayList.get(i2)).e;
                if (do4Var != null) {
                    boolean z = do4Var.d;
                    if (do4Var.k != null && !do4Var.O) {
                        Activity activity = do4Var.c;
                        pm.v(activity, activity.getResources().getConfiguration());
                        ao4.b = null;
                        ao4.c = null;
                        if (z) {
                            do4Var.E = 1.0f;
                            i = do4Var.B;
                            j = do4Var.C;
                        } else {
                            Point point = pm.q;
                            do4Var.E = (Math.min(point.x, point.y) - (do4.n() * 2.0f)) / do4Var.i();
                            i = (int) (do4Var.i() * do4Var.D);
                            sj8 sj8Var = do4Var.b;
                            int X = sj8Var.X();
                            int m0 = sj8Var.m0();
                            if (X > 0 && m0 > 0) {
                                f = m0 / X;
                            } else {
                                f = 0.5625f;
                            }
                            j = (int) (((int) (do4.j(f) * f)) * do4Var.D);
                        }
                        if (do4Var.B != i || do4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = do4Var.g;
                            do4Var.B = i;
                            layoutParams.width = i;
                            do4Var.C = j;
                            layoutParams.height = j;
                            do4Var.v();
                        }
                        ata ataVar = do4Var.H;
                        ataVar.b = do4Var.F;
                        ataVar.c = true;
                        ataVar.m.i = do4.p(f2, do4Var.B);
                        do4Var.H.h();
                        ata ataVar2 = do4Var.I;
                        ataVar2.b = do4Var.G;
                        ataVar2.c = true;
                        ataVar2.m.i = do4.e(f3, do4Var.C);
                        do4Var.I.h();
                    }
                }
            }
        }
        pm.d3();
        a0();
        F();
        pm.h3(new i36(this, (byte) 6));
        px3 px3Var = px3.Q1;
        if (px3Var != null) {
            px3Var.W(configuration);
        }
        uo0 uo0Var = uo0.n1;
        if (uo0Var != null) {
            uo0Var.W(configuration);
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
                qe4.g(e, true);
            }
        }
        if (ave.o == 3) {
            ave.B(false);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int i;
        String valueOf;
        uk4 uk4Var;
        String str;
        String str2;
        String str3;
        ActionBarLayout actionBarLayout;
        Intent intent;
        Uri data;
        K1 = true;
        L1++;
        boolean z = n21.a;
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(StrictMode.getVmPolicy()).detectLeakedClosableObjects().penaltyLog().build());
        N1 = this;
        org.telegram.messenger.a.v();
        pm.v(this, getResources().getConfiguration());
        this.S = zhf.w0;
        this.i1 = new il(this, (byte) 6);
        IntentFilter intentFilter = new IntentFilter("org.telegram.messenger.DEBUG_THEME");
        int i2 = Build.VERSION.SDK_INT;
        il ilVar = this.i1;
        if (i2 >= 33) {
            registerReceiver(ilVar, intentFilter, 2);
        } else {
            registerReceiver(ilVar, intentFilter);
        }
        if (!zhf.h(this.S).o() && (intent = getIntent()) != null && intent.getAction() != null) {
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
            setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, ave.v0(null, ave.m8, false) | (-16777216)));
        } catch (Throwable unused) {
        }
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        getWindow().setFormat(-1);
        k44 k44Var = new k44(getWindow(), new c85((byte) 22));
        this.h1 = k44Var;
        k44Var.a();
        super.onCreate(bundle);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 24) {
            pm.E = isInMultiWindowMode();
        }
        ave.M();
        ave.Q(this);
        if (oia.q.length() != 0 && oia.v) {
            oia.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = pm.a;
        this.s0 = new ActionBarLayout(this, true);
        ju5 ju5Var = new ju5((byte) 3, this, this);
        this.y0 = ju5Var;
        ju5Var.setClipToPadding(false);
        this.y0.setClipChildren(false);
        setContentView(this.y0);
        this.j1 = new oag(this.y0);
        gd3 c = gd3.c();
        s56 s56Var = new s56(this, false);
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity != null && launchActivity != this) {
            ((akb) c.e).c();
        }
        c.f = this;
        c.a = false;
        c.b = false;
        akb akbVar = (akb) c.e;
        akbVar.b = this;
        akbVar.d = s56Var;
        akbVar.n = null;
        akbVar.c = new dkb(this);
        ((ViewGroup) getWindow().getDecorView()).addView(akbVar.c);
        Context context = org.telegram.messenger.a.b;
        final ke8 ke8Var = new ke8(c, (byte) 16);
        if (r6i.a == null) {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            final String packageName = context.getPackageName();
            ?? r14 = new AppOpsManager.OnOpChangedListener() {
                @Override
                public final void onOpChanged(String str4, String str5) {
                    if (packageName.equals(str5)) {
                        pm.h3(ke8Var);
                    }
                }
            };
            r6i.a = r14;
            try {
                appOpsManager.startWatchingMode("android:system_alert_window", packageName, r14);
                if (i3 >= 26) {
                    appOpsManager.startWatchingMode("android:picture_in_picture", packageName, r6i.a);
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        qxe qxeVar = new qxe(this);
        this.q0 = qxeVar;
        qxeVar.setVisibility(8);
        ft3 ft3Var = new ft3(this);
        this.B0 = ft3Var;
        ft3Var.setActionBarLayout(this.s0);
        this.B0.addOnLayoutChangeListener(new Object());
        this.B0.setClipChildren(false);
        this.B0.setClipToPadding(false);
        this.y0.addView(this.B0, g2i.c(-1.0f, -1));
        j51 j51Var = new j51(this, (byte) 4);
        this.r0 = j51Var;
        j51Var.setScaleType(ImageView.ScaleType.CENTER);
        this.y0.addView(this.r0, g2i.c(48.0f, 48));
        this.r0.setVisibility(8);
        ju5 ju5Var2 = this.y0;
        mz0 mz0Var = new mz0(this);
        this.A0 = mz0Var;
        ju5Var2.addView(mz0Var);
        ju5 ju5Var3 = this.y0;
        ?? zl4Var = new zl4(this);
        zl4Var.setVisibility(8);
        this.z0 = zl4Var;
        ju5Var3.addView(zl4Var);
        F0();
        this.B0.setParentActionBarLayout(this.s0);
        this.s0.setDrawerLayoutContainer(this.B0);
        this.s0.setFragmentStack(this.h0);
        this.s0.setFragmentStackChangedListener(new i36(this, (byte) 9));
        this.s0.setDelegate(this);
        ave.n1(true);
        B();
        R0();
        ws7 e2 = ws7.e();
        int i4 = ws7.t4;
        e2.k(i4, this);
        this.g0 = ConnectionsManager.getInstance(this.S).getConnectionState();
        r7g r7gVar = this.t1;
        if (r7gVar != null) {
            r7gVar.a();
            this.t1 = null;
        }
        r7g r7gVar2 = new r7g(ws7.e(), this);
        r7gVar2.b(ws7.O0);
        r7gVar2.b(ws7.G4);
        r7gVar2.b(ws7.H4);
        r7gVar2.b(ws7.w4);
        r7gVar2.b(ws7.C4);
        r7gVar2.b(ws7.A4);
        r7gVar2.b(i4);
        r7gVar2.b(ws7.p0);
        r7gVar2.b(ws7.I4);
        r7gVar2.b(ws7.T4);
        r7gVar2.b(ws7.Y4);
        r7gVar2.b(ws7.w5);
        r7gVar2.b(ws7.t5);
        r7gVar2.b(ws7.V5);
        r7gVar2.b(ws7.W5);
        this.t1 = r7gVar2;
        a56 a56Var = new a56(this, (byte) 1);
        this.v1 = a56Var;
        a3i.a(a56Var);
        if (this.s0.getFragmentStack().isEmpty() && ((actionBarLayout = this.t0) == null || actionBarLayout.getFragmentStack().isEmpty())) {
            if (!zhf.h(this.S).o()) {
                this.s0.b(-1, Q());
            } else {
                this.s0.b(-1, new hn6());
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
                                    wu1 wu1Var = new wu1(bundle2);
                                    long j = bundle.getLong("topic_id");
                                    long j2 = bundle2.getLong("chat_id");
                                    if (j != 0 && j2 != 0) {
                                        iqb O0 = gg7.w1(this.S).O0(Long.valueOf(j2));
                                        if (gd2.c0(O0) && !gd2.a(O0) && !gd2.u0(O0)) {
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("chat_id", j2);
                                            org.telegram.ui.ActionBar.e O02 = l6f.O0(this, bundle3);
                                            if (O02 instanceof l6f) {
                                                this.s0.b(-1, O02);
                                            }
                                        }
                                        xq4.a(wu1Var, vi7.a(-j2, j));
                                    }
                                    if (this.s0.b(-1, wu1Var)) {
                                        wu1Var.u8 = bundle.getString("path");
                                        break;
                                    }
                                }
                                break;
                            case 98629247:
                                if (string.equals("group") && bundle2 != null) {
                                    qg5 qg5Var = new qg5(bundle2);
                                    if (this.s0.b(-1, qg5Var)) {
                                        qg5Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 738950403:
                                if (string.equals("channel") && bundle2 != null) {
                                    ej1 ej1Var = new ej1(bundle2);
                                    if (this.s0.b(-1, ej1Var)) {
                                        ej1Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 1434631203:
                                if (string.equals("settings")) {
                                    bundle2.putLong("user_id", zhf.h(this.S).n);
                                    ProfileActivity profileActivity2 = new ProfileActivity(bundle2, null);
                                    this.s0.b(-1, profileActivity2);
                                    profileActivity2.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case 1523894383:
                                if (string.equals("settings2")) {
                                    this.s0.b(-1, new jfa(null));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e3) {
                    qe4.g(e3, true);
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
            if (n21.a) {
                qe4.b("OS name " + str3 + " " + str6);
            }
            if ((str3.contains("flyme") || str6.contains("flyme")) && Build.VERSION.SDK_INT <= 24) {
                pm.y = true;
                View rootView = getWindow().getDecorView().getRootView();
                ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                l95 l95Var = new l95(rootView, (byte) 2);
                this.k0 = l95Var;
                viewTreeObserver.addOnGlobalLayoutListener(l95Var);
            }
        } catch (Exception e4) {
            qe4.g(e4, true);
        }
        MediaController.x().N0 = this;
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        try {
            boolean z3 = n21.a;
            valueOf = String.valueOf(zhf.h(zhf.w0).n);
            if (zhf.h(zhf.w0).f() != null) {
                String p = iif.p(zhf.h(zhf.w0).f());
                if (!TextUtils.isEmpty(p)) {
                    valueOf = "@" + p;
                }
            }
            if (ConnectionsManager.getInstance(zhf.w0).isTestBackend()) {
                valueOf = valueOf.concat(" [TEST SERVER]");
            }
            uk4Var = (uk4) rk4.c().b(uk4.class);
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        if (uk4Var != null) {
            be1 be1Var = uk4Var.a;
            ((p03) ((f17) be1Var.n).b).a(new kv2(be1Var, valueOf, (byte) 6));
            uk4Var.b("version", "public");
            uk4Var.b("model", Build.MODEL);
            uk4Var.b("manufacturer", Build.MANUFACTURER);
            if (Build.VERSION.SDK_INT >= 31) {
                str = Build.SOC_MODEL;
                uk4Var.b("soc_model", str);
                str2 = Build.SOC_MANUFACTURER;
                uk4Var.b("soc_manufacturer", str2);
            }
            uk4Var.b("device", Build.DEVICE);
            uk4Var.b("product", Build.PRODUCT);
            uk4Var.b("hardware", Build.HARDWARE);
            uk4Var.b("user", Build.USER);
            uk4Var.a();
            axh.b(true);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 28 && ((ActivityManager) getSystemService("activity")).isBackgroundRestricted() && System.currentTimeMillis() - f9i.a.getLong("last_checked", 0L) >= 86400000 && f9i.a.getInt("dismissed_count", 0) < 3) {
                Pattern pattern = sk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                alertDialog$Builder.a.V = rf6.M0(2131754236, null);
                if (v5i.a()) {
                    if (i5 >= 31) {
                        i = 2131754234;
                    } else {
                        i = 2131754233;
                    }
                } else {
                    i = 2131754235;
                }
                alertDialog$Builder.a.X = pm.X2(rf6.M0(i, null));
                int i6 = ave.F5;
                alertDialog$Builder.l(2131624136, 72, ave.v0(null, i6, false), null);
                alertDialog$Builder.m(i6, null);
                alertDialog$Builder.j(rf6.M0(2131746832, null), new jf(this, (byte) 0));
                alertDialog$Builder.g(rf6.M0(2131751695, null), null);
                alertDialog$Builder.a.setOnDismissListener(new j5((byte) 2));
                alertDialog$Builder.a.show();
                f9i.a.edit().putLong("last_checked", System.currentTimeMillis()).apply();
            }
            if (i5 >= 31) {
                getWindow().getDecorView().addOnAttachStateChangeListener(new n56(this));
            }
            c41.a(this.y0, new k00((byte) 8));
            getWindow().getDecorView().setSystemUiVisibility(1792);
            Window window = getWindow();
            try {
                pm.T(window);
                if (i5 >= 28) {
                    window.setNavigationBarDividerColor(0);
                }
            } catch (Throwable th2) {
                qe4.g(th2, true);
            }
            BackupAgent.a();
            mi9.e0(false);
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 34) {
                if (this.m1 == null) {
                    this.m1 = new o56(this);
                }
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.m1);
            } else if (i7 >= 33) {
                if (this.n1 == null) {
                    this.n1 = new p56(this);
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
        yt4 yt4Var;
        ArrayList arrayList;
        ju5 ju5Var;
        q85 q85Var = syh.b;
        if (q85Var != null && q85Var.e == this) {
            q85Var.c("AUTH_CANCELED");
            syh.b.e();
        }
        gd3 c = gd3.c();
        ArrayList arrayList2 = (ArrayList) c.c;
        if (((LaunchActivity) c.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((vj8) arrayList2.get(size)).b();
            }
            ((akb) c.e).c();
            c.f = null;
            ((ArrayList) c.d).clear();
        }
        int i = 0;
        K1 = false;
        L1--;
        il ilVar = this.i1;
        if (ilVar != null) {
            unregisterReceiver(ilVar);
            this.i1 = null;
        }
        if (L1 == 0) {
            if (PhotoViewer.t9 != null) {
                PhotoViewer.t9.K();
            }
            if (PhotoViewer.B0()) {
                PhotoViewer.q0().K();
            }
            if (SecretMediaViewer.e()) {
                SecretMediaViewer d = SecretMediaViewer.d();
                Runnable runnable = d.r1;
                if (runnable != null) {
                    runnable.run();
                    d.r1 = null;
                }
                s56 s56Var = d.n1;
                if (s56Var != null) {
                    s56Var.a();
                    d.n1 = null;
                }
                ws7.f(d.a).n(d, ws7.v);
                ws7.f(d.a).n(d, ws7.n0);
                ws7.f(d.a).n(d, ws7.k0);
                d.s = false;
                d.P = null;
                vq5 vq5Var = d.k0;
                if (vq5Var != null) {
                    vq5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (ju5Var = d.d) != null) {
                    try {
                        if (ju5Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (l.F()) {
                l.u().q();
            }
            if (zw2.g0 != null) {
                zw2 e2 = zw2.e();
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
                        qe4.g(e3, true);
                    }
                    zw2.g0 = null;
                    ws7.e().k(ws7.m1, 8);
                }
            }
            rd5 rd5Var = rd5.r5;
            if (rd5Var != null) {
                rd5Var.C();
            }
            ev9 ev9Var = ev9.T0;
            if (ev9Var != null) {
                ev9Var.e();
            }
            int i2 = ave.a;
            px3 px3Var = px3.Q1;
            if (px3Var != null) {
                px3Var.z0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            rn4 rn4Var = ixh.a;
            if (rn4Var != null) {
                rn4Var.e.edit().putFloat("x", (float) rn4Var.c.m.i).putFloat("y", (float) rn4Var.d.m.i).commit();
            }
            ixh.a = null;
            SparseArray sparseArray = en.r;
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
                qe4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            qe4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        c41.h(this.y0);
        VideoAds.dropCache();
        K();
        super.onDestroy();
        f0();
        k44 k44Var = this.h1;
        if (k44Var != null) {
            k44Var.g();
        }
        if (i3 >= 24 && (yt4Var = this.l1) != null) {
            yt4Var.b();
        }
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !oia.A) {
            if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (l.F() && l.u().Z) {
                return super.onKeyUp(i, keyEvent);
            }
            if (pm.S1()) {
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
            if (pm.S1()) {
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
        pm.E = z;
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
        do4 do4Var;
        wj8 wj8Var;
        super.onPause();
        M1 = false;
        q9g.q(true);
        gd3 c = gd3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.b = false;
            akb akbVar = (akb) c.e;
            LaunchActivity launchActivity = akbVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && akbVar.f == null && akbVar.e != null && pm.J1(launchActivity)) {
                akbVar.i(akbVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                vj8 vj8Var = (vj8) arrayList.get(i);
                if (vj8Var.c == 1 && (do4Var = vj8Var.e) != null && !do4Var.h && (wj8Var = do4Var.m) != null && do4Var.o != null && wj8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = do4Var.m.getBitmap();
                        if (bitmap != null) {
                            do4Var.o.setImageBitmap(bitmap);
                            do4Var.o.setVisibility(0);
                            do4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        qe4.g(th, true);
                    }
                }
            }
        }
        ws7.e().k(ws7.l1, 4096);
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new lx0(this.S, (byte) 5));
        h0();
        this.s0.M();
        if (pm.S1()) {
            ActionBarLayout actionBarLayout = this.u0;
            if (actionBarLayout != null) {
                actionBarLayout.M();
            }
            ActionBarLayout actionBarLayout2 = this.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.M();
            }
        }
        j58 j58Var = this.C0;
        if (j58Var != null) {
            j58Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((g58) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
            PhotoViewer q0 = PhotoViewer.q0();
            if (q0.n2 != null) {
                q0.A(false, false);
            } else {
                bof bofVar = q0.J2;
                if (bofVar != null && q0.c3) {
                    bofVar.r0(pm.J1(q0.H));
                }
            }
        }
        neb nebVar = neb.K2;
        if (nebVar != null) {
            nebVar.u(false);
            eeb eebVar = nebVar.g1;
            if (eebVar != null) {
                eebVar.f.u();
            }
            deb debVar = nebVar.b1;
            if (debVar != null) {
                debVar.x(0, true);
            }
        }
        duf.a(this);
        mtf mtfVar = mtf.p1;
        if (mtfVar != null) {
            boolean isInteractive = ((PowerManager) mtfVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(mtfVar.b);
            if (!canDrawOverlays && !r6i.a(mtfVar.b)) {
                z = false;
            } else {
                z = true;
            }
            if (mtfVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = mtf.p1.x0.getMeasuredHeight();
                mtf mtfVar2 = mtf.p1;
                duf.f(mtfVar2.b, mtfVar2.a, mtfVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = mtf.p1.u0;
                if (windowInsets != null) {
                    duf.Z = windowInsets.getSystemWindowInsetTop();
                    mtf.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (mtfVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (duf.d() != null) {
                duf.d().e();
            }
        } else if (duf.d() != null) {
            duf.d().e();
        }
        HashMap hashMap = rsa.n;
        if (hashMap != null) {
            for (rsa rsaVar : hashMap.values()) {
                qsa qsaVar = rsaVar.f;
                if (qsaVar != null) {
                    qsaVar.b = true;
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
        ((akb) gd3.c().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((akb) gd3.c().e).f(pictureInPictureUiState);
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z2 = false;
        if (i == 240) {
            int i2 = this.q1;
            if (i2 >= 0) {
                hoa n = hoa.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z2 = true;
                }
                Utilities.d.b(new xw7(n, z2, (byte) 12));
                this.q1 = -1;
            }
        } else if (!v(i, strArr, iArr)) {
        } else {
            org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
            if (this.s0.getFragmentStack().size() != 0) {
                this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            if (pm.S1()) {
                if (this.u0.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
                if (this.t0.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
            }
            mtf.h(iArr, i);
            neb nebVar = neb.K2;
            if (nebVar != null) {
                j63 j63Var = nebVar.a;
                Activity activity = nebVar.b;
                if (iArr != null && iArr.length == 1 && iArr[0] == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i == 111) {
                    nebVar.w2 = !z;
                    if (z && nebVar.j0 == 0) {
                        nebVar.E0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            nebVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new xcb(nebVar, (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z) {
                        MediaController.M();
                        nebVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j63Var, activity);
                        int i3 = ave.F5;
                        alertDialog$Builder.l(2131624139, 72, ave.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.X = pm.X2(rf6.M0(2131746831, null));
                        alertDialog$Builder.j(rf6.M0(2131746832, null), new ddb(nebVar, (byte) 1));
                        alertDialog$Builder.g(rf6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, j63Var, activity);
                        int i4 = ave.F5;
                        alertDialog$Builder2.l(2131624137, 72, ave.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.X = pm.X2(rf6.M0(2131746841, null));
                        alertDialog$Builder2.j(rf6.M0(2131746832, null), new ddb(nebVar, (byte) 3));
                        alertDialog$Builder2.g(rf6.M0(2131751695, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, j63Var, activity);
                        int i5 = ave.F5;
                        alertDialog$Builder3.l(2131624139, 72, ave.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.X = pm.X2(rf6.M0(2131746845, null));
                        alertDialog$Builder3.j(rf6.M0(2131746832, null), new ddb(nebVar, (byte) 6));
                        alertDialog$Builder3.g(rf6.M0(2131751695, null), null);
                        alertDialog$Builder3.a.show();
                    } else {
                        w03 w03Var = nebVar.C2;
                        if (w03Var != null) {
                            w03Var.run();
                        }
                    }
                    nebVar.C2 = null;
                }
            }
            ws7.e().k(ws7.m5, Integer.valueOf(i), strArr, iArr);
            if (this.e1.get(i, -1) >= 0) {
                int i6 = this.e1.get(i, -1);
                this.e1.delete(i);
                ws7.e().k(ws7.x5, Integer.valueOf(i6));
            }
            ws7.e().k(ws7.y5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        af9 af9Var;
        int i;
        boolean z;
        LaunchActivity launchActivity;
        super.onResume();
        q9g.q(false);
        M1 = true;
        gd3 c = gd3.c();
        ArrayList arrayList = (ArrayList) c.c;
        ArrayList arrayList2 = (ArrayList) c.d;
        if (this == ((LaunchActivity) c.f)) {
            c.b = true;
            akb akbVar = (akb) c.e;
            if (akbVar.f != null && (launchActivity = akbVar.b) != null && !pm.J1(launchActivity)) {
                akbVar.d();
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                vj8 vj8Var = (vj8) arrayList.get(i2);
                do4 do4Var = vj8Var.e;
                if (do4Var != null && vj8Var.c == 1 && do4Var.i && !do4Var.O) {
                    if (!do4Var.d && do4Var.b.x() && Settings.canDrawOverlays(do4Var.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != do4Var.h) {
                        do4Var.m();
                        do4Var.a();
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
        if (ave.o == 3) {
            ave.B(false);
        }
        ih6[] ih6VarArr = ih6.S;
        int i4 = 0;
        while (true) {
            if (i4 >= 4) {
                break;
            }
            if (zhf.h(i4).o() && !ih6.f(i4).M.isEmpty()) {
                ih6.q();
                break;
            }
            i4++;
        }
        I(true);
        ws7.e().k(ws7.m1, 4096);
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.y1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        gg7.w1(this.S).m5(null);
        J0();
        Utilities.d.b(new hp3((byte) 19));
        D(0);
        cx4 cx4Var = cx4.n;
        if (cx4Var != null) {
            wz0 wz0Var = cx4Var.l;
            if (cx4Var.e) {
                pm.r(cx4Var.k);
                if (!cx4Var.i && wz0Var.a < 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                wz0Var.a = -1L;
                cx4Var.i = false;
                cx4Var.d(i, 0);
            }
        }
        i0();
        j58 j58Var = this.C0;
        if (j58Var != null && j58Var.b.getVisibility() == 0) {
            this.s0.m();
            if (pm.S1()) {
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
                ((g58) obj2).l();
            }
        } else {
            this.s0.N();
            if (pm.S1()) {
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
        if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
            PhotoViewer q0 = PhotoViewer.q0();
            gi8 gi8Var = q0.i0;
            if (gi8Var != null) {
                gi8Var.invalidate();
                pm.i3(new uh7(q0, 0, (byte) 9), 100L);
            }
            bof bofVar = q0.J2;
            if (bofVar != null) {
                bofVar.o0(bofVar.S() + 1);
                if (q0.c3) {
                    q0.J2.r0(true);
                }
            }
            oh8 oh8Var = q0.P1;
            if (oh8Var != null && (af9Var = oh8Var.A0.d) != null) {
                af9Var.postRunnable(af9Var.x);
            }
        }
        neb nebVar = neb.K2;
        if (nebVar != null) {
            nebVar.P();
        }
        G();
        if (zhf.h(zhf.w0).d0 != null) {
            int i6 = zhf.w0;
            N0(i6, zhf.h(i6).d0);
        } else {
            ljd ljdVar = oia.f1;
            if (ljdVar != null && ljdVar.can_not_skip) {
                int i7 = zhf.w0;
                if (this.F0 == null) {
                    ?? frameLayout = new FrameLayout(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = ave.X5;
                    frameLayout.x = new GradientDrawable(orientation, new int[]{ave.v0(null, i8, false), 0});
                    frameLayout.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ave.v0(null, i8, false), 0});
                    bwe.h(i8, null, frameLayout);
                    int i9 = (int) (pm.m / pm.p);
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, pm.M(176.0f) + pm.m));
                    ?? imageView = new ImageView(this);
                    imageView.f(2131624187, 108, 108, null);
                    imageView.d();
                    imageView.getAnimatedDrawable().G(1);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setPadding(0, 0, 0, pm.M(14.0f));
                    frameLayout2.addView((View) imageView, g2i.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    imageView.setOnClickListener(new mm0(frameLayout));
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    frameLayout.f = scrollView;
                    pm.z3(scrollView, ave.v0(null, ave.m8, false));
                    scrollView.setPadding(0, pm.M(16.0f), 0, pm.M(16.0f));
                    scrollView.setClipToPadding(false);
                    frameLayout.addView(scrollView, g2i.d(-1, -1.0f, 51, 27.0f, i9 + 178, 27.0f, 130.0f));
                    scrollView.addView(frameLayout3);
                    TextView textView = new TextView(this);
                    int i10 = ave.A6;
                    bwe.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(pm.o());
                    textView.setText(rf6.M0(2131743229, null));
                    frameLayout3.addView(textView, g2i.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    frameLayout.a = textView2;
                    bwe.X(textView2, i10, null);
                    bwe.G(textView2, ave.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new lm((byte) 0));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(pm.M(2.0f), 1.0f);
                    frameLayout3.addView(textView2, g2i.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    ke keVar = new ke(this, (byte) 3);
                    frameLayout.d = keVar;
                    keVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    keVar.setBackgroundDrawable(sue.f(ave.xi, 4.0f));
                    keVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    frameLayout.addView(keVar, g2i.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    keVar.setOnClickListener(new mm0(frameLayout, this));
                    TextView textView3 = new TextView(this);
                    frameLayout.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(pm.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    keVar.addView(textView3, g2i.e(-2, -2, 17));
                    ke keVar2 = new ke((byte) 4, this, (Object) frameLayout);
                    frameLayout.c = keVar2;
                    keVar2.setWillNotDraw(false);
                    keVar2.setAlpha(0.0f);
                    keVar2.setScaleX(0.1f);
                    keVar2.setScaleY(0.1f);
                    keVar2.setVisibility(4);
                    f79 f79Var = new f79(keVar2);
                    frameLayout.e = f79Var;
                    f79Var.d(null, true, false);
                    f79Var.o = -1;
                    keVar.addView(keVar2, g2i.e(36, 36, 17));
                    this.F0 = frameLayout;
                    this.B0.addView((View) frameLayout, g2i.c(-1.0f, -1));
                }
                nm0 nm0Var = this.F0;
                nm0Var.w = 0;
                nm0Var.n = ljdVar;
                nm0Var.s = i7;
                TLRPC.Document document = ljdVar.document;
                if (document instanceof TLRPC.TL_document) {
                    nm0Var.r = le4.t(null, document);
                }
                if (nm0Var.getVisibility() != 0) {
                    nm0Var.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ljdVar.text);
                z77.b(spannableStringBuilder, ljdVar.entities, false, false, false, false, 0);
                nm0Var.a.setText(spannableStringBuilder);
                boolean z2 = ljdVar.document instanceof TLRPC.TL_document;
                TextView textView4 = nm0Var.b;
                if (z2) {
                    textView4.setText(rf6.M0(2131743235, null).concat(String.format(Locale.US, " (%1$s)", pm.j0(ljdVar.document.size, false, false))));
                } else {
                    textView4.setText(rf6.M0(2131743235, null));
                }
                ws7.f(nm0Var.s).b(nm0Var, ws7.a2);
                ws7.f(nm0Var.s).b(nm0Var, ws7.b2);
                ws7.f(nm0Var.s).b(nm0Var, ws7.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        duf.a(this);
        mtf mtfVar = mtf.p1;
        if (mtfVar != null) {
            if (duf.d() != null) {
                duf.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                mtfVar.y();
            } else if (VoIPService.getSharedState() == null) {
                mtfVar.x0.b();
            }
            mtfVar.M0 = ((KeyguardManager) mtfVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (duf.d() != null) {
                duf.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (duf.d() != null) {
            duf.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = rsa.n;
        if (hashMap != null) {
            for (rsa rsaVar : hashMap.values()) {
                qsa qsaVar = rsaVar.f;
                if (qsaVar != null) {
                    qsaVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ku kuVar = P1;
        if (kuVar != null) {
            kuVar.run();
            P1 = null;
        }
        gg7 w1 = gg7.w1(this.S);
        if (!w1.A3.contains("SETUP_LOGIN_EMAIL") && !w1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            return;
        }
        Utilities.d.b(new je7(gg7.w1(this.S), (byte) 5));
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
        do4 do4Var;
        super.onStop();
        q85 q85Var = syh.b;
        if (q85Var != null && q85Var.e == this && Build.VERSION.SDK_INT < 30) {
            q85 q85Var2 = syh.b;
            if (!q85Var2.f) {
                q85Var2.c("AUTH_CANCELED");
                syh.b.e();
            }
        }
        this.x1 = false;
        gd3 c = gd3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.a = false;
            ((akb) c.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                vj8 vj8Var = (vj8) arrayList.get(i);
                byte b = vj8Var.c;
                sj8 sj8Var = vj8Var.a;
                if (b == 1 && (do4Var = vj8Var.e) != null && !do4Var.h && sj8Var.w0()) {
                    sj8Var.e();
                    vj8Var.e();
                }
            }
        }
        if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
            PhotoViewer.q0().h1();
        }
        j4h.z(this);
        org.telegram.messenger.a.y = true;
        we5.k(this);
        rd5 rd5Var = rd5.r5;
        if (rd5Var != null) {
            rd5Var.i1();
        }
        ev9 ev9Var = ev9.T0;
        if (ev9Var != null) {
            ev9Var.L0 = true;
            ev9Var.v();
        }
    }

    @Override
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override
    public final void onUserLeaveHint() {
        ((akb) gd3.c().e).g();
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
                ((org.telegram.ui.ActionBar.e) vp1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            m6 m6Var = actionBarLayout.K;
            if (m6Var != null) {
                m6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, t11 t11Var) {
        if (t11Var != null) {
            t11Var.d();
        }
        gg7 w1 = gg7.w1(i);
        w1.e2().A(str, null, new b56((byte) 0, i, this, w1, t11Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        ArrayList arrayList;
        b9b a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i < jArr2.length) {
                s8d b2 = gg7.w1(this.S).b2(Long.valueOf(jArr2[i]));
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
            t8b S1 = gg7.w1(this.S).S1();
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
                    s8d b22 = gg7.w1(this.S).b2(Long.valueOf(jArr2[i2]));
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
                    i4 = emg.f(i4, 1, jArr2[i4], arrayList4);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = emg.f(i4, 1, jArr2[i4], arrayList3);
                }
            }
            if (!arrayList4.isEmpty() && z) {
                gg7 w1 = gg7.w1(this.S);
                int[] iArr = {arrayList4.size()};
                vv5 vv5Var = new vv5(this, iArr, jArr2, (byte) 10);
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    long longValue = ((Long) arrayList4.get(i5)).longValue();
                    ?? tLMethod = new TLMethod();
                    h4c n1 = w1.n1(longValue);
                    tLMethod.peer = n1;
                    if (n1 instanceof p4c) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod, new ec7(w1, longValue, vv5Var, (byte) 3));
                    }
                }
                return;
            }
            long e = zhf.h(this.S).e();
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                long n = nth.n(((qnc) arrayList2.get(i6)).peer);
                if (n != e && !arrayList3.contains(Long.valueOf(n)) && S1.K(n)) {
                    arrayList3.add(Long.valueOf(n));
                }
            }
            if (!arrayList3.isEmpty()) {
                if (R instanceof jl3) {
                    try {
                        a = b9b.a(((jl3) R).I0.h);
                    } catch (Exception unused) {
                    }
                    b9b b9bVar = a;
                    R.getOrCreateStoryViewer().z();
                    R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, b9bVar, false);
                }
                a = null;
                b9b b9bVar2 = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, b9bVar2, false);
            }
        }
    }

    public final void r0(int i, long j, boolean z) {
        e0d e0dVar;
        l8b l8bVar;
        l8b z2;
        z77 f;
        z77 f2;
        e0d e0dVar2;
        t8b S1 = gg7.w1(this.S).S1();
        qnc x = S1.x(j);
        b9b b9bVar = null;
        if (x != null) {
            int i2 = 0;
            while (true) {
                if (i2 < x.stories.size()) {
                    if (x.stories.get(i2).id == i) {
                        e0dVar2 = x.stories.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    e0dVar2 = null;
                    break;
                }
            }
            if (e0dVar2 != null) {
                e0dVar2.dialogId = j;
                org.telegram.ui.ActionBar.e R = R();
                if (R != null) {
                    if (R instanceof jl3) {
                        try {
                            b9bVar = b9b.a(((jl3) R).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    b9b b9bVar2 = b9bVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(e0dVar2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().z1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, e0dVar2, arrayList, 0, null, x, b9bVar2, false);
                    return;
                }
                return;
            }
            e0dVar = e0dVar2;
        } else {
            e0dVar = null;
        }
        if (e0dVar == null) {
            l8b z3 = S1.z(0, -1, j, true);
            if (z3 != null && (f2 = z3.f(i)) != null) {
                e0dVar = f2.l;
            } else {
                z3 = null;
            }
            if (e0dVar == null && (z2 = S1.z(1, -1, j, true)) != null && (f = z2.f(i)) != null) {
                e0dVar = f.l;
                l8bVar = z2;
            } else {
                l8bVar = z3;
            }
            if (e0dVar != null && l8bVar != null) {
                e0dVar.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof jl3) {
                    try {
                        b9bVar = b9b.a(((jl3) R2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                b9b b9bVar3 = b9bVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(e0dVar.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().z1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, e0dVar, arrayList2, 0, l8bVar, null, b9bVar3, false);
                return;
            }
        }
        lme lmeVar = new lme();
        lmeVar.peer = gg7.w1(this.S).n1(j);
        lmeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(lmeVar, new z46(this, i, j, z));
    }

    public final void s0(c1d c1dVar, mbd mbdVar, zue zueVar) {
        int i = zueVar.j0;
        boolean z = false;
        yue d = zueVar.d(c1dVar, this.S, 0);
        zueVar.d0 = zueVar.c0;
        zueVar.u(d.a);
        d.s = mbdVar;
        if (i != zueVar.j0) {
            z = true;
        }
        u0(new kxe(zueVar, z, 0, false, false));
    }

    @Override
    public final void setRequestedOrientation(int i) {
        pm.g = -10;
        pm.h = -10;
        pm.i = null;
        super.setRequestedOrientation(i);
    }

    @Override
    public final boolean t(defpackage.jl3 r49, java.util.ArrayList r50, final java.lang.CharSequence r51, boolean r52, boolean r53, int r54, final int r55, defpackage.l6f r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t(jl3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, l6f):boolean");
    }

    public final void t0(final int r16, int r17, final defpackage.iqb r18, final int r19, defpackage.fyb r20, final java.lang.Runnable r21, final java.lang.String r22, final java.lang.Integer r23, final byte[] r24, final int r25, final java.util.ArrayList r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t0(int, int, iqb, int, fyb, java.lang.Runnable, java.lang.String, java.lang.Integer, byte[], int, java.util.ArrayList, int):void");
    }

    public final void u0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) O()).S(eVar);
    }

    public final boolean v0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) O()).U(eVar, z, z2);
    }

    @Override
    public final boolean w(defpackage.jl3 r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.w(jl3):boolean");
    }

    public final void w0(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i < arrayList.size()) {
                if (arrayList.get(i) instanceof cy0) {
                    cy0 cy0Var = (cy0) arrayList.get(i);
                    if (cy0Var.isShowing() && cy0Var.M == j) {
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
                a44 v = this.s0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                a56 a56Var = new a56(this, (byte) 0);
                s8d b2 = gg7.w1(this.S).b2(Long.valueOf(j));
                if (b2 != null) {
                    a56Var.a(b2);
                    return;
                } else {
                    wi7.c0(this.S).a.b(new bf2(this, j, a56Var, (byte) 29));
                    return;
                }
            }
        }
    }

    public final void x0(Long l, b36 b36Var, t11 t11Var, hc2 hc2Var) {
        e17 I0 = gg7.w1(this.S).I0();
        if (t11Var != null) {
            t11Var.d();
        }
        I0.j(l.longValue(), new o95(this, t11Var, b36Var, I0, l, hc2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final mbd mbdVar, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final t11 t11Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final s8d s8dVar, final b36 b36Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.bot_id = gg7.w1(i).u1(s8dVar);
        tLObject.short_name = str26;
        tLMethod.app = tLObject;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, jxb jxbVar) {
                String str30 = LaunchActivity.I1;
                final t11 t11Var2 = t11Var;
                if (t11Var2 != null) {
                    t11Var2.b();
                }
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i7 = i;
                final boolean z13 = z3;
                final boolean z14 = z7;
                final boolean z15 = z8;
                final boolean z16 = z9;
                if (jxbVar != null) {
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
                    final mbd mbdVar2 = mbdVar;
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
                    pm.h3(new Runnable() {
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
                            mbd mbdVar3 = mbdVar2;
                            String str76 = str48;
                            String str77 = str49;
                            String str78 = str50;
                            String str79 = str51;
                            boolean z25 = z18;
                            String str80 = str52;
                            boolean z26 = i12;
                            launchActivity2.C0(i13, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, z24, num5, l5, l6, num6, str71, hashMap3, str72, str73, str74, str75, mbdVar3, str76, str77, str78, str79, z25, str80, z26 ? 1 : 0, i8, str53, str54, str55, null, null, t11Var2, z13, i9, false, i10, i11, null, null, z20, str56, z14, z15, z16, z21, z22, str57, null, z23, null);
                        }
                    });
                    return;
                }
                final ild ildVar = (ild) tLObject2;
                final b36 b36Var2 = b36Var;
                final s8d s8dVar2 = s8dVar;
                final String str58 = str27;
                final boolean z24 = z6;
                final boolean z25 = z5;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        e eVar;
                        String str59 = LaunchActivity.I1;
                        b36Var2.run();
                        AtomicBoolean atomicBoolean = new AtomicBoolean();
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        zv5 zv5Var = null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            eVar = (e) c50.g(1, arrayList);
                        } else {
                            eVar = null;
                        }
                        int i13 = i7;
                        s8d s8dVar3 = s8dVar2;
                        ild ildVar2 = ildVar;
                        String str60 = str58;
                        boolean z26 = z14;
                        boolean z27 = z15;
                        boolean z28 = z16;
                        boolean z29 = z13;
                        o46 o46Var = new o46(launchActivity2, eVar, i13, s8dVar3, ildVar2, atomicBoolean, str60, z26, z27, z28, z29);
                        if (z24) {
                            o46Var.run();
                        } else if (ildVar2.inactive && z25) {
                            ol3 ol3Var = new ol3(o46Var, (byte) 22);
                            t11 t11Var3 = t11Var2;
                            if (t11Var3 != null) {
                                zv5Var = new zv5(t11Var3, (byte) 4);
                            }
                            qqf.c(launchActivity2, ol3Var, zv5Var);
                        } else if (!ildVar2.request_write_access && !z29) {
                            o46Var.run();
                        } else {
                            sk.n(eVar, atomicBoolean, s8dVar3, o46Var);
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
        ofArgb.addUpdateListener(new y46(this, (byte) 1));
        this.F1.addListener(new so(this, i, (byte) 5));
        this.F1.setInterpolator(t43.h);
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
