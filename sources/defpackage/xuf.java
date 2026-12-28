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
public final class xuf extends FrameLayout implements tie {
    public final ImageView a;
    public final TextView b;
    public final vy0 c;
    public cn d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public xuf(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, nqh.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        cke.X(textView, aje.A6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, nqh.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        vy0 vy0Var = new vy0((byte) 12, context, this);
        this.c = vy0Var;
        cke.X(vy0Var, aje.s6, null);
        vy0Var.setTextSize(1, 13.0f);
        vy0Var.setMaxLines(1);
        vy0Var.setEllipsize(truncateAt);
        vy0Var.setPivotX(0.0f);
        addView(vy0Var, nqh.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231253);
        cke.s(imageView2, aje.u6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, nqh.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(nm.M(64.0f), getHeight() - 1, getWidth(), getHeight(), aje.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                aje.B1(aje.q1(0.1f, aje.v0(null, aje.A6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
