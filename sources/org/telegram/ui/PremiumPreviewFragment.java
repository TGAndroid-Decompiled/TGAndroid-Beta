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
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements r28 {
    public final ox3 A0;
    public final jo0 B0;
    public final jo0 C0;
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
    public b19 P;
    public i29 Q;
    public int R;
    public int S;
    public km4 T;
    public final Paint U;
    public LinearGradient V;
    public final Matrix W;
    public final Paint X;
    public v19 Y;
    public udb Z;
    public un9 a;
    public boolean a0;
    public final ArrayList b;
    public int b0;
    public final ArrayList c;
    public int c0;
    public final ArrayList d;
    public boolean d0;
    public int e;
    public boolean e0;
    public x19 f;
    public float f0;
    public int g0;
    public int h;
    public p19 h0;
    public r09 i0;
    public float j0;
    public final boolean k0;
    public final boolean l0;
    public final String m0;
    public boolean n;
    public boolean n0;
    public final Bitmap o0;
    public final Canvas p0;
    public final d19 q0;
    public int r;
    public final d19 r0;
    public int s;
    public x26 s0;
    int showAdsRow;
    public boolean t0;
    public float u0;
    public vg4 v0;
    public int w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public r19 y0;
    public qo0 z0;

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
        this.q0 = new d19(d7c.yk, d7c.zk, d7c.Ak, d7c.Bk, null);
        this.s0 = x26.e;
        d19 d19Var = new d19(d7c.uk, d7c.vk, -1, -1, null);
        this.r0 = d19Var;
        d19Var.m = true;
        d19Var.o = 0.0f;
        d19Var.p = 0.0f;
        d19Var.q = 1.0f;
        d19Var.b = 0.0f;
        d19Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.E0 = arrayList;
        RectF rectF = new RectF();
        this.F0 = rectF;
        arrayList.add(rectF);
        this.k0 = i;
        if (!d7c.I.o() && i == 1) {
            z = true;
        }
        this.l0 = z;
        this.m0 = str;
        yi4 yi4Var = new yi4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            ox3 ox3Var = new ox3(true);
            this.A0 = ox3Var;
            jb5 jb5Var = new jb5(null);
            jb5Var.d = ox3Var;
            jb5Var.e = -3;
            jb5Var.f = yi4Var;
            this.B0 = new jo0(jb5Var, jb5Var, jb5Var);
        } else {
            this.A0 = null;
            this.B0 = new jo0(yi4Var, yi4Var, yi4Var);
        }
        this.C0 = new jo0(yi4Var, yi4Var, yi4Var);
    }

    public static java.lang.String A0(int r14, defpackage.x19 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.A0(int, x19):java.lang.String");
    }

    public static void C0() {
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(yuc.w0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(yuc.w0).sendRequest(tLMethod_help_saveAppLog, new jj2((byte) 0));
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
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_help_saveAppLog, new jj2((byte) 0));
    }

    public static void E0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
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
        connectionsManager.sendRequest(tLMethod_help_saveAppLog, new jj2((byte) 0));
    }

    public static void w0(org.telegram.ui.ActionBar.e eVar, x19 x19Var, String str, v6e v6eVar) {
        int currentAccount;
        Activity activity;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = e41.a;
        if (eVar == null) {
            currentAccount = yuc.w0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (cq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        if (x19Var == null && (tL_help_premiumPromo = i57.e0(i).H) != null) {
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
                    x19Var = new x19(tL_premiumSubscriptionOption3);
                } else if (i3 == 12) {
                    x19Var = new x19(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        x19 x19Var2 = x19Var;
        C0();
        if (e41.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.N1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (x19Var2 != null && (tL_premiumSubscriptionOption = x19Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.a1 = true;
                    }
                    k31.u(launchActivity, x19Var2.a.bot_url);
                    return;
                }
                cq7 w1 = cq7.w1(i);
                if (!TextUtils.isEmpty(w1.r4.T0.f)) {
                    launchActivity.a1 = true;
                    launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + w1.r4.T0.f + "?start=" + str)), null);
                    return;
                } else if (!TextUtils.isEmpty(w1.r4.V0.f)) {
                    launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + w1.r4.V0.f)), null);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        c59 c59Var = yk0.l;
        if (c59Var != null && !c59Var.h.isEmpty()) {
            if (x19Var2.f == null) {
                x19Var2.f = yk0.l;
            }
            x19Var2.a();
            if (x19Var2.g == null) {
                return;
            }
            yk0.h().p("subs", new cp(eVar, i, v6eVar, x19Var2, (byte) 8));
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
        cq7 w1 = cq7.w1(i);
        SparseIntArray sparseIntArray = w1.K0;
        if (!z) {
            arrayList.add(new w19(29, 2131231135, uo6.M0(2131746619, null), uo6.M0(2131746618, null)));
            arrayList.add(new w19(30, 2131231154, uo6.M0(2131746617, null), uo6.M0(2131746616, null)));
            arrayList.add(new w19(31, 2131231139, uo6.M0(2131746615, null), uo6.M0(2131746614, null)));
            arrayList.add(new w19(32, 2131232602, uo6.M0(2131746623, null), uo6.M0(2131746622, null)));
            arrayList.add(new w19(33, 2131231149, uo6.M0(2131746630, null), uo6.M0(2131746629, null)));
            arrayList.add(new w19(34, 2131231150, uo6.M0(2131746625, null), uo6.M0(2131746624, null)));
            arrayList.add(new w19(37, 2131231153, uo6.M0(2131746628, null), uo6.M0(2131746627, null)));
            arrayList.add(new w19(36, 2131231155, uo6.M0(2131746621, null), uo6.M0(2131746620, null)));
        } else {
            arrayList.add(new w19(12, 2131231156, uo6.M0(2131746582, null), uo6.M0(2131746581, null)));
            arrayList.add(new w19(35, 2131232603, uo6.M0(2131746568, null), uo6.M0(2131746567, null)));
            arrayList.add(new w19(14, 2131231152, uo6.M0(2131746580, null), uo6.M0(2131746579, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((w19) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = e41.a;
                }
            }
        }
        Collections.sort(arrayList, new pm7(w1, (byte) 3));
    }

    public static void z0(int i, ArrayList arrayList) {
        cq7 w1 = cq7.w1(i);
        String M0 = uo6.M0(2131746564, null);
        ht htVar = w1.r4;
        arrayList.add(new w19(0, 2131232321, M0, uo6.a0(null, null, 2131746563, Integer.valueOf(htVar.B3.f()), Integer.valueOf(htVar.p1.f()), Integer.valueOf(htVar.t1.f()), Integer.valueOf(htVar.u1.f()), 4)));
        arrayList.add(new w19(14, 2131232169, uo6.M0(2131746540, null), uo6.a0(null, null, 2131746539, new Object[0])));
        arrayList.add(new w19(1, 2131232330, uo6.M0(2131746530, null), uo6.M0(2131746529, null)));
        arrayList.add(new w19(2, 2131232327, uo6.M0(2131746578, null), uo6.M0(2131746577, null)));
        arrayList.add(new w19(8, 2131232331, uo6.M0(2131746528, null), uo6.M0(2131746527, null)));
        arrayList.add(new w19(3, 2131232316, uo6.M0(2131746558, null), uo6.M0(2131746557, null)));
        arrayList.add(new w19(4, 2131232326, uo6.M0(2131746548, null), uo6.M0(2131746547, null)));
        arrayList.add(new w19(5, 2131232328, uo6.M0(2131746542, null), uo6.M0(2131746541, null)));
        arrayList.add(new w19(11, 2131232319, uo6.M0(2131746573, null), uo6.M0(2131746572, null)));
        arrayList.add(new w19(9, 2131231872, uo6.M0(2131746591, null), uo6.M0(2131746590, null)));
        arrayList.add(new w19(6, 2131232318, uo6.M0(2131746553, null), uo6.M0(2131746552, null)));
        arrayList.add(new w19(27, 2131231137, uo6.M0(2131746555, null), uo6.M0(2131746554, null)));
        arrayList.add(new w19(7, 2131232317, uo6.M0(2131746588, null), uo6.M0(2131746587, null)));
        arrayList.add(new w19(24, 2131232603, uo6.M0(2131746537, null), uo6.M0(2131746535, null)));
        arrayList.add(new w19(10, 2131232320, uo6.M0(2131746586, null), uo6.M0(2131746585, null)));
        arrayList.add(new w19(12, 2131232602, uo6.M0(2131746570, null), uo6.M0(2131746569, null)));
        arrayList.add(new w19(13, 2131232329, uo6.M0(2131746532, null), uo6.M0(2131746531, null)));
        arrayList.add(new w19(22, 2131232604, uo6.M0(2131746525, null), uo6.M0(2131746524, null)));
        arrayList.add(new w19(23, 2131232600, uo6.M0(2131746551, null), uo6.M0(2131746550, null)));
        arrayList.add(new w19(26, 2131231871, uo6.M0(2131746566, null), uo6.M0(2131746565, null)));
        arrayList.add(new w19(28, 2131231151, uo6.M0(2131743701, null), uo6.M0(2131746583, null)));
        arrayList.add(new w19(38, 2131231868, uo6.M0(2131746575, null), uo6.M0(2131746574, null)));
        arrayList.add(new w19(39, 2131232320, uo6.M0(2131746534, null), uo6.M0(2131746533, null)));
        arrayList.add(new w19(41, 2131231176, uo6.M0(2131746544, null), uo6.M0(2131746543, null)));
        arrayList.add(new w19(42, 2131232599, uo6.M0(2131746593, null), uo6.M0(2131746592, null)));
        arrayList.add(new w19(43, 2131232601, uo6.M0(2131746546, null), uo6.M0(2131746545, null)));
        SparseIntArray sparseIntArray = w1.J0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((w19) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = e41.a;
                }
            }
        }
        Collections.sort(arrayList, new pm7(w1, (byte) 4));
    }

    public final void B0(int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.B0(int, android.view.View):void");
    }

    public final void F0() {
        v19 v19Var;
        if (this.h0.getMeasuredWidth() != 0 && this.h0.getMeasuredHeight() != 0 && (v19Var = this.Y) != null && v19Var.d != null) {
            if (this.l0) {
                int f = mr2.f(0.5f, getThemedColor(d7c.vk), getThemedColor(d7c.b5));
                vg4 vg4Var = this.v0;
                vg4 vg4Var2 = this.Y.d;
                if (vg4Var != vg4Var2 || this.w0 != f) {
                    this.v0 = vg4Var2;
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
            d19 d19Var = this.q0;
            d19Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.p0;
            canvas.save();
            canvas.scale(100.0f / this.h0.getMeasuredWidth(), 100.0f / this.h0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.h0.getMeasuredWidth(), this.h0.getMeasuredHeight(), d19Var.f);
            canvas.restore();
            this.Y.d.setBackgroundBitmap(this.o0);
        }
    }

    public final void G0(boolean z) {
        if (this.i0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((x19) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (uo6.a0) {
                    z = false;
                }
                if (!e41.b() && (!yk0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((x19) arrayList.get(this.e)).f == null)) {
                    this.i0.b(uo6.M0(2131748418, null), null, z);
                    this.O.setOnClickListener(new q30((byte) 1));
                    this.i0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.i0.b(A0(this.currentAccount, (x19) arrayList.get(this.e)), null, z);
                    this.O.setOnClickListener(new uy8(this, (byte) 2));
                    this.i0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void H0() {
        int i;
        int i2;
        e25 e25Var;
        if (this.Y != null && this.actionBar != null) {
            boolean z = this.l0;
            if (z) {
                i = d7c.A6;
            } else {
                i = d7c.Ck;
            }
            int v0 = d7c.v0(null, i, false);
            if (v0 != this.x0) {
                this.x0 = v0;
                this.actionBar.M(v0, true);
                this.actionBar.M(v0, false);
            }
            int i3 = d7c.Ck;
            int p = mr2.p(d7c.v0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.t0 != p) {
                aVar.L(p, false);
            }
            this.Z.a.g();
            v19 v19Var = this.Y;
            if (v19Var != null) {
                TextView textView = v19Var.a;
                if (z) {
                    i2 = d7c.A6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(d7c.v0(null, i2, false));
                TextView textView2 = this.Y.b;
                if (z) {
                    i3 = d7c.A6;
                }
                textView2.setTextColor(d7c.v0(null, i3, false));
                vg4 vg4Var = this.Y.d;
                if (vg4Var != null && (e25Var = vg4Var.b) != null) {
                    if (z) {
                        e25Var.z = d7c.Gk;
                        e25Var.A = d7c.Hk;
                    }
                    e25Var.b();
                }
            }
            F0();
        }
    }

    public final void I0(boolean z) {
        vg4 vg4Var;
        if (z != this.d0) {
            this.d0 = z;
            v19 v19Var = this.Y;
            if (v19Var != null && (vg4Var = v19Var.d) != null) {
                vg4Var.setDialogVisible(z);
            }
            this.Z.setPaused(z);
            this.h0.invalidate();
        }
    }

    public final void J0() {
        boolean z;
        x19 x19Var;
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
        if (getUserConfig().p() && ((x19Var = this.f) == null || x19Var.a.months >= ((x19) this.d.get(this.e)).a.months || this.t0)) {
            z = false;
        } else {
            z = true;
        }
        cn.X3(frameLayout, z, 1.0f, true, false);
        if (this.N.getVisibility() == 0) {
            i6 = cn.M(64.0f);
        }
        km4 km4Var = this.T;
        km4Var.M = (this.b0 + i6) - cn.M(16.0f);
        km4Var.o1();
        this.T.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        vg4 vg4Var;
        v19 v19Var = this.Y;
        if (v19Var != null && (vg4Var = v19Var.d) != null && vg4Var.a) {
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
        int v0 = d7c.v0(null, d7c.xk, false);
        int v02 = d7c.v0(null, d7c.wk, false);
        int i = d7c.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, d7c.v0(null, i, false), d7c.v0(null, d7c.uk, false), d7c.v0(null, d7c.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.V = linearGradient2;
        linearGradient2.setLocalMatrix(this.W);
        this.X.setShader(this.V);
        this.P = new b19(context, null);
        this.Q = new i29(context);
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
            vh9.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                i57.e0(this.currentAccount).o0(tL_inputStickerSetShortName, false);
                w61.a(this.currentAccount).c(null);
                if (getMessagesController().R0.isEmpty()) {
                    getMessagesController().q3();
                }
                p71 d = p71.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        }
        Rect rect = new Rect();
        Drawable e = y50.e(context, 2131232760);
        this.M = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(d7c.b5), PorterDuff.Mode.MULTIPLY));
        this.M.getPadding(rect);
        this.b0 = cn.m;
        this.h0 = new p19(this, context);
        r4d r4dVar = new r4d(this.h0);
        p19 p19Var = this.h0;
        jo0 jo0Var = this.B0;
        jo0Var.h = r4dVar;
        jo0Var.i = p19Var;
        r4d r4dVar2 = new r4d(this.h0);
        p19 p19Var2 = this.h0;
        jo0 jo0Var2 = this.C0;
        jo0Var2.h = r4dVar2;
        jo0Var2.i = p19Var2;
        un9 un9Var = new un9(context, null);
        this.a = un9Var;
        un9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new bo0(this, (byte) 8));
        this.a.J0(new o19(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        un9 un9Var2 = this.a;
        km4 km4Var = new km4((cn.M(68.0f) + this.b0) - cn.M(16.0f), this.a);
        this.T = km4Var;
        un9Var2.setLayoutManager(km4Var);
        this.T.R = true;
        this.a.setAdapter(new b0(this));
        this.a.l(new wj7(this, (byte) 7));
        this.Y = new v19(this, context);
        udb udbVar = new udb(context);
        this.Z = udbVar;
        udbVar.c();
        if (z) {
            udb udbVar2 = this.Z;
            if (this.l0) {
                tdb tdbVar = udbVar2.a;
                tdbVar.q = true;
                tdbVar.J = false;
                tdbVar.H = true;
                tdbVar.I = true;
                tdbVar.k = cn.M(-14.0f);
                tdb tdbVar2 = this.Z.a;
                tdbVar2.x = (short) 2000;
                tdbVar2.y = (short) 3000;
                tdbVar2.r = (byte) 16;
                tdbVar2.G = false;
                tdbVar2.N = 28;
                tdbVar2.P = i;
            } else {
                tdb tdbVar3 = udbVar2.a;
                tdbVar3.I = true;
                tdbVar3.k = cn.M(28.0f);
                tdb tdbVar4 = this.Z.a;
                tdbVar4.x = (short) 2000;
                tdbVar4.y = (short) 3000;
                tdbVar4.r = (byte) 16;
                tdbVar4.G = false;
                tdbVar4.N = 28;
            }
        }
        this.Y.d.setStarParticlesView(this.Z);
        this.h0.addView(this.Z, eff.c(-2.0f, -1));
        this.h0.addView(this.Y, eff.c(-2.0f, -1));
        this.a.setOnItemClickListener(new cp4(this, (byte) 23));
        this.h0.addView(this.a, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.O = new FrameLayout(context);
        r09 r09Var = new r09(getResourceProvider(), context, false);
        this.i0 = r09Var;
        r09Var.Q = true;
        r09Var.setClickable(false);
        r09Var.y.setClickable(false);
        r09Var.setStateListAnimator(null);
        G0(false);
        this.N = new FrameLayout(context);
        this.O.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.O.addView(this.i0, eff.c(-1.0f, -1));
        View view = this.O;
        ho0 c = jo0Var.c(view, null, false);
        c.q(che.j(this.resourceProvider));
        c.s(cn.M(28.0f));
        c.r(cn.M(5.0f));
        view.setBackground(c);
        slf.b(this.O, 0.02f, 1.5f);
        this.N.addView(this.O, eff.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        qo0 qo0Var = new qo0(jo0Var.c(this.N, null, false));
        qo0Var.b(cn.M(40.0f), false);
        this.z0 = new qo0(jo0Var.c(this.h0, null, false));
        this.N.setBackground(qo0Var);
        if (getUserConfig().o()) {
            this.h0.addView(this.N, eff.e(-1, -2, 80));
        }
        this.fragmentView = this.h0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.actionBar.setBackButtonImage(2131231250);
        } else {
            this.actionBar.setBackButtonImage(2131231249);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.h0.addView(this.actionBar, eff.e(-1, -2, 48));
        H0();
        J0();
        this.Y.d.m(200L);
        if (this.t0) {
            cn.h3(new o19(this, (byte) 1), 400L);
        }
        i57.e0(this.currentAccount).r1();
        E0(this.m0);
        View view2 = this.fragmentView;
        dc8 dc8Var = new dc8(this, (byte) 18);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(view2, dc8Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.s5;
        int i4 = v28.p5;
        if (i == i3 || i == i4) {
            G0(false);
            this.Y.a();
        }
        if (i != v28.o5 && i != i4) {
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
    public final d04 getEdgeToEdgeSupportMode() {
        return d04.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return jmf.a(new m30(this, (byte) 14), d7c.uk, d7c.vk, d7c.wk, d7c.xk, d7c.yk, d7c.zk, d7c.Ak, d7c.Bk, d7c.Ck, d7c.Ek, d7c.Fk, d7c.Dk, d7c.Ik);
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
        if (getMessagesController().S3()) {
            return false;
        }
        v28.e().b(this, v28.s5);
        v28.e().b(this, v28.o5);
        getNotificationCenter().b(this, v28.p5);
        if (getMediaDataController().H != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().H.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                mk4.I(this.currentAccount).a0(document, getMediaDataController().H, 3, 0);
            }
        }
        if (this.k0) {
            mcc.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.e().n(this, v28.s5);
        v28.e().n(this, v28.o5);
        getNotificationCenter().n(this, v28.p5);
    }

    @Override
    public final void onPause() {
        vg4 vg4Var;
        super.onPause();
        v19 v19Var = this.Y;
        if (v19Var != null && (vg4Var = v19Var.d) != null) {
            vg4Var.setDialogVisible(true);
        }
        udb udbVar = this.Z;
        if (udbVar != null) {
            udbVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        vg4 vg4Var;
        super.onResume();
        v19 v19Var = this.Y;
        if (v19Var != null && (vg4Var = v19Var.d) != null) {
            vg4Var.setPaused(false);
            this.Y.d.setDialogVisible(false);
        }
        this.Z.setPaused(false);
        setBulletinDelegate(new k00(this, (byte) 18));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(d7c.b5);
        Drawable drawable = this.M;
        if (drawable != null && (drawable != this.G0 || themedColor != this.H0)) {
            this.G0 = drawable;
            this.H0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            udb udbVar = this.Z;
            if (udbVar != null && udbVar.a != null && this.h0 != null) {
                H0();
            }
        } catch (Exception e) {
            rk4.g(e, true);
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

    public final void v0() {
        ox3 ox3Var;
        if (Build.VERSION.SDK_INT >= 31 && (ox3Var = this.A0) != null) {
            this.F0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.s0.d) - cn.M(132.0f), this.fragmentView.getMeasuredWidth(), cn.M(48.0f) + this.fragmentView.getMeasuredHeight());
            ox3Var.g(1, this.E0);
            ox3Var.e(this.D0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
