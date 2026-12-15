package defpackage;

import android.view.View;
import java.io.Serializable;
public final class x99 implements anc, bnc {
    public final ca9 a;

    @Override
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (kicVar.a == 16) {
            Object obj = kicVar.H;
            if (!(obj instanceof fa9) || !((fa9) obj).g) {
                this.a.j0(kicVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.h0((kic) obj, (View) obj2);
    }
}
