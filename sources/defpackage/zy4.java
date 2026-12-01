package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Wallet.c;
public final class zy4 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zy4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        px0 px0Var;
        yk3 yk3Var;
        yx0 yx0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                atb atbVar = (atb) this.d;
                if (((cz4) this.b).w1.a == oj.a) {
                    new d4b(context, atbVar).show();
                    return;
                }
                return;
            case 1:
                m05 m05Var = (m05) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                lh9 lh9Var = (lh9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    hx5 I = hx5.I(frameLayout, m05Var.H0, lh9Var);
                    lh9Var.b(I, new uz4(Q, (byte) 0), new tg4(m05Var, lh9Var, I, (byte) 10));
                    return;
                }
                return;
            case 2:
                p05 p05Var = (p05) this.b;
                p05Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = ue6.M0(2131749324, null);
                alertDialog$Builder.a.U = gl.T2(ue6.M0(2131749325, null));
                alertDialog$Builder.j(ue6.M0(2131749326, null), new ov3(p05Var, (byte) 29));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                fo7 fo7Var = (fo7) this.c;
                atb atbVar2 = (atb) this.d;
                if (gl.g(((JSONObject) this.b).optString("text"))) {
                    new p31(fo7Var.E, atbVar2).i(ue6.M0(2131742630, null)).j();
                    return;
                }
                return;
            case 4:
                ((k98) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((yx0) this.d).dismiss();
                return;
            case 5:
                ug8 ug8Var = (ug8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (ug8Var.B1) {
                    vn2 vn2Var = new vn2(context2, ug8Var.G1);
                    vn2Var.z0(ug8Var.A1.a, 2);
                    vn2Var.n1 = new px(ug8Var, bitmap, (byte) 6);
                    vn2Var.m1 = new b16(ug8Var, (byte) 1);
                    vn2Var.show();
                    return;
                }
                Runnable runnable = ug8Var.K1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                l86 l86Var = (l86) this.b;
                yx0 yx0Var2 = (yx0) this.c;
                e eVar = (e) this.d;
                try {
                    if (l86Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", l86Var.b));
                        if (yx0Var2 != null && (px0Var = yx0Var2.c) != null) {
                            new p31(px0Var, null).k(false).j();
                        } else {
                            p31.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 7:
                lm6 lm6Var = (lm6) this.b;
                lm6Var.getClass();
                ((hx5) this.c).v();
                int i = ((lf7) this.d).a;
                if (lm6Var.c.getCurrentPosition() == lm6Var.w && (yk3Var = lm6Var.N) != null) {
                    yk3Var.Q4(i);
                    return;
                }
                if (lm6Var.N == null) {
                    lm6Var.t0(null);
                }
                lm6Var.M = Integer.valueOf(i);
                lm6Var.u0(lm6Var.w ? 1 : 0, true);
                lm6Var.c.E(lm6Var.w ? 1 : 0);
                return;
            case 8:
                v87 v87Var = (v87) this.b;
                a97 a97Var = (a97) this.c;
                a97 a97Var2 = (a97) this.d;
                b97 b97Var = v87Var.d0;
                d87 d87Var = b97Var.d;
                boolean z = d87Var.l;
                boolean z2 = !z;
                d87Var.l = z2;
                if (!z) {
                    if (!d87Var.k) {
                        d87Var.k = true;
                        b97Var.y = true;
                    }
                } else {
                    if (b97Var.y) {
                        d87Var.k = false;
                    }
                    b97Var.y = false;
                }
                a97Var.a(z2, true);
                a97Var2.a(d87Var.k, true);
                v87Var.i();
                v87Var.l(true);
                return;
            case 9:
                ka7 ka7Var = (ka7) this.b;
                ij.Q((Context) this.c, ka7Var.s1, new gp6(ka7Var, (byte) 12), (atb) this.d, 0).W0();
                return;
            case 10:
                yx0[] yx0VarArr = (yx0[]) this.b;
                vhc vhcVar = (vhc) this.c;
                String str = (String) this.d;
                yx0 yx0Var3 = yx0VarArr[0];
                if (yx0Var3 != null) {
                    yx0Var3.dismiss();
                    yx0VarArr[0] = null;
                    vhcVar.a(str);
                    return;
                }
                return;
            case 11:
                yx0[] yx0VarArr2 = (yx0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((o51) this.b).R && (yx0Var = yx0VarArr2[0]) != null) {
                    yx0Var.dismiss();
                    yx0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                zfb zfbVar = (zfb) this.b;
                Context context3 = (Context) this.c;
                kb8 kb8Var = (kb8) this.d;
                if (zfbVar.r1) {
                    vn2 vn2Var2 = new vn2(context3, zfbVar.w1);
                    zfbVar.J1 = vn2Var2;
                    vn2Var2.z0(zfbVar.q1.a, 2);
                    vn2Var2.n1 = new px(zfbVar, kb8Var, (byte) 7);
                    vn2Var2.m1 = new mc0(zfbVar, kb8Var, (byte) 3);
                    vn2Var2.show();
                    return;
                }
                Runnable runnable3 = zfbVar.A1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                ya8 ya8Var = ((sa8) this.b).x;
                ya8Var.x0((xeb) this.c, (TL_stories.StoryItem) this.d);
                sa8 sa8Var = ya8Var.j1;
                if (sa8Var != null) {
                    sa8Var.a();
                    return;
                }
                return;
            case 14:
                sa8 sa8Var2 = (sa8) this.b;
                ohb ohbVar = (ohb) this.d;
                ((a8) this.c).performHapticFeedback(3);
                p31 Y = p31.Y();
                if (Y != null) {
                    Y.Q(2131624056, 36, gl.O2(ue6.M0(2131745651, null), -1, 0, new n68(sa8Var2, ohbVar, (byte) 6), null)).j();
                    return;
                }
                return;
            case 15:
                ((gb8) this.b).z0((TLRPC.ChatFull) this.c, (rf5) this.d);
                return;
            case 16:
                yh8 yh8Var = (yh8) this.b;
                Context context4 = (Context) this.c;
                atb atbVar3 = (atb) this.d;
                gw4 gw4Var = yh8Var.h;
                if (gw4Var == null) {
                    gw4 gw4Var2 = new gw4(context4, atbVar3, ue6.M0(2131743252, null), yh8Var.f);
                    yh8Var.h = gw4Var2;
                    gw4Var2.n(new f58(yh8Var, (byte) 26));
                    gw4Var = yh8Var.h;
                    gw4Var.l1 = yh8Var.n;
                }
                gw4Var.show();
                return;
            case 17:
                ty8 ty8Var = (ty8) this.b;
                ((hx5) this.c).v();
                cla claVar = ty8Var.a;
                my8 my8Var = new my8(ty8Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = xy8.V;
                claVar.h(my8Var, null);
                return;
            case 18:
                ((v2c) this.b).a();
                ((er9) this.c).C((fk9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((m8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((cy9) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                return;
            case 20:
                ((x7a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                h8a h8aVar = (h8a) this.b;
                cv0 cv0Var = new cv0(h8aVar, (byte) 11);
                v8a v8aVar = h8aVar.b;
                new tz3(cv0Var, v8aVar.getContext(), v8aVar.s, (ArrayList) this.c).show();
                ((hx5) this.d).v();
                return;
            case 22:
                final yx0 yx0Var4 = (yx0) this.c;
                final o51 o51Var = (o51) this.d;
                yx0Var4.b0 = false;
                o51Var.setLoading(true);
                ((v1b) this.b).a(new vhc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final o51 o51Var2 = o51Var;
                        final yx0 yx0Var5 = yx0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    yx0Var5.dismiss();
                                    return;
                                } else {
                                    gl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o51 o51Var3 = o51Var2;
                                            yx0 yx0Var6 = yx0Var5;
                                            switch (b2) {
                                                case 0:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    yx0Var5.dismiss();
                                    return;
                                } else {
                                    gl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o51 o51Var3 = o51Var2;
                                            yx0 yx0Var6 = yx0Var5;
                                            switch (b2) {
                                                case 0:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 23:
                final yx0 yx0Var5 = (yx0) this.c;
                final o51 o51Var2 = (o51) this.d;
                yx0Var5.b0 = false;
                o51Var2.setLoading(true);
                ((s1b) this.b).a(new vhc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final o51 o51Var22 = o51Var2;
                        final yx0 yx0Var52 = yx0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    yx0Var52.dismiss();
                                    return;
                                } else {
                                    gl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o51 o51Var3 = o51Var22;
                                            yx0 yx0Var6 = yx0Var52;
                                            switch (b2) {
                                                case 0:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    yx0Var52.dismiss();
                                    return;
                                } else {
                                    gl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o51 o51Var3 = o51Var22;
                                            yx0 yx0Var6 = yx0Var52;
                                            switch (b2) {
                                                case 0:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 24:
                t8c t8cVar = (t8c) this.b;
                re6 re6Var = (re6) this.d;
                w8c w8cVar = t8cVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = w8cVar.q1;
                v8c v8cVar = w8cVar.D1;
                if (!TextUtils.equals(str2, re6Var.f)) {
                    View view3 = v8cVar.d;
                    if (view3 == w8cVar.u1 || view3 == w8cVar.o1) {
                        w8cVar.r1 = w8cVar.q1;
                    }
                    r8c r8cVar = t8cVar.e;
                    String str3 = re6Var.f;
                    w8cVar.q1 = str3;
                    r8cVar.setText(w8c.z0(w8c.E0(str3, null, null)));
                    if (w8cVar.m1 != null) {
                        view2 = w8cVar.n1;
                    } else {
                        view2 = w8cVar.t1;
                    }
                    v8cVar.D(view2);
                    w8c.J0(w8cVar.q1);
                    w8cVar.N0();
                    return;
                }
                return;
            case 25:
                ns1 ns1Var = (ns1) this.b;
                gac gacVar = (gac) this.c;
                m8 m8Var = (m8) this.d;
                long j = ns1Var.b;
                gacVar.J(j, true, false);
                TLRPC.Chat M02 = fg7.s1(ns1Var.a).M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (ae2.V(M02)) {
                        M0 = ue6.M0(2131743595, null);
                    } else {
                        M0 = ue6.M0(2131743593, null);
                    }
                } else {
                    M0 = ue6.M0(2131743594, null);
                }
                p31.b0(ns1Var.c).K(2131624104, gl.T2(M0), ue6.M0(2131743530, null), new j9c(ns1Var, gacVar, (byte) 0)).j();
                m8Var.d(true);
                return;
            case 26:
                ((dwc) this.b).y0((Context) this.c, (sqa) this.d, view);
                return;
            case 27:
                hx5 hx5Var = (hx5) this.d;
                y53 y53Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(y53Var.f, str4)) {
                    y53Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", y53Var.g()).apply();
                    } catch (Exception e2) {
                        zd4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    y53Var.b.W();
                }
                hx5Var.v();
                return;
            default:
                ((hd[]) this.c)[0].dismiss();
                gl.g(((xyc) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
