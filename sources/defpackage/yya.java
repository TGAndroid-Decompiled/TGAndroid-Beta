package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class yya extends o0b {
    public final s1b U;

    public yya(s1b s1bVar, Context context) {
        super(context);
        this.U = s1bVar;
    }

    @Override
    public final void setTranslationX(float f) {
        o0b o0bVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        s1b s1bVar = this.U;
        o0b[] o0bVarArr = s1bVar.b0;
        if (o0bVarArr[0] == this) {
            float f2 = translationX - f;
            ea5 ea5Var = s1bVar.W1;
            if (ea5Var != null) {
                float f3 = s1bVar.X1 + f2;
                s1bVar.X1 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    s1bVar.X1 = f3 - i2;
                    ea5Var.h(i2, 0);
                }
            }
        }
        if (s1bVar.Z0 && (o0bVar = o0bVarArr[0]) == this) {
            float abs = Math.abs(o0bVar.getTranslationX()) / o0bVarArr[0].getMeasuredWidth();
            s1bVar.m1(abs, o0bVarArr[1].y);
            if (s1bVar.q()) {
                byte b = s1bVar.o0;
                if (b == 2) {
                    s1bVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    s1bVar.f0 = abs;
                }
                s1bVar.P1(abs);
                float V = s1bVar.V(abs);
                s1bVar.g0 = V;
                ImageView imageView = s1bVar.i0;
                if (V != 0.0f && s1bVar.q() && !s1bVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                s1bVar.f0 = 0.0f;
            }
            s1bVar.L1(false);
        }
        s1bVar.C();
        cq3 cq3Var = s1bVar.G0;
        if (cq3Var != null) {
            cq3Var.setTranslationY(s1bVar.B1);
        }
    }
}
