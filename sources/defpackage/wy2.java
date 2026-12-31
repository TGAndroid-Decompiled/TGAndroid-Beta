package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
public final class wy2 implements fb9 {
    public final wue a;
    public final Context b;
    public final zy2 c;

    public wy2(zy2 zy2Var, wue wueVar, Context context) {
        this.c = zy2Var;
        this.a = wueVar;
        this.b = context;
    }

    @Override
    public final void f(int i, View view) {
        qjd qjdVar;
        zy2 zy2Var = this.c;
        zs4 zs4Var = zy2Var.b2;
        HashMap hashMap = zy2Var.d2;
        if (i == 0 || (qjdVar = (qjd) zy2Var.X1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(qjdVar.iso2)) {
            zs4Var.c((sg5) hashMap.remove(qjdVar.iso2));
        } else {
            int size = hashMap.size();
            int i2 = zy2Var.g2;
            if (size >= i2) {
                c50.w(rf6.a0(null, null, 2131746643, Integer.valueOf(i2)), new j41(zy2Var.h2, this.a), 2131624084, 36);
                return;
            }
            sg5 sg5Var = new sg5(this.b, qjdVar);
            sg5Var.setOnClickListener(new ty2(zy2Var, (byte) 4));
            zs4Var.a(sg5Var);
            hashMap.put(qjdVar.iso2, sg5Var);
            z = true;
        }
        if (view instanceof s6a) {
            ((s6a) view).c(z, true);
        }
        zy2Var.X1.O(true);
        zy2Var.Y1.c(hashMap.size(), true);
    }
}
