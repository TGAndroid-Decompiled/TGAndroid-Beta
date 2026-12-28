package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class xx8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xx8(eta etaVar, String str, s7c s7cVar, mo9 mo9Var) {
        this.a = (byte) 27;
        this.b = etaVar;
        this.d = str;
        this.c = s7cVar;
        this.e = mo9Var;
    }

    private final void a() {
        s7c s7cVar;
        int i;
        String str;
        String str2;
        eta etaVar = (eta) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        mo9 mo9Var = (mo9) this.e;
        String str3 = "fallback";
        if (!(tLObject instanceof k4d)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            if (tL_error != null) {
                str2 = tL_error.text;
            } else {
                str2 = null;
            }
            sb.append(str2);
            etaVar.v(sb.toString());
            if (tL_error != null && !"SIM_BIND_UNAVAILABLE".equals(tL_error.text)) {
                str3 = tL_error.text;
            }
            mo9Var.a(str3);
            return;
        }
        String str4 = ((k4d) tLObject).nonce;
        e51 m = t4.m(etaVar.d, a.b, etaVar.a());
        if (!m.b && (s7cVar = (s7c) m.c) != null && s7cVar.status == apc.simMatchStatusMatched && !s7cVar.ambiguous) {
            if (s7cVar != null && (s7cVar.flags & 2) != 0) {
                i = s7cVar.matched_subscription_id;
            } else {
                i = -1;
            }
            if (i > 0) {
                if (etaVar.a) {
                    str = "recovery";
                } else {
                    str = "bind";
                }
                s7cVar.trigger = str;
                s7cVar.seq = etaVar.w();
                s7cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                s7cVar.fresh = true;
                ?? tLMethod = new TLMethod();
                tLMethod.nonce = str4;
                tLMethod.status = s7cVar;
                etaVar.getConnectionsManager().sendRequest(tLMethod, new bi2((Object) etaVar, (Object) s7cVar, (Object) mo9Var, true, (Object) str4, (byte) 5), 2);
                return;
            }
        }
        etaVar.v("native: no match on the live check");
        mo9Var.a("fallback");
    }

    private final void b() {
        c3b c3bVar = (c3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        String str = (String) this.d;
        if (tLObject instanceof jgd) {
            jgd jgdVar = (jgd) tLObject;
            if ((jgdVar.gift instanceof TL_stars.TL_starGiftUnique) && !c3bVar.L && c3bVar.g3 == nftitem && TextUtils.equals(c3bVar.F2, str)) {
                gj7.w1(c3bVar.a).q4(jgdVar.users, false);
                gj7.w1(c3bVar.a).j4(jgdVar.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) jgdVar.gift;
                c.T(nftitem.gift, tL_starGiftUnique);
                nftitem.gift = tL_starGiftUnique;
                c3bVar.n2(str, tL_starGiftUnique, c3bVar.D2);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx8.run():void");
    }

    public xx8(uv7 uv7Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = uv7Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }

    public xx8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public xx8(String str, e8f e8fVar, e eVar, d8f d8fVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = e8fVar;
        this.c = eVar;
        this.e = d8fVar;
    }
}
