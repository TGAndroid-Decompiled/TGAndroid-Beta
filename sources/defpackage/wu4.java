package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class wu4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final dv4 e;

    public wu4(dv4 dv4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = dv4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        dv4 dv4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = pl4.z(f2, f3, f, f3);
                dv4Var.getClass();
                dv4Var.i.setX(z + (dv4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                dv4Var.l.setAlpha(f4);
                dv4Var.j.setAlpha(f4);
                return;
            default:
                float z2 = pl4.z(f2, f3, f, f3);
                dv4Var.getClass();
                dv4Var.i.setX(z2 + (dv4Var.f.getWidth() - i));
                dv4Var.l.setAlpha(f);
                dv4Var.j.setAlpha(f);
                return;
        }
    }
}
