package defpackage;

import android.content.Context;
public final class zmb extends zl5 {
    public final vo r;

    public zmb(Context context, wie wieVar) {
        super(context, wieVar);
        int i;
        vo voVar = new vo(context, true, true, true);
        this.r = voVar;
        voVar.b(0.45f, 240L, h63.h);
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        voVar.setGravity(i);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTypeface(nm.o());
        cke.U(voVar, aje.F6, wieVar);
        addView(voVar, nqh.d(-2, 24.0f, (ki6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        cke.h(aje.b5, wieVar, this);
    }
}
