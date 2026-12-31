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
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements ss7 {
    public final ts3 A0;
    public final en0 B0;
    public final en0 C0;
    public xc0 D0;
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
    public hq8 P;
    public lr8 Q;
    public int R;
    public int S;
    public jg4 T;
    public final Paint U;
    public LinearGradient V;
    public final Matrix W;
    public final Paint X;
    public zq8 Y;
    public gya Z;
    public rb9 a;
    public boolean a0;
    public final ArrayList b;
    public int b0;
    public final ArrayList c;
    public int c0;
    public final ArrayList d;
    public boolean d0;
    public int e;
    public boolean e0;
    public br8 f;
    public float f0;
    public int g0;
    public int h;
    public uq8 h0;
    public xp8 i0;
    public float j0;
    public final boolean k0;
    public final boolean l0;
    public final String m0;
    public boolean n;
    public boolean n0;
    public final Bitmap o0;
    public final Canvas p0;
    public final jq8 q0;
    public int r;
    public final jq8 r0;
    public int s;
    public ut5 s0;
    int showAdsRow;
    public boolean t0;
    public float u0;
    public ya4 v0;
    public int w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public wq8 y0;
    public ln0 z0;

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
        this.q0 = new jq8(ave.yk, ave.zk, ave.Ak, ave.Bk, null);
        this.s0 = ut5.e;
        jq8 jq8Var = new jq8(ave.uk, ave.vk, -1, -1, null);
        this.r0 = jq8Var;
        jq8Var.m = true;
        jq8Var.o = 0.0f;
        jq8Var.p = 0.0f;
        jq8Var.q = 1.0f;
        jq8Var.b = 0.0f;
        jq8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.E0 = arrayList;
        RectF rectF = new RectF();
        this.F0 = rectF;
        arrayList.add(rectF);
        this.k0 = i;
        if (!ave.I.o() && i == 1) {
            z = true;
        }
        this.l0 = z;
        this.m0 = str;
        nw3 nw3Var = new nw3(this);
        if (Build.VERSION.SDK_INT >= 31) {
            ts3 ts3Var = new ts3(true);
            this.A0 = ts3Var;
            k45 k45Var = new k45(null);
            k45Var.d = ts3Var;
            k45Var.e = -3;
            k45Var.f = nw3Var;
            this.B0 = new en0(k45Var, k45Var, k45Var);
        } else {
            this.A0 = null;
            this.B0 = new en0(nw3Var, nw3Var, nw3Var);
        }
        this.C0 = new en0(nw3Var, nw3Var, nw3Var);
    }

    public static void B0() {
        b7e b7eVar = new b7e();
        ?? tLObject = new TLObject();
        tLObject.time = ConnectionsManager.getInstance(zhf.w0).getCurrentTime();
        tLObject.type = "premium.promo_screen_accept";
        tLObject.data = new TLObject();
        b7eVar.events.add(tLObject);
        ConnectionsManager.getInstance(zhf.w0).sendRequest(b7eVar, new mf1((byte) 2));
    }

    public static void C0(int i, int i2) {
        b7e b7eVar = new b7e();
        ?? tLObject = new TLObject();
        tLObject.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tLObject.type = "premium.promo_screen_tap";
        z8c z8cVar = new z8c();
        tLObject.data = z8cVar;
        ?? tLObject2 = new TLObject();
        String w0 = w0(i2);
        if (w0 != null) {
            ?? tLObject3 = new TLObject();
            tLObject3.value = w0;
            tLObject2.value = tLObject3;
        } else {
            tLObject2.value = new TLObject();
        }
        tLObject2.key = "item";
        z8cVar.value.add(tLObject2);
        b7eVar.events.add(tLObject);
        ConnectionsManager.getInstance(i).sendRequest(b7eVar, new mf1((byte) 2));
    }

    public static void D0(String str) {
        ?? r5;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
        b7e b7eVar = new b7e();
        ?? tLObject = new TLObject();
        tLObject.time = connectionsManager.getCurrentTime();
        tLObject.type = "premium.promo_screen_show";
        z8c z8cVar = new z8c();
        tLObject.data = z8cVar;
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
        z8cVar.value.add(tLObject2);
        b7eVar.events.add(tLObject);
        connectionsManager.sendRequest(b7eVar, new mf1((byte) 2));
    }

    public static void v0(org.telegram.ui.ActionBar.e eVar, br8 br8Var, String str, ctg ctgVar) {
        int currentAccount;
        Activity activity;
        rpc rpcVar;
        String str2;
        gkd gkdVar;
        boolean z = n21.a;
        if (eVar == null) {
            currentAccount = zhf.w0;
        } else {
            currentAccount = eVar.getCurrentAccount();
        }
        int i = currentAccount;
        if (gg7.w1(i).B2()) {
            rzg.b(i);
            return;
        }
        if (br8Var == null && (gkdVar = cw6.e0(i).H) != null) {
            ArrayList<rpc> arrayList = gkdVar.period_options;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                rpc rpcVar2 = arrayList.get(i2);
                i2++;
                rpc rpcVar3 = rpcVar2;
                int i3 = rpcVar3.months;
                if (i3 == 1) {
                    br8Var = new br8(rpcVar3);
                } else if (i3 == 12) {
                    br8Var = new br8(rpcVar3);
                    break;
                }
            }
        }
        br8 br8Var2 = br8Var;
        B0();
        if (n21.b()) {
            if (eVar != null) {
                activity = eVar.getParentActivity();
            } else {
                activity = LaunchActivity.N1;
            }
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (br8Var2 != null && (rpcVar = br8Var2.a) != null && (str2 = rpcVar.bot_url) != null) {
                    Uri parse = Uri.parse(str2);
                    if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                        launchActivity.a1 = true;
                    }
                    j4h.u(launchActivity, br8Var2.a.bot_url);
                    return;
                }
                gg7 w1 = gg7.w1(i);
                if (!TextUtils.isEmpty((String) w1.r4.W0.g)) {
                    launchActivity.a1 = true;
                    launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + ((String) w1.r4.W0.g) + "?start=" + str)), null);
                    return;
                } else if (!TextUtils.isEmpty((String) w1.r4.Y0.g)) {
                    launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + ((String) w1.r4.Y0.g))), null);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        zt8 zt8Var = wj0.l;
        if (zt8Var != null && !zt8Var.h.isEmpty()) {
            if (br8Var2.f == null) {
                br8Var2.f = wj0.l;
            }
            br8Var2.a();
            if (br8Var2.g == null) {
                return;
            }
            wj0.h().p("subs", new po(eVar, i, ctgVar, br8Var2, (byte) 8));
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
        gg7 w1 = gg7.w1(i);
        SparseIntArray sparseIntArray = w1.K0;
        if (!z) {
            arrayList.add(new ar8(29, 2131231135, rf6.M0(2131746586, null), rf6.M0(2131746585, null)));
            arrayList.add(new ar8(30, 2131231154, rf6.M0(2131746584, null), rf6.M0(2131746583, null)));
            arrayList.add(new ar8(31, 2131231139, rf6.M0(2131746582, null), rf6.M0(2131746581, null)));
            arrayList.add(new ar8(32, 2131232602, rf6.M0(2131746590, null), rf6.M0(2131746589, null)));
            arrayList.add(new ar8(33, 2131231149, rf6.M0(2131746597, null), rf6.M0(2131746596, null)));
            arrayList.add(new ar8(34, 2131231150, rf6.M0(2131746592, null), rf6.M0(2131746591, null)));
            arrayList.add(new ar8(37, 2131231153, rf6.M0(2131746595, null), rf6.M0(2131746594, null)));
            arrayList.add(new ar8(36, 2131231155, rf6.M0(2131746588, null), rf6.M0(2131746587, null)));
        } else {
            arrayList.add(new ar8(12, 2131231156, rf6.M0(2131746549, null), rf6.M0(2131746548, null)));
            arrayList.add(new ar8(35, 2131232603, rf6.M0(2131746535, null), rf6.M0(2131746534, null)));
            arrayList.add(new ar8(14, 2131231152, rf6.M0(2131746547, null), rf6.M0(2131746546, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ar8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = n21.a;
                }
            }
        }
        Collections.sort(arrayList, new ac7(w1, (byte) 3));
    }

    public static void y0(int i, ArrayList arrayList) {
        gg7 w1 = gg7.w1(i);
        String M0 = rf6.M0(2131746531, null);
        us usVar = w1.r4;
        arrayList.add(new ar8(0, 2131232321, M0, rf6.a0(null, null, 2131746530, Integer.valueOf(usVar.E3.f()), Integer.valueOf(usVar.s1.f()), Integer.valueOf(usVar.w1.f()), Integer.valueOf(usVar.x1.f()), 4)));
        arrayList.add(new ar8(14, 2131232169, rf6.M0(2131746507, null), rf6.a0(null, null, 2131746506, new Object[0])));
        arrayList.add(new ar8(1, 2131232330, rf6.M0(2131746497, null), rf6.M0(2131746496, null)));
        arrayList.add(new ar8(2, 2131232327, rf6.M0(2131746545, null), rf6.M0(2131746544, null)));
        arrayList.add(new ar8(8, 2131232331, rf6.M0(2131746495, null), rf6.M0(2131746494, null)));
        arrayList.add(new ar8(3, 2131232316, rf6.M0(2131746525, null), rf6.M0(2131746524, null)));
        arrayList.add(new ar8(4, 2131232326, rf6.M0(2131746515, null), rf6.M0(2131746514, null)));
        arrayList.add(new ar8(5, 2131232328, rf6.M0(2131746509, null), rf6.M0(2131746508, null)));
        arrayList.add(new ar8(11, 2131232319, rf6.M0(2131746540, null), rf6.M0(2131746539, null)));
        arrayList.add(new ar8(9, 2131231872, rf6.M0(2131746558, null), rf6.M0(2131746557, null)));
        arrayList.add(new ar8(6, 2131232318, rf6.M0(2131746520, null), rf6.M0(2131746519, null)));
        arrayList.add(new ar8(27, 2131231137, rf6.M0(2131746522, null), rf6.M0(2131746521, null)));
        arrayList.add(new ar8(7, 2131232317, rf6.M0(2131746555, null), rf6.M0(2131746554, null)));
        arrayList.add(new ar8(24, 2131232603, rf6.M0(2131746504, null), rf6.M0(2131746502, null)));
        arrayList.add(new ar8(10, 2131232320, rf6.M0(2131746553, null), rf6.M0(2131746552, null)));
        arrayList.add(new ar8(12, 2131232602, rf6.M0(2131746537, null), rf6.M0(2131746536, null)));
        arrayList.add(new ar8(13, 2131232329, rf6.M0(2131746499, null), rf6.M0(2131746498, null)));
        arrayList.add(new ar8(22, 2131232604, rf6.M0(2131746492, null), rf6.M0(2131746491, null)));
        arrayList.add(new ar8(23, 2131232600, rf6.M0(2131746518, null), rf6.M0(2131746517, null)));
        arrayList.add(new ar8(26, 2131231871, rf6.M0(2131746533, null), rf6.M0(2131746532, null)));
        arrayList.add(new ar8(28, 2131231151, rf6.M0(2131743665, null), rf6.M0(2131746550, null)));
        arrayList.add(new ar8(38, 2131231868, rf6.M0(2131746542, null), rf6.M0(2131746541, null)));
        arrayList.add(new ar8(39, 2131232320, rf6.M0(2131746501, null), rf6.M0(2131746500, null)));
        arrayList.add(new ar8(41, 2131231176, rf6.M0(2131746511, null), rf6.M0(2131746510, null)));
        arrayList.add(new ar8(42, 2131232599, rf6.M0(2131746560, null), rf6.M0(2131746559, null)));
        arrayList.add(new ar8(43, 2131232601, rf6.M0(2131746513, null), rf6.M0(2131746512, null)));
        SparseIntArray sparseIntArray = w1.J0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ar8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = n21.a;
                }
            }
        }
        Collections.sort(arrayList, new ac7(w1, (byte) 4));
    }

    public static java.lang.String z0(int r14, defpackage.br8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.z0(int, br8):java.lang.String");
    }

    public final void A0(int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PremiumPreviewFragment.A0(int, android.view.View):void");
    }

    public final void E0() {
        zq8 zq8Var;
        if (this.h0.getMeasuredWidth() != 0 && this.h0.getMeasuredHeight() != 0 && (zq8Var = this.Y) != null && zq8Var.d != null) {
            if (this.l0) {
                int f = en2.f(0.5f, getThemedColor(ave.vk), getThemedColor(ave.b5));
                ya4 ya4Var = this.v0;
                ya4 ya4Var2 = this.Y.d;
                if (ya4Var != ya4Var2 || this.w0 != f) {
                    this.v0 = ya4Var2;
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
            jq8 jq8Var = this.q0;
            jq8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.p0;
            canvas.save();
            canvas.scale(100.0f / this.h0.getMeasuredWidth(), 100.0f / this.h0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.h0.getMeasuredWidth(), this.h0.getMeasuredHeight(), jq8Var.f);
            canvas.restore();
            this.Y.d.setBackgroundBitmap(this.o0);
        }
    }

    public final void F0(boolean z) {
        if (this.i0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((br8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (rf6.a0) {
                    z = false;
                }
                if (!n21.b() && (!wj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((br8) arrayList.get(this.e)).f == null)) {
                    this.i0.b(rf6.M0(2131748415, null), null, z);
                    this.O.setOnClickListener(new u20((byte) 1));
                    this.i0.setFlickerDisabled(true);
                } else if (!arrayList.isEmpty() && this.e < arrayList.size()) {
                    this.i0.b(z0(this.currentAccount, (br8) arrayList.get(this.e)), null, z);
                    this.O.setOnClickListener(new bo8(this, (byte) 2));
                    this.i0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void H0() {
        int i;
        int i2;
        lv4 lv4Var;
        if (this.Y != null && this.actionBar != null) {
            boolean z = this.l0;
            if (z) {
                i = ave.A6;
            } else {
                i = ave.Ck;
            }
            int v0 = ave.v0(null, i, false);
            if (v0 != this.x0) {
                this.x0 = v0;
                this.actionBar.L(v0, true);
                this.actionBar.L(v0, false);
            }
            int i3 = ave.Ck;
            int p = en2.p(ave.v0(null, i3, false), 60);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar.t0 != p) {
                aVar.K(p, false);
            }
            this.Z.a.g();
            zq8 zq8Var = this.Y;
            if (zq8Var != null) {
                TextView textView = zq8Var.a;
                if (z) {
                    i2 = ave.A6;
                } else {
                    i2 = i3;
                }
                textView.setTextColor(ave.v0(null, i2, false));
                TextView textView2 = this.Y.b;
                if (z) {
                    i3 = ave.A6;
                }
                textView2.setTextColor(ave.v0(null, i3, false));
                ya4 ya4Var = this.Y.d;
                if (ya4Var != null && (lv4Var = ya4Var.b) != null) {
                    if (z) {
                        lv4Var.z = ave.Gk;
                        lv4Var.A = ave.Hk;
                    }
                    lv4Var.b();
                }
            }
            E0();
        }
    }

    public final void I0(boolean z) {
        ya4 ya4Var;
        if (z != this.d0) {
            this.d0 = z;
            zq8 zq8Var = this.Y;
            if (zq8Var != null && (ya4Var = zq8Var.d) != null) {
                ya4Var.setDialogVisible(z);
            }
            this.Z.setPaused(z);
            this.h0.invalidate();
        }
    }

    public final void J0() {
        boolean z;
        br8 br8Var;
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
        if (getUserConfig().p() && ((br8Var = this.f) == null || br8Var.a.months >= ((br8) this.d.get(this.e)).a.months || this.t0)) {
            z = false;
        } else {
            z = true;
        }
        pm.Y3(frameLayout, z, 1.0f, true, false);
        if (this.N.getVisibility() == 0) {
            i6 = pm.M(64.0f);
        }
        jg4 jg4Var = this.T;
        jg4Var.M = (this.b0 + i6) - pm.M(16.0f);
        jg4Var.o1();
        this.T.S = i6;
    }

    @Override
    public final boolean canBeginSlide() {
        ya4 ya4Var;
        zq8 zq8Var = this.Y;
        if (zq8Var != null && (ya4Var = zq8Var.d) != null && ya4Var.a) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.D0 = new xc0(this, (byte) 7);
        this.hasOwnBackground = true;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.U;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = ave.v0(null, ave.xk, false);
        int v02 = ave.v0(null, ave.wk, false);
        int i = ave.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, ave.v0(null, i, false), ave.v0(null, ave.uk, false), ave.v0(null, ave.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.V = linearGradient2;
        linearGradient2.setLocalMatrix(this.W);
        this.X.setShader(this.V);
        this.P = new hq8(context, null);
        this.Q = new lr8(context);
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
            c69.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                ?? tLObject = new TLObject();
                tLObject.short_name = "RestrictedEmoji";
                cw6.e0(this.currentAccount).o0(tLObject, false);
                e51.a(this.currentAccount).c(null);
                if (getMessagesController().R0.isEmpty()) {
                    getMessagesController().o3();
                }
                x51 d = x51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        }
        Rect rect = new Rect();
        Drawable e = c50.e(context, 2131232760);
        this.M = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(ave.b5), PorterDuff.Mode.MULTIPLY));
        this.M.getPadding(rect);
        this.b0 = pm.m;
        this.h0 = new uq8(this, context);
        xrf xrfVar = new xrf(this.h0);
        uq8 uq8Var = this.h0;
        en0 en0Var = this.B0;
        en0Var.h = xrfVar;
        en0Var.i = uq8Var;
        xrf xrfVar2 = new xrf(this.h0);
        uq8 uq8Var2 = this.h0;
        en0 en0Var2 = this.C0;
        en0Var2.h = xrfVar2;
        en0Var2.i = uq8Var2;
        rb9 rb9Var = new rb9(context, null);
        this.a = rb9Var;
        rb9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new wm0(this, (byte) 8));
        this.a.J0(new tq8(this, (byte) 0));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        rb9 rb9Var2 = this.a;
        jg4 jg4Var = new jg4((pm.M(68.0f) + this.b0) - pm.M(16.0f), this.a);
        this.T = jg4Var;
        rb9Var2.setLayoutManager(jg4Var);
        this.T.R = true;
        this.a.setAdapter(new y(this));
        this.a.l(new q87(this, (byte) 9));
        this.Y = new zq8(this, context);
        gya gyaVar = new gya(context);
        this.Z = gyaVar;
        gyaVar.c();
        if (z) {
            gya gyaVar2 = this.Z;
            if (this.l0) {
                fya fyaVar = gyaVar2.a;
                fyaVar.q = true;
                fyaVar.J = false;
                fyaVar.H = true;
                fyaVar.I = true;
                fyaVar.k = pm.M(-14.0f);
                fya fyaVar2 = this.Z.a;
                fyaVar2.x = (short) 2000;
                fyaVar2.y = (short) 3000;
                fyaVar2.r = (byte) 16;
                fyaVar2.G = false;
                fyaVar2.N = 28;
                fyaVar2.P = i;
            } else {
                fya fyaVar3 = gyaVar2.a;
                fyaVar3.I = true;
                fyaVar3.k = pm.M(28.0f);
                fya fyaVar4 = this.Z.a;
                fyaVar4.x = (short) 2000;
                fyaVar4.y = (short) 3000;
                fyaVar4.r = (byte) 16;
                fyaVar4.G = false;
                fyaVar4.N = 28;
            }
        }
        this.Y.d.setStarParticlesView(this.Z);
        this.h0.addView(this.Z, g2i.c(-2.0f, -1));
        this.h0.addView(this.Y, g2i.c(-2.0f, -1));
        this.a.setOnItemClickListener(new si4(this, (byte) 23));
        this.h0.addView(this.a, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.O = new FrameLayout(context);
        xp8 xp8Var = new xp8(getResourceProvider(), context, false);
        this.i0 = xp8Var;
        xp8Var.Q = true;
        xp8Var.setClickable(false);
        xp8Var.y.setClickable(false);
        xp8Var.setStateListAnimator(null);
        F0(false);
        this.N = new FrameLayout(context);
        this.O.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.O.addView(this.i0, g2i.c(-1.0f, -1));
        View view = this.O;
        cn0 c = en0Var.c(view, null, false);
        c.q(u3h.j(this.resourceProvider));
        c.s(pm.M(28.0f));
        c.r(pm.M(5.0f));
        view.setBackground(c);
        u8i.b(this.O, 0.02f, 1.5f);
        this.N.addView(this.O, g2i.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ln0 ln0Var = new ln0(en0Var.c(this.N, null, false));
        ln0Var.b(pm.M(40.0f), false);
        this.z0 = new ln0(en0Var.c(this.h0, null, false));
        this.N.setBackground(ln0Var);
        if (getUserConfig().o()) {
            this.h0.addView(this.N, g2i.e(-1, -2, 80));
        }
        this.fragmentView = this.h0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.actionBar.setBackButtonImage(2131231250);
        } else {
            this.actionBar.setBackButtonImage(2131231249);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 2));
        this.actionBar.setForceSkipTouches(true);
        this.h0.addView(this.actionBar, g2i.e(-1, -2, 48));
        H0();
        J0();
        this.Y.d.m(200L);
        if (this.t0) {
            pm.i3(new tq8(this, (byte) 1), 400L);
        }
        cw6.e0(this.currentAccount).r1();
        D0(this.m0);
        View view2 = this.fragmentView;
        kv7 kv7Var = new kv7(this, (byte) 24);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(view2, kv7Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.s5;
        int i4 = ws7.p5;
        if (i == i3 || i == i4) {
            F0(false);
            this.Y.a();
        }
        if (i != ws7.o5 && i != i4) {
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
    public final jv3 getEdgeToEdgeSupportMode() {
        return jv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return eai.a(new q20(this, (byte) 14), ave.uk, ave.vk, ave.wk, ave.xk, ave.yk, ave.zk, ave.Ak, ave.Bk, ave.Ck, ave.Ek, ave.Fk, ave.Dk, ave.Ik);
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
        ws7.e().b(this, ws7.s5);
        ws7.e().b(this, ws7.o5);
        getNotificationCenter().b(this, ws7.p5);
        if (getMediaDataController().H != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().H.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                le4.I(this.currentAccount).a0(document, getMediaDataController().H, 3, 0);
            }
        }
        if (this.k0) {
            zze.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.e().n(this, ws7.s5);
        ws7.e().n(this, ws7.o5);
        getNotificationCenter().n(this, ws7.p5);
    }

    @Override
    public final void onPause() {
        ya4 ya4Var;
        super.onPause();
        zq8 zq8Var = this.Y;
        if (zq8Var != null && (ya4Var = zq8Var.d) != null) {
            ya4Var.setDialogVisible(true);
        }
        gya gyaVar = this.Z;
        if (gyaVar != null) {
            gyaVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        ya4 ya4Var;
        super.onResume();
        zq8 zq8Var = this.Y;
        if (zq8Var != null && (ya4Var = zq8Var.d) != null) {
            ya4Var.setPaused(false);
            this.Y.d.setDialogVisible(false);
        }
        this.Z.setPaused(false);
        setBulletinDelegate(new pz(this, (byte) 18));
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(ave.b5);
        Drawable drawable = this.M;
        if (drawable != null && (drawable != this.G0 || themedColor != this.H0)) {
            this.G0 = drawable;
            this.H0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            gya gyaVar = this.Z;
            if (gyaVar != null && gyaVar.a != null && this.h0 != null) {
                H0();
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
        ts3 ts3Var;
        if (Build.VERSION.SDK_INT >= 31 && (ts3Var = this.A0) != null) {
            this.F0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.s0.d) - pm.M(132.0f), this.fragmentView.getMeasuredWidth(), pm.M(48.0f) + this.fragmentView.getMeasuredHeight());
            ts3Var.g(1, this.E0);
            ts3Var.e(this.D0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
