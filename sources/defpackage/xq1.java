package defpackage;

import android.text.TextUtils;
import android.widget.ImageView;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class xq1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xq1(e eVar, TLRPC.TL_error tL_error, f31 f31Var, df dfVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = tL_error;
        this.b = f31Var;
        this.e = dfVar;
    }

    private final void a() {
        ((wn1) this.d).X0(((j55) this.c).a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        f31 f31Var = (f31) this.b;
        df dfVar = (df) this.e;
        if (eVar != null && tL_error != null) {
            x51.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof rx1) && tL_error == null) {
            ((rx1) eVar).Tc();
        }
        f31Var.c(false);
        dfVar.dismiss();
    }

    private final void c() {
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        ((re5) this.d).close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        ((c) this.c).g0();
    }

    private final void d() {
        me5 me5Var;
        c cVar = (c) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        b bVar = (b) this.b;
        if (!wallettransaction.pending && !wallettransaction.failed && !TextUtils.isEmpty(wallettransaction.id)) {
            return;
        }
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        cVar.r.remove(wallettransaction);
        qhe qheVar = (qhe) cVar.q.remove(wallettransaction);
        if (qheVar != null) {
            qheVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (me5Var = cVar.o) != null) {
            me5Var.i(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void e() {
        byte[] bArr = (byte[]) this.c;
        ee5 ee5Var = (ee5) this.d;
        String str = (String) this.e;
        pg5 pg5Var = (pg5) this.b;
        if (bArr == null) {
            ee5Var.a(str);
        } else {
            pg5Var.a(bArr);
        }
    }

    private final void f() {
        String h;
        JSONObject jSONObject;
        wg5 wg5Var = (wg5) this.c;
        re5 re5Var = (re5) this.d;
        tg5 tg5Var = (tg5) this.e;
        ee5 ee5Var = (ee5) this.b;
        try {
            jSONObject = WalletEngine2.signData(re5Var, tg5Var.a, tg5Var.h, tg5Var.g, d6h.c(tg5Var.k), wg5.n(tg5Var.a.manifest.url), wg5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = wg5.h("sign data", e);
            jSONObject = null;
        }
        an.h3(new ul7(wg5Var, tg5Var, re5Var, ee5Var, jSONObject, h, (byte) 16));
    }

    private final void g() {
        ((wg5) this.c).l((TL_wallet.tonConnectSession) this.d, (String) this.e, (z92) this.b);
    }

    private final void h() {
        byte[] bArr;
        wg5 wg5Var = (wg5) this.c;
        sg5 sg5Var = (sg5) this.d;
        eq3 eq3Var = (eq3) this.e;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.b;
        c cVar = wg5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        if (G == null) {
            bArr = null;
        } else {
            bArr = (byte[]) G.clone();
        }
        byte[] bArr2 = bArr;
        ee5 ee5Var = new ee5(sg5Var, eq3Var, (byte) 4);
        if (A != null && bArr2 != null) {
            cVar.H(true, false, false, new uf5(wg5Var, ee5Var, tonconnectsession, A, bArr2, sg5Var, (byte) 0));
        } else {
            ee5Var.a("Wallet is not ready");
        }
    }

    private final void i() {
        int i;
        boolean z;
        int i2;
        jh5 jh5Var = (jh5) this.c;
        z71 z71Var = (z71) this.d;
        int[] iArr = (int[]) this.e;
        z71 z71Var2 = (z71) this.b;
        boolean a = jh5Var.a();
        boolean z2 = false;
        if (iArr[0] == 2) {
            i = 2131742350;
        } else {
            i = 2131742611;
        }
        z71Var.setText(qo6.M0(i, null));
        if (!a && !jh5Var.d && ((i2 = iArr[0]) == 1 || i2 == 2)) {
            z = true;
        } else {
            z = false;
        }
        z71Var.setEnabled(z);
        if (!a && !jh5Var.d) {
            z2 = true;
        }
        z71Var2.setEnabled(z2);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq1.run():void");
    }

    public xq1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public xq1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
