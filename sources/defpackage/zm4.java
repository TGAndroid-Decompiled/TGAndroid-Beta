package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class zm4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final gn4 e;

    public zm4(gn4 gn4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = gn4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        gn4 gn4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = me4.A(f2, f3, f, f3);
                gn4Var.getClass();
                gn4Var.i.setX(A + (gn4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                gn4Var.l.setAlpha(f4);
                gn4Var.j.setAlpha(f4);
                return;
            default:
                float A2 = me4.A(f2, f3, f, f3);
                gn4Var.getClass();
                gn4Var.i.setX(A2 + (gn4Var.f.getWidth() - i));
                gn4Var.l.setAlpha(f);
                gn4Var.j.setAlpha(f);
                return;
        }
    }
}
