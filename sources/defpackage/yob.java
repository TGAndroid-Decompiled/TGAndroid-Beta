package defpackage;

import android.content.Context;
public final class yob extends wl5 {
    public final jo r;

    public yob(Context context, ayb aybVar) {
        super(context, aybVar);
        int i;
        jo joVar = new jo(context, true, true, true);
        this.r = joVar;
        joVar.b(0.45f, 240L, f73.h);
        if (ii6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        joVar.setGravity(i);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        gzb.U(joVar, eyb.F6, aybVar);
        addView(joVar, j3f.d(-2, 24.0f, (ii6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        gzb.h(eyb.b5, aybVar, this);
    }
}
