package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;
public final class wj extends LinearLayout {
    public final byte a = 1;
    public boolean b;
    public final vv7 c;
    public final Object d;
    public final vv7 e;
    public final vv7 f;

    public wj(Context context, pk pkVar, vv7 vv7Var, po0 po0Var, qo0 qo0Var) {
        super(context);
        this.c = vv7Var;
        this.e = po0Var;
        this.f = qo0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        dd8.n(textPaint, pm.M(20.0f));
        textPaint.setColor(pkVar.a);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((po0) this.e).getRight() - pm.M(12.0f), (getHeight() / 2.0f) - pm.M(11.0f), (TextPaint) this.d);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        vv7 vv7Var = this.c;
        vv7 vv7Var2 = this.e;
        vv7 vv7Var3 = this.f;
        switch (b) {
            case 0:
                vv7 vv7Var4 = (vv7) this.d;
                this.b = true;
                Point point = pm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                vv7Var.setItemCount(i3);
                vv7Var4.setItemCount(i3);
                vv7Var2.setItemCount(i3);
                vv7Var3.setItemCount(i3);
                vv7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var4.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var2.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var3.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                qo0 qo0Var = (qo0) vv7Var3;
                po0 po0Var = (po0) vv7Var2;
                this.b = true;
                Point point2 = pm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                vv7Var.setItemCount(i3);
                po0Var.setItemCount(i3);
                qo0Var.setItemCount(i3);
                vv7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                po0Var.getLayoutParams().height = pm.M(42.0f) * i3;
                qo0Var.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    public wj(Context context, vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3, vv7 vv7Var4) {
        super(context);
        this.c = vv7Var;
        this.d = vv7Var2;
        this.e = vv7Var3;
        this.f = vv7Var4;
        this.b = false;
    }
}
