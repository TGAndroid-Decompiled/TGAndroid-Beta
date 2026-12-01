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
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements jr7 {
    public xr0 A0;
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
    public op8 M;
    public vq8 N;
    public int O;
    public int P;
    public rf4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public iq8 V;
    public d0b W;
    public boolean X;
    public int Y;
    public int Z;
    public tb9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public cq8 e0;
    public kq8 f;
    public ep8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final qp8 n0;
    public final qp8 o0;
    public lt5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public pa4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public eq8 v0;
    public int w;
    public cm0 w0;
    public int x;
    public final bs3 x0;
    public int y;
    public final wl0 y0;
    public final wl0 z0;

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
        this.n0 = new qp8(ctb.Gk, ctb.Hk, ctb.Ik, ctb.Jk, null);
        this.p0 = lt5.e;
        qp8 qp8Var = new qp8(ctb.Ck, ctb.Dk, -1, -1, null);
        this.o0 = qp8Var;
        qp8Var.m = true;
        qp8Var.o = 0.0f;
        qp8Var.p = 0.0f;
        qp8Var.q = 1.0f;
        qp8Var.b = 0.0f;
        qp8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!ctb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        jl4 jl4Var = new jl4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            bs3 bs3Var = new bs3(true);
            this.x0 = bs3Var;
            h25 h25Var = new h25(null);
            h25Var.d = bs3Var;
            h25Var.e = -3;
            h25Var.f = jl4Var;
            this.y0 = new wl0(h25Var, h25Var, h25Var);
        } else {
            this.x0 = null;
            this.y0 = new wl0(jl4Var, jl4Var, jl4Var);
        }
        this.z0 = new wl0(jl4Var, jl4Var, jl4Var);
    }

    public static void n0(org.telegram.ui.ActionBar.e eVar, kq8 kq8Var, String str, pi0 pi0Var) {
        int currentAccount;
        Activity activity;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = r11.a;
        if (eVar == null) {
            currentAccount = bgc.t0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (fg7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        if (kq8Var == null && (tL_help_premiumPromo = ov6.d0(i).E) != null) {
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
                    kq8Var = new kq8(tL_premiumSubscriptionOption3);
                } else if (i3 == 12) {
                    kq8Var = new kq8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        kq8 kq8Var2 = kq8Var;
        t0();
        if (r11.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.H1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (kq8Var2 != null && (tL_premiumSubscriptionOption = kq8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.X0 = true;
                    }
                    y01.u(launchActivity, kq8Var2.a.bot_url);
                    return;
                }
                fg7 s1 = fg7.s1(i);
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
        ot8 ot8Var = ni0.l;
        if (ot8Var != null && !ot8Var.h.isEmpty()) {
            if (kq8Var2.f == null) {
                kq8Var2.f = ni0.l;
            }
            kq8Var2.a();
            if (kq8Var2.g == null) {
                return;
            }
            ni0.h().p("subs", new zm(eVar, i, pi0Var, kq8Var2, (byte) 8));
        }
    }

    public static String o0(int i) {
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

    public static void p0(int i, ArrayList arrayList, boolean z) {
        fg7 s1 = fg7.s1(i);
        SparseIntArray sparseIntArray = s1.F0;
        if (!z) {
            arrayList.add(new jq8(29, 2131231134, ve6.M0(2131746774, null), ve6.M0(2131746773, null)));
            arrayList.add(new jq8(30, 2131231153, ve6.M0(2131746772, null), ve6.M0(2131746771, null)));
            arrayList.add(new jq8(31, 2131231138, ve6.M0(2131746770, null), ve6.M0(2131746769, null)));
            arrayList.add(new jq8(32, 2131232590, ve6.M0(2131746778, null), ve6.M0(2131746777, null)));
            arrayList.add(new jq8(33, 2131231148, ve6.M0(2131746785, null), ve6.M0(2131746784, null)));
            arrayList.add(new jq8(34, 2131231149, ve6.M0(2131746780, null), ve6.M0(2131746779, null)));
            arrayList.add(new jq8(37, 2131231152, ve6.M0(2131746783, null), ve6.M0(2131746782, null)));
            arrayList.add(new jq8(36, 2131231154, ve6.M0(2131746776, null), ve6.M0(2131746775, null)));
        } else {
            arrayList.add(new jq8(12, 2131231155, ve6.M0(2131746737, null), ve6.M0(2131746736, null)));
            arrayList.add(new jq8(35, 2131232591, ve6.M0(2131746723, null), ve6.M0(2131746722, null)));
            arrayList.add(new jq8(14, 2131231151, ve6.M0(2131746735, null), ve6.M0(2131746734, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((jq8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = r11.a;
                }
            }
        }
        Collections.sort(arrayList, new tc7(s1, (byte) 3));
    }

    public static void q0(int i, ArrayList arrayList) {
        fg7 s1 = fg7.s1(i);
        String M0 = ve6.M0(2131746719, null);
        fr frVar = s1.l4;
        arrayList.add(new jq8(0, 2131232314, M0, ve6.a0(null, null, 2131746718, Integer.valueOf(frVar.v3.f()), Integer.valueOf(frVar.j1.f()), Integer.valueOf(frVar.n1.f()), Integer.valueOf(frVar.o1.f()), 4)));
        arrayList.add(new jq8(14, 2131232162, ve6.M0(2131746695, null), ve6.a0(null, null, 2131746694, new Object[0])));
        arrayList.add(new jq8(1, 2131232323, ve6.M0(2131746685, null), ve6.M0(2131746684, null)));
        arrayList.add(new jq8(2, 2131232320, ve6.M0(2131746733, null), ve6.M0(2131746732, null)));
        arrayList.add(new jq8(8, 2131232324, ve6.M0(2131746683, null), ve6.M0(2131746682, null)));
        arrayList.add(new jq8(3, 2131232309, ve6.M0(2131746713, null), ve6.M0(2131746712, null)));
        arrayList.add(new jq8(4, 2131232319, ve6.M0(2131746703, null), ve6.M0(2131746702, null)));
        arrayList.add(new jq8(5, 2131232321, ve6.M0(2131746697, null), ve6.M0(2131746696, null)));
        arrayList.add(new jq8(11, 2131232312, ve6.M0(2131746728, null), ve6.M0(2131746727, null)));
        arrayList.add(new jq8(9, 2131231866, ve6.M0(2131746746, null), ve6.M0(2131746745, null)));
        arrayList.add(new jq8(6, 2131232311, ve6.M0(2131746708, null), ve6.M0(2131746707, null)));
        arrayList.add(new jq8(27, 2131231136, ve6.M0(2131746710, null), ve6.M0(2131746709, null)));
        arrayList.add(new jq8(7, 2131232310, ve6.M0(2131746743, null), ve6.M0(2131746742, null)));
        arrayList.add(new jq8(24, 2131232591, ve6.M0(2131746692, null), ve6.M0(2131746690, null)));
        arrayList.add(new jq8(10, 2131232313, ve6.M0(2131746741, null), ve6.M0(2131746740, null)));
        arrayList.add(new jq8(12, 2131232590, ve6.M0(2131746725, null), ve6.M0(2131746724, null)));
        arrayList.add(new jq8(13, 2131232322, ve6.M0(2131746687, null), ve6.M0(2131746686, null)));
        arrayList.add(new jq8(22, 2131232592, ve6.M0(2131746680, null), ve6.M0(2131746679, null)));
        arrayList.add(new jq8(23, 2131232588, ve6.M0(2131746706, null), ve6.M0(2131746705, null)));
        arrayList.add(new jq8(26, 2131231865, ve6.M0(2131746721, null), ve6.M0(2131746720, null)));
        arrayList.add(new jq8(28, 2131231150, ve6.M0(2131743897, null), ve6.M0(2131746738, null)));
        arrayList.add(new jq8(38, 2131231862, ve6.M0(2131746730, null), ve6.M0(2131746729, null)));
        arrayList.add(new jq8(39, 2131232313, ve6.M0(2131746689, null), ve6.M0(2131746688, null)));
        arrayList.add(new jq8(41, 2131231175, ve6.M0(2131746699, null), ve6.M0(2131746698, null)));
        arrayList.add(new jq8(42, 2131232587, ve6.M0(2131746748, null), ve6.M0(2131746747, null)));
        arrayList.add(new jq8(43, 2131232589, ve6.M0(2131746701, null), ve6.M0(2131746700, null)));
        SparseIntArray sparseIntArray = s1.E0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((jq8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = r11.a;
                }
            }
        }
        Collections.sort(arrayList, new tc7(s1, (byte) 4));
    }

    public static java.lang.String r0(int r14, defpackage.kq8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.r0(int, kq8):java.lang.String");
    }

    public static void t0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(bgc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(bgc.t0).sendRequest(tL_help_saveAppLog, new ag2((byte) 0));
    }

    public static void u0(int i, int i2) {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        String o0 = o0(i2);
        if (o0 != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = o0;
            tL_jsonObjectValue.value = tL_jsonString;
        } else {
            tL_jsonObjectValue.value = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "item";
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new ag2((byte) 0));
    }

    public static void v0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(bgc.t0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new ag2((byte) 0));
    }

    public final void A0() {
        boolean z;
        kq8 kq8Var;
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
        if (getUserConfig().p() && ((kq8Var = this.f) == null || kq8Var.a.months >= ((kq8) this.d.get(this.e)).a.months || this.q0)) {
            z = false;
        } else {
            z = true;
        }
        gl.U3(frameLayout, z, 1.0f, true, false);
        if (this.K.getVisibility() == 0) {
            i6 = gl.M(64.0f);
        }
        rf4 rf4Var = this.Q;
        rf4Var.M = (this.Y + i6) - gl.M(16.0f);
        rf4Var.o1();
        this.Q.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        pa4 pa4Var;
        iq8 iq8Var = this.V;
        if (iq8Var != null && (pa4Var = iq8Var.d) != null && pa4Var.a) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.A0 = new xr0(this, (byte) 6);
        this.hasOwnBackground = true;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int w0 = ctb.w0(null, ctb.Fk, false);
        int w02 = ctb.w0(null, ctb.Ek, false);
        int i = ctb.Dk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{w0, w02, ctb.w0(null, i, false), ctb.w0(null, ctb.Ck, false), ctb.w0(null, ctb.Bk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new op8(context, null);
        this.N = new vq8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (!z) {
            q0(i2, arrayList);
        } else {
            p0(i2, arrayList, false);
            p0(this.currentAccount, arrayList2, true);
            r59.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                ov6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                k41.a(this.currentAccount).c(null);
                if (getMessagesController().M0.isEmpty()) {
                    getMessagesController().l3();
                }
                d51 d = d51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        }
        Rect rect = new Rect();
        Drawable e = m00.e(context, 2131232747);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(ctb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = gl.m;
        this.e0 = new cq8(this, context);
        aoc aocVar = new aoc(this.e0);
        cq8 cq8Var = this.e0;
        wl0 wl0Var = this.y0;
        wl0Var.h = aocVar;
        wl0Var.i = cq8Var;
        aoc aocVar2 = new aoc(this.e0);
        cq8 cq8Var2 = this.e0;
        wl0 wl0Var2 = this.z0;
        wl0Var2.h = aocVar2;
        wl0Var2.i = cq8Var2;
        tb9 tb9Var = new tb9(context, null);
        this.a = tb9Var;
        tb9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new ol0(this, (byte) 7));
        this.a.H0(new bq8(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        tb9 tb9Var2 = this.a;
        rf4 rf4Var = new rf4((gl.M(68.0f) + this.Y) - gl.M(16.0f), this.a);
        this.Q = rf4Var;
        tb9Var2.setLayoutManager(rf4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new vt7(this, (byte) 4));
        this.V = new iq8(this, context);
        d0b d0bVar = new d0b(context);
        this.W = d0bVar;
        d0bVar.c();
        if (z) {
            d0b d0bVar2 = this.W;
            if (this.i0) {
                c0b c0bVar = d0bVar2.a;
                c0bVar.q = true;
                c0bVar.J = false;
                c0bVar.H = true;
                c0bVar.I = true;
                c0bVar.k = gl.M(-14.0f);
                c0b c0bVar2 = this.W.a;
                c0bVar2.x = (short) 2000;
                c0bVar2.y = (short) 3000;
                c0bVar2.r = (byte) 16;
                c0bVar2.G = false;
                c0bVar2.N = 28;
                c0bVar2.P = i;
            } else {
                c0b c0bVar3 = d0bVar2.a;
                c0bVar3.I = true;
                c0bVar3.k = gl.M(28.0f);
                c0b c0bVar4 = this.W.a;
                c0bVar4.x = (short) 2000;
                c0bVar4.y = (short) 3000;
                c0bVar4.r = (byte) 16;
                c0bVar4.G = false;
                c0bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, uxe.c(-2.0f, -1));
        this.e0.addView(this.V, uxe.c(-2.0f, -1));
        this.a.setOnItemClickListener(new bj4(this, (byte) 21));
        this.e0.addView(this.a, uxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        ep8 ep8Var = new ep8(getResourceProvider(), context, false);
        this.f0 = ep8Var;
        ep8Var.L = true;
        ep8Var.setClickable(false);
        ep8Var.w.setClickable(false);
        ep8Var.setStateListAnimator(null);
        x0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.L.addView(this.f0, uxe.c(-1.0f, -1));
        View view = this.L;
        ul0 c = wl0Var.c(view, null, false);
        c.q(hzd.j(this.resourceProvider));
        c.s(gl.M(28.0f));
        c.r(gl.M(5.0f));
        view.setBackground(c);
        f4f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, uxe.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        cm0 cm0Var = new cm0(wl0Var.c(this.K, null, false));
        cm0Var.b(gl.M(40.0f), false);
        this.w0 = new cm0(wl0Var.c(this.e0, null, false));
        this.K.setBackground(cm0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, uxe.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).U0) {
            this.actionBar.setBackButtonImage(2131231247);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, uxe.e(-1, -2, 48));
        y0();
        A0();
        this.V.d.m(200L);
        if (this.q0) {
            gl.e3(new bq8(this, (byte) 1), 400L);
        }
        ov6.d0(this.currentAccount).q1();
        v0(this.j0);
        View view2 = this.fragmentView;
        d38 d38Var = new d38(this, (byte) 15);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(view2, d38Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.m5;
        int i4 = nr7.j5;
        if (i == i3 || i == i4) {
            x0(false);
            this.V.a();
        }
        if (i != nr7.i5 && i != i4) {
            return;
        }
        this.V.b();
        this.V.a();
        A0();
        this.a.getAdapter().f();
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final su3 getEdgeToEdgeSupportMode() {
        return su3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return v4f.a(new e10(this, (byte) 14), ctb.Ck, ctb.Dk, ctb.Ek, ctb.Fk, ctb.Gk, ctb.Hk, ctb.Ik, ctb.Jk, ctb.Kk, ctb.Mk, ctb.Nk, ctb.Lk, ctb.Qk);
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

    public final void m0() {
        bs3 bs3Var;
        if (Build.VERSION.SDK_INT >= 31 && (bs3Var = this.x0) != null) {
            this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - gl.M(132.0f), this.fragmentView.getMeasuredWidth(), gl.M(48.0f) + this.fragmentView.getMeasuredHeight());
            bs3Var.g(1, this.B0);
            bs3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        z0(false);
    }

    @Override
    public final boolean onFragmentCreate() {
        if (getMessagesController().M3()) {
            return false;
        }
        nr7.e().b(this, nr7.m5);
        nr7.e().b(this, nr7.i5);
        getNotificationCenter().b(this, nr7.j5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                vd4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            ayb.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.e().n(this, nr7.m5);
        nr7.e().n(this, nr7.i5);
        getNotificationCenter().n(this, nr7.j5);
    }

    @Override
    public final void onPause() {
        pa4 pa4Var;
        super.onPause();
        iq8 iq8Var = this.V;
        if (iq8Var != null && (pa4Var = iq8Var.d) != null) {
            pa4Var.setDialogVisible(true);
        }
        d0b d0bVar = this.W;
        if (d0bVar != null) {
            d0bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        pa4 pa4Var;
        super.onResume();
        iq8 iq8Var = this.V;
        if (iq8Var != null && (pa4Var = iq8Var.d) != null) {
            pa4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new fy(this, (byte) 16));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(ctb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            d0b d0bVar = this.W;
            if (d0bVar != null && d0bVar.a != null && this.e0 != null) {
                y0();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void s0(int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.s0(int, android.view.View):void");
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
        z0(z);
        return showDialog;
    }

    public final void w0() {
        iq8 iq8Var;
        if (this.e0.getMeasuredWidth() != 0 && this.e0.getMeasuredHeight() != 0 && (iq8Var = this.V) != null && iq8Var.d != null) {
            if (this.i0) {
                int f = yn2.f(0.5f, getThemedColor(ctb.Dk), getThemedColor(ctb.h5));
                pa4 pa4Var = this.s0;
                pa4 pa4Var2 = this.V.d;
                if (pa4Var != pa4Var2 || this.t0 != f) {
                    this.s0 = pa4Var2;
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
            qp8 qp8Var = this.n0;
            qp8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), qp8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
        }
    }

    public final void x0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((kq8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (ve6.a0) {
                    z = false;
                }
                if (!r11.b() && (!ni0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((kq8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(ve6.M0(2131748525, null), null, z);
                    this.L.setOnClickListener(new i10((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.f0.b(r0(this.currentAccount, (kq8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new xu7(this, (byte) 25));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void y0() {
        int i;
        int i2;
        xu4 xu4Var;
        if (this.V != null && this.actionBar != null) {
            boolean z = this.i0;
            if (z) {
                i = ctb.G6;
            } else {
                i = ctb.Kk;
            }
            int w0 = ctb.w0(null, i, false);
            if (w0 != this.u0) {
                this.u0 = w0;
                this.actionBar.L(w0, true);
                this.actionBar.L(w0, false);
            }
            int i3 = ctb.Kk;
            int o = yn2.o(ctb.w0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.q0 != o) {
                aVar.K(o, false);
            }
            this.W.a.g();
            iq8 iq8Var = this.V;
            if (iq8Var != null) {
                TextView textView = iq8Var.a;
                if (z) {
                    i2 = ctb.G6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(ctb.w0(null, i2, false));
                TextView textView2 = this.V.b;
                if (z) {
                    i3 = ctb.G6;
                }
                textView2.setTextColor(ctb.w0(null, i3, false));
                pa4 pa4Var = this.V.d;
                if (pa4Var != null && (xu4Var = pa4Var.b) != null) {
                    if (z) {
                        xu4Var.z = ctb.Ok;
                        xu4Var.A = ctb.Pk;
                    }
                    xu4Var.b();
                }
            }
            w0();
        }
    }

    public final void z0(boolean z) {
        pa4 pa4Var;
        if (z != this.a0) {
            this.a0 = z;
            iq8 iq8Var = this.V;
            if (iq8Var != null && (pa4Var = iq8Var.d) != null) {
                pa4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
