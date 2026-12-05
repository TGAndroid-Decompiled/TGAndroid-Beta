package defpackage;

import android.view.View;
public final class yj3 extends fo {
    public final byte b;
    public final rl3 c;

    public yj3(rl3 rl3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = rl3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = rl3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((rl3) obj).W4(f);
                return;
            default:
                rl3 rl3Var = this.c;
                rl3Var.J0 = f;
                ((View) obj).setTranslationY(rl3Var.K0 + f);
                rl3Var.b3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        rl3 rl3Var = this.c;
        switch (b) {
            case 0:
                rl3 rl3Var2 = (rl3) obj;
                return Float.valueOf(rl3Var.O);
            default:
                View view = (View) obj;
                return Float.valueOf(rl3Var.J0);
        }
    }
}
