package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class yya implements fkc {
    public final byte a;
    public final d2b b;
    public final vz7[] c;
    public final TL_stars.TL_starGiftUnique d;

    public yya(d2b d2bVar, vz7[] vz7VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = vz7VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        vz7[] vz7VarArr = this.c;
        d2b d2bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                vz7VarArr[0].dismiss();
                Context context = d2bVar.getContext();
                int i = d2bVar.a;
                long longValue = l.longValue();
                hvb hvbVar = d2bVar.H0;
                b61 b61Var = d2bVar.b2;
                Objects.requireNonNull(b61Var);
                wm7 wm7Var = new wm7(b61Var, (byte) 6);
                c41 j = d2bVar.j();
                pya pyaVar = new pya(d2bVar, (byte) 11);
                HashMap hashMap = pz7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String j2 = pz7.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    pz7.r(context, i, updatestargiftonchainprice, bool, hvbVar, wm7Var, j, new dz7(longValue, tL_starGiftUnique, context, i, hvbVar, j2, pyaVar));
                    return;
                }
                return;
            default:
                vz7VarArr[0].dismiss();
                Context context2 = d2bVar.getContext();
                int i2 = d2bVar.a;
                long longValue2 = l.longValue();
                hvb hvbVar2 = d2bVar.H0;
                b61 b61Var2 = d2bVar.b2;
                Objects.requireNonNull(b61Var2);
                wm7 wm7Var2 = new wm7(b61Var2, (byte) 6);
                c41 j3 = d2bVar.j();
                pya pyaVar2 = new pya(d2bVar, (byte) 9);
                HashMap hashMap2 = pz7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    pz7.r(context2, i2, updatestargiftonchainprice2, Boolean.TRUE, hvbVar2, wm7Var2, j3, new dz7(tL_starGiftUnique2, longValue2, context2, i2, hvbVar2, pz7.j(tL_starGiftUnique2), pyaVar2));
                    return;
                }
                return;
        }
    }
}
