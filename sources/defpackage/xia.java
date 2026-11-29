package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class xia extends uw8 {
    public final zla W;

    public xia(zla zlaVar, e eVar, Context context, int i, long j, wqb wqbVar, lm0 lm0Var) {
        super(eVar, context, i, j, wqbVar, lm0Var);
        this.W = zlaVar;
    }

    @Override
    public final void q(boolean z) {
        float f;
        float f2;
        zla zlaVar = this.W;
        TextView textView = zlaVar.t0;
        textView.setVisibility(0);
        ViewPropertyAnimator animate = textView.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.4f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.4f;
        }
        scaleX.scaleY(f3).withEndAction(new z58((byte) 13, this, z)).start();
        zlaVar.G1(true);
        zlaVar.Q0();
    }
}
