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
public final class wo1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wo1(e eVar, jxb jxbVar, t11 t11Var, bf bfVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = jxbVar;
        this.b = t11Var;
        this.e = bfVar;
    }

    private final void a() {
        ((tl1) this.d).O0(((ty4) this.c).a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        jxb jxbVar = (jxb) this.d;
        t11 t11Var = (t11) this.b;
        bf bfVar = (bf) this.e;
        if (eVar != null && jxbVar != null) {
            j41.b0(eVar).f0(jxbVar, false);
        }
        if ((eVar instanceof wu1) && jxbVar == null) {
            ((wu1) eVar).Vc();
        }
        t11Var.c(false);
        bfVar.dismiss();
    }

    private final void c() {
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        ((v75) this.d).close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        ((c) this.c).g0();
    }

    private final void d() {
        q75 q75Var;
        c cVar = (c) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        wud wudVar = (wud) this.e;
        b bVar = (b) this.b;
        if (!wallettransaction.pending && !wallettransaction.failed && !TextUtils.isEmpty(wallettransaction.id)) {
            return;
        }
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        cVar.r.remove(wallettransaction);
        yjf yjfVar = (yjf) cVar.q.remove(wallettransaction);
        if (yjfVar != null) {
            yjfVar.a(Boolean.FALSE);
        }
        if (wudVar != null && (q75Var = cVar.o) != null) {
            q75Var.i(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void e() {
        byte[] bArr = (byte[]) this.c;
        i75 i75Var = (i75) this.d;
        String str = (String) this.e;
        s95 s95Var = (s95) this.b;
        if (bArr == null) {
            i75Var.a(str);
        } else {
            s95Var.a(bArr);
        }
    }

    private final void f() {
        String h;
        JSONObject jSONObject;
        aa5 aa5Var = (aa5) this.c;
        v75 v75Var = (v75) this.d;
        x95 x95Var = (x95) this.e;
        i75 i75Var = (i75) this.b;
        try {
            jSONObject = WalletEngine2.signData(v75Var, x95Var.a, x95Var.h, x95Var.g, l8i.c(x95Var.k), aa5.n(x95Var.a.manifest.url), aa5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = aa5.h("sign data", e);
            jSONObject = null;
        }
        pm.h3(new vb7(aa5Var, x95Var, v75Var, i75Var, jSONObject, h, (byte) 15));
    }

    private final void g() {
        ((aa5) this.c).l((u1d) this.d, (String) this.e, (v62) this.b);
    }

    private final void h() {
        byte[] bArr;
        aa5 aa5Var = (aa5) this.c;
        w95 w95Var = (w95) this.d;
        ol3 ol3Var = (ol3) this.e;
        u1d u1dVar = (u1d) this.b;
        c cVar = aa5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        if (G == null) {
            bArr = null;
        } else {
            bArr = (byte[]) G.clone();
        }
        byte[] bArr2 = bArr;
        i75 i75Var = new i75(w95Var, ol3Var, (byte) 4);
        if (A != null && bArr2 != null) {
            cVar.H(true, false, false, new a95(aa5Var, i75Var, u1dVar, A, bArr2, w95Var, (byte) 0));
        } else {
            i75Var.a("Wallet is not ready");
        }
    }

    private final void i() {
        int i;
        boolean z;
        int i2;
        na5 na5Var = (na5) this.c;
        k61 k61Var = (k61) this.d;
        int[] iArr = (int[]) this.e;
        k61 k61Var2 = (k61) this.b;
        boolean a = na5Var.a();
        boolean z2 = false;
        if (iArr[0] == 2) {
            i = 2131742313;
        } else {
            i = 2131742574;
        }
        k61Var.setText(rf6.M0(i, null));
        if (!a && !na5Var.d && ((i2 = iArr[0]) == 1 || i2 == 2)) {
            z = true;
        } else {
            z = false;
        }
        k61Var.setEnabled(z);
        if (!a && !na5Var.d) {
            z2 = true;
        }
        k61Var2.setEnabled(z2);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo1.run():void");
    }

    public wo1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public wo1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
