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
public class LaunchActivity extends di0 implements pr5, tw7, im3 {
    public static final String G1 = UUID.randomUUID().toString();
    public static final Pattern H1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean I1;
    public static int J1;
    public static boolean K1;
    public static LaunchActivity L1;
    public static Pattern M1;
    public static xt N1;
    public static LaunchActivity O1;
    public boolean A1;
    public cxb B0;
    public long B1;
    public bm0 C0;
    public int[] C1;
    public ValueAnimator D1;
    public de E0;
    public xrb E1;
    public View F0;
    public int F1;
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
    public o0c S0;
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
    public ofa Y0;
    public String Z;
    public gx3 Z0;
    public ArrayList a0;
    public ArrayList b0;
    public Uri c0;
    public int d0;
    public b64 e1;
    public uk f1;
    public yfd g1;
    public ab5 h0;
    public boolean h1;
    public ArrayList i0;
    public sv4 i1;
    public ArrayList j0;
    public f96 j1;
    public String k0;
    public g96 k1;
    public ActionMode l0;
    public boolean l1;
    public boolean m0;
    public Dialog m1;
    public q3c n0;
    public j51 o0;
    public boolean o1;
    public ActionBarLayout p0;
    public xcd p1;
    public ActionBarLayout q0;
    public xcd q1;
    public ActionBarLayout r0;
    public h96 s0;
    public j86 s1;
    public FrameLayout t0;
    public ah2 t1;
    public ha1 u0;
    public boolean u1;
    public kd v0;
    public Runnable v1;
    public d96 w0;
    public ViewGroup w1;
    public lz0 x0;
    public final i48 x1;
    public gu3 y0;
    public de y1;
    public p98 z0;
    public de z1;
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
    public final b96 d1 = new Object();
    public int n1 = -1;
    public boolean r1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.x1 = new i48(this);
        this.F1 = 0;
    }

    public static void D0(k5 k5Var, om3 om3Var, CharSequence charSequence, long j, fc7 fc7Var, long j2, boolean z, int i, int i2) {
        boolean z2;
        cqa cqaVar;
        cqa cqaVar2;
        int i3 = k5Var.a;
        if (om3Var != null && (cqaVar2 = om3Var.I2) != null && !cqaVar2.n) {
            z2 = false;
        } else {
            z2 = true;
        }
        TLRPC.WebPage webPage = null;
        if (z2 && om3Var != null && (cqaVar = om3Var.I2) != null) {
            webPage = cqaVar.getLoadedWebPage();
        }
        TLRPC.WebPage webPage2 = webPage;
        if (!TextUtils.isEmpty(charSequence)) {
            if (webPage2 == null && z2) {
                pia.Z(k5Var, charSequence, j, j2, z, i, i2);
                return;
            }
            CharSequence G = pia.G(charSequence);
            if (G != null && G.length() != 0) {
                CharSequence[] charSequenceArr = {G};
                pia.B(i3).q0(nia.b(charSequenceArr[0].toString(), j, fc7Var, fc7Var, webPage2, z2, uz6.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
            }
        }
    }

    public static void E(int i) {
        LaunchActivity launchActivity = O1;
        if (launchActivity != null) {
            launchActivity.D(i);
        }
    }

    public static void H0(LaunchActivity launchActivity, int i, TLRPC.TL_attachMenuBot tL_attachMenuBot, String str, boolean z) {
        String G12;
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            long j = tL_attachMenuBot.bot_id;
            sdd b = sdd.b(i, j, j, tL_attachMenuBot.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() != null && launchActivity.P().l(b) != null) {
                return;
            }
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(tL_attachMenuBot.bot_id));
            if (Z1 == null) {
                G12 = null;
            } else {
                G12 = pk7.u1(i).G1(Z1.restriction_reason);
            }
            if (!TextUtils.isEmpty(G12)) {
                pk7.u1(i);
                pk7.i5(G12, R);
                return;
            }
            by0 by0Var = new by0(launchActivity, R.getResourceProvider());
            by0Var.C0 = false;
            by0Var.B(z);
            by0Var.m0 = launchActivity;
            by0Var.x(R, b);
            by0Var.show();
        }
    }

    public static void L() {
        r54 r54Var;
        ArrayList<jh0> arrayList;
        org.telegram.ui.ActionBar.e T = T();
        if (T != null) {
            if (T.getParentLayout() instanceof ActionBarLayout) {
                r54Var = ((ActionBarLayout) T.getParentLayout()).u();
            } else {
                r54Var = null;
            }
            if (r54Var != null && (arrayList = r54Var.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    r54Var.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<jh0> arrayList2 = T.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    T.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = by0.b1.iterator();
            while (it.hasNext()) {
                arrayList3.add((by0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((by0) obj).m(true);
            }
        }
    }

    public static org.telegram.ui.ActionBar.e N() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.b0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.T) != null) {
            return actionBarLayout.q();
        }
        LaunchActivity launchActivity = L1;
        if (launchActivity != null && !launchActivity.Q.isEmpty()) {
            return ((ActionBarLayout) ((tr5) o40.h(1, L1.Q))).q();
        }
        LaunchActivity launchActivity2 = L1;
        if (launchActivity2 != null && launchActivity2.O() != null) {
            return ((ActionBarLayout) L1.O()).q();
        }
        return null;
    }

    public static org.telegram.ui.ActionBar.e R() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.b0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.T) != null) {
            return actionBarLayout.getLastFragment();
        }
        LaunchActivity launchActivity = L1;
        if (launchActivity != null && !launchActivity.Q.isEmpty()) {
            return ((tr5) o40.h(1, L1.Q)).getLastFragment();
        }
        LaunchActivity launchActivity2 = L1;
        if (launchActivity2 != null && launchActivity2.O() != null) {
            return L1.O().getLastFragment();
        }
        return null;
    }

    public static org.telegram.ui.ActionBar.e T() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.b0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.T) != null) {
            return actionBarLayout.getSafeLastFragment();
        }
        LaunchActivity launchActivity = L1;
        if (launchActivity != null && !launchActivity.Q.isEmpty()) {
            return ((tr5) o40.h(1, L1.Q)).getSafeLastFragment();
        }
        LaunchActivity launchActivity2 = L1;
        if (launchActivity2 != null && launchActivity2.O() != null) {
            return L1.O().getSafeLastFragment();
        }
        return null;
    }

    public static String U(int i, String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        if (str2 == null) {
            return wi6.M0(i, str);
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
                        zf4.g(e, true);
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
        xrb xrbVar;
        LaunchActivity launchActivity = L1;
        if (launchActivity != null && (decorView = launchActivity.getWindow().getDecorView()) != null) {
            if (Build.VERSION.SDK_INT >= 33 && ((xrbVar = launchActivity.E1) == null || ((View) xrbVar.a) != decorView)) {
                launchActivity.E1 = new xrb(decorView);
            }
            xrb xrbVar2 = launchActivity.E1;
            if (xrbVar2 != null) {
                View view = (View) xrbVar2.a;
                ArrayList arrayList = xrbVar2.b;
                if (arrayList.size() < 7) {
                    float max = (Math.max(Math.max(t7f.a(0.0f, 0.0f, f, f2), t7f.a(view.getWidth(), 0.0f, f, f2)), Math.max(t7f.a(0.0f, view.getHeight(), f, f2), t7f.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (bm.p * 1200.0f);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                    wrb wrbVar = new wrb(f, f2, f3);
                    ofFloat.addUpdateListener(new wgb(xrbVar2, wrbVar, (byte) 1));
                    ofFloat.addListener(new sa8(xrbVar2, wrbVar, (byte) 21));
                    ofFloat.setInterpolator(a73.g);
                    ofFloat.setDuration(max * 1000.0f);
                    arrayList.add(wrbVar);
                    xrbVar2.i();
                    ofFloat.start();
                }
            }
        }
    }

    public static i96 d0() {
        LaunchActivity launchActivity = L1;
        if (launchActivity != null) {
            return new i96(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        vi0 vi0Var;
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = l21.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        yi0 e = yi0.e();
        String str = e.a;
        if (str != null && (i = e.b) != 0) {
            vi0Var = new vi0(str, i, e.c);
        } else {
            vi0Var = null;
        }
        boolean z3 = this.r1;
        this.r1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        vh7 vh7Var = new vh7(this, z3, vi0Var, (byte) 26);
        ((ApplicationLoaderImpl) aVar).getClass();
        yi0.e().a(vh7Var, z);
    }

    public final int A0(final int i, final n86 n86Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final TLRPC.Chat chat, final Runnable runnable, final String str, final int i2, final int i3) {
        int longValue;
        if (chat == null) {
            return 0;
        }
        final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage = new TLMethod_messages_getDiscussionMessage();
        tLMethod_messages_getDiscussionMessage.peer = pk7.n1(chat);
        if (num2 != null) {
            longValue = num.intValue();
        } else {
            longValue = (int) l.longValue();
        }
        tLMethod_messages_getDiscussionMessage.msg_id = longValue;
        return ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getDiscussionMessage, new RequestDelegate() {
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
                final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage2 = tLMethod_messages_getDiscussionMessage;
                final n86 n86Var2 = n86Var;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.e76.run():void");
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.P == znc.t0 && this.p1 != null) {
            return;
        }
        xcd xcdVar = this.p1;
        if (xcdVar != null) {
            xcdVar.a();
            this.p1 = null;
        }
        int i = znc.t0;
        this.P = i;
        xcd xcdVar2 = new xcd(xw7.f(i), this);
        xcdVar2.b(xw7.t3);
        xcdVar2.b(xw7.J2);
        xcdVar2.b(xw7.l0);
        xcdVar2.b(xw7.e5);
        xcdVar2.b(xw7.V1);
        xcdVar2.b(xw7.O0);
        xcdVar2.b(xw7.h3);
        xcdVar2.b(xw7.i3);
        xcdVar2.b(xw7.j3);
        xcdVar2.b(xw7.T0);
        xcdVar2.b(xw7.e1);
        xcdVar2.b(xw7.P);
        xcdVar2.b(xw7.P0);
        xcdVar2.b(xw7.a2);
        xcdVar2.b(xw7.b2);
        xcdVar2.b(xw7.x1);
        xcdVar2.b(xw7.x2);
        xcdVar2.b(xw7.z1);
        xcdVar2.b(xw7.q5);
        xcdVar2.b(xw7.n5);
        xcdVar2.b(xw7.z5);
        xcdVar2.b(xw7.Y5);
        this.p1 = xcdVar2;
    }

    public final void B0(android.net.Uri r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.B0(android.net.Uri):void");
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            sv4 sv4Var = this.i1;
            if (sv4Var == null && hqa.n) {
                sv4Var = sv4.a(this, this.v0);
                this.i1 = sv4Var;
            }
            if (sv4Var != null && !hqa.n) {
                sv4Var.b();
                this.i1 = null;
            }
        }
    }

    public final void C0(final int r66, final java.lang.String r67, final java.lang.String r68, final java.lang.String r69, final java.lang.String r70, final java.lang.String r71, final java.lang.String r72, final java.lang.String r73, final java.lang.String r74, final java.lang.String r75, final java.lang.String r76, final java.lang.String r77, final java.lang.String r78, final boolean r79, final java.lang.Integer r80, final java.lang.Long r81, final java.lang.Long r82, final java.lang.Integer r83, final java.lang.String r84, final java.util.HashMap r85, final java.lang.String r86, final java.lang.String r87, final java.lang.String r88, final java.lang.String r89, final org.telegram.tgnet.TLRPC.TL_wallPaper r90, final java.lang.String r91, final java.lang.String r92, final java.lang.String r93, final java.lang.String r94, final boolean r95, final java.lang.String r96, final int r97, final int r98, final java.lang.String r99, final java.lang.String r100, final java.lang.String r101, final java.lang.String r102, final java.lang.String r103, final defpackage.r11 r104, final boolean r105, final int r106, final boolean r107, final int r108, final int r109, final java.lang.String r110, final java.lang.String r111, final boolean r112, final java.lang.String r113, final boolean r114, final boolean r115, final boolean r116, final boolean r117, final boolean r118, final java.lang.String r119, final java.lang.Integer r120, final boolean r121, final byte[] r122) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.C0(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.String, java.util.HashMap, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$TL_wallPaper, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, r11, boolean, int, boolean, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.String, java.lang.Integer, boolean, byte[]):void");
    }

    public final void D(int i) {
        O1 = this;
        Set set = c80.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - hqa.F) >= 86400) {
            hqa.F = currentTimeMillis;
            Utilities.f.b(new be(currentTimeMillis, uf4.k(4), (byte) 6));
        }
        if (l21.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - hqa.G) >= 3600) {
                hqa.G = currentTimeMillis2;
                Utilities.f.b(new kx0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT >= 26 && i == 0) || this.A1) {
            return;
        }
        Utilities.e.c(new hx1(this, i, (byte) 2), 2000L);
    }

    public final void E0(int i) {
        this.y0.setInternalNavigationBarColor(i);
        dz0 P = P();
        if (P != null) {
            P.setNavigationBarColor(i);
        }
    }

    public final void F() {
        int i;
        boolean z;
        if (bm.S1() && this.r0 != null) {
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
            if (!bm.E && (!bm.R1() || getResources().getConfiguration().orientation == 2)) {
                this.N0 = false;
                List<org.telegram.ui.ActionBar.e> fragmentStack = this.p0.getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    while (1 < fragmentStack.size()) {
                        org.telegram.ui.ActionBar.e eVar = fragmentStack.get(1);
                        if (eVar instanceof zv1) {
                            zv1 zv1Var = (zv1) eVar;
                            zv1Var.n5 = true;
                            zv1Var.o5 = true;
                        }
                        eVar.onPause();
                        eVar.onFragmentDestroy();
                        eVar.setParentLayout(null);
                        fragmentStack.remove(eVar);
                        this.r0.b(-1, eVar);
                    }
                    p98 p98Var = this.z0;
                    if (p98Var == null || p98Var.b.getVisibility() != 0) {
                        this.p0.V(true, true);
                        this.r0.V(true, true);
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
                    if (eVar2 instanceof zv1) {
                        zv1 zv1Var2 = (zv1) eVar2;
                        zv1Var2.n5 = true;
                        zv1Var2.o5 = true;
                    }
                    eVar2.onPause();
                    eVar2.onFragmentDestroy();
                    eVar2.setParentLayout(null);
                    fragmentStack2.remove(eVar2);
                    this.p0.b(-1, eVar2);
                }
                p98 p98Var2 = this.z0;
                if (p98Var2 == null || p98Var2.b.getVisibility() != 0) {
                    this.p0.V(true, true);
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

    public final void F0() {
        ViewGroup view;
        int i;
        int indexOfChild = this.y0.indexOfChild(this.s0);
        gu3 gu3Var = this.y0;
        if (indexOfChild != -1) {
            view = this.s0;
        } else {
            view = this.p0.getView();
        }
        int indexOfChild2 = gu3Var.indexOfChild(view);
        if (indexOfChild2 != -1) {
            this.y0.removeViewAt(indexOfChild2);
        }
        if (bm.S1()) {
            getWindow().setSoftInputMode(16);
            h96 h96Var = new h96(this, this);
            this.s0 = h96Var;
            gu3 gu3Var2 = this.y0;
            if (indexOfChild2 != -1) {
                gu3Var2.addView(h96Var, indexOfChild2, o6f.c(-1.0f, -1));
            } else {
                gu3Var2.addView(h96Var, o6f.c(-1.0f, -1));
            }
            ha1 ha1Var = new ha1(this, null);
            this.u0 = ha1Var;
            ha1Var.setOccupyStatusBar(false);
            this.u0.P(p0c.q0());
            this.s0.addView(this.u0, o6f.w(-1, -1));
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
            this.t0.setOnClickListener(new f20((byte) 9));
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
            gu3 gu3Var3 = this.y0;
            ActionBarLayout actionBarLayout3 = this.p0;
            if (indexOfChild2 != -1) {
                gu3Var3.addView(actionBarLayout3.getView(), indexOfChild2, new ViewGroup.LayoutParams(-1, -1));
            } else {
                gu3Var3.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        i0f.a(this, hqa.u1, false);
    }

    public final void G() {
        boolean z;
        org.telegram.ui.ActionBar.e qq6Var;
        ActionBarLayout actionBarLayout;
        if (this.p0 != null && !this.l1 && znc.h(this.P).o()) {
            boolean z2 = swa.n(this.P).a;
            List<org.telegram.ui.ActionBar.e> fragmentStack = this.p0.getFragmentStack();
            if (!fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof mwa)) {
                z = true;
            } else {
                z = false;
            }
            if (!z && bm.S1() && (actionBarLayout = this.q0) != null) {
                List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
                if (fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof mwa)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z2 != z) {
                if (bm.S1()) {
                    this.q0.Y();
                    this.r0.Y();
                    if (!this.N0) {
                        if (this.r0.getFragmentStack().isEmpty()) {
                            this.u0.setVisibility(0);
                        }
                        this.r0.getView().setVisibility(8);
                    }
                    this.q0.getView().setVisibility(8);
                }
                this.p0.Y();
                ActionBarLayout actionBarLayout2 = this.p0;
                if (z2) {
                    qq6Var = new org.telegram.ui.ActionBar.e(null);
                } else {
                    qq6Var = new qq6();
                }
                actionBarLayout2.b(-3, qq6Var);
                this.p0.V(true, true);
                if (bm.S1()) {
                    this.q0.V(true, true);
                    this.r0.V(true, true);
                }
            }
        }
    }

    public final de G0(AlertDialog$Builder alertDialog$Builder) {
        try {
            de o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new bg(this, o, (byte) 10));
            this.D0.add(o);
            return o;
        } catch (Exception e) {
            zf4.g(e, true);
            return null;
        }
    }

    @Override
    public final boolean H() {
        ArrayList arrayList = this.V;
        if ((arrayList != null && arrayList.size() == 1) || this.S != null) {
            return true;
        }
        return false;
    }

    public final void I(boolean z, boolean z2, boolean z3) {
        org.telegram.ui.ActionBar.e eVar;
        int v0;
        xv1 xv1Var;
        boolean z4;
        ArrayList arrayList = this.e0;
        boolean z5 = true;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) o40.h(1, arrayList);
        } else {
            eVar = null;
        }
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            if (arrayList.size() > 1) {
                eVar = (org.telegram.ui.ActionBar.e) o40.h(2, arrayList);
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
                        jh0 lastSheet = actionBarLayout.u().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.f();
                        }
                    } else {
                        ArrayList<jh0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            jh0 jh0Var = (jh0) o40.h(1, eVar.sheetsStack);
                            if (jh0Var.s()) {
                                z4 = jh0Var.f();
                            }
                        }
                    }
                }
            } else {
                z4 = fp2.h(p0c.v0(null, p0c.m8, true)) > 0.699999988079071d;
            }
            bm.o3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            if (eVar != null && z) {
                v0 = eVar.getNavigationBarColor();
            } else {
                v0 = p0c.v0(null, p0c.U6, true);
            }
            if (eVar instanceof zv1) {
                zv1 zv1Var = (zv1) eVar;
                if (!zv1Var.Ic || (zv1Var.w.s != 1 && ((xv1Var = zv1Var.Ia) == null || !xv1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (P() != null && P().I > 0) {
                c = 0;
            }
            if (this.p0.u() != null) {
                r54 u = this.p0.u();
                if (u.sheetsStack != null) {
                    for (int i = 0; i < u.sheetsStack.size(); i++) {
                        jh0 jh0Var2 = u.sheetsStack.get(i);
                        if (jh0Var2.w()) {
                            v0 = jh0Var2.e(v0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = by0.b1.iterator();
            while (it.hasNext()) {
                v0 = ((by0) it.next()).e(v0);
                c = 0;
            }
            E0(v0);
            if ((c != 0 || bm.B(v0) < 0.721f) && c != 1) {
                z5 = false;
            }
            bm.l3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    public final void I0(xw4 xw4Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.f0;
        if (!arrayList.isEmpty()) {
            eVar = (org.telegram.ui.ActionBar.e) o40.h(1, arrayList);
        } else {
            ArrayList arrayList2 = this.g0;
            if (!arrayList2.isEmpty()) {
                eVar = (org.telegram.ui.ActionBar.e) o40.h(1, arrayList2);
            } else {
                ArrayList arrayList3 = this.e0;
                if (!arrayList3.isEmpty()) {
                    eVar = (org.telegram.ui.ActionBar.e) o40.h(1, arrayList3);
                } else {
                    eVar = null;
                }
            }
        }
        if (j41.a(eVar)) {
            xw4Var.a(j41.b0(eVar)).j();
        }
    }

    public final void J(boolean z) {
        ze2 ze2Var;
        long j;
        boolean z2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z3 = false;
        if (sharedInstance != null && (ze2Var = sharedInstance.groupCall) != null) {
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
                j = znc.h(this.P).n;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(j);
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && groupCallParticipant.raise_hand_rating != 0) {
                z3 = true;
            }
            this.m0 = z3;
            if (!z && z4 && !z3 && !z2 && jg5.o5 == null) {
                O0(38);
                return;
            }
            return;
        }
        this.m0 = false;
    }

    public final void J0() {
        boolean z;
        String str;
        String str2;
        byte b;
        boolean z2;
        ti6 ti6Var;
        if (znc.h(this.P).o()) {
            try {
                if (!this.H0 && !org.telegram.messenger.a.x) {
                    String string = pk7.e1().getString("language_showed2", "");
                    final String str3 = pk7.u1(this.P).v3;
                    if (string.equals(str3)) {
                        if (l21.a) {
                            zf4.b("alert already showed for ".concat(string));
                            return;
                        }
                        return;
                    }
                    final ti6[] ti6VarArr = new ti6[2];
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
                        if (i < wi6.D0().J.size()) {
                            try {
                                ti6 ti6Var2 = (ti6) wi6.D0().J.get(i);
                                b = b2;
                                z2 = true;
                                z2 = true;
                                try {
                                    if (ti6Var2.c.equals("en")) {
                                        ti6VarArr[b] = ti6Var2;
                                    }
                                    if (ti6Var2.c.replace("_", "-").equals(str3) || ti6Var2.c.equals(str) || ti6Var2.c.equals(str2)) {
                                        ti6VarArr[1] = ti6Var2;
                                    }
                                    if (ti6VarArr[b] != null && ti6VarArr[1] != null) {
                                        break;
                                    }
                                    i++;
                                    b2 = b;
                                } catch (Exception e) {
                                    e = e;
                                    z = z2;
                                    zf4.g(e, z);
                                    return;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z2 = true;
                                z = z2;
                                zf4.g(e, z);
                                return;
                            }
                        } else {
                            b = b2;
                            z2 = true;
                            break;
                        }
                    }
                    ti6 ti6Var3 = ti6VarArr[b];
                    if (ti6Var3 != null && (ti6Var = ti6VarArr[z2 ? 1 : 0]) != null && ti6Var3 != ti6Var) {
                        if (l21.a) {
                            zf4.b("show lang alert for " + ti6VarArr[b].b() + " and " + ti6VarArr[z2 ? 1 : 0].b());
                        }
                        this.I0 = null;
                        this.J0 = null;
                        boolean z3 = z2 ? 1 : 0;
                        this.H0 = z3;
                        TLMethod_langpack_getStrings tLMethod_langpack_getStrings = new TLMethod_langpack_getStrings();
                        tLMethod_langpack_getStrings.lang_pack = "android";
                        tLMethod_langpack_getStrings.lang_code = ti6VarArr[z3 ? 1 : 0].c();
                        tLMethod_langpack_getStrings.keys.add("English");
                        tLMethod_langpack_getStrings.keys.add("ChooseYourLanguage");
                        tLMethod_langpack_getStrings.keys.add("ChooseYourLanguageOther");
                        tLMethod_langpack_getStrings.keys.add("ChangeLanguageLater");
                        final byte b3 = b;
                        ConnectionsManager.getInstance(this.P).sendRequest(tLMethod_langpack_getStrings, new RequestDelegate(this) {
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
                                        final ti6[] ti6VarArr2 = ti6VarArr;
                                        final String str5 = str3;
                                        bm.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str6 = str5;
                                                ti6[] ti6VarArr3 = ti6VarArr2;
                                                HashMap hashMap2 = hashMap;
                                                LaunchActivity launchActivity2 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str7 = LaunchActivity.G1;
                                                        launchActivity2.J0 = hashMap2;
                                                        if (launchActivity2.I0 != null) {
                                                            launchActivity2.K0(ti6VarArr3[1], ti6VarArr3[0], str6);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.G1;
                                                        launchActivity2.I0 = hashMap2;
                                                        if (launchActivity2.J0 != null) {
                                                            launchActivity2.K0(ti6VarArr3[1], ti6VarArr3[0], str6);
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
                                        final ti6[] ti6VarArr3 = ti6VarArr;
                                        final String str7 = str3;
                                        bm.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                ti6[] ti6VarArr32 = ti6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.G1;
                                                        launchActivity22.J0 = hashMap22;
                                                        if (launchActivity22.I0 != null) {
                                                            launchActivity22.K0(ti6VarArr32[1], ti6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.G1;
                                                        launchActivity22.I0 = hashMap22;
                                                        if (launchActivity22.J0 != null) {
                                                            launchActivity22.K0(ti6VarArr32[1], ti6VarArr32[0], str62);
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
                        tLMethod_langpack_getStrings2.lang_code = ti6VarArr[b3].c();
                        tLMethod_langpack_getStrings2.keys.add("English");
                        tLMethod_langpack_getStrings2.keys.add("ChooseYourLanguage");
                        tLMethod_langpack_getStrings2.keys.add("ChooseYourLanguageOther");
                        tLMethod_langpack_getStrings2.keys.add("ChangeLanguageLater");
                        ConnectionsManager.getInstance(this.P).sendRequest(tLMethod_langpack_getStrings2, new RequestDelegate(this) {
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
                                        final ti6[] ti6VarArr2 = ti6VarArr;
                                        final String str5 = str3;
                                        bm.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str5;
                                                ti6[] ti6VarArr32 = ti6VarArr2;
                                                HashMap hashMap22 = hashMap;
                                                LaunchActivity launchActivity22 = launchActivity;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.G1;
                                                        launchActivity22.J0 = hashMap22;
                                                        if (launchActivity22.I0 != null) {
                                                            launchActivity22.K0(ti6VarArr32[1], ti6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.G1;
                                                        launchActivity22.I0 = hashMap22;
                                                        if (launchActivity22.J0 != null) {
                                                            launchActivity22.K0(ti6VarArr32[1], ti6VarArr32[0], str62);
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
                                        final ti6[] ti6VarArr3 = ti6VarArr;
                                        final String str7 = str3;
                                        bm.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b4 = r5;
                                                String str62 = str7;
                                                ti6[] ti6VarArr32 = ti6VarArr3;
                                                HashMap hashMap22 = hashMap2;
                                                LaunchActivity launchActivity22 = launchActivity2;
                                                switch (b4) {
                                                    case 0:
                                                        String str72 = LaunchActivity.G1;
                                                        launchActivity22.J0 = hashMap22;
                                                        if (launchActivity22.I0 != null) {
                                                            launchActivity22.K0(ti6VarArr32[1], ti6VarArr32[0], str62);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        String str8 = LaunchActivity.G1;
                                                        launchActivity22.I0 = hashMap22;
                                                        if (launchActivity22.J0 != null) {
                                                            launchActivity22.K0(ti6VarArr32[1], ti6VarArr32[0], str62);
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
        if (bm.S1()) {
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

    public final void K0(defpackage.ti6 r18, defpackage.ti6 r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.K0(ti6, ti6, java.lang.String):void");
    }

    public final void L0(boolean z, boolean z2, int i, int i2, uf3 uf3Var) {
        if (this.y0 != null && !isFinishing()) {
            if (this.z0 == null) {
                this.z0 = new p98(this);
            }
            hqa.v = true;
            int i3 = 0;
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                PhotoViewer.s0().C(false, true);
            } else if (o.F() && o.u().W) {
                o.u().l(false, true);
            }
            xnb.w();
            fc7 fc7Var = MediaController.y().v0;
            if (fc7Var != null && fc7Var.q4()) {
                MediaController.y().l(true, true, false, false);
            }
            this.z0.show();
            o98 o98Var = this.z0.b;
            ArrayList arrayList = this.A0;
            arrayList.isEmpty();
            o98Var.m(z2, i, i2, new ek5(this, uf3Var, (byte) 26));
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                n98 n98Var = (n98) arrayList.get(i4);
                if (z) {
                    arrayList.size();
                }
                n98Var.m(z2, i, i2, null);
            }
            hqa.A = true;
            ke keVar = new ke(this, (byte) 4);
            this.z0.b.setDelegate(keVar);
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((n98) obj).setDelegate(keVar);
            }
            try {
                vy7.n(znc.t0).Y();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final java.util.ArrayList M(java.lang.String r18, java.lang.String r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.M(java.lang.String, java.lang.String):java.util.ArrayList");
    }

    public final void M0() {
        String str;
        Dialog showDialog;
        Dialog dialog = this.m1;
        if ((dialog == null || !dialog.isShowing()) && !hqa.A) {
            int i = this.P;
            swa n = swa.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T != null && T.getParentActivity() != null && !(T instanceof mwa)) {
                TLRPC.User f = znc.h(i).f();
                if (f != null && !TextUtils.isEmpty(f.phone)) {
                    str = m0c.k(new StringBuilder("+"), f.phone, mh8.g());
                } else {
                    str = "";
                }
                if (n.p() && !this.o1) {
                    this.o1 = true;
                    this.m1 = mwa.c0(T);
                    return;
                }
                int B = n.B();
                if (B == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder.a.S = wi6.M0(2131744893, null);
                    alertDialog$Builder.a.U = bm.W2(wi6.a0(null, null, 2131744894, str));
                    alertDialog$Builder.j(wi6.M0(2131744895, null), new f86(this, i, (byte) 1));
                    alertDialog$Builder.g(wi6.M0(2131744900, null), null);
                    showDialog = T.showDialog(alertDialog$Builder.a);
                    this.m1 = showDialog;
                } else if (B == 1) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                    alertDialog$Builder2.a.S = wi6.M0(2131744884, null);
                    alertDialog$Builder2.a.U = wi6.M0(2131744885, null);
                    alertDialog$Builder2.j(wi6.M0(2131744880, null), new i6(T, (byte) 4));
                    alertDialog$Builder2.g(wi6.M0(2131744900, null), null);
                    showDialog = T.showDialog(alertDialog$Builder2.a);
                    this.m1 = showDialog;
                } else {
                    return;
                }
                if (showDialog != null) {
                    n.J = false;
                    n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                    Utilities.d.b(new owa(n, (byte) 12));
                }
            }
        }
    }

    public final void N0(int i, TLRPC.TL_help_termsOfService tL_help_termsOfService) {
        if (this.B0 == null) {
            final ?? frameLayout = new FrameLayout(this);
            r1c.h(p0c.X5, null, frameLayout);
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(2131231653);
            linearLayout.addView(imageView, o6f.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = p0c.A6;
            xu2.s(textView, i2, null, 1, 17.0f);
            textView.setText(wi6.M0(2131746376, null));
            linearLayout.addView(textView, o6f.t(-2, -2, 3, 0, 20, 0, 0));
            ud6 ud6Var = new ud6(this, null);
            frameLayout.a = ud6Var;
            r1c.X(ud6Var, i2, null);
            r1c.G(ud6Var, p0c.D6, null);
            ud6Var.setTextSize(1, 15.0f);
            ud6Var.setOnLinkPressListener(new sv8(frameLayout, (byte) 1));
            ud6Var.setGravity(51);
            ud6Var.setLineSpacing(bm.M(2.0f), 1.0f);
            linearLayout.addView(ud6Var, o6f.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            frameLayout.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            frameLayout.addView(scrollView, o6f.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            frameLayout.addView(linearLayout2, o6f.e(-1, -2, 80));
            l61 l61Var = new l61(null, this, true);
            l61Var.e();
            l61Var.setRoundRadius(24);
            l61Var.i(wi6.M0(2131751560, null), false, true);
            linearLayout2.addView(l61Var, o6f.m(1.0f, 0, 48, 0, 8, 0));
            l61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cxb cxbVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = wi6.M0(2131743675, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            alertDialog$Builder.j(wi6.M0(2131751558, null), new axb(cxbVar, (byte) 0));
                            alertDialog$Builder.g(wi6.M0(2131753742, null), null);
                            deVar.U = wi6.M0(2131743452, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (cxbVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = wi6.M0(2131743455, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                alertDialog$Builder2.j(wi6.M0(2131754291, null), new axb(cxbVar, (byte) 1));
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                deVar2.U = wi6.a0("TosAgeText", null, 2131743456, wi6.G(cxbVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            cxbVar.a();
                            return;
                    }
                }
            });
            l61 l61Var2 = new l61(null, this, true);
            l61Var2.setRoundRadius(24);
            l61Var2.i(wi6.M0(2131754712, null), false, true);
            linearLayout2.addView(l61Var2, o6f.m(1.0f, 0, 48, 8, 0, 0));
            l61Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cxb cxbVar = frameLayout;
                    switch (b) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = wi6.M0(2131743675, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            alertDialog$Builder.j(wi6.M0(2131751558, null), new axb(cxbVar, (byte) 0));
                            alertDialog$Builder.g(wi6.M0(2131753742, null), null);
                            deVar.U = wi6.M0(2131743452, null);
                            alertDialog$Builder.o();
                            return;
                        default:
                            if (cxbVar.c.min_age_confirm != 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = wi6.M0(2131743455, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                alertDialog$Builder2.j(wi6.M0(2131754291, null), new axb(cxbVar, (byte) 1));
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                deVar2.U = wi6.a0("TosAgeText", null, 2131743456, wi6.G(cxbVar.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                return;
                            }
                            cxbVar.a();
                            return;
                    }
                }
            });
            View view = new View(this);
            r1c.h(p0c.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            frameLayout.addView(view, layoutParams);
            mu muVar = new mu((Object) frameLayout, linearLayout2, layoutParams, view, (byte) 26);
            WeakHashMap weakHashMap = cvc.a;
            uuc.i(frameLayout, muVar);
            this.B0 = frameLayout;
            frameLayout.setAlpha(0.0f);
            this.y0.addView(this.B0, o6f.c(-1.0f, -1));
            this.B0.setDelegate(new w86(this));
        }
        TLRPC.TL_help_termsOfService tL_help_termsOfService2 = znc.h(i).a0;
        if (tL_help_termsOfService2 != tL_help_termsOfService && (tL_help_termsOfService2 == null || !tL_help_termsOfService2.id.data.equals(tL_help_termsOfService.id.data))) {
            znc.h(i).a0 = tL_help_termsOfService;
            znc.h(i).u(false);
        }
        cxb cxbVar = this.B0;
        if (cxbVar.getVisibility() != 0) {
            cxbVar.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_termsOfService.text);
        fc7.b(spannableStringBuilder, tL_help_termsOfService.entities, false, false, false, false, 0);
        int M = bm.M(10.0f);
        int M2 = bm.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        n21 n21Var = new n21(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(n21Var, i4, i5, 33);
                    }
                }
            }
        }
        cxbVar.a.setText(spannableStringBuilder);
        cxbVar.c = tL_help_termsOfService;
        cxbVar.e = i;
        this.B0.animate().alpha(1.0f).setDuration(150L).setInterpolator(bm.F).setListener(null).start();
    }

    public final tr5 O() {
        ActionBarLayout actionBarLayout = this.p0;
        ArrayList arrayList = this.Q;
        if (!arrayList.isEmpty()) {
            return (tr5) o40.h(1, arrayList);
        }
        return actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !this.e0.isEmpty() && sharedInstance.groupCall != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            org.telegram.ui.ActionBar.e eVar = this.p0.getFragmentStack().get(this.p0.getFragmentStack().size() - 1);
            if (eVar instanceof qq6) {
                eVar = ((qq6) eVar).c0();
            }
            UndoView undoView = null;
            if (eVar instanceof zv1) {
                zv1 zv1Var = (zv1) eVar;
                if (chat != null && zv1Var.a() == (-chat.id)) {
                    chat = null;
                }
                zv1Var.h6();
                undoView = zv1Var.O3;
            } else if (eVar instanceof om3) {
                undoView = ((om3) eVar).w3();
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

    public final dz0 P() {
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

    public final void P0(int i) {
        Q0(i, new ad5((byte) 17));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        if (cp6.G1(this.P, false).getInt("currentViewNum", 0) != 0) {
            return new cp6();
        }
        return new wy5();
    }

    public final void Q0(int i, kz4 kz4Var) {
        if (i != znc.t0 && znc.q(i)) {
            this.l1 = true;
            ConnectionsManager.getInstance(this.P).setAppPaused(true, false);
            znc.t0 = i;
            znc.h(0).u(false);
            B();
            xw7.e().k(xw7.k4, Integer.valueOf(i));
            if (bm.S1()) {
                this.q0.Y();
                this.r0.Y();
                if (!this.N0) {
                    if (this.r0.getFragmentStack().isEmpty()) {
                        this.u0.setVisibility(0);
                    }
                    this.r0.getView().setVisibility(8);
                }
                this.q0.getView().setVisibility(8);
            }
            this.p0.Y();
            this.p0.b(-3, (qq6) kz4Var.k(null));
            this.p0.V(true, true);
            if (bm.S1()) {
                this.q0.V(true, true);
                this.r0.V(true, true);
            }
            if (!org.telegram.messenger.a.x) {
                ConnectionsManager.getInstance(this.P).setAppPaused(false, false);
            }
            if (znc.h(i).a0 != null) {
                N0(i, znc.h(i).a0);
            }
            R0();
            this.l1 = false;
            G();
            M0();
        }
    }

    public final void R0() {
        int i;
        String str;
        if (this.p0 != null) {
            int connectionState = ConnectionsManager.getInstance(this.P).getConnectionState();
            this.d0 = connectionState;
            x66 x66Var = null;
            if (connectionState == 2) {
                str = "WaitingForNetwork";
                i = 2131742685;
            } else if (connectionState == 5) {
                str = "Updating";
                i = 2131743287;
            } else if (connectionState == 4) {
                str = "ConnectingToProxyWithDots";
                i = 2131751761;
            } else if (connectionState == 1) {
                str = "Connecting";
                i = 2131751765;
            } else {
                i = 0;
                str = null;
            }
            if (connectionState == 1 || connectionState == 4) {
                x66Var = new x66(this, (byte) 10);
            }
            ActionBarLayout actionBarLayout = this.p0;
            actionBarLayout.N0 = str;
            actionBarLayout.O0 = i;
            actionBarLayout.P0 = x66Var;
            for (int i2 = 0; i2 < actionBarLayout.V0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.V0.get(i2)).setTitleOverlayText(actionBarLayout.N0, actionBarLayout.O0, x66Var);
            }
        }
    }

    public final int S() {
        return this.e0.size();
    }

    public final boolean W(android.content.Intent r130, boolean r131, boolean r132, boolean r133, defpackage.r11 r134, boolean r135, boolean r136) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, r11, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.l0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, TLRPC.User user, String str, r11 r11Var) {
        pk7 u1 = pk7.u1(i);
        TLMethod_contacts_importNoPaidMessagesToken tLMethod_contacts_importNoPaidMessagesToken = new TLMethod_contacts_importNoPaidMessagesToken();
        tLMethod_contacts_importNoPaidMessagesToken.user_id = u1.s1(user);
        tLMethod_contacts_importNoPaidMessagesToken.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_contacts_importNoPaidMessagesToken, new tc((byte) 0), new ua5(this, r11Var, u1, i, user));
    }

    @Override
    public final void a(float f) {
        if (o.F() && o.u().W) {
            o u = o.u();
            u.Q();
            o.e0(u);
            if (u.g0 != null) {
                u.v0[0].b.n1();
                u.v0[1].b.n1();
                u.g0.invalidate();
                u.r0.invalidate();
                if (f == 1.0f) {
                    u.v0[0].c.f();
                    u.v0[1].c.f();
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
        if (bm.S1() && actionBarLayout == this.q0) {
            this.r0.V(z, z);
            this.p0.V(z, z);
        }
    }

    public final void c0() {
        tr5[] tr5VarArr = {this.p0, this.q0, this.r0};
        for (int i = 0; i < 3; i++) {
            tr5 tr5Var = tr5VarArr[i];
            if (tr5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) tr5Var).B();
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
        hp4 hp4Var = i0f.a;
        if (hp4Var != null) {
            if (hp4Var.s) {
                if (z) {
                    hp4Var.c(false);
                }
            }
            return false;
        }
        p98 p98Var = this.z0;
        if (p98Var != null && p98Var.b.getVisibility() == 0) {
            if (z) {
                finish();
                return false;
            }
        } else {
            lz0 lz0Var = this.x0;
            if (lz0Var != null && (z2 = lz0Var.V)) {
                if (z && z2) {
                    lz0Var.a(false);
                    return false;
                }
            } else {
                de deVar = k7a.I;
                if (deVar != null) {
                    if (z) {
                        deVar.dismiss();
                        k7a.I = null;
                        return false;
                    }
                } else if (fz2.g0 != null && fz2.e().E) {
                    if (z) {
                        fz2.e().c();
                        return false;
                    }
                } else if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    if (z) {
                        SecretMediaViewer.d().c(true, false);
                        return false;
                    }
                } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                    if (z) {
                        PhotoViewer.s0().C(true, false);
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

    public final void f0() {
        HashSet hashSet;
        gx3 gx3Var = this.Z0;
        if (gx3Var != null) {
            bm.r(gx3Var);
            this.Z0 = null;
        }
        if (!this.R) {
            this.R = true;
            xcd xcdVar = this.p1;
            if (xcdVar != null) {
                xcdVar.a();
                this.p1 = null;
            }
            xcd xcdVar2 = this.q1;
            if (xcdVar2 != null) {
                xcdVar2.a();
                this.q1 = null;
            }
            j86 j86Var = this.s1;
            if (j86Var != null && (hashSet = nf6.n) != null) {
                hashSet.remove(j86Var);
            }
        }
    }

    public final void g0(Intent intent, r11 r11Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, r11Var, true, false);
    }

    @Override
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        boolean z;
        if (bm.S1()) {
            boolean z2 = eVar instanceof om3;
            if (!z2 && !(eVar instanceof qq6)) {
                if ((eVar instanceof zv1) && !((zv1) eVar).U7()) {
                    if (!this.N0) {
                        ActionBarLayout actionBarLayout2 = this.r0;
                        if (actionBarLayout != actionBarLayout2) {
                            actionBarLayout2.getView().setVisibility(0);
                            this.u0.setVisibility(8);
                            this.r0.Y();
                            this.r0.b(-1, eVar);
                            if (!this.q0.getFragmentStack().isEmpty()) {
                                while (true) {
                                    int size = this.q0.getFragmentStack().size() - 1;
                                    ActionBarLayout actionBarLayout3 = this.q0;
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
                        ActionBarLayout actionBarLayout4 = this.p0;
                        if (actionBarLayout != actionBarLayout4) {
                            actionBarLayout4.b(-1, eVar);
                            if (!this.q0.getFragmentStack().isEmpty()) {
                                while (true) {
                                    int size2 = this.q0.getFragmentStack().size() - 1;
                                    ActionBarLayout actionBarLayout5 = this.q0;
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
                    ActionBarLayout actionBarLayout6 = this.q0;
                    if (actionBarLayout != actionBarLayout6) {
                        actionBarLayout6.getView().setVisibility(0);
                        int i = 0;
                        while (true) {
                            if (i < 4) {
                                if (znc.h(i).o()) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if ((eVar instanceof cp6) && i == -1) {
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
                if (z && z2 && !((om3) eVar).K3()) {
                    z = false;
                }
                if (z) {
                    this.p0.Y();
                    this.p0.b(-1, eVar);
                    this.q0.Y();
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
            if (l21.a) {
                zf4.b("cancel lockRunnable onPasscodePause");
            }
            bm.r(this.Z0);
            this.Z0 = null;
        }
        if (hqa.q.length() != 0) {
            hqa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            gx3 gx3Var = new gx3(this, (byte) 21);
            this.Z0 = gx3Var;
            if (hqa.v) {
                bm.h3(gx3Var, 1000L);
                if (l21.a) {
                    zf4.b("schedule app lock in 1000");
                }
            } else if (hqa.w != 0) {
                if (l21.a) {
                    zf4.b("schedule app lock in " + ((hqa.w * 1000) + 1000));
                }
                bm.h3(this.Z0, (hqa.w * 1000) + 1000);
            }
        } else {
            hqa.z = 0;
        }
        hqa.z();
    }

    public final void i0() {
        if (this.Z0 != null) {
            if (l21.a) {
                zf4.b("cancel lockRunnable onPasscodeResume");
            }
            bm.r(this.Z0);
            this.Z0 = null;
        }
        if (bm.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (hqa.z != 0) {
            hqa.z = 0;
            hqa.z();
            if (l21.a) {
                zf4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    @Override
    public final boolean j() {
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(true, false);
            return true;
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().C(true, false);
            return true;
        } else if (!o.F() || !o.u().W) {
            return false;
        } else {
            o.u().l(true, false);
            return true;
        }
    }

    public final void j0() {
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
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (bm.S1()) {
            if (actionBarLayout == this.p0 && actionBarLayout.getFragmentStack().size() <= 1 && !this.l1) {
                f0();
                finish();
                return false;
            } else if (actionBarLayout == this.r0) {
                if (!this.N0) {
                    this.u0.setVisibility(0);
                    return true;
                }
            } else if (actionBarLayout == this.q0 && this.p0.getFragmentStack().isEmpty() && this.q0.getFragmentStack().size() == 1) {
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
    public final boolean l(org.telegram.ui.ActionBar.ActionBarLayout r13, defpackage.qr5 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.l(org.telegram.ui.ActionBar.ActionBarLayout, qr5):boolean");
    }

    public final void l0(TL_account.Password password) {
        String str;
        cp6 cp6Var = new cp6();
        x66 x66Var = new x66(this, (byte) 2);
        cp6Var.G = (byte) 3;
        cp6Var.a = 12;
        cp6Var.g0 = x66Var;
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
                valueOf.setSpan(new hzb(obj, 0), indexOf, i, 0);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            de deVar = alertDialog$Builder.a;
            deVar.S = valueOf;
            deVar.U = wi6.M0(2131751157, null);
            alertDialog$Builder.j(wi6.M0(2131752523, null), new t64(this, cp6Var, (byte) 13));
            vu8.z(null, 2131752564, alertDialog$Builder, null);
            return;
        }
        u0(cp6Var);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num == null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            u0(scc.H0(this, bundle));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
        tLMethod_channels_getMessages.channel = pk7.u1(this.P).h1(-j);
        tLMethod_channels_getMessages.id.add(pk7.j1(num.intValue()));
        ConnectionsManager.getInstance(this.P).sendRequest(tLMethod_channels_getMessages, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.G1;
                bm.g3(new k76(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
            }
        });
    }

    public final void n0(int i, long j, TLRPC.TL_error tL_error) {
        zv1 zv1Var = new zv1(j47.k(j, "user_id"));
        u0(zv1Var);
        bm.h3(new sz5(tL_error, zv1Var, pk7.u1(i).Z1(Long.valueOf(j))), 300L);
    }

    public final void o0(int i, String str, String str2, r11 r11Var) {
        if (r11Var != null) {
            r11Var.d();
        }
        pk7 u1 = pk7.u1(i);
        TLMethod_contacts_importContactToken tLMethod_contacts_importContactToken = new TLMethod_contacts_importContactToken();
        tLMethod_contacts_importContactToken.token = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_contacts_importContactToken, new jv0(this, r11Var, u1, i, str2, (byte) 5));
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
            if (bm.S1()) {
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
            if (menu != null && !this.p0.p(menu) && bm.S1() && !this.r0.p(menu)) {
                this.q0.p(menu);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.p0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.E;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.D0 = true;
            if (bm.S1()) {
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
        vg8 currentPeerView;
        ko2 ko2Var;
        VoIPService sharedInstance;
        boolean z = false;
        if (hqa.q.length() != 0 && hqa.z != 0) {
            hqa.z = 0;
            if (l21.a) {
                zf4.b("reset lastPauseTime onActivityResult");
            }
            znc.h(this.P).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.G = canDrawOverlays;
            if (canDrawOverlays) {
                jg5 jg5Var = jg5.o5;
                if (jg5Var != null) {
                    jg5Var.E();
                }
                y1a y1aVar = y1a.Q0;
                if (y1aVar != null) {
                    y1aVar.e();
                }
                bm.h3(new x66(this, (byte) 6), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        String str = null;
        if (i >= 22336 && i <= 22399) {
            da5 da5Var = s2f.b;
            if (da5Var != null && da5Var.e == this && da5Var.f && da5Var.g == i) {
                if (i2 != -1) {
                    str = "AUTH_CANCELED";
                }
                da5Var.c(str);
            }
        } else if (i == 520) {
            if (i2 == -1 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                VideoCapturerDevice.mediaProjectionPermissionResultData = intent;
                sharedInstance.createCaptureDevice(true);
            }
        } else if (i == 140) {
            qk6 f = qk6.f(this.P);
            if (i2 == -1) {
                z = true;
            }
            Utilities.d.b(new ync((byte) 25, f, z));
        } else if (i == 521) {
            ah2 ah2Var = this.t1;
            if (ah2Var != null) {
                if (i2 == -1) {
                    z = true;
                }
                ah2Var.a(Boolean.valueOf(z));
                this.t1 = null;
            }
        } else {
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null && (ko2Var = themeEditorView.m) != null) {
                ko2Var.v(i, i2, intent);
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
                                l51 l51Var = currentPeerView.j2;
                                if (l51Var != null) {
                                    l51Var.dismiss();
                                }
                                currentPeerView.U(true);
                            }
                        }
                    } else {
                        currentPeerView.d0();
                        l51 l51Var2 = currentPeerView.j2;
                        if (l51Var2 != null) {
                            l51Var2.p1.F0(i, intent, null);
                        }
                    }
                }
            }
            if (bm.S1()) {
                ActionBarLayout actionBarLayout2 = this.r0;
                if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                    this.r0.getFragmentStack().get(this.r0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
                ActionBarLayout actionBarLayout3 = this.q0;
                if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                    this.q0.getFragmentStack().get(this.q0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
                }
            }
            xw7.e().k(xw7.k5, Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
    }

    @Override
    public final void onBackPressed() {
        if (e0(true)) {
            if (bm.S1()) {
                ActionBarLayout actionBarLayout = this.q0;
                if (actionBarLayout != null && actionBarLayout.getView().getVisibility() == 0) {
                    this.q0.F();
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
                this.p0.F();
                return;
            }
            this.p0.F();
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
        this.x1.a();
        bm.v3(getWindow());
        super.onConfigurationChanged(configuration);
        xe3 c = xe3.c();
        ArrayList arrayList = (ArrayList) c.c;
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity == null || !bm.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tp4 tp4Var = ((zo8) arrayList.get(i2)).e;
                if (tp4Var != null) {
                    boolean z = tp4Var.d;
                    if (tp4Var.j != null && !tp4Var.N) {
                        Activity activity = tp4Var.c;
                        bm.v(activity, activity.getResources().getConfiguration());
                        qp4.b = null;
                        qp4.c = null;
                        if (z) {
                            tp4Var.D = 1.0f;
                            i = tp4Var.A;
                            j = tp4Var.B;
                        } else {
                            Point point = bm.q;
                            tp4Var.D = (Math.min(point.x, point.y) - (tp4.n() * 2.0f)) / tp4Var.i();
                            i = (int) (tp4Var.i() * tp4Var.C);
                            wo8 wo8Var = tp4Var.b;
                            int X = wo8Var.X();
                            int n0 = wo8Var.n0();
                            if (X > 0 && n0 > 0) {
                                f = n0 / X;
                            } else {
                                f = 0.5625f;
                            }
                            j = (int) (((int) (tp4.j(f) * f)) * tp4Var.C);
                        }
                        if (tp4Var.A != i || tp4Var.B != j) {
                            WindowManager.LayoutParams layoutParams = tp4Var.f;
                            tp4Var.A = i;
                            layoutParams.width = i;
                            tp4Var.B = j;
                            layoutParams.height = j;
                            tp4Var.v();
                        }
                        l1b l1bVar = tp4Var.G;
                        l1bVar.b = tp4Var.E;
                        l1bVar.c = true;
                        l1bVar.m.i = tp4.p(f2, tp4Var.A);
                        tp4Var.G.h();
                        l1b l1bVar2 = tp4Var.H;
                        l1bVar2.b = tp4Var.F;
                        l1bVar2.c = true;
                        l1bVar2.m.i = tp4.e(f3, tp4Var.B);
                        tp4Var.H.h();
                    }
                }
            }
        }
        bm.c3();
        a0();
        F();
        bm.g3(new x66(this, (byte) 7));
        ly3 ly3Var = ly3.N1;
        if (ly3Var != null) {
            ly3Var.W(configuration);
        }
        ko0 ko0Var = ko0.k1;
        if (ko0Var != null) {
            ko0Var.W(configuration);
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
                zf4.g(e, true);
            }
        }
        if (p0c.o == 3) {
            p0c.B(false);
        }
    }

    @Override
    public final void onCreate(android.os.Bundle r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.onCreate(android.os.Bundle):void");
    }

    @Override
    public final void onDestroy() {
        sv4 sv4Var;
        ArrayList arrayList;
        bm6 bm6Var;
        Runnable runnable = this.v1;
        if (runnable != null) {
            runnable.run();
            this.v1 = null;
        }
        da5 da5Var = s2f.b;
        if (da5Var != null && da5Var.e == this) {
            da5Var.c("AUTH_CANCELED");
            s2f.b.e();
        }
        xe3 c = xe3.c();
        ArrayList arrayList2 = (ArrayList) c.c;
        if (((LaunchActivity) c.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((zo8) arrayList2.get(size)).b();
            }
            ((ltb) c.e).c();
            c.f = null;
            ((ArrayList) c.d).clear();
        }
        int i = 0;
        I1 = false;
        J1--;
        uk ukVar = this.f1;
        if (ukVar != null) {
            unregisterReceiver(ukVar);
            this.f1 = null;
        }
        if (J1 == 0) {
            if (PhotoViewer.m9 != null) {
                PhotoViewer.m9.M();
            }
            if (PhotoViewer.D0()) {
                PhotoViewer.s0().M();
            }
            if (SecretMediaViewer.e()) {
                SecretMediaViewer d = SecretMediaViewer.d();
                Runnable runnable2 = d.o1;
                if (runnable2 != null) {
                    runnable2.run();
                    d.o1 = null;
                }
                i96 i96Var = d.k1;
                if (i96Var != null) {
                    i96Var.a();
                    d.k1 = null;
                }
                xw7.f(d.a).n(d, xw7.v);
                xw7.f(d.a).n(d, xw7.n0);
                xw7.f(d.a).n(d, xw7.k0);
                d.s = false;
                d.M = null;
                iu5 iu5Var = d.h0;
                if (iu5Var != null) {
                    iu5Var.a();
                    d.h0 = null;
                }
                d.j();
                if (d.b != null && (bm6Var = d.d) != null) {
                    try {
                        if (bm6Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                SecretMediaViewer.w1 = null;
            }
            if (o.F()) {
                o.u().q();
            }
            if (fz2.g0 != null) {
                fz2 e2 = fz2.e();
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
                        zf4.g(e3, true);
                    }
                    fz2.g0 = null;
                    xw7.e().k(xw7.m1, 8);
                }
            }
            jg5 jg5Var = jg5.o5;
            if (jg5Var != null) {
                jg5Var.E();
            }
            y1a y1aVar = y1a.Q0;
            if (y1aVar != null) {
                y1aVar.e();
            }
            int i2 = p0c.a;
            ly3 ly3Var = ly3.N1;
            if (ly3Var != null) {
                ly3Var.A0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            hp4 hp4Var = i0f.a;
            if (hp4Var != null) {
                hp4Var.e.edit().putFloat("x", (float) hp4Var.c.m.i).putFloat("y", (float) hp4Var.d.m.i).commit();
            }
            i0f.a = null;
            SparseArray sparseArray = qm.r;
            if (sparseArray != null) {
                sparseArray.clear();
            }
        }
        MediaController y = MediaController.y();
        if (y.K0 == this) {
            y.K0 = null;
        }
        MediaController y2 = MediaController.y();
        if (y2.L0 == this.w1) {
            y2.L0 = null;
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
                zf4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.h0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.h0);
            }
        } catch (Exception e5) {
            zf4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.j1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.j1);
            }
        } else if (i3 >= 33 && this.j1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.k1);
        }
        b41.h(this.v0);
        VideoAds.dropCache();
        K();
        super.onDestroy();
        f0();
        b64 b64Var = this.e1;
        if (b64Var != null) {
            b64Var.g();
        }
        if (i3 >= 24 && (sv4Var = this.i1) != null) {
            sv4Var.b();
        }
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !hqa.A) {
            if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (o.F() && o.u().W) {
                return super.onKeyUp(i, keyEvent);
            }
            if (bm.S1()) {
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
            actionBarLayout.J();
            if (bm.S1()) {
                ActionBarLayout actionBarLayout2 = this.r0;
                if (actionBarLayout2 != null) {
                    actionBarLayout2.J();
                }
                ActionBarLayout actionBarLayout3 = this.q0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.J();
                }
            }
        }
    }

    @Override
    public final void onMultiWindowModeChanged(boolean z) {
        bm.E = z;
        this.x1.a();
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
        tp4 tp4Var;
        ap8 ap8Var;
        super.onPause();
        K1 = false;
        zed.q(true);
        xe3 c = xe3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.b = false;
            ltb ltbVar = (ltb) c.e;
            LaunchActivity launchActivity = ltbVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && ltbVar.f == null && ltbVar.e != null && bm.J1(launchActivity)) {
                ltbVar.i(ltbVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                zo8 zo8Var = (zo8) arrayList.get(i);
                if (zo8Var.c == 1 && (tp4Var = zo8Var.e) != null && !tp4Var.g && (ap8Var = tp4Var.l) != null && tp4Var.n != null && ap8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = tp4Var.l.getBitmap();
                        if (bitmap != null) {
                            tp4Var.n.setImageBitmap(bitmap);
                            tp4Var.n.setVisibility(0);
                            tp4Var.l.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        zf4.g(th, true);
                    }
                }
            }
        }
        xw7.e().k(xw7.l1, 4096);
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new kx0(this.P, (byte) 5));
        h0();
        this.p0.L();
        if (bm.S1()) {
            ActionBarLayout actionBarLayout = this.r0;
            if (actionBarLayout != null) {
                actionBarLayout.L();
            }
            ActionBarLayout actionBarLayout2 = this.q0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.L();
            }
        }
        p98 p98Var = this.z0;
        if (p98Var != null) {
            p98Var.b.k();
        }
        ArrayList arrayList2 = this.A0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((n98) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.P).setAppPaused(true, false);
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            if (s0.k2 != null) {
                s0.C(false, false);
            } else {
                ctc ctcVar = s0.G2;
                if (ctcVar != null && s0.Z2) {
                    ctcVar.r0(bm.J1(s0.E));
                }
            }
        }
        xnb xnbVar = xnb.H2;
        if (xnbVar != null) {
            xnbVar.u(false);
            onb onbVar = xnbVar.d1;
            if (onbVar != null) {
                onbVar.f.u();
            }
            nnb nnbVar = xnbVar.Y0;
            if (nnbVar != null) {
                nnbVar.x(0, true);
            }
        }
        yyc.a(this);
        hyc hycVar = hyc.m1;
        if (hycVar != null) {
            boolean isInteractive = ((PowerManager) hycVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(hycVar.b);
            if (!canDrawOverlays && !kaf.a(hycVar.b)) {
                z = false;
            } else {
                z = true;
            }
            if (hycVar.D0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = hyc.m1.u0.getMeasuredHeight();
                hyc hycVar2 = hyc.m1;
                yyc.f(hycVar2.b, hycVar2.a, hycVar2.u0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = hyc.m1.r0;
                if (windowInsets != null) {
                    yyc.W = windowInsets.getSystemWindowInsetTop();
                    hyc.m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (hycVar.n0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (yyc.d() != null) {
                yyc.d().e();
            }
        } else if (yyc.d() != null) {
            yyc.d().e();
        }
        HashMap hashMap = c1b.n;
        if (hashMap != null) {
            for (c1b c1bVar : hashMap.values()) {
                b1b b1bVar = c1bVar.f;
                if (b1bVar != null) {
                    b1bVar.b = true;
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
        ((ltb) xe3.c().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((ltb) xe3.c().e).f(pictureInPictureUiState);
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z2 = false;
        if (i == 240) {
            int i2 = this.n1;
            if (i2 >= 0) {
                swa n = swa.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z2 = true;
                }
                Utilities.d.b(new n68((byte) 12, n, z2));
                this.n1 = -1;
            }
        } else if (!w(i, strArr, iArr)) {
        } else {
            org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
            if (this.p0.getFragmentStack().size() != 0) {
                this.p0.getFragmentStack().get(this.p0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            if (bm.S1()) {
                if (this.r0.getFragmentStack().size() != 0) {
                    this.r0.getFragmentStack().get(this.r0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
                if (this.q0.getFragmentStack().size() != 0) {
                    this.q0.getFragmentStack().get(this.q0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
            }
            hyc.h(iArr, i);
            xnb xnbVar = xnb.H2;
            if (xnbVar != null) {
                n83 n83Var = xnbVar.a;
                Activity activity = xnbVar.b;
                if (iArr != null && iArr.length == 1 && iArr[0] == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i == 111) {
                    xnbVar.t2 = !z;
                    if (z && xnbVar.g0 == 0) {
                        xnbVar.B0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            xnbVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new gmb(xnbVar, (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z) {
                        MediaController.M();
                        xnbVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n83Var, activity);
                        int i3 = p0c.F5;
                        alertDialog$Builder.l(2131624123, 72, p0c.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.U = bm.W2(wi6.M0(2131746892, null));
                        alertDialog$Builder.j(wi6.M0(2131746893, null), new mmb(xnbVar, (byte) 1));
                        alertDialog$Builder.g(wi6.M0(2131751728, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, n83Var, activity);
                        int i4 = p0c.F5;
                        alertDialog$Builder2.l(2131624121, 72, p0c.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.U = bm.W2(wi6.M0(2131746902, null));
                        alertDialog$Builder2.j(wi6.M0(2131746893, null), new mmb(xnbVar, (byte) 3));
                        alertDialog$Builder2.g(wi6.M0(2131751728, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (!z) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, n83Var, activity);
                        int i5 = p0c.F5;
                        alertDialog$Builder3.l(2131624123, 72, p0c.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.U = bm.W2(wi6.M0(2131746906, null));
                        alertDialog$Builder3.j(wi6.M0(2131746893, null), new mmb(xnbVar, (byte) 6));
                        alertDialog$Builder3.g(wi6.M0(2131751728, null), null);
                        alertDialog$Builder3.a.show();
                    } else {
                        d33 d33Var = xnbVar.z2;
                        if (d33Var != null) {
                            d33Var.run();
                        }
                    }
                    xnbVar.z2 = null;
                }
            }
            xw7.e().k(xw7.l5, Integer.valueOf(i), strArr, iArr);
            if (this.b1.get(i, -1) >= 0) {
                int i6 = this.b1.get(i, -1);
                this.b1.delete(i);
                xw7.e().k(xw7.w5, Integer.valueOf(i6));
            }
            xw7.e().k(xw7.x5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        kl9 kl9Var;
        int i;
        boolean z;
        LaunchActivity launchActivity;
        super.onResume();
        zed.q(false);
        K1 = true;
        xe3 c = xe3.c();
        ArrayList arrayList = (ArrayList) c.c;
        ArrayList arrayList2 = (ArrayList) c.d;
        if (this == ((LaunchActivity) c.f)) {
            c.b = true;
            ltb ltbVar = (ltb) c.e;
            if (ltbVar.f != null && (launchActivity = ltbVar.b) != null && !bm.J1(launchActivity)) {
                ltbVar.d();
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                zo8 zo8Var = (zo8) arrayList.get(i2);
                tp4 tp4Var = zo8Var.e;
                if (tp4Var != null && zo8Var.c == 1 && tp4Var.h && !tp4Var.N) {
                    if (!tp4Var.d && tp4Var.b.C() && Settings.canDrawOverlays(tp4Var.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != tp4Var.g) {
                        tp4Var.m();
                        tp4Var.a();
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
        if (p0c.o == 3) {
            p0c.B(false);
        }
        qk6[] qk6VarArr = qk6.P;
        int i4 = 0;
        while (true) {
            if (i4 >= 4) {
                break;
            }
            if (znc.h(i4).o() && !qk6.f(i4).J.isEmpty()) {
                qk6.q();
                break;
            }
            i4++;
        }
        J(true);
        xw7.e().k(xw7.m1, 4096);
        MediaController y = MediaController.y();
        ViewGroup view = this.p0.getView();
        this.w1 = view;
        y.L0 = view;
        org.telegram.messenger.a.x = false;
        pk7.u1(this.P).k5(null);
        J0();
        Utilities.d.b(new fp3((byte) 20));
        D(0);
        wy4 wy4Var = wy4.n;
        if (wy4Var != null) {
            wz0 wz0Var = wy4Var.l;
            if (wy4Var.e) {
                bm.r(wy4Var.k);
                if (!wy4Var.i && wz0Var.a < 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                wz0Var.a = -1L;
                wy4Var.i = false;
                wy4Var.d(i, 0);
            }
        }
        i0();
        p98 p98Var = this.z0;
        if (p98Var != null && p98Var.b.getVisibility() == 0) {
            this.p0.l();
            if (bm.S1()) {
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
                ((n98) obj2).l();
            }
        } else {
            this.p0.M();
            if (bm.S1()) {
                ActionBarLayout actionBarLayout3 = this.r0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.M();
                }
                ActionBarLayout actionBarLayout4 = this.q0;
                if (actionBarLayout4 != null) {
                    actionBarLayout4.M();
                }
            }
        }
        ConnectionsManager.getInstance(this.P).setAppPaused(false, false);
        R0();
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            mn8 mn8Var = s0.f0;
            if (mn8Var != null) {
                mn8Var.invalidate();
                bm.h3(new cm7(s0, 0, (byte) 9), 100L);
            }
            ctc ctcVar = s0.G2;
            if (ctcVar != null) {
                ctcVar.o0(ctcVar.S() + 1);
                if (s0.Z2) {
                    s0.G2.r0(true);
                }
            }
            sm8 sm8Var = s0.M1;
            if (sm8Var != null && (kl9Var = sm8Var.x0.d) != null) {
                kl9Var.postRunnable(kl9Var.x);
            }
        }
        xnb xnbVar = xnb.H2;
        if (xnbVar != null) {
            xnbVar.P();
        }
        G();
        if (znc.h(znc.t0).a0 != null) {
            int i6 = znc.t0;
            N0(i6, znc.h(i6).a0);
        } else {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = hqa.g1;
            if (tL_help_appUpdate != null && tL_help_appUpdate.can_not_skip) {
                int i7 = znc.t0;
                if (this.C0 == null) {
                    ?? frameLayout = new FrameLayout(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = p0c.X5;
                    frameLayout.x = new GradientDrawable(orientation, new int[]{p0c.v0(null, i8, false), 0});
                    frameLayout.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{p0c.v0(null, i8, false), 0});
                    r1c.h(i8, null, frameLayout);
                    int i9 = (int) (bm.m / bm.p);
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, bm.M(176.0f) + bm.m));
                    ?? imageView = new ImageView(this);
                    imageView.f(2131624171, 108, 108, null);
                    imageView.d();
                    imageView.getAnimatedDrawable().G(1);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setPadding(0, 0, 0, bm.M(14.0f));
                    frameLayout2.addView((View) imageView, o6f.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    imageView.setOnClickListener(new am0(frameLayout));
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    frameLayout.f = scrollView;
                    bm.y3(scrollView, p0c.v0(null, p0c.m8, false));
                    scrollView.setPadding(0, bm.M(16.0f), 0, bm.M(16.0f));
                    scrollView.setClipToPadding(false);
                    frameLayout.addView(scrollView, o6f.d(-1, -1.0f, 51, 27.0f, i9 + 178, 27.0f, 130.0f));
                    scrollView.addView(frameLayout3);
                    TextView textView = new TextView(this);
                    int i10 = p0c.A6;
                    r1c.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(bm.o());
                    textView.setText(wi6.M0(2131743293, null));
                    frameLayout3.addView(textView, o6f.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    frameLayout.a = textView2;
                    r1c.X(textView2, i10, null);
                    r1c.G(textView2, p0c.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new xl((byte) 0));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                    frameLayout3.addView(textView2, o6f.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    kd kdVar = new kd(this, (byte) 3);
                    frameLayout.d = kdVar;
                    kdVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    kdVar.setBackgroundDrawable(g0c.f(p0c.xi, 4.0f));
                    kdVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    frameLayout.addView(kdVar, o6f.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    kdVar.setOnClickListener(new am0(frameLayout, this));
                    TextView textView3 = new TextView(this);
                    frameLayout.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(bm.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    kdVar.addView(textView3, o6f.e(-2, -2, 17));
                    kd kdVar2 = new kd((byte) 4, this, (Object) frameLayout);
                    frameLayout.c = kdVar2;
                    kdVar2.setWillNotDraw(false);
                    kdVar2.setAlpha(0.0f);
                    kdVar2.setScaleX(0.1f);
                    kdVar2.setScaleY(0.1f);
                    kdVar2.setVisibility(4);
                    hd9 hd9Var = new hd9(kdVar2);
                    frameLayout.e = hd9Var;
                    hd9Var.d(null, true, false);
                    hd9Var.o = -1;
                    kdVar.addView(kdVar2, o6f.e(36, 36, 17));
                    this.C0 = frameLayout;
                    this.y0.addView((View) frameLayout, o6f.c(-1.0f, -1));
                }
                bm0 bm0Var = this.C0;
                bm0Var.w = 0;
                bm0Var.n = tL_help_appUpdate;
                bm0Var.s = i7;
                TLRPC.Document document = tL_help_appUpdate.document;
                if (document instanceof TLRPC.TL_document) {
                    bm0Var.r = uf4.t(null, document);
                }
                if (bm0Var.getVisibility() != 0) {
                    bm0Var.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_appUpdate.text);
                fc7.b(spannableStringBuilder, tL_help_appUpdate.entities, false, false, false, false, 0);
                bm0Var.a.setText(spannableStringBuilder);
                boolean z2 = tL_help_appUpdate.document instanceof TLRPC.TL_document;
                TextView textView4 = bm0Var.b;
                if (z2) {
                    textView4.setText(wi6.M0(2131743299, null).concat(String.format(Locale.US, " (%1$s)", bm.j0(tL_help_appUpdate.document.size, false, false))));
                } else {
                    textView4.setText(wi6.M0(2131743299, null));
                }
                xw7.f(bm0Var.s).b(bm0Var, xw7.a2);
                xw7.f(bm0Var.s).b(bm0Var, xw7.b2);
                xw7.f(bm0Var.s).b(bm0Var, xw7.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.G = Settings.canDrawOverlays(this);
        yyc.a(this);
        hyc hycVar = hyc.m1;
        if (hycVar != null) {
            if (yyc.d() != null) {
                yyc.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                hycVar.y();
            } else if (VoIPService.getSharedState() == null) {
                hycVar.u0.b();
            }
            hycVar.J0 = ((KeyguardManager) hycVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (yyc.d() != null) {
                yyc.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (yyc.d() != null) {
            yyc.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = c1b.n;
        if (hashMap != null) {
            for (c1b c1bVar : hashMap.values()) {
                b1b b1bVar = c1bVar.f;
                if (b1bVar != null) {
                    b1bVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        xt xtVar = N1;
        if (xtVar != null) {
            xtVar.run();
            N1 = null;
        }
        pk7 u1 = pk7.u1(this.P);
        if (!u1.x3.contains("SETUP_LOGIN_EMAIL") && !u1.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            return;
        }
        Utilities.d.b(new ai7(pk7.u1(this.P), (byte) 10));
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
        tp4 tp4Var;
        super.onStop();
        da5 da5Var = s2f.b;
        if (da5Var != null && da5Var.e == this && Build.VERSION.SDK_INT < 30) {
            da5 da5Var2 = s2f.b;
            if (!da5Var2.f) {
                da5Var2.c("AUTH_CANCELED");
                s2f.b.e();
            }
        }
        this.u1 = false;
        xe3 c = xe3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.a = false;
            ((ltb) c.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                zo8 zo8Var = (zo8) arrayList.get(i);
                byte b = zo8Var.c;
                wo8 wo8Var = zo8Var.a;
                if (b == 1 && (tp4Var = zo8Var.e) != null && !tp4Var.g && wo8Var.w0()) {
                    wo8Var.c();
                    zo8Var.e();
                }
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().h1();
        }
        s11.z(this);
        org.telegram.messenger.a.y = true;
        qh5.k(this);
        jg5 jg5Var = jg5.o5;
        if (jg5Var != null) {
            jg5Var.i1();
        }
        y1a y1aVar = y1a.Q0;
        if (y1aVar != null) {
            y1aVar.I0 = true;
            y1aVar.v();
        }
    }

    @Override
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.h1 = false;
    }

    @Override
    public final void onUserLeaveHint() {
        ((ltb) xe3.c().e).g();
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
                ((org.telegram.ui.ActionBar.e) xr1.p(1, actionBarLayout.V0)).onUserLeaveHint();
            }
            l6 l6Var = actionBarLayout.H;
            if (l6Var != null) {
                l6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, r11 r11Var) {
        if (r11Var != null) {
            r11Var.d();
        }
        pk7 u1 = pk7.u1(i);
        u1.c2().a(str, null, new k86((byte) 0, i, this, u1, r11Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        ArrayList arrayList;
        gib a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i < jArr2.length) {
                TLRPC.User Z1 = pk7.u1(this.P).Z1(Long.valueOf(jArr2[i]));
                if (Z1 != null && !Z1.stories_hidden) {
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
            yhb Q1 = pk7.u1(this.P).Q1();
            if (z2) {
                arrayList = Q1.h;
            } else {
                arrayList = Q1.g;
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            boolean z3 = z2;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            if (!z3) {
                ArrayList arrayList5 = new ArrayList();
                for (int i2 = 0; i2 < jArr2.length; i2++) {
                    TLRPC.User Z12 = pk7.u1(this.P).Z1(Long.valueOf(jArr2[i2]));
                    if (Z12 == null || !Z12.stories_hidden) {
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
                    i4 = pdf.c(i4, 1, jArr2[i4], arrayList4);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = pdf.c(i4, 1, jArr2[i4], arrayList3);
                }
            }
            if (!arrayList4.isEmpty() && z) {
                pk7 u1 = pk7.u1(this.P);
                int[] iArr = {arrayList4.size()};
                sz5 sz5Var = new sz5(this, iArr, jArr2, (byte) 9);
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    long longValue = ((Long) arrayList4.get(i5)).longValue();
                    TLMethod_stories_getPeerStories tLMethod_stories_getPeerStories = new TLMethod_stories_getPeerStories();
                    TLRPC.InputPeer l1 = u1.l1(longValue);
                    tLMethod_stories_getPeerStories.peer = l1;
                    if (l1 instanceof TLRPC.TL_inputPeerEmpty) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.P).sendRequest(tLMethod_stories_getPeerStories, new ig7(u1, longValue, sz5Var, (byte) 3));
                    }
                }
                return;
            }
            long e = znc.h(this.P).e();
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                long n = qi3.n(((TL_stories.PeerStories) arrayList2.get(i6)).peer);
                if (n != e && !arrayList3.contains(Long.valueOf(n)) && Q1.K(n)) {
                    arrayList3.add(Long.valueOf(n));
                }
            }
            if (!arrayList3.isEmpty()) {
                if (R instanceof om3) {
                    try {
                        a = gib.a(((om3) R).F0.h);
                    } catch (Exception unused) {
                    }
                    gib gibVar = a;
                    R.getOrCreateStoryViewer().z();
                    R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, gibVar, false);
                }
                a = null;
                gib gibVar2 = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList3, 0, null, null, gibVar2, false);
            }
        }
    }

    @Override
    public final boolean r(defpackage.om3 r49, java.util.ArrayList r50, final java.lang.CharSequence r51, boolean r52, boolean r53, int r54, final int r55, defpackage.scc r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.r(om3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, scc):boolean");
    }

    public final void r0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        rhb rhbVar;
        rhb z2;
        fc7 f;
        fc7 f2;
        TL_stories.StoryItem storyItem2;
        yhb Q1 = pk7.u1(this.P).Q1();
        TL_stories.PeerStories x = Q1.x(j);
        gib gibVar = null;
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
                    if (R instanceof om3) {
                        try {
                            gibVar = gib.a(((om3) R).F0.h);
                        } catch (Exception unused) {
                        }
                    }
                    gib gibVar2 = gibVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().w1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, gibVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            rhb z3 = Q1.z(0, -1, j, true);
            if (z3 != null && (f2 = z3.f(i)) != null) {
                storyItem = f2.l;
            } else {
                z3 = null;
            }
            if (storyItem == null && (z2 = Q1.z(1, -1, j, true)) != null && (f = z2.f(i)) != null) {
                storyItem = f.l;
                rhbVar = z2;
            } else {
                rhbVar = z3;
            }
            if (storyItem != null && rhbVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof om3) {
                    try {
                        gibVar = gib.a(((om3) R2).F0.h);
                    } catch (Exception unused2) {
                    }
                }
                gib gibVar3 = gibVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().w1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, rhbVar, null, gibVar3, false);
                return;
            }
        }
        TLMethod_stories_getStoriesByID tLMethod_stories_getStoriesByID = new TLMethod_stories_getStoriesByID();
        tLMethod_stories_getStoriesByID.peer = pk7.u1(this.P).l1(j);
        tLMethod_stories_getStoriesByID.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.P).sendRequest(tLMethod_stories_getStoriesByID, new i86(this, i, j, z));
    }

    public final void s0(TLRPC.TL_theme tL_theme, TLRPC.TL_wallPaper tL_wallPaper, o0c o0cVar) {
        int i = o0cVar.g0;
        boolean z = false;
        n0c d = o0cVar.d(tL_theme, this.P, 0);
        o0cVar.a0 = o0cVar.Z;
        o0cVar.u(d.a);
        d.s = tL_wallPaper;
        if (i != o0cVar.g0) {
            z = true;
        }
        u0(new k3c(o0cVar, z, 0, false, false));
    }

    @Override
    public final void setRequestedOrientation(int i) {
        bm.g = -10;
        bm.h = -10;
        bm.i = null;
        super.setRequestedOrientation(i);
    }

    @Override
    public final boolean t(defpackage.om3 r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t(om3):boolean");
    }

    public final void t0(final int r16, int r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, org.telegram.tgnet.TLRPC.TL_forumTopic r20, final java.lang.Runnable r21, final java.lang.String r22, final java.lang.Integer r23, final byte[] r24, final int r25, final java.util.ArrayList r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.t0(int, int, org.telegram.tgnet.TLRPC$Chat, int, org.telegram.tgnet.TLRPC$TL_forumTopic, java.lang.Runnable, java.lang.String, java.lang.Integer, byte[], int, java.util.ArrayList, int):void");
    }

    public final void u0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) O()).R(eVar);
    }

    public final boolean v0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) O()).T(eVar, z, z2);
    }

    public final void w0(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i < arrayList.size()) {
                if (arrayList.get(i) instanceof by0) {
                    by0 by0Var = (by0) arrayList.get(i);
                    if (by0Var.isShowing() && by0Var.J == j) {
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
                r54 u = this.p0.u();
                if (u != null && u.sheetsStack != null) {
                    for (int i3 = 0; i3 < u.sheetsStack.size(); i3++) {
                        if (u.sheetsStack.get(i3).s()) {
                            u.sheetsStack.get(i3);
                        }
                    }
                }
                j86 j86Var = new j86(this, (byte) 0);
                TLRPC.User Z1 = pk7.u1(this.P).Z1(Long.valueOf(j));
                if (Z1 != null) {
                    j86Var.a(Z1);
                    return;
                } else {
                    en7.a0(this.P).a.b(new bh2(this, j, j86Var, (byte) 27));
                    return;
                }
            }
        }
    }

    public final void x0(Long l, n86 n86Var, r11 r11Var, yd2 yd2Var) {
        gi1 G0 = pk7.u1(this.P).G0();
        if (r11Var != null) {
            r11Var.d();
        }
        G0.a(l.longValue(), new db5(this, r11Var, n86Var, G0, l, yd2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final r11 r11Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final TLRPC.User user, final n86 n86Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        TLMethod_messages_getBotApp tLMethod_messages_getBotApp = new TLMethod_messages_getBotApp();
        TLRPC.TL_inputBotAppShortName tL_inputBotAppShortName = new TLRPC.TL_inputBotAppShortName();
        tL_inputBotAppShortName.bot_id = pk7.u1(i).s1(user);
        tL_inputBotAppShortName.short_name = str26;
        tLMethod_messages_getBotApp.app = tL_inputBotAppShortName;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getBotApp, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.G1;
                final r11 r11Var2 = r11Var;
                if (r11Var2 != null) {
                    r11Var2.b();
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
                    bm.g3(new Runnable() {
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
                            launchActivity2.C0(i13, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, z24, num5, l5, l6, num6, str71, hashMap3, str72, str73, str74, str75, tL_wallPaper3, str76, str77, str78, str79, z25, str80, z26 ? 1 : 0, i8, str53, str54, str55, null, null, r11Var2, z13, i9, false, i10, i11, null, null, z20, str56, z14, z15, z16, z21, z22, str57, null, z23, null);
                        }
                    });
                    return;
                }
                final TLRPC.TL_messages_botApp tL_messages_botApp = (TLRPC.TL_messages_botApp) tLObject;
                final n86 n86Var2 = n86Var;
                final TLRPC.User user2 = user;
                final String str58 = str27;
                final boolean z24 = z6;
                final boolean z25 = z5;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        e eVar;
                        String str59 = LaunchActivity.G1;
                        n86Var2.run();
                        AtomicBoolean atomicBoolean = new AtomicBoolean();
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.e0;
                        ya5 ya5Var = null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            eVar = (e) o40.h(1, arrayList);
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
                        x76 x76Var = new x76(launchActivity2, eVar, i13, user3, tL_messages_botApp2, atomicBoolean, str60, z26, z27, z28, z29);
                        if (z24) {
                            x76Var.run();
                        } else if (tL_messages_botApp2.inactive && z25) {
                            zh3 zh3Var = new zh3(x76Var, (byte) 22);
                            r11 r11Var3 = r11Var2;
                            if (r11Var3 != null) {
                                ya5Var = new ya5(r11Var3, (byte) 29);
                            }
                            qbd.a(launchActivity2, zh3Var, ya5Var);
                        } else if (!tL_messages_botApp2.request_write_access && !z29) {
                            x76Var.run();
                        } else {
                            dk.m(eVar, atomicBoolean, user3, x76Var);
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
        ofArgb.addUpdateListener(new h86(this, (byte) 1));
        this.D1.addListener(new eo(this, i, (byte) 5));
        this.D1.setInterpolator(a73.h);
        this.D1.setDuration(320L);
        this.D1.start();
    }

    public final void z0(boolean z) {
        ActionBarLayout actionBarLayout = this.q0;
        if (actionBarLayout != null) {
            actionBarLayout.V(z, z);
        } else {
            this.p0.V(z, z);
        }
    }

    @Override
    public final void e(int[] iArr) {
    }
}
