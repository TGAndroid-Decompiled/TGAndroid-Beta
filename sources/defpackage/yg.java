package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class yg implements View.OnClickListener {
    public final byte a;
    public final ky0 b;

    public yg(ky0 ky0Var, byte b) {
        this.a = b;
        this.b = ky0Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        Integer num;
        byte b = this.a;
        ky0 ky0Var = this.b;
        switch (b) {
            case 0:
                ky0Var.dismiss();
                return;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = ky0Var.v0;
                if (!ky0Var.I) {
                    ky0Var.I = true;
                    AnimatorSet animatorSet = ky0Var.y0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        ky0Var.y0 = null;
                    }
                    ky0Var.z0 = (byte) 2;
                    ky0Var.y0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ky0Var.b, View.TRANSLATION_Y, Math.max(0, Math.min(ol.n, ky0Var.K())) + ol.M(10.0f) + ky0Var.L() + ky0Var.e);
                    ofFloat.addUpdateListener(new yx0(ky0Var, (byte) 5));
                    ky0Var.y0.playTogether(ofFloat, ObjectAnimator.ofInt(ky0Var.Y, fo.d, 0));
                    AnimatorSet animatorSet2 = ky0Var.y0;
                    if (ky0Var.W == 4) {
                        j = 330;
                    } else {
                        j = 180;
                    }
                    animatorSet2.setDuration(j);
                    ky0Var.y0.setInterpolator(j63.g);
                    ky0Var.y0.addListener(new pn(ky0Var, intValue, (byte) 2));
                    ds7.e().k(99, 512);
                    ky0Var.y0.start();
                    if (ky0Var.W == 4 && (num = ky0Var.X) != null) {
                        int currentTextColor = ((ey0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((ey0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new yx0(ky0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        j63 j63Var = j63.f;
                        ofArgb.setInterpolator(j63Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new ay0(ky0Var, intValue, (byte) 0));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(j63Var);
                        ofArgb2.start();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ky0Var.dismiss();
                return;
            case 3:
                ky0Var.dismiss();
                return;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    ky0Var.dismiss();
                    return;
                }
                return;
            case 5:
                ky0Var.dismiss();
                return;
            case 6:
                ky0Var.dismiss();
                return;
            case 7:
                ky0Var.dismiss();
                return;
            case 8:
                ky0Var.dismiss();
                return;
            default:
                ky0Var.dismiss();
                return;
        }
    }
}
