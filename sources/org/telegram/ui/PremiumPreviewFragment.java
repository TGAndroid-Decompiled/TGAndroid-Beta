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
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements as7 {
    public js0 A0;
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
    public eq8 M;
    public lr8 N;
    public int O;
    public int P;
    public mg4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public yq8 V;
    public x0b W;
    public boolean X;
    public int Y;
    public int Z;
    public mc9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public sq8 e0;
    public ar8 f;
    public up8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final gq8 n0;
    public final gq8 o0;
    public fu5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public jb4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public uq8 v0;
    public int w;
    public om0 w0;
    public int x;
    public final us3 x0;
    public int y;
    public final im0 y0;
    public final im0 z0;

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
        this.n0 = new gq8(xtb.Gk, xtb.Hk, xtb.Ik, xtb.Jk, null);
        this.p0 = fu5.e;
        gq8 gq8Var = new gq8(xtb.Ck, xtb.Dk, -1, -1, null);
        this.o0 = gq8Var;
        gq8Var.m = true;
        gq8Var.o = 0.0f;
        gq8Var.p = 0.0f;
        gq8Var.q = 1.0f;
        gq8Var.b = 0.0f;
        gq8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!xtb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        em4 em4Var = new em4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            us3 us3Var = new us3(true);
            this.x0 = us3Var;
            b35 b35Var = new b35(null);
            b35Var.d = us3Var;
            b35Var.e = -3;
            b35Var.f = em4Var;
            this.y0 = new im0(b35Var, b35Var, b35Var);
        } else {
            this.x0 = null;
            this.y0 = new im0(em4Var, em4Var, em4Var);
        }
        this.z0 = new im0(em4Var, em4Var, em4Var);
    }

    public static void o0(org.telegram.ui.ActionBar.e eVar, ar8 ar8Var, String str, cj0 cj0Var) {
        int currentAccount;
        Activity activity;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = d21.a;
        if (eVar == null) {
            currentAccount = ygc.t0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (zg7.s1(i).w2()) {
            i5.b(i);
            return;
        }
        if (ar8Var == null && (tL_help_premiumPromo = hw6.d0(i).E) != null) {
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
                    ar8Var = new ar8(tL_premiumSubscriptionOption3);
                } else if (i3 == 12) {
                    ar8Var = new ar8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        ar8 ar8Var2 = ar8Var;
        u0();
        if (d21.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.H1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (ar8Var2 != null && (tL_premiumSubscriptionOption = ar8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.X0 = true;
                    }
                    k11.u(launchActivity, ar8Var2.a.bot_url);
                    return;
                }
                zg7 s1 = zg7.s1(i);
                if (!TextUtils.isEmpty(s1.l4.N0.f)) {
                    launchActivity.X0 = true;
                    launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + s1.l4.N0.f + "?start=" + str)), null);
                    return;
                } else if (!TextUtils.isEmpty(s1.l4.P0.f)) {
                    launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + s1.l4.P0.f)), null);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        gu8 gu8Var = aj0.l;
        if (gu8Var != null && !gu8Var.h.isEmpty()) {
            if (ar8Var2.f == null) {
                ar8Var2.f = aj0.l;
            }
            ar8Var2.a();
            if (ar8Var2.g == null) {
                return;
            }
            aj0.h().p("subs", new mn(eVar, i, cj0Var, ar8Var2, (byte) 8));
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
        zg7 s1 = zg7.s1(i);
        SparseIntArray sparseIntArray = s1.F0;
        if (!z) {
            arrayList.add(new zq8(29, 2131231134, pf6.M0(2131746769, null), pf6.M0(2131746768, null)));
            arrayList.add(new zq8(30, 2131231153, pf6.M0(2131746767, null), pf6.M0(2131746766, null)));
            arrayList.add(new zq8(31, 2131231138, pf6.M0(2131746765, null), pf6.M0(2131746764, null)));
            arrayList.add(new zq8(32, 2131232591, pf6.M0(2131746773, null), pf6.M0(2131746772, null)));
            arrayList.add(new zq8(33, 2131231148, pf6.M0(2131746780, null), pf6.M0(2131746779, null)));
            arrayList.add(new zq8(34, 2131231149, pf6.M0(2131746775, null), pf6.M0(2131746774, null)));
            arrayList.add(new zq8(37, 2131231152, pf6.M0(2131746778, null), pf6.M0(2131746777, null)));
            arrayList.add(new zq8(36, 2131231154, pf6.M0(2131746771, null), pf6.M0(2131746770, null)));
        } else {
            arrayList.add(new zq8(12, 2131231155, pf6.M0(2131746732, null), pf6.M0(2131746731, null)));
            arrayList.add(new zq8(35, 2131232592, pf6.M0(2131746718, null), pf6.M0(2131746717, null)));
            arrayList.add(new zq8(14, 2131231151, pf6.M0(2131746730, null), pf6.M0(2131746729, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((zq8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = d21.a;
                }
            }
        }
        Collections.sort(arrayList, new md7(s1, (byte) 3));
    }

    public static void r0(int i, ArrayList arrayList) {
        zg7 s1 = zg7.s1(i);
        String M0 = pf6.M0(2131746714, null);
        sr srVar = s1.l4;
        arrayList.add(new zq8(0, 2131232314, M0, pf6.a0(null, null, 2131746713, Integer.valueOf(srVar.v3.f()), Integer.valueOf(srVar.j1.f()), Integer.valueOf(srVar.n1.f()), Integer.valueOf(srVar.o1.f()), 4)));
        arrayList.add(new zq8(14, 2131232162, pf6.M0(2131746690, null), pf6.a0(null, null, 2131746689, new Object[0])));
        arrayList.add(new zq8(1, 2131232323, pf6.M0(2131746680, null), pf6.M0(2131746679, null)));
        arrayList.add(new zq8(2, 2131232320, pf6.M0(2131746728, null), pf6.M0(2131746727, null)));
        arrayList.add(new zq8(8, 2131232324, pf6.M0(2131746678, null), pf6.M0(2131746677, null)));
        arrayList.add(new zq8(3, 2131232309, pf6.M0(2131746708, null), pf6.M0(2131746707, null)));
        arrayList.add(new zq8(4, 2131232319, pf6.M0(2131746698, null), pf6.M0(2131746697, null)));
        arrayList.add(new zq8(5, 2131232321, pf6.M0(2131746692, null), pf6.M0(2131746691, null)));
        arrayList.add(new zq8(11, 2131232312, pf6.M0(2131746723, null), pf6.M0(2131746722, null)));
        arrayList.add(new zq8(9, 2131231866, pf6.M0(2131746741, null), pf6.M0(2131746740, null)));
        arrayList.add(new zq8(6, 2131232311, pf6.M0(2131746703, null), pf6.M0(2131746702, null)));
        arrayList.add(new zq8(27, 2131231136, pf6.M0(2131746705, null), pf6.M0(2131746704, null)));
        arrayList.add(new zq8(7, 2131232310, pf6.M0(2131746738, null), pf6.M0(2131746737, null)));
        arrayList.add(new zq8(24, 2131232592, pf6.M0(2131746687, null), pf6.M0(2131746685, null)));
        arrayList.add(new zq8(10, 2131232313, pf6.M0(2131746736, null), pf6.M0(2131746735, null)));
        arrayList.add(new zq8(12, 2131232591, pf6.M0(2131746720, null), pf6.M0(2131746719, null)));
        arrayList.add(new zq8(13, 2131232322, pf6.M0(2131746682, null), pf6.M0(2131746681, null)));
        arrayList.add(new zq8(22, 2131232593, pf6.M0(2131746675, null), pf6.M0(2131746674, null)));
        arrayList.add(new zq8(23, 2131232589, pf6.M0(2131746701, null), pf6.M0(2131746700, null)));
        arrayList.add(new zq8(26, 2131231865, pf6.M0(2131746716, null), pf6.M0(2131746715, null)));
        arrayList.add(new zq8(28, 2131231150, pf6.M0(2131743891, null), pf6.M0(2131746733, null)));
        arrayList.add(new zq8(38, 2131231862, pf6.M0(2131746725, null), pf6.M0(2131746724, null)));
        arrayList.add(new zq8(39, 2131232313, pf6.M0(2131746684, null), pf6.M0(2131746683, null)));
        arrayList.add(new zq8(41, 2131231175, pf6.M0(2131746694, null), pf6.M0(2131746693, null)));
        arrayList.add(new zq8(42, 2131232588, pf6.M0(2131746743, null), pf6.M0(2131746742, null)));
        arrayList.add(new zq8(43, 2131232590, pf6.M0(2131746696, null), pf6.M0(2131746695, null)));
        SparseIntArray sparseIntArray = s1.E0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((zq8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = d21.a;
                }
            }
        }
        Collections.sort(arrayList, new md7(s1, (byte) 4));
    }

    public static java.lang.String s0(int r14, defpackage.ar8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.s0(int, ar8):java.lang.String");
    }

    public static void u0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(ygc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(ygc.t0).sendRequest(tL_help_saveAppLog, new ng2((byte) 0));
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
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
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
        jb4 jb4Var;
        if (z != this.a0) {
            this.a0 = z;
            yq8 yq8Var = this.V;
            if (yq8Var != null && (jb4Var = yq8Var.d) != null) {
                jb4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void B0() {
        boolean z;
        ar8 ar8Var;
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
        if (getUserConfig().p() && ((ar8Var = this.f) == null || ar8Var.a.months >= ((ar8) this.d.get(this.e)).a.months || this.q0)) {
            z = false;
        } else {
            z = true;
        }
        ol.U3(frameLayout, z, 1.0f, true, false);
        if (this.K.getVisibility() == 0) {
            i6 = ol.M(64.0f);
        }
        mg4 mg4Var = this.Q;
        mg4Var.M = (this.Y + i6) - ol.M(16.0f);
        mg4Var.o1();
        this.Q.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        jb4 jb4Var;
        yq8 yq8Var = this.V;
        if (yq8Var != null && (jb4Var = yq8Var.d) != null && jb4Var.a) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.A0 = new js0(this, (byte) 6);
        this.hasOwnBackground = true;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int w0 = xtb.w0(null, xtb.Fk, false);
        int w02 = xtb.w0(null, xtb.Ek, false);
        int i = xtb.Dk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{w0, w02, xtb.w0(null, i, false), xtb.w0(null, xtb.Ck, false), xtb.w0(null, xtb.Bk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new eq8(context, null);
        this.N = new lr8(context);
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
            l69.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                hw6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                w41.a(this.currentAccount).c(null);
                if (getMessagesController().M0.isEmpty()) {
                    getMessagesController().k3();
                }
                p51 d = p51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        }
        Rect rect = new Rect();
        Drawable e = z00.e(context, 2131232748);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(xtb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = ol.m;
        this.e0 = new sq8(this, context);
        zoc zocVar = new zoc(this.e0);
        sq8 sq8Var = this.e0;
        im0 im0Var = this.y0;
        im0Var.h = zocVar;
        im0Var.i = sq8Var;
        zoc zocVar2 = new zoc(this.e0);
        sq8 sq8Var2 = this.e0;
        im0 im0Var2 = this.z0;
        im0Var2.h = zocVar2;
        im0Var2.i = sq8Var2;
        mc9 mc9Var = new mc9(context, null);
        this.a = mc9Var;
        mc9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new am0(this, (byte) 7));
        this.a.H0(new rq8(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        mc9 mc9Var2 = this.a;
        mg4 mg4Var = new mg4((ol.M(68.0f) + this.Y) - ol.M(16.0f), this.a);
        this.Q = mg4Var;
        mc9Var2.setLayoutManager(mg4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new mu7(this, (byte) 4));
        this.V = new yq8(this, context);
        x0b x0bVar = new x0b(context);
        this.W = x0bVar;
        x0bVar.c();
        if (z) {
            x0b x0bVar2 = this.W;
            if (this.i0) {
                w0b w0bVar = x0bVar2.a;
                w0bVar.q = true;
                w0bVar.J = false;
                w0bVar.H = true;
                w0bVar.I = true;
                w0bVar.k = ol.M(-14.0f);
                w0b w0bVar2 = this.W.a;
                w0bVar2.x = (short) 2000;
                w0bVar2.y = (short) 3000;
                w0bVar2.r = (byte) 16;
                w0bVar2.G = false;
                w0bVar2.N = 28;
                w0bVar2.P = i;
            } else {
                w0b w0bVar3 = x0bVar2.a;
                w0bVar3.I = true;
                w0bVar3.k = ol.M(28.0f);
                w0b w0bVar4 = this.W.a;
                w0bVar4.x = (short) 2000;
                w0bVar4.y = (short) 3000;
                w0bVar4.r = (byte) 16;
                w0bVar4.G = false;
                w0bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, tye.c(-2.0f, -1));
        this.e0.addView(this.V, tye.c(-2.0f, -1));
        this.a.setOnItemClickListener(new vj4(this, (byte) 21));
        this.e0.addView(this.a, tye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        up8 up8Var = new up8(getResourceProvider(), context, false);
        this.f0 = up8Var;
        up8Var.L = true;
        up8Var.setClickable(false);
        up8Var.w.setClickable(false);
        up8Var.setStateListAnimator(null);
        y0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        this.L.addView(this.f0, tye.c(-1.0f, -1));
        View view = this.L;
        gm0 c = im0Var.c(view, null, false);
        c.q(i0e.j(this.resourceProvider));
        c.s(ol.M(28.0f));
        c.r(ol.M(5.0f));
        view.setBackground(c);
        e5f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, tye.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        om0 om0Var = new om0(im0Var.c(this.K, null, false));
        om0Var.b(ol.M(40.0f), false);
        this.w0 = new om0(im0Var.c(this.e0, null, false));
        this.K.setBackground(om0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, tye.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).U0) {
            this.actionBar.setBackButtonImage(2131231247);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new yv5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, tye.e(-1, -2, 48));
        z0();
        B0();
        this.V.d.m(200L);
        if (this.q0) {
            ol.e3(new rq8(this, (byte) 1), 400L);
        }
        hw6.d0(this.currentAccount).q1();
        w0(this.j0);
        View view2 = this.fragmentView;
        i48 i48Var = new i48(this, (byte) 14);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(view2, i48Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.m5;
        int i4 = es7.j5;
        if (i == i3 || i == i4) {
            y0(false);
            this.V.a();
        }
        if (i != es7.i5 && i != i4) {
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
    public final lv3 getEdgeToEdgeSupportMode() {
        return lv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return v5f.a(new r10(this, (byte) 14), xtb.Ck, xtb.Dk, xtb.Ek, xtb.Fk, xtb.Gk, xtb.Hk, xtb.Ik, xtb.Jk, xtb.Kk, xtb.Mk, xtb.Nk, xtb.Lk, xtb.Qk);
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
        us3 us3Var;
        if (Build.VERSION.SDK_INT >= 31 && (us3Var = this.x0) != null) {
            this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - ol.M(132.0f), this.fragmentView.getMeasuredWidth(), ol.M(48.0f) + this.fragmentView.getMeasuredHeight());
            us3Var.g(1, this.B0);
            us3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        A0(false);
    }

    @Override
    public final boolean onFragmentCreate() {
        if (getMessagesController().L3()) {
            return false;
        }
        es7.e().b(this, es7.m5);
        es7.e().b(this, es7.i5);
        getNotificationCenter().b(this, es7.j5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                qe4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            vyb.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.e().n(this, es7.m5);
        es7.e().n(this, es7.i5);
        getNotificationCenter().n(this, es7.j5);
    }

    @Override
    public final void onPause() {
        jb4 jb4Var;
        super.onPause();
        yq8 yq8Var = this.V;
        if (yq8Var != null && (jb4Var = yq8Var.d) != null) {
            jb4Var.setDialogVisible(true);
        }
        x0b x0bVar = this.W;
        if (x0bVar != null) {
            x0bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        jb4 jb4Var;
        super.onResume();
        yq8 yq8Var = this.V;
        if (yq8Var != null && (jb4Var = yq8Var.d) != null) {
            jb4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new sy(this, (byte) 16));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(xtb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            x0b x0bVar = this.W;
            if (x0bVar != null && x0bVar.a != null && this.e0 != null) {
                z0();
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
        yq8 yq8Var;
        if (this.e0.getMeasuredWidth() != 0 && this.e0.getMeasuredHeight() != 0 && (yq8Var = this.V) != null && yq8Var.d != null) {
            if (this.i0) {
                int f = lo2.f(0.5f, getThemedColor(xtb.Dk), getThemedColor(xtb.h5));
                jb4 jb4Var = this.s0;
                jb4 jb4Var2 = this.V.d;
                if (jb4Var != jb4Var2 || this.t0 != f) {
                    this.s0 = jb4Var2;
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
            gq8 gq8Var = this.n0;
            gq8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), gq8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
        }
    }

    public final void y0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((ar8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (pf6.a0) {
                    z = false;
                }
                if (!d21.b() && (!aj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((ar8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(pf6.M0(2131748522, null), null, z);
                    this.L.setOnClickListener(new v10((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.f0.b(s0(this.currentAccount, (ar8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new ov7(this, (byte) 25));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void z0() {
        int i;
        int i2;
        qv4 qv4Var;
        if (this.V != null && this.actionBar != null) {
            boolean z = this.i0;
            if (z) {
                i = xtb.G6;
            } else {
                i = xtb.Kk;
            }
            int w0 = xtb.w0(null, i, false);
            if (w0 != this.u0) {
                this.u0 = w0;
                this.actionBar.L(w0, true);
                this.actionBar.L(w0, false);
            }
            int i3 = xtb.Kk;
            int o = lo2.o(xtb.w0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.q0 != o) {
                aVar.K(o, false);
            }
            this.W.a.g();
            yq8 yq8Var = this.V;
            if (yq8Var != null) {
                TextView textView = yq8Var.a;
                if (z) {
                    i2 = xtb.G6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(xtb.w0(null, i2, false));
                TextView textView2 = this.V.b;
                if (z) {
                    i3 = xtb.G6;
                }
                textView2.setTextColor(xtb.w0(null, i3, false));
                jb4 jb4Var = this.V.d;
                if (jb4Var != null && (qv4Var = jb4Var.b) != null) {
                    if (z) {
                        qv4Var.z = xtb.Ok;
                        qv4Var.A = xtb.Pk;
                    }
                    qv4Var.b();
                }
            }
            x0();
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
