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
public final class z3d extends FrameLayout implements ptb {
    public final ImageView a;
    public final TextView b;
    public final cy0 c;
    public dm d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public z3d(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, tye.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        vub.X(textView, xtb.G6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, tye.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        cy0 cy0Var = new cy0((byte) 12, context, this);
        this.c = cy0Var;
        vub.X(cy0Var, xtb.y6, null);
        cy0Var.setTextSize(1, 13.0f);
        cy0Var.setMaxLines(1);
        cy0Var.setEllipsize(truncateAt);
        cy0Var.setPivotX(0.0f);
        addView(cy0Var, tye.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231250);
        vub.s(imageView2, xtb.A6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, tye.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(ol.M(64.0f), getHeight() - 1, getWidth(), getHeight(), xtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                xtb.A1(xtb.p1(0.1f, xtb.w0(null, xtb.G6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
