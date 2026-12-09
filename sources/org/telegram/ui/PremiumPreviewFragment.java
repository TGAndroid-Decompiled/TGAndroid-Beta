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
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements zu7 {
    public us0 A0;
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
    public zs8 M;
    public hu8 N;
    public int O;
    public int P;
    public eh4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public tt8 V;
    public o3b W;
    public boolean X;
    public int Y;
    public int Z;
    public hf9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public nt8 e0;
    public vt8 f;
    public ps8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final bt8 n0;
    public final bt8 o0;
    public yv5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public qb4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public pt8 v0;
    public int w;
    public zm0 w0;
    public int x;
    public final et3 x0;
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
        this.n0 = new bt8(nwb.Ek, nwb.Fk, nwb.Gk, nwb.Hk, null);
        this.p0 = yv5.e;
        bt8 bt8Var = new bt8(nwb.Ak, nwb.Bk, -1, -1, null);
        this.o0 = bt8Var;
        bt8Var.m = true;
        bt8Var.o = 0.0f;
        bt8Var.p = 0.0f;
        bt8Var.q = 1.0f;
        bt8Var.b = 0.0f;
        bt8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!nwb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        dq4 dq4Var = new dq4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            et3 et3Var = new et3(true);
            this.x0 = et3Var;
            v45 v45Var = new v45(null);
            v45Var.d = et3Var;
            v45Var.e = -3;
            v45Var.f = dq4Var;
            this.y0 = new sm0(v45Var, v45Var, v45Var);
        } else {
            this.x0 = null;
            this.y0 = new sm0(dq4Var, dq4Var, dq4Var);
        }
        this.z0 = new sm0(dq4Var, dq4Var, dq4Var);
    }

    public static void o0(org.telegram.ui.ActionBar.e eVar, vt8 vt8Var, String str, nj0 nj0Var) {
        int currentAccount;
        Activity activity;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = o21.a;
        if (eVar == null) {
            currentAccount = njc.t0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (xi7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        if (vt8Var == null && (tL_help_premiumPromo = dy6.d0(i).E) != null) {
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
                    vt8Var = new vt8(tL_premiumSubscriptionOption3);
                } else if (i3 == 12) {
                    vt8Var = new vt8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        vt8 vt8Var2 = vt8Var;
        u0();
        if (o21.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.H1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (vt8Var2 != null && (tL_premiumSubscriptionOption = vt8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.X0 = true;
                    }
                    v11.u(launchActivity, vt8Var2.a.bot_url);
                    return;
                }
                xi7 s1 = xi7.s1(i);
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
        xw8 xw8Var = lj0.l;
        if (xw8Var != null && !xw8Var.h.isEmpty()) {
            if (vt8Var2.f == null) {
                vt8Var2.f = lj0.l;
            }
            vt8Var2.a();
            if (vt8Var2.g == null) {
                return;
            }
            lj0.h().p("subs", new zn(eVar, i, nj0Var, vt8Var2, (byte) 8));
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
        xi7 s1 = xi7.s1(i);
        SparseIntArray sparseIntArray = s1.H0;
        if (!z) {
            arrayList.add(new ut8(29, 2131231134, kh6.M0(2131746721, null), kh6.M0(2131746720, null)));
            arrayList.add(new ut8(30, 2131231153, kh6.M0(2131746719, null), kh6.M0(2131746718, null)));
            arrayList.add(new ut8(31, 2131231138, kh6.M0(2131746717, null), kh6.M0(2131746716, null)));
            arrayList.add(new ut8(32, 2131232597, kh6.M0(2131746725, null), kh6.M0(2131746724, null)));
            arrayList.add(new ut8(33, 2131231148, kh6.M0(2131746732, null), kh6.M0(2131746731, null)));
            arrayList.add(new ut8(34, 2131231149, kh6.M0(2131746727, null), kh6.M0(2131746726, null)));
            arrayList.add(new ut8(37, 2131231152, kh6.M0(2131746730, null), kh6.M0(2131746729, null)));
            arrayList.add(new ut8(36, 2131231154, kh6.M0(2131746723, null), kh6.M0(2131746722, null)));
        } else {
            arrayList.add(new ut8(12, 2131231155, kh6.M0(2131746684, null), kh6.M0(2131746683, null)));
            arrayList.add(new ut8(35, 2131232598, kh6.M0(2131746670, null), kh6.M0(2131746669, null)));
            arrayList.add(new ut8(14, 2131231151, kh6.M0(2131746682, null), kh6.M0(2131746681, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ut8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = o21.a;
                }
            }
        }
        Collections.sort(arrayList, new if7(s1, (byte) 3));
    }

    public static void r0(int i, ArrayList arrayList) {
        xi7 s1 = xi7.s1(i);
        String M0 = kh6.M0(2131746666, null);
        fs fsVar = s1.n4;
        arrayList.add(new ut8(0, 2131232316, M0, kh6.a0(null, null, 2131746665, Integer.valueOf(fsVar.x3.f()), Integer.valueOf(fsVar.l1.f()), Integer.valueOf(fsVar.p1.f()), Integer.valueOf(fsVar.q1.f()), 4)));
        arrayList.add(new ut8(14, 2131232164, kh6.M0(2131746642, null), kh6.a0(null, null, 2131746641, new Object[0])));
        arrayList.add(new ut8(1, 2131232325, kh6.M0(2131746632, null), kh6.M0(2131746631, null)));
        arrayList.add(new ut8(2, 2131232322, kh6.M0(2131746680, null), kh6.M0(2131746679, null)));
        arrayList.add(new ut8(8, 2131232326, kh6.M0(2131746630, null), kh6.M0(2131746629, null)));
        arrayList.add(new ut8(3, 2131232311, kh6.M0(2131746660, null), kh6.M0(2131746659, null)));
        arrayList.add(new ut8(4, 2131232321, kh6.M0(2131746650, null), kh6.M0(2131746649, null)));
        arrayList.add(new ut8(5, 2131232323, kh6.M0(2131746644, null), kh6.M0(2131746643, null)));
        arrayList.add(new ut8(11, 2131232314, kh6.M0(2131746675, null), kh6.M0(2131746674, null)));
        arrayList.add(new ut8(9, 2131231867, kh6.M0(2131746693, null), kh6.M0(2131746692, null)));
        arrayList.add(new ut8(6, 2131232313, kh6.M0(2131746655, null), kh6.M0(2131746654, null)));
        arrayList.add(new ut8(27, 2131231136, kh6.M0(2131746657, null), kh6.M0(2131746656, null)));
        arrayList.add(new ut8(7, 2131232312, kh6.M0(2131746690, null), kh6.M0(2131746689, null)));
        arrayList.add(new ut8(24, 2131232598, kh6.M0(2131746639, null), kh6.M0(2131746637, null)));
        arrayList.add(new ut8(10, 2131232315, kh6.M0(2131746688, null), kh6.M0(2131746687, null)));
        arrayList.add(new ut8(12, 2131232597, kh6.M0(2131746672, null), kh6.M0(2131746671, null)));
        arrayList.add(new ut8(13, 2131232324, kh6.M0(2131746634, null), kh6.M0(2131746633, null)));
        arrayList.add(new ut8(22, 2131232599, kh6.M0(2131746627, null), kh6.M0(2131746626, null)));
        arrayList.add(new ut8(23, 2131232595, kh6.M0(2131746653, null), kh6.M0(2131746652, null)));
        arrayList.add(new ut8(26, 2131231866, kh6.M0(2131746668, null), kh6.M0(2131746667, null)));
        arrayList.add(new ut8(28, 2131231150, kh6.M0(2131743838, null), kh6.M0(2131746685, null)));
        arrayList.add(new ut8(38, 2131231863, kh6.M0(2131746677, null), kh6.M0(2131746676, null)));
        arrayList.add(new ut8(39, 2131232315, kh6.M0(2131746636, null), kh6.M0(2131746635, null)));
        arrayList.add(new ut8(41, 2131231175, kh6.M0(2131746646, null), kh6.M0(2131746645, null)));
        arrayList.add(new ut8(42, 2131232594, kh6.M0(2131746695, null), kh6.M0(2131746694, null)));
        arrayList.add(new ut8(43, 2131232596, kh6.M0(2131746648, null), kh6.M0(2131746647, null)));
        SparseIntArray sparseIntArray = s1.G0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ut8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = o21.a;
                }
            }
        }
        Collections.sort(arrayList, new if7(s1, (byte) 4));
    }

    public static java.lang.String s0(int r14, defpackage.vt8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.s0(int, vt8):java.lang.String");
    }

    public static void u0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(njc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(njc.t0).sendRequest(tL_help_saveAppLog, new wg2((byte) 0));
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
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new wg2((byte) 0));
    }

    public static void w0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(njc.t0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new wg2((byte) 0));
    }

    public final void A0(boolean z) {
        qb4 qb4Var;
        if (z != this.a0) {
            this.a0 = z;
            tt8 tt8Var = this.V;
            if (tt8Var != null && (qb4Var = tt8Var.d) != null) {
                qb4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void B0() {
        boolean z;
        vt8 vt8Var;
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
        if (getUserConfig().p() && ((vt8Var = this.f) == null || vt8Var.a.months >= ((vt8) this.d.get(this.e)).a.months || this.q0)) {
            z = false;
        } else {
            z = true;
        }
        bm.W3(frameLayout, z, 1.0f, true, false);
        if (this.K.getVisibility() == 0) {
            i6 = bm.M(64.0f);
        }
        eh4 eh4Var = this.Q;
        eh4Var.M = (this.Y + i6) - bm.M(16.0f);
        eh4Var.o1();
        this.Q.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        qb4 qb4Var;
        tt8 tt8Var = this.V;
        if (tt8Var != null && (qb4Var = tt8Var.d) != null && qb4Var.a) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.A0 = new us0(this, (byte) 6);
        this.hasOwnBackground = true;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int x0 = nwb.x0(null, nwb.Dk, false);
        int x02 = nwb.x0(null, nwb.Ck, false);
        int i = nwb.Bk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{x0, x02, nwb.x0(null, i, false), nwb.x0(null, nwb.Ak, false), nwb.x0(null, nwb.zk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new zs8(context, null);
        this.N = new hu8(context);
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
            i99.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                dy6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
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
        Drawable e = k10.e(context, 2131232755);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(nwb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = bm.m;
        this.e0 = new nt8(this, context);
        prc prcVar = new prc(this.e0);
        nt8 nt8Var = this.e0;
        sm0 sm0Var = this.y0;
        sm0Var.h = prcVar;
        sm0Var.i = nt8Var;
        prc prcVar2 = new prc(this.e0);
        nt8 nt8Var2 = this.e0;
        sm0 sm0Var2 = this.z0;
        sm0Var2.h = prcVar2;
        sm0Var2.i = nt8Var2;
        hf9 hf9Var = new hf9(context, null);
        this.a = hf9Var;
        hf9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new km0(this, (byte) 7));
        this.a.H0(new mt8(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        hf9 hf9Var2 = this.a;
        eh4 eh4Var = new eh4((bm.M(68.0f) + this.Y) - bm.M(16.0f), this.a);
        this.Q = eh4Var;
        hf9Var2.setLayoutManager(eh4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new no7(this, (byte) 6));
        this.V = new tt8(this, context);
        o3b o3bVar = new o3b(context);
        this.W = o3bVar;
        o3bVar.c();
        if (z) {
            o3b o3bVar2 = this.W;
            if (this.i0) {
                n3b n3bVar = o3bVar2.a;
                n3bVar.q = true;
                n3bVar.J = false;
                n3bVar.H = true;
                n3bVar.I = true;
                n3bVar.k = bm.M(-14.0f);
                n3b n3bVar2 = this.W.a;
                n3bVar2.x = (short) 2000;
                n3bVar2.y = (short) 3000;
                n3bVar2.r = (byte) 16;
                n3bVar2.G = false;
                n3bVar2.N = 28;
                n3bVar2.P = i;
            } else {
                n3b n3bVar3 = o3bVar2.a;
                n3bVar3.I = true;
                n3bVar3.k = bm.M(28.0f);
                n3b n3bVar4 = this.W.a;
                n3bVar4.x = (short) 2000;
                n3bVar4.y = (short) 3000;
                n3bVar4.r = (byte) 16;
                n3bVar4.G = false;
                n3bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, k1f.c(-2.0f, -1));
        this.e0.addView(this.V, k1f.c(-2.0f, -1));
        this.a.setOnItemClickListener(new lk4(this, (byte) 22));
        this.e0.addView(this.a, k1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        ps8 ps8Var = new ps8(getResourceProvider(), context, false);
        this.f0 = ps8Var;
        ps8Var.L = true;
        ps8Var.setClickable(false);
        ps8Var.w.setClickable(false);
        ps8Var.setStateListAnimator(null);
        y0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.L.addView(this.f0, k1f.c(-1.0f, -1));
        View view = this.L;
        qm0 c = sm0Var.c(view, null, false);
        c.q(v2e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        view.setBackground(c);
        w7f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, k1f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        zm0 zm0Var = new zm0(sm0Var.c(this.K, null, false));
        zm0Var.b(bm.M(40.0f), false);
        this.w0 = new zm0(sm0Var.c(this.e0, null, false));
        this.K.setBackground(zm0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, k1f.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).U0) {
            this.actionBar.setBackButtonImage(2131231247);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, k1f.e(-1, -2, 48));
        z0();
        B0();
        this.V.d.m(200L);
        if (this.q0) {
            bm.g3(new mt8(this, (byte) 1), 400L);
        }
        dy6.d0(this.currentAccount).q1();
        w0(this.j0);
        View view2 = this.fragmentView;
        p68 p68Var = new p68(this, (byte) 15);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(view2, p68Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.o5;
        int i4 = dv7.l5;
        if (i == i3 || i == i4) {
            y0(false);
            this.V.a();
        }
        if (i != dv7.k5 && i != i4) {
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
    public final vv3 getEdgeToEdgeSupportMode() {
        return vv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return o8f.a(new c20(this, (byte) 14), nwb.Ak, nwb.Bk, nwb.Ck, nwb.Dk, nwb.Ek, nwb.Fk, nwb.Gk, nwb.Hk, nwb.Ik, nwb.Kk, nwb.Lk, nwb.Jk, nwb.Ok);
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
        et3 et3Var;
        if (Build.VERSION.SDK_INT >= 31 && (et3Var = this.x0) != null) {
            this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - bm.M(132.0f), this.fragmentView.getMeasuredWidth(), bm.M(48.0f) + this.fragmentView.getMeasuredHeight());
            et3Var.g(1, this.B0);
            et3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
        dv7.e().b(this, dv7.o5);
        dv7.e().b(this, dv7.k5);
        getNotificationCenter().b(this, dv7.l5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                hf4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            l1c.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.e().n(this, dv7.o5);
        dv7.e().n(this, dv7.k5);
        getNotificationCenter().n(this, dv7.l5);
    }

    @Override
    public final void onPause() {
        qb4 qb4Var;
        super.onPause();
        tt8 tt8Var = this.V;
        if (tt8Var != null && (qb4Var = tt8Var.d) != null) {
            qb4Var.setDialogVisible(true);
        }
        o3b o3bVar = this.W;
        if (o3bVar != null) {
            o3bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        qb4 qb4Var;
        super.onResume();
        tt8 tt8Var = this.V;
        if (tt8Var != null && (qb4Var = tt8Var.d) != null) {
            qb4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new ez(this, (byte) 16));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(nwb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            o3b o3bVar = this.W;
            if (o3bVar != null && o3bVar.a != null && this.e0 != null) {
                z0();
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
        tt8 tt8Var;
        if (this.e0.getMeasuredWidth() != 0 && this.e0.getMeasuredHeight() != 0 && (tt8Var = this.V) != null && tt8Var.d != null) {
            if (this.i0) {
                int f = vo2.f(0.5f, getThemedColor(nwb.Bk), getThemedColor(nwb.h5));
                qb4 qb4Var = this.s0;
                qb4 qb4Var2 = this.V.d;
                if (qb4Var != qb4Var2 || this.t0 != f) {
                    this.s0 = qb4Var2;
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
            bt8 bt8Var = this.n0;
            bt8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), bt8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
        }
    }

    public final void y0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((vt8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (kh6.a0) {
                    z = false;
                }
                if (!o21.b() && (!lj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((vt8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(kh6.M0(2131748514, null), null, z);
                    this.L.setOnClickListener(new g20((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.f0.b(s0(this.currentAccount, (vt8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new sc7(this, (byte) 28));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void z0() {
        int i;
        int i2;
        jw4 jw4Var;
        if (this.V != null && this.actionBar != null) {
            boolean z = this.i0;
            if (z) {
                i = nwb.G6;
            } else {
                i = nwb.Ik;
            }
            int x0 = nwb.x0(null, i, false);
            if (x0 != this.u0) {
                this.u0 = x0;
                this.actionBar.L(x0, true);
                this.actionBar.L(x0, false);
            }
            int i3 = nwb.Ik;
            int o = vo2.o(nwb.x0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.q0 != o) {
                aVar.K(o, false);
            }
            this.W.a.g();
            tt8 tt8Var = this.V;
            if (tt8Var != null) {
                TextView textView = tt8Var.a;
                if (z) {
                    i2 = nwb.G6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(nwb.x0(null, i2, false));
                TextView textView2 = this.V.b;
                if (z) {
                    i3 = nwb.G6;
                }
                textView2.setTextColor(nwb.x0(null, i3, false));
                qb4 qb4Var = this.V.d;
                if (qb4Var != null && (jw4Var = qb4Var.b) != null) {
                    if (z) {
                        jw4Var.z = nwb.Mk;
                        jw4Var.A = nwb.Nk;
                    }
                    jw4Var.b();
                }
            }
            x0();
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
