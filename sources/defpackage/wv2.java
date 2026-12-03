package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.PrivacyControlActivity;
public final class wv2 extends pqb {
    public final byte a0 = 1;
    public final Object b0;

    public wv2(yv2 yv2Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.b0 = yv2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = ol.M(21.0f);
                yv2 yv2Var = (yv2) obj;
                int measuredHeight = (getMeasuredHeight() - yv2Var.V.getMeasuredHeight()) / 2;
                af0 af0Var = yv2Var.V;
                af0Var.layout(M, measuredHeight, af0Var.getMeasuredWidth() + M, yv2Var.V.getMeasuredHeight() + measuredHeight);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = ol.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((ts8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                af0 af0Var2 = privacyControlActivity.x0;
                af0Var2.layout(M2, measuredHeight3, af0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                yv2 yv2Var = (yv2) obj;
                yv2Var.V.measure(View.MeasureSpec.makeMeasureSpec(ol.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(30.0f), 1073741824));
                yv2Var.V.setRoundRadius(ol.M(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((ts8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(ol.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(30.0f), 1073741824));
                privacyControlActivity.x0.setRoundRadius(ol.M(30.0f));
                return;
        }
    }

    public wv2(ts8 ts8Var, Activity activity) {
        super(activity);
        this.b0 = ts8Var;
    }
}
