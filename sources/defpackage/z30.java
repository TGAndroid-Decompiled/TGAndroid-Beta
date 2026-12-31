package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class z30 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public z30(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        h2a h2aVar;
        t43 t43Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                wf0 wf0Var = (wf0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wf0Var.setScaleX(floatValue);
                wf0Var.setScaleY(floatValue);
                if (!z) {
                    wf0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    return;
                }
                return;
            case 1:
                ld0 ld0Var = (ld0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ld0Var.w0(false, floatValue2);
                if (z) {
                    cd0 cd0Var = ld0Var.a;
                    cd0Var.x = floatValue2;
                    cd0Var.invalidate();
                    return;
                }
                return;
            case 2:
                hc2 hc2Var = (hc2) obj;
                hc2Var.fc = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hc2Var.invalidate();
                if (z && hc2Var.getParent() != null) {
                    ((View) hc2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                n53 n53Var = (n53) obj;
                n53Var.y = null;
                n53Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n53Var.k();
                n53Var.l();
                n53Var.n.setCustomEmojiEnterProgress(Utilities.i(n53Var.j, 1.0f, 0.0f));
                n53Var.a.invalidate();
                n53Var.m.invalidateOutline();
                if (n53Var.x) {
                    n53Var.j(z, n53Var.j);
                    return;
                }
                return;
            case 4:
                h26 h26Var = (h26) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h26Var.e = floatValue3;
                if (!z) {
                    h26Var.c.setAlpha(1.0f - floatValue3);
                }
                h26Var.b.invalidate();
                return;
            case 5:
                y67 y67Var = (y67) obj;
                y67Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y67Var.invalidate();
                if (z) {
                    y67Var.requestLayout();
                    return;
                }
                return;
            case 6:
                w97 w97Var = (w97) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w97Var.H = floatValue4;
                w97Var.K.setAlpha(floatValue4);
                w97Var.N.setAlpha(w97Var.H);
                if (!z && (viewGroup = w97Var.c0) != null) {
                    viewGroup.setAlpha(w97Var.H);
                }
                w97Var.I.invalidate();
                w97Var.J.invalidate();
                return;
            case 7:
                e38 e38Var = (e38) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e38Var.e = floatValue5;
                if (!z) {
                    e38Var.c.setAlpha(1.0f - floatValue5);
                }
                e38Var.b.invalidate();
                return;
            case 8:
                i2a i2aVar = (i2a) obj;
                i2aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i2aVar.b.invalidate();
                i2aVar.c.invalidate();
                if (i2aVar.W) {
                    i2aVar.R.invalidate();
                }
                i2aVar.e();
                TextView textView = i2aVar.H;
                if (textView != null) {
                    textView.setAlpha(i2aVar.s);
                }
                if (!i2aVar.W && (h2aVar = i2aVar.R) != null && h2aVar.getSeekBarWaveform() != null) {
                    y2a seekBarWaveform = i2aVar.R.getSeekBarWaveform();
                    if (z) {
                        t43Var = t43.g;
                    } else {
                        t43Var = t43.i;
                    }
                    seekBarWaveform.L = t43Var.getInterpolation(Utilities.i(i2aVar.s * 1.25f, 1.0f, 0.0f));
                    hc2 hc2Var2 = seekBarWaveform.n;
                    if (hc2Var2 != null) {
                        hc2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                tab tabVar = (tab) obj;
                tabVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tabVar.invalidate();
                if (z) {
                    tabVar.requestLayout();
                    return;
                }
                return;
            case 10:
                bte bteVar = (bte) obj;
                bteVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lte lteVar = bteVar.C;
                if (lteVar != null) {
                    lteVar.invalidate();
                }
                hte hteVar = bteVar.W;
                if (hteVar != null && ((hc2) hteVar).getCurrentMessagesGroup() == null && z) {
                    ((hc2) bteVar.W).setSelectedBackgroundProgress(1.0f - bteVar.U);
                    return;
                }
                return;
            default:
                kvf kvfVar = (kvf) obj;
                TextView[] textViewArr = kvfVar.h;
                kvfVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kvfVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - kvfVar.s);
                    textViewArr[0].setScaleX(1.0f - kvfVar.s);
                    textViewArr[0].setScaleY(1.0f - kvfVar.s);
                    textViewArr[1].setAlpha(kvfVar.s);
                    textViewArr[1].setScaleX(kvfVar.s);
                    textViewArr[1].setScaleY(kvfVar.s);
                    return;
                }
                return;
        }
    }
}
