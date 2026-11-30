package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class zy2 implements fa9 {
    public final trb a;
    public final Context b;
    public final cz2 c;

    public zy2(cz2 cz2Var, trb trbVar, Context context) {
        this.c = cz2Var;
        this.a = trbVar;
        this.b = context;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        cz2 cz2Var = this.c;
        xr4 xr4Var = cz2Var.c2;
        HashMap hashMap = cz2Var.e2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) cz2Var.Y1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            xr4Var.c((bf5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = cz2Var.h2;
            if (size >= i2) {
                b00.v(xd6.a0(null, null, 2131746831, Integer.valueOf(i2)), new e31(cz2Var.i2, this.a), 2131624068, 36);
                return;
            }
            bf5 bf5Var = new bf5(this.b, tL_help_country);
            bf5Var.setOnClickListener(new wy2(cz2Var, (byte) 4));
            xr4Var.a(bf5Var);
            hashMap.put(tL_help_country.iso2, bf5Var);
            z = true;
        }
        if (view instanceof n6a) {
            ((n6a) view).c(z, true);
        }
        cz2Var.Y1.O(true);
        cz2Var.Z1.c(hashMap.size(), true);
    }
}
