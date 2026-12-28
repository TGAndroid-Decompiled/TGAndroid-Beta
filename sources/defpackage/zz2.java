package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class zz2 extends View {
    public final yz2 a;

    public zz2(Context context, wie wieVar) {
        super(context);
        setVisibility(8);
        yz2 yz2Var = new yz2(wieVar, this, true);
        this.a = yz2Var;
        yz2Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        yz2 yz2Var = this.a;
        float f = yz2Var.k;
        if (f != 1.0f && ((i = yz2Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (yz2Var.g != 0) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.a(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.d(getMeasuredHeight(), getMeasuredWidth());
    }

    public void setGravity(int i) {
        this.a.y = i;
    }

    public void setReverse(boolean z) {
        this.a.B = z;
    }
}
