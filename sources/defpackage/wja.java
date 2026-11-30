package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class wja extends tx8 {
    public final yma W;

    public wja(yma ymaVar, e eVar, Context context, int i, long j, trb trbVar, ll0 ll0Var) {
        super(eVar, context, i, j, trbVar, ll0Var);
        this.W = ymaVar;
    }

    @Override
    public final void q(boolean z) {
        float f;
        float f2;
        yma ymaVar = this.W;
        TextView textView = ymaVar.t0;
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
        scaleX.scaleY(f3).withEndAction(new x68((byte) 13, this, z)).start();
        ymaVar.G1(true);
        ymaVar.Q0();
    }
}
