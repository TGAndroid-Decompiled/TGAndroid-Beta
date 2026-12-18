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
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements r18 {
    public final jw3 A0;
    public final jn0 B0;
    public final jn0 C0;
    public uc0 D0;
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
    public n09 P;
    public v19 Q;
    public int R;
    public int S;
    public il4 T;
    public final Paint U;
    public LinearGradient V;
    public final Matrix W;
    public final Paint X;
    public i19 Y;
    public wcb Z;
    public bn9 a;
    public boolean a0;
    public final ArrayList b;
    public int b0;
    public final ArrayList c;
    public int c0;
    public final ArrayList d;
    public boolean d0;
    public int e;
    public boolean e0;
    public k19 f;
    public float f0;
    public int g0;
    public int h;
    public c19 h0;
    public d09 i0;
    public float j0;
    public final boolean k0;
    public final boolean l0;
    public final String m0;
    public boolean n;
    public boolean n0;
    public final Bitmap o0;
    public final Canvas p0;
    public final p09 q0;
    public int r;
    public final p09 r0;
    public int s;
    public u16 s0;
    int showAdsRow;
    public boolean t0;
    public float u0;
    public tf4 v0;
    public int w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public e19 y0;
    public rn0 z0;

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
        this.q0 = new p09(j6c.yk, j6c.zk, j6c.Ak, j6c.Bk, null);
        this.s0 = u16.e;
        p09 p09Var = new p09(j6c.uk, j6c.vk, -1, -1, null);
        this.r0 = p09Var;
        p09Var.m = true;
        p09Var.o = 0.0f;
        p09Var.p = 0.0f;
        p09Var.q = 1.0f;
        p09Var.b = 0.0f;
        p09Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.E0 = arrayList;
        RectF rectF = new RectF();
        this.F0 = rectF;
        arrayList.add(rectF);
        this.k0 = i;
        if (!j6c.I.o() && i == 1) {
            z = true;
        }
        this.l0 = z;
        this.m0 = str;
        bb4 bb4Var = new bb4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            jw3 jw3Var = new jw3(true);
            this.A0 = jw3Var;
            ca5 ca5Var = new ca5(null);
            ca5Var.d = jw3Var;
            ca5Var.e = -3;
            ca5Var.f = bb4Var;
            this.B0 = new jn0(ca5Var, ca5Var, ca5Var);
        } else {
            this.A0 = null;
            this.B0 = new jn0(bb4Var, bb4Var, bb4Var);
        }
        this.C0 = new jn0(bb4Var, bb4Var, bb4Var);
    }

    public static java.lang.String A0(int r14, defpackage.k19 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.A0(int, k19):java.lang.String");
    }

    public static void C0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(ztc.w0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_help_saveAppLog, new hi2((byte) 0));
    }

    public static void D0(int i, int i2) {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        String w0 = w0(i2);
        if (w0 != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = w0;
            tL_jsonObjectValue.value = tL_jsonString;
        } else {
            tL_jsonObjectValue.value = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "item";
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new hi2((byte) 0));
    }

    public static void E0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ztc.w0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new hi2((byte) 0));
    }

    public static void v0(org.telegram.ui.ActionBar.e eVar, k19 k19Var, String str, p5e p5eVar) {
        int currentAccount;
        Activity activity;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = g31.a;
        if (eVar == null) {
            currentAccount = ztc.w0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (ep7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        if (k19Var == null && (tL_help_premiumPromo = l47.d0(i).H) != null) {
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
                    k19Var = new k19(tL_premiumSubscriptionOption3);
                } else if (i3 == 12) {
                    k19Var = new k19(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        k19 k19Var2 = k19Var;
        C0();
        if (g31.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.L1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (k19Var2 != null && (tL_premiumSubscriptionOption = k19Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.a1 = true;
                    }
                    l21.u(launchActivity, k19Var2.a.bot_url);
                    return;
                }
                ep7 s1 = ep7.s1(i);
                if (!TextUtils.isEmpty(s1.q4.O0.f)) {
                    launchActivity.a1 = true;
                    launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + s1.q4.O0.f + "?start=" + str)), null);
                    return;
                } else if (!TextUtils.isEmpty(s1.q4.Q0.f)) {
                    launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + s1.q4.Q0.f)), null);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        n49 n49Var = yj0.l;
        if (n49Var != null && !n49Var.h.isEmpty()) {
            if (k19Var2.f == null) {
                k19Var2.f = yj0.l;
            }
            k19Var2.a();
            if (k19Var2.g == null) {
                return;
            }
            yj0.h().p("subs", new bo(eVar, i, p5eVar, k19Var2, (byte) 8));
        }
    }

    public static String w0(int i) {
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

    public static void x0(int i, ArrayList arrayList, boolean z) {
        ep7 s1 = ep7.s1(i);
        SparseIntArray sparseIntArray = s1.K0;
        if (!z) {
            arrayList.add(new j19(29, 2131231134, on6.M0(2131746661, null), on6.M0(2131746660, null)));
            arrayList.add(new j19(30, 2131231153, on6.M0(2131746659, null), on6.M0(2131746658, null)));
            arrayList.add(new j19(31, 2131231138, on6.M0(2131746657, null), on6.M0(2131746656, null)));
            arrayList.add(new j19(32, 2131232601, on6.M0(2131746665, null), on6.M0(2131746664, null)));
            arrayList.add(new j19(33, 2131231148, on6.M0(2131746672, null), on6.M0(2131746671, null)));
            arrayList.add(new j19(34, 2131231149, on6.M0(2131746667, null), on6.M0(2131746666, null)));
            arrayList.add(new j19(37, 2131231152, on6.M0(2131746670, null), on6.M0(2131746669, null)));
            arrayList.add(new j19(36, 2131231154, on6.M0(2131746663, null), on6.M0(2131746662, null)));
        } else {
            arrayList.add(new j19(12, 2131231155, on6.M0(2131746624, null), on6.M0(2131746623, null)));
            arrayList.add(new j19(35, 2131232602, on6.M0(2131746610, null), on6.M0(2131746609, null)));
            arrayList.add(new j19(14, 2131231151, on6.M0(2131746622, null), on6.M0(2131746621, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((j19) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = g31.a;
                }
            }
        }
        Collections.sort(arrayList, new ol7(s1, (byte) 3));
    }

    public static void y0(int i, ArrayList arrayList) {
        ep7 s1 = ep7.s1(i);
        String M0 = on6.M0(2131746606, null);
        hs hsVar = s1.q4;
        arrayList.add(new j19(0, 2131232320, M0, on6.a0(null, null, 2131746605, Integer.valueOf(hsVar.w3.f()), Integer.valueOf(hsVar.k1.f()), Integer.valueOf(hsVar.o1.f()), Integer.valueOf(hsVar.p1.f()), 4)));
        arrayList.add(new j19(14, 2131232168, on6.M0(2131746582, null), on6.a0(null, null, 2131746581, new Object[0])));
        arrayList.add(new j19(1, 2131232329, on6.M0(2131746572, null), on6.M0(2131746571, null)));
        arrayList.add(new j19(2, 2131232326, on6.M0(2131746620, null), on6.M0(2131746619, null)));
        arrayList.add(new j19(8, 2131232330, on6.M0(2131746570, null), on6.M0(2131746569, null)));
        arrayList.add(new j19(3, 2131232315, on6.M0(2131746600, null), on6.M0(2131746599, null)));
        arrayList.add(new j19(4, 2131232325, on6.M0(2131746590, null), on6.M0(2131746589, null)));
        arrayList.add(new j19(5, 2131232327, on6.M0(2131746584, null), on6.M0(2131746583, null)));
        arrayList.add(new j19(11, 2131232318, on6.M0(2131746615, null), on6.M0(2131746614, null)));
        arrayList.add(new j19(9, 2131231871, on6.M0(2131746633, null), on6.M0(2131746632, null)));
        arrayList.add(new j19(6, 2131232317, on6.M0(2131746595, null), on6.M0(2131746594, null)));
        arrayList.add(new j19(27, 2131231136, on6.M0(2131746597, null), on6.M0(2131746596, null)));
        arrayList.add(new j19(7, 2131232316, on6.M0(2131746630, null), on6.M0(2131746629, null)));
        arrayList.add(new j19(24, 2131232602, on6.M0(2131746579, null), on6.M0(2131746577, null)));
        arrayList.add(new j19(10, 2131232319, on6.M0(2131746628, null), on6.M0(2131746627, null)));
        arrayList.add(new j19(12, 2131232601, on6.M0(2131746612, null), on6.M0(2131746611, null)));
        arrayList.add(new j19(13, 2131232328, on6.M0(2131746574, null), on6.M0(2131746573, null)));
        arrayList.add(new j19(22, 2131232603, on6.M0(2131746567, null), on6.M0(2131746566, null)));
        arrayList.add(new j19(23, 2131232599, on6.M0(2131746593, null), on6.M0(2131746592, null)));
        arrayList.add(new j19(26, 2131231870, on6.M0(2131746608, null), on6.M0(2131746607, null)));
        arrayList.add(new j19(28, 2131231150, on6.M0(2131743772, null), on6.M0(2131746625, null)));
        arrayList.add(new j19(38, 2131231867, on6.M0(2131746617, null), on6.M0(2131746616, null)));
        arrayList.add(new j19(39, 2131232319, on6.M0(2131746576, null), on6.M0(2131746575, null)));
        arrayList.add(new j19(41, 2131231175, on6.M0(2131746586, null), on6.M0(2131746585, null)));
        arrayList.add(new j19(42, 2131232598, on6.M0(2131746635, null), on6.M0(2131746634, null)));
        arrayList.add(new j19(43, 2131232600, on6.M0(2131746588, null), on6.M0(2131746587, null)));
        SparseIntArray sparseIntArray = s1.J0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((j19) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = g31.a;
                }
            }
        }
        Collections.sort(arrayList, new ol7(s1, (byte) 4));
    }

    public final void B0(int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.B0(int, android.view.View):void");
    }

    public final void F0() {
        i19 i19Var;
        if (this.h0.getMeasuredWidth() != 0 && this.h0.getMeasuredHeight() != 0 && (i19Var = this.Y) != null && i19Var.d != null) {
            if (this.l0) {
                int f = lq2.f(0.5f, getThemedColor(j6c.vk), getThemedColor(j6c.b5));
                tf4 tf4Var = this.v0;
                tf4 tf4Var2 = this.Y.d;
                if (tf4Var != tf4Var2 || this.w0 != f) {
                    this.v0 = tf4Var2;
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
            p09 p09Var = this.q0;
            p09Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.p0;
            canvas.save();
            canvas.scale(100.0f / this.h0.getMeasuredWidth(), 100.0f / this.h0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.h0.getMeasuredWidth(), this.h0.getMeasuredHeight(), p09Var.f);
            canvas.restore();
            this.Y.d.setBackgroundBitmap(this.o0);
        }
    }

    public final void G0(boolean z) {
        if (this.i0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((k19) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (on6.a0) {
                    z = false;
                }
                if (!g31.b() && (!yj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((k19) arrayList.get(this.e)).f == null)) {
                    this.i0.b(on6.M0(2131748461, null), null, z);
                    this.O.setOnClickListener(new p20((byte) 1));
                    this.i0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.i0.b(A0(this.currentAccount, (k19) arrayList.get(this.e)), null, z);
                    this.O.setOnClickListener(new b19(this, (byte) 0));
                    this.i0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void H0() {
        int i;
        int i2;
        b15 b15Var;
        if (this.Y != null && this.actionBar != null) {
            boolean z = this.l0;
            if (z) {
                i = j6c.A6;
            } else {
                i = j6c.Ck;
            }
            int v0 = j6c.v0(null, i, false);
            if (v0 != this.x0) {
                this.x0 = v0;
                this.actionBar.J(v0, true);
                this.actionBar.J(v0, false);
            }
            int i3 = j6c.Ck;
            int o = lq2.o(j6c.v0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.t0 != o) {
                aVar.I(o, false);
            }
            this.Z.a.g();
            i19 i19Var = this.Y;
            if (i19Var != null) {
                TextView textView = i19Var.a;
                if (z) {
                    i2 = j6c.A6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(j6c.v0(null, i2, false));
                TextView textView2 = this.Y.b;
                if (z) {
                    i3 = j6c.A6;
                }
                textView2.setTextColor(j6c.v0(null, i3, false));
                tf4 tf4Var = this.Y.d;
                if (tf4Var != null && (b15Var = tf4Var.b) != null) {
                    if (z) {
                        b15Var.z = j6c.Gk;
                        b15Var.A = j6c.Hk;
                    }
                    b15Var.b();
                }
            }
            F0();
        }
    }

    public final void I0(boolean z) {
        tf4 tf4Var;
        if (z != this.d0) {
            this.d0 = z;
            i19 i19Var = this.Y;
            if (i19Var != null && (tf4Var = i19Var.d) != null) {
                tf4Var.setDialogVisible(z);
            }
            this.Z.setPaused(z);
            this.h0.invalidate();
        }
    }

    public final void J0() {
        boolean z;
        k19 k19Var;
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
        if (getUserConfig().p() && ((k19Var = this.f) == null || k19Var.a.months >= ((k19) this.d.get(this.e)).a.months || this.t0)) {
            z = false;
        } else {
            z = true;
        }
        cm.W3(frameLayout, z, 1.0f, true, false);
        if (this.N.getVisibility() == 0) {
            i6 = cm.M(64.0f);
        }
        il4 il4Var = this.T;
        il4Var.M = (this.b0 + i6) - cm.M(16.0f);
        il4Var.o1();
        this.T.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        tf4 tf4Var;
        i19 i19Var = this.Y;
        if (i19Var != null && (tf4Var = i19Var.d) != null && tf4Var.a) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.D0 = new uc0(this, (byte) 7);
        this.hasOwnBackground = true;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.U;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = j6c.v0(null, j6c.xk, false);
        int v02 = j6c.v0(null, j6c.wk, false);
        int i = j6c.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, j6c.v0(null, i, false), j6c.v0(null, j6c.uk, false), j6c.v0(null, j6c.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.V = linearGradient2;
        linearGradient2.setLocalMatrix(this.W);
        this.X.setShader(this.V);
        this.P = new n09(context, null);
        this.Q = new v19(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.k0;
        if (!z) {
            y0(i2, arrayList);
        } else {
            x0(i2, arrayList, false);
            x0(this.currentAccount, arrayList2, true);
            bh9.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                l47.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                y51.a(this.currentAccount).c(null);
                if (getMessagesController().R0.isEmpty()) {
                    getMessagesController().l3();
                }
                r61 d = r61.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        }
        Rect rect = new Rect();
        Drawable e = y40.e(context, 2131232759);
        this.M = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(j6c.b5), PorterDuff.Mode.MULTIPLY));
        this.M.getPadding(rect);
        this.b0 = cm.m;
        this.h0 = new c19(this, context);
        s3d s3dVar = new s3d(this.h0);
        c19 c19Var = this.h0;
        jn0 jn0Var = this.B0;
        jn0Var.h = s3dVar;
        jn0Var.i = c19Var;
        s3d s3dVar2 = new s3d(this.h0);
        c19 c19Var2 = this.h0;
        jn0 jn0Var2 = this.C0;
        jn0Var2.h = s3dVar2;
        jn0Var2.i = c19Var2;
        bn9 bn9Var = new bn9(context, null);
        this.a = bn9Var;
        bn9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new bn0(this, (byte) 8));
        this.a.J0(new a19(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        bn9 bn9Var2 = this.a;
        il4 il4Var = new il4((cm.M(68.0f) + this.b0) - cm.M(16.0f), this.a);
        this.T = il4Var;
        bn9Var2.setLayoutManager(il4Var);
        this.T.R = true;
        this.a.setAdapter(new b0(this));
        this.a.l(new xu7(this, (byte) 6));
        this.Y = new i19(this, context);
        wcb wcbVar = new wcb(context);
        this.Z = wcbVar;
        wcbVar.c();
        if (z) {
            wcb wcbVar2 = this.Z;
            if (this.l0) {
                vcb vcbVar = wcbVar2.a;
                vcbVar.q = true;
                vcbVar.J = false;
                vcbVar.H = true;
                vcbVar.I = true;
                vcbVar.k = cm.M(-14.0f);
                vcb vcbVar2 = this.Z.a;
                vcbVar2.x = (short) 2000;
                vcbVar2.y = (short) 3000;
                vcbVar2.r = (byte) 16;
                vcbVar2.G = false;
                vcbVar2.N = 28;
                vcbVar2.P = i;
            } else {
                vcb vcbVar3 = wcbVar2.a;
                vcbVar3.I = true;
                vcbVar3.k = cm.M(28.0f);
                vcb vcbVar4 = this.Z.a;
                vcbVar4.x = (short) 2000;
                vcbVar4.y = (short) 3000;
                vcbVar4.r = (byte) 16;
                vcbVar4.G = false;
                vcbVar4.N = 28;
            }
        }
        this.Y.d.setStarParticlesView(this.Z);
        this.h0.addView(this.Z, zdf.c(-2.0f, -1));
        this.h0.addView(this.Y, zdf.c(-2.0f, -1));
        this.a.setOnItemClickListener(new qo4(this, (byte) 22));
        this.h0.addView(this.a, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.O = new FrameLayout(context);
        d09 d09Var = new d09(getResourceProvider(), context, false);
        this.i0 = d09Var;
        d09Var.Q = true;
        d09Var.setClickable(false);
        d09Var.y.setClickable(false);
        d09Var.setStateListAnimator(null);
        G0(false);
        this.N = new FrameLayout(context);
        this.O.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        this.O.addView(this.i0, zdf.c(-1.0f, -1));
        View view = this.O;
        hn0 c = jn0Var.c(view, null, false);
        c.q(pfe.j(this.resourceProvider));
        c.s(cm.M(28.0f));
        c.r(cm.M(5.0f));
        view.setBackground(c);
        nkf.b(this.O, 0.02f, 1.5f);
        this.N.addView(this.O, zdf.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(jn0Var.c(this.N, null, false));
        rn0Var.b(cm.M(40.0f), false);
        this.z0 = new rn0(jn0Var.c(this.h0, null, false));
        this.N.setBackground(rn0Var);
        if (getUserConfig().o()) {
            this.h0.addView(this.N, zdf.e(-1, -2, 80));
        }
        this.fragmentView = this.h0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.actionBar.setBackButtonImage(2131231249);
        } else {
            this.actionBar.setBackButtonImage(2131231248);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 28));
        this.actionBar.setForceSkipTouches(true);
        this.h0.addView(this.actionBar, zdf.e(-1, -2, 48));
        H0();
        J0();
        this.Y.d.m(200L);
        if (this.t0) {
            cm.g3(new a19(this, (byte) 1), 400L);
        }
        l47.d0(this.currentAccount).q1();
        E0(this.m0);
        View view2 = this.fragmentView;
        td8 td8Var = new td8(this, (byte) 16);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(view2, td8Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.o5;
        int i4 = v18.l5;
        if (i == i3 || i == i4) {
            G0(false);
            this.Y.a();
        }
        if (i != v18.k5 && i != i4) {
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
    public final xy3 getEdgeToEdgeSupportMode() {
        return xy3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return dlf.a(new l20(this, (byte) 14), j6c.uk, j6c.vk, j6c.wk, j6c.xk, j6c.yk, j6c.zk, j6c.Ak, j6c.Bk, j6c.Ck, j6c.Ek, j6c.Fk, j6c.Dk, j6c.Ik);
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
        if (getMessagesController().N3()) {
            return false;
        }
        v18.e().b(this, v18.o5);
        v18.e().b(this, v18.k5);
        getNotificationCenter().b(this, v18.l5);
        if (getMediaDataController().H != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().H.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                kj4.H(this.currentAccount).Z(document, getMediaDataController().H, 3, 0);
            }
        }
        if (this.k0) {
            rbc.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.e().n(this, v18.o5);
        v18.e().n(this, v18.k5);
        getNotificationCenter().n(this, v18.l5);
    }

    @Override
    public final void onPause() {
        tf4 tf4Var;
        super.onPause();
        i19 i19Var = this.Y;
        if (i19Var != null && (tf4Var = i19Var.d) != null) {
            tf4Var.setDialogVisible(true);
        }
        wcb wcbVar = this.Z;
        if (wcbVar != null) {
            wcbVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        tf4 tf4Var;
        super.onResume();
        i19 i19Var = this.Y;
        if (i19Var != null && (tf4Var = i19Var.d) != null) {
            tf4Var.setPaused(false);
            this.Y.d.setDialogVisible(false);
        }
        this.Z.setPaused(false);
        setBulletinDelegate(new iz(this, (byte) 17));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(j6c.b5);
        Drawable drawable = this.M;
        if (drawable != null && (drawable != this.G0 || themedColor != this.H0)) {
            this.G0 = drawable;
            this.H0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            wcb wcbVar = this.Z;
            if (wcbVar != null && wcbVar.a != null && this.h0 != null) {
                H0();
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
        jw3 jw3Var;
        if (Build.VERSION.SDK_INT >= 31 && (jw3Var = this.A0) != null) {
            this.F0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.s0.d) - cm.M(132.0f), this.fragmentView.getMeasuredWidth(), cm.M(48.0f) + this.fragmentView.getMeasuredHeight());
            jw3Var.g(1, this.E0);
            jw3Var.e(this.D0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
