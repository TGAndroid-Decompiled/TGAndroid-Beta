package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w12 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public w12(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        int i = this.b;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                o22 o22Var = (o22) obj2;
                o22Var.v2.setAlpha(0.0f);
                o22Var.v2.setTranslationY(hm.L(78.0f) + i);
                z12 z12Var = o22Var.Y1;
                g22 g22Var = o22Var.v2;
                Float valueOf = Float.valueOf(1.0f);
                z12Var.getClass();
                z12Var.a(g22Var, valueOf);
                o22Var.U2.setAlpha(0.0f);
                qsa qsaVar = new qsa((Object) o22Var.w2, (zl4) qsa.p, 0.0f);
                qsaVar.m.a(0.75f);
                qsaVar.m.b(500.0f);
                qsaVar.b(new h20(this, (byte) 3));
                qsaVar.a(new x21(this, (vr0) obj, (byte) 2));
                o22Var.q3 = qsaVar;
                qsaVar.h();
                return;
            default:
                kq kqVar = (kq) obj2;
                ((u99) kqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                kqVar.c = null;
                return;
        }
    }
}
