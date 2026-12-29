package defpackage;

import android.app.Activity;
public final class xv7 extends m2f {
    public final yv7 x;

    public xv7(yv7 yv7Var, Activity activity, ule uleVar) {
        super(activity, uleVar);
        this.x = yv7Var;
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(yle.u0(yle.F6, this.x.getResourceProvider()));
    }
}
