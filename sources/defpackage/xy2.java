package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.PrivacyControlActivity;
public final class xy2 extends w3c {
    public final byte e0 = 1;
    public final Object f0;

    public xy2(zy2 zy2Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.f0 = zy2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = cn.M(21.0f);
                zy2 zy2Var = (zy2) obj;
                int measuredHeight = (getMeasuredHeight() - zy2Var.Y.getMeasuredHeight()) / 2;
                yg0 yg0Var = zy2Var.Y;
                yg0Var.layout(M, measuredHeight, yg0Var.getMeasuredWidth() + M, zy2Var.Y.getMeasuredHeight() + measuredHeight);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = cn.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((r39) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.A0.getMeasuredHeight()) / 2;
                yg0 yg0Var2 = privacyControlActivity.A0;
                yg0Var2.layout(M2, measuredHeight3, yg0Var2.getMeasuredWidth() + M2, privacyControlActivity.A0.getMeasuredHeight() + measuredHeight3);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                zy2 zy2Var = (zy2) obj;
                zy2Var.Y.measure(View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), 1073741824));
                zy2Var.Y.setRoundRadius(cn.M(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((r39) obj).d;
                privacyControlActivity.A0.measure(View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), 1073741824));
                privacyControlActivity.A0.setRoundRadius(cn.M(30.0f));
                return;
        }
    }

    public xy2(r39 r39Var, Activity activity) {
        super(activity);
        this.f0 = r39Var;
    }
}
