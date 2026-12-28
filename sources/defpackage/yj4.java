package defpackage;

import android.content.Context;
public final class yj4 extends zl5 {
    public final ck r;

    public yj4(Context context, wie wieVar) {
        super(context);
        int i;
        ck ckVar = new ck(context, true, true, true, (byte) 1);
        this.r = ckVar;
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ckVar.setGravity(i);
        cke.U(ckVar, aje.F6, wieVar);
        ckVar.setTextSize(nm.O(15.0f));
        addView(ckVar, nqh.d(-1, 18.0f, (ki6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        cxh.b(ckVar, 0.04f, 1.2f);
    }
}
