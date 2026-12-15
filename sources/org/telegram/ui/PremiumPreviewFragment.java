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
import org.telegram.ui.ActionBar.ActionBarLayout;
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements qv7 {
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
    public vt8 M;
    public dv8 N;
    public int O;
    public int P;
    public th4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public pu8 V;
    public c5b W;
    public boolean X;
    public int Y;
    public int Z;
    public gg9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public ju8 e0;
    public ru8 f;
    public lt8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final xt8 n0;
    public final xt8 o0;
    public xw5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public gc4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public lu8 v0;
    public int w;
    public an0 w0;
    public int x;
    public final tt3 x0;
    public int y;
    public final tm0 y0;
    public final tm0 z0;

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
        this.n0 = new xt8(gyb.yk, gyb.zk, gyb.Ak, gyb.Bk, null);
        this.p0 = xw5.e;
        xt8 xt8Var = new xt8(gyb.uk, gyb.vk, -1, -1, null);
        this.o0 = xt8Var;
        xt8Var.m = true;
        xt8Var.o = 0.0f;
        xt8Var.p = 0.0f;
        xt8Var.q = 1.0f;
        xt8Var.b = 0.0f;
        xt8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!gyb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        rq4 rq4Var = new rq4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            tt3 tt3Var = new tt3(true);
            this.x0 = tt3Var;
            p55 p55Var = new p55(null);
            p55Var.d = tt3Var;
            p55Var.e = -3;
            p55Var.f = rq4Var;
            this.y0 = new tm0(p55Var, p55Var, p55Var);
        } else {
            this.x0 = null;
            this.y0 = new tm0(rq4Var, rq4Var, rq4Var);
        }
        this.z0 = new tm0(rq4Var, rq4Var, rq4Var);
    }

    public static void p0(org.telegram.ui.ActionBar.e eVar, ru8 ru8Var, String str, oj0 oj0Var) {
        int currentAccount;
        Activity activity;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = o21.a;
        if (eVar == null) {
            currentAccount = ilc.t0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (oj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        if (ru8Var == null && (tL_help_premiumPromo = sy6.d0(i).E) != null) {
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
                    ru8Var = new ru8(tL_premiumSubscriptionOption3);
                } else if (i3 == 12) {
                    ru8Var = new ru8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        ru8 ru8Var2 = ru8Var;
        v0();
        if (o21.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.I1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (ru8Var2 != null && (tL_premiumSubscriptionOption = ru8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.X0 = true;
                    }
                    v11.u(launchActivity, ru8Var2.a.bot_url);
                    return;
                }
                oj7 s1 = oj7.s1(i);
                if (!TextUtils.isEmpty(s1.n4.N0.f)) {
                    launchActivity.X0 = true;
                    launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + s1.n4.N0.f + "?start=" + str)), null);
                    return;
                } else if (!TextUtils.isEmpty(s1.n4.P0.f)) {
                    launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + s1.n4.P0.f)), null);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        ux8 ux8Var = mj0.l;
        if (ux8Var != null && !ux8Var.h.isEmpty()) {
            if (ru8Var2.f == null) {
                ru8Var2.f = mj0.l;
            }
            ru8Var2.a();
            if (ru8Var2.g == null) {
                return;
            }
            mj0.h().p("subs", new ao(eVar, i, oj0Var, ru8Var2, (byte) 8));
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
        oj7 s1 = oj7.s1(i);
        SparseIntArray sparseIntArray = s1.H0;
        if (!z) {
            arrayList.add(new qu8(29, 2131231134, ki6.M0(2131746697, null), ki6.M0(2131746696, null)));
            arrayList.add(new qu8(30, 2131231153, ki6.M0(2131746695, null), ki6.M0(2131746694, null)));
            arrayList.add(new qu8(31, 2131231138, ki6.M0(2131746693, null), ki6.M0(2131746692, null)));
            arrayList.add(new qu8(32, 2131232597, ki6.M0(2131746701, null), ki6.M0(2131746700, null)));
            arrayList.add(new qu8(33, 2131231148, ki6.M0(2131746708, null), ki6.M0(2131746707, null)));
            arrayList.add(new qu8(34, 2131231149, ki6.M0(2131746703, null), ki6.M0(2131746702, null)));
            arrayList.add(new qu8(37, 2131231152, ki6.M0(2131746706, null), ki6.M0(2131746705, null)));
            arrayList.add(new qu8(36, 2131231154, ki6.M0(2131746699, null), ki6.M0(2131746698, null)));
        } else {
            arrayList.add(new qu8(12, 2131231155, ki6.M0(2131746660, null), ki6.M0(2131746659, null)));
            arrayList.add(new qu8(35, 2131232598, ki6.M0(2131746646, null), ki6.M0(2131746645, null)));
            arrayList.add(new qu8(14, 2131231151, ki6.M0(2131746658, null), ki6.M0(2131746657, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((qu8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = o21.a;
                }
            }
        }
        Collections.sort(arrayList, new zf7(s1, (byte) 3));
    }

    public static void s0(int i, ArrayList arrayList) {
        oj7 s1 = oj7.s1(i);
        String M0 = ki6.M0(2131746642, null);
        gs gsVar = s1.n4;
        arrayList.add(new qu8(0, 2131232316, M0, ki6.a0(null, null, 2131746641, Integer.valueOf(gsVar.v3.f()), Integer.valueOf(gsVar.j1.f()), Integer.valueOf(gsVar.n1.f()), Integer.valueOf(gsVar.o1.f()), 4)));
        arrayList.add(new qu8(14, 2131232164, ki6.M0(2131746618, null), ki6.a0(null, null, 2131746617, new Object[0])));
        arrayList.add(new qu8(1, 2131232325, ki6.M0(2131746608, null), ki6.M0(2131746607, null)));
        arrayList.add(new qu8(2, 2131232322, ki6.M0(2131746656, null), ki6.M0(2131746655, null)));
        arrayList.add(new qu8(8, 2131232326, ki6.M0(2131746606, null), ki6.M0(2131746605, null)));
        arrayList.add(new qu8(3, 2131232311, ki6.M0(2131746636, null), ki6.M0(2131746635, null)));
        arrayList.add(new qu8(4, 2131232321, ki6.M0(2131746626, null), ki6.M0(2131746625, null)));
        arrayList.add(new qu8(5, 2131232323, ki6.M0(2131746620, null), ki6.M0(2131746619, null)));
        arrayList.add(new qu8(11, 2131232314, ki6.M0(2131746651, null), ki6.M0(2131746650, null)));
        arrayList.add(new qu8(9, 2131231867, ki6.M0(2131746669, null), ki6.M0(2131746668, null)));
        arrayList.add(new qu8(6, 2131232313, ki6.M0(2131746631, null), ki6.M0(2131746630, null)));
        arrayList.add(new qu8(27, 2131231136, ki6.M0(2131746633, null), ki6.M0(2131746632, null)));
        arrayList.add(new qu8(7, 2131232312, ki6.M0(2131746666, null), ki6.M0(2131746665, null)));
        arrayList.add(new qu8(24, 2131232598, ki6.M0(2131746615, null), ki6.M0(2131746613, null)));
        arrayList.add(new qu8(10, 2131232315, ki6.M0(2131746664, null), ki6.M0(2131746663, null)));
        arrayList.add(new qu8(12, 2131232597, ki6.M0(2131746648, null), ki6.M0(2131746647, null)));
        arrayList.add(new qu8(13, 2131232324, ki6.M0(2131746610, null), ki6.M0(2131746609, null)));
        arrayList.add(new qu8(22, 2131232599, ki6.M0(2131746603, null), ki6.M0(2131746602, null)));
        arrayList.add(new qu8(23, 2131232595, ki6.M0(2131746629, null), ki6.M0(2131746628, null)));
        arrayList.add(new qu8(26, 2131231866, ki6.M0(2131746644, null), ki6.M0(2131746643, null)));
        arrayList.add(new qu8(28, 2131231150, ki6.M0(2131743808, null), ki6.M0(2131746661, null)));
        arrayList.add(new qu8(38, 2131231863, ki6.M0(2131746653, null), ki6.M0(2131746652, null)));
        arrayList.add(new qu8(39, 2131232315, ki6.M0(2131746612, null), ki6.M0(2131746611, null)));
        arrayList.add(new qu8(41, 2131231175, ki6.M0(2131746622, null), ki6.M0(2131746621, null)));
        arrayList.add(new qu8(42, 2131232594, ki6.M0(2131746671, null), ki6.M0(2131746670, null)));
        arrayList.add(new qu8(43, 2131232596, ki6.M0(2131746624, null), ki6.M0(2131746623, null)));
        SparseIntArray sparseIntArray = s1.G0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((qu8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = o21.a;
                }
            }
        }
        Collections.sort(arrayList, new zf7(s1, (byte) 4));
    }

    public static java.lang.String t0(int r14, defpackage.ru8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.t0(int, ru8):java.lang.String");
    }

    public static void v0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(ilc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(ilc.t0).sendRequest(tL_help_saveAppLog, new eh2((byte) 0));
    }

    public static void w0(int i, int i2) {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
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
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new eh2((byte) 0));
    }

    public static void x0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ilc.t0);
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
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
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        connectionsManager.sendRequest(tL_help_saveAppLog, new eh2((byte) 0));
    }

    public final void A0() {
        int i;
        int i2;
        zw4 zw4Var;
        if (this.V != null && this.actionBar != null) {
            boolean z = this.i0;
            if (z) {
                i = gyb.A6;
            } else {
                i = gyb.Ck;
            }
            int v0 = gyb.v0(null, i, false);
            if (v0 != this.u0) {
                this.u0 = v0;
                this.actionBar.L(v0, true);
                this.actionBar.L(v0, false);
            }
            int i3 = gyb.Ck;
            int o = hp2.o(gyb.v0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.q0 != o) {
                aVar.K(o, false);
            }
            this.W.a.g();
            pu8 pu8Var = this.V;
            if (pu8Var != null) {
                TextView textView = pu8Var.a;
                if (z) {
                    i2 = gyb.A6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(gyb.v0(null, i2, false));
                TextView textView2 = this.V.b;
                if (z) {
                    i3 = gyb.A6;
                }
                textView2.setTextColor(gyb.v0(null, i3, false));
                gc4 gc4Var = this.V.d;
                if (gc4Var != null && (zw4Var = gc4Var.b) != null) {
                    if (z) {
                        zw4Var.z = gyb.Gk;
                        zw4Var.A = gyb.Hk;
                    }
                    zw4Var.b();
                }
            }
            y0();
        }
    }

    public final void B0(boolean z) {
        gc4 gc4Var;
        if (z != this.a0) {
            this.a0 = z;
            pu8 pu8Var = this.V;
            if (pu8Var != null && (gc4Var = pu8Var.d) != null) {
                gc4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void C0() {
        boolean z;
        ru8 ru8Var;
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
        if (getUserConfig().p() && ((ru8Var = this.f) == null || ru8Var.a.months >= ((ru8) this.d.get(this.e)).a.months || this.q0)) {
            z = false;
        } else {
            z = true;
        }
        bm.W3(frameLayout, z, 1.0f, true, false);
        if (this.K.getVisibility() == 0) {
            i6 = bm.M(64.0f);
        }
        th4 th4Var = this.Q;
        th4Var.M = (this.Y + i6) - bm.M(16.0f);
        th4Var.o1();
        this.Q.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        gc4 gc4Var;
        pu8 pu8Var = this.V;
        if (pu8Var != null && (gc4Var = pu8Var.d) != null && gc4Var.a) {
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
        int v0 = gyb.v0(null, gyb.xk, false);
        int v02 = gyb.v0(null, gyb.wk, false);
        int i = gyb.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, gyb.v0(null, i, false), gyb.v0(null, gyb.uk, false), gyb.v0(null, gyb.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new vt8(context, null);
        this.N = new dv8(context);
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
            ga9.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                sy6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                h51.a(this.currentAccount).c(null);
                if (getMessagesController().O0.isEmpty()) {
                    getMessagesController().l3();
                }
                a61 d = a61.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        }
        Rect rect = new Rect();
        Drawable e = o40.e(context, 2131232755);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(gyb.b5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = bm.m;
        this.e0 = new ju8(this, context);
        ktc ktcVar = new ktc(this.e0);
        ju8 ju8Var = this.e0;
        tm0 tm0Var = this.y0;
        tm0Var.h = ktcVar;
        tm0Var.i = ju8Var;
        ktc ktcVar2 = new ktc(this.e0);
        ju8 ju8Var2 = this.e0;
        tm0 tm0Var2 = this.z0;
        tm0Var2.h = ktcVar2;
        tm0Var2.i = ju8Var2;
        gg9 gg9Var = new gg9(context, null);
        this.a = gg9Var;
        gg9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new lm0(this, (byte) 7));
        this.a.I0(new iu8(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        gg9 gg9Var2 = this.a;
        th4 th4Var = new th4((bm.M(68.0f) + this.Y) - bm.M(16.0f), this.a);
        this.Q = th4Var;
        gg9Var2.setLayoutManager(th4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.k(new cp7(this, (byte) 6));
        this.V = new pu8(this, context);
        c5b c5bVar = new c5b(context);
        this.W = c5bVar;
        c5bVar.c();
        if (z) {
            c5b c5bVar2 = this.W;
            if (this.i0) {
                b5b b5bVar = c5bVar2.a;
                b5bVar.q = true;
                b5bVar.J = false;
                b5bVar.H = true;
                b5bVar.I = true;
                b5bVar.k = bm.M(-14.0f);
                b5b b5bVar2 = this.W.a;
                b5bVar2.x = (short) 2000;
                b5bVar2.y = (short) 3000;
                b5bVar2.r = (byte) 16;
                b5bVar2.G = false;
                b5bVar2.N = 28;
                b5bVar2.P = i;
            } else {
                b5b b5bVar3 = c5bVar2.a;
                b5bVar3.I = true;
                b5bVar3.k = bm.M(28.0f);
                b5b b5bVar4 = this.W.a;
                b5bVar4.x = (short) 2000;
                b5bVar4.y = (short) 3000;
                b5bVar4.r = (byte) 16;
                b5bVar4.G = false;
                b5bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, l3f.c(-2.0f, -1));
        this.e0.addView(this.V, l3f.c(-2.0f, -1));
        this.a.setOnItemClickListener(new al4(this, (byte) 22));
        this.e0.addView(this.a, l3f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        lt8 lt8Var = new lt8(getResourceProvider(), context, false);
        this.f0 = lt8Var;
        lt8Var.L = true;
        lt8Var.setClickable(false);
        lt8Var.w.setClickable(false);
        lt8Var.setStateListAnimator(null);
        z0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.L.addView(this.f0, l3f.c(-1.0f, -1));
        View view = this.L;
        rm0 c = tm0Var.c(view, null, false);
        c.q(u4e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        view.setBackground(c);
        v9f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, l3f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(tm0Var.c(this.K, null, false));
        an0Var.b(bm.M(40.0f), false);
        this.w0 = new an0(tm0Var.c(this.e0, null, false));
        this.K.setBackground(an0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, l3f.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).U0) {
            this.actionBar.setBackButtonImage(2131231247);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new qy5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, l3f.e(-1, -2, 48));
        A0();
        C0();
        this.V.d.m(200L);
        if (this.q0) {
            bm.g3(new iu8(this, (byte) 1), 400L);
        }
        sy6.d0(this.currentAccount).q1();
        x0(this.j0);
        View view2 = this.fragmentView;
        a88 a88Var = new a88(this, (byte) 14);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(view2, a88Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.o5;
        int i4 = uv7.l5;
        if (i == i3 || i == i4) {
            z0(false);
            this.V.a();
        }
        if (i != uv7.k5 && i != i4) {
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
    public final kw3 getEdgeToEdgeSupportMode() {
        return kw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return naf.a(new b20(this, (byte) 14), gyb.uk, gyb.vk, gyb.wk, gyb.xk, gyb.yk, gyb.zk, gyb.Ak, gyb.Bk, gyb.Ck, gyb.Ek, gyb.Fk, gyb.Dk, gyb.Ik);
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

    public final void o0() {
        tt3 tt3Var;
        if (Build.VERSION.SDK_INT >= 31 && (tt3Var = this.x0) != null) {
            this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - bm.M(132.0f), this.fragmentView.getMeasuredWidth(), bm.M(48.0f) + this.fragmentView.getMeasuredHeight());
            tt3Var.g(1, this.B0);
            tt3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        B0(false);
    }

    @Override
    public final boolean onFragmentCreate() {
        if (getMessagesController().N3()) {
            return false;
        }
        uv7.e().b(this, uv7.o5);
        uv7.e().b(this, uv7.k5);
        getNotificationCenter().b(this, uv7.l5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                xf4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            j3c.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.e().n(this, uv7.o5);
        uv7.e().n(this, uv7.k5);
        getNotificationCenter().n(this, uv7.l5);
    }

    @Override
    public final void onPause() {
        gc4 gc4Var;
        super.onPause();
        pu8 pu8Var = this.V;
        if (pu8Var != null && (gc4Var = pu8Var.d) != null) {
            gc4Var.setDialogVisible(true);
        }
        c5b c5bVar = this.W;
        if (c5bVar != null) {
            c5bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        gc4 gc4Var;
        super.onResume();
        pu8 pu8Var = this.V;
        if (pu8Var != null && (gc4Var = pu8Var.d) != null) {
            gc4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new dz(this, (byte) 17));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(gyb.b5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            c5b c5bVar = this.W;
            if (c5bVar != null && c5bVar.a != null && this.e0 != null) {
                A0();
            }
        } catch (Exception e) {
            cg4.g(e, true);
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
        pu8 pu8Var;
        if (this.e0.getMeasuredWidth() != 0 && this.e0.getMeasuredHeight() != 0 && (pu8Var = this.V) != null && pu8Var.d != null) {
            if (this.i0) {
                int f = hp2.f(0.5f, getThemedColor(gyb.vk), getThemedColor(gyb.b5));
                gc4 gc4Var = this.s0;
                gc4 gc4Var2 = this.V.d;
                if (gc4Var != gc4Var2 || this.t0 != f) {
                    this.s0 = gc4Var2;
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
            xt8 xt8Var = this.n0;
            xt8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), xt8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
        }
    }

    public final void z0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((ru8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (ki6.a0) {
                    z = false;
                }
                if (!o21.b() && (!mj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((ru8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(ki6.M0(2131748497, null), null, z);
                    this.L.setOnClickListener(new f20((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.f0.b(t0(this.currentAccount, (ru8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new gc7(this, (byte) 29));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
