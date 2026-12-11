package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public abstract class za5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, ewb ewbVar) {
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(am.M(38.0f));
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.q(user);
        lf0Var.g(user, zc0Var);
        linearLayout.addView(lf0Var, b1f.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = la5.v(context, charSequence, 20, ewbVar);
        v.setTypeface(am.o());
        linearLayout.addView(v, b1f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = rjc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(la5.g(context, "@" + p, ewbVar), b1f.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), b1f.o(-1, 12));
    }

    public static void b(hq7 hq7Var, ya5 ya5Var) {
        hq7Var.c0 = false;
        hq7Var.x0 = new pu(ya5Var, (byte) 2);
        hq7Var.setOnDismissListener(new o1(ya5Var, (byte) 23));
        hq7Var.show();
        am.g3(new ci4(ya5Var, hq7Var, (byte) 24), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final ewb ewbVar, wa5 wa5Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final hq7 hq7Var = new hq7(context, ewbVar, new View[0]);
        hq7Var.z0(jwb.w0(jwb.a7, ewbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, jh6.V(null, null, 2131742766, rjc.r(user)), ewbVar);
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(am.M(20.0f), am.M(16.0f), am.M(20.0f), am.M(16.0f));
        int M = am.M(16.0f);
        int i5 = jwb.d6;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i5, ewbVar));
        dxb M2 = hxb.M(i5);
        j.setBackground(b0);
        hxb.j(j, b0, M2, null, ewbVar);
        if (equals) {
            i2 = 2131742560;
        } else {
            i2 = 2131742754;
        }
        TextView v = la5.v(context, jh6.M0(i2, null), 14, ewbVar);
        v.setGravity(3);
        v.setTypeface(am.o());
        if (equals) {
            i3 = jwb.L6;
        } else {
            i3 = jwb.q7;
        }
        hxb.X(v, i3, ewbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, b1f.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = jh6.M0(2131742753, null);
            i4 = 16;
        }
        TextView v2 = la5.v(context, M0, i4, ewbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, b1f.o(-1, -2));
        va5 va5Var = new va5(context, 320);
        va5Var.addView(j);
        linearLayout.addView(va5Var, b1f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        gq7 gq7Var = new gq7(context);
        gq7Var.getContent().addView(linearLayout, b1f.c(-2.0f, -1));
        hq7Var.y0(gq7Var);
        LinearLayout j2 = gp9.j(context, 1);
        if (equals) {
            TextView v3 = la5.v(context, jh6.M0(2131742579, null), 14, ewbVar);
            v3.setGravity(3);
            hxb.X(v3, jwb.z6, ewbVar);
            j2.addView(v3, b1f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        l61Var.setText(jh6.M0(2131752564, null));
        final l61 i6 = gwb.i(24, ewbVar, context, true);
        i6.setText(jh6.M0(2131742562, null));
        linearLayout2.addView(l61Var, b1f.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i6, b1f.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        hq7Var.A0(j2);
        final ya5 ya5Var = new ya5(hq7Var, wa5Var);
        final qi4 qi4Var = new qi4(ya5Var, i6, l61Var, (byte) 18);
        ya5Var.g = qi4Var;
        l61Var.setOnClickListener(new oa5(ya5Var, (byte) 1));
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final ya5 ya5Var2 = ya5Var;
                if (!ya5Var2.a() && !ya5Var2.d) {
                    ya5Var2.d = true;
                    final l61 l61Var2 = i6;
                    l61Var2.setLoading(true);
                    final qi4 qi4Var2 = qi4Var;
                    qi4Var2.run();
                    final int i7 = i;
                    final hq7 hq7Var2 = hq7Var;
                    final ewb ewbVar2 = ewbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = D;
                    final byte[] bArr2 = bArr;
                    cVar.F(true, false, false, new qkc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            ya5 ya5Var3 = ya5Var2;
                            l61 l61Var3 = l61Var2;
                            hq7 hq7Var3 = hq7Var2;
                            ewb ewbVar3 = ewbVar2;
                            qi4 qi4Var3 = qi4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i8 = i7;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            g85 g85Var = (g85) obj;
                            String str4 = (String) obj2;
                            if (!ya5Var3.e) {
                                if (g85Var != null && str4 == null) {
                                    if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                        g85 b = g85Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i8).getCurrentTime();
                                        Utilities.e.b(new kl0(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, ya5Var3, cVar2, (byte) 2));
                                        return;
                                    }
                                    m41.c0(jh6.M0(2131742436, null));
                                    ya5Var3.d = false;
                                    if (!ya5Var3.f) {
                                        ya5Var3.f = true;
                                        ya5Var3.b.a();
                                    }
                                    if (!ya5Var3.e) {
                                        ya5Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                ya5Var3.d = false;
                                l61Var3.setLoading(false);
                                if (str4 != null) {
                                    m41.d0(str4, hq7Var3.E, ewbVar3);
                                }
                                qi4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(hq7Var, ya5Var);
        qi4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final ka5 ka5Var, final String str, final byte[] bArr, final ewb ewbVar, wa5 wa5Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final hq7 hq7Var = new hq7(context, ewbVar, new View[0]);
        hq7Var.z0(jwb.w0(jwb.a7, ewbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, jh6.V(null, null, 2131742765, rjc.r(user)), ewbVar);
        tzc tzcVar = new tzc(context, 2131232845, 24);
        tzcVar.getCardHolderView().setMaxLines(2);
        tzcVar.getCardHolderView().setSingleLine(false);
        List<ja5> list = ka5Var.b;
        tzcVar.setCardHolder(n1d.b0(((ja5) list.get(0)).a));
        io balanceView = tzcVar.getBalanceView();
        long j = ka5Var.c;
        balanceView.setText(la5.j(j));
        tzcVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(tzcVar, b1f.o(-1, -2));
        LinearLayout F = la5.F(context, jh6.M0(2131742777, null), ewbVar);
        for (ja5 ja5Var : list) {
            if (ja5Var.b != null && ja5Var.d == null) {
                i2 = 2131742723;
            } else {
                i2 = 2131742472;
            }
            String M0 = jh6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = la5.C(ja5Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(la5.b(context, M0, jh6.V(null, null, 2131742467, objArr), la5.a(-ja5Var.e), ja5Var.d, ewbVar), b1f.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        va5 va5Var = new va5(context, 240);
        va5Var.addView(linearLayout3);
        linearLayout.addView(va5Var, b1f.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        gq7 gq7Var = new gq7(context);
        gq7Var.getContent().addView(linearLayout, b1f.c(-2.0f, -1));
        hq7Var.y0(gq7Var);
        LinearLayout j2 = gp9.j(context, 1);
        TextView v = la5.v(context, null, 14, ewbVar);
        hxb.X(v, jwb.z6, ewbVar);
        j2.addView(v, b1f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(16.0f));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        l61Var.setText(jh6.M0(2131742713, null));
        linearLayout4.addView(l61Var, b1f.m(1.0f, 0, 44, 0, 6, 0));
        final l61 i3 = gwb.i(24, ewbVar, context, true);
        i3.setText(jh6.M0(2131742738, null));
        linearLayout4.addView(i3, b1f.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        hq7Var.A0(j2);
        final ya5 ya5Var = new ya5(hq7Var, wa5Var);
        final int[] iArr = {0};
        final lp1 lp1Var = new lp1(ya5Var, i3, iArr, l61Var, (byte) 29);
        Runnable[] runnableArr = {new ze7(ya5Var, iArr, v, lp1Var, D, ka5Var, (byte) 16)};
        na5 na5Var = new na5(iArr, D, ka5Var, runnableArr, (byte) 0);
        ru7.f(i).a(na5Var, ru7.e4);
        ya5Var.h = new t23(i, na5Var, (byte) 15);
        ya5Var.g = lp1Var;
        l61Var.setOnClickListener(new oa5(ya5Var, (byte) 0));
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final ya5 ya5Var2 = ya5.this;
                if (!ya5Var2.a() && !ya5Var2.d) {
                    int i4 = iArr[0];
                    final int i5 = i;
                    final ewb ewbVar2 = ewbVar;
                    if (i4 == 2) {
                        hzc.P0(i5, ewbVar2, context);
                    } else if (i4 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                        final ka5 ka5Var2 = ka5Var;
                        long j3 = ka5Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            m41.c0(jh6.M0(2131742435, null));
                            ya5Var2.d = false;
                            if (!ya5Var2.f) {
                                ya5Var2.f = true;
                                ya5Var2.b.a();
                            }
                            if (!ya5Var2.e) {
                                ya5Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        ya5Var2.d = true;
                        l61 l61Var2 = i3;
                        l61Var2.setLoading(true);
                        lp1 lp1Var2 = lp1Var;
                        lp1Var2.run();
                        final hq7 hq7Var2 = hq7Var;
                        final qv0 qv0Var = new qv0(ya5Var2, l61Var2, hq7Var2, ewbVar2, lp1Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new qkc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final ya5 ya5Var3 = ya5.this;
                                qv0 qv0Var2 = qv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final ka5 ka5Var3 = ka5Var2;
                                final TLRPC.User user3 = user2;
                                final int i6 = i5;
                                final hq7 hq7Var3 = hq7Var2;
                                final ewb ewbVar3 = ewbVar2;
                                g85 g85Var = (g85) obj;
                                String str4 = (String) obj2;
                                if (!ya5Var3.e) {
                                    if (g85Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                qv0Var2.a(jh6.M0(2131742436, null));
                                                return;
                                            }
                                            final g85 b = g85Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final g85 g85Var2 = g85.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = za5.f(g85Var2, str5, bArr4);
                                                    final ya5 ya5Var4 = ya5Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final ka5 ka5Var4 = ka5Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i7 = i6;
                                                    final c cVar3 = cVar2;
                                                    final hq7 hq7Var4 = hq7Var3;
                                                    final ewb ewbVar4 = ewbVar3;
                                                    am.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ya5 ya5Var5 = ya5.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            g85 g85Var3 = g85Var2;
                                                            ka5 ka5Var5 = ka5Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i8 = i7;
                                                            c cVar4 = cVar3;
                                                            hq7 hq7Var5 = hq7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            ewb ewbVar5 = ewbVar4;
                                                            try {
                                                                if (!ya5Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(g85Var3, ka5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new ma5(i8, cVar4, hq7Var5, ya5Var5, str6, bArr5, bArr6, ewbVar5));
                                                                }
                                                            } finally {
                                                                g85Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        m41.c0(jh6.M0(2131742436, null));
                                        ya5Var3.d = false;
                                        if (!ya5Var3.f) {
                                            ya5Var3.f = true;
                                            ya5Var3.b.a();
                                        }
                                        if (!ya5Var3.e) {
                                            ya5Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    qv0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(hq7Var, ya5Var);
        runnableArr[0].run();
    }

    public static TL_wallet.tonConnectSession e() {
        TL_wallet.tonConnectSession tonconnectsession = new TL_wallet.tonConnectSession();
        byte[] bArr = new byte[32];
        SecureRandom secureRandom = Utilities.b;
        secureRandom.nextBytes(bArr);
        tonconnectsession.dapp_client_id = Utilities.f(bArr).toLowerCase(Locale.ROOT);
        byte[] bArr2 = new byte[32];
        tonconnectsession.nonce = bArr2;
        secureRandom.nextBytes(bArr2);
        return tonconnectsession;
    }

    public static byte[] f(g85 g85Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(g85Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            lf4.g(e, true);
            return null;
        }
    }
}
