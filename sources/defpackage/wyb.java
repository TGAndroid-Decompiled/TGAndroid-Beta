package defpackage;

import android.content.Context;
public final class wyb extends or5 {
    public final ip r;

    public wyb(Context context, krd krdVar) {
        super(context, krdVar);
        int i;
        ip ipVar = new ip(context, true, true, true);
        this.r = ipVar;
        ipVar.b(0.45f, 240L, d93.h);
        if (qo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ipVar.setGravity(i);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTypeface(an.o());
        qsd.U(ipVar, ord.F6, krdVar);
        addView(ipVar, tzg.d(-2, 24.0f, (qo6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        qsd.h(ord.b5, krdVar, this);
    }
}
