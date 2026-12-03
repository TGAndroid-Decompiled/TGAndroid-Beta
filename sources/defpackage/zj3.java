package defpackage;

import android.view.View;
public final class zj3 extends fo {
    public final byte b;
    public final sl3 c;

    public zj3(sl3 sl3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = sl3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = sl3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((sl3) obj).W4(f);
                return;
            default:
                sl3 sl3Var = this.c;
                sl3Var.J0 = f;
                ((View) obj).setTranslationY(sl3Var.K0 + f);
                sl3Var.b3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        sl3 sl3Var = this.c;
        switch (b) {
            case 0:
                sl3 sl3Var2 = (sl3) obj;
                return Float.valueOf(sl3Var.O);
            default:
                View view = (View) obj;
                return Float.valueOf(sl3Var.J0);
        }
    }
}
