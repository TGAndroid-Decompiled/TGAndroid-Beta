package defpackage;

import android.content.Context;
public final class wxb extends tr5 {
    public final kp r;

    public wxb(Context context, z6c z6cVar) {
        super(context, z6cVar);
        int i;
        kp kpVar = new kp(context, true, true, true);
        this.r = kpVar;
        kpVar.b(0.45f, 240L, k93.h);
        if (uo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        kpVar.setGravity(i);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTypeface(cn.o());
        f8c.U(kpVar, d7c.F6, z6cVar);
        addView(kpVar, eff.d(-2, 24.0f, (uo6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        f8c.h(d7c.b5, z6cVar, this);
    }
}
