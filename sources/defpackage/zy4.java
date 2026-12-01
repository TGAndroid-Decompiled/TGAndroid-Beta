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
                vsb vsbVar = (vsb) this.d;
                if (((cz4) this.b).w1.a == oj.a) {
                    new z3b(context, vsbVar).show();
                    return;
                }
                return;
            case 1:
                m05 m05Var = (m05) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ih9 ih9Var = (ih9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    hx5 I = hx5.I(frameLayout, m05Var.H0, ih9Var);
                    ih9Var.b(I, new uz4(Q, (byte) 0), new tg4(m05Var, ih9Var, I, (byte) 10));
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
                eo7 eo7Var = (eo7) this.c;
                vsb vsbVar2 = (vsb) this.d;
                if (gl.g(((JSONObject) this.b).optString("text"))) {
                    new p31(eo7Var.E, vsbVar2).i(ue6.M0(2131742632, null)).j();
                    return;
                }
                return;
            case 4:
                ((g98) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((yx0) this.d).dismiss();
                return;
            case 5:
                qg8 qg8Var = (qg8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (qg8Var.B1) {
                    vn2 vn2Var = new vn2(context2, qg8Var.G1);
                    vn2Var.z0(qg8Var.A1.a, 2);
                    vn2Var.n1 = new px(qg8Var, bitmap, (byte) 6);
                    vn2Var.m1 = new b16(qg8Var, (byte) 1);
                    vn2Var.show();
                    return;
                }
                Runnable runnable = qg8Var.K1;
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
                    yk3Var.P4(i);
                    return;
                }
                if (lm6Var.N == null) {
                    lm6Var.s0(null);
                }
                lm6Var.M = Integer.valueOf(i);
                lm6Var.t0(lm6Var.w ? 1 : 0, true);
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
                ij.Q((Context) this.c, ka7Var.s1, new gp6(ka7Var, (byte) 12), (vsb) this.d, 0).W0();
                return;
            case 10:
                yx0[] yx0VarArr = (yx0[]) this.b;
                phc phcVar = (phc) this.c;
                String str = (String) this.d;
                yx0 yx0Var3 = yx0VarArr[0];
                if (yx0Var3 != null) {
                    yx0Var3.dismiss();
                    yx0VarArr[0] = null;
                    phcVar.a(str);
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
                vfb vfbVar = (vfb) this.b;
                Context context3 = (Context) this.c;
                gb8 gb8Var = (gb8) this.d;
                if (vfbVar.r1) {
                    vn2 vn2Var2 = new vn2(context3, vfbVar.w1);
                    vfbVar.J1 = vn2Var2;
                    vn2Var2.z0(vfbVar.q1.a, 2);
                    vn2Var2.n1 = new px(vfbVar, gb8Var, (byte) 7);
                    vn2Var2.m1 = new mc0(vfbVar, gb8Var, (byte) 3);
                    vn2Var2.show();
                    return;
                }
                Runnable runnable3 = vfbVar.A1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                ua8 ua8Var = ((oa8) this.b).x;
                ua8Var.x0((teb) this.c, (TL_stories.StoryItem) this.d);
                oa8 oa8Var = ua8Var.j1;
                if (oa8Var != null) {
                    oa8Var.a();
                    return;
                }
                return;
            case 14:
                oa8 oa8Var2 = (oa8) this.b;
                khb khbVar = (khb) this.d;
                ((a8) this.c).performHapticFeedback(3);
                p31 Y = p31.Y();
                if (Y != null) {
                    Y.Q(2131624056, 36, gl.O2(ue6.M0(2131745653, null), -1, 0, new j68(oa8Var2, khbVar, (byte) 5), null)).j();
                    return;
                }
                return;
            case 15:
                ((cb8) this.b).z0((TLRPC.ChatFull) this.c, (rf5) this.d);
                return;
            case 16:
                uh8 uh8Var = (uh8) this.b;
                Context context4 = (Context) this.c;
                vsb vsbVar3 = (vsb) this.d;
                gw4 gw4Var = uh8Var.h;
                if (gw4Var == null) {
                    gw4 gw4Var2 = new gw4(context4, vsbVar3, ue6.M0(2131743254, null), uh8Var.f);
                    uh8Var.h = gw4Var2;
                    gw4Var2.n(new b58(uh8Var, (byte) 25));
                    gw4Var = uh8Var.h;
                    gw4Var.l1 = uh8Var.n;
                }
                gw4Var.show();
                return;
            case 17:
                py8 py8Var = (py8) this.b;
                ((hx5) this.c).v();
                yka ykaVar = py8Var.a;
                iy8 iy8Var = new iy8(py8Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = ty8.V;
                ykaVar.h(iy8Var, null);
                return;
            case 18:
                ((q2c) this.b).a();
                ((ar9) this.c).C((bk9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((m8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((yx9) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.d0();
                return;
            case 20:
                ((t7a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                d8a d8aVar = (d8a) this.b;
                cv0 cv0Var = new cv0(d8aVar, (byte) 11);
                r8a r8aVar = d8aVar.b;
                new tz3(cv0Var, r8aVar.getContext(), r8aVar.s, (ArrayList) this.c).show();
                ((hx5) this.d).v();
                return;
            case 22:
                final yx0 yx0Var4 = (yx0) this.c;
                final o51 o51Var = (o51) this.d;
                yx0Var4.b0 = false;
                o51Var.setLoading(true);
                ((r1b) this.b).a(new phc() {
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
                ((o1b) this.b).a(new phc() {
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
                o8c o8cVar = (o8c) this.b;
                re6 re6Var = (re6) this.d;
                r8c r8cVar = o8cVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = r8cVar.q1;
                q8c q8cVar = r8cVar.D1;
                if (!TextUtils.equals(str2, re6Var.f)) {
                    View view3 = q8cVar.d;
                    if (view3 == r8cVar.u1 || view3 == r8cVar.o1) {
                        r8cVar.r1 = r8cVar.q1;
                    }
                    m8c m8cVar = o8cVar.e;
                    String str3 = re6Var.f;
                    r8cVar.q1 = str3;
                    m8cVar.setText(r8c.z0(r8c.E0(str3, null, null)));
                    if (r8cVar.m1 != null) {
                        view2 = r8cVar.n1;
                    } else {
                        view2 = r8cVar.t1;
                    }
                    q8cVar.D(view2);
                    r8c.J0(r8cVar.q1);
                    r8cVar.N0();
                    return;
                }
                return;
            case 25:
                ns1 ns1Var = (ns1) this.b;
                aac aacVar = (aac) this.c;
                m8 m8Var = (m8) this.d;
                long j = ns1Var.b;
                aacVar.J(j, true, false);
                TLRPC.Chat M02 = fg7.s1(ns1Var.a).M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (ae2.V(M02)) {
                        M0 = ue6.M0(2131743597, null);
                    } else {
                        M0 = ue6.M0(2131743595, null);
                    }
                } else {
                    M0 = ue6.M0(2131743596, null);
                }
                p31.b0(ns1Var.c).K(2131624104, gl.T2(M0), ue6.M0(2131743532, null), new pdb(ns1Var, aacVar, (byte) 29)).j();
                m8Var.d(true);
                return;
            case 26:
                ((zvc) this.b).x0((Context) this.c, (oqa) this.d, view);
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
                gl.g(((syc) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
