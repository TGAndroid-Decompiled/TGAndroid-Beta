package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class zg implements View.OnClickListener {
    public final byte a;
    public final ly0 b;

    public zg(ly0 ly0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        Integer num;
        byte b = this.a;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                ly0Var.dismiss();
                return;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = ly0Var.v0;
                if (!ly0Var.I) {
                    ly0Var.I = true;
                    AnimatorSet animatorSet = ly0Var.y0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        ly0Var.y0 = null;
                    }
                    ly0Var.z0 = (byte) 2;
                    ly0Var.y0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ly0Var.b, View.TRANSLATION_Y, Math.max(0, Math.min(pl.n, ly0Var.K())) + pl.M(10.0f) + ly0Var.L() + ly0Var.e);
                    ofFloat.addUpdateListener(new zx0(ly0Var, (byte) 5));
                    ly0Var.y0.playTogether(ofFloat, ObjectAnimator.ofInt(ly0Var.Y, go.d, 0));
                    AnimatorSet animatorSet2 = ly0Var.y0;
                    if (ly0Var.W == 4) {
                        j = 330;
                    } else {
                        j = 180;
                    }
                    animatorSet2.setDuration(j);
                    ly0Var.y0.setInterpolator(j63.g);
                    ly0Var.y0.addListener(new qn(ly0Var, intValue, (byte) 2));
                    rt7.e().k(101, 512);
                    ly0Var.y0.start();
                    if (ly0Var.W == 4 && (num = ly0Var.X) != null) {
                        int currentTextColor = ((fy0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((fy0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new zx0(ly0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        j63 j63Var = j63.f;
                        ofArgb.setInterpolator(j63Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new by0(ly0Var, intValue, (byte) 0));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(j63Var);
                        ofArgb2.start();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ly0Var.dismiss();
                return;
            case 3:
                ly0Var.dismiss();
                return;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    ly0Var.dismiss();
                    return;
                }
                return;
            case 5:
                ly0Var.dismiss();
                return;
            case 6:
                ly0Var.dismiss();
                return;
            case 7:
                ly0Var.dismiss();
                return;
            case 8:
                ly0Var.dismiss();
                return;
            default:
                ly0Var.dismiss();
                return;
        }
    }
}
