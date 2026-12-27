package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public final class wab implements qhe {
    public final byte a;
    public final geb b;
    public final aa8[] c;
    public final TL_stars.TL_starGiftUnique d;

    public wab(geb gebVar, aa8[] aa8VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = aa8VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        aa8[] aa8VarArr = this.c;
        geb gebVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                aa8VarArr[0].dismiss();
                Context context = gebVar.getContext();
                int i = gebVar.a;
                long longValue = l.longValue();
                krd krdVar = gebVar.K0;
                z71 z71Var = gebVar.e2;
                Objects.requireNonNull(z71Var);
                gi7 gi7Var = new gi7(z71Var, (byte) 8);
                x51 j = gebVar.j();
                mab mabVar = new mab(gebVar, (byte) 11);
                HashMap hashMap = u98.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.slug = tL_starGiftUnique.slug;
                    tLMethod.amount = longValue;
                    String j2 = u98.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    u98.s(context, i, tLMethod, bool, krdVar, gi7Var, j, new i98(longValue, tL_starGiftUnique, context, i, krdVar, j2, mabVar), null);
                    return;
                }
                return;
            default:
                aa8VarArr[0].dismiss();
                Context context2 = gebVar.getContext();
                int i2 = gebVar.a;
                long longValue2 = l.longValue();
                krd krdVar2 = gebVar.K0;
                z71 z71Var2 = gebVar.e2;
                Objects.requireNonNull(z71Var2);
                gi7 gi7Var2 = new gi7(z71Var2, (byte) 8);
                x51 j3 = gebVar.j();
                mab mabVar2 = new mab(gebVar, (byte) 9);
                HashMap hashMap2 = u98.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.slug = tL_starGiftUnique2.slug;
                    tLMethod2.amount = longValue2;
                    u98.s(context2, i2, tLMethod2, Boolean.TRUE, krdVar2, gi7Var2, j3, new i98(tL_starGiftUnique2, longValue2, context2, i2, krdVar2, u98.j(tL_starGiftUnique2), mabVar2), null);
                    return;
                }
                return;
        }
    }
}
