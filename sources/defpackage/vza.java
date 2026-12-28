package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public final class vza implements d8f {
    public final byte a;
    public final c3b b;
    public final j28[] c;
    public final TL_stars.TL_starGiftUnique d;

    public vza(c3b c3bVar, j28[] j28VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = j28VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        j28[] j28VarArr = this.c;
        c3b c3bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                j28VarArr[0].dismiss();
                Context context = c3bVar.getContext();
                int i = c3bVar.a;
                long longValue = l.longValue();
                wie wieVar = c3bVar.K0;
                v61 v61Var = c3bVar.e2;
                Objects.requireNonNull(v61Var);
                gb7 gb7Var = new gb7(v61Var, (byte) 8);
                u41 i2 = c3bVar.i();
                lza lzaVar = new lza(c3bVar, (byte) 11);
                HashMap hashMap = d28.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.slug = tL_starGiftUnique.slug;
                    tLMethod.amount = longValue;
                    String j = d28.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    d28.s(context, i, tLMethod, bool, wieVar, gb7Var, i2, new s18(longValue, tL_starGiftUnique, context, i, wieVar, j, lzaVar), null);
                    return;
                }
                return;
            default:
                j28VarArr[0].dismiss();
                Context context2 = c3bVar.getContext();
                int i3 = c3bVar.a;
                long longValue2 = l.longValue();
                wie wieVar2 = c3bVar.K0;
                v61 v61Var2 = c3bVar.e2;
                Objects.requireNonNull(v61Var2);
                gb7 gb7Var2 = new gb7(v61Var2, (byte) 8);
                u41 i4 = c3bVar.i();
                lza lzaVar2 = new lza(c3bVar, (byte) 9);
                HashMap hashMap2 = d28.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.slug = tL_starGiftUnique2.slug;
                    tLMethod2.amount = longValue2;
                    d28.s(context2, i3, tLMethod2, Boolean.TRUE, wieVar2, gb7Var2, i4, new s18(tL_starGiftUnique2, longValue2, context2, i3, wieVar2, d28.j(tL_starGiftUnique2), lzaVar2), null);
                    return;
                }
                return;
        }
    }
}
