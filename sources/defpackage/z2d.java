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
public final class z2d extends FrameLayout implements vsb {
    public final ImageView a;
    public final TextView b;
    public final qx0 c;
    public vl d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public z2d(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, uxe.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        aub.X(textView, ctb.G6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, uxe.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        qx0 qx0Var = new qx0((byte) 12, context, this);
        this.c = qx0Var;
        aub.X(qx0Var, ctb.y6, null);
        qx0Var.setTextSize(1, 13.0f);
        qx0Var.setMaxLines(1);
        qx0Var.setEllipsize(truncateAt);
        qx0Var.setPivotX(0.0f);
        addView(qx0Var, uxe.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231250);
        aub.s(imageView2, ctb.A6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, uxe.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(gl.M(64.0f), getHeight() - 1, getWidth(), getHeight(), ctb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                ctb.A1(ctb.p1(0.1f, ctb.w0(null, ctb.G6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
