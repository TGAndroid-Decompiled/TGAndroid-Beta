package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class zp4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final gq4 e;

    public zp4(gq4 gq4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = gq4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        gq4 gq4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = ho4.z(f2, f3, f, f3);
                gq4Var.getClass();
                gq4Var.i.setX(z + (gq4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                gq4Var.l.setAlpha(f4);
                gq4Var.j.setAlpha(f4);
                return;
            default:
                float z2 = ho4.z(f2, f3, f, f3);
                gq4Var.getClass();
                gq4Var.i.setX(z2 + (gq4Var.f.getWidth() - i));
                gq4Var.l.setAlpha(f);
                gq4Var.j.setAlpha(f);
                return;
        }
    }
}
