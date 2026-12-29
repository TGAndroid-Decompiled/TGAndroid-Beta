package defpackage;

import android.content.Context;
public final class zj4 extends bm5 {
    public final ck r;

    public zj4(Context context, ule uleVar) {
        super(context);
        int i;
        ck ckVar = new ck(context, true, true, true, (byte) 1);
        this.r = ckVar;
        if (fj6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ckVar.setGravity(i);
        ane.U(ckVar, yle.F6, uleVar);
        ckVar.setTextSize(nm.O(15.0f));
        addView(ckVar, euh.d(-1, 18.0f, (fj6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        u0i.b(ckVar, 0.04f, 1.2f);
    }
}
