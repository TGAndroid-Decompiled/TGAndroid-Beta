package defpackage;

import android.content.Context;
public final class whb extends xi5 {
    public final xo r;

    public whb(Context context, wue wueVar) {
        super(context, wueVar);
        int i;
        xo xoVar = new xo(context, true, true, true);
        this.r = xoVar;
        xoVar.b(0.45f, 240L, t43.h);
        if (rf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        xoVar.setGravity(i);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTypeface(pm.o());
        bwe.U(xoVar, ave.F6, wueVar);
        addView(xoVar, g2i.d(-2, 24.0f, (rf6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        bwe.h(ave.b5, wueVar, this);
    }
}
