package defpackage;

import android.content.Context;
public final class wh4 extends gj5 {
    public final zi r;

    public wh4(Context context, stb stbVar) {
        super(context);
        int i;
        zi ziVar = new zi(context, true, true, true, (byte) 1);
        this.r = ziVar;
        if (pf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ziVar.setGravity(i);
        vub.U(ziVar, xtb.L6, stbVar);
        ziVar.setTextSize(ol.O(15.0f));
        addView(ziVar, tye.d(-1, 18.0f, (pf6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        e5f.b(ziVar, 0.04f, 1.2f);
    }
}
