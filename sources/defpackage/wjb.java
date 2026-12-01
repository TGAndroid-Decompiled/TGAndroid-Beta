package defpackage;

import android.content.Context;
public final class wjb extends mi5 {
    public final hn r;

    public wjb(Context context, ysb ysbVar) {
        super(context, ysbVar);
        int i;
        hn hnVar = new hn(context, true, true, true);
        this.r = hnVar;
        hnVar.b(0.45f, 240L, q53.h);
        if (ve6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        hnVar.setGravity(i);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTypeface(gl.o());
        aub.U(hnVar, ctb.L6, ysbVar);
        addView(hnVar, uxe.d(-2, 24.0f, (ve6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        aub.h(ctb.h5, ysbVar, this);
    }
}
