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
public class LaunchActivity extends ti0 implements fr5, uv7, tm3 {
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
    public uu3 B0;
    public ze B1;
    public c88 C0;
    public boolean C1;
    public long D1;
    public nfe E0;
    public int[] E1;
    public tm0 F0;
    public ValueAnimator F1;
    public onb G1;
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
    public w1d U0;
    public String V;
    public zie V0;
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
    public uca b1;
    public String c0;
    public qu3 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public h64 h1;
    public gl i1;
    public ezf j1;
    public dc5 k0;
    public boolean k1;
    public ArrayList l0;
    public nw4 l1;
    public ArrayList m0;
    public w86 m1;
    public String n0;
    public x86 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public Dialog p1;
    public vle q0;
    public u51 r0;
    public boolean r1;
    public ActionBarLayout s0;
    public fha s1;
    public ActionBarLayout t0;
    public fha t1;
    public ActionBarLayout u0;
    public y86 v0;
    public h86 v1;
    public FrameLayout w0;
    public mg2 w1;
    public pa1 x0;
    public boolean x1;
    public sx5 y0;
    public ViewGroup y1;
    public u86 z0;
    public final a38 z1;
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
    public final s86 g1 = new Object();
    public int q1 = -1;
    public boolean u1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.z1 = new a38(this);
        this.H1 = 0;
    }

    public static void D0(j5 j5Var, zm3 zm3Var, CharSequence charSequence, long j, xa7 xa7Var, long j2, boolean z, int i, int i2) {
        boolean z2;
        ana anaVar;
        ana anaVar2;
        int i3 = j5Var.a;
        if (zm3Var != null && (anaVar2 = zm3Var.L2) != null && !anaVar2.n) {
            z2 = false;
        } else {
            z2 = true;
        }
        j2d j2dVar = null;
        if (z2 && zm3Var != null && (anaVar = zm3Var.L2) != null) {
            j2dVar = anaVar.getLoadedWebPage();
        }
        j2d j2dVar2 = j2dVar;
        if (!TextUtils.isEmpty(charSequence)) {
            if (j2dVar2 == null && z2) {
                vfa.Z(j5Var, charSequence, j, j2, z, i, i2);
                return;
            }
            CharSequence G = vfa.G(charSequence);
            if (G != null && G.length() != 0) {
                CharSequence[] charSequenceArr = {G};
                vfa.B(i3).q0(tfa.c(charSequenceArr[0].toString(), j, xa7Var, xa7Var, j2dVar2, z2, sy6.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
            }
        }
    }

    public static void E(int i) {
        LaunchActivity launchActivity = Q1;
        if (launchActivity != null) {
            launchActivity.D(i);
        }
    }

    public static void H0(LaunchActivity launchActivity, int i, ppb ppbVar, String str, boolean z) {
        String I12;
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            long j = ppbVar.bot_id;
            zwf b = zwf.b(i, j, j, ppbVar.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() != null && launchActivity.P().m(b) != null) {
                return;
            }
            qzc b2 = gj7.w1(i).b2(Long.valueOf(ppbVar.bot_id));
            if (b2 == null) {
                I12 = null;
            } else {
                I12 = gj7.w1(i).I1(b2.restriction_reason);
            }
            if (!TextUtils.isEmpty(I12)) {
                gj7.w1(i);
                gj7.m5(I12, R);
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
        x54 x54Var;
        ArrayList<zh0> arrayList;
        org.telegram.ui.ActionBar.e T = T();
        if (T != null) {
            if (T.getParentLayout() instanceof ActionBarLayout) {
                x54Var = ((ActionBarLayout) T.getParentLayout()).v();
            } else {
                x54Var = null;
            }
            if (x54Var != null && (arrayList = x54Var.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    x54Var.sheetsStack.get(size).a(true);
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
            return ((ActionBarLayout) ((jr5) h50.g(1, N1.T))).r();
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
            return ((jr5) h50.g(1, N1.T)).getLastFragment();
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
            return ((jr5) h50.g(1, N1.T)).getSafeLastFragment();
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
            return ki6.M0(i, str);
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
                        tg4.g(e, true);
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
        onb onbVar;
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && (decorView = launchActivity.getWindow().getDecorView()) != null) {
            if (Build.VERSION.SDK_INT >= 33 && ((onbVar = launchActivity.G1) == null || ((View) onbVar.a) != decorView)) {
                launchActivity.G1 = new onb(decorView);
            }
            onb onbVar2 = launchActivity.G1;
            if (onbVar2 != null) {
                View view = (View) onbVar2.a;
                ArrayList arrayList = onbVar2.b;
                if (arrayList.size() < 7) {
                    float max = (Math.max(Math.max(srh.a(0.0f, 0.0f, f, f2), srh.a(view.getWidth(), 0.0f, f, f2)), Math.max(srh.a(0.0f, view.getHeight(), f, f2), srh.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (nm.p * 1200.0f);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                    nnb nnbVar = new nnb(f, f2, f3);
                    ofFloat.addUpdateListener(new bdb(onbVar2, nnbVar, (byte) 1));
                    ofFloat.addListener(new e98(onbVar2, nnbVar, (byte) 22));
                    ofFloat.setInterpolator(h63.g);
                    ofFloat.setDuration(max * 1000.0f);
                    arrayList.add(nnbVar);
                    onbVar2.i();
                    ofFloat.start();
                }
            }
        }
    }

    public static z86 d0() {
        LaunchActivity launchActivity = N1;
        if (launchActivity != null) {
            return new z86(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        lj0 lj0Var;
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = y21.a;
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
        eg7 eg7Var = new eg7(this, z3, lj0Var, (byte) 28);
        ((ApplicationLoaderImpl) aVar).getClass();
        oj0.e().a(eg7Var, z);
    }

    public final int A0(final int i, final j66 j66Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final tub tubVar, final Runnable runnable, final String str, final int i2, final int i3) {
        int longValue;
        if (tubVar == null) {
            return 0;
        }
        final ?? tLMethod = new TLMethod();
        tLMethod.peer = gj7.o1(tubVar);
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
                final tub tubVar2 = tubVar;
                final Long l2 = l;
                final Integer num4 = num2;
                final Integer num5 = num;
                final Runnable runnable2 = runnable;
                final String str3 = str;
                final Integer num6 = num3;
                final byte[] bArr2 = bArr;
                final int i5 = i2;
                final int i6 = i3;
                final byd bydVar = tLMethod;
                final j66 j66Var2 = j66Var;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.j76.run():void");
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.S == b6f.w0 && this.s1 != null) {
            return;
        }
        fha fhaVar = this.s1;
        if (fhaVar != null) {
            fhaVar.a();
            this.s1 = null;
        }
        int i = b6f.w0;
        this.S = i;
        fha fhaVar2 = new fha(yv7.f(i), this);
        fhaVar2.b(yv7.t3);
        fhaVar2.b(yv7.J2);
        fhaVar2.b(yv7.l0);
        fhaVar2.b(yv7.f5);
        fhaVar2.b(yv7.V1);
        fhaVar2.b(yv7.O0);
        fhaVar2.b(yv7.h3);
        fhaVar2.b(yv7.i3);
        fhaVar2.b(yv7.j3);
        fhaVar2.b(yv7.T0);
        fhaVar2.b(yv7.e1);
        fhaVar2.b(yv7.P);
        fhaVar2.b(yv7.P0);
        fhaVar2.b(yv7.a2);
        fhaVar2.b(yv7.b2);
        fhaVar2.b(yv7.x1);
        fhaVar2.b(yv7.x2);
        fhaVar2.b(yv7.z1);
        fhaVar2.b(yv7.r5);
        fhaVar2.b(yv7.o5);
        fhaVar2.b(yv7.A5);
        fhaVar2.b(yv7.Z5);
        this.s1 = fhaVar2;
    }

    public final void B0(android.net.Uri r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.B0(android.net.Uri):void");
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            nw4 nw4Var = this.l1;
            if (nw4Var == null && fna.n) {
                nw4Var = nw4.a(this, this.y0);
                this.l1 = nw4Var;
            }
            if (nw4Var != null && !fna.n) {
                nw4Var.b();
                this.l1 = null;
            }
        }
    }

    public final void C0(final int r66, final java.lang.String r67, final java.lang.String r68, final java.lang.String r69, final java.lang.String r70, final java.lang.String r71, final java.lang.String r72, final java.lang.String r73, final java.lang.String r74, final java.lang.String r75, final java.lang.String r76, final java.lang.String r77, final java.lang.String r78, final boolean r79, final java.lang.Integer r80, final java.lang.Long r81, final java.lang.Long r82, final java.lang.Integer r83, final java.lang.String r84, final java.util.HashMap r85, final java.lang.String r86, final java.lang.String r87, final java.lang.String r88, final java.lang.String r89, final defpackage.w1d r90, final java.lang.String r91, final java.lang.String r92, final java.lang.String r93, final java.lang.String r94, final boolean r95, final java.lang.String r96, final int r97, final int r98, final java.lang.String r99, final java.lang.String r100, final java.lang.String r101, final java.lang.String r102, final java.lang.String r103, final defpackage.d21 r104, final boolean r105, final int r106, final boolean r107, final int r108, final int r109, final java.lang.String r110, final java.lang.String r111, final boolean r112, final java.lang.String r113, final boolean r114, final boolean r115, final boolean r116, final boolean r117, final boolean r118, final java.lang.String r119, final java.lang.Integer r120, final boolean r121, final byte[] r122) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.C0(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.String, java.util.HashMap, java.lang.String, java.lang.String, java.lang.String, java.lang.String, w1d, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, d21, boolean, int, boolean, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.String, java.lang.Integer, boolean, byte[]):void");
    }

    public final void D(int i) {
        Q1 = this;
        Set set = v80.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - fna.F) >= 86400) {
            fna.F = currentTimeMillis;
            Utilities.f.b(new xe(currentTimeMillis, og4.k(4), (byte) 6));
        }
        if (y21.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - fna.G) >= 3600) {
                fna.G = currentTimeMillis2;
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
                    c88 c88Var = this.C0;
                    if (c88Var == null || c88Var.b.getVisibility() != 0) {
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
                pa1 pa1Var = this.x0;
                if (!this.u0.getFragmentStack().isEmpty()) {
                    i2 = 8;
                }
                pa1Var.setVisibility(i2);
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
                c88 c88Var2 = this.C0;
                if (c88Var2 == null || c88Var2.b.getVisibility() != 0) {
                    this.s0.W(true, true);
                }
            }
            this.u0.getView().setVisibility(8);
            pa1 pa1Var2 = this.x0;
            if (!this.s0.getFragmentStack().isEmpty()) {
                i2 = 8;
            }
            pa1Var2.setVisibility(i2);
        }
    }

    public final void F0() {
        ViewGroup view;
        int i;
        int indexOfChild = this.B0.indexOfChild(this.v0);
        uu3 uu3Var = this.B0;
        if (indexOfChild != -1) {
            view = this.v0;
        } else {
            view = this.s0.getView();
        }
        int indexOfChild2 = uu3Var.indexOfChild(view);
        if (indexOfChild2 != -1) {
            this.B0.removeViewAt(indexOfChild2);
        }
        if (nm.S1()) {
            getWindow().setSoftInputMode(16);
            y86 y86Var = new y86(this, this);
            this.v0 = y86Var;
            uu3 uu3Var2 = this.B0;
            if (indexOfChild2 != -1) {
                uu3Var2.addView(y86Var, indexOfChild2, nqh.c(-1.0f, -1));
            } else {
                uu3Var2.addView(y86Var, nqh.c(-1.0f, -1));
            }
            pa1 pa1Var = new pa1(this, null);
            this.x0 = pa1Var;
            pa1Var.setOccupyStatusBar(false);
            this.x0.O(aje.q0());
            this.v0.addView(this.x0, nqh.w(-1, -1));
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
            uu3 uu3Var3 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild2 != -1) {
                uu3Var3.addView(actionBarLayout3.getView(), indexOfChild2, new ViewGroup.LayoutParams(-1, -1));
            } else {
                uu3Var3.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        dlh.a(this, fna.t1, false);
    }

    public final void G() {
        boolean z;
        org.telegram.ui.ActionBar.e dq6Var;
        ActionBarLayout actionBarLayout;
        if (this.s0 != null && !this.o1 && b6f.h(this.S).o()) {
            boolean z2 = eta.n(this.S).a;
            List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
            if (!fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof ysa)) {
                z = true;
            } else {
                z = false;
            }
            if (!z && nm.S1() && (actionBarLayout = this.t0) != null) {
                List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
                if (fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof ysa)) {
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
                    dq6Var = new org.telegram.ui.ActionBar.e(null);
                } else {
                    dq6Var = new dq6();
                }
                actionBarLayout2.b(-3, dq6Var);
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
            tg4.g(e, true);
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
                z4 = ro2.h(aje.v0(null, aje.m8, true)) > 0.699999988079071d;
            }
            nm.p3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            if (eVar != null && z) {
                v0 = eVar.getNavigationBarColor();
            } else {
                v0 = aje.v0(null, aje.U6, true);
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
                x54 v = this.s0.v();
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
        ne2 ne2Var;
        long j;
        boolean z2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z3 = false;
        if (sharedInstance != null && (ne2Var = sharedInstance.groupCall) != null) {
            boolean z4 = this.p0;
            p5c groupCallPeer = sharedInstance.getGroupCallPeer();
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
                j = b6f.h(this.S).n;
            }
            d1c d1cVar = (d1c) ne2Var.d.f(j);
            if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && d1cVar.raise_hand_rating != 0) {
                z3 = true;
            }
            this.p0 = z3;
            if (!z && z4 && !z3 && !z2 && mg5.r5 == null) {
                O0(38);
                return;
            }
            return;
        }
        this.p0 = false;
    }

    public final void I0(tx4 tx4Var) {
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
        if (u41.a(eVar)) {
            tx4Var.a(u41.b0(eVar)).j();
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
        hi6 hi6Var;
        if (b6f.h(this.S).o()) {
            try {
                if (!this.K0 && !org.telegram.messenger.a.x) {
                    String string = gj7.g1().getString("language_showed2", "");
                    final String str3 = gj7.w1(this.S).y3;
                    if (string.equals(str3)) {
                        if (y21.a) {
                            tg4.b("alert already showed for ".concat(string));
                            return;
                        }
                        return;
                    }
                    final hi6[] hi6VarArr = new hi6[2];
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
                        if (i < ki6.D0().J.size()) {
                            try {
                                hi6 hi6Var2 = (hi6) ki6.D0().J.get(i);
                                b = b2;
                                z2 = true;
                                z2 = true;
                                try {
                                    if (hi6Var2.c.equals("en")) {
                                        hi6VarArr[b] = hi6Var2;
                                    }
                                    if (hi6Var2.c.replace("_", "-").equals(str3) || hi6Var2.c.equals(str) || hi6Var2.c.equals(str2)) {
                                        hi6VarArr[1] = hi6Var2;
                                    }
                                    if (hi6VarArr[b] != null && hi6VarArr[1] != null) {
                                        break;
                                    }
                                    i++;
                                    b2 = b;
                                } catch (Exception e) {
                                    e = e;
                                    z = z2;
                                    tg4.g(e, z);
                                    return;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z2 = true;
                                z = z2;
                                tg4.g(e, z);
                                return;
                            }
                        } else {
                            b = b2;
                            z2 = true;
                            break;
                        }
                    }
                    hi6 hi6Var3 = hi6VarArr[b];
                    if (hi6Var3 != null && (hi6Var = hi6VarArr[z2 ? 1 : 0]) != null && hi6Var3 != hi6Var) {
                        if (y21.a) {
                            tg4.b("show lang alert for " + hi6VarArr[b].b() + " and " + hi6VarArr[z2 ? 1 : 0].b());
                        }
                        this.L0 = null;
                        this.M0 = null;
                        boolean z3 = z2 ? 1 : 0;
                        this.K0 = z3;
                        kvd kvdVar = new kvd();
                        kvdVar.lang_pack = "android";
                        kvdVar.lang_code = hi6VarArr[z3 ? 1 : 0].c();
                        kvdVar.keys.add("English");
                        kvdVar.keys.add("ChooseYourLanguage");
                        kvdVar.keys.add("ChooseYourLanguageOther");
                        kvdVar.keys.add("ChangeLanguageLater");
                        final byte b3 = b;
                        ConnectionsManager.getInstance(this.S).sendRequest(kvdVar, new RequestDelegate(this) {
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
                                                pac pacVar = (pac) vector.objects.get(i2);
                                                hashMap.put(pacVar.key, pacVar.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity = this.b;
                                        final hi6[] hi6VarArr2 = hi6VarArr;
                                        final String str5 = str3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str6 = str5;
                                                hi6[] hi6VarArr3 = hi6VarArr2;
                                                HashMap hashMap2 = hashMap;
                                                LaunchActivity launchActivity2 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str7 = LaunchActivity.I1;
                                                        launchActivity2.M0 = hashMap2;
                                                        if (launchActivity2.L0 != null) {
                                                            launchActivity2.K0(hi6VarArr3[1], hi6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity2.L0 = hashMap2;
                                                        if (launchActivity2.M0 != null) {
                                                            launchActivity2.K0(hi6VarArr3[1], hi6VarArr3[0], str6);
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
                                                pac pacVar2 = (pac) vector2.objects.get(i2);
                                                hashMap2.put(pacVar2.key, pacVar2.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity2 = this.b;
                                        final hi6[] hi6VarArr3 = hi6VarArr;
                                        final String str7 = str3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                hi6[] hi6VarArr32 = hi6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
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
                        kvd kvdVar2 = new kvd();
                        kvdVar2.lang_pack = "android";
                        kvdVar2.lang_code = hi6VarArr[b3].c();
                        kvdVar2.keys.add("English");
                        kvdVar2.keys.add("ChooseYourLanguage");
                        kvdVar2.keys.add("ChooseYourLanguageOther");
                        kvdVar2.keys.add("ChangeLanguageLater");
                        ConnectionsManager.getInstance(this.S).sendRequest(kvdVar2, new RequestDelegate(this) {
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
                                                pac pacVar = (pac) vector.objects.get(i2);
                                                hashMap.put(pacVar.key, pacVar.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity = this.b;
                                        final hi6[] hi6VarArr2 = hi6VarArr;
                                        final String str5 = str3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str5;
                                                hi6[] hi6VarArr32 = hi6VarArr2;
                                                HashMap hashMap22 = hashMap;
                                                LaunchActivity launchActivity22 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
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
                                                pac pacVar2 = (pac) vector2.objects.get(i2);
                                                hashMap2.put(pacVar2.key, pacVar2.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity2 = this.b;
                                        final hi6[] hi6VarArr3 = hi6VarArr;
                                        final String str7 = str3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                hi6[] hi6VarArr32 = hi6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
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

    public final void K0(defpackage.hi6 r18, defpackage.hi6 r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.K0(hi6, hi6, java.lang.String):void");
    }

    public final void L0(boolean z, boolean z2, int i, int i2, ed3 ed3Var) {
        if (this.B0 != null && !isFinishing()) {
            if (this.C0 == null) {
                this.C0 = new c88(this);
            }
            fna.v = true;
            int i3 = 0;
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                PhotoViewer.s0().A(false, true);
            } else if (l.F() && l.u().Z) {
                l.u().l(false, true);
            }
            xjb.w();
            xa7 xa7Var = MediaController.x().y0;
            if (xa7Var != null && xa7Var.t4()) {
                MediaController.x().l(true, true, false, false);
            }
            this.C0.show();
            b88 b88Var = this.C0.b;
            ArrayList arrayList = this.D0;
            arrayList.isEmpty();
            b88Var.m(z2, i, i2, new j66(this, ed3Var, (byte) 5));
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                a88 a88Var = (a88) arrayList.get(i4);
                if (z) {
                    arrayList.size();
                }
                a88Var.m(z2, i, i2, null);
            }
            fna.A = true;
            gf gfVar = new gf(this, (byte) 4);
            this.C0.b.setDelegate(gfVar);
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((a88) obj).setDelegate(gfVar);
            }
            try {
                xx7.n(b6f.w0).Y();
            } catch (Exception e) {
                tg4.g(e, true);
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
        if ((dialog == null || !dialog.isShowing()) && !fna.A) {
            int i = this.S;
            eta n = eta.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T != null && T.getParentActivity() != null && !(T instanceof ysa)) {
                qzc f = b6f.h(i).f();
                if (f != null && !TextUtils.isEmpty(f.phone)) {
                    str = emb.l(new StringBuilder("+"), f.phone, sf8.g());
                } else {
                    str = "";
                }
                if (n.p() && !this.r1) {
                    this.r1 = true;
                    this.p1 = ysa.k0(T);
                    return;
                }
                int B = n.B();
                if (B == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder.a.V = ki6.M0(2131744865, null);
                    alertDialog$Builder.a.X = nm.X2(ki6.a0(null, null, 2131744866, str));
                    alertDialog$Builder.j(ki6.M0(2131744867, null), new d86(this, i, (byte) 1));
                    alertDialog$Builder.g(ki6.M0(2131744872, null), null);
                    showDialog = T.showDialog(alertDialog$Builder.a);
                    this.p1 = showDialog;
                } else if (B == 1) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder2.a.V = ki6.M0(2131744856, null);
                    alertDialog$Builder2.a.X = ki6.M0(2131744857, null);
                    alertDialog$Builder2.j(ki6.M0(2131744852, null), new h6(T, (byte) 4));
                    alertDialog$Builder2.g(ki6.M0(2131744872, null), null);
                    showDialog = T.showDialog(alertDialog$Builder2.a);
                    this.p1 = showDialog;
                } else {
                    return;
                }
                if (showDialog != null) {
                    n.M = false;
                    n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                    Utilities.d.b(new zsa(n, (byte) 12));
                }
            }
        }
    }

    public final void N0(int i, o9d o9dVar) {
        if (this.E0 == null) {
            final ?? frameLayout = new FrameLayout(this);
            cke.h(aje.X5, null, frameLayout);
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(2131231654);
            linearLayout.addView(imageView, nqh.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = aje.A6;
            rh4.w(textView, i2, null, 1, 17.0f);
            textView.setText(ki6.M0(2131746348, null));
            linearLayout.addView(textView, nqh.t(-2, -2, 3, 0, 20, 0, 0));
            kd6 kd6Var = new kd6(this, null);
            frameLayout.a = kd6Var;
            cke.X(kd6Var, i2, null);
            cke.G(kd6Var, aje.D6, null);
            kd6Var.setTextSize(1, 15.0f);
            kd6Var.setOnLinkPressListener(new tt8(frameLayout, (byte) 1));
            kd6Var.setGravity(51);
            kd6Var.setLineSpacing(nm.M(2.0f), 1.0f);
            linearLayout.addView(kd6Var, nqh.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            frameLayout.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            frameLayout.addView(scrollView, nqh.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            frameLayout.addView(linearLayout2, nqh.e(-1, -2, 80));
            v61 v61Var = new v61(null, this, true);
            v61Var.e();
            v61Var.setRoundRadius(24);
            v61Var.i(ki6.M0(2131751527, null), false, true);
            linearLayout2.addView(v61Var, nqh.m(1.0f, 0, 48, 0, 8, 0));
            v61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    nfe nfeVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = ki6.M0(2131743647, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            alertDialog$Builder.j(ki6.M0(2131751525, null), new lfe(nfeVar, (byte) 0));
                            alertDialog$Builder.g(ki6.M0(2131753710, null), null);
                            zeVar.X = ki6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (nfeVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = ki6.M0(2131743427, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                alertDialog$Builder2.j(ki6.M0(2131754259, null), new lfe(nfeVar, (byte) 1));
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                zeVar2.X = ki6.a0("TosAgeText", null, 2131743428, ki6.G(nfeVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            nfeVar.a();
                            return;
                    }
                }
            });
            v61 v61Var2 = new v61(null, this, true);
            v61Var2.setRoundRadius(24);
            v61Var2.i(ki6.M0(2131754712, null), false, true);
            linearLayout2.addView(v61Var2, nqh.m(1.0f, 0, 48, 8, 0, 0));
            v61Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    nfe nfeVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = ki6.M0(2131743647, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            alertDialog$Builder.j(ki6.M0(2131751525, null), new lfe(nfeVar, (byte) 0));
                            alertDialog$Builder.g(ki6.M0(2131753710, null), null);
                            zeVar.X = ki6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (nfeVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = ki6.M0(2131743427, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                alertDialog$Builder2.j(ki6.M0(2131754259, null), new lfe(nfeVar, (byte) 1));
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                zeVar2.X = ki6.a0("TosAgeText", null, 2131743428, ki6.G(nfeVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            nfeVar.a();
                            return;
                    }
                }
            });
            View view = new View(this);
            cke.h(aje.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            frameLayout.addView(view, layoutParams);
            yu yuVar = new yu((Object) frameLayout, linearLayout2, layoutParams, view, (byte) 26);
            WeakHashMap weakHashMap = fef.a;
            xdf.i(frameLayout, yuVar);
            this.E0 = frameLayout;
            frameLayout.setAlpha(0.0f);
            this.B0.addView(this.E0, nqh.c(-1.0f, -1));
            this.E0.setDelegate(new ae3(this, (byte) 17));
        }
        o9d o9dVar2 = b6f.h(i).d0;
        if (o9dVar2 != o9dVar && (o9dVar2 == null || !o9dVar2.id.data.equals(o9dVar.id.data))) {
            b6f.h(i).d0 = o9dVar;
            b6f.h(i).u(false);
        }
        nfe nfeVar = this.E0;
        if (nfeVar.getVisibility() != 0) {
            nfeVar.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o9dVar.text);
        xa7.b(spannableStringBuilder, o9dVar.entities, false, false, false, false, 0);
        int M = nm.M(10.0f);
        int M2 = nm.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        a31 a31Var = new a31(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(a31Var, i4, i5, 33);
                    }
                }
            }
        }
        nfeVar.a.setText(spannableStringBuilder);
        nfeVar.c = o9dVar;
        nfeVar.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(nm.F).setListener(null).start();
    }

    public final jr5 O() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        if (!arrayList.isEmpty()) {
            return (jr5) h50.g(1, arrayList);
        }
        return actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !this.h0.isEmpty() && sharedInstance.groupCall != null) {
            tub chat = sharedInstance.getChat();
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            if (eVar instanceof dq6) {
                eVar = ((dq6) eVar).k0();
            }
            UndoView undoView = null;
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                if (chat != null && yv1Var.a() == (-chat.id)) {
                    chat = null;
                }
                yv1Var.o6();
                undoView = yv1Var.R3;
            } else if (eVar instanceof zm3) {
                undoView = ((zm3) eVar).D3();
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
        Q0(i, new ua5((byte) 22));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        if (po6.N1(this.S, false).getInt("currentViewNum", 0) != 0) {
            return new po6();
        }
        return new az5();
    }

    public final void Q0(int i, f05 f05Var) {
        if (i != b6f.w0 && b6f.q(i)) {
            this.o1 = true;
            ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
            b6f.w0 = i;
            b6f.h(0).u(false);
            B();
            yv7.e().k(yv7.l4, Integer.valueOf(i));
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
            this.s0.b(-3, (dq6) f05Var.k(null));
            this.s0.W(true, true);
            if (nm.S1()) {
                this.t0.W(true, true);
                this.u0.W(true, true);
            }
            if (!org.telegram.messenger.a.x) {
                ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
            }
            if (b6f.h(i).d0 != null) {
                N0(i, b6f.h(i).d0);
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
            q66 q66Var = null;
            if (connectionState == 2) {
                str = "WaitingForNetwork";
                i = 2131742657;
            } else if (connectionState == 5) {
                str = "Updating";
                i = 2131743259;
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
                q66Var = new q66(this, (byte) 8);
            }
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = q66Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, q66Var);
            }
        }
    }

    public final int S() {
        return this.h0.size();
    }

    public final boolean W(android.content.Intent r130, boolean r131, boolean r132, boolean r133, defpackage.d21 r134, boolean r135, boolean r136) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, d21, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, qzc qzcVar, String str, d21 d21Var) {
        gj7 w1 = gj7.w1(i);
        ?? tLMethod = new TLMethod();
        tLMethod.user_id = w1.u1(qzcVar);
        tLMethod.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new yb5(this, d21Var, w1, i, qzcVar));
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
        jr5[] jr5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            jr5 jr5Var = jr5VarArr[i];
            if (jr5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) jr5Var).C();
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
        cq4 cq4Var = dlh.a;
        if (cq4Var != null) {
            if (cq4Var.s) {
                if (z) {
                    cq4Var.c(false);
                }
            }
            return false;
        }
        c88 c88Var = this.C0;
        if (c88Var != null && c88Var.b.getVisibility() == 0) {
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
                ze zeVar = r4a.L;
                if (zeVar != null) {
                    if (z) {
                        zeVar.dismiss();
                        r4a.L = null;
                        return false;
                    }
                } else if (my2.g0 != null && my2.e().E) {
                    if (z) {
                        my2.e().c();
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
        qu3 qu3Var = this.c1;
        if (qu3Var != null) {
            nm.r(qu3Var);
            this.c1 = null;
        }
        if (!this.U) {
            this.U = true;
            fha fhaVar = this.s1;
            if (fhaVar != null) {
                fhaVar.a();
                this.s1 = null;
            }
            fha fhaVar2 = this.t1;
            if (fhaVar2 != null) {
                fhaVar2.a();
                this.t1 = null;
            }
            h86 h86Var = this.v1;
            if (h86Var != null && (hashSet = crh.n) != null) {
                hashSet.remove(h86Var);
            }
        }
    }

    public final void g0(Intent intent, d21 d21Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, d21Var, true, false);
    }

    @Override
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        boolean z;
        if (nm.S1()) {
            boolean z2 = eVar instanceof zm3;
            if (!z2 && !(eVar instanceof dq6)) {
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
                                if (b6f.h(i).o()) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if ((eVar instanceof po6) && i == -1) {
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
                if (z && z2 && !((zm3) eVar).R3()) {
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
            if (y21.a) {
                tg4.b("cancel lockRunnable onPasscodePause");
            }
            nm.r(this.c1);
            this.c1 = null;
        }
        if (fna.q.length() != 0) {
            fna.z = (int) (SystemClock.elapsedRealtime() / 1000);
            qu3 qu3Var = new qu3(this, (byte) 24);
            this.c1 = qu3Var;
            if (fna.v) {
                nm.i3(qu3Var, 1000L);
                if (y21.a) {
                    tg4.b("schedule app lock in 1000");
                }
            } else if (fna.w != 0) {
                if (y21.a) {
                    tg4.b("schedule app lock in " + ((fna.w * 1000) + 1000));
                }
                nm.i3(this.c1, (fna.w * 1000) + 1000);
            }
        } else {
            fna.z = 0;
        }
        fna.z();
    }

    public final void i0() {
        if (this.c1 != null) {
            if (y21.a) {
                tg4.b("cancel lockRunnable onPasscodeResume");
            }
            nm.r(this.c1);
            this.c1 = null;
        }
        if (nm.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (fna.z != 0) {
            fna.z = 0;
            fna.z();
            if (y21.a) {
                tg4.b("reset lastPauseTime onPasscodeResume");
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
    public final boolean l(org.telegram.ui.ActionBar.ActionBarLayout r13, defpackage.gr5 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.l(org.telegram.ui.ActionBar.ActionBarLayout, gr5):boolean");
    }

    public final void l0(p3d p3dVar) {
        String str;
        po6 po6Var = new po6();
        q66 q66Var = new q66(this, (byte) 3);
        po6Var.J = (byte) 3;
        po6Var.a = 12;
        po6Var.j0 = q66Var;
        if (p3dVar != null && (str = p3dVar.login_email_pattern) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
            int indexOf = p3dVar.login_email_pattern.indexOf(42);
            int lastIndexOf = p3dVar.login_email_pattern.lastIndexOf(42);
            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                ?? obj = new Object();
                obj.a |= 256;
                obj.b = indexOf;
                int i = lastIndexOf + 1;
                obj.c = i;
                valueOf.setSpan(new the(obj, 0), indexOf, i, 0);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = valueOf;
            zeVar.X = ki6.M0(2131751124, null);
            alertDialog$Builder.j(ki6.M0(2131752491, null), new ix3(this, po6Var, (byte) 16));
            vs8.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        u0(po6Var);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num == null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            u0(uue.O0(this, bundle));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        xqd xqdVar = new xqd();
        xqdVar.channel = gj7.w1(this.S).j1(-j);
        xqdVar.id.add(gj7.l1(num.intValue()));
        ConnectionsManager.getInstance(this.S).sendRequest(xqdVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.I1;
                nm.h3(new k76(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
            }
        });
    }

    public final void n0(int i, long j, TLRPC.TL_error tL_error) {
        yv1 yv1Var = new yv1(ss6.k(j, "user_id"));
        u0(yv1Var);
        nm.i3(new oz5((Object) tL_error, (Object) yv1Var, gj7.w1(i).b2(Long.valueOf(j)), (byte) 8), 300L);
    }

    public final void o0(int i, String str, String str2, d21 d21Var) {
        if (d21Var != null) {
            d21Var.d();
        }
        gj7 w1 = gj7.w1(i);
        ?? tLMethod = new TLMethod();
        tLMethod.token = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vv0(this, d21Var, w1, i, str2, (byte) 5));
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
            tg4.g(e, true);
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
        bf8 currentPeerView;
        un2 un2Var;
        VoIPService sharedInstance;
        boolean z = false;
        if (fna.q.length() != 0 && fna.z != 0) {
            fna.z = 0;
            if (y21.a) {
                tg4.b("reset lastPauseTime onActivityResult");
            }
            b6f.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                mg5 mg5Var = mg5.r5;
                if (mg5Var != null) {
                    mg5Var.C();
                }
                kz9 kz9Var = kz9.T0;
                if (kz9Var != null) {
                    kz9Var.e();
                }
                nm.i3(new q66(this, (byte) 5), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        String str = null;
        if (i >= 22336 && i <= 22399) {
            ib5 ib5Var = zmh.b;
            if (ib5Var != null && ib5Var.e == this && ib5Var.f && ib5Var.g == i) {
                if (i2 != -1) {
                    str = "AUTH_CANCELED";
                }
                ib5Var.c(str);
            }
        } else if (i == 520) {
            if (i2 == -1 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                VideoCapturerDevice.mediaProjectionPermissionResultData = intent;
                sharedInstance.createCaptureDevice(true);
            }
        } else if (i == 140) {
            ek6 f = ek6.f(this.S);
            if (i2 == -1) {
                z = true;
            }
            Utilities.d.b(new a6f(f, z, (byte) 25));
        } else if (i == 521) {
            mg2 mg2Var = this.w1;
            if (mg2Var != null) {
                if (i2 == -1) {
                    z = true;
                }
                mg2Var.a(Boolean.valueOf(z));
                this.w1 = null;
            }
        } else {
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null && (un2Var = themeEditorView.m) != null) {
                un2Var.x(i, i2, intent);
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
                                w51 w51Var = currentPeerView.m2;
                                if (w51Var != null) {
                                    w51Var.dismiss();
                                }
                                currentPeerView.U(true);
                            }
                        }
                    } else {
                        currentPeerView.d0();
                        w51 w51Var2 = currentPeerView.m2;
                        if (w51Var2 != null) {
                            w51Var2.s1.F0(i, intent, null);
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
            yv7.e().k(yv7.l5, Integer.valueOf(i), Integer.valueOf(i2), intent);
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
        we3 b = we3.b();
        ArrayList arrayList = (ArrayList) b.c;
        LaunchActivity launchActivity = (LaunchActivity) b.f;
        if (launchActivity == null || !nm.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                oq4 oq4Var = ((xm8) arrayList.get(i2)).e;
                if (oq4Var != null) {
                    boolean z = oq4Var.d;
                    if (oq4Var.k != null && !oq4Var.O) {
                        Activity activity = oq4Var.c;
                        nm.v(activity, activity.getResources().getConfiguration());
                        lq4.b = null;
                        lq4.c = null;
                        if (z) {
                            oq4Var.E = 1.0f;
                            i = oq4Var.B;
                            j = oq4Var.C;
                        } else {
                            Point point = nm.q;
                            oq4Var.E = (Math.min(point.x, point.y) - (oq4.n() * 2.0f)) / oq4Var.i();
                            i = (int) (oq4Var.i() * oq4Var.D);
                            um8 um8Var = oq4Var.b;
                            int L = um8Var.L();
                            int Z = um8Var.Z();
                            if (L > 0 && Z > 0) {
                                f = Z / L;
                            } else {
                                f = 0.5625f;
                            }
                            j = (int) (((int) (oq4.j(f) * f)) * oq4Var.D);
                        }
                        if (oq4Var.B != i || oq4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = oq4Var.g;
                            oq4Var.B = i;
                            layoutParams.width = i;
                            oq4Var.C = j;
                            layoutParams.height = j;
                            oq4Var.v();
                        }
                        xxa xxaVar = oq4Var.H;
                        xxaVar.b = oq4Var.F;
                        xxaVar.c = true;
                        xxaVar.m.i = oq4.p(f2, oq4Var.B);
                        oq4Var.H.h();
                        xxa xxaVar2 = oq4Var.I;
                        xxaVar2.b = oq4Var.G;
                        xxaVar2.c = true;
                        xxaVar2.m.i = oq4.e(f3, oq4Var.C);
                        oq4Var.I.h();
                    }
                }
            }
        }
        nm.d3();
        a0();
        F();
        nm.h3(new q66(this, (byte) 6));
        gz3 gz3Var = gz3.Q1;
        if (gz3Var != null) {
            gz3Var.W(configuration);
        }
        bp0 bp0Var = bp0.n1;
        if (bp0Var != null) {
            bp0Var.W(configuration);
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
                tg4.g(e, true);
            }
        }
        if (aje.o == 3) {
            aje.B(false);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int i;
        String valueOf;
        gn4 gn4Var;
        String str;
        String str2;
        String str3;
        ActionBarLayout actionBarLayout;
        Intent intent;
        Uri data;
        K1 = true;
        L1++;
        boolean z = y21.a;
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(StrictMode.getVmPolicy()).detectLeakedClosableObjects().penaltyLog().build());
        N1 = this;
        org.telegram.messenger.a.v();
        nm.v(this, getResources().getConfiguration());
        this.S = b6f.w0;
        this.i1 = new gl(this, (byte) 6);
        IntentFilter intentFilter = new IntentFilter("org.telegram.messenger.DEBUG_THEME");
        int i2 = Build.VERSION.SDK_INT;
        gl glVar = this.i1;
        if (i2 >= 33) {
            registerReceiver(glVar, intentFilter, 2);
        } else {
            registerReceiver(glVar, intentFilter);
        }
        if (!b6f.h(this.S).o() && (intent = getIntent()) != null && intent.getAction() != null) {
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
            setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, aje.v0(null, aje.m8, false) | (-16777216)));
        } catch (Throwable unused) {
        }
        getWindow().setBackgroundDrawable(new z9((byte) 0));
        getWindow().setFormat(-1);
        h64 h64Var = new h64(getWindow(), new ua5((byte) 23));
        this.h1 = h64Var;
        h64Var.a();
        super.onCreate(bundle);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 24) {
            nm.E = isInMultiWindowMode();
        }
        aje.M();
        aje.Q(this);
        if (fna.q.length() != 0 && fna.v) {
            fna.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = nm.a;
        this.s0 = new ActionBarLayout(this, true);
        sx5 sx5Var = new sx5((byte) 3, this, this);
        this.y0 = sx5Var;
        sx5Var.setClipToPadding(false);
        this.y0.setClipChildren(false);
        setContentView(this.y0);
        this.j1 = new ezf(this.y0);
        we3 b = we3.b();
        z86 z86Var = new z86(this, false);
        LaunchActivity launchActivity = (LaunchActivity) b.f;
        if (launchActivity != null && launchActivity != this) {
            ((epb) b.e).c();
        }
        b.f = this;
        b.a = false;
        b.b = false;
        epb epbVar = (epb) b.e;
        epbVar.b = this;
        epbVar.d = z86Var;
        epbVar.n = null;
        epbVar.c = new hpb(this);
        ((ViewGroup) getWindow().getDecorView()).addView(epbVar.c);
        Context context = org.telegram.messenger.a.b;
        final hh8 hh8Var = new hh8(b, (byte) 17);
        if (ruh.a == null) {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            final String packageName = context.getPackageName();
            ?? r14 = new AppOpsManager.OnOpChangedListener() {
                @Override
                public final void onOpChanged(String str4, String str5) {
                    if (packageName.equals(str5)) {
                        nm.h3(hh8Var);
                    }
                }
            };
            ruh.a = r14;
            try {
                appOpsManager.startWatchingMode("android:system_alert_window", packageName, r14);
                if (i3 >= 26) {
                    appOpsManager.startWatchingMode("android:picture_in_picture", packageName, ruh.a);
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        vle vleVar = new vle(this);
        this.q0 = vleVar;
        vleVar.setVisibility(8);
        uu3 uu3Var = new uu3(this);
        this.B0 = uu3Var;
        uu3Var.setActionBarLayout(this.s0);
        this.B0.addOnLayoutChangeListener(new Object());
        this.B0.setClipChildren(false);
        this.B0.setClipToPadding(false);
        this.y0.addView(this.B0, nqh.c(-1.0f, -1));
        u51 u51Var = new u51(this, (byte) 4);
        this.r0 = u51Var;
        u51Var.setScaleType(ImageView.ScaleType.CENTER);
        this.y0.addView(this.r0, nqh.c(48.0f, 48));
        this.r0.setVisibility(8);
        sx5 sx5Var2 = this.y0;
        xz0 xz0Var = new xz0(this);
        this.A0 = xz0Var;
        sx5Var2.addView(xz0Var);
        sx5 sx5Var3 = this.y0;
        ?? lo4Var = new lo4(this);
        lo4Var.setVisibility(8);
        this.z0 = lo4Var;
        sx5Var3.addView(lo4Var);
        F0();
        this.B0.setParentActionBarLayout(this.s0);
        this.s0.setDrawerLayoutContainer(this.B0);
        this.s0.setFragmentStack(this.h0);
        this.s0.setFragmentStackChangedListener(new q66(this, (byte) 9));
        this.s0.setDelegate(this);
        aje.n1(true);
        B();
        R0();
        yv7 e2 = yv7.e();
        int i4 = yv7.t4;
        e2.k(i4, this);
        this.g0 = ConnectionsManager.getInstance(this.S).getConnectionState();
        fha fhaVar = this.t1;
        if (fhaVar != null) {
            fhaVar.a();
            this.t1 = null;
        }
        fha fhaVar2 = new fha(yv7.e(), this);
        fhaVar2.b(yv7.O0);
        fhaVar2.b(yv7.G4);
        fhaVar2.b(yv7.H4);
        fhaVar2.b(yv7.w4);
        fhaVar2.b(yv7.C4);
        fhaVar2.b(yv7.A4);
        fhaVar2.b(i4);
        fhaVar2.b(yv7.p0);
        fhaVar2.b(yv7.I4);
        fhaVar2.b(yv7.T4);
        fhaVar2.b(yv7.Y4);
        fhaVar2.b(yv7.w5);
        fhaVar2.b(yv7.t5);
        fhaVar2.b(yv7.V5);
        fhaVar2.b(yv7.W5);
        this.t1 = fhaVar2;
        h86 h86Var = new h86(this, (byte) 1);
        this.v1 = h86Var;
        crh.a(h86Var);
        if (this.s0.getFragmentStack().isEmpty() && ((actionBarLayout = this.t0) == null || actionBarLayout.getFragmentStack().isEmpty())) {
            if (!b6f.h(this.S).o()) {
                this.s0.b(-1, Q());
            } else {
                this.s0.b(-1, new dq6());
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
                                        tub O0 = gj7.w1(this.S).O0(Long.valueOf(j2));
                                        if (pe2.c0(O0) && !pe2.a(O0) && !pe2.u0(O0)) {
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("chat_id", j2);
                                            org.telegram.ui.ActionBar.e O02 = uue.O0(this, bundle3);
                                            if (O02 instanceof uue) {
                                                this.s0.b(-1, O02);
                                            }
                                        }
                                        kt4.a(yv1Var, wl7.a(-j2, j));
                                    }
                                    if (this.s0.b(-1, yv1Var)) {
                                        yv1Var.u8 = bundle.getString("path");
                                        break;
                                    }
                                }
                                break;
                            case 98629247:
                                if (string.equals("group") && bundle2 != null) {
                                    nj5 nj5Var = new nj5(bundle2);
                                    if (this.s0.b(-1, nj5Var)) {
                                        nj5Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 738950403:
                                if (string.equals("channel") && bundle2 != null) {
                                    uj1 uj1Var = new uj1(bundle2);
                                    if (this.s0.b(-1, uj1Var)) {
                                        uj1Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 1434631203:
                                if (string.equals("settings")) {
                                    bundle2.putLong("user_id", b6f.h(this.S).n);
                                    ProfileActivity profileActivity2 = new ProfileActivity(bundle2, null);
                                    this.s0.b(-1, profileActivity2);
                                    profileActivity2.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case 1523894383:
                                if (string.equals("settings2")) {
                                    this.s0.b(-1, new zja(null));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e3) {
                    tg4.g(e3, true);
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
            if (y21.a) {
                tg4.b("OS name " + str3 + " " + str6);
            }
            if ((str3.contains("flyme") || str6.contains("flyme")) && Build.VERSION.SDK_INT <= 24) {
                nm.y = true;
                View rootView = getWindow().getDecorView().getRootView();
                ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                dc5 dc5Var = new dc5(rootView, (byte) 2);
                this.k0 = dc5Var;
                viewTreeObserver.addOnGlobalLayoutListener(dc5Var);
            }
        } catch (Exception e4) {
            tg4.g(e4, true);
        }
        MediaController.x().N0 = this;
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        try {
            boolean z3 = y21.a;
            valueOf = String.valueOf(b6f.h(b6f.w0).n);
            if (b6f.h(b6f.w0).f() != null) {
                String p = n6f.p(b6f.h(b6f.w0).f());
                if (!TextUtils.isEmpty(p)) {
                    valueOf = "@" + p;
                }
            }
            if (ConnectionsManager.getInstance(b6f.w0).isTestBackend()) {
                valueOf = valueOf.concat(" [TEST SERVER]");
            }
            gn4Var = (gn4) dn4.c().b(gn4.class);
        } catch (Throwable th) {
            tg4.g(th, true);
        }
        if (gn4Var != null) {
            pe1 pe1Var = gn4Var.a;
            ((d23) ((w37) pe1Var.n).b).a(new yw2(pe1Var, valueOf, (byte) 6));
            gn4Var.b("version", "public");
            gn4Var.b("model", Build.MODEL);
            gn4Var.b("manufacturer", Build.MANUFACTURER);
            if (Build.VERSION.SDK_INT >= 31) {
                str = Build.SOC_MODEL;
                gn4Var.b("soc_model", str);
                str2 = Build.SOC_MANUFACTURER;
                gn4Var.b("soc_manufacturer", str2);
            }
            gn4Var.b("device", Build.DEVICE);
            gn4Var.b("product", Build.PRODUCT);
            gn4Var.b("hardware", Build.HARDWARE);
            gn4Var.b("user", Build.USER);
            gn4Var.a();
            ykh.b(true);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 28 && ((ActivityManager) getSystemService("activity")).isBackgroundRestricted() && System.currentTimeMillis() - mxh.a.getLong("last_checked", 0L) >= 86400000 && mxh.a.getInt("dismissed_count", 0) < 3) {
                Pattern pattern = qk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                alertDialog$Builder.a.V = ki6.M0(2131754236, null);
                if (vth.a()) {
                    if (i5 >= 31) {
                        i = 2131754234;
                    } else {
                        i = 2131754233;
                    }
                } else {
                    i = 2131754235;
                }
                alertDialog$Builder.a.X = nm.X2(ki6.M0(i, null));
                int i6 = aje.F5;
                alertDialog$Builder.l(2131624136, 72, aje.v0(null, i6, false), null);
                alertDialog$Builder.m(i6, null);
                alertDialog$Builder.j(ki6.M0(2131746865, null), new gf(this, (byte) 0));
                alertDialog$Builder.g(ki6.M0(2131751695, null), null);
                alertDialog$Builder.a.setOnDismissListener(new h5((byte) 2));
                alertDialog$Builder.a.show();
                mxh.a.edit().putLong("last_checked", System.currentTimeMillis()).apply();
            }
            if (i5 >= 31) {
                getWindow().getDecorView().addOnAttachStateChangeListener(new v86(this));
            }
            n41.a(this.y0, new o00((byte) 8));
            getWindow().getDecorView().setSystemUiVisibility(1792);
            Window window = getWindow();
            try {
                nm.T(window);
                if (i5 >= 28) {
                    window.setNavigationBarDividerColor(0);
                }
            } catch (Throwable th2) {
                tg4.g(th2, true);
            }
            BackupAgent.a();
            gm9.h0(false);
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 34) {
                if (this.m1 == null) {
                    this.m1 = new w86(this);
                }
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.m1);
            } else if (i7 >= 33) {
                if (this.n1 == null) {
                    this.n1 = new x86(this);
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
        nw4 nw4Var;
        ArrayList arrayList;
        sx5 sx5Var;
        ib5 ib5Var = zmh.b;
        if (ib5Var != null && ib5Var.e == this) {
            ib5Var.c("AUTH_CANCELED");
            zmh.b.e();
        }
        we3 b = we3.b();
        ArrayList arrayList2 = (ArrayList) b.c;
        if (((LaunchActivity) b.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((xm8) arrayList2.get(size)).b();
            }
            ((epb) b.e).c();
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
            if (PhotoViewer.p9 != null) {
                PhotoViewer.p9.L();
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
                z86 z86Var = d.n1;
                if (z86Var != null) {
                    z86Var.a();
                    d.n1 = null;
                }
                yv7.f(d.a).n(d, yv7.v);
                yv7.f(d.a).n(d, yv7.n0);
                yv7.f(d.a).n(d, yv7.k0);
                d.s = false;
                d.P = null;
                au5 au5Var = d.k0;
                if (au5Var != null) {
                    au5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (sx5Var = d.d) != null) {
                    try {
                        if (sx5Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (l.F()) {
                l.u().q();
            }
            if (my2.g0 != null) {
                my2 e2 = my2.e();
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
                        tg4.g(e3, true);
                    }
                    my2.g0 = null;
                    yv7.e().k(yv7.m1, 8);
                }
            }
            mg5 mg5Var = mg5.r5;
            if (mg5Var != null) {
                mg5Var.C();
            }
            kz9 kz9Var = kz9.T0;
            if (kz9Var != null) {
                kz9Var.e();
            }
            int i2 = aje.a;
            gz3 gz3Var = gz3.Q1;
            if (gz3Var != null) {
                gz3Var.A0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            cq4 cq4Var = dlh.a;
            if (cq4Var != null) {
                cq4Var.e.edit().putFloat("x", (float) cq4Var.c.m.i).putFloat("y", (float) cq4Var.d.m.i).commit();
            }
            dlh.a = null;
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
                tg4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            tg4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        n41.h(this.y0);
        VideoAds.dropCache();
        J();
        super.onDestroy();
        f0();
        h64 h64Var = this.h1;
        if (h64Var != null) {
            h64Var.g();
        }
        if (i3 >= 24 && (nw4Var = this.l1) != null) {
            nw4Var.b();
        }
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !fna.A) {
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
        oq4 oq4Var;
        ym8 ym8Var;
        super.onPause();
        M1 = false;
        fyf.q(true);
        we3 b = we3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.b = false;
            epb epbVar = (epb) b.e;
            LaunchActivity launchActivity = epbVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && epbVar.f == null && epbVar.e != null && nm.J1(launchActivity)) {
                epbVar.i(epbVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                xm8 xm8Var = (xm8) arrayList.get(i);
                if (xm8Var.c == 1 && (oq4Var = xm8Var.e) != null && !oq4Var.h && (ym8Var = oq4Var.m) != null && oq4Var.o != null && ym8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = oq4Var.m.getBitmap();
                        if (bitmap != null) {
                            oq4Var.o.setImageBitmap(bitmap);
                            oq4Var.o.setVisibility(0);
                            oq4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        tg4.g(th, true);
                    }
                }
            }
        }
        yv7.e().k(yv7.l1, 4096);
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
        c88 c88Var = this.C0;
        if (c88Var != null) {
            c88Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((a88) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            if (s0.n2 != null) {
                s0.A(false, false);
            } else {
                ccf ccfVar = s0.J2;
                if (ccfVar != null && s0.c3) {
                    ccfVar.r0(nm.J1(s0.H));
                }
            }
        }
        xjb xjbVar = xjb.K2;
        if (xjbVar != null) {
            xjbVar.u(false);
            njb njbVar = xjbVar.g1;
            if (njbVar != null) {
                njbVar.f.u();
            }
            mjb mjbVar = xjbVar.b1;
            if (mjbVar != null) {
                mjbVar.x(0, true);
            }
        }
        eif.a(this);
        lhf lhfVar = lhf.p1;
        if (lhfVar != null) {
            boolean isInteractive = ((PowerManager) lhfVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(lhfVar.b);
            if (!canDrawOverlays && !ruh.a(lhfVar.b)) {
                z = false;
            } else {
                z = true;
            }
            if (lhfVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = lhf.p1.x0.getMeasuredHeight();
                lhf lhfVar2 = lhf.p1;
                eif.f(lhfVar2.b, lhfVar2.a, lhfVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = lhf.p1.u0;
                if (windowInsets != null) {
                    eif.Z = windowInsets.getSystemWindowInsetTop();
                    lhf.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (lhfVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (eif.d() != null) {
                eif.d().e();
            }
        } else if (eif.d() != null) {
            eif.d().e();
        }
        HashMap hashMap = oxa.n;
        if (hashMap != null) {
            for (oxa oxaVar : hashMap.values()) {
                nxa nxaVar = oxaVar.f;
                if (nxaVar != null) {
                    nxaVar.b = true;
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
        ((epb) we3.b().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((epb) we3.b().e).f(pictureInPictureUiState);
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z2 = false;
        if (i == 240) {
            int i2 = this.q1;
            if (i2 >= 0) {
                eta n = eta.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z2 = true;
                }
                Utilities.d.b(new dc8(n, z2, (byte) 10));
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
            lhf.h(iArr, i);
            xjb xjbVar = xjb.K2;
            if (xjbVar != null) {
                x73 x73Var = xjbVar.a;
                Activity activity = xjbVar.b;
                if (iArr != null && iArr.length == 1 && iArr[0] == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i == 111) {
                    xjbVar.w2 = !z;
                    if (z && xjbVar.j0 == 0) {
                        xjbVar.E0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            xjbVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new gib(xjbVar, (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z) {
                        MediaController.M();
                        xjbVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, x73Var, activity);
                        int i3 = aje.F5;
                        alertDialog$Builder.l(2131624139, 72, aje.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.X = nm.X2(ki6.M0(2131746864, null));
                        alertDialog$Builder.j(ki6.M0(2131746865, null), new nib(xjbVar, (byte) 1));
                        alertDialog$Builder.g(ki6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, x73Var, activity);
                        int i4 = aje.F5;
                        alertDialog$Builder2.l(2131624137, 72, aje.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.X = nm.X2(ki6.M0(2131746874, null));
                        alertDialog$Builder2.j(ki6.M0(2131746865, null), new nib(xjbVar, (byte) 3));
                        alertDialog$Builder2.g(ki6.M0(2131751695, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, x73Var, activity);
                        int i5 = aje.F5;
                        alertDialog$Builder3.l(2131624139, 72, aje.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.X = nm.X2(ki6.M0(2131746878, null));
                        alertDialog$Builder3.j(ki6.M0(2131746865, null), new nib(xjbVar, (byte) 6));
                        alertDialog$Builder3.g(ki6.M0(2131751695, null), null);
                        alertDialog$Builder3.a.show();
                    } else {
                        k23 k23Var = xjbVar.C2;
                        if (k23Var != null) {
                            k23Var.run();
                        }
                    }
                    xjbVar.C2 = null;
                }
            }
            yv7.e().k(yv7.m5, Integer.valueOf(i), strArr, iArr);
            if (this.e1.get(i, -1) >= 0) {
                int i6 = this.e1.get(i, -1);
                this.e1.delete(i);
                yv7.e().k(yv7.x5, Integer.valueOf(i6));
            }
            yv7.e().k(yv7.y5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        si9 si9Var;
        int i;
        boolean z;
        LaunchActivity launchActivity;
        super.onResume();
        fyf.q(false);
        M1 = true;
        we3 b = we3.b();
        ArrayList arrayList = (ArrayList) b.c;
        ArrayList arrayList2 = (ArrayList) b.d;
        if (this == ((LaunchActivity) b.f)) {
            b.b = true;
            epb epbVar = (epb) b.e;
            if (epbVar.f != null && (launchActivity = epbVar.b) != null && !nm.J1(launchActivity)) {
                epbVar.d();
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                xm8 xm8Var = (xm8) arrayList.get(i2);
                oq4 oq4Var = xm8Var.e;
                if (oq4Var != null && xm8Var.c == 1 && oq4Var.i && !oq4Var.O) {
                    if (!oq4Var.d && oq4Var.b.u() && Settings.canDrawOverlays(oq4Var.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != oq4Var.h) {
                        oq4Var.m();
                        oq4Var.a();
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
        if (aje.o == 3) {
            aje.B(false);
        }
        ek6[] ek6VarArr = ek6.S;
        int i4 = 0;
        while (true) {
            if (i4 >= 4) {
                break;
            }
            if (b6f.h(i4).o() && !ek6.f(i4).M.isEmpty()) {
                ek6.q();
                break;
            }
            i4++;
        }
        I(true);
        yv7.e().k(yv7.m1, 4096);
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.y1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        gj7.w1(this.S).o5(null);
        J0();
        Utilities.d.b(new wq3((byte) 19));
        D(0);
        rz4 rz4Var = rz4.n;
        if (rz4Var != null) {
            h01 h01Var = rz4Var.l;
            if (rz4Var.e) {
                nm.r(rz4Var.k);
                if (!rz4Var.i && h01Var.a < 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                h01Var.a = -1L;
                rz4Var.i = false;
                rz4Var.d(i, 0);
            }
        }
        i0();
        c88 c88Var = this.C0;
        if (c88Var != null && c88Var.b.getVisibility() == 0) {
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
                ((a88) obj2).l();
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
            jl8 jl8Var = s0.i0;
            if (jl8Var != null) {
                jl8Var.invalidate();
                nm.i3(new sk7(s0, 0, (byte) 9), 100L);
            }
            ccf ccfVar = s0.J2;
            if (ccfVar != null) {
                ccfVar.o0(ccfVar.S() + 1);
                if (s0.c3) {
                    s0.J2.r0(true);
                }
            }
            rk8 rk8Var = s0.P1;
            if (rk8Var != null && (si9Var = rk8Var.A0.d) != null) {
                si9Var.postRunnable(si9Var.x);
            }
        }
        xjb xjbVar = xjb.K2;
        if (xjbVar != null) {
            xjbVar.P();
        }
        G();
        if (b6f.h(b6f.w0).d0 != null) {
            int i6 = b6f.w0;
            N0(i6, b6f.h(i6).d0);
        } else {
            o8d o8dVar = fna.f1;
            if (o8dVar != null && o8dVar.can_not_skip) {
                int i7 = b6f.w0;
                if (this.F0 == null) {
                    ?? frameLayout = new FrameLayout(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = aje.X5;
                    frameLayout.x = new GradientDrawable(orientation, new int[]{aje.v0(null, i8, false), 0});
                    frameLayout.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{aje.v0(null, i8, false), 0});
                    cke.h(i8, null, frameLayout);
                    int i9 = (int) (nm.m / nm.p);
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, nm.M(176.0f) + nm.m));
                    ?? imageView = new ImageView(this);
                    imageView.f(2131624187, 108, 108, null);
                    imageView.d();
                    imageView.getAnimatedDrawable().G(1);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setPadding(0, 0, 0, nm.M(14.0f));
                    frameLayout2.addView((View) imageView, nqh.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    imageView.setOnClickListener(new sm0(frameLayout));
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    frameLayout.f = scrollView;
                    nm.z3(scrollView, aje.v0(null, aje.m8, false));
                    scrollView.setPadding(0, nm.M(16.0f), 0, nm.M(16.0f));
                    scrollView.setClipToPadding(false);
                    frameLayout.addView(scrollView, nqh.d(-1, -1.0f, 51, 27.0f, i9 + 178, 27.0f, 130.0f));
                    scrollView.addView(frameLayout3);
                    TextView textView = new TextView(this);
                    int i10 = aje.A6;
                    cke.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(nm.o());
                    textView.setText(ki6.M0(2131743265, null));
                    frameLayout3.addView(textView, nqh.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    frameLayout.a = textView2;
                    cke.X(textView2, i10, null);
                    cke.G(textView2, aje.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new jm((byte) 0));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                    frameLayout3.addView(textView2, nqh.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    ie ieVar = new ie(this, (byte) 3);
                    frameLayout.d = ieVar;
                    ieVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    ieVar.setBackgroundDrawable(sie.f(aje.xi, 4.0f));
                    ieVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    frameLayout.addView(ieVar, nqh.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    ieVar.setOnClickListener(new sm0(frameLayout, this));
                    TextView textView3 = new TextView(this);
                    frameLayout.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(nm.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    ieVar.addView(textView3, nqh.e(-2, -2, 17));
                    ie ieVar2 = new ie((byte) 4, this, (Object) frameLayout);
                    frameLayout.c = ieVar2;
                    ieVar2.setWillNotDraw(false);
                    ieVar2.setAlpha(0.0f);
                    ieVar2.setScaleX(0.1f);
                    ieVar2.setScaleY(0.1f);
                    ieVar2.setVisibility(4);
                    ua9 ua9Var = new ua9(ieVar2);
                    frameLayout.e = ua9Var;
                    ua9Var.d(null, true, false);
                    ua9Var.o = -1;
                    ieVar.addView(ieVar2, nqh.e(36, 36, 17));
                    this.F0 = frameLayout;
                    this.B0.addView((View) frameLayout, nqh.c(-1.0f, -1));
                }
                tm0 tm0Var = this.F0;
                tm0Var.w = 0;
                tm0Var.n = o8dVar;
                tm0Var.s = i7;
                TLRPC.Document document = o8dVar.document;
                if (document instanceof TLRPC.TL_document) {
                    tm0Var.r = og4.t(null, document);
                }
                if (tm0Var.getVisibility() != 0) {
                    tm0Var.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o8dVar.text);
                xa7.b(spannableStringBuilder, o8dVar.entities, false, false, false, false, 0);
                tm0Var.a.setText(spannableStringBuilder);
                boolean z2 = o8dVar.document instanceof TLRPC.TL_document;
                TextView textView4 = tm0Var.b;
                if (z2) {
                    textView4.setText(ki6.M0(2131743271, null).concat(String.format(Locale.US, " (%1$s)", nm.j0(o8dVar.document.size, false, false))));
                } else {
                    textView4.setText(ki6.M0(2131743271, null));
                }
                yv7.f(tm0Var.s).b(tm0Var, yv7.a2);
                yv7.f(tm0Var.s).b(tm0Var, yv7.b2);
                yv7.f(tm0Var.s).b(tm0Var, yv7.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        eif.a(this);
        lhf lhfVar = lhf.p1;
        if (lhfVar != null) {
            if (eif.d() != null) {
                eif.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                lhfVar.y();
            } else if (VoIPService.getSharedState() == null) {
                lhfVar.x0.b();
            }
            lhfVar.M0 = ((KeyguardManager) lhfVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (eif.d() != null) {
                eif.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (eif.d() != null) {
            eif.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = oxa.n;
        if (hashMap != null) {
            for (oxa oxaVar : hashMap.values()) {
                nxa nxaVar = oxaVar.f;
                if (nxaVar != null) {
                    nxaVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ju juVar = P1;
        if (juVar != null) {
            juVar.run();
            P1 = null;
        }
        gj7 w1 = gj7.w1(this.S);
        if (!w1.A3.contains("SETUP_LOGIN_EMAIL") && !w1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            return;
        }
        Utilities.d.b(new yg7(gj7.w1(this.S), (byte) 9));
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
        oq4 oq4Var;
        super.onStop();
        ib5 ib5Var = zmh.b;
        if (ib5Var != null && ib5Var.e == this && Build.VERSION.SDK_INT < 30) {
            ib5 ib5Var2 = zmh.b;
            if (!ib5Var2.f) {
                ib5Var2.c("AUTH_CANCELED");
                zmh.b.e();
            }
        }
        this.x1 = false;
        we3 b = we3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.a = false;
            ((epb) b.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                xm8 xm8Var = (xm8) arrayList.get(i);
                byte b2 = xm8Var.c;
                um8 um8Var = xm8Var.a;
                if (b2 == 1 && (oq4Var = xm8Var.e) != null && !oq4Var.h && um8Var.j0()) {
                    um8Var.b();
                    xm8Var.e();
                }
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().h1();
        }
        e21.z(this);
        org.telegram.messenger.a.y = true;
        rh5.k(this);
        mg5 mg5Var = mg5.r5;
        if (mg5Var != null) {
            mg5Var.i1();
        }
        kz9 kz9Var = kz9.T0;
        if (kz9Var != null) {
            kz9Var.L0 = true;
            kz9Var.v();
        }
    }

    @Override
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override
    public final void onUserLeaveHint() {
        ((epb) we3.b().e).g();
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
                ((org.telegram.ui.ActionBar.e) mq1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            k6 k6Var = actionBarLayout.K;
            if (k6Var != null) {
                k6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, d21 d21Var) {
        if (d21Var != null) {
            d21Var.d();
        }
        gj7 w1 = gj7.w1(i);
        w1.e2().a(str, null, new i86((byte) 0, i, this, w1, d21Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        ArrayList arrayList;
        leb a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i < jArr2.length) {
                qzc b2 = gj7.w1(this.S).b2(Long.valueOf(jArr2[i]));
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
            deb S1 = gj7.w1(this.S).S1();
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
                    qzc b22 = gj7.w1(this.S).b2(Long.valueOf(jArr2[i2]));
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
                    i4 = fhg.f(i4, 1, jArr2[i4], arrayList4);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = fhg.f(i4, 1, jArr2[i4], arrayList3);
                }
            }
            if (!arrayList4.isEmpty() && z) {
                gj7 w1 = gj7.w1(this.S);
                int[] iArr = {arrayList4.size()};
                oz5 oz5Var = new oz5(this, iArr, jArr2, (byte) 10);
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    long longValue = ((Long) arrayList4.get(i5)).longValue();
                    ?? tLMethod = new TLMethod();
                    p5c n1 = w1.n1(longValue);
                    tLMethod.peer = n1;
                    if (n1 instanceof x5c) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod, new xe7(w1, longValue, oz5Var, (byte) 3));
                    }
                }
                return;
            }
            long e = b6f.h(this.S).e();
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                long n = fj3.n(((nic) arrayList2.get(i6)).peer);
                if (n != e && !arrayList3.contains(Long.valueOf(n)) && S1.K(n)) {
                    arrayList3.add(Long.valueOf(n));
                }
            }
            if (!arrayList3.isEmpty()) {
                if (R instanceof zm3) {
                    try {
                        a = leb.a(((zm3) R).I0.h);
                    } catch (Exception unused) {
                    }
                    leb lebVar = a;
                    R.getOrCreateStoryViewer().z();
                    R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, lebVar, false);
                }
                a = null;
                leb lebVar2 = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, lebVar2, false);
            }
        }
    }

    public final void r0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        wdb wdbVar;
        wdb z2;
        xa7 f;
        xa7 f2;
        TL_stories.StoryItem storyItem2;
        deb S1 = gj7.w1(this.S).S1();
        nic x = S1.x(j);
        leb lebVar = null;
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
                    if (R instanceof zm3) {
                        try {
                            lebVar = leb.a(((zm3) R).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    leb lebVar2 = lebVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().z1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, lebVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            wdb z3 = S1.z(0, -1, j, true);
            if (z3 != null && (f2 = z3.f(i)) != null) {
                storyItem = f2.l;
            } else {
                z3 = null;
            }
            if (storyItem == null && (z2 = S1.z(1, -1, j, true)) != null && (f = z2.f(i)) != null) {
                storyItem = f.l;
                wdbVar = z2;
            } else {
                wdbVar = z3;
            }
            if (storyItem != null && wdbVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof zm3) {
                    try {
                        lebVar = leb.a(((zm3) R2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                leb lebVar3 = lebVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().z1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, wdbVar, null, lebVar3, false);
                return;
            }
        }
        nae naeVar = new nae();
        naeVar.peer = gj7.w1(this.S).n1(j);
        naeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(naeVar, new g86(this, i, j, z));
    }

    public final void s0(TLRPC.TL_theme tL_theme, w1d w1dVar, zie zieVar) {
        int i = zieVar.j0;
        boolean z = false;
        yie d = zieVar.d(tL_theme, this.S, 0);
        zieVar.d0 = zieVar.c0;
        zieVar.u(d.a);
        d.s = w1dVar;
        if (i != zieVar.j0) {
            z = true;
        }
        u0(new ple(zieVar, z, 0, false, false));
    }

    @Override
    public final void setRequestedOrientation(int i) {
        nm.g = -10;
        nm.h = -10;
        nm.i = null;
        super.setRequestedOrientation(i);
    }

    @Override
    public final boolean t(defpackage.zm3 r49, java.util.ArrayList r50, final java.lang.CharSequence r51, boolean r52, boolean r53, int r54, final int r55, defpackage.uue r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t(zm3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, uue):boolean");
    }

    public final void t0(final int r16, int r17, final defpackage.tub r18, final int r19, org.telegram.tgnet.TLRPC.TL_forumTopic r20, final java.lang.Runnable r21, final java.lang.String r22, final java.lang.Integer r23, final byte[] r24, final int r25, final java.util.ArrayList r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t0(int, int, tub, int, org.telegram.tgnet.TLRPC$TL_forumTopic, java.lang.Runnable, java.lang.String, java.lang.Integer, byte[], int, java.util.ArrayList, int):void");
    }

    public final void u0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) O()).S(eVar);
    }

    public final boolean v0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) O()).U(eVar, z, z2);
    }

    @Override
    public final boolean w(defpackage.zm3 r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.w(zm3):boolean");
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
                x54 v = this.s0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                h86 h86Var = new h86(this, (byte) 0);
                qzc b2 = gj7.w1(this.S).b2(Long.valueOf(j));
                if (b2 != null) {
                    h86Var.a(b2);
                    return;
                } else {
                    xl7.b0(this.S).a.b(new ng2(this, j, h86Var, (byte) 29));
                    return;
                }
            }
        }
    }

    public final void x0(Long l, j66 j66Var, d21 d21Var, od2 od2Var) {
        ki1 I0 = gj7.w1(this.S).I0();
        if (d21Var != null) {
            d21Var.d();
        }
        I0.a(l.longValue(), new gc5(this, d21Var, j66Var, I0, l, od2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final w1d w1dVar, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final d21 d21Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final qzc qzcVar, final j66 j66Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.bot_id = gj7.w1(i).u1(qzcVar);
        tLObject.short_name = str26;
        tLMethod.app = tLObject;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.I1;
                final d21 d21Var2 = d21Var;
                if (d21Var2 != null) {
                    d21Var2.b();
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
                    final w1d w1dVar2 = w1dVar;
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
                            w1d w1dVar3 = w1dVar2;
                            String str76 = str48;
                            String str77 = str49;
                            String str78 = str50;
                            String str79 = str51;
                            boolean z25 = z18;
                            String str80 = str52;
                            boolean z26 = i12;
                            launchActivity2.C0(i13, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, z24, num5, l5, l6, num6, str71, hashMap3, str72, str73, str74, str75, w1dVar3, str76, str77, str78, str79, z25, str80, z26 ? 1 : 0, i8, str53, str54, str55, null, null, d21Var2, z13, i9, false, i10, i11, null, null, z20, str56, z14, z15, z16, z21, z22, str57, null, z23, null);
                        }
                    });
                    return;
                }
                final iad iadVar = (iad) tLObject2;
                final j66 j66Var2 = j66Var;
                final qzc qzcVar2 = qzcVar;
                final String str58 = str27;
                final boolean z24 = z6;
                final boolean z25 = z5;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        e eVar;
                        String str59 = LaunchActivity.I1;
                        j66Var2.run();
                        AtomicBoolean atomicBoolean = new AtomicBoolean();
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        xy5 xy5Var = null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            eVar = (e) h50.g(1, arrayList);
                        } else {
                            eVar = null;
                        }
                        int i13 = i7;
                        qzc qzcVar3 = qzcVar2;
                        iad iadVar2 = iadVar;
                        String str60 = str58;
                        boolean z26 = z14;
                        boolean z27 = z15;
                        boolean z28 = z16;
                        boolean z29 = z13;
                        v76 v76Var = new v76(launchActivity2, eVar, i13, qzcVar3, iadVar2, atomicBoolean, str60, z26, z27, z28, z29);
                        if (z24) {
                            v76Var.run();
                        } else if (iadVar2.inactive && z25) {
                            en3 en3Var = new en3(v76Var, (byte) 22);
                            d21 d21Var3 = d21Var2;
                            if (d21Var3 != null) {
                                xy5Var = new xy5(d21Var3, (byte) 7);
                            }
                            wa7.U(launchActivity2, en3Var, xy5Var);
                        } else if (!iadVar2.request_write_access && !z29) {
                            v76Var.run();
                        } else {
                            qk.n(eVar, atomicBoolean, qzcVar3, v76Var);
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
        ofArgb.addUpdateListener(new f86(this, (byte) 1));
        this.F1.addListener(new qo(this, i, (byte) 5));
        this.F1.setInterpolator(h63.h);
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
