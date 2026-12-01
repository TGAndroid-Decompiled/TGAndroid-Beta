package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class zs1 extends UndoView {
    public final byte k0 = 1;
    public final Object l0;

    public zs1(ov1 ov1Var, Activity activity, ov1 ov1Var2, atb atbVar) {
        super(activity, ov1Var2, true, atbVar);
        this.l0 = ov1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.k0) {
            case 0:
                ((ov1) this.l0).m6(characterStyle, false, null, null);
                return;
            default:
                return;
        }
    }

    @Override
    public final void invalidate() {
        switch (this.k0) {
            case 1:
                super.invalidate();
                ((ea5) this.l0).invalidate();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        float f;
        int i2;
        switch (this.k0) {
            case 0:
                ur1 ur1Var = ((ov1) this.l0).m2;
                if (ur1Var != null && (((i2 = ur1Var.U) == 1 || i2 == 3) && ur1Var.T)) {
                    f = gl.M(ur1Var.getStyleHeight());
                } else {
                    f = 0.0f;
                }
                setAdditionalTranslationY(f);
                super.k(j, i, obj, obj2, runnable, runnable2);
                return;
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                return;
        }
    }

    public zs1(ea5 ea5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.l0 = ea5Var;
    }
}
