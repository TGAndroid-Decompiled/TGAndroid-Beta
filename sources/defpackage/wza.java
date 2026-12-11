package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class wza implements xkc {
    public final byte a;
    public final d3b b;
    public final w08[] c;
    public final TL_stars.TL_starGiftUnique d;

    public wza(d3b d3bVar, w08[] w08VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = w08VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        w08[] w08VarArr = this.c;
        d3b d3bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                w08VarArr[0].dismiss();
                Context context = d3bVar.getContext();
                int i = d3bVar.a;
                long longValue = l.longValue();
                ewb ewbVar = d3bVar.H0;
                l61 l61Var = d3bVar.b2;
                Objects.requireNonNull(l61Var);
                vn7 vn7Var = new vn7(l61Var, (byte) 6);
                m41 j = d3bVar.j();
                nza nzaVar = new nza(d3bVar, (byte) 9);
                HashMap hashMap = q08.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String j2 = q08.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    q08.s(context, i, updatestargiftonchainprice, bool, ewbVar, vn7Var, j, new f08(longValue, tL_starGiftUnique, context, i, ewbVar, j2, nzaVar), null);
                    return;
                }
                return;
            default:
                w08VarArr[0].dismiss();
                Context context2 = d3bVar.getContext();
                int i2 = d3bVar.a;
                long longValue2 = l.longValue();
                ewb ewbVar2 = d3bVar.H0;
                l61 l61Var2 = d3bVar.b2;
                Objects.requireNonNull(l61Var2);
                vn7 vn7Var2 = new vn7(l61Var2, (byte) 6);
                m41 j3 = d3bVar.j();
                nza nzaVar2 = new nza(d3bVar, (byte) 10);
                HashMap hashMap2 = q08.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    q08.s(context2, i2, updatestargiftonchainprice2, Boolean.TRUE, ewbVar2, vn7Var2, j3, new f08(tL_starGiftUnique2, longValue2, context2, i2, ewbVar2, q08.j(tL_starGiftUnique2), nzaVar2), null);
                    return;
                }
                return;
        }
    }
}
