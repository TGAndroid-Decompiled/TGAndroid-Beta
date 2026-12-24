package org.telegram.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_saveAppLog;
import org.telegram.ui.ActionBar.ActionBarLayout;
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements tw7 {
    public jc0 A0;
    public final ArrayList B0;
    public final RectF C0;
    public Drawable D0;
    public int E;
    public int E0;
    public int F;
    public int G;
    public int H;
    public int I;
    public Drawable J;
    public FrameLayout K;
    public FrameLayout L;
    public mv8 M;
    public uw8 N;
    public int O;
    public int P;
    public qh4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public hw8 V;
    public v6b W;
    public boolean X;
    public int Y;
    public int Z;
    public bi9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public bw8 e0;
    public jw8 f;
    public cv8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final ov8 n0;
    public final ov8 o0;
    public hx5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public dc4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public dw8 v0;
    public int w;
    public ym0 w0;
    public int x;
    public final wt3 x0;
    public int y;
    public final sm0 y0;
    public final sm0 z0;

    public PremiumPreviewFragment(int i, String str) {
        super(null);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        boolean z = false;
        this.e = 0;
        this.R = new Paint(1);
        this.T = new Matrix();
        this.U = new Paint(1);
        Bitmap createBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        this.l0 = createBitmap;
        this.m0 = new Canvas(createBitmap);
        this.n0 = new ov8(p0c.yk, p0c.zk, p0c.Ak, p0c.Bk, null);
        this.p0 = hx5.e;
        ov8 ov8Var = new ov8(p0c.uk, p0c.vk, -1, -1, null);
        this.o0 = ov8Var;
        ov8Var.m = true;
        ov8Var.o = 0.0f;
        ov8Var.p = 0.0f;
        ov8Var.q = 1.0f;
        ov8Var.b = 0.0f;
        ov8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!p0c.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        fn4 fn4Var = new fn4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            wt3 wt3Var = new wt3(true);
            this.x0 = wt3Var;
            y55 y55Var = new y55(null);
            y55Var.d = wt3Var;
            y55Var.e = -3;
            y55Var.f = fn4Var;
            this.y0 = new sm0(y55Var, y55Var, y55Var);
        } else {
            this.x0 = null;
            this.y0 = new sm0(fn4Var, fn4Var, fn4Var);
        }
        this.z0 = new sm0(fn4Var, fn4Var, fn4Var);
    }

    public static void p0(org.telegram.ui.ActionBar.e eVar, jw8 jw8Var, String str, syd sydVar) {
        int currentAccount;
        Activity activity;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = l21.a;
        if (eVar == null) {
            currentAccount = znc.t0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (pk7.u1(i).y2()) {
            i5.b(i);
            return;
        }
        if (jw8Var == null && (tL_help_premiumPromo = uz6.e0(i).E) != null) {
            ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList = tL_help_premiumPromo.period_options;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption2 = arrayList.get(i2);
                i2++;
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption3 = tL_premiumSubscriptionOption2;
                int i3 = tL_premiumSubscriptionOption3.months;
                if (i3 == 1) {
                    jw8Var = new jw8(tL_premiumSubscriptionOption3);
                } else if (i3 == 12) {
                    jw8Var = new jw8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        jw8 jw8Var2 = jw8Var;
        v0();
        if (l21.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.L1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (jw8Var2 != null && (tL_premiumSubscriptionOption = jw8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.X0 = true;
                    }
                    s11.u(launchActivity, jw8Var2.a.bot_url);
                    return;
                }
                pk7 u1 = pk7.u1(i);
                if (!TextUtils.isEmpty(u1.n4.T0.f)) {
                    launchActivity.X0 = true;
                    launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + u1.n4.T0.f + "?start=" + str)), null);
                    return;
                } else if (!TextUtils.isEmpty(u1.n4.V0.f)) {
                    launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + u1.n4.V0.f)), null);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        jz8 jz8Var = mj0.l;
        if (jz8Var != null && !jz8Var.h.isEmpty()) {
            if (jw8Var2.f == null) {
                jw8Var2.f = mj0.l;
            }
            jw8Var2.a();
            if (jw8Var2.g == null) {
                return;
            }
            mj0.h().p("subs", new ao(eVar, i, sydVar, jw8Var2, (byte) 8));
        }
    }

    public static String q0(int i) {
        switch (i) {
            case 0:
                return "double_limits";
            case 1:
                return "more_upload";
            case 2:
                return "faster_download";
            case 3:
                return "no_ads";
            case 4:
                return "infinite_reactions";
            case 5:
                return "premium_stickers";
            case 6:
                return "profile_badge";
            case 7:
                return "animated_userpics";
            case 8:
                return "voice_to_text";
            case 9:
                return "advanced_chat_management";
            case 10:
                return "app_icons";
            case 11:
                return "animated_emoji";
            case 12:
                return "emoji_status";
            case 13:
                return "translations";
            case 14:
                return "stories";
            case 15:
                return "stories__stealth_mode";
            case 16:
                return "stories__permanent_views_history";
            case 17:
                return "stories__expiration_durations";
            case 18:
                return "stories__save_stories_to_gallery";
            case 19:
                return "stories__links_and_formatting";
            case 20:
                return "stories__priority_order";
            case 21:
                return "stories__caption";
            case 22:
                return "wallpapers";
            case 23:
                return "peer_colors";
            case 24:
                return "saved_tags";
            case 25:
                return "stories__quality";
            case 26:
                return "last_seen";
            case 27:
                return "message_privacy";
            case 28:
                return "business";
            case 29:
                return "business_location";
            case 30:
                return "business_hours";
            case 31:
                return "quick_replies";
            case 32:
                return "greeting_message";
            case 33:
                return "away_message";
            case 34:
                return "business_bots";
            case 35:
                return "folder_tags";
            case 36:
                return "business_intro";
            case 37:
                return "business_links";
            case 38:
                return "effects";
            case 39:
                return "todo";
            case 40:
                return "gifts";
            case 41:
                return "pm_noforwards";
            case 42:
                return "ai_compose";
            case 43:
                return "rich_formatting";
            default:
                return null;
        }
    }

    public static void r0(int i, ArrayList arrayList, boolean z) {
        pk7 u1 = pk7.u1(i);
        SparseIntArray sparseIntArray = u1.H0;
        if (!z) {
            arrayList.add(new iw8(29, 2131231134, wi6.M0(2131746647, null), wi6.M0(2131746646, null)));
            arrayList.add(new iw8(30, 2131231153, wi6.M0(2131746645, null), wi6.M0(2131746644, null)));
            arrayList.add(new iw8(31, 2131231138, wi6.M0(2131746643, null), wi6.M0(2131746642, null)));
            arrayList.add(new iw8(32, 2131232601, wi6.M0(2131746651, null), wi6.M0(2131746650, null)));
            arrayList.add(new iw8(33, 2131231148, wi6.M0(2131746658, null), wi6.M0(2131746657, null)));
            arrayList.add(new iw8(34, 2131231149, wi6.M0(2131746653, null), wi6.M0(2131746652, null)));
            arrayList.add(new iw8(37, 2131231152, wi6.M0(2131746656, null), wi6.M0(2131746655, null)));
            arrayList.add(new iw8(36, 2131231154, wi6.M0(2131746649, null), wi6.M0(2131746648, null)));
        } else {
            arrayList.add(new iw8(12, 2131231155, wi6.M0(2131746610, null), wi6.M0(2131746609, null)));
            arrayList.add(new iw8(35, 2131232602, wi6.M0(2131746596, null), wi6.M0(2131746595, null)));
            arrayList.add(new iw8(14, 2131231151, wi6.M0(2131746608, null), wi6.M0(2131746607, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((iw8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = l21.a;
                }
            }
        }
        Collections.sort(arrayList, new eh7(u1, (byte) 3));
    }

    public static void s0(int i, ArrayList arrayList) {
        pk7 u1 = pk7.u1(i);
        String M0 = wi6.M0(2131746592, null);
        gs gsVar = u1.n4;
        arrayList.add(new iw8(0, 2131232320, M0, wi6.a0(null, null, 2131746591, Integer.valueOf(gsVar.B3.f()), Integer.valueOf(gsVar.p1.f()), Integer.valueOf(gsVar.t1.f()), Integer.valueOf(gsVar.u1.f()), 4)));
        arrayList.add(new iw8(14, 2131232168, wi6.M0(2131746568, null), wi6.a0(null, null, 2131746567, new Object[0])));
        arrayList.add(new iw8(1, 2131232329, wi6.M0(2131746558, null), wi6.M0(2131746557, null)));
        arrayList.add(new iw8(2, 2131232326, wi6.M0(2131746606, null), wi6.M0(2131746605, null)));
        arrayList.add(new iw8(8, 2131232330, wi6.M0(2131746556, null), wi6.M0(2131746555, null)));
        arrayList.add(new iw8(3, 2131232315, wi6.M0(2131746586, null), wi6.M0(2131746585, null)));
        arrayList.add(new iw8(4, 2131232325, wi6.M0(2131746576, null), wi6.M0(2131746575, null)));
        arrayList.add(new iw8(5, 2131232327, wi6.M0(2131746570, null), wi6.M0(2131746569, null)));
        arrayList.add(new iw8(11, 2131232318, wi6.M0(2131746601, null), wi6.M0(2131746600, null)));
        arrayList.add(new iw8(9, 2131231871, wi6.M0(2131746619, null), wi6.M0(2131746618, null)));
        arrayList.add(new iw8(6, 2131232317, wi6.M0(2131746581, null), wi6.M0(2131746580, null)));
        arrayList.add(new iw8(27, 2131231136, wi6.M0(2131746583, null), wi6.M0(2131746582, null)));
        arrayList.add(new iw8(7, 2131232316, wi6.M0(2131746616, null), wi6.M0(2131746615, null)));
        arrayList.add(new iw8(24, 2131232602, wi6.M0(2131746565, null), wi6.M0(2131746563, null)));
        arrayList.add(new iw8(10, 2131232319, wi6.M0(2131746614, null), wi6.M0(2131746613, null)));
        arrayList.add(new iw8(12, 2131232601, wi6.M0(2131746598, null), wi6.M0(2131746597, null)));
        arrayList.add(new iw8(13, 2131232328, wi6.M0(2131746560, null), wi6.M0(2131746559, null)));
        arrayList.add(new iw8(22, 2131232603, wi6.M0(2131746553, null), wi6.M0(2131746552, null)));
        arrayList.add(new iw8(23, 2131232599, wi6.M0(2131746579, null), wi6.M0(2131746578, null)));
        arrayList.add(new iw8(26, 2131231870, wi6.M0(2131746594, null), wi6.M0(2131746593, null)));
        arrayList.add(new iw8(28, 2131231150, wi6.M0(2131743729, null), wi6.M0(2131746611, null)));
        arrayList.add(new iw8(38, 2131231867, wi6.M0(2131746603, null), wi6.M0(2131746602, null)));
        arrayList.add(new iw8(39, 2131232319, wi6.M0(2131746562, null), wi6.M0(2131746561, null)));
        arrayList.add(new iw8(41, 2131231175, wi6.M0(2131746572, null), wi6.M0(2131746571, null)));
        arrayList.add(new iw8(42, 2131232598, wi6.M0(2131746621, null), wi6.M0(2131746620, null)));
        arrayList.add(new iw8(43, 2131232600, wi6.M0(2131746574, null), wi6.M0(2131746573, null)));
        SparseIntArray sparseIntArray = u1.G0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((iw8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = l21.a;
                }
            }
        }
        Collections.sort(arrayList, new eh7(u1, (byte) 4));
    }

    public static java.lang.String t0(int r14, defpackage.jw8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.t0(int, jw8):java.lang.String");
    }

    public static void v0() {
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(znc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_help_saveAppLog, new eh2((byte) 0));
    }

    public static void w0(int i, int i2) {
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        String q0 = q0(i2);
        if (q0 != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = q0;
            tL_jsonObjectValue.value = tL_jsonString;
        } else {
            tL_jsonObjectValue.value = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "item";
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_help_saveAppLog, new eh2((byte) 0));
    }

    public static void x0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = connectionsManager.getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_show";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        if (str != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = str;
            tL_jsonNull = tL_jsonString;
        } else {
            tL_jsonNull = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "source";
        tL_jsonObjectValue.value = tL_jsonNull;
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        connectionsManager.sendRequest(tLMethod_help_saveAppLog, new eh2((byte) 0));
    }

    public final void A0() {
        int i;
        int i2;
        ex4 ex4Var;
        if (this.V != null && this.actionBar != null) {
            boolean z = this.i0;
            if (z) {
                i = p0c.A6;
            } else {
                i = p0c.Ck;
            }
            int v0 = p0c.v0(null, i, false);
            if (v0 != this.u0) {
                this.u0 = v0;
                this.actionBar.K(v0, true);
                this.actionBar.K(v0, false);
            }
            int i3 = p0c.Ck;
            int p = fp2.p(p0c.v0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.q0 != p) {
                aVar.J(p, false);
            }
            this.W.a.g();
            hw8 hw8Var = this.V;
            if (hw8Var != null) {
                TextView textView = hw8Var.a;
                if (z) {
                    i2 = p0c.A6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(p0c.v0(null, i2, false));
                TextView textView2 = this.V.b;
                if (z) {
                    i3 = p0c.A6;
                }
                textView2.setTextColor(p0c.v0(null, i3, false));
                dc4 dc4Var = this.V.d;
                if (dc4Var != null && (ex4Var = dc4Var.b) != null) {
                    if (z) {
                        ex4Var.z = p0c.Gk;
                        ex4Var.A = p0c.Hk;
                    }
                    ex4Var.b();
                }
            }
            y0();
        }
    }

    public final void B0(boolean z) {
        dc4 dc4Var;
        if (z != this.a0) {
            this.a0 = z;
            hw8 hw8Var = this.V;
            if (hw8Var != null && (dc4Var = hw8Var.d) != null) {
                dc4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void C0() {
        boolean z;
        jw8 jw8Var;
        this.y = -1;
        this.F = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.H = -1;
        this.showAdsRow = -1;
        this.I = -1;
        this.h = 1;
        this.n = true;
        int size = this.b.size() + 1;
        this.h = size;
        this.r = size;
        boolean z2 = this.h0;
        if (z2 && getUserConfig().p()) {
            int i = this.h;
            int i2 = i + 1;
            this.y = i;
            int i3 = i + 2;
            this.h = i3;
            this.s = i2;
            this.w = i3;
            int size2 = this.c.size() + i3;
            this.h = size2;
            this.x = size2;
        }
        int i4 = this.h;
        this.E = i4;
        this.h = i4 + 2;
        this.G = i4 + 1;
        if (z2 && getUserConfig().p()) {
            int i5 = this.h;
            this.H = i5;
            this.showAdsRow = i5 + 1;
            this.h = i5 + 3;
            this.I = i5 + 2;
        }
        FrameLayout frameLayout = this.K;
        int i6 = 0;
        if (getUserConfig().p() && ((jw8Var = this.f) == null || jw8Var.a.months >= ((jw8) this.d.get(this.e)).a.months || this.q0)) {
            z = false;
        } else {
            z = true;
        }
        bm.X3(frameLayout, z, 1.0f, true, false);
        if (this.K.getVisibility() == 0) {
            i6 = bm.M(64.0f);
        }
        qh4 qh4Var = this.Q;
        qh4Var.M = (this.Y + i6) - bm.M(16.0f);
        qh4Var.o1();
        this.Q.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        dc4 dc4Var;
        hw8 hw8Var = this.V;
        if (hw8Var != null && (dc4Var = hw8Var.d) != null && dc4Var.a) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.A0 = new jc0(this, (byte) 7);
        this.hasOwnBackground = true;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = p0c.v0(null, p0c.xk, false);
        int v02 = p0c.v0(null, p0c.wk, false);
        int i = p0c.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, p0c.v0(null, i, false), p0c.v0(null, p0c.uk, false), p0c.v0(null, p0c.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new mv8(context, null);
        this.N = new uw8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (!z) {
            s0(i2, arrayList);
        } else {
            r0(i2, arrayList, false);
            r0(this.currentAccount, arrayList2, true);
            bc9.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                uz6.e0(this.currentAccount).o0(tL_inputStickerSetShortName, false);
                e51.a(this.currentAccount).c(null);
                if (getMessagesController().O0.isEmpty()) {
                    getMessagesController().n3();
                }
                x51 d = x51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        }
        Rect rect = new Rect();
        Drawable e = o40.e(context, 2131232759);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(p0c.b5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = bm.m;
        this.e0 = new bw8(this, context);
        rwc rwcVar = new rwc(this.e0);
        bw8 bw8Var = this.e0;
        sm0 sm0Var = this.y0;
        sm0Var.h = rwcVar;
        sm0Var.i = bw8Var;
        rwc rwcVar2 = new rwc(this.e0);
        bw8 bw8Var2 = this.e0;
        sm0 sm0Var2 = this.z0;
        sm0Var2.h = rwcVar2;
        sm0Var2.i = bw8Var2;
        bi9 bi9Var = new bi9(context, null);
        this.a = bi9Var;
        bi9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new km0(this, (byte) 7));
        this.a.J0(new zv8(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        bi9 bi9Var2 = this.a;
        qh4 qh4Var = new qh4((bm.M(68.0f) + this.Y) - bm.M(16.0f), this.a);
        this.Q = qh4Var;
        bi9Var2.setLayoutManager(qh4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.l(new eq7(this, (byte) 6));
        this.V = new hw8(this, context);
        v6b v6bVar = new v6b(context);
        this.W = v6bVar;
        v6bVar.c();
        if (z) {
            v6b v6bVar2 = this.W;
            if (this.i0) {
                u6b u6bVar = v6bVar2.a;
                u6bVar.q = true;
                u6bVar.J = false;
                u6bVar.H = true;
                u6bVar.I = true;
                u6bVar.k = bm.M(-14.0f);
                u6b u6bVar2 = this.W.a;
                u6bVar2.x = (short) 2000;
                u6bVar2.y = (short) 3000;
                u6bVar2.r = (byte) 16;
                u6bVar2.G = false;
                u6bVar2.N = 28;
                u6bVar2.P = i;
            } else {
                u6b u6bVar3 = v6bVar2.a;
                u6bVar3.I = true;
                u6bVar3.k = bm.M(28.0f);
                u6b u6bVar4 = this.W.a;
                u6bVar4.x = (short) 2000;
                u6bVar4.y = (short) 3000;
                u6bVar4.r = (byte) 16;
                u6bVar4.G = false;
                u6bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, o6f.c(-2.0f, -1));
        this.e0.addView(this.V, o6f.c(-2.0f, -1));
        this.a.setOnItemClickListener(new wk4(this, (byte) 22));
        this.e0.addView(this.a, o6f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        cv8 cv8Var = new cv8(getResourceProvider(), context, false);
        this.f0 = cv8Var;
        cv8Var.N = true;
        cv8Var.setClickable(false);
        cv8Var.y.setClickable(false);
        cv8Var.setStateListAnimator(null);
        z0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.L.addView(this.f0, o6f.c(-1.0f, -1));
        View view = this.L;
        qm0 c = sm0Var.c(view, null, false);
        c.q(v7e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        view.setBackground(c);
        cdf.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, o6f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ym0 ym0Var = new ym0(sm0Var.c(this.K, null, false));
        ym0Var.b(bm.M(40.0f), false);
        this.w0 = new ym0(sm0Var.c(this.e0, null, false));
        this.K.setBackground(ym0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, o6f.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.actionBar.setBackButtonImage(2131231249);
        } else {
            this.actionBar.setBackButtonImage(2131231248);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 28));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, o6f.e(-1, -2, 48));
        A0();
        C0();
        this.V.d.m(200L);
        if (this.q0) {
            bm.h3(new zv8(this, (byte) 1), 400L);
        }
        uz6.e0(this.currentAccount).r1();
        x0(this.j0);
        View view2 = this.fragmentView;
        e78 e78Var = new e78(this, (byte) 17);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(view2, e78Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.r5;
        int i4 = xw7.o5;
        if (i == i3 || i == i4) {
            z0(false);
            this.V.a();
        }
        if (i != xw7.n5 && i != i4) {
            return;
        }
        this.V.b();
        this.V.a();
        C0();
        this.a.getAdapter().f();
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final lw3 getEdgeToEdgeSupportMode() {
        return lw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return sdf.a(new b20(this, (byte) 14), p0c.uk, p0c.vk, p0c.wk, p0c.xk, p0c.yk, p0c.zk, p0c.Ak, p0c.Bk, p0c.Ck, p0c.Ek, p0c.Fk, p0c.Dk, p0c.Ik);
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        return this.i0;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public final void n0() {
        wt3 wt3Var;
        if (Build.VERSION.SDK_INT >= 31 && (wt3Var = this.x0) != null) {
            this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - bm.M(132.0f), this.fragmentView.getMeasuredWidth(), bm.M(48.0f) + this.fragmentView.getMeasuredHeight());
            wt3Var.g(1, this.B0);
            wt3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        B0(false);
    }

    @Override
    public final boolean onFragmentCreate() {
        if (getMessagesController().P3()) {
            return false;
        }
        xw7.e().b(this, xw7.r5);
        xw7.e().b(this, xw7.n5);
        getNotificationCenter().b(this, xw7.o5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                uf4.I(this.currentAccount).a0(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            y5c.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.e().n(this, xw7.r5);
        xw7.e().n(this, xw7.n5);
        getNotificationCenter().n(this, xw7.o5);
    }

    @Override
    public final void onPause() {
        dc4 dc4Var;
        super.onPause();
        hw8 hw8Var = this.V;
        if (hw8Var != null && (dc4Var = hw8Var.d) != null) {
            dc4Var.setDialogVisible(true);
        }
        v6b v6bVar = this.W;
        if (v6bVar != null) {
            v6bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        dc4 dc4Var;
        super.onResume();
        hw8 hw8Var = this.V;
        if (hw8Var != null && (dc4Var = hw8Var.d) != null) {
            dc4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new dz(this, (byte) 18));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(p0c.b5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            v6b v6bVar = this.W;
            if (v6bVar != null && v6bVar.a != null && this.e0 != null) {
                A0();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final Dialog showDialog(Dialog dialog) {
        boolean z;
        Dialog showDialog = super.showDialog(dialog);
        if (showDialog != null) {
            z = true;
        } else {
            z = false;
        }
        B0(z);
        return showDialog;
    }

    public final void u0(int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.u0(int, android.view.View):void");
    }

    public final void y0() {
        hw8 hw8Var;
        if (this.e0.getMeasuredWidth() != 0 && this.e0.getMeasuredHeight() != 0 && (hw8Var = this.V) != null && hw8Var.d != null) {
            if (this.i0) {
                int f = fp2.f(0.5f, getThemedColor(p0c.vk), getThemedColor(p0c.b5));
                dc4 dc4Var = this.s0;
                dc4 dc4Var2 = this.V.d;
                if (dc4Var != dc4Var2 || this.t0 != f) {
                    this.s0 = dc4Var2;
                    this.t0 = f;
                    Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                    new Canvas(createBitmap).drawColor(f);
                    this.V.d.setBackgroundBitmap(createBitmap);
                    return;
                }
                return;
            }
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            ov8 ov8Var = this.n0;
            ov8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), ov8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
        }
    }

    public final void z0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((jw8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (wi6.a0) {
                    z = false;
                }
                if (!l21.b() && (!mj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((jw8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(wi6.M0(2131748448, null), null, z);
                    this.L.setOnClickListener(new f20((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.f0.b(t0(this.currentAccount, (jw8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new aw8(this, (byte) 0));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
