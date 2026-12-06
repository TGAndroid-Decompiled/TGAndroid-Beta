package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class yn1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yn1(gw1 gw1Var, int i, int i2, CharacterStyle characterStyle, qd2 qd2Var) {
        this.d = gw1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = qd2Var;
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
                gw1Var.uc = i;
                gw1Var.vc = b2;
                gw1Var.wc = (CharacterStyle) obj2;
                ((qd2) obj).invalidate();
                return;
            default:
                zyc zycVar = (zyc) obj;
                ul.e3(new azc((dzc) obj3, new yyc(((Context) obj2).getApplicationContext(), i, b2, zycVar), zycVar, (byte) 0));
                return;
        }
    }

    public yn1(dzc dzcVar, Context context, int i, int i2, zyc zycVar) {
        this.d = dzcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = zycVar;
    }
}
