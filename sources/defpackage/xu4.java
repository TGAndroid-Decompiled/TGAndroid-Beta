package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;
public final class xu4 extends Animation {
    public final byte a;
    public final int b;
    public final int c;
    public final float d;
    public final fv4 e;

    public xu4(fv4 fv4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = fv4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        fv4 fv4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = fv4Var.f;
                fv4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (fv4Var.M) {
                    RelativeLayout relativeLayout2 = fv4Var.f;
                    relativeLayout2.setY(f2 - relativeLayout2.getHeight());
                    fv4Var.g();
                    return;
                }
                return;
            case 1:
                RelativeLayout relativeLayout3 = fv4Var.f;
                fv4.l(relativeLayout3, ((int) (f * (i2 - i))) + i, relativeLayout3.getLayoutParams().height);
                RelativeLayout relativeLayout4 = fv4Var.f;
                relativeLayout4.setX(f2 - relativeLayout4.getWidth());
                fv4Var.g.setX(relativeLayout4.getWidth() - i);
                fv4Var.h.setX(relativeLayout4.getWidth() - i2);
                return;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout5 = fv4Var.f;
                fv4.l(relativeLayout5, relativeLayout5.getLayoutParams().width, i4 + i);
                if (fv4Var.M) {
                    RelativeLayout relativeLayout6 = fv4Var.f;
                    relativeLayout6.setY(f2 - (relativeLayout6.getHeight() - i));
                    fv4Var.g();
                    return;
                }
                return;
            default:
                RelativeLayout relativeLayout7 = fv4Var.f;
                fv4.l(relativeLayout7, ((int) (f * (i2 - i))) + i, relativeLayout7.getLayoutParams().height);
                RelativeLayout relativeLayout8 = fv4Var.f;
                relativeLayout8.setX(f2 - relativeLayout8.getWidth());
                fv4Var.g.setX(relativeLayout8.getWidth() - i2);
                fv4Var.h.setX(relativeLayout8.getWidth() - i);
                return;
        }
    }

    public xu4(fv4 fv4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = fv4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
