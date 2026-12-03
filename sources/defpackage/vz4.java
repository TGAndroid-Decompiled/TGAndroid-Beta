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
public final class vz4 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public vz4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        cy0 cy0Var;
        sl3 sl3Var;
        ly0 ly0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                stb stbVar = (stb) this.d;
                if (((yz4) this.b).w1.a == xj.a) {
                    new w4b(context, stbVar).show();
                    return;
                }
                return;
            case 1:
                i15 i15Var = (i15) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                bi9 bi9Var = (bi9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    dy5 I = dy5.I(frameLayout, i15Var.H0, bi9Var);
                    bi9Var.b(I, new q05(Q, (byte) 0), new ph4(i15Var, bi9Var, I, (byte) 10));
                    return;
                }
                return;
            case 2:
                l15 l15Var = (l15) this.b;
                l15Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = qf6.M0(2131749324, null);
                alertDialog$Builder.a.U = pl.U2(qf6.M0(2131749325, null));
                alertDialog$Builder.j(qf6.M0(2131749326, null), new jw3(l15Var, (byte) 29));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                vo7 vo7Var = (vo7) this.c;
                stb stbVar2 = (stb) this.d;
                if (pl.g(((JSONObject) this.b).optString("text"))) {
                    new c41(vo7Var.E, stbVar2).i(qf6.M0(2131742624, null)).j();
                    return;
                }
                return;
            case 4:
                ((aa8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((ly0) this.d).dismiss();
                return;
            case 5:
                kh8 kh8Var = (kh8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (kh8Var.F1) {
                    ko2 ko2Var = new ko2(context2, kh8Var.K1);
                    ko2Var.z0(kh8Var.E1.a, 2);
                    ko2Var.n1 = new ey(kh8Var, bitmap, (byte) 6);
                    ko2Var.m1 = new x16(kh8Var, (byte) 1);
                    ko2Var.show();
                    return;
                }
                Runnable runnable = kh8Var.O1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                h96 h96Var = (h96) this.b;
                ly0 ly0Var2 = (ly0) this.c;
                e eVar = (e) this.d;
                try {
                    if (h96Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", h96Var.b));
                        if (ly0Var2 != null && (cy0Var = ly0Var2.c) != null) {
                            new c41(cy0Var, null).k(false).j();
                        } else {
                            c41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 7:
                gn6 gn6Var = (gn6) this.b;
                gn6Var.getClass();
                ((dy5) this.c).v();
                int i = ((gg7) this.d).a;
                if (gn6Var.c.getCurrentPosition() == gn6Var.w && (sl3Var = gn6Var.N) != null) {
                    sl3Var.Q4(i);
                    return;
                }
                if (gn6Var.N == null) {
                    gn6Var.t0(null);
                }
                gn6Var.M = Integer.valueOf(i);
                gn6Var.u0(gn6Var.w ? 1 : 0, true);
                gn6Var.c.D(gn6Var.w ? 1 : 0);
                return;
            case 8:
                q97 q97Var = (q97) this.b;
                v97 v97Var = (v97) this.c;
                v97 v97Var2 = (v97) this.d;
                w97 w97Var = q97Var.d0;
                y87 y87Var = w97Var.d;
                boolean z = y87Var.l;
                boolean z2 = !z;
                y87Var.l = z2;
                if (!z) {
                    if (!y87Var.k) {
                        y87Var.k = true;
                        w97Var.y = true;
                    }
                } else {
                    if (w97Var.y) {
                        y87Var.k = false;
                    }
                    w97Var.y = false;
                }
                v97Var.a(z2, true);
                v97Var2.a(y87Var.k, true);
                q97Var.i();
                q97Var.l(true);
                return;
            case 9:
                eb7 eb7Var = (eb7) this.b;
                rj.Q((Context) this.c, eb7Var.s1, new bq6(eb7Var, (byte) 12), (stb) this.d, 0).W0();
                return;
            case 10:
                ly0[] ly0VarArr = (ly0[]) this.b;
                qic qicVar = (qic) this.c;
                String str = (String) this.d;
                ly0 ly0Var3 = ly0VarArr[0];
                if (ly0Var3 != null) {
                    ly0Var3.dismiss();
                    ly0VarArr[0] = null;
                    qicVar.a(str);
                    return;
                }
                return;
            case 11:
                ly0[] ly0VarArr2 = (ly0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((b61) this.b).R && (ly0Var = ly0VarArr2[0]) != null) {
                    ly0Var.dismiss();
                    ly0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                sgb sgbVar = (sgb) this.b;
                Context context3 = (Context) this.c;
                ac8 ac8Var = (ac8) this.d;
                if (sgbVar.v1) {
                    ko2 ko2Var2 = new ko2(context3, sgbVar.A1);
                    sgbVar.N1 = ko2Var2;
                    ko2Var2.z0(sgbVar.u1.a, 2);
                    ko2Var2.n1 = new ey(sgbVar, ac8Var, (byte) 7);
                    ko2Var2.m1 = new ad0(sgbVar, ac8Var, (byte) 3);
                    ko2Var2.show();
                    return;
                }
                Runnable runnable3 = sgbVar.E1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                ob8 ob8Var = ((ib8) this.b).x;
                ob8Var.z0((qfb) this.c, (TL_stories.StoryItem) this.d);
                ib8 ib8Var = ob8Var.n1;
                if (ib8Var != null) {
                    ib8Var.a();
                    return;
                }
                return;
            case 14:
                ib8 ib8Var2 = (ib8) this.b;
                hib hibVar = (hib) this.d;
                ((a8) this.c).performHapticFeedback(3);
                c41 Y = c41.Y();
                if (Y != null) {
                    Y.Q(2131624056, 36, pl.P2(qf6.M0(2131745646, null), -1, 0, new d78(ib8Var2, hibVar, (byte) 6), null)).j();
                    return;
                }
                return;
            case 15:
                ((wb8) this.b).z0((TLRPC.ChatFull) this.c, (ng5) this.d);
                return;
            case 16:
                oi8 oi8Var = (oi8) this.b;
                Context context4 = (Context) this.c;
                stb stbVar3 = (stb) this.d;
                cx4 cx4Var = oi8Var.h;
                if (cx4Var == null) {
                    cx4 cx4Var2 = new cx4(context4, stbVar3, qf6.M0(2131743246, null), oi8Var.f);
                    oi8Var.h = cx4Var2;
                    cx4Var2.n(new v58(oi8Var, (byte) 25));
                    cx4Var = oi8Var.h;
                    cx4Var.l1 = oi8Var.n;
                }
                cx4Var.show();
                return;
            case 17:
                lz8 lz8Var = (lz8) this.b;
                ((dy5) this.c).v();
                sla slaVar = lz8Var.a;
                gz8 gz8Var = new gz8(lz8Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = pz8.W;
                slaVar.i(gz8Var, null);
                return;
            case 18:
                ((o3c) this.b).a();
                ((ur9) this.c).C((vk9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((m8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((sy9) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                return;
            case 20:
                ((m8a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                w8a w8aVar = (w8a) this.b;
                pv0 pv0Var = new pv0(w8aVar, (byte) 11);
                k9a k9aVar = w8aVar.b;
                new p04(pv0Var, k9aVar.getContext(), k9aVar.s, (ArrayList) this.c).show();
                ((dy5) this.d).v();
                return;
            case 22:
                final ly0 ly0Var4 = (ly0) this.c;
                final b61 b61Var = (b61) this.d;
                ly0Var4.b0 = false;
                b61Var.setLoading(true);
                ((o2b) this.b).a(new qic() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final b61 b61Var2 = b61Var;
                        final ly0 ly0Var5 = ly0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    ly0Var5.dismiss();
                                    return;
                                } else {
                                    pl.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            b61 b61Var3 = b61Var2;
                                            ly0 ly0Var6 = ly0Var5;
                                            switch (b2) {
                                                case 0:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    ly0Var5.dismiss();
                                    return;
                                } else {
                                    pl.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            b61 b61Var3 = b61Var2;
                                            ly0 ly0Var6 = ly0Var5;
                                            switch (b2) {
                                                case 0:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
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
                final ly0 ly0Var5 = (ly0) this.c;
                final b61 b61Var2 = (b61) this.d;
                ly0Var5.b0 = false;
                b61Var2.setLoading(true);
                ((l2b) this.b).a(new qic() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final b61 b61Var22 = b61Var2;
                        final ly0 ly0Var52 = ly0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    ly0Var52.dismiss();
                                    return;
                                } else {
                                    pl.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            b61 b61Var3 = b61Var22;
                                            ly0 ly0Var6 = ly0Var52;
                                            switch (b2) {
                                                case 0:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    ly0Var52.dismiss();
                                    return;
                                } else {
                                    pl.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            b61 b61Var3 = b61Var22;
                                            ly0 ly0Var6 = ly0Var52;
                                            switch (b2) {
                                                case 0:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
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
                m9c m9cVar = (m9c) this.b;
                nf6 nf6Var = (nf6) this.d;
                p9c p9cVar = m9cVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = p9cVar.q1;
                o9c o9cVar = p9cVar.D1;
                if (!TextUtils.equals(str2, nf6Var.f)) {
                    View view3 = o9cVar.d;
                    if (view3 == p9cVar.u1 || view3 == p9cVar.o1) {
                        p9cVar.r1 = p9cVar.q1;
                    }
                    k9c k9cVar = m9cVar.e;
                    String str3 = nf6Var.f;
                    p9cVar.q1 = str3;
                    k9cVar.setText(p9c.z0(p9c.E0(str3, null, null)));
                    if (p9cVar.m1 != null) {
                        view2 = p9cVar.n1;
                    } else {
                        view2 = p9cVar.t1;
                    }
                    o9cVar.D(view2);
                    p9c.J0(p9cVar.q1);
                    p9cVar.N0();
                    return;
                }
                return;
            case 25:
                bt1 bt1Var = (bt1) this.b;
                zac zacVar = (zac) this.c;
                m8 m8Var = (m8) this.d;
                long j = bt1Var.b;
                zacVar.J(j, true, false);
                TLRPC.Chat M02 = ah7.s1(bt1Var.a).M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (oe2.V(M02)) {
                        M0 = qf6.M0(2131743589, null);
                    } else {
                        M0 = qf6.M0(2131743587, null);
                    }
                } else {
                    M0 = qf6.M0(2131743588, null);
                }
                c41.b0(bt1Var.c).K(2131624104, pl.U2(M0), qf6.M0(2131743524, null), new cac(bt1Var, zacVar, (byte) 0)).j();
                m8Var.d(true);
                return;
            case 26:
                ((ywc) this.b).y0((Context) this.c, (ira) this.d, view);
                return;
            case 27:
                dy5 dy5Var = (dy5) this.d;
                s63 s63Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(s63Var.f, str4)) {
                    s63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", s63Var.g()).apply();
                    } catch (Exception e2) {
                        ve4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    s63Var.b.W();
                }
                dy5Var.v();
                return;
            default:
                ((qd[]) this.c)[0].dismiss();
                pl.g(((szc) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
