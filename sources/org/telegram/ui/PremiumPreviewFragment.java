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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements uv7 {
    public final iu3 A0;
    public final kn0 B0;
    public final kn0 C0;
    public cd0 D0;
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
    public mt8 P;
    public ru8 Q;
    public int R;
    public int S;
    public mi4 T;
    public final Paint U;
    public LinearGradient V;
    public final Matrix W;
    public final Paint X;
    public fu8 Y;
    public j3b Z;
    public kf9 a;
    public boolean a0;
    public final ArrayList b;
    public int b0;
    public final ArrayList c;
    public int c0;
    public final ArrayList d;
    public boolean d0;
    public int e;
    public boolean e0;
    public hu8 f;
    public float f0;
    public int g0;
    public int h;
    public zt8 h0;
    public ct8 i0;
    public float j0;
    public final boolean k0;
    public final boolean l0;
    public final String m0;
    public boolean n;
    public boolean n0;
    public final Bitmap o0;
    public final Canvas p0;
    public final ot8 q0;
    public int r;
    public final ot8 r0;
    public int s;
    public dx5 s0;
    int showAdsRow;
    public boolean t0;
    public float u0;
    public yc4 v0;
    public int w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public bu8 y0;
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
        this.q0 = new ot8(aje.yk, aje.zk, aje.Ak, aje.Bk, null);
        this.s0 = dx5.e;
        ot8 ot8Var = new ot8(aje.uk, aje.vk, -1, -1, null);
        this.r0 = ot8Var;
        ot8Var.m = true;
        ot8Var.o = 0.0f;
        ot8Var.p = 0.0f;
        ot8Var.q = 1.0f;
        ot8Var.b = 0.0f;
        ot8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.E0 = arrayList;
        RectF rectF = new RectF();
        this.F0 = rectF;
        arrayList.add(rectF);
        this.k0 = i;
        if (!aje.I.o() && i == 1) {
            z = true;
        }
        this.l0 = z;
        this.m0 = str;
        jf4 jf4Var = new jf4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            iu3 iu3Var = new iu3(true);
            this.A0 = iu3Var;
            d75 d75Var = new d75(null);
            d75Var.d = iu3Var;
            d75Var.e = -3;
            d75Var.f = jf4Var;
            this.B0 = new kn0(d75Var, d75Var, d75Var);
        } else {
            this.A0 = null;
            this.B0 = new kn0(jf4Var, jf4Var, jf4Var);
        }
        this.C0 = new kn0(jf4Var, jf4Var, jf4Var);
    }

    public static java.lang.String A0(int r14, defpackage.hu8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.A0(int, hu8):java.lang.String");
    }

    public static void C0() {
        fvd fvdVar = new fvd();
        ?? tLObject = new TLObject();
        tLObject.time = ConnectionsManager.getInstance(b6f.w0).getCurrentTime();
        tLObject.type = "premium.promo_screen_accept";
        tLObject.data = new TLObject();
        fvdVar.events.add(tLObject);
        ConnectionsManager.getInstance(b6f.w0).sendRequest(fvdVar, new ag1((byte) 2));
    }

    public static void D0(int i, int i2) {
        fvd fvdVar = new fvd();
        ?? tLObject = new TLObject();
        tLObject.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tLObject.type = "premium.promo_screen_tap";
        dac dacVar = new dac();
        tLObject.data = dacVar;
        ?? tLObject2 = new TLObject();
        String x0 = x0(i2);
        if (x0 != null) {
            ?? tLObject3 = new TLObject();
            tLObject3.value = x0;
            tLObject2.value = tLObject3;
        } else {
            tLObject2.value = new TLObject();
        }
        tLObject2.key = "item";
        dacVar.value.add(tLObject2);
        fvdVar.events.add(tLObject);
        ConnectionsManager.getInstance(i).sendRequest(fvdVar, new ag1((byte) 2));
    }

    public static void E0(String str) {
        ?? r5;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
        fvd fvdVar = new fvd();
        ?? tLObject = new TLObject();
        tLObject.time = connectionsManager.getCurrentTime();
        tLObject.type = "premium.promo_screen_show";
        dac dacVar = new dac();
        tLObject.data = dacVar;
        ?? tLObject2 = new TLObject();
        if (str != null) {
            ?? tLObject3 = new TLObject();
            tLObject3.value = str;
            r5 = tLObject3;
        } else {
            r5 = new TLObject();
        }
        tLObject2.key = "source";
        tLObject2.value = r5;
        dacVar.value.add(tLObject2);
        fvdVar.events.add(tLObject);
        connectionsManager.sendRequest(fvdVar, new ag1((byte) 2));
    }

    public static void w0(org.telegram.ui.ActionBar.e eVar, hu8 hu8Var, String str, thg thgVar) {
        int currentAccount;
        Activity activity;
        dkc dkcVar;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = y21.a;
        if (eVar == null) {
            currentAccount = b6f.w0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (gj7.w1(i).B2()) {
            jog.b(i);
            return;
        }
        if (hu8Var == null && (tL_help_premiumPromo = sy6.e0(i).H) != null) {
            ArrayList<dkc> arrayList = tL_help_premiumPromo.period_options;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                dkc dkcVar2 = arrayList.get(i2);
                i2++;
                dkc dkcVar3 = dkcVar2;
                int i3 = dkcVar3.months;
                if (i3 == 1) {
                    hu8Var = new hu8(dkcVar3);
                } else if (i3 == 12) {
                    hu8Var = new hu8(dkcVar3);
                    break;
                }
            }
        }
        hu8 hu8Var2 = hu8Var;
        C0();
        if (y21.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.N1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (hu8Var2 != null && (dkcVar = hu8Var2.a) != null && (str2 = dkcVar.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.a1 = true;
                    }
                    e21.u(launchActivity, hu8Var2.a.bot_url);
                    return;
                }
                gj7 w1 = gj7.w1(i);
                if (!TextUtils.isEmpty((String) w1.r4.U0.g)) {
                    launchActivity.a1 = true;
                    launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + ((String) w1.r4.U0.g) + "?start=" + str)), null);
                    return;
                } else if (!TextUtils.isEmpty((String) w1.r4.W0.g)) {
                    launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + ((String) w1.r4.W0.g))), null);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        ix8 ix8Var = ck0.l;
        if (ix8Var != null && !ix8Var.h.isEmpty()) {
            if (hu8Var2.f == null) {
                hu8Var2.f = ck0.l;
            }
            hu8Var2.a();
            if (hu8Var2.g == null) {
                return;
            }
            ck0.h().p("subs", new no(eVar, i, thgVar, hu8Var2, (byte) 8));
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
        gj7 w1 = gj7.w1(i);
        SparseIntArray sparseIntArray = w1.K0;
        if (!z) {
            arrayList.add(new gu8(29, 2131231135, ki6.M0(2131746619, null), ki6.M0(2131746618, null)));
            arrayList.add(new gu8(30, 2131231154, ki6.M0(2131746617, null), ki6.M0(2131746616, null)));
            arrayList.add(new gu8(31, 2131231139, ki6.M0(2131746615, null), ki6.M0(2131746614, null)));
            arrayList.add(new gu8(32, 2131232602, ki6.M0(2131746623, null), ki6.M0(2131746622, null)));
            arrayList.add(new gu8(33, 2131231149, ki6.M0(2131746630, null), ki6.M0(2131746629, null)));
            arrayList.add(new gu8(34, 2131231150, ki6.M0(2131746625, null), ki6.M0(2131746624, null)));
            arrayList.add(new gu8(37, 2131231153, ki6.M0(2131746628, null), ki6.M0(2131746627, null)));
            arrayList.add(new gu8(36, 2131231155, ki6.M0(2131746621, null), ki6.M0(2131746620, null)));
        } else {
            arrayList.add(new gu8(12, 2131231156, ki6.M0(2131746582, null), ki6.M0(2131746581, null)));
            arrayList.add(new gu8(35, 2131232603, ki6.M0(2131746568, null), ki6.M0(2131746567, null)));
            arrayList.add(new gu8(14, 2131231152, ki6.M0(2131746580, null), ki6.M0(2131746579, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((gu8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = y21.a;
                }
            }
        }
        Collections.sort(arrayList, new ye7(w1, (byte) 3));
    }

    public static void z0(int i, ArrayList arrayList) {
        gj7 w1 = gj7.w1(i);
        String M0 = ki6.M0(2131746564, null);
        ss ssVar = w1.r4;
        arrayList.add(new gu8(0, 2131232321, M0, ki6.a0(null, null, 2131746563, Integer.valueOf(ssVar.C3.f()), Integer.valueOf(ssVar.q1.f()), Integer.valueOf(ssVar.u1.f()), Integer.valueOf(ssVar.v1.f()), 4)));
        arrayList.add(new gu8(14, 2131232169, ki6.M0(2131746540, null), ki6.a0(null, null, 2131746539, new Object[0])));
        arrayList.add(new gu8(1, 2131232330, ki6.M0(2131746530, null), ki6.M0(2131746529, null)));
        arrayList.add(new gu8(2, 2131232327, ki6.M0(2131746578, null), ki6.M0(2131746577, null)));
        arrayList.add(new gu8(8, 2131232331, ki6.M0(2131746528, null), ki6.M0(2131746527, null)));
        arrayList.add(new gu8(3, 2131232316, ki6.M0(2131746558, null), ki6.M0(2131746557, null)));
        arrayList.add(new gu8(4, 2131232326, ki6.M0(2131746548, null), ki6.M0(2131746547, null)));
        arrayList.add(new gu8(5, 2131232328, ki6.M0(2131746542, null), ki6.M0(2131746541, null)));
        arrayList.add(new gu8(11, 2131232319, ki6.M0(2131746573, null), ki6.M0(2131746572, null)));
        arrayList.add(new gu8(9, 2131231872, ki6.M0(2131746591, null), ki6.M0(2131746590, null)));
        arrayList.add(new gu8(6, 2131232318, ki6.M0(2131746553, null), ki6.M0(2131746552, null)));
        arrayList.add(new gu8(27, 2131231137, ki6.M0(2131746555, null), ki6.M0(2131746554, null)));
        arrayList.add(new gu8(7, 2131232317, ki6.M0(2131746588, null), ki6.M0(2131746587, null)));
        arrayList.add(new gu8(24, 2131232603, ki6.M0(2131746537, null), ki6.M0(2131746535, null)));
        arrayList.add(new gu8(10, 2131232320, ki6.M0(2131746586, null), ki6.M0(2131746585, null)));
        arrayList.add(new gu8(12, 2131232602, ki6.M0(2131746570, null), ki6.M0(2131746569, null)));
        arrayList.add(new gu8(13, 2131232329, ki6.M0(2131746532, null), ki6.M0(2131746531, null)));
        arrayList.add(new gu8(22, 2131232604, ki6.M0(2131746525, null), ki6.M0(2131746524, null)));
        arrayList.add(new gu8(23, 2131232600, ki6.M0(2131746551, null), ki6.M0(2131746550, null)));
        arrayList.add(new gu8(26, 2131231871, ki6.M0(2131746566, null), ki6.M0(2131746565, null)));
        arrayList.add(new gu8(28, 2131231151, ki6.M0(2131743701, null), ki6.M0(2131746583, null)));
        arrayList.add(new gu8(38, 2131231868, ki6.M0(2131746575, null), ki6.M0(2131746574, null)));
        arrayList.add(new gu8(39, 2131232320, ki6.M0(2131746534, null), ki6.M0(2131746533, null)));
        arrayList.add(new gu8(41, 2131231176, ki6.M0(2131746544, null), ki6.M0(2131746543, null)));
        arrayList.add(new gu8(42, 2131232599, ki6.M0(2131746593, null), ki6.M0(2131746592, null)));
        arrayList.add(new gu8(43, 2131232601, ki6.M0(2131746546, null), ki6.M0(2131746545, null)));
        SparseIntArray sparseIntArray = w1.J0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((gu8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = y21.a;
                }
            }
        }
        Collections.sort(arrayList, new ye7(w1, (byte) 4));
    }

    public final void B0(int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.B0(int, android.view.View):void");
    }

    public final void F0() {
        fu8 fu8Var;
        if (this.h0.getMeasuredWidth() != 0 && this.h0.getMeasuredHeight() != 0 && (fu8Var = this.Y) != null && fu8Var.d != null) {
            if (this.l0) {
                int f = ro2.f(0.5f, getThemedColor(aje.vk), getThemedColor(aje.b5));
                yc4 yc4Var = this.v0;
                yc4 yc4Var2 = this.Y.d;
                if (yc4Var != yc4Var2 || this.w0 != f) {
                    this.v0 = yc4Var2;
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
            ot8 ot8Var = this.q0;
            ot8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.p0;
            canvas.save();
            canvas.scale(100.0f / this.h0.getMeasuredWidth(), 100.0f / this.h0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.h0.getMeasuredWidth(), this.h0.getMeasuredHeight(), ot8Var.f);
            canvas.restore();
            this.Y.d.setBackgroundBitmap(this.o0);
        }
    }

    public final void G0(boolean z) {
        if (this.i0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((hu8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (ki6.a0) {
                    z = false;
                }
                if (!y21.b() && (!ck0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((hu8) arrayList.get(this.e)).f == null)) {
                    this.i0.b(ki6.M0(2131748418, null), null, z);
                    this.O.setOnClickListener(new z20((byte) 1));
                    this.i0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.i0.b(A0(this.currentAccount, (hu8) arrayList.get(this.e)), null, z);
                    this.O.setOnClickListener(new fr8(this, (byte) 2));
                    this.i0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void H0() {
        int i;
        int i2;
        ay4 ay4Var;
        if (this.Y != null && this.actionBar != null) {
            boolean z = this.l0;
            if (z) {
                i = aje.A6;
            } else {
                i = aje.Ck;
            }
            int v0 = aje.v0(null, i, false);
            if (v0 != this.x0) {
                this.x0 = v0;
                this.actionBar.M(v0, true);
                this.actionBar.M(v0, false);
            }
            int i3 = aje.Ck;
            int p = ro2.p(aje.v0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.t0 != p) {
                aVar.L(p, false);
            }
            this.Z.a.g();
            fu8 fu8Var = this.Y;
            if (fu8Var != null) {
                TextView textView = fu8Var.a;
                if (z) {
                    i2 = aje.A6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(aje.v0(null, i2, false));
                TextView textView2 = this.Y.b;
                if (z) {
                    i3 = aje.A6;
                }
                textView2.setTextColor(aje.v0(null, i3, false));
                yc4 yc4Var = this.Y.d;
                if (yc4Var != null && (ay4Var = yc4Var.b) != null) {
                    if (z) {
                        ay4Var.z = aje.Gk;
                        ay4Var.A = aje.Hk;
                    }
                    ay4Var.b();
                }
            }
            F0();
        }
    }

    public final void I0(boolean z) {
        yc4 yc4Var;
        if (z != this.d0) {
            this.d0 = z;
            fu8 fu8Var = this.Y;
            if (fu8Var != null && (yc4Var = fu8Var.d) != null) {
                yc4Var.setDialogVisible(z);
            }
            this.Z.setPaused(z);
            this.h0.invalidate();
        }
    }

    public final void J0() {
        boolean z;
        hu8 hu8Var;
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
        if (getUserConfig().p() && ((hu8Var = this.f) == null || hu8Var.a.months >= ((hu8) this.d.get(this.e)).a.months || this.t0)) {
            z = false;
        } else {
            z = true;
        }
        nm.Y3(frameLayout, z, 1.0f, true, false);
        if (this.N.getVisibility() == 0) {
            i6 = nm.M(64.0f);
        }
        mi4 mi4Var = this.T;
        mi4Var.M = (this.b0 + i6) - nm.M(16.0f);
        mi4Var.o1();
        this.T.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        yc4 yc4Var;
        fu8 fu8Var = this.Y;
        if (fu8Var != null && (yc4Var = fu8Var.d) != null && yc4Var.a) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.D0 = new cd0(this, (byte) 7);
        this.hasOwnBackground = true;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.U;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = aje.v0(null, aje.xk, false);
        int v02 = aje.v0(null, aje.wk, false);
        int i = aje.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, aje.v0(null, i, false), aje.v0(null, aje.uk, false), aje.v0(null, aje.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.V = linearGradient2;
        linearGradient2.setLocalMatrix(this.W);
        this.X.setShader(this.V);
        this.P = new mt8(context, null);
        this.Q = new ru8(context);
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
            q99.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                ?? tLObject = new TLObject();
                tLObject.short_name = "RestrictedEmoji";
                sy6.e0(this.currentAccount).o0(tLObject, false);
                p51.a(this.currentAccount).c(null);
                if (getMessagesController().R0.isEmpty()) {
                    getMessagesController().q3();
                }
                i61 d = i61.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        }
        Rect rect = new Rect();
        Drawable e = h50.e(context, 2131232760);
        this.M = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(aje.b5), PorterDuff.Mode.MULTIPLY));
        this.M.getPadding(rect);
        this.b0 = nm.m;
        this.h0 = new zt8(this, context);
        wff wffVar = new wff(this.h0);
        zt8 zt8Var = this.h0;
        kn0 kn0Var = this.B0;
        kn0Var.h = wffVar;
        kn0Var.i = zt8Var;
        wff wffVar2 = new wff(this.h0);
        zt8 zt8Var2 = this.h0;
        kn0 kn0Var2 = this.C0;
        kn0Var2.h = wffVar2;
        kn0Var2.i = zt8Var2;
        kf9 kf9Var = new kf9(context, null);
        this.a = kf9Var;
        kf9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new cn0(this, (byte) 8));
        this.a.J0(new yt8(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        kf9 kf9Var2 = this.a;
        mi4 mi4Var = new mi4((nm.M(68.0f) + this.b0) - nm.M(16.0f), this.a);
        this.T = mi4Var;
        kf9Var2.setLayoutManager(mi4Var);
        this.T.R = true;
        this.a.setAdapter(new y(this));
        this.a.l(new rc7(this, (byte) 8));
        this.Y = new fu8(this, context);
        j3b j3bVar = new j3b(context);
        this.Z = j3bVar;
        j3bVar.c();
        if (z) {
            j3b j3bVar2 = this.Z;
            if (this.l0) {
                i3b i3bVar = j3bVar2.a;
                i3bVar.q = true;
                i3bVar.J = false;
                i3bVar.H = true;
                i3bVar.I = true;
                i3bVar.k = nm.M(-14.0f);
                i3b i3bVar2 = this.Z.a;
                i3bVar2.x = (short) 2000;
                i3bVar2.y = (short) 3000;
                i3bVar2.r = (byte) 16;
                i3bVar2.G = false;
                i3bVar2.N = 28;
                i3bVar2.P = i;
            } else {
                i3b i3bVar3 = j3bVar2.a;
                i3bVar3.I = true;
                i3bVar3.k = nm.M(28.0f);
                i3b i3bVar4 = this.Z.a;
                i3bVar4.x = (short) 2000;
                i3bVar4.y = (short) 3000;
                i3bVar4.r = (byte) 16;
                i3bVar4.G = false;
                i3bVar4.N = 28;
            }
        }
        this.Y.d.setStarParticlesView(this.Z);
        this.h0.addView(this.Z, nqh.c(-2.0f, -1));
        this.h0.addView(this.Y, nqh.c(-2.0f, -1));
        this.a.setOnItemClickListener(new dl4(this, (byte) 23));
        this.h0.addView(this.a, nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.O = new FrameLayout(context);
        ct8 ct8Var = new ct8(getResourceProvider(), context, false);
        this.i0 = ct8Var;
        ct8Var.Q = true;
        ct8Var.setClickable(false);
        ct8Var.y.setClickable(false);
        ct8Var.setStateListAnimator(null);
        G0(false);
        this.N = new FrameLayout(context);
        this.O.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.O.addView(this.i0, nqh.c(-1.0f, -1));
        View view = this.O;
        in0 c = kn0Var.c(view, null, false);
        c.q(ksg.j(this.resourceProvider));
        c.s(nm.M(28.0f));
        c.r(nm.M(5.0f));
        view.setBackground(c);
        cxh.b(this.O, 0.02f, 1.5f);
        this.N.addView(this.O, nqh.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(kn0Var.c(this.N, null, false));
        rn0Var.b(nm.M(40.0f), false);
        this.z0 = new rn0(kn0Var.c(this.h0, null, false));
        this.N.setBackground(rn0Var);
        if (getUserConfig().o()) {
            this.h0.addView(this.N, nqh.e(-1, -2, 80));
        }
        this.fragmentView = this.h0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.actionBar.setBackButtonImage(2131231250);
        } else {
            this.actionBar.setBackButtonImage(2131231249);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 29));
        this.actionBar.setForceSkipTouches(true);
        this.h0.addView(this.actionBar, nqh.e(-1, -2, 48));
        H0();
        J0();
        this.Y.d.m(200L);
        if (this.t0) {
            nm.i3(new yt8(this, (byte) 1), 400L);
        }
        sy6.e0(this.currentAccount).r1();
        E0(this.m0);
        View view2 = this.fragmentView;
        e58 e58Var = new e58(this, (byte) 18);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(view2, e58Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.s5;
        int i4 = yv7.p5;
        if (i == i3 || i == i4) {
            G0(false);
            this.Y.a();
        }
        if (i != yv7.o5 && i != i4) {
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
    public final yw3 getEdgeToEdgeSupportMode() {
        return yw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return sxh.a(new v20(this, (byte) 14), aje.uk, aje.vk, aje.wk, aje.xk, aje.yk, aje.zk, aje.Ak, aje.Bk, aje.Ck, aje.Ek, aje.Fk, aje.Dk, aje.Ik);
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
        if (getMessagesController().T3()) {
            return false;
        }
        yv7.e().b(this, yv7.s5);
        yv7.e().b(this, yv7.o5);
        getNotificationCenter().b(this, yv7.p5);
        if (getMediaDataController().H != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().H.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                og4.I(this.currentAccount).a0(document, getMediaDataController().H, 3, 0);
            }
        }
        if (this.k0) {
            coe.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.e().n(this, yv7.s5);
        yv7.e().n(this, yv7.o5);
        getNotificationCenter().n(this, yv7.p5);
    }

    @Override
    public final void onPause() {
        yc4 yc4Var;
        super.onPause();
        fu8 fu8Var = this.Y;
        if (fu8Var != null && (yc4Var = fu8Var.d) != null) {
            yc4Var.setDialogVisible(true);
        }
        j3b j3bVar = this.Z;
        if (j3bVar != null) {
            j3bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        yc4 yc4Var;
        super.onResume();
        fu8 fu8Var = this.Y;
        if (fu8Var != null && (yc4Var = fu8Var.d) != null) {
            yc4Var.setPaused(false);
            this.Y.d.setDialogVisible(false);
        }
        this.Z.setPaused(false);
        setBulletinDelegate(new tz(this, (byte) 18));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(aje.b5);
        Drawable drawable = this.M;
        if (drawable != null && (drawable != this.G0 || themedColor != this.H0)) {
            this.G0 = drawable;
            this.H0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            j3b j3bVar = this.Z;
            if (j3bVar != null && j3bVar.a != null && this.h0 != null) {
                H0();
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
        iu3 iu3Var;
        if (Build.VERSION.SDK_INT >= 31 && (iu3Var = this.A0) != null) {
            this.F0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.s0.d) - nm.M(132.0f), this.fragmentView.getMeasuredWidth(), nm.M(48.0f) + this.fragmentView.getMeasuredHeight());
            iu3Var.g(1, this.E0);
            iu3Var.e(this.D0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
