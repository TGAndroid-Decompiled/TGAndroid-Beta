package defpackage;

import android.content.Context;
public final class wh4 extends hj5 {
    public final aj r;

    public wh4(Context context, stb stbVar) {
        super(context);
        int i;
        aj ajVar = new aj(context, true, true, true, (byte) 1);
        this.r = ajVar;
        if (qf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ajVar.setGravity(i);
        uub.U(ajVar, wtb.L6, stbVar);
        ajVar.setTextSize(pl.O(15.0f));
        addView(ajVar, sye.d(-1, 18.0f, (qf6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        d5f.b(ajVar, 0.04f, 1.2f);
    }
}
