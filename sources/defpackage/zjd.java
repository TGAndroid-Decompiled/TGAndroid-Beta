package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class zjd extends FrameLayout implements w6c {
    public final ImageView a;
    public final TextView b;
    public final zz0 c;
    public rn d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public zjd(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, eff.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        f8c.X(textView, d7c.A6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, eff.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        zz0 zz0Var = new zz0((byte) 12, context, this);
        this.c = zz0Var;
        f8c.X(zz0Var, d7c.s6, null);
        zz0Var.setTextSize(1, 13.0f);
        zz0Var.setMaxLines(1);
        zz0Var.setEllipsize(truncateAt);
        zz0Var.setPivotX(0.0f);
        addView(zz0Var, eff.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231253);
        f8c.s(imageView2, d7c.u6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, eff.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(cn.M(64.0f), getHeight() - 1, getWidth(), getHeight(), d7c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                d7c.B1(d7c.q1(0.1f, d7c.v0(null, d7c.A6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
