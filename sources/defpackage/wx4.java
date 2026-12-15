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
public final class wx4 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public wx4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        my0 my0Var;
        om3 om3Var;
        vy0 vy0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                wu6 wu6Var = (wu6) this.c;
                zx4 zx4Var = (zx4) this.d;
                dy4 dy4Var = ((xx4) this.b).c;
                ArrayList arrayList = dy4Var.k0;
                if (arrayList.contains(wu6Var)) {
                    arrayList.remove(wu6Var);
                } else if (arrayList.size() + 1 > dy4Var.S) {
                    int i = -dy4Var.O;
                    dy4Var.O = i;
                    bm.D3(i, zx4Var, null);
                    gy0.APP_ERROR.a();
                    return;
                } else {
                    arrayList.add(wu6Var);
                }
                bm.Y3(dy4Var.d);
                dy4Var.k();
                return;
            case 1:
                Context context = (Context) this.c;
                cyb cybVar = (cyb) this.d;
                if (((j25) this.b).w1.a == jk.a) {
                    new c9b(context, cybVar).show();
                    return;
                }
                return;
            case 2:
                s35 s35Var = (s35) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                pl9 pl9Var = (pl9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    v06 I = v06.I(frameLayout, s35Var.H0, pl9Var);
                    a35 a35Var = new a35(Q, (byte) 0);
                    long j = pl9Var.r + pl9Var.s;
                    j49 j49Var = new j49(a35Var, (byte) 18);
                    gk9 gk9Var = new gk9(pl9Var, a35Var, (byte) 10);
                    if (pl9Var.n > 0 && j > 0) {
                        String M02 = ki6.M0(2131750238, null);
                        String E = ki6.E(pl9Var.n, ' ');
                        int i2 = gyb.z8;
                        int i3 = gyb.y8;
                        I.a(2131232745, null, M02, E, i2, i3, j49Var);
                        I.a(2131231837, null, ki6.M0(2131750239, null), ik.j(j, jk.b).o(2).d(), i2, i3, gk9Var);
                        x45 x45Var = s35Var.A2;
                        if (x45Var == null) {
                            s35Var.N();
                            x45Var = new x45(s35Var.X0, u4e.l(s35Var.H0), s35Var.H0, bm.M(6.0f));
                            s35Var.A2 = x45Var;
                        }
                        if (!x45Var.d(pl9Var, pl9Var.getContent(), s35Var.N(), I)) {
                            I.c0();
                            return;
                        }
                        return;
                    } else if (j > 0) {
                        gk9Var.run();
                        return;
                    } else {
                        j49Var.run();
                        return;
                    }
                }
                return;
            case 3:
                v35 v35Var = (v35) this.b;
                v35Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = ki6.M0(2131749299, null);
                alertDialog$Builder.a.U = bm.V2(ki6.M0(2131749300, null));
                alertDialog$Builder.j(ki6.M0(2131749301, null), new hx3(v35Var, (byte) 29));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 4:
                jr7 jr7Var = (jr7) this.c;
                cyb cybVar2 = (cyb) this.d;
                if (bm.g(((JSONObject) this.b).optString("text"))) {
                    new m41(jr7Var.E, cybVar2).i(ki6.M0(2131742542, null)).j();
                    return;
                }
                return;
            case 5:
                ((ud8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((vy0) this.d).dismiss();
                return;
            case 6:
                bl8 bl8Var = (bl8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (bl8Var.m1) {
                    fp2 fp2Var = new fp2(context2, bl8Var.r1);
                    fp2Var.z0(bl8Var.l1.a, 2);
                    fp2Var.n1 = new oy(bl8Var, bitmap, (byte) 6);
                    fp2Var.m1 = new p46(bl8Var, (byte) 1);
                    fp2Var.show();
                    return;
                }
                Runnable runnable = bl8Var.v1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                cc6 cc6Var = (cc6) this.b;
                vy0 vy0Var2 = (vy0) this.c;
                e eVar = (e) this.d;
                try {
                    if (cc6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cc6Var.b));
                        if (vy0Var2 != null && (my0Var = vy0Var2.c) != null) {
                            new m41(my0Var, null).k(false).j();
                        } else {
                            m41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 8:
                bq6 bq6Var = (bq6) this.b;
                bq6Var.getClass();
                ((v06) this.c).v();
                int i4 = ((ti7) this.d).a;
                if (bq6Var.c.getCurrentPosition() == bq6Var.w && (om3Var = bq6Var.N) != null) {
                    om3Var.R4(i4);
                    return;
                }
                if (bq6Var.N == null) {
                    bq6Var.u0(null);
                }
                bq6Var.M = Integer.valueOf(i4);
                bq6Var.v0(bq6Var.w ? 1 : 0, true);
                bq6Var.c.E(bq6Var.w ? 1 : 0);
                return;
            case 9:
                zb7 zb7Var = (zb7) this.b;
                ec7 ec7Var = (ec7) this.c;
                ec7 ec7Var2 = (ec7) this.d;
                fc7 fc7Var = zb7Var.d0;
                hb7 hb7Var = fc7Var.d;
                boolean z = hb7Var.l;
                boolean z2 = !z;
                hb7Var.l = z2;
                if (!z) {
                    if (!hb7Var.k) {
                        hb7Var.k = true;
                        fc7Var.y = true;
                    }
                } else {
                    if (fc7Var.y) {
                        hb7Var.k = false;
                    }
                    fc7Var.y = false;
                }
                ec7Var.a(z2, true);
                ec7Var2.a(hb7Var.k, true);
                zb7Var.i();
                zb7Var.l(true);
                return;
            case 10:
                rd7 rd7Var = (rd7) this.b;
                dk.Q((Context) this.c, rd7Var.s1, new ws6(rd7Var, (byte) 12), (cyb) this.d, 0).O2();
                return;
            case 11:
                vy0[] vy0VarArr = (vy0[]) this.b;
                cnc cncVar = (cnc) this.c;
                String str = (String) this.d;
                vy0 vy0Var3 = vy0VarArr[0];
                if (vy0Var3 != null) {
                    vy0Var3.dismiss();
                    vy0VarArr[0] = null;
                    cncVar.a(str);
                    return;
                }
                return;
            case 12:
                vy0[] vy0VarArr2 = (vy0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((o61) this.b).R && (vy0Var = vy0VarArr2[0]) != null) {
                    vy0Var.dismiss();
                    vy0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 13:
                dlb dlbVar = (dlb) this.b;
                Context context3 = (Context) this.c;
                tf8 tf8Var = (tf8) this.d;
                if (dlbVar.c1) {
                    fp2 fp2Var2 = new fp2(context3, dlbVar.h1);
                    dlbVar.u1 = fp2Var2;
                    fp2Var2.z0(dlbVar.b1.a, 2);
                    fp2Var2.n1 = new oy(dlbVar, tf8Var, (byte) 7);
                    fp2Var2.m1 = new ld0(dlbVar, tf8Var, (byte) 3);
                    fp2Var2.show();
                    return;
                }
                Runnable runnable3 = dlbVar.l1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 14:
                hf8 hf8Var = ((cf8) this.b).x;
                hf8Var.r0((bkb) this.c, (TL_stories.StoryItem) this.d);
                cf8 cf8Var = hf8Var.U0;
                if (cf8Var != null) {
                    cf8Var.a();
                    return;
                }
                return;
            case 15:
                cf8 cf8Var2 = (cf8) this.b;
                smb smbVar = (smb) this.d;
                ((c8) this.c).performHapticFeedback(3);
                m41 Y = m41.Y();
                if (Y != null) {
                    Y.Q(2131624057, 36, bm.Q2(ki6.M0(2131745573, null), -1, 0, new k28(cf8Var2, smbVar, (byte) 20), null)).j();
                    return;
                }
                return;
            case 16:
                ((pf8) this.b).z0((TLRPC.ChatFull) this.c, (ej5) this.d);
                return;
            case 17:
                hm8 hm8Var = (hm8) this.b;
                Context context4 = (Context) this.c;
                cyb cybVar3 = (cyb) this.d;
                ly4 ly4Var = hm8Var.h;
                if (ly4Var == null) {
                    ly4 ly4Var2 = new ly4(context4, cybVar3, ki6.M0(2131743165, null), hm8Var.f);
                    hm8Var.h = ly4Var2;
                    ly4Var2.n(new il8(hm8Var, (byte) 5));
                    ly4Var = hm8Var.h;
                    ly4Var.l1 = hm8Var.n;
                }
                ly4Var.show();
                return;
            case 18:
                i39 i39Var = (i39) this.b;
                ((v06) this.c).v();
                opa opaVar = i39Var.a;
                d39 d39Var = new d39(i39Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = m39.a0;
                opaVar.i(d39Var, null);
                return;
            case 19:
                ((b8c) this.b).a();
                ((jv9) this.c).C((io9) this.d);
                return;
            case 20:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((o8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((i2a) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.f0();
                return;
            case 21:
                ((cca) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 22:
                mca mcaVar = (mca) this.b;
                zv0 zv0Var = new zv0(mcaVar, (byte) 12);
                ada adaVar = mcaVar.b;
                new m14(zv0Var, adaVar.getContext(), adaVar.s, (ArrayList) this.c).show();
                ((v06) this.d).v();
                return;
            case 23:
                final vy0 vy0Var4 = (vy0) this.c;
                final o61 o61Var = (o61) this.d;
                vy0Var4.b0 = false;
                o61Var.setLoading(true);
                ((t6b) this.b).a(new cnc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final o61 o61Var2 = o61Var;
                        final vy0 vy0Var5 = vy0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    vy0Var5.dismiss();
                                    return;
                                } else {
                                    bm.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o61 o61Var3 = o61Var2;
                                            vy0 vy0Var6 = vy0Var5;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    vy0Var5.dismiss();
                                    return;
                                } else {
                                    bm.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o61 o61Var3 = o61Var2;
                                            vy0 vy0Var6 = vy0Var5;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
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
                final vy0 vy0Var5 = (vy0) this.c;
                final o61 o61Var2 = (o61) this.d;
                vy0Var5.b0 = false;
                o61Var2.setLoading(true);
                ((r6b) this.b).a(new cnc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final o61 o61Var22 = o61Var2;
                        final vy0 vy0Var52 = vy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    vy0Var52.dismiss();
                                    return;
                                } else {
                                    bm.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o61 o61Var3 = o61Var22;
                                            vy0 vy0Var6 = vy0Var52;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    vy0Var52.dismiss();
                                    return;
                                } else {
                                    bm.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o61 o61Var3 = o61Var22;
                                            vy0 vy0Var6 = vy0Var52;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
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
            case 25:
                ydc ydcVar = (ydc) this.b;
                hi6 hi6Var = (hi6) this.d;
                bec becVar = ydcVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = becVar.q1;
                aec aecVar = becVar.D1;
                if (!TextUtils.equals(str2, hi6Var.f)) {
                    View view3 = aecVar.d;
                    if (view3 == becVar.u1 || view3 == becVar.o1) {
                        becVar.r1 = becVar.q1;
                    }
                    wdc wdcVar = ydcVar.e;
                    String str3 = hi6Var.f;
                    becVar.q1 = str3;
                    wdcVar.setText(bec.A0(bec.F0(str3, null, null, false)));
                    if (becVar.m1 != null) {
                        view2 = becVar.n1;
                    } else {
                        view2 = becVar.t1;
                    }
                    aecVar.D(view2);
                    bec.K0(becVar.q1);
                    becVar.O0();
                    return;
                }
                return;
            case 26:
                it1 it1Var = (it1) this.b;
                lfc lfcVar = (lfc) this.c;
                o8 o8Var = (o8) this.d;
                long j2 = it1Var.b;
                lfcVar.K(j2, true, false);
                TLRPC.Chat M03 = oj7.s1(it1Var.a).M0(Long.valueOf(-j2));
                if (M03 != null) {
                    if (bf2.V(M03)) {
                        M0 = ki6.M0(2131743508, null);
                    } else {
                        M0 = ki6.M0(2131743506, null);
                    }
                } else {
                    M0 = ki6.M0(2131743507, null);
                }
                m41.b0(it1Var.c).K(2131624105, bm.V2(M0), ki6.M0(2131743443, null), new cpb(it1Var, lfcVar, (byte) 22)).j();
                o8Var.d(true);
                return;
            case 27:
                ((m1d) this.b).z0((Context) this.c, (lva) this.d, view);
                return;
            case 28:
                v06 v06Var = (v06) this.d;
                n73 n73Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(n73Var.f, str4)) {
                    n73Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", n73Var.g()).apply();
                    } catch (Exception e2) {
                        cg4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    n73Var.b.W();
                }
                v06Var.v();
                return;
            default:
                ((de[]) this.c)[0].dismiss();
                bm.g(((f4d) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
