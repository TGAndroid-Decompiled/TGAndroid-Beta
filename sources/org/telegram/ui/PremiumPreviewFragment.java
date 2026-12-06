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
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements ut7 {
    public ps0 A0;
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
    public ur8 M;
    public bt8 N;
    public int O;
    public int P;
    public ah4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public os8 V;
    public t2b W;
    public boolean X;
    public int Y;
    public int Z;
    public ce9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public is8 e0;
    public qs8 f;
    public kr8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final wr8 n0;
    public final wr8 o0;
    public uu5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public mb4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public ks8 v0;
    public int w;
    public um0 w0;
    public int x;
    public final at3 x0;
    public int y;
    public final nm0 y0;
    public final nm0 z0;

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
        this.n0 = new wr8(svb.Ek, svb.Fk, svb.Gk, svb.Hk, null);
        this.p0 = uu5.e;
        wr8 wr8Var = new wr8(svb.Ak, svb.Bk, -1, -1, null);
        this.o0 = wr8Var;
        wr8Var.m = true;
        wr8Var.o = 0.0f;
        wr8Var.p = 0.0f;
        wr8Var.q = 1.0f;
        wr8Var.b = 0.0f;
        wr8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!svb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        xp4 xp4Var = new xp4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            at3 at3Var = new at3(true);
            this.x0 = at3Var;
            q35 q35Var = new q35(null);
            q35Var.d = at3Var;
            q35Var.e = -3;
            q35Var.f = xp4Var;
            this.y0 = new nm0(q35Var, q35Var, q35Var);
        } else {
            this.x0 = null;
            this.y0 = new nm0(xp4Var, xp4Var, xp4Var);
        }
        this.z0 = new nm0(xp4Var, xp4Var, xp4Var);
    }

    public static void o0(org.telegram.ui.ActionBar.e eVar, qs8 qs8Var, String str, ij0 ij0Var) {
        int currentAccount;
        Activity activity;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = j21.a;
        if (eVar == null) {
            currentAccount = uic.t0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (qh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        if (qs8Var == null && (tL_help_premiumPromo = yw6.d0(i).E) != null) {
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
                    qs8Var = new qs8(tL_premiumSubscriptionOption3);
                } else if (i3 == 12) {
                    qs8Var = new qs8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        qs8 qs8Var2 = qs8Var;
        u0();
        if (j21.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.H1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (qs8Var2 != null && (tL_premiumSubscriptionOption = qs8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.X0 = true;
                    }
                    q11.u(launchActivity, qs8Var2.a.bot_url);
                    return;
                }
                qh7 s1 = qh7.s1(i);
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
        sv8 sv8Var = gj0.l;
        if (sv8Var != null && !sv8Var.h.isEmpty()) {
            if (qs8Var2.f == null) {
                qs8Var2.f = gj0.l;
            }
            qs8Var2.a();
            if (qs8Var2.g == null) {
                return;
            }
            gj0.h().p("subs", new sn(eVar, i, ij0Var, qs8Var2, (byte) 8));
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
        qh7 s1 = qh7.s1(i);
        SparseIntArray sparseIntArray = s1.H0;
        if (!z) {
            arrayList.add(new ps8(29, 2131231134, fg6.M0(2131746730, null), fg6.M0(2131746729, null)));
            arrayList.add(new ps8(30, 2131231153, fg6.M0(2131746728, null), fg6.M0(2131746727, null)));
            arrayList.add(new ps8(31, 2131231138, fg6.M0(2131746726, null), fg6.M0(2131746725, null)));
            arrayList.add(new ps8(32, 2131232595, fg6.M0(2131746734, null), fg6.M0(2131746733, null)));
            arrayList.add(new ps8(33, 2131231148, fg6.M0(2131746741, null), fg6.M0(2131746740, null)));
            arrayList.add(new ps8(34, 2131231149, fg6.M0(2131746736, null), fg6.M0(2131746735, null)));
            arrayList.add(new ps8(37, 2131231152, fg6.M0(2131746739, null), fg6.M0(2131746738, null)));
            arrayList.add(new ps8(36, 2131231154, fg6.M0(2131746732, null), fg6.M0(2131746731, null)));
        } else {
            arrayList.add(new ps8(12, 2131231155, fg6.M0(2131746693, null), fg6.M0(2131746692, null)));
            arrayList.add(new ps8(35, 2131232596, fg6.M0(2131746679, null), fg6.M0(2131746678, null)));
            arrayList.add(new ps8(14, 2131231151, fg6.M0(2131746691, null), fg6.M0(2131746690, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ps8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = j21.a;
                }
            }
        }
        Collections.sort(arrayList, new de7(s1, (byte) 3));
    }

    public static void r0(int i, ArrayList arrayList) {
        qh7 s1 = qh7.s1(i);
        String M0 = fg6.M0(2131746675, null);
        yr yrVar = s1.n4;
        arrayList.add(new ps8(0, 2131232314, M0, fg6.a0(null, null, 2131746674, Integer.valueOf(yrVar.x3.f()), Integer.valueOf(yrVar.l1.f()), Integer.valueOf(yrVar.p1.f()), Integer.valueOf(yrVar.q1.f()), 4)));
        arrayList.add(new ps8(14, 2131232162, fg6.M0(2131746651, null), fg6.a0(null, null, 2131746650, new Object[0])));
        arrayList.add(new ps8(1, 2131232323, fg6.M0(2131746641, null), fg6.M0(2131746640, null)));
        arrayList.add(new ps8(2, 2131232320, fg6.M0(2131746689, null), fg6.M0(2131746688, null)));
        arrayList.add(new ps8(8, 2131232324, fg6.M0(2131746639, null), fg6.M0(2131746638, null)));
        arrayList.add(new ps8(3, 2131232309, fg6.M0(2131746669, null), fg6.M0(2131746668, null)));
        arrayList.add(new ps8(4, 2131232319, fg6.M0(2131746659, null), fg6.M0(2131746658, null)));
        arrayList.add(new ps8(5, 2131232321, fg6.M0(2131746653, null), fg6.M0(2131746652, null)));
        arrayList.add(new ps8(11, 2131232312, fg6.M0(2131746684, null), fg6.M0(2131746683, null)));
        arrayList.add(new ps8(9, 2131231866, fg6.M0(2131746702, null), fg6.M0(2131746701, null)));
        arrayList.add(new ps8(6, 2131232311, fg6.M0(2131746664, null), fg6.M0(2131746663, null)));
        arrayList.add(new ps8(27, 2131231136, fg6.M0(2131746666, null), fg6.M0(2131746665, null)));
        arrayList.add(new ps8(7, 2131232310, fg6.M0(2131746699, null), fg6.M0(2131746698, null)));
        arrayList.add(new ps8(24, 2131232596, fg6.M0(2131746648, null), fg6.M0(2131746646, null)));
        arrayList.add(new ps8(10, 2131232313, fg6.M0(2131746697, null), fg6.M0(2131746696, null)));
        arrayList.add(new ps8(12, 2131232595, fg6.M0(2131746681, null), fg6.M0(2131746680, null)));
        arrayList.add(new ps8(13, 2131232322, fg6.M0(2131746643, null), fg6.M0(2131746642, null)));
        arrayList.add(new ps8(22, 2131232597, fg6.M0(2131746636, null), fg6.M0(2131746635, null)));
        arrayList.add(new ps8(23, 2131232593, fg6.M0(2131746662, null), fg6.M0(2131746661, null)));
        arrayList.add(new ps8(26, 2131231865, fg6.M0(2131746677, null), fg6.M0(2131746676, null)));
        arrayList.add(new ps8(28, 2131231150, fg6.M0(2131743847, null), fg6.M0(2131746694, null)));
        arrayList.add(new ps8(38, 2131231862, fg6.M0(2131746686, null), fg6.M0(2131746685, null)));
        arrayList.add(new ps8(39, 2131232313, fg6.M0(2131746645, null), fg6.M0(2131746644, null)));
        arrayList.add(new ps8(41, 2131231175, fg6.M0(2131746655, null), fg6.M0(2131746654, null)));
        arrayList.add(new ps8(42, 2131232592, fg6.M0(2131746704, null), fg6.M0(2131746703, null)));
        arrayList.add(new ps8(43, 2131232594, fg6.M0(2131746657, null), fg6.M0(2131746656, null)));
        SparseIntArray sparseIntArray = s1.G0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ps8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = j21.a;
                }
            }
        }
        Collections.sort(arrayList, new de7(s1, (byte) 4));
    }

    public static java.lang.String s0(int r14, defpackage.qs8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.s0(int, qs8):java.lang.String");
    }

    public static void u0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(uic.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(uic.t0).sendRequest(tL_help_saveAppLog, new sg2((byte) 0));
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
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new sg2((byte) 0));
    }

    public static void w0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(uic.t0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new sg2((byte) 0));
    }

    public final void A0(boolean z) {
        mb4 mb4Var;
        if (z != this.a0) {
            this.a0 = z;
            os8 os8Var = this.V;
            if (os8Var != null && (mb4Var = os8Var.d) != null) {
                mb4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void B0() {
        boolean z;
        qs8 qs8Var;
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
        if (getUserConfig().p() && ((qs8Var = this.f) == null || qs8Var.a.months >= ((qs8) this.d.get(this.e)).a.months || this.q0)) {
            z = false;
        } else {
            z = true;
        }
        ul.V3(frameLayout, z, 1.0f, true, false);
        if (this.K.getVisibility() == 0) {
            i6 = ul.M(64.0f);
        }
        ah4 ah4Var = this.Q;
        ah4Var.M = (this.Y + i6) - ul.M(16.0f);
        ah4Var.o1();
        this.Q.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        mb4 mb4Var;
        os8 os8Var = this.V;
        if (os8Var != null && (mb4Var = os8Var.d) != null && mb4Var.a) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.A0 = new ps0(this, (byte) 6);
        this.hasOwnBackground = true;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int x0 = svb.x0(null, svb.Dk, false);
        int x02 = svb.x0(null, svb.Ck, false);
        int i = svb.Bk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{x0, x02, svb.x0(null, i, false), svb.x0(null, svb.Ak, false), svb.x0(null, svb.zk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new ur8(context, null);
        this.N = new bt8(context);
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
            d89.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                yw6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                c51.a(this.currentAccount).c(null);
                if (getMessagesController().O0.isEmpty()) {
                    getMessagesController().l3();
                }
                v51 d = v51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        }
        Rect rect = new Rect();
        Drawable e = f10.e(context, 2131232752);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(svb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = ul.m;
        this.e0 = new is8(this, context);
        wqc wqcVar = new wqc(this.e0);
        is8 is8Var = this.e0;
        nm0 nm0Var = this.y0;
        nm0Var.h = wqcVar;
        nm0Var.i = is8Var;
        wqc wqcVar2 = new wqc(this.e0);
        is8 is8Var2 = this.e0;
        nm0 nm0Var2 = this.z0;
        nm0Var2.h = wqcVar2;
        nm0Var2.i = is8Var2;
        ce9 ce9Var = new ce9(context, null);
        this.a = ce9Var;
        ce9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new fm0(this, (byte) 7));
        this.a.H0(new hs8(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        ce9 ce9Var2 = this.a;
        ah4 ah4Var = new ah4((ul.M(68.0f) + this.Y) - ul.M(16.0f), this.a);
        this.Q = ah4Var;
        ce9Var2.setLayoutManager(ah4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new wr7(this, (byte) 5));
        this.V = new os8(this, context);
        t2b t2bVar = new t2b(context);
        this.W = t2bVar;
        t2bVar.c();
        if (z) {
            t2b t2bVar2 = this.W;
            if (this.i0) {
                s2b s2bVar = t2bVar2.a;
                s2bVar.q = true;
                s2bVar.J = false;
                s2bVar.H = true;
                s2bVar.I = true;
                s2bVar.k = ul.M(-14.0f);
                s2b s2bVar2 = this.W.a;
                s2bVar2.x = (short) 2000;
                s2bVar2.y = (short) 3000;
                s2bVar2.r = (byte) 16;
                s2bVar2.G = false;
                s2bVar2.N = 28;
                s2bVar2.P = i;
            } else {
                s2b s2bVar3 = t2bVar2.a;
                s2bVar3.I = true;
                s2bVar3.k = ul.M(28.0f);
                s2b s2bVar4 = this.W.a;
                s2bVar4.x = (short) 2000;
                s2bVar4.y = (short) 3000;
                s2bVar4.r = (byte) 16;
                s2bVar4.G = false;
                s2bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, n0f.c(-2.0f, -1));
        this.e0.addView(this.V, n0f.c(-2.0f, -1));
        this.a.setOnItemClickListener(new hk4(this, (byte) 21));
        this.e0.addView(this.a, n0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        kr8 kr8Var = new kr8(getResourceProvider(), context, false);
        this.f0 = kr8Var;
        kr8Var.L = true;
        kr8Var.setClickable(false);
        kr8Var.w.setClickable(false);
        kr8Var.setStateListAnimator(null);
        y0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        this.L.addView(this.f0, n0f.c(-1.0f, -1));
        View view = this.L;
        lm0 c = nm0Var.c(view, null, false);
        c.q(c2e.j(this.resourceProvider));
        c.s(ul.M(28.0f));
        c.r(ul.M(5.0f));
        view.setBackground(c);
        b7f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, n0f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        um0 um0Var = new um0(nm0Var.c(this.K, null, false));
        um0Var.b(ul.M(40.0f), false);
        this.w0 = new um0(nm0Var.c(this.e0, null, false));
        this.K.setBackground(um0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, n0f.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).U0) {
            this.actionBar.setBackButtonImage(2131231247);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, n0f.e(-1, -2, 48));
        z0();
        B0();
        this.V.d.m(200L);
        if (this.q0) {
            ul.f3(new hs8(this, (byte) 1), 400L);
        }
        yw6.d0(this.currentAccount).q1();
        w0(this.j0);
        View view2 = this.fragmentView;
        z58 z58Var = new z58(this, (byte) 14);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(view2, z58Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.o5;
        int i4 = yt7.l5;
        if (i == i3 || i == i4) {
            y0(false);
            this.V.a();
        }
        if (i != yt7.k5 && i != i4) {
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
    public final rv3 getEdgeToEdgeSupportMode() {
        return rv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return r7f.a(new x10(this, (byte) 14), svb.Ak, svb.Bk, svb.Ck, svb.Dk, svb.Ek, svb.Fk, svb.Gk, svb.Hk, svb.Ik, svb.Kk, svb.Lk, svb.Jk, svb.Ok);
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
        at3 at3Var;
        if (Build.VERSION.SDK_INT >= 31 && (at3Var = this.x0) != null) {
            this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - ul.M(132.0f), this.fragmentView.getMeasuredWidth(), ul.M(48.0f) + this.fragmentView.getMeasuredHeight());
            at3Var.g(1, this.B0);
            at3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
        yt7.e().b(this, yt7.o5);
        yt7.e().b(this, yt7.k5);
        getNotificationCenter().b(this, yt7.l5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                df4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            q0c.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.e().n(this, yt7.o5);
        yt7.e().n(this, yt7.k5);
        getNotificationCenter().n(this, yt7.l5);
    }

    @Override
    public final void onPause() {
        mb4 mb4Var;
        super.onPause();
        os8 os8Var = this.V;
        if (os8Var != null && (mb4Var = os8Var.d) != null) {
            mb4Var.setDialogVisible(true);
        }
        t2b t2bVar = this.W;
        if (t2bVar != null) {
            t2bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        mb4 mb4Var;
        super.onResume();
        os8 os8Var = this.V;
        if (os8Var != null && (mb4Var = os8Var.d) != null) {
            mb4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new yy(this, (byte) 16));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(svb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            t2b t2bVar = this.W;
            if (t2bVar != null && t2bVar.a != null && this.e0 != null) {
                z0();
            }
        } catch (Exception e) {
            if4.g(e, true);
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
        os8 os8Var;
        if (this.e0.getMeasuredWidth() != 0 && this.e0.getMeasuredHeight() != 0 && (os8Var = this.V) != null && os8Var.d != null) {
            if (this.i0) {
                int f = qo2.f(0.5f, getThemedColor(svb.Bk), getThemedColor(svb.h5));
                mb4 mb4Var = this.s0;
                mb4 mb4Var2 = this.V.d;
                if (mb4Var != mb4Var2 || this.t0 != f) {
                    this.s0 = mb4Var2;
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
            wr8 wr8Var = this.n0;
            wr8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), wr8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
        }
    }

    public final void y0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((qs8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (fg6.a0) {
                    z = false;
                }
                if (!j21.b() && (!gj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((qs8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(fg6.M0(2131748523, null), null, z);
                    this.L.setOnClickListener(new b20((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.f0.b(s0(this.currentAccount, (qs8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new os7(this, (byte) 26));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void z0() {
        int i;
        int i2;
        ew4 ew4Var;
        if (this.V != null && this.actionBar != null) {
            boolean z = this.i0;
            if (z) {
                i = svb.G6;
            } else {
                i = svb.Ik;
            }
            int x0 = svb.x0(null, i, false);
            if (x0 != this.u0) {
                this.u0 = x0;
                this.actionBar.L(x0, true);
                this.actionBar.L(x0, false);
            }
            int i3 = svb.Ik;
            int o = qo2.o(svb.x0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.q0 != o) {
                aVar.K(o, false);
            }
            this.W.a.g();
            os8 os8Var = this.V;
            if (os8Var != null) {
                TextView textView = os8Var.a;
                if (z) {
                    i2 = svb.G6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(svb.x0(null, i2, false));
                TextView textView2 = this.V.b;
                if (z) {
                    i3 = svb.G6;
                }
                textView2.setTextColor(svb.x0(null, i3, false));
                mb4 mb4Var = this.V.d;
                if (mb4Var != null && (ew4Var = mb4Var.b) != null) {
                    if (z) {
                        ew4Var.z = svb.Mk;
                        ew4Var.A = svb.Nk;
                    }
                    ew4Var.b();
                }
            }
            x0();
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
