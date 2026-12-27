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
import org.telegram.tgnet.TLMethod;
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
public class LaunchActivity extends mj0 implements uw5, a38, tp3 {
    public static final String I1 = UUID.randomUUID().toString();
    public static final Pattern J1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean K1;
    public static int L1;
    public static boolean M1;
    public static LaunchActivity N1;
    public static Pattern O1;
    public static xu P1;
    public static LaunchActivity Q1;
    public x01 A0;
    public df A1;
    public vx3 B0;
    public df B1;
    public xf8 C0;
    public boolean C1;
    public long D1;
    public bod E0;
    public int[] E1;
    public pn0 F0;
    public ValueAnimator F1;
    public mzb G1;
    public df H0;
    public int H1;
    public View I0;
    public df J0;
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
    public nrd V0;
    public String W;
    public TLRPC.TL_theme W0;
    public CharSequence X;
    public boolean X0;
    public ArrayList Y;
    public df Y0;
    public ArrayList Z;
    public ArrayList a0;
    public boolean a1;
    public Uri b0;
    public wma b1;
    public String c0;
    public u04 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public x94 h1;
    public tl i1;
    public u8f j1;
    public ig5 k0;
    public boolean k1;
    public ArrayList l0;
    public n05 l1;
    public ArrayList m0;
    public xe6 m1;
    public String n0;
    public ye6 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public Dialog p1;
    public pud q0;
    public x61 r0;
    public boolean r1;
    public ActionBarLayout s0;
    public t5f s1;
    public ActionBarLayout t0;
    public t5f t1;
    public ActionBarLayout u0;
    public ze6 v0;
    public ge6 v1;
    public FrameLayout w0;
    public yi2 w1;
    public ub1 x0;
    public boolean x1;
    public af6 y0;
    public ViewGroup y1;
    public ve6 z0;
    public final ra8 z1;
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
    public final te6 g1 = new Object();
    public int q1 = -1;
    public boolean u1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.z1 = new ra8(this);
        this.H1 = 0;
    }

    public static void D0(k5 k5Var, zp3 zp3Var, CharSequence charSequence, long j, vh7 vh7Var, long j2, boolean z, int i, int i2) {
        boolean z2;
        kxa kxaVar;
        kxa kxaVar2;
        int i3 = k5Var.a;
        if (zp3Var != null && (kxaVar2 = zp3Var.L2) != null && !kxaVar2.n) {
            z2 = false;
        } else {
            z2 = true;
        }
        TLRPC.WebPage webPage = null;
        if (z2 && zp3Var != null && (kxaVar = zp3Var.L2) != null) {
            webPage = kxaVar.getLoadedWebPage();
        }
        TLRPC.WebPage webPage2 = webPage;
        if (!TextUtils.isEmpty(charSequence)) {
            if (webPage2 == null && z2) {
                wpa.Z(k5Var, charSequence, j, j2, z, i, i2);
                return;
            }
            CharSequence G = wpa.G(charSequence);
            if (G != null && G.length() != 0) {
                CharSequence[] charSequenceArr = {G};
                wpa.B(i3).q0(upa.b(charSequenceArr[0].toString(), j, vh7Var, vh7Var, webPage2, z2, q57.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
            }
        }
    }

    public static void E(int i) {
        LaunchActivity launchActivity = Q1;
        if (launchActivity != null) {
            launchActivity.D(i);
        }
    }

    public static void H0(LaunchActivity launchActivity, int i, TLRPC.TL_attachMenuBot tL_attachMenuBot, String str, boolean z) {
        String I12;
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            long j = tL_attachMenuBot.bot_id;
            o6f b = o6f.b(i, j, j, tL_attachMenuBot.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() != null && launchActivity.P().l(b) != null) {
                return;
            }
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(tL_attachMenuBot.bot_id));
            if (b2 == null) {
                I12 = null;
            } else {
                I12 = kq7.w1(i).I1(b2.restriction_reason);
            }
            if (!TextUtils.isEmpty(I12)) {
                kq7.w1(i);
                kq7.m5(I12, R);
                return;
            }
            nz0 nz0Var = new nz0(launchActivity, R.getResourceProvider());
            nz0Var.F0 = false;
            nz0Var.B(z);
            nz0Var.p0 = launchActivity;
            nz0Var.x(R, b);
            nz0Var.show();
        }
    }

    public static void L() {
        n94 n94Var;
        ArrayList<si0> arrayList;
        org.telegram.ui.ActionBar.e T = T();
        if (T != null) {
            if (T.getParentLayout() instanceof ActionBarLayout) {
                n94Var = ((ActionBarLayout) T.getParentLayout()).v();
            } else {
                n94Var = null;
            }
            if (n94Var != null && (arrayList = n94Var.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    n94Var.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<si0> arrayList2 = T.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    T.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = nz0.e1.iterator();
            while (it.hasNext()) {
                arrayList3.add((nz0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((nz0) obj).m(true);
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
            return ((ActionBarLayout) ((yw5) w50.g(1, N1.T))).r();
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
            return ((yw5) w50.g(1, N1.T)).getLastFragment();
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
            return ((yw5) w50.g(1, N1.T)).getSafeLastFragment();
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
            return qo6.M0(i, str);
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
                        mk4.g(e, true);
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
        mzb mzbVar;
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && (decorView = launchActivity.getWindow().getDecorView()) != null) {
            if (Build.VERSION.SDK_INT >= 33 && ((mzbVar = launchActivity.G1) == null || ((View) mzbVar.a) != decorView)) {
                launchActivity.G1 = new mzb(decorView);
            }
            mzb mzbVar2 = launchActivity.G1;
            if (mzbVar2 != null) {
                View view = (View) mzbVar2.a;
                ArrayList arrayList = mzbVar2.b;
                if (arrayList.size() < 7) {
                    float max = (Math.max(Math.max(w0h.a(0.0f, 0.0f, f, f2), w0h.a(view.getWidth(), 0.0f, f, f2)), Math.max(w0h.a(0.0f, view.getHeight(), f, f2), w0h.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (an.p * 1200.0f);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                    lzb lzbVar = new lzb(f, f2, f3);
                    ofFloat.addUpdateListener(new kob(mzbVar2, lzbVar, (byte) 1));
                    ofFloat.addListener(new ah8(mzbVar2, lzbVar, (byte) 21));
                    ofFloat.setInterpolator(d93.g);
                    ofFloat.setDuration(max * 1000.0f);
                    arrayList.add(lzbVar);
                    mzbVar2.i();
                    ofFloat.start();
                }
            }
        }
    }

    public static bf6 d0() {
        LaunchActivity launchActivity = N1;
        if (launchActivity != null) {
            return new bf6(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        ek0 ek0Var;
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = a41.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        hk0 e = hk0.e();
        String str = e.a;
        if (str != null && (i = e.b) != 0) {
            ek0Var = new ek0(str, i, e.c);
        } else {
            ek0Var = null;
        }
        boolean z3 = this.u1;
        this.u1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        pn7 pn7Var = new pn7(this, z3, ek0Var, (byte) 28);
        ((ApplicationLoaderImpl) aVar).getClass();
        hk0.e().a(pn7Var, z);
    }

    public final int A0(final int i, final hc6 hc6Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final TLRPC.Chat chat, final Runnable runnable, final String str, final int i2, final int i3) {
        int longValue;
        if (chat == null) {
            return 0;
        }
        final ?? tLMethod = new TLMethod();
        tLMethod.peer = kq7.p1(chat);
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
                final z5d z5dVar = tLMethod;
                final hc6 hc6Var2 = hc6Var;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd6.run():void");
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.S == mfe.w0 && this.s1 != null) {
            return;
        }
        t5f t5fVar = this.s1;
        if (t5fVar != null) {
            t5fVar.a();
            this.s1 = null;
        }
        int i = mfe.w0;
        this.S = i;
        t5f t5fVar2 = new t5f(e38.f(i), this);
        t5fVar2.b(e38.t3);
        t5fVar2.b(e38.J2);
        t5fVar2.b(e38.l0);
        t5fVar2.b(e38.f5);
        t5fVar2.b(e38.V1);
        t5fVar2.b(e38.O0);
        t5fVar2.b(e38.h3);
        t5fVar2.b(e38.i3);
        t5fVar2.b(e38.j3);
        t5fVar2.b(e38.T0);
        t5fVar2.b(e38.e1);
        t5fVar2.b(e38.P);
        t5fVar2.b(e38.P0);
        t5fVar2.b(e38.a2);
        t5fVar2.b(e38.b2);
        t5fVar2.b(e38.x1);
        t5fVar2.b(e38.x2);
        t5fVar2.b(e38.z1);
        t5fVar2.b(e38.r5);
        t5fVar2.b(e38.o5);
        t5fVar2.b(e38.A5);
        t5fVar2.b(e38.Z5);
        this.s1 = t5fVar2;
    }

    public final void B0(android.net.Uri r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.B0(android.net.Uri):void");
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            n05 n05Var = this.l1;
            if (n05Var == null && pxa.n) {
                n05Var = n05.a(this, this.y0);
                this.l1 = n05Var;
            }
            if (n05Var != null && !pxa.n) {
                n05Var.b();
                this.l1 = null;
            }
        }
    }

    public final void C0(final int r66, final java.lang.String r67, final java.lang.String r68, final java.lang.String r69, final java.lang.String r70, final java.lang.String r71, final java.lang.String r72, final java.lang.String r73, final java.lang.String r74, final java.lang.String r75, final java.lang.String r76, final java.lang.String r77, final java.lang.String r78, final boolean r79, final java.lang.Integer r80, final java.lang.Long r81, final java.lang.Long r82, final java.lang.Integer r83, final java.lang.String r84, final java.util.HashMap r85, final java.lang.String r86, final java.lang.String r87, final java.lang.String r88, final java.lang.String r89, final org.telegram.tgnet.TLRPC.TL_wallPaper r90, final java.lang.String r91, final java.lang.String r92, final java.lang.String r93, final java.lang.String r94, final boolean r95, final java.lang.String r96, final int r97, final int r98, final java.lang.String r99, final java.lang.String r100, final java.lang.String r101, final java.lang.String r102, final java.lang.String r103, final defpackage.f31 r104, final boolean r105, final int r106, final boolean r107, final int r108, final int r109, final java.lang.String r110, final java.lang.String r111, final boolean r112, final java.lang.String r113, final boolean r114, final boolean r115, final boolean r116, final boolean r117, final boolean r118, final java.lang.String r119, final java.lang.Integer r120, final boolean r121, final byte[] r122) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.C0(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.String, java.util.HashMap, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$TL_wallPaper, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, f31, boolean, int, boolean, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.String, java.lang.Integer, boolean, byte[]):void");
    }

    public final void D(int i) {
        Q1 = this;
        Set set = l90.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - pxa.F) >= 86400) {
            pxa.F = currentTimeMillis;
            Utilities.f.b(new bf(currentTimeMillis, hk4.k(4), (byte) 6));
        }
        if (a41.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - pxa.G) >= 3600) {
                pxa.G = currentTimeMillis2;
                Utilities.f.b(new wy0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT >= 26 && i == 0) || this.C1) {
            return;
        }
        Utilities.e.c(new dz1(this, i, (byte) 2), 2000L);
    }

    public final void E0(int i) {
        this.B0.setInternalNavigationBarColor(i);
        p01 P = P();
        if (P != null) {
            P.setNavigationBarColor(i);
        }
    }

    public final void F() {
        int i;
        boolean z;
        if (an.S1() && this.u0 != null) {
            Boolean bool = an.L;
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
            if (!an.E && (!an.R1() || getResources().getConfiguration().orientation == 2)) {
                this.Q0 = false;
                List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    while (1 < fragmentStack.size()) {
                        org.telegram.ui.ActionBar.e eVar = fragmentStack.get(1);
                        if (eVar instanceof rx1) {
                            rx1 rx1Var = (rx1) eVar;
                            rx1Var.r5 = true;
                            rx1Var.s5 = true;
                        }
                        eVar.onPause();
                        eVar.onFragmentDestroy();
                        eVar.setParentLayout(null);
                        fragmentStack.remove(eVar);
                        this.u0.b(-1, eVar);
                    }
                    xf8 xf8Var = this.C0;
                    if (xf8Var == null || xf8Var.b.getVisibility() != 0) {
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
                ub1 ub1Var = this.x0;
                if (!this.u0.getFragmentStack().isEmpty()) {
                    i2 = 8;
                }
                ub1Var.setVisibility(i2);
                return;
            }
            this.Q0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = this.u0.getFragmentStack();
            if (!fragmentStack2.isEmpty()) {
                while (fragmentStack2.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar2 = fragmentStack2.get(0);
                    if (eVar2 instanceof rx1) {
                        rx1 rx1Var2 = (rx1) eVar2;
                        rx1Var2.r5 = true;
                        rx1Var2.s5 = true;
                    }
                    eVar2.onPause();
                    eVar2.onFragmentDestroy();
                    eVar2.setParentLayout(null);
                    fragmentStack2.remove(eVar2);
                    this.s0.b(-1, eVar2);
                }
                xf8 xf8Var2 = this.C0;
                if (xf8Var2 == null || xf8Var2.b.getVisibility() != 0) {
                    this.s0.W(true, true);
                }
            }
            this.u0.getView().setVisibility(8);
            ub1 ub1Var2 = this.x0;
            if (!this.s0.getFragmentStack().isEmpty()) {
                i2 = 8;
            }
            ub1Var2.setVisibility(i2);
        }
    }

    public final void F0() {
        ViewGroup view;
        int i;
        int indexOfChild = this.B0.indexOfChild(this.v0);
        vx3 vx3Var = this.B0;
        if (indexOfChild != -1) {
            view = this.v0;
        } else {
            view = this.s0.getView();
        }
        int indexOfChild2 = vx3Var.indexOfChild(view);
        if (indexOfChild2 != -1) {
            this.B0.removeViewAt(indexOfChild2);
        }
        if (an.S1()) {
            getWindow().setSoftInputMode(16);
            ze6 ze6Var = new ze6(this, this);
            this.v0 = ze6Var;
            vx3 vx3Var2 = this.B0;
            if (indexOfChild2 != -1) {
                vx3Var2.addView(ze6Var, indexOfChild2, tzg.c(-1.0f, -1));
            } else {
                vx3Var2.addView(ze6Var, tzg.c(-1.0f, -1));
            }
            ub1 ub1Var = new ub1(this, null);
            this.x0 = ub1Var;
            ub1Var.setOccupyStatusBar(false);
            this.x0.O(ord.q0());
            this.v0.addView(this.x0, tzg.w(-1, -1));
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
            this.w0.setOnClickListener(new o30((byte) 9));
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
            vx3 vx3Var3 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild2 != -1) {
                vx3Var3.addView(actionBarLayout3.getView(), indexOfChild2, new ViewGroup.LayoutParams(-1, -1));
            } else {
                vx3Var3.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        nug.a(this, pxa.t1, false);
    }

    public final void G() {
        boolean z;
        org.telegram.ui.ActionBar.e lw6Var;
        ActionBarLayout actionBarLayout;
        if (this.s0 != null && !this.o1 && mfe.h(this.S).o()) {
            boolean z2 = c4b.n(this.S).a;
            List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
            if (!fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof w3b)) {
                z = true;
            } else {
                z = false;
            }
            if (!z && an.S1() && (actionBarLayout = this.t0) != null) {
                List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
                if (fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof w3b)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z2 != z) {
                if (an.S1()) {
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
                    lw6Var = new org.telegram.ui.ActionBar.e(null);
                } else {
                    lw6Var = new lw6();
                }
                actionBarLayout2.b(-3, lw6Var);
                this.s0.W(true, true);
                if (an.S1()) {
                    this.t0.W(true, true);
                    this.u0.W(true, true);
                }
            }
        }
    }

    public final df G0(AlertDialog$Builder alertDialog$Builder) {
        try {
            df o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new bh(this, o, (byte) 10));
            this.G0.add(o);
            return o;
        } catch (Exception e) {
            mk4.g(e, true);
            return null;
        }
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        org.telegram.ui.ActionBar.e eVar;
        int v0;
        px1 px1Var;
        boolean z4;
        ArrayList arrayList = this.h0;
        boolean z5 = true;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList);
        } else {
            eVar = null;
        }
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            if (arrayList.size() > 1) {
                eVar = (org.telegram.ui.ActionBar.e) w50.g(2, arrayList);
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
                        si0 lastSheet = actionBarLayout.v().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.f();
                        }
                    } else {
                        ArrayList<si0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            si0 si0Var = (si0) w50.g(1, eVar.sheetsStack);
                            if (si0Var.s()) {
                                z4 = si0Var.f();
                            }
                        }
                    }
                }
            } else {
                z4 = gr2.h(ord.v0(null, ord.m8, true)) > 0.699999988079071d;
            }
            an.p3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            if (eVar != null && z) {
                v0 = eVar.getNavigationBarColor();
            } else {
                v0 = ord.v0(null, ord.U6, true);
            }
            if (eVar instanceof rx1) {
                rx1 rx1Var = (rx1) eVar;
                if (!rx1Var.Oc || (rx1Var.w.s != 1 && ((px1Var = rx1Var.Na) == null || !px1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (P() != null && P().L > 0) {
                c = 0;
            }
            if (this.s0.v() != null) {
                n94 v = this.s0.v();
                if (v.sheetsStack != null) {
                    for (int i = 0; i < v.sheetsStack.size(); i++) {
                        si0 si0Var2 = v.sheetsStack.get(i);
                        if (si0Var2.w()) {
                            v0 = si0Var2.e(v0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = nz0.e1.iterator();
            while (it.hasNext()) {
                v0 = ((nz0) it.next()).e(v0);
                c = 0;
            }
            E0(v0);
            if ((c != 0 || an.B(v0) < 0.721f) && c != 1) {
                z5 = false;
            }
            an.m3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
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

    public final void I0(t15 t15Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.i0;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList);
        } else {
            ArrayList arrayList2 = this.j0;
            if (!arrayList2.isEmpty()) {
                eVar = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList2);
            } else {
                ArrayList arrayList3 = this.h0;
                if (!arrayList3.isEmpty()) {
                    eVar = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList3);
                } else {
                    eVar = null;
                }
            }
        }
        if (x51.a(eVar)) {
            t15Var.a(x51.b0(eVar)).j();
        }
    }

    public final void J(boolean z) {
        wg2 wg2Var;
        long j;
        boolean z2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z3 = false;
        if (sharedInstance != null && (wg2Var = sharedInstance.groupCall) != null) {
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
                j = mfe.h(this.S).n;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(j);
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && groupCallParticipant.raise_hand_rating != 0) {
                z3 = true;
            }
            this.p0 = z3;
            if (!z && z4 && !z3 && !z2 && pl5.r5 == null) {
                O0(38);
                return;
            }
            return;
        }
        this.p0 = false;
    }

    public final void J0() {
        boolean z;
        String str;
        String str2;
        byte b;
        boolean z2;
        no6 no6Var;
        if (mfe.h(this.S).o()) {
            try {
                if (!this.K0 && !org.telegram.messenger.a.x) {
                    String string = kq7.g1().getString("language_showed2", "");
                    final String str3 = kq7.w1(this.S).y3;
                    if (string.equals(str3)) {
                        if (a41.a) {
                            mk4.b("alert already showed for ".concat(string));
                            return;
                        }
                        return;
                    }
                    final no6[] no6VarArr = new no6[2];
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
                        if (i < qo6.D0().J.size()) {
                            try {
                                no6 no6Var2 = (no6) qo6.D0().J.get(i);
                                b = b2;
                                z2 = true;
                                z2 = true;
                                try {
                                    if (no6Var2.c.equals("en")) {
                                        no6VarArr[b] = no6Var2;
                                    }
                                    if (no6Var2.c.replace("_", "-").equals(str3) || no6Var2.c.equals(str) || no6Var2.c.equals(str2)) {
                                        no6VarArr[1] = no6Var2;
                                    }
                                    if (no6VarArr[b] != null && no6VarArr[1] != null) {
                                        break;
                                    }
                                    i++;
                                    b2 = b;
                                } catch (Exception e) {
                                    e = e;
                                    z = z2;
                                    mk4.g(e, z);
                                    return;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z2 = true;
                                z = z2;
                                mk4.g(e, z);
                                return;
                            }
                        } else {
                            b = b2;
                            z2 = true;
                            break;
                        }
                    }
                    no6 no6Var3 = no6VarArr[b];
                    if (no6Var3 != null && (no6Var = no6VarArr[z2 ? 1 : 0]) != null && no6Var3 != no6Var) {
                        if (a41.a) {
                            mk4.b("show lang alert for " + no6VarArr[b].b() + " and " + no6VarArr[z2 ? 1 : 0].b());
                        }
                        this.L0 = null;
                        this.M0 = null;
                        boolean z3 = z2 ? 1 : 0;
                        this.K0 = z3;
                        i3d i3dVar = new i3d();
                        i3dVar.lang_pack = "android";
                        i3dVar.lang_code = no6VarArr[z3 ? 1 : 0].c();
                        i3dVar.keys.add("English");
                        i3dVar.keys.add("ChooseYourLanguage");
                        i3dVar.keys.add("ChooseYourLanguageOther");
                        i3dVar.keys.add("ChangeLanguageLater");
                        final byte b3 = b;
                        ConnectionsManager.getInstance(this.S).sendRequest(i3dVar, new RequestDelegate(this) {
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
                                                TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(i2);
                                                hashMap.put(langPackString.key, langPackString.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity = this.b;
                                        final no6[] no6VarArr2 = no6VarArr;
                                        final String str5 = str3;
                                        an.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str6 = str5;
                                                no6[] no6VarArr3 = no6VarArr2;
                                                HashMap hashMap2 = hashMap;
                                                LaunchActivity launchActivity2 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str7 = LaunchActivity.I1;
                                                        launchActivity2.M0 = hashMap2;
                                                        if (launchActivity2.L0 != null) {
                                                            launchActivity2.K0(no6VarArr3[1], no6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity2.L0 = hashMap2;
                                                        if (launchActivity2.M0 != null) {
                                                            launchActivity2.K0(no6VarArr3[1], no6VarArr3[0], str6);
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
                                                TLRPC.LangPackString langPackString2 = (TLRPC.LangPackString) vector2.objects.get(i2);
                                                hashMap2.put(langPackString2.key, langPackString2.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity2 = this.b;
                                        final no6[] no6VarArr3 = no6VarArr;
                                        final String str7 = str3;
                                        an.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                no6[] no6VarArr32 = no6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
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
                        i3d i3dVar2 = new i3d();
                        i3dVar2.lang_pack = "android";
                        i3dVar2.lang_code = no6VarArr[b3].c();
                        i3dVar2.keys.add("English");
                        i3dVar2.keys.add("ChooseYourLanguage");
                        i3dVar2.keys.add("ChooseYourLanguageOther");
                        i3dVar2.keys.add("ChangeLanguageLater");
                        ConnectionsManager.getInstance(this.S).sendRequest(i3dVar2, new RequestDelegate(this) {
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
                                                TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(i2);
                                                hashMap.put(langPackString.key, langPackString.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity = this.b;
                                        final no6[] no6VarArr2 = no6VarArr;
                                        final String str5 = str3;
                                        an.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str5;
                                                no6[] no6VarArr32 = no6VarArr2;
                                                HashMap hashMap22 = hashMap;
                                                LaunchActivity launchActivity22 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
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
                                                TLRPC.LangPackString langPackString2 = (TLRPC.LangPackString) vector2.objects.get(i2);
                                                hashMap2.put(langPackString2.key, langPackString2.value);
                                                i2++;
                                            }
                                        }
                                        final LaunchActivity launchActivity2 = this.b;
                                        final no6[] no6VarArr3 = no6VarArr;
                                        final String str7 = str3;
                                        an.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                no6[] no6VarArr32 = no6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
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
        if (an.S1()) {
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

    public final void K0(defpackage.no6 r18, defpackage.no6 r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.K0(no6, no6, java.lang.String):void");
    }

    public final void L0(boolean z, boolean z2, int i, int i2, bg3 bg3Var) {
        if (this.B0 != null && !isFinishing()) {
            if (this.C0 == null) {
                this.C0 = new xf8(this);
            }
            pxa.v = true;
            int i3 = 0;
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                PhotoViewer.s0().B(false, true);
            } else if (o.F() && o.u().Z) {
                o.u().l(false, true);
            }
            lvb.w();
            vh7 vh7Var = MediaController.x().y0;
            if (vh7Var != null && vh7Var.s4()) {
                MediaController.x().l(true, true, false, false);
            }
            this.C0.show();
            wf8 wf8Var = this.C0.b;
            ArrayList arrayList = this.D0;
            arrayList.isEmpty();
            wf8Var.m(z2, i, i2, new hc6(this, bg3Var, (byte) 5));
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                vf8 vf8Var = (vf8) arrayList.get(i4);
                if (z) {
                    arrayList.size();
                }
                vf8Var.m(z2, i, i2, null);
            }
            pxa.A = true;
            lf lfVar = new lf(this, (byte) 4);
            this.C0.b.setDelegate(lfVar);
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((vf8) obj).setDelegate(lfVar);
            }
            try {
                c58.n(mfe.w0).Y();
            } catch (Exception e) {
                mk4.g(e, true);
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
        if ((dialog == null || !dialog.isShowing()) && !pxa.A) {
            int i = this.S;
            c4b n = c4b.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T != null && T.getParentActivity() != null && !(T instanceof w3b)) {
                TLRPC.User f = mfe.h(i).f();
                if (f != null && !TextUtils.isEmpty(f.phone)) {
                    str = ayb.k(new StringBuilder("+"), f.phone, wn8.g());
                } else {
                    str = "";
                }
                if (n.p() && !this.r1) {
                    this.r1 = true;
                    this.p1 = w3b.k0(T);
                    return;
                }
                int B = n.B();
                if (B == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder.a.V = qo6.M0(2131744865, null);
                    alertDialog$Builder.a.X = an.X2(qo6.a0(null, null, 2131744866, str));
                    alertDialog$Builder.j(qo6.M0(2131744867, null), new ce6(this, i, (byte) 1));
                    alertDialog$Builder.g(qo6.M0(2131744872, null), null);
                    showDialog = T.showDialog(alertDialog$Builder.a);
                    this.p1 = showDialog;
                } else if (B == 1) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder2.a.V = qo6.M0(2131744856, null);
                    alertDialog$Builder2.a.X = qo6.M0(2131744857, null);
                    alertDialog$Builder2.j(qo6.M0(2131744852, null), new i6(T, (byte) 4));
                    alertDialog$Builder2.g(qo6.M0(2131744872, null), null);
                    showDialog = T.showDialog(alertDialog$Builder2.a);
                    this.p1 = showDialog;
                } else {
                    return;
                }
                if (showDialog != null) {
                    n.M = false;
                    n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                    Utilities.d.b(new y3b(n, (byte) 12));
                }
            }
        }
    }

    public final void N0(int i, TLRPC.TL_help_termsOfService tL_help_termsOfService) {
        if (this.E0 == null) {
            final ?? frameLayout = new FrameLayout(this);
            qsd.h(ord.X5, null, frameLayout);
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(2131231654);
            linearLayout.addView(imageView, tzg.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = ord.A6;
            kl4.w(textView, i2, null, 1, 17.0f);
            textView.setText(qo6.M0(2131746348, null));
            linearLayout.addView(textView, tzg.t(-2, -2, 3, 0, 20, 0, 0));
            pj6 pj6Var = new pj6(this, null);
            frameLayout.a = pj6Var;
            qsd.X(pj6Var, i2, null);
            qsd.G(pj6Var, ord.D6, null);
            pj6Var.setTextSize(1, 15.0f);
            pj6Var.setOnLinkPressListener(new d29(frameLayout, (byte) 1));
            pj6Var.setGravity(51);
            pj6Var.setLineSpacing(an.M(2.0f), 1.0f);
            linearLayout.addView(pj6Var, tzg.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            frameLayout.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            frameLayout.addView(scrollView, tzg.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            frameLayout.addView(linearLayout2, tzg.e(-1, -2, 80));
            z71 z71Var = new z71(null, this, true);
            z71Var.e();
            z71Var.setRoundRadius(24);
            z71Var.i(qo6.M0(2131751527, null), false, true);
            linearLayout2.addView(z71Var, tzg.m(1.0f, 0, 48, 0, 8, 0));
            z71Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    bod bodVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = qo6.M0(2131743647, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            alertDialog$Builder.j(qo6.M0(2131751525, null), new znd(bodVar, (byte) 0));
                            alertDialog$Builder.g(qo6.M0(2131753710, null), null);
                            dfVar.X = qo6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (bodVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = qo6.M0(2131743427, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M02;
                                alertDialog$Builder2.j(qo6.M0(2131754259, null), new znd(bodVar, (byte) 1));
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                dfVar2.X = qo6.a0("TosAgeText", null, 2131743428, qo6.G(bodVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            bodVar.a();
                            return;
                    }
                }
            });
            z71 z71Var2 = new z71(null, this, true);
            z71Var2.setRoundRadius(24);
            z71Var2.i(qo6.M0(2131754712, null), false, true);
            linearLayout2.addView(z71Var2, tzg.m(1.0f, 0, 48, 8, 0, 0));
            z71Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    bod bodVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = qo6.M0(2131743647, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            alertDialog$Builder.j(qo6.M0(2131751525, null), new znd(bodVar, (byte) 0));
                            alertDialog$Builder.g(qo6.M0(2131753710, null), null);
                            dfVar.X = qo6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (bodVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = qo6.M0(2131743427, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M02;
                                alertDialog$Builder2.j(qo6.M0(2131754259, null), new znd(bodVar, (byte) 1));
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                dfVar2.X = qo6.a0("TosAgeText", null, 2131743428, qo6.G(bodVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            bodVar.a();
                            return;
                    }
                }
            });
            View view = new View(this);
            qsd.h(ord.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            frameLayout.addView(view, layoutParams);
            mv mvVar = new mv((Object) frameLayout, linearLayout2, layoutParams, view, (byte) 26);
            WeakHashMap weakHashMap = sne.a;
            kne.i(frameLayout, mvVar);
            this.E0 = frameLayout;
            frameLayout.setAlpha(0.0f);
            this.B0.addView(this.E0, tzg.c(-1.0f, -1));
            this.E0.setDelegate(new oe6(this));
        }
        TLRPC.TL_help_termsOfService tL_help_termsOfService2 = mfe.h(i).d0;
        if (tL_help_termsOfService2 != tL_help_termsOfService && (tL_help_termsOfService2 == null || !tL_help_termsOfService2.id.data.equals(tL_help_termsOfService.id.data))) {
            mfe.h(i).d0 = tL_help_termsOfService;
            mfe.h(i).u(false);
        }
        bod bodVar = this.E0;
        if (bodVar.getVisibility() != 0) {
            bodVar.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_termsOfService.text);
        vh7.b(spannableStringBuilder, tL_help_termsOfService.entities, false, false, false, false, 0);
        int M = an.M(10.0f);
        int M2 = an.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        c41 c41Var = new c41(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(c41Var, i4, i5, 33);
                    }
                }
            }
        }
        bodVar.a.setText(spannableStringBuilder);
        bodVar.c = tL_help_termsOfService;
        bodVar.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(an.F).setListener(null).start();
    }

    public final yw5 O() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        if (!arrayList.isEmpty()) {
            return (yw5) w50.g(1, arrayList);
        }
        return actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !this.h0.isEmpty() && sharedInstance.groupCall != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            if (eVar instanceof lw6) {
                eVar = ((lw6) eVar).k0();
            }
            UndoView undoView = null;
            if (eVar instanceof rx1) {
                rx1 rx1Var = (rx1) eVar;
                if (chat != null && rx1Var.a() == (-chat.id)) {
                    chat = null;
                }
                rx1Var.o6();
                undoView = rx1Var.R3;
            } else if (eVar instanceof zp3) {
                undoView = ((zp3) eVar).D3();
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

    public final p01 P() {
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
        Q0(i, new ye5((byte) 21));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        if (xu6.N1(this.S, false).getInt("currentViewNum", 0) != 0) {
            return new xu6();
        }
        return new o46();
    }

    public final void Q0(int i, g45 g45Var) {
        if (i != mfe.w0 && mfe.q(i)) {
            this.o1 = true;
            ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
            mfe.w0 = i;
            mfe.h(0).u(false);
            B();
            e38.e().k(e38.l4, Integer.valueOf(i));
            if (an.S1()) {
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
            this.s0.b(-3, (lw6) g45Var.k(null));
            this.s0.W(true, true);
            if (an.S1()) {
                this.t0.W(true, true);
                this.u0.W(true, true);
            }
            if (!org.telegram.messenger.a.x) {
                ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
            }
            if (mfe.h(i).d0 != null) {
                N0(i, mfe.h(i).d0);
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
            vc6 vc6Var = null;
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
                vc6Var = new vc6(this, (byte) 8);
            }
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = vc6Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, vc6Var);
            }
        }
    }

    public final int S() {
        return this.h0.size();
    }

    public final boolean W(android.content.Intent r130, boolean r131, boolean r132, boolean r133, defpackage.f31 r134, boolean r135, boolean r136) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, f31, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, TLRPC.User user, String str, f31 f31Var) {
        kq7 w1 = kq7.w1(i);
        ?? tLMethod = new TLMethod();
        tLMethod.user_id = w1.u1(user);
        tLMethod.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new dg5(this, f31Var, w1, i, user));
    }

    @Override
    public final void a(float f) {
        if (o.F() && o.u().Z) {
            o u = o.u();
            u.Q();
            o.e0(u);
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
        if (an.S1() && actionBarLayout == this.t0) {
            this.u0.W(z, z);
            this.s0.W(z, z);
        }
    }

    public final void c0() {
        yw5[] yw5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            yw5 yw5Var = yw5VarArr[i];
            if (yw5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) yw5Var).C();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r21, int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final boolean e0(boolean z) {
        boolean z2;
        au4 au4Var = nug.a;
        if (au4Var != null) {
            if (au4Var.s) {
                if (z) {
                    au4Var.c(false);
                }
            }
            return false;
        }
        xf8 xf8Var = this.C0;
        if (xf8Var != null && xf8Var.b.getVisibility() == 0) {
            if (z) {
                finish();
                return false;
            }
        } else {
            x01 x01Var = this.A0;
            if (x01Var != null && (z2 = x01Var.b0)) {
                if (z && z2) {
                    x01Var.a(false);
                    return false;
                }
            } else {
                df dfVar = mea.L;
                if (dfVar != null) {
                    if (z) {
                        dfVar.dismiss();
                        mea.L = null;
                        return false;
                    }
                } else if (h13.g0 != null && h13.e().E) {
                    if (z) {
                        h13.e().c();
                        return false;
                    }
                } else if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    if (z) {
                        SecretMediaViewer.d().c(true, false);
                        return false;
                    }
                } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                    if (z) {
                        PhotoViewer.s0().B(true, false);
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

    public final void f0() {
        HashSet hashSet;
        u04 u04Var = this.c1;
        if (u04Var != null) {
            an.r(u04Var);
            this.c1 = null;
        }
        if (!this.U) {
            this.U = true;
            t5f t5fVar = this.s1;
            if (t5fVar != null) {
                t5fVar.a();
                this.s1 = null;
            }
            t5f t5fVar2 = this.t1;
            if (t5fVar2 != null) {
                t5fVar2.a();
                this.t1 = null;
            }
            ge6 ge6Var = this.v1;
            if (ge6Var != null && (hashSet = il6.n) != null) {
                hashSet.remove(ge6Var);
            }
        }
    }

    public final void g0(Intent intent, f31 f31Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, f31Var, true, false);
    }

    @Override
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        boolean z;
        if (an.S1()) {
            boolean z2 = eVar instanceof zp3;
            if (!z2 && !(eVar instanceof lw6)) {
                if ((eVar instanceof rx1) && !((rx1) eVar).f8()) {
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
                                if (mfe.h(i).o()) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if ((eVar instanceof xu6) && i == -1) {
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
                if (z && z2 && !((zp3) eVar).R3()) {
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
            if (a41.a) {
                mk4.b("cancel lockRunnable onPasscodePause");
            }
            an.r(this.c1);
            this.c1 = null;
        }
        if (pxa.q.length() != 0) {
            pxa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            u04 u04Var = new u04(this, (byte) 21);
            this.c1 = u04Var;
            if (pxa.v) {
                an.i3(u04Var, 1000L);
                if (a41.a) {
                    mk4.b("schedule app lock in 1000");
                }
            } else if (pxa.w != 0) {
                if (a41.a) {
                    mk4.b("schedule app lock in " + ((pxa.w * 1000) + 1000));
                }
                an.i3(this.c1, (pxa.w * 1000) + 1000);
            }
        } else {
            pxa.z = 0;
        }
        pxa.z();
    }

    public final void i0() {
        if (this.c1 != null) {
            if (a41.a) {
                mk4.b("cancel lockRunnable onPasscodeResume");
            }
            an.r(this.c1);
            this.c1 = null;
        }
        if (an.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (pxa.z != 0) {
            pxa.z = 0;
            pxa.z();
            if (a41.a) {
                mk4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    @Override
    public final boolean j() {
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(true, false);
            return true;
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(true, false);
            return true;
        } else if (!o.F() || !o.u().Z) {
            return false;
        } else {
            o.u().l(true, false);
            return true;
        }
    }

    public final void j0() {
        df dfVar = this.Y0;
        if (dfVar != null) {
            try {
                dfVar.dismiss();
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
        if (an.S1()) {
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
    public final boolean l(org.telegram.ui.ActionBar.ActionBarLayout r13, defpackage.vw5 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.l(org.telegram.ui.ActionBar.ActionBarLayout, vw5):boolean");
    }

    public final void l0(TL_account.Password password) {
        String str;
        xu6 xu6Var = new xu6();
        vc6 vc6Var = new vc6(this, (byte) 3);
        xu6Var.J = (byte) 3;
        xu6Var.a = 12;
        xu6Var.j0 = vc6Var;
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
                valueOf.setSpan(new hqd(obj, 0), indexOf, i, 0);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = valueOf;
            dfVar.X = qo6.M0(2131751124, null);
            alertDialog$Builder.j(qo6.M0(2131752491, null), new j04(this, xu6Var, (byte) 16));
            g19.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        u0(xu6Var);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num == null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            u0(u3e.O0(this, bundle));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        uyc uycVar = new uyc();
        uycVar.channel = kq7.w1(this.S).j1(-j);
        uycVar.id.add(kq7.l1(num.intValue()));
        ConnectionsManager.getInstance(this.S).sendRequest(uycVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.I1;
                an.h3(new jd6(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
            }
        });
    }

    public final void n0(int i, long j, TLRPC.TL_error tL_error) {
        rx1 rx1Var = new rx1(qz6.j(j, "user_id"));
        u0(rx1Var);
        an.i3(new c56((Object) tL_error, (Object) rx1Var, kq7.w1(i).b2(Long.valueOf(j)), (byte) 8), 300L);
    }

    public final void o0(int i, String str, String str2, f31 f31Var) {
        if (f31Var != null) {
            f31Var.d();
        }
        kq7 w1 = kq7.w1(i);
        ?? tLMethod = new TLMethod();
        tLMethod.token = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vw0(this, f31Var, w1, i, str2, (byte) 5));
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
            if (an.S1()) {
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
            if (menu != null && !this.s0.q(menu) && an.S1() && !this.u0.q(menu)) {
                this.t0.q(menu);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.G0 = true;
            if (an.S1()) {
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
        fn8 currentPeerView;
        jq2 jq2Var;
        VoIPService sharedInstance;
        boolean z = false;
        if (pxa.q.length() != 0 && pxa.z != 0) {
            pxa.z = 0;
            if (a41.a) {
                mk4.b("reset lastPauseTime onActivityResult");
            }
            mfe.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                pl5 pl5Var = pl5.r5;
                if (pl5Var != null) {
                    pl5Var.C();
                }
                y8a y8aVar = y8a.T0;
                if (y8aVar != null) {
                    y8aVar.e();
                }
                an.i3(new vc6(this, (byte) 5), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        String str = null;
        if (i >= 22336 && i <= 22399) {
            mf5 mf5Var = zvg.b;
            if (mf5Var != null && mf5Var.e == this && mf5Var.f && mf5Var.g == i) {
                if (i2 != -1) {
                    str = "AUTH_CANCELED";
                }
                mf5Var.c(str);
            }
        } else if (i == 520) {
            if (i2 == -1 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                VideoCapturerDevice.mediaProjectionPermissionResultData = intent;
                sharedInstance.createCaptureDevice(true);
            }
        } else if (i == 140) {
            lq6 f = lq6.f(this.S);
            if (i2 == -1) {
                z = true;
            }
            Utilities.d.b(new lfe((byte) 25, f, z));
        } else if (i == 521) {
            yi2 yi2Var = this.w1;
            if (yi2Var != null) {
                if (i2 == -1) {
                    z = true;
                }
                yi2Var.a(Boolean.valueOf(z));
                this.w1 = null;
            }
        } else {
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null && (jq2Var = themeEditorView.m) != null) {
                jq2Var.s(i, i2, intent);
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
                                z61 z61Var = currentPeerView.m2;
                                if (z61Var != null) {
                                    z61Var.dismiss();
                                }
                                currentPeerView.U(true);
                            }
                        }
                    } else {
                        currentPeerView.d0();
                        z61 z61Var2 = currentPeerView.m2;
                        if (z61Var2 != null) {
                            z61Var2.s1.F0(i, intent, null);
                        }
                    }
                }
            }
            if (an.S1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
                ActionBarLayout actionBarLayout3 = this.t0;
                if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
            }
            e38.e().k(e38.l5, Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
    }

    @Override
    public final void onBackPressed() {
        if (e0(true)) {
            if (an.S1()) {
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
        an.v(this, configuration);
        this.z1.a();
        an.w3(getWindow());
        super.onConfigurationChanged(configuration);
        rh3 c = rh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity == null || !an.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                mu4 mu4Var = ((hv8) arrayList.get(i2)).e;
                if (mu4Var != null) {
                    boolean z = mu4Var.d;
                    if (mu4Var.k != null && !mu4Var.O) {
                        Activity activity = mu4Var.c;
                        an.v(activity, activity.getResources().getConfiguration());
                        ju4.b = null;
                        ju4.c = null;
                        if (z) {
                            mu4Var.E = 1.0f;
                            i = mu4Var.B;
                            j = mu4Var.C;
                        } else {
                            Point point = an.q;
                            mu4Var.E = (Math.min(point.x, point.y) - (mu4.n() * 2.0f)) / mu4Var.i();
                            i = (int) (mu4Var.i() * mu4Var.D);
                            ev8 ev8Var = mu4Var.b;
                            int R = ev8Var.R();
                            int q0 = ev8Var.q0();
                            if (R > 0 && q0 > 0) {
                                f = q0 / R;
                            } else {
                                f = 0.5625f;
                            }
                            j = (int) (((int) (mu4.j(f) * f)) * mu4Var.D);
                        }
                        if (mu4Var.B != i || mu4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = mu4Var.g;
                            mu4Var.B = i;
                            layoutParams.width = i;
                            mu4Var.C = j;
                            layoutParams.height = j;
                            mu4Var.v();
                        }
                        z8b z8bVar = mu4Var.H;
                        z8bVar.b = mu4Var.F;
                        z8bVar.c = true;
                        z8bVar.m.i = mu4.p(f2, mu4Var.B);
                        mu4Var.H.h();
                        z8b z8bVar2 = mu4Var.I;
                        z8bVar2.b = mu4Var.G;
                        z8bVar2.c = true;
                        z8bVar2.m.i = mu4.e(f3, mu4Var.C);
                        mu4Var.I.h();
                    }
                }
            }
        }
        an.d3();
        a0();
        F();
        an.h3(new vc6(this, (byte) 6));
        i24 i24Var = i24.Q1;
        if (i24Var != null) {
            i24Var.W(configuration);
        }
        yp0 yp0Var = yp0.n1;
        if (yp0Var != null) {
            yp0Var.W(configuration);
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
                mk4.g(e, true);
            }
        }
        if (ord.o == 3) {
            ord.B(false);
        }
    }

    @Override
    public final void onCreate(android.os.Bundle r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.onCreate(android.os.Bundle):void");
    }

    @Override
    public final void onDestroy() {
        n05 n05Var;
        ArrayList arrayList;
        af6 af6Var;
        mf5 mf5Var = zvg.b;
        if (mf5Var != null && mf5Var.e == this) {
            mf5Var.c("AUTH_CANCELED");
            zvg.b.e();
        }
        rh3 c = rh3.c();
        ArrayList arrayList2 = (ArrayList) c.c;
        if (((LaunchActivity) c.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((hv8) arrayList2.get(size)).b();
            }
            ((c1c) c.e).c();
            c.f = null;
            ((ArrayList) c.d).clear();
        }
        int i = 0;
        K1 = false;
        L1--;
        tl tlVar = this.i1;
        if (tlVar != null) {
            unregisterReceiver(tlVar);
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
                bf6 bf6Var = d.n1;
                if (bf6Var != null) {
                    bf6Var.a();
                    d.n1 = null;
                }
                e38.f(d.a).n(d, e38.v);
                e38.f(d.a).n(d, e38.n0);
                e38.f(d.a).n(d, e38.k0);
                d.s = false;
                d.P = null;
                qz5 qz5Var = d.k0;
                if (qz5Var != null) {
                    qz5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (af6Var = d.d) != null) {
                    try {
                        if (af6Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (o.F()) {
                o.u().q();
            }
            if (h13.g0 != null) {
                h13 e2 = h13.e();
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
                        mk4.g(e3, true);
                    }
                    h13.g0 = null;
                    e38.e().k(e38.m1, 8);
                }
            }
            pl5 pl5Var = pl5.r5;
            if (pl5Var != null) {
                pl5Var.C();
            }
            y8a y8aVar = y8a.T0;
            if (y8aVar != null) {
                y8aVar.e();
            }
            int i2 = ord.a;
            i24 i24Var = i24.Q1;
            if (i24Var != null) {
                i24Var.A0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            au4 au4Var = nug.a;
            if (au4Var != null) {
                au4Var.e.edit().putFloat("x", (float) au4Var.c.m.i).putFloat("y", (float) au4Var.d.m.i).commit();
            }
            nug.a = null;
            SparseArray sparseArray = pn.r;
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
                mk4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            mk4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        q51.h(this.y0);
        VideoAds.dropCache();
        K();
        super.onDestroy();
        f0();
        x94 x94Var = this.h1;
        if (x94Var != null) {
            x94Var.h();
        }
        if (i3 >= 24 && (n05Var = this.l1) != null) {
            n05Var.b();
        }
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !pxa.A) {
            if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (o.F() && o.u().Z) {
                return super.onKeyUp(i, keyEvent);
            }
            if (an.S1()) {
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
            if (an.S1()) {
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
        an.E = z;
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
        mu4 mu4Var;
        iv8 iv8Var;
        super.onPause();
        M1 = false;
        v7f.q(true);
        rh3 c = rh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.b = false;
            c1c c1cVar = (c1c) c.e;
            LaunchActivity launchActivity = c1cVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && c1cVar.f == null && c1cVar.e != null && an.J1(launchActivity)) {
                c1cVar.i(c1cVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                hv8 hv8Var = (hv8) arrayList.get(i);
                if (hv8Var.c == 1 && (mu4Var = hv8Var.e) != null && !mu4Var.h && (iv8Var = mu4Var.m) != null && mu4Var.o != null && iv8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = mu4Var.m.getBitmap();
                        if (bitmap != null) {
                            mu4Var.o.setImageBitmap(bitmap);
                            mu4Var.o.setVisibility(0);
                            mu4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        mk4.g(th, true);
                    }
                }
            }
        }
        e38.e().k(e38.l1, 4096);
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new wy0(this.S, (byte) 5));
        h0();
        this.s0.M();
        if (an.S1()) {
            ActionBarLayout actionBarLayout = this.u0;
            if (actionBarLayout != null) {
                actionBarLayout.M();
            }
            ActionBarLayout actionBarLayout2 = this.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.M();
            }
        }
        xf8 xf8Var = this.C0;
        if (xf8Var != null) {
            xf8Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((vf8) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            if (s0.n2 != null) {
                s0.B(false, false);
            } else {
                rle rleVar = s0.J2;
                if (rleVar != null && s0.c3) {
                    rleVar.r0(an.J1(s0.H));
                }
            }
        }
        lvb lvbVar = lvb.K2;
        if (lvbVar != null) {
            lvbVar.u(false);
            cvb cvbVar = lvbVar.g1;
            if (cvbVar != null) {
                cvbVar.f.u();
            }
            bvb bvbVar = lvbVar.b1;
            if (bvbVar != null) {
                bvbVar.x(0, true);
            }
        }
        sre.a(this);
        yqe yqeVar = yqe.p1;
        if (yqeVar != null) {
            boolean isInteractive = ((PowerManager) yqeVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(yqeVar.b);
            if (!canDrawOverlays && !b4h.a(yqeVar.b)) {
                z = false;
            } else {
                z = true;
            }
            if (yqeVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = yqe.p1.x0.getMeasuredHeight();
                yqe yqeVar2 = yqe.p1;
                sre.f(yqeVar2.b, yqeVar2.a, yqeVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = yqe.p1.u0;
                if (windowInsets != null) {
                    sre.Z = windowInsets.getSystemWindowInsetTop();
                    yqe.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (yqeVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (sre.d() != null) {
                sre.d().e();
            }
        } else if (sre.d() != null) {
            sre.d().e();
        }
        HashMap hashMap = q8b.n;
        if (hashMap != null) {
            for (q8b q8bVar : hashMap.values()) {
                p8b p8bVar = q8bVar.f;
                if (p8bVar != null) {
                    p8bVar.b = true;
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
        ((c1c) rh3.c().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((c1c) rh3.c().e).f(pictureInPictureUiState);
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z2 = false;
        if (i == 240) {
            int i2 = this.q1;
            if (i2 >= 0) {
                c4b n = c4b.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z2 = true;
                }
                Utilities.d.b(new vc8((byte) 11, n, z2));
                this.q1 = -1;
            }
        } else if (!v(i, strArr, iArr)) {
        } else {
            org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
            if (this.s0.getFragmentStack().size() != 0) {
                this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            if (an.S1()) {
                if (this.u0.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
                if (this.t0.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
            }
            yqe.h(iArr, i);
            lvb lvbVar = lvb.K2;
            if (lvbVar != null) {
                ua3 ua3Var = lvbVar.a;
                Activity activity = lvbVar.b;
                if (iArr != null && iArr.length == 1 && iArr[0] == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i == 111) {
                    lvbVar.w2 = !z;
                    if (z && lvbVar.j0 == 0) {
                        lvbVar.E0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            lvbVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new utb(lvbVar, (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z) {
                        MediaController.M();
                        lvbVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ua3Var, activity);
                        int i3 = ord.F5;
                        alertDialog$Builder.l(2131624139, 72, ord.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.X = an.X2(qo6.M0(2131746864, null));
                        alertDialog$Builder.j(qo6.M0(2131746865, null), new aub(lvbVar, (byte) 1));
                        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ua3Var, activity);
                        int i4 = ord.F5;
                        alertDialog$Builder2.l(2131624137, 72, ord.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.X = an.X2(qo6.M0(2131746874, null));
                        alertDialog$Builder2.j(qo6.M0(2131746865, null), new aub(lvbVar, (byte) 3));
                        alertDialog$Builder2.g(qo6.M0(2131751695, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ua3Var, activity);
                        int i5 = ord.F5;
                        alertDialog$Builder3.l(2131624139, 72, ord.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.X = an.X2(qo6.M0(2131746878, null));
                        alertDialog$Builder3.j(qo6.M0(2131746865, null), new aub(lvbVar, (byte) 6));
                        alertDialog$Builder3.g(qo6.M0(2131751695, null), null);
                        alertDialog$Builder3.a.show();
                    } else {
                        f53 f53Var = lvbVar.C2;
                        if (f53Var != null) {
                            f53Var.run();
                        }
                    }
                    lvbVar.C2 = null;
                }
            }
            e38.e().k(e38.m5, Integer.valueOf(i), strArr, iArr);
            if (this.e1.get(i, -1) >= 0) {
                int i6 = this.e1.get(i, -1);
                this.e1.delete(i);
                e38.e().k(e38.x5, Integer.valueOf(i6));
            }
            e38.e().k(e38.y5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        xr9 xr9Var;
        int i;
        boolean z;
        LaunchActivity launchActivity;
        super.onResume();
        v7f.q(false);
        M1 = true;
        rh3 c = rh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        ArrayList arrayList2 = (ArrayList) c.d;
        if (this == ((LaunchActivity) c.f)) {
            c.b = true;
            c1c c1cVar = (c1c) c.e;
            if (c1cVar.f != null && (launchActivity = c1cVar.b) != null && !an.J1(launchActivity)) {
                c1cVar.d();
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                hv8 hv8Var = (hv8) arrayList.get(i2);
                mu4 mu4Var = hv8Var.e;
                if (mu4Var != null && hv8Var.c == 1 && mu4Var.i && !mu4Var.O) {
                    if (!mu4Var.d && mu4Var.b.y() && Settings.canDrawOverlays(mu4Var.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != mu4Var.h) {
                        mu4Var.m();
                        mu4Var.a();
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
        if (ord.o == 3) {
            ord.B(false);
        }
        lq6[] lq6VarArr = lq6.S;
        int i4 = 0;
        while (true) {
            if (i4 >= 4) {
                break;
            }
            if (mfe.h(i4).o() && !lq6.f(i4).M.isEmpty()) {
                lq6.q();
                break;
            }
            i4++;
        }
        J(true);
        e38.e().k(e38.m1, 4096);
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.y1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        kq7.w1(this.S).o5(null);
        J0();
        Utilities.d.b(new xt3((byte) 19));
        D(0);
        s35 s35Var = s35.n;
        if (s35Var != null) {
            i11 i11Var = s35Var.l;
            if (s35Var.e) {
                an.r(s35Var.k);
                if (!s35Var.i && i11Var.a < 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                i11Var.a = -1L;
                s35Var.i = false;
                s35Var.d(i, 0);
            }
        }
        i0();
        xf8 xf8Var = this.C0;
        if (xf8Var != null && xf8Var.b.getVisibility() == 0) {
            this.s0.m();
            if (an.S1()) {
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
                ((vf8) obj2).l();
            }
        } else {
            this.s0.N();
            if (an.S1()) {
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
            ut8 ut8Var = s0.i0;
            if (ut8Var != null) {
                ut8Var.invalidate();
                an.i3(new xr7(s0, 0, (byte) 9), 100L);
            }
            rle rleVar = s0.J2;
            if (rleVar != null) {
                rleVar.o0(rleVar.S() + 1);
                if (s0.c3) {
                    s0.J2.r0(true);
                }
            }
            bt8 bt8Var = s0.P1;
            if (bt8Var != null && (xr9Var = bt8Var.A0.d) != null) {
                xr9Var.postRunnable(xr9Var.x);
            }
        }
        lvb lvbVar = lvb.K2;
        if (lvbVar != null) {
            lvbVar.P();
        }
        G();
        if (mfe.h(mfe.w0).d0 != null) {
            int i6 = mfe.w0;
            N0(i6, mfe.h(i6).d0);
        } else {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = pxa.f1;
            if (tL_help_appUpdate != null && tL_help_appUpdate.can_not_skip) {
                int i7 = mfe.w0;
                if (this.F0 == null) {
                    ?? frameLayout = new FrameLayout(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = ord.X5;
                    frameLayout.x = new GradientDrawable(orientation, new int[]{ord.v0(null, i8, false), 0});
                    frameLayout.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ord.v0(null, i8, false), 0});
                    qsd.h(i8, null, frameLayout);
                    int i9 = (int) (an.m / an.p);
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, an.M(176.0f) + an.m));
                    ?? imageView = new ImageView(this);
                    imageView.f(2131624187, 108, 108, null);
                    imageView.d();
                    imageView.getAnimatedDrawable().G(1);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setPadding(0, 0, 0, an.M(14.0f));
                    frameLayout2.addView((View) imageView, tzg.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    imageView.setOnClickListener(new on0(frameLayout));
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    frameLayout.f = scrollView;
                    an.z3(scrollView, ord.v0(null, ord.m8, false));
                    scrollView.setPadding(0, an.M(16.0f), 0, an.M(16.0f));
                    scrollView.setClipToPadding(false);
                    frameLayout.addView(scrollView, tzg.d(-1, -1.0f, 51, 27.0f, i9 + 178, 27.0f, 130.0f));
                    scrollView.addView(frameLayout3);
                    TextView textView = new TextView(this);
                    int i10 = ord.A6;
                    qsd.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(an.o());
                    textView.setText(qo6.M0(2131743265, null));
                    frameLayout3.addView(textView, tzg.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    frameLayout.a = textView2;
                    qsd.X(textView2, i10, null);
                    qsd.G(textView2, ord.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new wm((byte) 0));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(an.M(2.0f), 1.0f);
                    frameLayout3.addView(textView2, tzg.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    me meVar = new me(this, (byte) 3);
                    frameLayout.d = meVar;
                    meVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    meVar.setBackgroundDrawable(grd.f(ord.xi, 4.0f));
                    meVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    frameLayout.addView(meVar, tzg.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    meVar.setOnClickListener(new on0(frameLayout, this));
                    TextView textView3 = new TextView(this);
                    frameLayout.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(an.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    meVar.addView(textView3, tzg.e(-2, -2, 17));
                    me meVar2 = new me((byte) 4, this, (Object) frameLayout);
                    frameLayout.c = meVar2;
                    meVar2.setWillNotDraw(false);
                    meVar2.setAlpha(0.0f);
                    meVar2.setScaleX(0.1f);
                    meVar2.setScaleY(0.1f);
                    meVar2.setVisibility(4);
                    vj9 vj9Var = new vj9(meVar2);
                    frameLayout.e = vj9Var;
                    vj9Var.d(null, true, false);
                    vj9Var.o = -1;
                    meVar.addView(meVar2, tzg.e(36, 36, 17));
                    this.F0 = frameLayout;
                    this.B0.addView((View) frameLayout, tzg.c(-1.0f, -1));
                }
                pn0 pn0Var = this.F0;
                pn0Var.w = 0;
                pn0Var.n = tL_help_appUpdate;
                pn0Var.s = i7;
                TLRPC.Document document = tL_help_appUpdate.document;
                if (document instanceof TLRPC.TL_document) {
                    pn0Var.r = hk4.t(null, document);
                }
                if (pn0Var.getVisibility() != 0) {
                    pn0Var.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_appUpdate.text);
                vh7.b(spannableStringBuilder, tL_help_appUpdate.entities, false, false, false, false, 0);
                pn0Var.a.setText(spannableStringBuilder);
                boolean z2 = tL_help_appUpdate.document instanceof TLRPC.TL_document;
                TextView textView4 = pn0Var.b;
                if (z2) {
                    textView4.setText(qo6.M0(2131743271, null).concat(String.format(Locale.US, " (%1$s)", an.j0(tL_help_appUpdate.document.size, false, false))));
                } else {
                    textView4.setText(qo6.M0(2131743271, null));
                }
                e38.f(pn0Var.s).b(pn0Var, e38.a2);
                e38.f(pn0Var.s).b(pn0Var, e38.b2);
                e38.f(pn0Var.s).b(pn0Var, e38.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        sre.a(this);
        yqe yqeVar = yqe.p1;
        if (yqeVar != null) {
            if (sre.d() != null) {
                sre.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                yqeVar.y();
            } else if (VoIPService.getSharedState() == null) {
                yqeVar.x0.b();
            }
            yqeVar.M0 = ((KeyguardManager) yqeVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (sre.d() != null) {
                sre.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (sre.d() != null) {
            sre.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = q8b.n;
        if (hashMap != null) {
            for (q8b q8bVar : hashMap.values()) {
                p8b p8bVar = q8bVar.f;
                if (p8bVar != null) {
                    p8bVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        xu xuVar = P1;
        if (xuVar != null) {
            xuVar.run();
            P1 = null;
        }
        kq7 w1 = kq7.w1(this.S);
        if (!w1.A3.contains("SETUP_LOGIN_EMAIL") && !w1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            return;
        }
        Utilities.d.b(new xn7(kq7.w1(this.S), (byte) 10));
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
        mu4 mu4Var;
        super.onStop();
        mf5 mf5Var = zvg.b;
        if (mf5Var != null && mf5Var.e == this && Build.VERSION.SDK_INT < 30) {
            mf5 mf5Var2 = zvg.b;
            if (!mf5Var2.f) {
                mf5Var2.c("AUTH_CANCELED");
                zvg.b.e();
            }
        }
        this.x1 = false;
        rh3 c = rh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.a = false;
            ((c1c) c.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                hv8 hv8Var = (hv8) arrayList.get(i);
                byte b = hv8Var.c;
                ev8 ev8Var = hv8Var.a;
                if (b == 1 && (mu4Var = hv8Var.e) != null && !mu4Var.h && ev8Var.E0()) {
                    ev8Var.b();
                    hv8Var.e();
                }
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().h1();
        }
        g31.z(this);
        org.telegram.messenger.a.y = true;
        wm5.k(this);
        pl5 pl5Var = pl5.r5;
        if (pl5Var != null) {
            pl5Var.i1();
        }
        y8a y8aVar = y8a.T0;
        if (y8aVar != null) {
            y8aVar.L0 = true;
            y8aVar.v();
        }
    }

    @Override
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override
    public final void onUserLeaveHint() {
        ((c1c) rh3.c().e).g();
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
                ((org.telegram.ui.ActionBar.e) xr1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            l6 l6Var = actionBarLayout.K;
            if (l6Var != null) {
                l6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, f31 f31Var) {
        if (f31Var != null) {
            f31Var.d();
        }
        kq7 w1 = kq7.w1(i);
        w1.e2().a(str, null, new he6((byte) 0, i, this, w1, f31Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        ArrayList arrayList;
        vpb a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i < jArr2.length) {
                TLRPC.User b2 = kq7.w1(this.S).b2(Long.valueOf(jArr2[i]));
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
            npb S1 = kq7.w1(this.S).S1();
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
                    TLRPC.User b22 = kq7.w1(this.S).b2(Long.valueOf(jArr2[i2]));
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
                    i4 = kuf.f(i4, 1, jArr2[i4], arrayList4);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = kuf.f(i4, 1, jArr2[i4], arrayList3);
                }
            }
            if (!arrayList4.isEmpty() && z) {
                kq7 w1 = kq7.w1(this.S);
                int[] iArr = {arrayList4.size()};
                c56 c56Var = new c56(this, iArr, jArr2, (byte) 10);
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    long longValue = ((Long) arrayList4.get(i5)).longValue();
                    ?? tLMethod = new TLMethod();
                    TLRPC.InputPeer n1 = w1.n1(longValue);
                    tLMethod.peer = n1;
                    if (n1 instanceof TLRPC.TL_inputPeerEmpty) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod, new zl7(w1, longValue, c56Var, (byte) 3));
                    }
                }
                return;
            }
            long e = mfe.h(this.S).e();
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                long n = dm3.n(((TL_stories.PeerStories) arrayList2.get(i6)).peer);
                if (n != e && !arrayList3.contains(Long.valueOf(n)) && S1.K(n)) {
                    arrayList3.add(Long.valueOf(n));
                }
            }
            if (!arrayList3.isEmpty()) {
                if (R instanceof zp3) {
                    try {
                        a = vpb.a(((zp3) R).I0.h);
                    } catch (Exception unused) {
                    }
                    vpb vpbVar = a;
                    R.getOrCreateStoryViewer().z();
                    R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, vpbVar, false);
                }
                a = null;
                vpb vpbVar2 = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, vpbVar2, false);
            }
        }
    }

    public final void r0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        fpb fpbVar;
        fpb z2;
        vh7 f;
        vh7 f2;
        TL_stories.StoryItem storyItem2;
        npb S1 = kq7.w1(this.S).S1();
        TL_stories.PeerStories x = S1.x(j);
        vpb vpbVar = null;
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
                    if (R instanceof zp3) {
                        try {
                            vpbVar = vpb.a(((zp3) R).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    vpb vpbVar2 = vpbVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().z1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, vpbVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            fpb z3 = S1.z(0, -1, j, true);
            if (z3 != null && (f2 = z3.f(i)) != null) {
                storyItem = f2.l;
            } else {
                z3 = null;
            }
            if (storyItem == null && (z2 = S1.z(1, -1, j, true)) != null && (f = z2.f(i)) != null) {
                storyItem = f.l;
                fpbVar = z2;
            } else {
                fpbVar = z3;
            }
            if (storyItem != null && fpbVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof zp3) {
                    try {
                        vpbVar = vpb.a(((zp3) R2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                vpb vpbVar3 = vpbVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().z1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, fpbVar, null, vpbVar3, false);
                return;
            }
        }
        qid qidVar = new qid();
        qidVar.peer = kq7.w1(this.S).n1(j);
        qidVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(qidVar, new fe6(this, i, j, z));
    }

    @Override
    public final boolean s(defpackage.zp3 r49, java.util.ArrayList r50, final java.lang.CharSequence r51, boolean r52, boolean r53, int r54, final int r55, defpackage.u3e r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.s(zp3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, u3e):boolean");
    }

    public final void s0(TLRPC.TL_theme tL_theme, TLRPC.TL_wallPaper tL_wallPaper, nrd nrdVar) {
        int i = nrdVar.j0;
        boolean z = false;
        mrd d = nrdVar.d(tL_theme, this.S, 0);
        nrdVar.d0 = nrdVar.c0;
        nrdVar.u(d.a);
        d.s = tL_wallPaper;
        if (i != nrdVar.j0) {
            z = true;
        }
        u0(new jud(nrdVar, z, 0, false, false));
    }

    @Override
    public final void setRequestedOrientation(int i) {
        an.g = -10;
        an.h = -10;
        an.i = null;
        super.setRequestedOrientation(i);
    }

    public final void t0(final int r16, int r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, org.telegram.tgnet.TLRPC.TL_forumTopic r20, final java.lang.Runnable r21, final java.lang.String r22, final java.lang.Integer r23, final byte[] r24, final int r25, final java.util.ArrayList r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t0(int, int, org.telegram.tgnet.TLRPC$Chat, int, org.telegram.tgnet.TLRPC$TL_forumTopic, java.lang.Runnable, java.lang.String, java.lang.Integer, byte[], int, java.util.ArrayList, int):void");
    }

    public final void u0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) O()).S(eVar);
    }

    public final boolean v0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) O()).U(eVar, z, z2);
    }

    @Override
    public final boolean w(defpackage.zp3 r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.w(zp3):boolean");
    }

    public final void w0(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i < arrayList.size()) {
                if (arrayList.get(i) instanceof nz0) {
                    nz0 nz0Var = (nz0) arrayList.get(i);
                    if (nz0Var.isShowing() && nz0Var.M == j) {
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
                n94 v = this.s0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                ge6 ge6Var = new ge6(this, (byte) 0);
                TLRPC.User b2 = kq7.w1(this.S).b2(Long.valueOf(j));
                if (b2 != null) {
                    ge6Var.a(b2);
                    return;
                } else {
                    at7.b0(this.S).a.b(new zi2(this, j, ge6Var, (byte) 29));
                    return;
                }
            }
        }
    }

    public final void x0(Long l, hc6 hc6Var, f31 f31Var, wf2 wf2Var) {
        vj1 I0 = kq7.w1(this.S).I0();
        if (f31Var != null) {
            f31Var.d();
        }
        I0.a(l.longValue(), new lg5(this, f31Var, hc6Var, I0, l, wf2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final f31 f31Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final TLRPC.User user, final hc6 hc6Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.bot_id = kq7.w1(i).u1(user);
        tLObject.short_name = str26;
        tLMethod.app = tLObject;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.I1;
                final f31 f31Var2 = f31Var;
                if (f31Var2 != null) {
                    f31Var2.b();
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
                    an.h3(new Runnable() {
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
                            TLRPC.TL_wallPaper tL_wallPaper3 = tL_wallPaper2;
                            String str76 = str48;
                            String str77 = str49;
                            String str78 = str50;
                            String str79 = str51;
                            boolean z25 = z18;
                            String str80 = str52;
                            boolean z26 = i12;
                            launchActivity2.C0(i13, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, z24, num5, l5, l6, num6, str71, hashMap3, str72, str73, str74, str75, tL_wallPaper3, str76, str77, str78, str79, z25, str80, z26 ? 1 : 0, i8, str53, str54, str55, null, null, f31Var2, z13, i9, false, i10, i11, null, null, z20, str56, z14, z15, z16, z21, z22, str57, null, z23, null);
                        }
                    });
                    return;
                }
                final TLRPC.TL_messages_botApp tL_messages_botApp = (TLRPC.TL_messages_botApp) tLObject2;
                final hc6 hc6Var2 = hc6Var;
                final TLRPC.User user2 = user;
                final String str58 = str27;
                final boolean z24 = z6;
                final boolean z25 = z5;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        e eVar;
                        String str59 = LaunchActivity.I1;
                        hc6Var2.run();
                        AtomicBoolean atomicBoolean = new AtomicBoolean();
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        m46 m46Var = null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            eVar = (e) w50.g(1, arrayList);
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
                        td6 td6Var = new td6(launchActivity2, eVar, i13, user3, tL_messages_botApp2, atomicBoolean, str60, z26, z27, z28, z29);
                        if (z24) {
                            td6Var.run();
                        } else if (tL_messages_botApp2.inactive && z25) {
                            eq3 eq3Var = new eq3(td6Var, (byte) 22);
                            f31 f31Var3 = f31Var2;
                            if (f31Var3 != null) {
                                m46Var = new m46(f31Var3, (byte) 5);
                            }
                            m4f.a(launchActivity2, eq3Var, m46Var);
                        } else if (!tL_messages_botApp2.request_write_access && !z29) {
                            td6Var.run();
                        } else {
                            dl.m(eVar, atomicBoolean, user3, td6Var);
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
        ofArgb.addUpdateListener(new ee6(this, (byte) 1));
        this.F1.addListener(new dp(this, i, (byte) 5));
        this.F1.setInterpolator(d93.h);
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
