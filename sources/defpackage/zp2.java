package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
public final class zp2 extends ScrollView {
    public final LinearLayout a;
    public final jq2 b;

    public zp2(jq2 jq2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = jq2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + cm.M(1.0f);
        int M = cm.M(36.0f);
        RectF rectF = cm.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, cm.M(4.0f) + y);
        j6c.q0.setColor(-10790053);
        canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.k1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - cm.M(24.0f)) * 0.8333333f) + cm.M(88.0f));
    }
}
