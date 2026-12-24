package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class yu4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final fv4 e;

    public yu4(fv4 fv4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = fv4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        fv4 fv4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = rl4.z(f2, f3, f, f3);
                fv4Var.getClass();
                fv4Var.i.setX(z + (fv4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                fv4Var.l.setAlpha(f4);
                fv4Var.j.setAlpha(f4);
                return;
            default:
                float z2 = rl4.z(f2, f3, f, f3);
                fv4Var.getClass();
                fv4Var.i.setX(z2 + (fv4Var.f.getWidth() - i));
                fv4Var.l.setAlpha(f);
                fv4Var.j.setAlpha(f);
                return;
        }
    }
}
