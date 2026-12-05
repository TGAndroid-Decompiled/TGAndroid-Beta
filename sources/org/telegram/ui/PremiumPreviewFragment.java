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
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements nt7 {
    public ks0 A0;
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
    public nr8 M;
    public us8 N;
    public int O;
    public int P;
    public wg4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public hs8 V;
    public k2b W;
    public boolean X;
    public int Y;
    public int Z;
    public td9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public bs8 e0;
    public js8 f;
    public dr8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final pr8 n0;
    public final pr8 o0;
    public nu5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public ib4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public ds8 v0;
    public int w;
    public pm0 w0;
    public int x;
    public final ws3 x0;
    public int y;
    public final jm0 y0;
    public final jm0 z0;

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
        this.n0 = new pr8(lvb.Gk, lvb.Hk, lvb.Ik, lvb.Jk, null);
        this.p0 = nu5.e;
        pr8 pr8Var = new pr8(lvb.Ck, lvb.Dk, -1, -1, null);
        this.o0 = pr8Var;
        pr8Var.m = true;
        pr8Var.o = 0.0f;
        pr8Var.p = 0.0f;
        pr8Var.q = 1.0f;
        pr8Var.b = 0.0f;
        pr8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!lvb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        nm4 nm4Var = new nm4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            ws3 ws3Var = new ws3(true);
            this.x0 = ws3Var;
            k35 k35Var = new k35(null);
            k35Var.d = ws3Var;
            k35Var.e = -3;
            k35Var.f = nm4Var;
            this.y0 = new jm0(k35Var, k35Var, k35Var);
        } else {
            this.x0 = null;
            this.y0 = new jm0(nm4Var, nm4Var, nm4Var);
        }
        this.z0 = new jm0(nm4Var, nm4Var, nm4Var);
    }

    public static void o0(org.telegram.ui.ActionBar.e eVar, js8 js8Var, String str, dj0 dj0Var) {
        int currentAccount;
        Activity activity;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = e21.a;
        if (eVar == null) {
            currentAccount = nic.t0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (kh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        if (js8Var == null && (tL_help_premiumPromo = sw6.d0(i).E) != null) {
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
                    js8Var = new js8(tL_premiumSubscriptionOption3);
                } else if (i3 == 12) {
                    js8Var = new js8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        js8 js8Var2 = js8Var;
        u0();
        if (e21.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.H1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (js8Var2 != null && (tL_premiumSubscriptionOption = js8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.X0 = true;
                    }
                    l11.u(launchActivity, js8Var2.a.bot_url);
                    return;
                }
                kh7 s1 = kh7.s1(i);
                if (!TextUtils.isEmpty(s1.n4.P0.f)) {
                    launchActivity.X0 = true;
                    launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + s1.n4.P0.f + "?start=" + str)), null);
                    return;
                } else if (!TextUtils.isEmpty(s1.n4.R0.f)) {
                    launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + s1.n4.R0.f)), null);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        nv8 nv8Var = bj0.l;
        if (nv8Var != null && !nv8Var.h.isEmpty()) {
            if (js8Var2.f == null) {
                js8Var2.f = bj0.l;
            }
            js8Var2.a();
            if (js8Var2.g == null) {
                return;
            }
            bj0.h().p("subs", new nn(eVar, i, dj0Var, js8Var2, (byte) 8));
        }
    }

    public static String p0(int i) {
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

    public static void q0(int i, ArrayList arrayList, boolean z) {
        kh7 s1 = kh7.s1(i);
        SparseIntArray sparseIntArray = s1.H0;
        if (!z) {
            arrayList.add(new is8(29, 2131231134, ag6.M0(2131746729, null), ag6.M0(2131746728, null)));
            arrayList.add(new is8(30, 2131231153, ag6.M0(2131746727, null), ag6.M0(2131746726, null)));
            arrayList.add(new is8(31, 2131231138, ag6.M0(2131746725, null), ag6.M0(2131746724, null)));
            arrayList.add(new is8(32, 2131232595, ag6.M0(2131746733, null), ag6.M0(2131746732, null)));
            arrayList.add(new is8(33, 2131231148, ag6.M0(2131746740, null), ag6.M0(2131746739, null)));
            arrayList.add(new is8(34, 2131231149, ag6.M0(2131746735, null), ag6.M0(2131746734, null)));
            arrayList.add(new is8(37, 2131231152, ag6.M0(2131746738, null), ag6.M0(2131746737, null)));
            arrayList.add(new is8(36, 2131231154, ag6.M0(2131746731, null), ag6.M0(2131746730, null)));
        } else {
            arrayList.add(new is8(12, 2131231155, ag6.M0(2131746692, null), ag6.M0(2131746691, null)));
            arrayList.add(new is8(35, 2131232596, ag6.M0(2131746678, null), ag6.M0(2131746677, null)));
            arrayList.add(new is8(14, 2131231151, ag6.M0(2131746690, null), ag6.M0(2131746689, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((is8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = e21.a;
                }
            }
        }
        Collections.sort(arrayList, new yd7(s1, (byte) 3));
    }

    public static void r0(int i, ArrayList arrayList) {
        kh7 s1 = kh7.s1(i);
        String M0 = ag6.M0(2131746674, null);
        tr trVar = s1.n4;
        arrayList.add(new is8(0, 2131232314, M0, ag6.a0(null, null, 2131746673, Integer.valueOf(trVar.x3.f()), Integer.valueOf(trVar.l1.f()), Integer.valueOf(trVar.p1.f()), Integer.valueOf(trVar.q1.f()), 4)));
        arrayList.add(new is8(14, 2131232162, ag6.M0(2131746650, null), ag6.a0(null, null, 2131746649, new Object[0])));
        arrayList.add(new is8(1, 2131232323, ag6.M0(2131746640, null), ag6.M0(2131746639, null)));
        arrayList.add(new is8(2, 2131232320, ag6.M0(2131746688, null), ag6.M0(2131746687, null)));
        arrayList.add(new is8(8, 2131232324, ag6.M0(2131746638, null), ag6.M0(2131746637, null)));
        arrayList.add(new is8(3, 2131232309, ag6.M0(2131746668, null), ag6.M0(2131746667, null)));
        arrayList.add(new is8(4, 2131232319, ag6.M0(2131746658, null), ag6.M0(2131746657, null)));
        arrayList.add(new is8(5, 2131232321, ag6.M0(2131746652, null), ag6.M0(2131746651, null)));
        arrayList.add(new is8(11, 2131232312, ag6.M0(2131746683, null), ag6.M0(2131746682, null)));
        arrayList.add(new is8(9, 2131231866, ag6.M0(2131746701, null), ag6.M0(2131746700, null)));
        arrayList.add(new is8(6, 2131232311, ag6.M0(2131746663, null), ag6.M0(2131746662, null)));
        arrayList.add(new is8(27, 2131231136, ag6.M0(2131746665, null), ag6.M0(2131746664, null)));
        arrayList.add(new is8(7, 2131232310, ag6.M0(2131746698, null), ag6.M0(2131746697, null)));
        arrayList.add(new is8(24, 2131232596, ag6.M0(2131746647, null), ag6.M0(2131746645, null)));
        arrayList.add(new is8(10, 2131232313, ag6.M0(2131746696, null), ag6.M0(2131746695, null)));
        arrayList.add(new is8(12, 2131232595, ag6.M0(2131746680, null), ag6.M0(2131746679, null)));
        arrayList.add(new is8(13, 2131232322, ag6.M0(2131746642, null), ag6.M0(2131746641, null)));
        arrayList.add(new is8(22, 2131232597, ag6.M0(2131746635, null), ag6.M0(2131746634, null)));
        arrayList.add(new is8(23, 2131232593, ag6.M0(2131746661, null), ag6.M0(2131746660, null)));
        arrayList.add(new is8(26, 2131231865, ag6.M0(2131746676, null), ag6.M0(2131746675, null)));
        arrayList.add(new is8(28, 2131231150, ag6.M0(2131743846, null), ag6.M0(2131746693, null)));
        arrayList.add(new is8(38, 2131231862, ag6.M0(2131746685, null), ag6.M0(2131746684, null)));
        arrayList.add(new is8(39, 2131232313, ag6.M0(2131746644, null), ag6.M0(2131746643, null)));
        arrayList.add(new is8(41, 2131231175, ag6.M0(2131746654, null), ag6.M0(2131746653, null)));
        arrayList.add(new is8(42, 2131232592, ag6.M0(2131746703, null), ag6.M0(2131746702, null)));
        arrayList.add(new is8(43, 2131232594, ag6.M0(2131746656, null), ag6.M0(2131746655, null)));
        SparseIntArray sparseIntArray = s1.G0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((is8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = e21.a;
                }
            }
        }
        Collections.sort(arrayList, new yd7(s1, (byte) 4));
    }

    public static java.lang.String s0(int r14, defpackage.js8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.s0(int, js8):java.lang.String");
    }

    public static void u0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(nic.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(nic.t0).sendRequest(tL_help_saveAppLog, new ng2((byte) 0));
    }

    public static void v0(int i, int i2) {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        String p0 = p0(i2);
        if (p0 != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = p0;
            tL_jsonObjectValue.value = tL_jsonString;
        } else {
            tL_jsonObjectValue.value = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "item";
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new ng2((byte) 0));
    }

    public static void w0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(nic.t0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new ng2((byte) 0));
    }

    public final void A0(boolean z) {
        ib4 ib4Var;
        if (z != this.a0) {
            this.a0 = z;
            hs8 hs8Var = this.V;
            if (hs8Var != null && (ib4Var = hs8Var.d) != null) {
                ib4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void B0() {
        boolean z;
        js8 js8Var;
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
        if (getUserConfig().p() && ((js8Var = this.f) == null || js8Var.a.months >= ((js8) this.d.get(this.e)).a.months || this.q0)) {
            z = false;
        } else {
            z = true;
        }
        pl.V3(frameLayout, z, 1.0f, true, false);
        if (this.K.getVisibility() == 0) {
            i6 = pl.M(64.0f);
        }
        wg4 wg4Var = this.Q;
        wg4Var.M = (this.Y + i6) - pl.M(16.0f);
        wg4Var.o1();
        this.Q.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        ib4 ib4Var;
        hs8 hs8Var = this.V;
        if (hs8Var != null && (ib4Var = hs8Var.d) != null && ib4Var.a) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.A0 = new ks0(this, (byte) 6);
        this.hasOwnBackground = true;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int w0 = lvb.w0(null, lvb.Fk, false);
        int w02 = lvb.w0(null, lvb.Ek, false);
        int i = lvb.Dk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{w0, w02, lvb.w0(null, i, false), lvb.w0(null, lvb.Ck, false), lvb.w0(null, lvb.Bk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new nr8(context, null);
        this.N = new us8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (!z) {
            r0(i2, arrayList);
        } else {
            q0(i2, arrayList, false);
            q0(this.currentAccount, arrayList2, true);
            u79.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                sw6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                x41.a(this.currentAccount).c(null);
                if (getMessagesController().O0.isEmpty()) {
                    getMessagesController().l3();
                }
                q51 d = q51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        }
        Rect rect = new Rect();
        Drawable e = a10.e(context, 2131232752);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(lvb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = pl.m;
        this.e0 = new bs8(this, context);
        pqc pqcVar = new pqc(this.e0);
        bs8 bs8Var = this.e0;
        jm0 jm0Var = this.y0;
        jm0Var.h = pqcVar;
        jm0Var.i = bs8Var;
        pqc pqcVar2 = new pqc(this.e0);
        bs8 bs8Var2 = this.e0;
        jm0 jm0Var2 = this.z0;
        jm0Var2.h = pqcVar2;
        jm0Var2.i = bs8Var2;
        td9 td9Var = new td9(context, null);
        this.a = td9Var;
        td9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new bm0(this, (byte) 7));
        this.a.H0(new as8(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        td9 td9Var2 = this.a;
        wg4 wg4Var = new wg4((pl.M(68.0f) + this.Y) - pl.M(16.0f), this.a);
        this.Q = wg4Var;
        td9Var2.setLayoutManager(wg4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new qr7(this, (byte) 5));
        this.V = new hs8(this, context);
        k2b k2bVar = new k2b(context);
        this.W = k2bVar;
        k2bVar.c();
        if (z) {
            k2b k2bVar2 = this.W;
            if (this.i0) {
                j2b j2bVar = k2bVar2.a;
                j2bVar.q = true;
                j2bVar.J = false;
                j2bVar.H = true;
                j2bVar.I = true;
                j2bVar.k = pl.M(-14.0f);
                j2b j2bVar2 = this.W.a;
                j2bVar2.x = (short) 2000;
                j2bVar2.y = (short) 3000;
                j2bVar2.r = (byte) 16;
                j2bVar2.G = false;
                j2bVar2.N = 28;
                j2bVar2.P = i;
            } else {
                j2b j2bVar3 = k2bVar2.a;
                j2bVar3.I = true;
                j2bVar3.k = pl.M(28.0f);
                j2b j2bVar4 = this.W.a;
                j2bVar4.x = (short) 2000;
                j2bVar4.y = (short) 3000;
                j2bVar4.r = (byte) 16;
                j2bVar4.G = false;
                j2bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, j0f.c(-2.0f, -1));
        this.e0.addView(this.V, j0f.c(-2.0f, -1));
        this.a.setOnItemClickListener(new fk4(this, (byte) 21));
        this.e0.addView(this.a, j0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        dr8 dr8Var = new dr8(getResourceProvider(), context, false);
        this.f0 = dr8Var;
        dr8Var.L = true;
        dr8Var.setClickable(false);
        dr8Var.w.setClickable(false);
        dr8Var.setStateListAnimator(null);
        y0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        this.L.addView(this.f0, j0f.c(-1.0f, -1));
        View view = this.L;
        hm0 c = jm0Var.c(view, null, false);
        c.q(x1e.j(this.resourceProvider));
        c.s(pl.M(28.0f));
        c.r(pl.M(5.0f));
        view.setBackground(c);
        x6f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, j0f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        pm0 pm0Var = new pm0(jm0Var.c(this.K, null, false));
        pm0Var.b(pl.M(40.0f), false);
        this.w0 = new pm0(jm0Var.c(this.e0, null, false));
        this.K.setBackground(pm0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, j0f.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).U0) {
            this.actionBar.setBackButtonImage(2131231247);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, j0f.e(-1, -2, 48));
        z0();
        B0();
        this.V.d.m(200L);
        if (this.q0) {
            pl.f3(new as8(this, (byte) 1), 400L);
        }
        sw6.d0(this.currentAccount).q1();
        w0(this.j0);
        View view2 = this.fragmentView;
        r58 r58Var = new r58(this, (byte) 14);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(view2, r58Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.o5;
        int i4 = rt7.l5;
        if (i == i3 || i == i4) {
            y0(false);
            this.V.a();
        }
        if (i != rt7.k5 && i != i4) {
            return;
        }
        this.V.b();
        this.V.a();
        B0();
        this.a.getAdapter().f();
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final nv3 getEdgeToEdgeSupportMode() {
        return nv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return m7f.a(new s10(this, (byte) 14), lvb.Ck, lvb.Dk, lvb.Ek, lvb.Fk, lvb.Gk, lvb.Hk, lvb.Ik, lvb.Jk, lvb.Kk, lvb.Mk, lvb.Nk, lvb.Lk, lvb.Qk);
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
        ws3 ws3Var;
        if (Build.VERSION.SDK_INT >= 31 && (ws3Var = this.x0) != null) {
            this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - pl.M(132.0f), this.fragmentView.getMeasuredWidth(), pl.M(48.0f) + this.fragmentView.getMeasuredHeight());
            ws3Var.g(1, this.B0);
            ws3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        A0(false);
    }

    @Override
    public final boolean onFragmentCreate() {
        if (getMessagesController().N3()) {
            return false;
        }
        rt7.e().b(this, rt7.o5);
        rt7.e().b(this, rt7.k5);
        getNotificationCenter().b(this, rt7.l5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                ze4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            j0c.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.e().n(this, rt7.o5);
        rt7.e().n(this, rt7.k5);
        getNotificationCenter().n(this, rt7.l5);
    }

    @Override
    public final void onPause() {
        ib4 ib4Var;
        super.onPause();
        hs8 hs8Var = this.V;
        if (hs8Var != null && (ib4Var = hs8Var.d) != null) {
            ib4Var.setDialogVisible(true);
        }
        k2b k2bVar = this.W;
        if (k2bVar != null) {
            k2bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        ib4 ib4Var;
        super.onResume();
        hs8 hs8Var = this.V;
        if (hs8Var != null && (ib4Var = hs8Var.d) != null) {
            ib4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new ty(this, (byte) 16));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(lvb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            k2b k2bVar = this.W;
            if (k2bVar != null && k2bVar.a != null && this.e0 != null) {
                z0();
            }
        } catch (Exception e) {
            ef4.g(e, true);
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
        A0(z);
        return showDialog;
    }

    public final void t0(int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.t0(int, android.view.View):void");
    }

    public final void x0() {
        hs8 hs8Var;
        if (this.e0.getMeasuredWidth() != 0 && this.e0.getMeasuredHeight() != 0 && (hs8Var = this.V) != null && hs8Var.d != null) {
            if (this.i0) {
                int f = mo2.f(0.5f, getThemedColor(lvb.Dk), getThemedColor(lvb.h5));
                ib4 ib4Var = this.s0;
                ib4 ib4Var2 = this.V.d;
                if (ib4Var != ib4Var2 || this.t0 != f) {
                    this.s0 = ib4Var2;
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
            pr8 pr8Var = this.n0;
            pr8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), pr8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
        }
    }

    public final void y0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((js8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (ag6.a0) {
                    z = false;
                }
                if (!e21.b() && (!bj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((js8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(ag6.M0(2131748522, null), null, z);
                    this.L.setOnClickListener(new w10((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.f0.b(s0(this.currentAccount, (js8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new is7(this, (byte) 26));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void z0() {
        int i;
        int i2;
        zv4 zv4Var;
        if (this.V != null && this.actionBar != null) {
            boolean z = this.i0;
            if (z) {
                i = lvb.G6;
            } else {
                i = lvb.Kk;
            }
            int w0 = lvb.w0(null, i, false);
            if (w0 != this.u0) {
                this.u0 = w0;
                this.actionBar.L(w0, true);
                this.actionBar.L(w0, false);
            }
            int i3 = lvb.Kk;
            int o = mo2.o(lvb.w0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.q0 != o) {
                aVar.K(o, false);
            }
            this.W.a.g();
            hs8 hs8Var = this.V;
            if (hs8Var != null) {
                TextView textView = hs8Var.a;
                if (z) {
                    i2 = lvb.G6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(lvb.w0(null, i2, false));
                TextView textView2 = this.V.b;
                if (z) {
                    i3 = lvb.G6;
                }
                textView2.setTextColor(lvb.w0(null, i3, false));
                ib4 ib4Var = this.V.d;
                if (ib4Var != null && (zv4Var = ib4Var.b) != null) {
                    if (z) {
                        zv4Var.z = lvb.Ok;
                        zv4Var.A = lvb.Pk;
                    }
                    zv4Var.b();
                }
            }
            x0();
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
