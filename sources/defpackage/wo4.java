package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class wo4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final dp4 e;

    public wo4(dp4 dp4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = dp4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        dp4 dp4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = en4.z(f2, f3, f, f3);
                dp4Var.getClass();
                dp4Var.i.setX(z + (dp4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                dp4Var.l.setAlpha(f4);
                dp4Var.j.setAlpha(f4);
                return;
            default:
                float z2 = en4.z(f2, f3, f, f3);
                dp4Var.getClass();
                dp4Var.i.setX(z2 + (dp4Var.f.getWidth() - i));
                dp4Var.l.setAlpha(f);
                dp4Var.j.setAlpha(f);
                return;
        }
    }
}
