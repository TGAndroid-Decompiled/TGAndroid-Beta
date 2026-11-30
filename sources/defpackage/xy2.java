package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class xy2 implements z89 {
    public final kqb a;
    public final Context b;
    public final az2 c;

    public xy2(az2 az2Var, kqb kqbVar, Context context) {
        this.c = az2Var;
        this.a = kqbVar;
        this.b = context;
    }

    @Override
    public final void e(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        az2 az2Var = this.c;
        sr4 sr4Var = az2Var.c2;
        HashMap hashMap = az2Var.e2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) az2Var.Y1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            sr4Var.c((xd5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = az2Var.h2;
            if (size >= i2) {
                b00.v(sc6.a0(null, null, 2131746831, Integer.valueOf(i2)), new e31(az2Var.i2, this.a), 2131624068, 36);
                return;
            }
            xd5 xd5Var = new xd5(this.b, tL_help_country);
            xd5Var.setOnClickListener(new uy2(az2Var, (byte) 4));
            sr4Var.a(xd5Var);
            hashMap.put(tL_help_country.iso2, xd5Var);
            z = true;
        }
        if (view instanceof g5a) {
            ((g5a) view).c(z, true);
        }
        az2Var.Y1.O(true);
        az2Var.Z1.c(hashMap.size(), true);
    }
}
