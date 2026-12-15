package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class zn1 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public zn1(gw1 gw1Var, int i, int i2, CharacterStyle characterStyle, yd2 yd2Var) {
        this.d = gw1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = yd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        byte b2 = this.c;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj3;
                gw1Var.xc = i;
                gw1Var.yc = b2;
                gw1Var.zc = (CharacterStyle) obj2;
                ((yd2) obj).invalidate();
                return;
            default:
                n1d n1dVar = (n1d) obj;
                bm.f3(new d0d((q1d) obj3, new m1d(((Context) obj2).getApplicationContext(), i, b2, n1dVar), n1dVar, (byte) 3));
                return;
        }
    }

    public zn1(q1d q1dVar, Context context, int i, int i2, n1d n1dVar) {
        this.d = q1dVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = n1dVar;
    }
}
