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
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements f38 {
    public final qx3 A0;
    public final ko0 B0;
    public final ko0 C0;
    public ud0 D0;
    public final ArrayList E0;
    public final RectF F0;
    public Drawable G0;
    public int H;
    public int H0;
    public int I;
    public int J;
    public int K;
    public int L;
    public Drawable M;
    public FrameLayout N;
    public FrameLayout O;
    public a29 P;
    public i39 Q;
    public int R;
    public int S;
    public mm4 T;
    public final Paint U;
    public LinearGradient V;
    public final Matrix W;
    public final Paint X;
    public v29 Y;
    public teb Z;
    public uo9 a;
    public boolean a0;
    public final ArrayList b;
    public int b0;
    public final ArrayList c;
    public int c0;
    public final ArrayList d;
    public boolean d0;
    public int e;
    public boolean e0;
    public x29 f;
    public float f0;
    public int g0;
    public int h;
    public p29 h0;
    public q19 i0;
    public float j0;
    public final boolean k0;
    public final boolean l0;
    public final String m0;
    public boolean n;
    public boolean n0;
    public final Bitmap o0;
    public final Canvas p0;
    public final c29 q0;
    public int r;
    public final c29 r0;
    public int s;
    public b36 s0;
    int showAdsRow;
    public boolean t0;
    public float u0;
    public xg4 v0;
    public int w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public r29 y0;
    public ro0 z0;

    public PremiumPreviewFragment(int i, String str) {
        super(null);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        boolean z = false;
        this.e = 0;
        this.U = new Paint(1);
        this.W = new Matrix();
        this.X = new Paint(1);
        Bitmap createBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        this.o0 = createBitmap;
        this.p0 = new Canvas(createBitmap);
        this.q0 = new c29(l8c.yk, l8c.zk, l8c.Ak, l8c.Bk, null);
        this.s0 = b36.e;
        c29 c29Var = new c29(l8c.uk, l8c.vk, -1, -1, null);
        this.r0 = c29Var;
        c29Var.m = true;
        c29Var.o = 0.0f;
        c29Var.p = 0.0f;
        c29Var.q = 1.0f;
        c29Var.b = 0.0f;
        c29Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.E0 = arrayList;
        RectF rectF = new RectF();
        this.F0 = rectF;
        arrayList.add(rectF);
        this.k0 = i;
        if (!l8c.I.o() && i == 1) {
            z = true;
        }
        this.l0 = z;
        this.m0 = str;
        aj4 aj4Var = new aj4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            qx3 qx3Var = new qx3(true);
            this.A0 = qx3Var;
            lb5 lb5Var = new lb5(null);
            lb5Var.d = qx3Var;
            lb5Var.e = -3;
            lb5Var.f = aj4Var;
            this.B0 = new ko0(lb5Var, lb5Var, lb5Var);
        } else {
            this.A0 = null;
            this.B0 = new ko0(aj4Var, aj4Var, aj4Var);
        }
        this.C0 = new ko0(aj4Var, aj4Var, aj4Var);
    }

    public static java.lang.String A0(int r14, defpackage.x29 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.A0(int, x29):java.lang.String");
    }

    public static void C0() {
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(hwc.w0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(hwc.w0).sendRequest(tLMethod_help_saveAppLog, new lj2((byte) 0));
    }

    public static void D0(int i, int i2) {
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        String x0 = x0(i2);
        if (x0 != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = x0;
            tL_jsonObjectValue.value = tL_jsonString;
        } else {
            tL_jsonObjectValue.value = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "item";
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_help_saveAppLog, new lj2((byte) 0));
    }

    public static void E0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hwc.w0);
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
        connectionsManager.sendRequest(tLMethod_help_saveAppLog, new lj2((byte) 0));
    }

    public static void w0(org.telegram.ui.ActionBar.e eVar, x29 x29Var, String str, e8e e8eVar) {
        int currentAccount;
        Activity activity;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = g41.a;
        if (eVar == null) {
            currentAccount = hwc.w0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (pq7.v1(i).A2()) {
            i5.b(i);
            return;
        }
        if (x29Var == null && (tL_help_premiumPromo = x57.e0(i).H) != null) {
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
                    x29Var = new x29(tL_premiumSubscriptionOption3);
                } else if (i3 == 12) {
                    x29Var = new x29(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        x29 x29Var2 = x29Var;
        C0();
        if (g41.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.O1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (x29Var2 != null && (tL_premiumSubscriptionOption = x29Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.a1 = true;
                    }
                    m31.u(launchActivity, x29Var2.a.bot_url);
                    return;
                }
                pq7 v1 = pq7.v1(i);
                if (!TextUtils.isEmpty(v1.r4.T0.f)) {
                    launchActivity.a1 = true;
                    launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + v1.r4.T0.f + "?start=" + str)), null);
                    return;
                } else if (!TextUtils.isEmpty(v1.r4.V0.f)) {
                    launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + v1.r4.V0.f)), null);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        b69 b69Var = yk0.l;
        if (b69Var != null && !b69Var.h.isEmpty()) {
            if (x29Var2.f == null) {
                x29Var2.f = yk0.l;
            }
            x29Var2.a();
            if (x29Var2.g == null) {
                return;
            }
            yk0.h().p("subs", new cp(eVar, i, e8eVar, x29Var2, (byte) 8));
        }
    }

    public static String x0(int i) {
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

    public static void y0(int i, ArrayList arrayList, boolean z) {
        pq7 v1 = pq7.v1(i);
        SparseIntArray sparseIntArray = v1.K0;
        if (!z) {
            arrayList.add(new w29(29, 2131231135, xo6.M0(2131746616, null), xo6.M0(2131746615, null)));
            arrayList.add(new w29(30, 2131231154, xo6.M0(2131746614, null), xo6.M0(2131746613, null)));
            arrayList.add(new w29(31, 2131231139, xo6.M0(2131746612, null), xo6.M0(2131746611, null)));
            arrayList.add(new w29(32, 2131232602, xo6.M0(2131746620, null), xo6.M0(2131746619, null)));
            arrayList.add(new w29(33, 2131231149, xo6.M0(2131746627, null), xo6.M0(2131746626, null)));
            arrayList.add(new w29(34, 2131231150, xo6.M0(2131746622, null), xo6.M0(2131746621, null)));
            arrayList.add(new w29(37, 2131231153, xo6.M0(2131746625, null), xo6.M0(2131746624, null)));
            arrayList.add(new w29(36, 2131231155, xo6.M0(2131746618, null), xo6.M0(2131746617, null)));
        } else {
            arrayList.add(new w29(12, 2131231156, xo6.M0(2131746579, null), xo6.M0(2131746578, null)));
            arrayList.add(new w29(35, 2131232603, xo6.M0(2131746565, null), xo6.M0(2131746564, null)));
            arrayList.add(new w29(14, 2131231152, xo6.M0(2131746577, null), xo6.M0(2131746576, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((w29) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = g41.a;
                }
            }
        }
        Collections.sort(arrayList, new en7(v1, (byte) 3));
    }

    public static void z0(int i, ArrayList arrayList) {
        pq7 v1 = pq7.v1(i);
        String M0 = xo6.M0(2131746561, null);
        ht htVar = v1.r4;
        arrayList.add(new w29(0, 2131232321, M0, xo6.a0(null, null, 2131746560, Integer.valueOf(htVar.B3.f()), Integer.valueOf(htVar.p1.f()), Integer.valueOf(htVar.t1.f()), Integer.valueOf(htVar.u1.f()), 4)));
        arrayList.add(new w29(14, 2131232169, xo6.M0(2131746537, null), xo6.a0(null, null, 2131746536, new Object[0])));
        arrayList.add(new w29(1, 2131232330, xo6.M0(2131746527, null), xo6.M0(2131746526, null)));
        arrayList.add(new w29(2, 2131232327, xo6.M0(2131746575, null), xo6.M0(2131746574, null)));
        arrayList.add(new w29(8, 2131232331, xo6.M0(2131746525, null), xo6.M0(2131746524, null)));
        arrayList.add(new w29(3, 2131232316, xo6.M0(2131746555, null), xo6.M0(2131746554, null)));
        arrayList.add(new w29(4, 2131232326, xo6.M0(2131746545, null), xo6.M0(2131746544, null)));
        arrayList.add(new w29(5, 2131232328, xo6.M0(2131746539, null), xo6.M0(2131746538, null)));
        arrayList.add(new w29(11, 2131232319, xo6.M0(2131746570, null), xo6.M0(2131746569, null)));
        arrayList.add(new w29(9, 2131231872, xo6.M0(2131746588, null), xo6.M0(2131746587, null)));
        arrayList.add(new w29(6, 2131232318, xo6.M0(2131746550, null), xo6.M0(2131746549, null)));
        arrayList.add(new w29(27, 2131231137, xo6.M0(2131746552, null), xo6.M0(2131746551, null)));
        arrayList.add(new w29(7, 2131232317, xo6.M0(2131746585, null), xo6.M0(2131746584, null)));
        arrayList.add(new w29(24, 2131232603, xo6.M0(2131746534, null), xo6.M0(2131746532, null)));
        arrayList.add(new w29(10, 2131232320, xo6.M0(2131746583, null), xo6.M0(2131746582, null)));
        arrayList.add(new w29(12, 2131232602, xo6.M0(2131746567, null), xo6.M0(2131746566, null)));
        arrayList.add(new w29(13, 2131232329, xo6.M0(2131746529, null), xo6.M0(2131746528, null)));
        arrayList.add(new w29(22, 2131232604, xo6.M0(2131746522, null), xo6.M0(2131746521, null)));
        arrayList.add(new w29(23, 2131232600, xo6.M0(2131746548, null), xo6.M0(2131746547, null)));
        arrayList.add(new w29(26, 2131231871, xo6.M0(2131746563, null), xo6.M0(2131746562, null)));
        arrayList.add(new w29(28, 2131231151, xo6.M0(2131743698, null), xo6.M0(2131746580, null)));
        arrayList.add(new w29(38, 2131231868, xo6.M0(2131746572, null), xo6.M0(2131746571, null)));
        arrayList.add(new w29(39, 2131232320, xo6.M0(2131746531, null), xo6.M0(2131746530, null)));
        arrayList.add(new w29(41, 2131231176, xo6.M0(2131746541, null), xo6.M0(2131746540, null)));
        arrayList.add(new w29(42, 2131232599, xo6.M0(2131746590, null), xo6.M0(2131746589, null)));
        arrayList.add(new w29(43, 2131232601, xo6.M0(2131746543, null), xo6.M0(2131746542, null)));
        SparseIntArray sparseIntArray = v1.J0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((w29) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = g41.a;
                }
            }
        }
        Collections.sort(arrayList, new en7(v1, (byte) 4));
    }

    public final void B0(int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.B0(int, android.view.View):void");
    }

    public final void F0() {
        v29 v29Var;
        if (this.h0.getMeasuredWidth() != 0 && this.h0.getMeasuredHeight() != 0 && (v29Var = this.Y) != null && v29Var.d != null) {
            if (this.l0) {
                int f = or2.f(0.5f, getThemedColor(l8c.vk), getThemedColor(l8c.b5));
                xg4 xg4Var = this.v0;
                xg4 xg4Var2 = this.Y.d;
                if (xg4Var != xg4Var2 || this.w0 != f) {
                    this.v0 = xg4Var2;
                    this.w0 = f;
                    Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                    new Canvas(createBitmap).drawColor(f);
                    this.Y.d.setBackgroundBitmap(createBitmap);
                    return;
                }
                return;
            }
            int measuredWidth = this.h0.getMeasuredWidth();
            int measuredHeight = this.h0.getMeasuredHeight();
            c29 c29Var = this.q0;
            c29Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.p0;
            canvas.save();
            canvas.scale(100.0f / this.h0.getMeasuredWidth(), 100.0f / this.h0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.h0.getMeasuredWidth(), this.h0.getMeasuredHeight(), c29Var.f);
            canvas.restore();
            this.Y.d.setBackgroundBitmap(this.o0);
        }
    }

    public final void G0(boolean z) {
        if (this.i0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((x29) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (xo6.a0) {
                    z = false;
                }
                if (!g41.b() && (!yk0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((x29) arrayList.get(this.e)).f == null)) {
                    this.i0.b(xo6.M0(2131748415, null), null, z);
                    this.O.setOnClickListener(new q30((byte) 1));
                    this.i0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.i0.b(A0(this.currentAccount, (x29) arrayList.get(this.e)), null, z);
                    this.O.setOnClickListener(new h29(this, (byte) 1));
                    this.i0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void H0() {
        int i;
        int i2;
        g25 g25Var;
        if (this.Y != null && this.actionBar != null) {
            boolean z = this.l0;
            if (z) {
                i = l8c.A6;
            } else {
                i = l8c.Ck;
            }
            int v0 = l8c.v0(null, i, false);
            if (v0 != this.x0) {
                this.x0 = v0;
                this.actionBar.L(v0, true);
                this.actionBar.L(v0, false);
            }
            int i3 = l8c.Ck;
            int p = or2.p(l8c.v0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.t0 != p) {
                aVar.K(p, false);
            }
            this.Z.a.g();
            v29 v29Var = this.Y;
            if (v29Var != null) {
                TextView textView = v29Var.a;
                if (z) {
                    i2 = l8c.A6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(l8c.v0(null, i2, false));
                TextView textView2 = this.Y.b;
                if (z) {
                    i3 = l8c.A6;
                }
                textView2.setTextColor(l8c.v0(null, i3, false));
                xg4 xg4Var = this.Y.d;
                if (xg4Var != null && (g25Var = xg4Var.b) != null) {
                    if (z) {
                        g25Var.z = l8c.Gk;
                        g25Var.A = l8c.Hk;
                    }
                    g25Var.b();
                }
            }
            F0();
        }
    }

    public final void I0(boolean z) {
        xg4 xg4Var;
        if (z != this.d0) {
            this.d0 = z;
            v29 v29Var = this.Y;
            if (v29Var != null && (xg4Var = v29Var.d) != null) {
                xg4Var.setDialogVisible(z);
            }
            this.Z.setPaused(z);
            this.h0.invalidate();
        }
    }

    public final void J0() {
        boolean z;
        x29 x29Var;
        this.y = -1;
        this.I = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.K = -1;
        this.showAdsRow = -1;
        this.L = -1;
        this.h = 1;
        this.n = true;
        int size = this.b.size() + 1;
        this.h = size;
        this.r = size;
        boolean z2 = this.k0;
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
        this.H = i4;
        this.h = i4 + 2;
        this.J = i4 + 1;
        if (z2 && getUserConfig().p()) {
            int i5 = this.h;
            this.K = i5;
            this.showAdsRow = i5 + 1;
            this.h = i5 + 3;
            this.L = i5 + 2;
        }
        FrameLayout frameLayout = this.N;
        int i6 = 0;
        if (getUserConfig().p() && ((x29Var = this.f) == null || x29Var.a.months >= ((x29) this.d.get(this.e)).a.months || this.t0)) {
            z = false;
        } else {
            z = true;
        }
        cn.X3(frameLayout, z, 1.0f, true, false);
        if (this.N.getVisibility() == 0) {
            i6 = cn.M(64.0f);
        }
        mm4 mm4Var = this.T;
        mm4Var.M = (this.b0 + i6) - cn.M(16.0f);
        mm4Var.o1();
        this.T.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        xg4 xg4Var;
        v29 v29Var = this.Y;
        if (v29Var != null && (xg4Var = v29Var.d) != null && xg4Var.a) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.D0 = new ud0(this, (byte) 7);
        this.hasOwnBackground = true;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.U;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = l8c.v0(null, l8c.xk, false);
        int v02 = l8c.v0(null, l8c.wk, false);
        int i = l8c.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, l8c.v0(null, i, false), l8c.v0(null, l8c.uk, false), l8c.v0(null, l8c.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.V = linearGradient2;
        linearGradient2.setLocalMatrix(this.W);
        this.X.setShader(this.V);
        this.P = new a29(context, null);
        this.Q = new i39(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.k0;
        if (!z) {
            z0(i2, arrayList);
        } else {
            y0(i2, arrayList, false);
            y0(this.currentAccount, arrayList2, true);
            vi9.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                x57.e0(this.currentAccount).o0(tL_inputStickerSetShortName, false);
                y61.a(this.currentAccount).c(null);
                if (getMessagesController().R0.isEmpty()) {
                    getMessagesController().p3();
                }
                r71 d = r71.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        }
        Rect rect = new Rect();
        Drawable e = y50.e(context, 2131232760);
        this.M = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(l8c.b5), PorterDuff.Mode.MULTIPLY));
        this.M.getPadding(rect);
        this.b0 = cn.m;
        this.h0 = new p29(this, context);
        c6d c6dVar = new c6d(this.h0);
        p29 p29Var = this.h0;
        ko0 ko0Var = this.B0;
        ko0Var.h = c6dVar;
        ko0Var.i = p29Var;
        c6d c6dVar2 = new c6d(this.h0);
        p29 p29Var2 = this.h0;
        ko0 ko0Var2 = this.C0;
        ko0Var2.h = c6dVar2;
        ko0Var2.i = p29Var2;
        uo9 uo9Var = new uo9(context, null);
        this.a = uo9Var;
        uo9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new co0(this, (byte) 8));
        this.a.J0(new o29(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        uo9 uo9Var2 = this.a;
        mm4 mm4Var = new mm4((cn.M(68.0f) + this.b0) - cn.M(16.0f), this.a);
        this.T = mm4Var;
        uo9Var2.setLayoutManager(mm4Var);
        this.T.R = true;
        this.a.setAdapter(new b0(this));
        this.a.l(new lk7(this, (byte) 7));
        this.Y = new v29(this, context);
        teb tebVar = new teb(context);
        this.Z = tebVar;
        tebVar.c();
        if (z) {
            teb tebVar2 = this.Z;
            if (this.l0) {
                seb sebVar = tebVar2.a;
                sebVar.q = true;
                sebVar.J = false;
                sebVar.H = true;
                sebVar.I = true;
                sebVar.k = cn.M(-14.0f);
                seb sebVar2 = this.Z.a;
                sebVar2.x = (short) 2000;
                sebVar2.y = (short) 3000;
                sebVar2.r = (byte) 16;
                sebVar2.G = false;
                sebVar2.N = 28;
                sebVar2.P = i;
            } else {
                seb sebVar3 = tebVar2.a;
                sebVar3.I = true;
                sebVar3.k = cn.M(28.0f);
                seb sebVar4 = this.Z.a;
                sebVar4.x = (short) 2000;
                sebVar4.y = (short) 3000;
                sebVar4.r = (byte) 16;
                sebVar4.G = false;
                sebVar4.N = 28;
            }
        }
        this.Y.d.setStarParticlesView(this.Z);
        this.h0.addView(this.Z, mgf.c(-2.0f, -1));
        this.h0.addView(this.Y, mgf.c(-2.0f, -1));
        this.a.setOnItemClickListener(new ep4(this, (byte) 23));
        this.h0.addView(this.a, mgf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.O = new FrameLayout(context);
        q19 q19Var = new q19(getResourceProvider(), context, false);
        this.i0 = q19Var;
        q19Var.Q = true;
        q19Var.setClickable(false);
        q19Var.y.setClickable(false);
        q19Var.setStateListAnimator(null);
        G0(false);
        this.N = new FrameLayout(context);
        this.O.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.O.addView(this.i0, mgf.c(-1.0f, -1));
        View view = this.O;
        io0 c = ko0Var.c(view, null, false);
        c.q(fie.j(this.resourceProvider));
        c.s(cn.M(28.0f));
        c.r(cn.M(5.0f));
        view.setBackground(c);
        anf.b(this.O, 0.02f, 1.5f);
        this.N.addView(this.O, mgf.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ro0 ro0Var = new ro0(ko0Var.c(this.N, null, false));
        ro0Var.b(cn.M(40.0f), false);
        this.z0 = new ro0(ko0Var.c(this.h0, null, false));
        this.N.setBackground(ro0Var);
        if (getUserConfig().o()) {
            this.h0.addView(this.N, mgf.e(-1, -2, 80));
        }
        this.fragmentView = this.h0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).X0) {
            this.actionBar.setBackButtonImage(2131231250);
        } else {
            this.actionBar.setBackButtonImage(2131231249);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 28));
        this.actionBar.setForceSkipTouches(true);
        this.h0.addView(this.actionBar, mgf.e(-1, -2, 48));
        H0();
        J0();
        this.Y.d.m(200L);
        if (this.t0) {
            cn.h3(new o29(this, (byte) 1), 400L);
        }
        x57.e0(this.currentAccount).r1();
        E0(this.m0);
        View view2 = this.fragmentView;
        xc8 xc8Var = new xc8(this, (byte) 19);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(view2, xc8Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.s5;
        int i4 = j38.p5;
        if (i == i3 || i == i4) {
            G0(false);
            this.Y.a();
        }
        if (i != j38.o5 && i != i4) {
            return;
        }
        this.Y.b();
        this.Y.a();
        J0();
        this.a.getAdapter().f();
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final f04 getEdgeToEdgeSupportMode() {
        return f04.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return qnf.a(new m30(this, (byte) 14), l8c.uk, l8c.vk, l8c.wk, l8c.xk, l8c.yk, l8c.zk, l8c.Ak, l8c.Bk, l8c.Ck, l8c.Ek, l8c.Fk, l8c.Dk, l8c.Ik);
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        return this.l0;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        I0(false);
    }

    @Override
    public final boolean onFragmentCreate() {
        if (getMessagesController().R3()) {
            return false;
        }
        j38.e().b(this, j38.s5);
        j38.e().b(this, j38.o5);
        getNotificationCenter().b(this, j38.p5);
        if (getMediaDataController().H != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().H.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                ok4.I(this.currentAccount).a0(document, getMediaDataController().H, 3, 0);
            }
        }
        if (this.k0) {
            wdc.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.e().n(this, j38.s5);
        j38.e().n(this, j38.o5);
        getNotificationCenter().n(this, j38.p5);
    }

    @Override
    public final void onPause() {
        xg4 xg4Var;
        super.onPause();
        v29 v29Var = this.Y;
        if (v29Var != null && (xg4Var = v29Var.d) != null) {
            xg4Var.setDialogVisible(true);
        }
        teb tebVar = this.Z;
        if (tebVar != null) {
            tebVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        xg4 xg4Var;
        super.onResume();
        v29 v29Var = this.Y;
        if (v29Var != null && (xg4Var = v29Var.d) != null) {
            xg4Var.setPaused(false);
            this.Y.d.setDialogVisible(false);
        }
        this.Z.setPaused(false);
        setBulletinDelegate(new k00(this, (byte) 18));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(l8c.b5);
        Drawable drawable = this.M;
        if (drawable != null && (drawable != this.G0 || themedColor != this.H0)) {
            this.G0 = drawable;
            this.H0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            teb tebVar = this.Z;
            if (tebVar != null && tebVar.a != null && this.h0 != null) {
                H0();
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
        I0(z);
        return showDialog;
    }

    public final void u0() {
        qx3 qx3Var;
        if (Build.VERSION.SDK_INT >= 31 && (qx3Var = this.A0) != null) {
            this.F0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.s0.d) - cn.M(132.0f), this.fragmentView.getMeasuredWidth(), cn.M(48.0f) + this.fragmentView.getMeasuredHeight());
            qx3Var.g(1, this.E0);
            qx3Var.e(this.D0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
