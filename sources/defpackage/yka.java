package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class yka extends ty8 {
    public final coa W;

    public yka(coa coaVar, e eVar, Context context, int i, long j, vsb vsbVar, wl0 wl0Var) {
        super(eVar, context, i, j, vsbVar, wl0Var);
        this.W = coaVar;
    }

    @Override
    public final void q(boolean z) {
        float f;
        float f2;
        coa coaVar = this.W;
        TextView textView = coaVar.t0;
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
        scaleX.scaleY(f3).withEndAction(new x78((byte) 13, this, z)).start();
        coaVar.G1(true);
        coaVar.Q0();
    }
}
