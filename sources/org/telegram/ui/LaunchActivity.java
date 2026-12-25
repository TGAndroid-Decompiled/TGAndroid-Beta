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
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_contacts_importContactToken;
import org.telegram.tlgen.TLMethod_contacts_importNoPaidMessagesToken;
import org.telegram.tlgen.TLMethod_langpack_getStrings;
import org.telegram.tlgen.TLMethod_messages_getBotApp;
import org.telegram.tlgen.TLMethod_messages_getDiscussionMessage;
import org.telegram.tlgen.TLMethod_stories_getPeerStories;
import org.telegram.tlgen.TLMethod_stories_getStoriesByID;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class LaunchActivity extends pj0 implements zw5, r28, yp3 {
    public static final String I1 = UUID.randomUUID().toString();
    public static final Pattern J1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean K1;
    public static int L1;
    public static boolean M1;
    public static LaunchActivity N1;
    public static Pattern O1;
    public static zu P1;
    public static LaunchActivity Q1;
    public c11 A0;
    public ef A1;
    public zx3 B0;
    public ef B1;
    public cf8 C0;
    public boolean C1;
    public long D1;
    public q3c E0;
    public int[] E1;
    public sn0 F0;
    public ValueAnimator F1;
    public myb G1;
    public ef H0;
    public int H1;
    public View I0;
    public ef J0;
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
    public c7c V0;
    public String W;
    public TLRPC.TL_theme W0;
    public CharSequence X;
    public boolean X0;
    public ArrayList Y;
    public ef Y0;
    public ArrayList Z;
    public ArrayList a0;
    public boolean a1;
    public Uri b0;
    public ema b1;
    public String c0;
    public x04 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public ba4 h1;
    public vl i1;
    public fod j1;
    public mg5 k0;
    public boolean k1;
    public ArrayList l0;
    public r05 l1;
    public ArrayList m0;
    public cf6 m1;
    public String n0;
    public df6 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public Dialog p1;
    public eac q0;
    public b71 r0;
    public boolean r1;
    public ActionBarLayout s0;
    public qqa s1;
    public ActionBarLayout t0;
    public qqa t1;
    public ActionBarLayout u0;
    public ef6 v0;
    public le6 v1;
    public FrameLayout w0;
    public fj2 w1;
    public yb1 x0;
    public boolean x1;
    public ff6 y0;
    public ViewGroup y1;
    public af6 z0;
    public final y98 z1;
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
    public final ye6 g1 = new Object();
    public int q1 = -1;
    public boolean u1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.z1 = new y98(this);
        this.H1 = 0;
    }

    public static void D0(k5 k5Var, eq3 eq3Var, CharSequence charSequence, long j, qh7 qh7Var, long j2, boolean z, int i, int i2) {
        boolean z2;
        swa swaVar;
        swa swaVar2;
        int i3 = k5Var.a;
        if (eq3Var != null && (swaVar2 = eq3Var.L2) != null && !swaVar2.n) {
            z2 = false;
        } else {
            z2 = true;
        }
        TLRPC.WebPage webPage = null;
        if (z2 && eq3Var != null && (swaVar = eq3Var.L2) != null) {
            webPage = swaVar.getLoadedWebPage();
        }
        TLRPC.WebPage webPage2 = webPage;
        if (!TextUtils.isEmpty(charSequence)) {
            if (webPage2 == null && z2) {
                epa.Z(k5Var, charSequence, j, j2, z, i, i2);
                return;
            }
            CharSequence G = epa.G(charSequence);
            if (G != null && G.length() != 0) {
                CharSequence[] charSequenceArr = {G};
                epa.B(i3).q0(cpa.b(charSequenceArr[0].toString(), j, qh7Var, qh7Var, webPage2, z2, i57.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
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
            amd b = amd.b(i, j, j, tL_attachMenuBot.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() != null && launchActivity.P().l(b) != null) {
                return;
            }
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(tL_attachMenuBot.bot_id));
            if (b2 == null) {
                I12 = null;
            } else {
                I12 = cq7.w1(i).I1(b2.restriction_reason);
            }
            if (!TextUtils.isEmpty(I12)) {
                cq7.w1(i);
                cq7.l5(I12, R);
                return;
            }
            rz0 rz0Var = new rz0(launchActivity, R.getResourceProvider());
            rz0Var.F0 = false;
            rz0Var.B(z);
            rz0Var.p0 = launchActivity;
            rz0Var.x(R, b);
            rz0Var.show();
        }
    }

    public static void L() {
        r94 r94Var;
        ArrayList<vi0> arrayList;
        org.telegram.ui.ActionBar.e T = T();
        if (T != null) {
            if (T.getParentLayout() instanceof ActionBarLayout) {
                r94Var = ((ActionBarLayout) T.getParentLayout()).v();
            } else {
                r94Var = null;
            }
            if (r94Var != null && (arrayList = r94Var.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    r94Var.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<vi0> arrayList2 = T.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    T.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = rz0.e1.iterator();
            while (it.hasNext()) {
                arrayList3.add((rz0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((rz0) obj).m(true);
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
            return ((ActionBarLayout) ((dx5) y50.g(1, N1.T))).r();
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
            return ((dx5) y50.g(1, N1.T)).getLastFragment();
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
            return ((dx5) y50.g(1, N1.T)).getSafeLastFragment();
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
            return uo6.M0(i, str);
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
                        rk4.g(e, true);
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
        myb mybVar;
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && (decorView = launchActivity.getWindow().getDecorView()) != null) {
            if (Build.VERSION.SDK_INT >= 33 && ((mybVar = launchActivity.G1) == null || ((View) mybVar.a) != decorView)) {
                launchActivity.G1 = new myb(decorView);
            }
            myb mybVar2 = launchActivity.G1;
            if (mybVar2 != null) {
                View view = (View) mybVar2.a;
                ArrayList arrayList = mybVar2.b;
                if (arrayList.size() < 7) {
                    float max = (Math.max(Math.max(hgf.a(0.0f, 0.0f, f, f2), hgf.a(view.getWidth(), 0.0f, f, f2)), Math.max(hgf.a(0.0f, view.getHeight(), f, f2), hgf.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (cn.p * 1200.0f);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                    lyb lybVar = new lyb(f, f2, f3);
                    ofFloat.addUpdateListener(new snb(mybVar2, lybVar, (byte) 1));
                    ofFloat.addListener(new fg8(mybVar2, lybVar, (byte) 21));
                    ofFloat.setInterpolator(k93.g);
                    ofFloat.setDuration(max * 1000.0f);
                    arrayList.add(lybVar);
                    mybVar2.i();
                    ofFloat.start();
                }
            }
        }
    }

    public static gf6 d0() {
        LaunchActivity launchActivity = N1;
        if (launchActivity != null) {
            return new gf6(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        hk0 hk0Var;
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = e41.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        kk0 e = kk0.e();
        String str = e.a;
        if (str != null && (i = e.b) != 0) {
            hk0Var = new hk0(str, i, e.c);
        } else {
            hk0Var = null;
        }
        boolean z3 = this.u1;
        this.u1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        jn7 jn7Var = new jn7(this, z3, hk0Var, (byte) 28);
        ((ApplicationLoaderImpl) aVar).getClass();
        kk0.e().a(jn7Var, z);
    }

    public final int A0(final int i, final mc6 mc6Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final TLRPC.Chat chat, final Runnable runnable, final String str, final int i2, final int i3) {
        int longValue;
        if (chat == null) {
            return 0;
        }
        final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage = new TLMethod_messages_getDiscussionMessage();
        tLMethod_messages_getDiscussionMessage.peer = cq7.p1(chat);
        if (num2 != null) {
            longValue = num.intValue();
        } else {
            longValue = (int) l.longValue();
        }
        tLMethod_messages_getDiscussionMessage.msg_id = longValue;
        return ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getDiscussionMessage, new RequestDelegate() {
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
                final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage2 = tLMethod_messages_getDiscussionMessage;
                final mc6 mc6Var2 = mc6Var;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd6.run():void");
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.S == yuc.w0 && this.s1 != null) {
            return;
        }
        qqa qqaVar = this.s1;
        if (qqaVar != null) {
            qqaVar.a();
            this.s1 = null;
        }
        int i = yuc.w0;
        this.S = i;
        qqa qqaVar2 = new qqa(v28.f(i), this);
        qqaVar2.b(v28.t3);
        qqaVar2.b(v28.J2);
        qqaVar2.b(v28.l0);
        qqaVar2.b(v28.f5);
        qqaVar2.b(v28.V1);
        qqaVar2.b(v28.O0);
        qqaVar2.b(v28.h3);
        qqaVar2.b(v28.i3);
        qqaVar2.b(v28.j3);
        qqaVar2.b(v28.T0);
        qqaVar2.b(v28.e1);
        qqaVar2.b(v28.P);
        qqaVar2.b(v28.P0);
        qqaVar2.b(v28.a2);
        qqaVar2.b(v28.b2);
        qqaVar2.b(v28.x1);
        qqaVar2.b(v28.x2);
        qqaVar2.b(v28.z1);
        qqaVar2.b(v28.r5);
        qqaVar2.b(v28.o5);
        qqaVar2.b(v28.A5);
        qqaVar2.b(v28.Z5);
        this.s1 = qqaVar2;
    }

    public final void B0(android.net.Uri r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.B0(android.net.Uri):void");
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            r05 r05Var = this.l1;
            if (r05Var == null && xwa.n) {
                r05Var = r05.a(this, this.y0);
                this.l1 = r05Var;
            }
            if (r05Var != null && !xwa.n) {
                r05Var.b();
                this.l1 = null;
            }
        }
    }

    public final void C0(final int r66, final java.lang.String r67, final java.lang.String r68, final java.lang.String r69, final java.lang.String r70, final java.lang.String r71, final java.lang.String r72, final java.lang.String r73, final java.lang.String r74, final java.lang.String r75, final java.lang.String r76, final java.lang.String r77, final java.lang.String r78, final boolean r79, final java.lang.Integer r80, final java.lang.Long r81, final java.lang.Long r82, final java.lang.Integer r83, final java.lang.String r84, final java.util.HashMap r85, final java.lang.String r86, final java.lang.String r87, final java.lang.String r88, final java.lang.String r89, final org.telegram.tgnet.TLRPC.TL_wallPaper r90, final java.lang.String r91, final java.lang.String r92, final java.lang.String r93, final java.lang.String r94, final boolean r95, final java.lang.String r96, final int r97, final int r98, final java.lang.String r99, final java.lang.String r100, final java.lang.String r101, final java.lang.String r102, final java.lang.String r103, final defpackage.j31 r104, final boolean r105, final int r106, final boolean r107, final int r108, final int r109, final java.lang.String r110, final java.lang.String r111, final boolean r112, final java.lang.String r113, final boolean r114, final boolean r115, final boolean r116, final boolean r117, final boolean r118, final java.lang.String r119, final java.lang.Integer r120, final boolean r121, final byte[] r122) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.C0(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.String, java.util.HashMap, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$TL_wallPaper, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, j31, boolean, int, boolean, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.String, java.lang.Integer, boolean, byte[]):void");
    }

    public final void D(int i) {
        Q1 = this;
        Set set = n90.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - xwa.F) >= 86400) {
            xwa.F = currentTimeMillis;
            Utilities.f.b(new cf(currentTimeMillis, mk4.k(4), (byte) 6));
        }
        if (e41.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - xwa.G) >= 3600) {
                xwa.G = currentTimeMillis2;
                Utilities.f.b(new az0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT >= 26 && i == 0) || this.C1) {
            return;
        }
        Utilities.e.c(new iz1(this, i, (byte) 2), 2000L);
    }

    public final void E0(int i) {
        this.B0.setInternalNavigationBarColor(i);
        u01 P = P();
        if (P != null) {
            P.setNavigationBarColor(i);
        }
    }

    public final void F() {
        int i;
        boolean z;
        if (cn.S1() && this.u0 != null) {
            Boolean bool = cn.L;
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
            if (!cn.E && (!cn.R1() || getResources().getConfiguration().orientation == 2)) {
                this.Q0 = false;
                List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    while (1 < fragmentStack.size()) {
                        org.telegram.ui.ActionBar.e eVar = fragmentStack.get(1);
                        if (eVar instanceof wx1) {
                            wx1 wx1Var = (wx1) eVar;
                            wx1Var.q5 = true;
                            wx1Var.r5 = true;
                        }
                        eVar.onPause();
                        eVar.onFragmentDestroy();
                        eVar.setParentLayout(null);
                        fragmentStack.remove(eVar);
                        this.u0.b(-1, eVar);
                    }
                    cf8 cf8Var = this.C0;
                    if (cf8Var == null || cf8Var.b.getVisibility() != 0) {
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
                yb1 yb1Var = this.x0;
                if (!this.u0.getFragmentStack().isEmpty()) {
                    i2 = 8;
                }
                yb1Var.setVisibility(i2);
                return;
            }
            this.Q0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = this.u0.getFragmentStack();
            if (!fragmentStack2.isEmpty()) {
                while (fragmentStack2.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar2 = fragmentStack2.get(0);
                    if (eVar2 instanceof wx1) {
                        wx1 wx1Var2 = (wx1) eVar2;
                        wx1Var2.q5 = true;
                        wx1Var2.r5 = true;
                    }
                    eVar2.onPause();
                    eVar2.onFragmentDestroy();
                    eVar2.setParentLayout(null);
                    fragmentStack2.remove(eVar2);
                    this.s0.b(-1, eVar2);
                }
                cf8 cf8Var2 = this.C0;
                if (cf8Var2 == null || cf8Var2.b.getVisibility() != 0) {
                    this.s0.W(true, true);
                }
            }
            this.u0.getView().setVisibility(8);
            yb1 yb1Var2 = this.x0;
            if (!this.s0.getFragmentStack().isEmpty()) {
                i2 = 8;
            }
            yb1Var2.setVisibility(i2);
        }
    }

    public final void F0() {
        ViewGroup view;
        int i;
        int indexOfChild = this.B0.indexOfChild(this.v0);
        zx3 zx3Var = this.B0;
        if (indexOfChild != -1) {
            view = this.v0;
        } else {
            view = this.s0.getView();
        }
        int indexOfChild2 = zx3Var.indexOfChild(view);
        if (indexOfChild2 != -1) {
            this.B0.removeViewAt(indexOfChild2);
        }
        if (cn.S1()) {
            getWindow().setSoftInputMode(16);
            ef6 ef6Var = new ef6(this, this);
            this.v0 = ef6Var;
            zx3 zx3Var2 = this.B0;
            if (indexOfChild2 != -1) {
                zx3Var2.addView(ef6Var, indexOfChild2, eff.c(-1.0f, -1));
            } else {
                zx3Var2.addView(ef6Var, eff.c(-1.0f, -1));
            }
            yb1 yb1Var = new yb1(this, null);
            this.x0 = yb1Var;
            yb1Var.setOccupyStatusBar(false);
            this.x0.O(d7c.q0());
            this.v0.addView(this.x0, eff.w(-1, -1));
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
            this.w0.setOnClickListener(new q30((byte) 9));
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
            zx3 zx3Var3 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild2 != -1) {
                zx3Var3.addView(actionBarLayout3.getView(), indexOfChild2, new ViewGroup.LayoutParams(-1, -1));
            } else {
                zx3Var3.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        y9f.a(this, xwa.t1, false);
    }

    public final void G() {
        boolean z;
        org.telegram.ui.ActionBar.e pw6Var;
        ActionBarLayout actionBarLayout;
        if (this.s0 != null && !this.o1 && yuc.h(this.S).o()) {
            boolean z2 = k3b.n(this.S).a;
            List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
            if (!fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof e3b)) {
                z = true;
            } else {
                z = false;
            }
            if (!z && cn.S1() && (actionBarLayout = this.t0) != null) {
                List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
                if (fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof e3b)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z2 != z) {
                if (cn.S1()) {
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
                    pw6Var = new org.telegram.ui.ActionBar.e(null);
                } else {
                    pw6Var = new pw6();
                }
                actionBarLayout2.b(-3, pw6Var);
                this.s0.W(true, true);
                if (cn.S1()) {
                    this.t0.W(true, true);
                    this.u0.W(true, true);
                }
            }
        }
    }

    public final ef G0(AlertDialog$Builder alertDialog$Builder) {
        try {
            ef o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new ch(this, o, (byte) 10));
            this.G0.add(o);
            return o;
        } catch (Exception e) {
            rk4.g(e, true);
            return null;
        }
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        org.telegram.ui.ActionBar.e eVar;
        int v0;
        ux1 ux1Var;
        boolean z4;
        ArrayList arrayList = this.h0;
        boolean z5 = true;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) y50.g(1, arrayList);
        } else {
            eVar = null;
        }
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            if (arrayList.size() > 1) {
                eVar = (org.telegram.ui.ActionBar.e) y50.g(2, arrayList);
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
                        vi0 lastSheet = actionBarLayout.v().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.f();
                        }
                    } else {
                        ArrayList<vi0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            vi0 vi0Var = (vi0) y50.g(1, eVar.sheetsStack);
                            if (vi0Var.s()) {
                                z4 = vi0Var.f();
                            }
                        }
                    }
                }
            } else {
                z4 = mr2.h(d7c.v0(null, d7c.m8, true)) > 0.699999988079071d;
            }
            cn.o3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            if (eVar != null && z) {
                v0 = eVar.getNavigationBarColor();
            } else {
                v0 = d7c.v0(null, d7c.U6, true);
            }
            if (eVar instanceof wx1) {
                wx1 wx1Var = (wx1) eVar;
                if (!wx1Var.Nc || (wx1Var.w.s != 1 && ((ux1Var = wx1Var.Ma) == null || !ux1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (P() != null && P().L > 0) {
                c = 0;
            }
            if (this.s0.v() != null) {
                r94 v = this.s0.v();
                if (v.sheetsStack != null) {
                    for (int i = 0; i < v.sheetsStack.size(); i++) {
                        vi0 vi0Var2 = v.sheetsStack.get(i);
                        if (vi0Var2.x()) {
                            v0 = vi0Var2.e(v0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = rz0.e1.iterator();
            while (it.hasNext()) {
                v0 = ((rz0) it.next()).e(v0);
                c = 0;
            }
            E0(v0);
            if ((c != 0 || cn.B(v0) < 0.721f) && c != 1) {
                z5 = false;
            }
            cn.l3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    public final void I(boolean z) {
        dh2 dh2Var;
        long j;
        boolean z2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z3 = false;
        if (sharedInstance != null && (dh2Var = sharedInstance.groupCall) != null) {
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
                j = yuc.h(this.S).n;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.d.f(j);
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && groupCallParticipant.raise_hand_rating != 0) {
                z3 = true;
            }
            this.p0 = z3;
            if (!z && z4 && !z3 && !z2 && ul5.r5 == null) {
                O0(38);
                return;
            }
            return;
        }
        this.p0 = false;
    }

    public final void I0(x15 x15Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.i0;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) y50.g(1, arrayList);
        } else {
            ArrayList arrayList2 = this.j0;
            if (!arrayList2.isEmpty()) {
                eVar = (org.telegram.ui.ActionBar.e) y50.g(1, arrayList2);
            } else {
                ArrayList arrayList3 = this.h0;
                if (!arrayList3.isEmpty()) {
                    eVar = (org.telegram.ui.ActionBar.e) y50.g(1, arrayList3);
                } else {
                    eVar = null;
                }
            }
        }
        if (b61.a(eVar)) {
            x15Var.a(b61.b0(eVar)).j();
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
        ro6 ro6Var;
        if (yuc.h(this.S).o()) {
            try {
                if (!this.K0 && !org.telegram.messenger.a.x) {
                    String string = cq7.g1().getString("language_showed2", "");
                    final String str3 = cq7.w1(this.S).y3;
                    if (string.equals(str3)) {
                        if (e41.a) {
                            rk4.b("alert already showed for ".concat(string));
                            return;
                        }
                        return;
                    }
                    final ro6[] ro6VarArr = new ro6[2];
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
                        if (i < uo6.D0().J.size()) {
                            try {
                                ro6 ro6Var2 = (ro6) uo6.D0().J.get(i);
                                b = b2;
                                z2 = true;
                                z2 = true;
                                try {
                                    if (ro6Var2.c.equals("en")) {
                                        ro6VarArr[b] = ro6Var2;
                                    }
                                    if (ro6Var2.c.replace("_", "-").equals(str3) || ro6Var2.c.equals(str) || ro6Var2.c.equals(str2)) {
                                        ro6VarArr[1] = ro6Var2;
                                    }
                                    if (ro6VarArr[b] != null && ro6VarArr[1] != null) {
                                        break;
                                    }
                                    i++;
                                    b2 = b;
                                } catch (Exception e) {
                                    e = e;
                                    z = z2;
                                    rk4.g(e, z);
                                    return;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z2 = true;
                                z = z2;
                                rk4.g(e, z);
                                return;
                            }
                        } else {
                            b = b2;
                            z2 = true;
                            break;
                        }
                    }
                    ro6 ro6Var3 = ro6VarArr[b];
                    if (ro6Var3 != null && (ro6Var = ro6VarArr[z2 ? 1 : 0]) != null && ro6Var3 != ro6Var) {
                        if (e41.a) {
                            rk4.b("show lang alert for " + ro6VarArr[b].b() + " and " + ro6VarArr[z2 ? 1 : 0].b());
                        }
                        this.L0 = null;
                        this.M0 = null;
                        boolean z3 = z2 ? 1 : 0;
                        this.K0 = z3;
                        TLMethod_langpack_getStrings tLMethod_langpack_getStrings = new TLMethod_langpack_getStrings();
                        tLMethod_langpack_getStrings.lang_pack = "android";
                        tLMethod_langpack_getStrings.lang_code = ro6VarArr[z3 ? 1 : 0].c();
                        tLMethod_langpack_getStrings.keys.add("English");
                        tLMethod_langpack_getStrings.keys.add("ChooseYourLanguage");
                        tLMethod_langpack_getStrings.keys.add("ChooseYourLanguageOther");
                        tLMethod_langpack_getStrings.keys.add("ChangeLanguageLater");
                        final byte b3 = b;
                        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_langpack_getStrings, new RequestDelegate(this) {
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
                                        final ro6[] ro6VarArr2 = ro6VarArr;
                                        final String str5 = str3;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str6 = str5;
                                                ro6[] ro6VarArr3 = ro6VarArr2;
                                                HashMap hashMap2 = hashMap;
                                                LaunchActivity launchActivity2 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str7 = LaunchActivity.I1;
                                                        launchActivity2.M0 = hashMap2;
                                                        if (launchActivity2.L0 != null) {
                                                            launchActivity2.K0(ro6VarArr3[1], ro6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity2.L0 = hashMap2;
                                                        if (launchActivity2.M0 != null) {
                                                            launchActivity2.K0(ro6VarArr3[1], ro6VarArr3[0], str6);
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
                                        final ro6[] ro6VarArr3 = ro6VarArr;
                                        final String str7 = str3;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                ro6[] ro6VarArr32 = ro6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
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
                        TLMethod_langpack_getStrings tLMethod_langpack_getStrings2 = new TLMethod_langpack_getStrings();
                        tLMethod_langpack_getStrings2.lang_pack = "android";
                        tLMethod_langpack_getStrings2.lang_code = ro6VarArr[b3].c();
                        tLMethod_langpack_getStrings2.keys.add("English");
                        tLMethod_langpack_getStrings2.keys.add("ChooseYourLanguage");
                        tLMethod_langpack_getStrings2.keys.add("ChooseYourLanguageOther");
                        tLMethod_langpack_getStrings2.keys.add("ChangeLanguageLater");
                        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_langpack_getStrings2, new RequestDelegate(this) {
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
                                        final ro6[] ro6VarArr2 = ro6VarArr;
                                        final String str5 = str3;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str5;
                                                ro6[] ro6VarArr32 = ro6VarArr2;
                                                HashMap hashMap22 = hashMap;
                                                LaunchActivity launchActivity22 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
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
                                        final ro6[] ro6VarArr3 = ro6VarArr;
                                        final String str7 = str3;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                ro6[] ro6VarArr32 = ro6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.I1;
                                                        launchActivity22.M0 = hashMap22;
                                                        if (launchActivity22.L0 != null) {
                                                            launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.I1;
                                                        launchActivity22.L0 = hashMap22;
                                                        if (launchActivity22.M0 != null) {
                                                            launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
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
        if (cn.S1()) {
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

    public final void K0(defpackage.ro6 r18, defpackage.ro6 r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.K0(ro6, ro6, java.lang.String):void");
    }

    public final void L0(boolean z, boolean z2, int i, int i2, hg3 hg3Var) {
        if (this.B0 != null && !isFinishing()) {
            if (this.C0 == null) {
                this.C0 = new cf8(this);
            }
            xwa.v = true;
            int i3 = 0;
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
                PhotoViewer.r0().C(false, true);
            } else if (o.F() && o.u().Z) {
                o.u().l(false, true);
            }
            uub.w();
            qh7 qh7Var = MediaController.x().y0;
            if (qh7Var != null && qh7Var.s4()) {
                MediaController.x().l(true, true, false, false);
            }
            this.C0.show();
            bf8 bf8Var = this.C0.b;
            ArrayList arrayList = this.D0;
            arrayList.isEmpty();
            bf8Var.m(z2, i, i2, new mc6(this, hg3Var, (byte) 5));
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                af8 af8Var = (af8) arrayList.get(i4);
                if (z) {
                    arrayList.size();
                }
                af8Var.m(z2, i, i2, null);
            }
            xwa.A = true;
            mf mfVar = new mf(this, (byte) 4);
            this.C0.b.setDelegate(mfVar);
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((af8) obj).setDelegate(mfVar);
            }
            try {
                t48.n(yuc.w0).Y();
            } catch (Exception e) {
                rk4.g(e, true);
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
        if ((dialog == null || !dialog.isShowing()) && !xwa.A) {
            int i = this.S;
            k3b n = k3b.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T != null && T.getParentActivity() != null && !(T instanceof e3b)) {
                TLRPC.User f = yuc.h(i).f();
                if (f != null && !TextUtils.isEmpty(f.phone)) {
                    str = bxb.k(new StringBuilder("+"), f.phone, an8.g());
                } else {
                    str = "";
                }
                if (n.p() && !this.r1) {
                    this.r1 = true;
                    this.p1 = e3b.j0(T);
                    return;
                }
                int B = n.B();
                if (B == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder.a.V = uo6.M0(2131744865, null);
                    alertDialog$Builder.a.X = cn.W2(uo6.a0(null, null, 2131744866, str));
                    alertDialog$Builder.j(uo6.M0(2131744867, null), new he6(this, i, (byte) 1));
                    alertDialog$Builder.g(uo6.M0(2131744872, null), null);
                    showDialog = T.showDialog(alertDialog$Builder.a);
                    this.p1 = showDialog;
                } else if (B == 1) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder2.a.V = uo6.M0(2131744856, null);
                    alertDialog$Builder2.a.X = uo6.M0(2131744857, null);
                    alertDialog$Builder2.j(uo6.M0(2131744852, null), new i6(T, (byte) 4));
                    alertDialog$Builder2.g(uo6.M0(2131744872, null), null);
                    showDialog = T.showDialog(alertDialog$Builder2.a);
                    this.p1 = showDialog;
                } else {
                    return;
                }
                if (showDialog != null) {
                    n.M = false;
                    n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                    Utilities.d.b(new f3b(n, (byte) 12));
                }
            }
        }
    }

    public final void N0(int i, TLRPC.TL_help_termsOfService tL_help_termsOfService) {
        if (this.E0 == null) {
            final ?? frameLayout = new FrameLayout(this);
            f8c.h(d7c.X5, null, frameLayout);
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(2131231654);
            linearLayout.addView(imageView, eff.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = d7c.A6;
            pl4.w(textView, i2, null, 1, 17.0f);
            textView.setText(uo6.M0(2131746348, null));
            linearLayout.addView(textView, eff.t(-2, -2, 3, 0, 20, 0, 0));
            tj6 tj6Var = new tj6(this, null);
            frameLayout.a = tj6Var;
            f8c.X(tj6Var, i2, null);
            f8c.G(tj6Var, d7c.D6, null);
            tj6Var.setTextSize(1, 15.0f);
            tj6Var.setOnLinkPressListener(new h19(frameLayout, (byte) 1));
            tj6Var.setGravity(51);
            tj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
            linearLayout.addView(tj6Var, eff.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            frameLayout.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            frameLayout.addView(scrollView, eff.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            frameLayout.addView(linearLayout2, eff.e(-1, -2, 80));
            d81 d81Var = new d81(null, this, true);
            d81Var.e();
            d81Var.setRoundRadius(24);
            d81Var.i(uo6.M0(2131751527, null), false, true);
            linearLayout2.addView(d81Var, eff.m(1.0f, 0, 48, 0, 8, 0));
            d81Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    q3c q3cVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = uo6.M0(2131743647, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            alertDialog$Builder.j(uo6.M0(2131751525, null), new o3c(q3cVar, (byte) 0));
                            alertDialog$Builder.g(uo6.M0(2131753710, null), null);
                            efVar.X = uo6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (q3cVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = uo6.M0(2131743427, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                alertDialog$Builder2.j(uo6.M0(2131754259, null), new o3c(q3cVar, (byte) 1));
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                efVar2.X = uo6.a0("TosAgeText", null, 2131743428, uo6.G(q3cVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            q3cVar.a();
                            return;
                    }
                }
            });
            d81 d81Var2 = new d81(null, this, true);
            d81Var2.setRoundRadius(24);
            d81Var2.i(uo6.M0(2131754712, null), false, true);
            linearLayout2.addView(d81Var2, eff.m(1.0f, 0, 48, 8, 0, 0));
            d81Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    q3c q3cVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = uo6.M0(2131743647, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            alertDialog$Builder.j(uo6.M0(2131751525, null), new o3c(q3cVar, (byte) 0));
                            alertDialog$Builder.g(uo6.M0(2131753710, null), null);
                            efVar.X = uo6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (q3cVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = uo6.M0(2131743427, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                alertDialog$Builder2.j(uo6.M0(2131754259, null), new o3c(q3cVar, (byte) 1));
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                efVar2.X = uo6.a0("TosAgeText", null, 2131743428, uo6.G(q3cVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            q3cVar.a();
                            return;
                    }
                }
            });
            View view = new View(this);
            f8c.h(d7c.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            frameLayout.addView(view, layoutParams);
            ov ovVar = new ov((Object) frameLayout, linearLayout2, layoutParams, view, (byte) 26);
            WeakHashMap weakHashMap = b3d.a;
            t2d.i(frameLayout, ovVar);
            this.E0 = frameLayout;
            frameLayout.setAlpha(0.0f);
            this.B0.addView(this.E0, eff.c(-1.0f, -1));
            this.E0.setDelegate(new te6(this));
        }
        TLRPC.TL_help_termsOfService tL_help_termsOfService2 = yuc.h(i).d0;
        if (tL_help_termsOfService2 != tL_help_termsOfService && (tL_help_termsOfService2 == null || !tL_help_termsOfService2.id.data.equals(tL_help_termsOfService.id.data))) {
            yuc.h(i).d0 = tL_help_termsOfService;
            yuc.h(i).u(false);
        }
        q3c q3cVar = this.E0;
        if (q3cVar.getVisibility() != 0) {
            q3cVar.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_termsOfService.text);
        qh7.b(spannableStringBuilder, tL_help_termsOfService.entities, false, false, false, false, 0);
        int M = cn.M(10.0f);
        int M2 = cn.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        g41 g41Var = new g41(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(g41Var, i4, i5, 33);
                    }
                }
            }
        }
        q3cVar.a.setText(spannableStringBuilder);
        q3cVar.c = tL_help_termsOfService;
        q3cVar.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(cn.F).setListener(null).start();
    }

    public final dx5 O() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        if (!arrayList.isEmpty()) {
            return (dx5) y50.g(1, arrayList);
        }
        return actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !this.h0.isEmpty() && sharedInstance.groupCall != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            if (eVar instanceof pw6) {
                eVar = ((pw6) eVar).j0();
            }
            UndoView undoView = null;
            if (eVar instanceof wx1) {
                wx1 wx1Var = (wx1) eVar;
                if (chat != null && wx1Var.a() == (-chat.id)) {
                    chat = null;
                }
                wx1Var.o6();
                undoView = wx1Var.R3;
            } else if (eVar instanceof eq3) {
                undoView = ((eq3) eVar).D3();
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

    public final u01 P() {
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
        Q0(i, new bf5((byte) 22));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        if (bv6.N1(this.S, false).getInt("currentViewNum", 0) != 0) {
            return new bv6();
        }
        return new t46();
    }

    public final void Q0(int i, j45 j45Var) {
        if (i != yuc.w0 && yuc.q(i)) {
            this.o1 = true;
            ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
            yuc.w0 = i;
            yuc.h(0).u(false);
            B();
            v28.e().k(v28.l4, Integer.valueOf(i));
            if (cn.S1()) {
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
            this.s0.b(-3, (pw6) j45Var.l(null));
            this.s0.W(true, true);
            if (cn.S1()) {
                this.t0.W(true, true);
                this.u0.W(true, true);
            }
            if (!org.telegram.messenger.a.x) {
                ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
            }
            if (yuc.h(i).d0 != null) {
                N0(i, yuc.h(i).d0);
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
            ad6 ad6Var = null;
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
                ad6Var = new ad6(this, (byte) 8);
            }
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = ad6Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, ad6Var);
            }
        }
    }

    public final int S() {
        return this.h0.size();
    }

    public final boolean W(android.content.Intent r129, boolean r130, boolean r131, boolean r132, defpackage.j31 r133, boolean r134, boolean r135) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, j31, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, TLRPC.User user, String str, j31 j31Var) {
        cq7 w1 = cq7.w1(i);
        TLMethod_contacts_importNoPaidMessagesToken tLMethod_contacts_importNoPaidMessagesToken = new TLMethod_contacts_importNoPaidMessagesToken();
        tLMethod_contacts_importNoPaidMessagesToken.user_id = w1.u1(user);
        tLMethod_contacts_importNoPaidMessagesToken.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_contacts_importNoPaidMessagesToken, new oc((byte) 0), new hg5(this, j31Var, w1, i, user));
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
            PhotoViewer.r0().H2();
        }
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.a0():void");
    }

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (cn.S1() && actionBarLayout == this.t0) {
            this.u0.W(z, z);
            this.s0.W(z, z);
        }
    }

    public final void c0() {
        dx5[] dx5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            dx5 dx5Var = dx5VarArr[i];
            if (dx5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) dx5Var).C();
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
        fu4 fu4Var = y9f.a;
        if (fu4Var != null) {
            if (fu4Var.s) {
                if (z) {
                    fu4Var.c(false);
                }
            }
            return false;
        }
        cf8 cf8Var = this.C0;
        if (cf8Var != null && cf8Var.b.getVisibility() == 0) {
            if (z) {
                finish();
                return false;
            }
        } else {
            c11 c11Var = this.A0;
            if (c11Var != null && (z2 = c11Var.b0)) {
                if (z && z2) {
                    c11Var.a(false);
                    return false;
                }
            } else {
                ef efVar = uda.L;
                if (efVar != null) {
                    if (z) {
                        efVar.dismiss();
                        uda.L = null;
                        return false;
                    }
                } else if (n13.g0 != null && n13.e().E) {
                    if (z) {
                        n13.e().c();
                        return false;
                    }
                } else if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    if (z) {
                        SecretMediaViewer.d().c(true, false);
                        return false;
                    }
                } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
                    if (z) {
                        PhotoViewer.r0().C(true, false);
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
        x04 x04Var = this.c1;
        if (x04Var != null) {
            cn.r(x04Var);
            this.c1 = null;
        }
        if (!this.U) {
            this.U = true;
            qqa qqaVar = this.s1;
            if (qqaVar != null) {
                qqaVar.a();
                this.s1 = null;
            }
            qqa qqaVar2 = this.t1;
            if (qqaVar2 != null) {
                qqaVar2.a();
                this.t1 = null;
            }
            le6 le6Var = this.v1;
            if (le6Var != null && (hashSet = ml6.n) != null) {
                hashSet.remove(le6Var);
            }
        }
    }

    public final void g0(Intent intent, j31 j31Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, j31Var, true, false);
    }

    @Override
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        boolean z;
        if (cn.S1()) {
            boolean z2 = eVar instanceof eq3;
            if (!z2 && !(eVar instanceof pw6)) {
                if ((eVar instanceof wx1) && !((wx1) eVar).c8()) {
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
                                if (yuc.h(i).o()) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if ((eVar instanceof bv6) && i == -1) {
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
                if (z && z2 && !((eq3) eVar).R3()) {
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
            if (e41.a) {
                rk4.b("cancel lockRunnable onPasscodePause");
            }
            cn.r(this.c1);
            this.c1 = null;
        }
        if (xwa.q.length() != 0) {
            xwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            x04 x04Var = new x04(this, (byte) 21);
            this.c1 = x04Var;
            if (xwa.v) {
                cn.h3(x04Var, 1000L);
                if (e41.a) {
                    rk4.b("schedule app lock in 1000");
                }
            } else if (xwa.w != 0) {
                if (e41.a) {
                    rk4.b("schedule app lock in " + ((xwa.w * 1000) + 1000));
                }
                cn.h3(this.c1, (xwa.w * 1000) + 1000);
            }
        } else {
            xwa.z = 0;
        }
        xwa.z();
    }

    public final void i0() {
        if (this.c1 != null) {
            if (e41.a) {
                rk4.b("cancel lockRunnable onPasscodeResume");
            }
            cn.r(this.c1);
            this.c1 = null;
        }
        if (cn.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (xwa.z != 0) {
            xwa.z = 0;
            xwa.z();
            if (e41.a) {
                rk4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    @Override
    public final boolean j() {
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(true, false);
            return true;
        } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer.r0().C(true, false);
            return true;
        } else if (!o.F() || !o.u().Z) {
            return false;
        } else {
            o.u().l(true, false);
            return true;
        }
    }

    public final void j0() {
        ef efVar = this.Y0;
        if (efVar != null) {
            try {
                efVar.dismiss();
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
        if (cn.S1()) {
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
    public final boolean l(org.telegram.ui.ActionBar.ActionBarLayout r13, defpackage.ax5 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.l(org.telegram.ui.ActionBar.ActionBarLayout, ax5):boolean");
    }

    public final void l0(TL_account.Password password) {
        String str;
        bv6 bv6Var = new bv6();
        ad6 ad6Var = new ad6(this, (byte) 3);
        bv6Var.J = (byte) 3;
        bv6Var.a = 12;
        bv6Var.j0 = ad6Var;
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
                valueOf.setSpan(new w5c(obj, 0), indexOf, i, 0);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            ef efVar = alertDialog$Builder.a;
            efVar.V = valueOf;
            efVar.X = uo6.M0(2131751124, null);
            alertDialog$Builder.j(uo6.M0(2131752491, null), new v44(this, bv6Var, (byte) 15));
            k09.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        u0(bv6Var);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num == null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            u0(gjc.O0(this, bundle));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
        tLMethod_channels_getMessages.channel = cq7.w1(this.S).j1(-j);
        tLMethod_channels_getMessages.id.add(cq7.l1(num.intValue()));
        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_channels_getMessages, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.I1;
                cn.g3(new od6(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
            }
        });
    }

    public final void n0(int i, long j, TLRPC.TL_error tL_error) {
        wx1 wx1Var = new wx1(jz6.j(j, "user_id"));
        u0(wx1Var);
        cn.h3(new h56((Object) tL_error, (Object) wx1Var, cq7.w1(i).b2(Long.valueOf(j)), (byte) 8), 300L);
    }

    public final void o0(int i, String str, String str2, j31 j31Var) {
        if (j31Var != null) {
            j31Var.d();
        }
        cq7 w1 = cq7.w1(i);
        TLMethod_contacts_importContactToken tLMethod_contacts_importContactToken = new TLMethod_contacts_importContactToken();
        tLMethod_contacts_importContactToken.token = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_contacts_importContactToken, new zw0(this, j31Var, w1, i, str2, (byte) 5));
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
            if (cn.S1()) {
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
            if (menu != null && !this.s0.q(menu) && cn.S1() && !this.u0.q(menu)) {
                this.t0.q(menu);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.G0 = true;
            if (cn.S1()) {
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
        jm8 currentPeerView;
        pq2 pq2Var;
        VoIPService sharedInstance;
        boolean z = false;
        if (xwa.q.length() != 0 && xwa.z != 0) {
            xwa.z = 0;
            if (e41.a) {
                rk4.b("reset lastPauseTime onActivityResult");
            }
            yuc.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                ul5 ul5Var = ul5.r5;
                if (ul5Var != null) {
                    ul5Var.D();
                }
                f8a f8aVar = f8a.T0;
                if (f8aVar != null) {
                    f8aVar.e();
                }
                cn.h3(new ad6(this, (byte) 5), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        String str = null;
        if (i >= 22336 && i <= 22399) {
            qf5 qf5Var = kbf.b;
            if (qf5Var != null && qf5Var.e == this && qf5Var.f && qf5Var.g == i) {
                if (i2 != -1) {
                    str = "AUTH_CANCELED";
                }
                qf5Var.c(str);
            }
        } else if (i == 520) {
            if (i2 == -1 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                VideoCapturerDevice.mediaProjectionPermissionResultData = intent;
                sharedInstance.createCaptureDevice(true);
            }
        } else if (i == 140) {
            pq6 f = pq6.f(this.S);
            if (i2 == -1) {
                z = true;
            }
            Utilities.d.b(new xuc((byte) 25, f, z));
        } else if (i == 521) {
            fj2 fj2Var = this.w1;
            if (fj2Var != null) {
                if (i2 == -1) {
                    z = true;
                }
                fj2Var.a(Boolean.valueOf(z));
                this.w1 = null;
            }
        } else {
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null && (pq2Var = themeEditorView.m) != null) {
                pq2Var.v(i, i2, intent);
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
                                d71 d71Var = currentPeerView.m2;
                                if (d71Var != null) {
                                    d71Var.dismiss();
                                }
                                currentPeerView.U(true);
                            }
                        }
                    } else {
                        currentPeerView.d0();
                        d71 d71Var2 = currentPeerView.m2;
                        if (d71Var2 != null) {
                            d71Var2.s1.F0(i, intent, null);
                        }
                    }
                }
            }
            if (cn.S1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
                ActionBarLayout actionBarLayout3 = this.t0;
                if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
            }
            v28.e().k(v28.l5, Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
    }

    @Override
    public final void onBackPressed() {
        if (e0(true)) {
            if (cn.S1()) {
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
        cn.v(this, configuration);
        this.z1.a();
        cn.v3(getWindow());
        super.onConfigurationChanged(configuration);
        xh3 c = xh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity == null || !cn.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                qu4 qu4Var = ((lu8) arrayList.get(i2)).e;
                if (qu4Var != null) {
                    boolean z = qu4Var.d;
                    if (qu4Var.k != null && !qu4Var.O) {
                        Activity activity = qu4Var.c;
                        cn.v(activity, activity.getResources().getConfiguration());
                        sp4.c = null;
                        sp4.d = null;
                        if (z) {
                            qu4Var.E = 1.0f;
                            i = qu4Var.B;
                            j = qu4Var.C;
                        } else {
                            Point point = cn.q;
                            qu4Var.E = (Math.min(point.x, point.y) - (qu4.n() * 2.0f)) / qu4Var.i();
                            i = (int) (qu4Var.i() * qu4Var.D);
                            iu8 iu8Var = qu4Var.b;
                            int Y = iu8Var.Y();
                            int q0 = iu8Var.q0();
                            if (Y > 0 && q0 > 0) {
                                f = q0 / Y;
                            } else {
                                f = 0.5625f;
                            }
                            j = (int) (((int) (qu4.j(f) * f)) * qu4Var.D);
                        }
                        if (qu4Var.B != i || qu4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = qu4Var.g;
                            qu4Var.B = i;
                            layoutParams.width = i;
                            qu4Var.C = j;
                            layoutParams.height = j;
                            qu4Var.v();
                        }
                        h8b h8bVar = qu4Var.H;
                        h8bVar.b = qu4Var.F;
                        h8bVar.c = true;
                        h8bVar.m.i = qu4.p(f2, qu4Var.B);
                        qu4Var.H.h();
                        h8b h8bVar2 = qu4Var.I;
                        h8bVar2.b = qu4Var.G;
                        h8bVar2.c = true;
                        h8bVar2.m.i = qu4.e(f3, qu4Var.C);
                        qu4Var.I.h();
                    }
                }
            }
        }
        cn.c3();
        a0();
        F();
        cn.g3(new ad6(this, (byte) 6));
        l24 l24Var = l24.Q1;
        if (l24Var != null) {
            l24Var.W(configuration);
        }
        bq0 bq0Var = bq0.n1;
        if (bq0Var != null) {
            bq0Var.W(configuration);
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
                rk4.g(e, true);
            }
        }
        if (d7c.o == 3) {
            d7c.B(false);
        }
    }

    @Override
    public final void onCreate(android.os.Bundle r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.onCreate(android.os.Bundle):void");
    }

    @Override
    public final void onDestroy() {
        r05 r05Var;
        ArrayList arrayList;
        ff6 ff6Var;
        qf5 qf5Var = kbf.b;
        if (qf5Var != null && qf5Var.e == this) {
            qf5Var.c("AUTH_CANCELED");
            kbf.b.e();
        }
        xh3 c = xh3.c();
        ArrayList arrayList2 = (ArrayList) c.c;
        if (((LaunchActivity) c.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((lu8) arrayList2.get(size)).b();
            }
            ((c0c) c.e).c();
            c.f = null;
            ((ArrayList) c.d).clear();
        }
        int i = 0;
        K1 = false;
        L1--;
        vl vlVar = this.i1;
        if (vlVar != null) {
            unregisterReceiver(vlVar);
            this.i1 = null;
        }
        if (L1 == 0) {
            if (PhotoViewer.p9 != null) {
                PhotoViewer.p9.M();
            }
            if (PhotoViewer.D0()) {
                PhotoViewer.r0().M();
            }
            if (SecretMediaViewer.e()) {
                SecretMediaViewer d = SecretMediaViewer.d();
                Runnable runnable = d.r1;
                if (runnable != null) {
                    runnable.run();
                    d.r1 = null;
                }
                gf6 gf6Var = d.n1;
                if (gf6Var != null) {
                    gf6Var.a();
                    d.n1 = null;
                }
                v28.f(d.a).n(d, v28.v);
                v28.f(d.a).n(d, v28.n0);
                v28.f(d.a).n(d, v28.k0);
                d.s = false;
                d.P = null;
                vz5 vz5Var = d.k0;
                if (vz5Var != null) {
                    vz5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (ff6Var = d.d) != null) {
                    try {
                        if (ff6Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (o.F()) {
                o.u().q();
            }
            if (n13.g0 != null) {
                n13 e2 = n13.e();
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
                        rk4.g(e3, true);
                    }
                    n13.g0 = null;
                    v28.e().k(v28.m1, 8);
                }
            }
            ul5 ul5Var = ul5.r5;
            if (ul5Var != null) {
                ul5Var.D();
            }
            f8a f8aVar = f8a.T0;
            if (f8aVar != null) {
                f8aVar.e();
            }
            int i2 = d7c.a;
            l24 l24Var = l24.Q1;
            if (l24Var != null) {
                l24Var.A0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            fu4 fu4Var = y9f.a;
            if (fu4Var != null) {
                fu4Var.e.edit().putFloat("x", (float) fu4Var.c.m.i).putFloat("y", (float) fu4Var.d.m.i).commit();
            }
            y9f.a = null;
            SparseArray sparseArray = rn.r;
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
                rk4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            rk4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        u51.h(this.y0);
        VideoAds.dropCache();
        K();
        super.onDestroy();
        f0();
        ba4 ba4Var = this.h1;
        if (ba4Var != null) {
            ba4Var.h();
        }
        if (i3 >= 24 && (r05Var = this.l1) != null) {
            r05Var.b();
        }
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !xwa.A) {
            if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (o.F() && o.u().Z) {
                return super.onKeyUp(i, keyEvent);
            }
            if (cn.S1()) {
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
            if (cn.S1()) {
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
        cn.E = z;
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
        qu4 qu4Var;
        mu8 mu8Var;
        super.onPause();
        M1 = false;
        gnd.q(true);
        xh3 c = xh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.b = false;
            c0c c0cVar = (c0c) c.e;
            LaunchActivity launchActivity = c0cVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && c0cVar.f == null && c0cVar.e != null && cn.J1(launchActivity)) {
                c0cVar.i(c0cVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                lu8 lu8Var = (lu8) arrayList.get(i);
                if (lu8Var.c == 1 && (qu4Var = lu8Var.e) != null && !qu4Var.h && (mu8Var = qu4Var.m) != null && qu4Var.o != null && mu8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = qu4Var.m.getBitmap();
                        if (bitmap != null) {
                            qu4Var.o.setImageBitmap(bitmap);
                            qu4Var.o.setVisibility(0);
                            qu4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        rk4.g(th, true);
                    }
                }
            }
        }
        v28.e().k(v28.l1, 4096);
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new az0(this.S, (byte) 5));
        h0();
        this.s0.M();
        if (cn.S1()) {
            ActionBarLayout actionBarLayout = this.u0;
            if (actionBarLayout != null) {
                actionBarLayout.M();
            }
            ActionBarLayout actionBarLayout2 = this.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.M();
            }
        }
        cf8 cf8Var = this.C0;
        if (cf8Var != null) {
            cf8Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((af8) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer r0 = PhotoViewer.r0();
            if (r0.n2 != null) {
                r0.C(false, false);
            } else {
                a1d a1dVar = r0.J2;
                if (a1dVar != null && r0.c3) {
                    a1dVar.r0(cn.J1(r0.H));
                }
            }
        }
        uub uubVar = uub.K2;
        if (uubVar != null) {
            uubVar.u(false);
            kub kubVar = uubVar.g1;
            if (kubVar != null) {
                kubVar.f.u();
            }
            jub jubVar = uubVar.b1;
            if (jubVar != null) {
                jubVar.x(0, true);
            }
        }
        z6d.a(this);
        h6d h6dVar = h6d.p1;
        if (h6dVar != null) {
            boolean isInteractive = ((PowerManager) h6dVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(h6dVar.b);
            if (!canDrawOverlays && !mjf.a(h6dVar.b)) {
                z = false;
            } else {
                z = true;
            }
            if (h6dVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = h6d.p1.x0.getMeasuredHeight();
                h6d h6dVar2 = h6d.p1;
                z6d.f(h6dVar2.b, h6dVar2.a, h6dVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = h6d.p1.u0;
                if (windowInsets != null) {
                    z6d.Z = windowInsets.getSystemWindowInsetTop();
                    h6d.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (h6dVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (z6d.d() != null) {
                z6d.d().e();
            }
        } else if (z6d.d() != null) {
            z6d.d().e();
        }
        HashMap hashMap = y7b.n;
        if (hashMap != null) {
            for (y7b y7bVar : hashMap.values()) {
                x7b x7bVar = y7bVar.f;
                if (x7bVar != null) {
                    x7bVar.b = true;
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
        ((c0c) xh3.c().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((c0c) xh3.c().e).f(pictureInPictureUiState);
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z2 = false;
        if (i == 240) {
            int i2 = this.q1;
            if (i2 >= 0) {
                k3b n = k3b.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z2 = true;
                }
                Utilities.d.b(new mj8((byte) 10, n, z2));
                this.q1 = -1;
            }
        } else if (!w(i, strArr, iArr)) {
        } else {
            org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
            if (this.s0.getFragmentStack().size() != 0) {
                this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            if (cn.S1()) {
                if (this.u0.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
                if (this.t0.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
            }
            h6d.h(iArr, i);
            uub uubVar = uub.K2;
            if (uubVar != null) {
                ab3 ab3Var = uubVar.a;
                Activity activity = uubVar.b;
                if (iArr != null && iArr.length == 1 && iArr[0] == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i == 111) {
                    uubVar.w2 = !z;
                    if (z && uubVar.j0 == 0) {
                        uubVar.E0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            uubVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new dtb(uubVar, (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z) {
                        MediaController.M();
                        uubVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ab3Var, activity);
                        int i3 = d7c.F5;
                        alertDialog$Builder.l(2131624139, 72, d7c.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.X = cn.W2(uo6.M0(2131746864, null));
                        alertDialog$Builder.j(uo6.M0(2131746865, null), new ktb(uubVar, (byte) 1));
                        alertDialog$Builder.g(uo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ab3Var, activity);
                        int i4 = d7c.F5;
                        alertDialog$Builder2.l(2131624137, 72, d7c.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.X = cn.W2(uo6.M0(2131746874, null));
                        alertDialog$Builder2.j(uo6.M0(2131746865, null), new ktb(uubVar, (byte) 3));
                        alertDialog$Builder2.g(uo6.M0(2131751695, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ab3Var, activity);
                        int i5 = d7c.F5;
                        alertDialog$Builder3.l(2131624139, 72, d7c.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.X = cn.W2(uo6.M0(2131746878, null));
                        alertDialog$Builder3.j(uo6.M0(2131746865, null), new ktb(uubVar, (byte) 6));
                        alertDialog$Builder3.g(uo6.M0(2131751695, null), null);
                        alertDialog$Builder3.a.show();
                    } else {
                        l53 l53Var = uubVar.C2;
                        if (l53Var != null) {
                            l53Var.run();
                        }
                    }
                    uubVar.C2 = null;
                }
            }
            v28.e().k(v28.m5, Integer.valueOf(i), strArr, iArr);
            if (this.e1.get(i, -1) >= 0) {
                int i6 = this.e1.get(i, -1);
                this.e1.delete(i);
                v28.e().k(v28.x5, Integer.valueOf(i6));
            }
            v28.e().k(v28.y5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        dr9 dr9Var;
        int i;
        boolean z;
        LaunchActivity launchActivity;
        super.onResume();
        gnd.q(false);
        M1 = true;
        xh3 c = xh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        ArrayList arrayList2 = (ArrayList) c.d;
        if (this == ((LaunchActivity) c.f)) {
            c.b = true;
            c0c c0cVar = (c0c) c.e;
            if (c0cVar.f != null && (launchActivity = c0cVar.b) != null && !cn.J1(launchActivity)) {
                c0cVar.d();
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                lu8 lu8Var = (lu8) arrayList.get(i2);
                qu4 qu4Var = lu8Var.e;
                if (qu4Var != null && lu8Var.c == 1 && qu4Var.i && !qu4Var.O) {
                    if (!qu4Var.d && qu4Var.b.y() && Settings.canDrawOverlays(qu4Var.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != qu4Var.h) {
                        qu4Var.m();
                        qu4Var.a();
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
        if (d7c.o == 3) {
            d7c.B(false);
        }
        pq6[] pq6VarArr = pq6.S;
        int i4 = 0;
        while (true) {
            if (i4 >= 4) {
                break;
            }
            if (yuc.h(i4).o() && !pq6.f(i4).M.isEmpty()) {
                pq6.q();
                break;
            }
            i4++;
        }
        I(true);
        v28.e().k(v28.m1, 4096);
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.y1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        cq7.w1(this.S).n5(null);
        J0();
        Utilities.d.b(new vs3((byte) 20));
        D(0);
        v35 v35Var = v35.n;
        if (v35Var != null) {
            n11 n11Var = v35Var.l;
            if (v35Var.e) {
                cn.r(v35Var.k);
                if (!v35Var.i && n11Var.a < 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                n11Var.a = -1L;
                v35Var.i = false;
                v35Var.d(i, 0);
            }
        }
        i0();
        cf8 cf8Var = this.C0;
        if (cf8Var != null && cf8Var.b.getVisibility() == 0) {
            this.s0.m();
            if (cn.S1()) {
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
                ((af8) obj2).l();
            }
        } else {
            this.s0.N();
            if (cn.S1()) {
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
        if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer r0 = PhotoViewer.r0();
            ys8 ys8Var = r0.i0;
            if (ys8Var != null) {
                ys8Var.invalidate();
                cn.h3(new pr7(r0, 0, (byte) 9), 100L);
            }
            a1d a1dVar = r0.J2;
            if (a1dVar != null) {
                a1dVar.o0(a1dVar.S() + 1);
                if (r0.c3) {
                    r0.J2.r0(true);
                }
            }
            fs8 fs8Var = r0.P1;
            if (fs8Var != null && (dr9Var = fs8Var.A0.d) != null) {
                dr9Var.postRunnable(dr9Var.x);
            }
        }
        uub uubVar = uub.K2;
        if (uubVar != null) {
            uubVar.P();
        }
        G();
        if (yuc.h(yuc.w0).d0 != null) {
            int i6 = yuc.w0;
            N0(i6, yuc.h(i6).d0);
        } else {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = xwa.f1;
            if (tL_help_appUpdate != null && tL_help_appUpdate.can_not_skip) {
                int i7 = yuc.w0;
                if (this.F0 == null) {
                    ?? frameLayout = new FrameLayout(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = d7c.X5;
                    frameLayout.x = new GradientDrawable(orientation, new int[]{d7c.v0(null, i8, false), 0});
                    frameLayout.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{d7c.v0(null, i8, false), 0});
                    f8c.h(i8, null, frameLayout);
                    int i9 = (int) (cn.m / cn.p);
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, cn.M(176.0f) + cn.m));
                    ?? imageView = new ImageView(this);
                    imageView.f(2131624187, 108, 108, null);
                    imageView.d();
                    imageView.getAnimatedDrawable().G(1);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setPadding(0, 0, 0, cn.M(14.0f));
                    frameLayout2.addView((View) imageView, eff.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    imageView.setOnClickListener(new rn0(frameLayout));
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    frameLayout.f = scrollView;
                    cn.y3(scrollView, d7c.v0(null, d7c.m8, false));
                    scrollView.setPadding(0, cn.M(16.0f), 0, cn.M(16.0f));
                    scrollView.setClipToPadding(false);
                    frameLayout.addView(scrollView, eff.d(-1, -1.0f, 51, 27.0f, i9 + 178, 27.0f, 130.0f));
                    scrollView.addView(frameLayout3);
                    TextView textView = new TextView(this);
                    int i10 = d7c.A6;
                    f8c.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(cn.o());
                    textView.setText(uo6.M0(2131743265, null));
                    frameLayout3.addView(textView, eff.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    frameLayout.a = textView2;
                    f8c.X(textView2, i10, null);
                    f8c.G(textView2, d7c.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new ym((byte) 0));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                    frameLayout3.addView(textView2, eff.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    me meVar = new me(this, (byte) 3);
                    frameLayout.d = meVar;
                    meVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    meVar.setBackgroundDrawable(v6c.f(d7c.xi, 4.0f));
                    meVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    frameLayout.addView(meVar, eff.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    meVar.setOnClickListener(new rn0(frameLayout, this));
                    TextView textView3 = new TextView(this);
                    frameLayout.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(cn.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    meVar.addView(textView3, eff.e(-2, -2, 17));
                    me meVar2 = new me((byte) 4, this, (Object) frameLayout);
                    frameLayout.c = meVar2;
                    meVar2.setWillNotDraw(false);
                    meVar2.setAlpha(0.0f);
                    meVar2.setScaleX(0.1f);
                    meVar2.setScaleY(0.1f);
                    meVar2.setVisibility(4);
                    aj9 aj9Var = new aj9(meVar2);
                    frameLayout.e = aj9Var;
                    aj9Var.d(null, true, false);
                    aj9Var.o = -1;
                    meVar.addView(meVar2, eff.e(36, 36, 17));
                    this.F0 = frameLayout;
                    this.B0.addView((View) frameLayout, eff.c(-1.0f, -1));
                }
                sn0 sn0Var = this.F0;
                sn0Var.w = 0;
                sn0Var.n = tL_help_appUpdate;
                sn0Var.s = i7;
                TLRPC.Document document = tL_help_appUpdate.document;
                if (document instanceof TLRPC.TL_document) {
                    sn0Var.r = mk4.t(null, document);
                }
                if (sn0Var.getVisibility() != 0) {
                    sn0Var.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_appUpdate.text);
                qh7.b(spannableStringBuilder, tL_help_appUpdate.entities, false, false, false, false, 0);
                sn0Var.a.setText(spannableStringBuilder);
                boolean z2 = tL_help_appUpdate.document instanceof TLRPC.TL_document;
                TextView textView4 = sn0Var.b;
                if (z2) {
                    textView4.setText(uo6.M0(2131743271, null).concat(String.format(Locale.US, " (%1$s)", cn.j0(tL_help_appUpdate.document.size, false, false))));
                } else {
                    textView4.setText(uo6.M0(2131743271, null));
                }
                v28.f(sn0Var.s).b(sn0Var, v28.a2);
                v28.f(sn0Var.s).b(sn0Var, v28.b2);
                v28.f(sn0Var.s).b(sn0Var, v28.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        z6d.a(this);
        h6d h6dVar = h6d.p1;
        if (h6dVar != null) {
            if (z6d.d() != null) {
                z6d.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                h6dVar.y();
            } else if (VoIPService.getSharedState() == null) {
                h6dVar.x0.b();
            }
            h6dVar.M0 = ((KeyguardManager) h6dVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (z6d.d() != null) {
                z6d.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (z6d.d() != null) {
            z6d.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = y7b.n;
        if (hashMap != null) {
            for (y7b y7bVar : hashMap.values()) {
                x7b x7bVar = y7bVar.f;
                if (x7bVar != null) {
                    x7bVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        zu zuVar = P1;
        if (zuVar != null) {
            zuVar.run();
            P1 = null;
        }
        cq7 w1 = cq7.w1(this.S);
        if (!w1.A3.contains("SETUP_LOGIN_EMAIL") && !w1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            return;
        }
        Utilities.d.b(new on7(cq7.w1(this.S), (byte) 10));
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
        qu4 qu4Var;
        super.onStop();
        qf5 qf5Var = kbf.b;
        if (qf5Var != null && qf5Var.e == this && Build.VERSION.SDK_INT < 30) {
            qf5 qf5Var2 = kbf.b;
            if (!qf5Var2.f) {
                qf5Var2.c("AUTH_CANCELED");
                kbf.b.e();
            }
        }
        this.x1 = false;
        xh3 c = xh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.a = false;
            ((c0c) c.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                lu8 lu8Var = (lu8) arrayList.get(i);
                byte b = lu8Var.c;
                iu8 iu8Var = lu8Var.a;
                if (b == 1 && (qu4Var = lu8Var.e) != null && !qu4Var.h && iu8Var.D0()) {
                    iu8Var.a();
                    lu8Var.e();
                }
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer.r0().h1();
        }
        k31.z(this);
        org.telegram.messenger.a.y = true;
        bn5.k(this);
        ul5 ul5Var = ul5.r5;
        if (ul5Var != null) {
            ul5Var.i1();
        }
        f8a f8aVar = f8a.T0;
        if (f8aVar != null) {
            f8aVar.L0 = true;
            f8aVar.v();
        }
    }

    @Override
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override
    public final void onUserLeaveHint() {
        ((c0c) xh3.c().e).g();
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
                ((org.telegram.ui.ActionBar.e) bs1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            l6 l6Var = actionBarLayout.K;
            if (l6Var != null) {
                l6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, j31 j31Var) {
        if (j31Var != null) {
            j31Var.d();
        }
        cq7 w1 = cq7.w1(i);
        w1.e2().a(str, null, new me6((byte) 0, i, this, w1, j31Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        ArrayList arrayList;
        cpb a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i < jArr2.length) {
                TLRPC.User b2 = cq7.w1(this.S).b2(Long.valueOf(jArr2[i]));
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
            uob S1 = cq7.w1(this.S).S1();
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
                    TLRPC.User b22 = cq7.w1(this.S).b2(Long.valueOf(jArr2[i2]));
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
                    i4 = u9e.f(i4, 1, jArr2[i4], arrayList4);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = u9e.f(i4, 1, jArr2[i4], arrayList3);
                }
            }
            if (!arrayList4.isEmpty() && z) {
                cq7 w1 = cq7.w1(this.S);
                int[] iArr = {arrayList4.size()};
                h56 h56Var = new h56(this, iArr, jArr2, (byte) 10);
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    long longValue = ((Long) arrayList4.get(i5)).longValue();
                    TLMethod_stories_getPeerStories tLMethod_stories_getPeerStories = new TLMethod_stories_getPeerStories();
                    TLRPC.InputPeer n1 = w1.n1(longValue);
                    tLMethod_stories_getPeerStories.peer = n1;
                    if (n1 instanceof TLRPC.TL_inputPeerEmpty) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_stories_getPeerStories, new rl7(w1, longValue, h56Var, (byte) 3));
                    }
                }
                return;
            }
            long e = yuc.h(this.S).e();
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                long n = im3.n(((TL_stories.PeerStories) arrayList2.get(i6)).peer);
                if (n != e && !arrayList3.contains(Long.valueOf(n)) && S1.K(n)) {
                    arrayList3.add(Long.valueOf(n));
                }
            }
            if (!arrayList3.isEmpty()) {
                if (R instanceof eq3) {
                    try {
                        a = cpb.a(((eq3) R).I0.h);
                    } catch (Exception unused) {
                    }
                    cpb cpbVar = a;
                    R.getOrCreateStoryViewer().z();
                    R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, cpbVar, false);
                }
                a = null;
                cpb cpbVar2 = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, cpbVar2, false);
            }
        }
    }

    public final void r0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        nob nobVar;
        nob z2;
        qh7 f;
        qh7 f2;
        TL_stories.StoryItem storyItem2;
        uob S1 = cq7.w1(this.S).S1();
        TL_stories.PeerStories x = S1.x(j);
        cpb cpbVar = null;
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
                    if (R instanceof eq3) {
                        try {
                            cpbVar = cpb.a(((eq3) R).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    cpb cpbVar2 = cpbVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().z1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, cpbVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            nob z3 = S1.z(0, -1, j, true);
            if (z3 != null && (f2 = z3.f(i)) != null) {
                storyItem = f2.l;
            } else {
                z3 = null;
            }
            if (storyItem == null && (z2 = S1.z(1, -1, j, true)) != null && (f = z2.f(i)) != null) {
                storyItem = f.l;
                nobVar = z2;
            } else {
                nobVar = z3;
            }
            if (storyItem != null && nobVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof eq3) {
                    try {
                        cpbVar = cpb.a(((eq3) R2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                cpb cpbVar3 = cpbVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().z1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, nobVar, null, cpbVar3, false);
                return;
            }
        }
        TLMethod_stories_getStoriesByID tLMethod_stories_getStoriesByID = new TLMethod_stories_getStoriesByID();
        tLMethod_stories_getStoriesByID.peer = cq7.w1(this.S).n1(j);
        tLMethod_stories_getStoriesByID.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_stories_getStoriesByID, new ke6(this, i, j, z));
    }

    public final void s0(TLRPC.TL_theme tL_theme, TLRPC.TL_wallPaper tL_wallPaper, c7c c7cVar) {
        int i = c7cVar.j0;
        boolean z = false;
        b7c d = c7cVar.d(tL_theme, this.S, 0);
        c7cVar.d0 = c7cVar.c0;
        c7cVar.u(d.a);
        d.s = tL_wallPaper;
        if (i != c7cVar.j0) {
            z = true;
        }
        u0(new y9c(c7cVar, z, 0, false, false));
    }

    @Override
    public final void setRequestedOrientation(int i) {
        cn.g = -10;
        cn.h = -10;
        cn.i = null;
        super.setRequestedOrientation(i);
    }

    @Override
    public final boolean t(defpackage.eq3 r49, java.util.ArrayList r50, final java.lang.CharSequence r51, boolean r52, boolean r53, int r54, final int r55, defpackage.gjc r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t(eq3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, gjc):boolean");
    }

    public final void t0(final int r16, int r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, org.telegram.tgnet.TLRPC.TL_forumTopic r20, final java.lang.Runnable r21, final java.lang.String r22, final java.lang.Integer r23, final byte[] r24, final int r25, final java.util.ArrayList r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t0(int, int, org.telegram.tgnet.TLRPC$Chat, int, org.telegram.tgnet.TLRPC$TL_forumTopic, java.lang.Runnable, java.lang.String, java.lang.Integer, byte[], int, java.util.ArrayList, int):void");
    }

    public final void u0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) O()).S(eVar);
    }

    @Override
    public final boolean v(defpackage.eq3 r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.v(eq3):boolean");
    }

    public final boolean v0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) O()).U(eVar, z, z2);
    }

    public final void w0(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i < arrayList.size()) {
                if (arrayList.get(i) instanceof rz0) {
                    rz0 rz0Var = (rz0) arrayList.get(i);
                    if (rz0Var.isShowing() && rz0Var.M == j) {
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
                r94 v = this.s0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                le6 le6Var = new le6(this, (byte) 0);
                TLRPC.User b2 = cq7.w1(this.S).b2(Long.valueOf(j));
                if (b2 != null) {
                    le6Var.a(b2);
                    return;
                } else {
                    qs7.a0(this.S).a.b(new gj2(this, j, le6Var, (byte) 29));
                    return;
                }
            }
        }
    }

    public final void x0(Long l, mc6 mc6Var, j31 j31Var, dg2 dg2Var) {
        zj1 I0 = cq7.w1(this.S).I0();
        if (j31Var != null) {
            j31Var.d();
        }
        I0.a(l.longValue(), new pg5(this, j31Var, mc6Var, I0, l, dg2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final j31 j31Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final TLRPC.User user, final mc6 mc6Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        TLMethod_messages_getBotApp tLMethod_messages_getBotApp = new TLMethod_messages_getBotApp();
        TLRPC.TL_inputBotAppShortName tL_inputBotAppShortName = new TLRPC.TL_inputBotAppShortName();
        tL_inputBotAppShortName.bot_id = cq7.w1(i).u1(user);
        tL_inputBotAppShortName.short_name = str26;
        tLMethod_messages_getBotApp.app = tL_inputBotAppShortName;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getBotApp, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.I1;
                final j31 j31Var2 = j31Var;
                if (j31Var2 != null) {
                    j31Var2.b();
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
                    cn.g3(new Runnable() {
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
                            launchActivity2.C0(i13, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, z24, num5, l5, l6, num6, str71, hashMap3, str72, str73, str74, str75, tL_wallPaper3, str76, str77, str78, str79, z25, str80, z26 ? 1 : 0, i8, str53, str54, str55, null, null, j31Var2, z13, i9, false, i10, i11, null, null, z20, str56, z14, z15, z16, z21, z22, str57, null, z23, null);
                        }
                    });
                    return;
                }
                final TLRPC.TL_messages_botApp tL_messages_botApp = (TLRPC.TL_messages_botApp) tLObject;
                final mc6 mc6Var2 = mc6Var;
                final TLRPC.User user2 = user;
                final String str58 = str27;
                final boolean z24 = z6;
                final boolean z25 = z5;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        e eVar;
                        String str59 = LaunchActivity.I1;
                        mc6Var2.run();
                        AtomicBoolean atomicBoolean = new AtomicBoolean();
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        q46 q46Var = null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            eVar = (e) y50.g(1, arrayList);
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
                        yd6 yd6Var = new yd6(launchActivity2, eVar, i13, user3, tL_messages_botApp2, atomicBoolean, str60, z26, z27, z28, z29);
                        if (z24) {
                            yd6Var.run();
                        } else if (tL_messages_botApp2.inactive && z25) {
                            jq3 jq3Var = new jq3(yd6Var, (byte) 22);
                            j31 j31Var3 = j31Var2;
                            if (j31Var3 != null) {
                                q46Var = new q46(j31Var3, (byte) 7);
                            }
                            vjd.a(launchActivity2, jq3Var, q46Var);
                        } else if (!tL_messages_botApp2.request_write_access && !z29) {
                            yd6Var.run();
                        } else {
                            el.m(eVar, atomicBoolean, user3, yd6Var);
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
        ofArgb.addUpdateListener(new je6(this, (byte) 1));
        this.F1.addListener(new fp(this, i, (byte) 5));
        this.F1.setInterpolator(k93.h);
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
