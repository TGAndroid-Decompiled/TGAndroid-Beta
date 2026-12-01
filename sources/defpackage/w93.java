package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class w93 extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final ImageView c;
    public final TextView d;
    public boolean e;

    public w93(ga3 ga3Var, Context context) {
        super(context);
        int i;
        int i2;
        cub.h(etb.d6, null, this);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, vxe.d(28, 28.0f, i | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(2.0f);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(linearLayout, vxe.i(-1.0f, -2.0f, i2 | 16, 64.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        if (ue6.a0) {
            linearLayout2.setGravity(5);
        }
        linearLayout2.setWeightSum(2.0f);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        int i3 = etb.G6;
        cub.X(textView, i3, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        textView.setLines(1);
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131230874);
        cub.s(imageView2, i3, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setTranslationY(gl.M(1.0f));
        imageView2.setVisibility(8);
        if (ue6.a0) {
            linearLayout2.addView(imageView2, vxe.t(16, 16, 21, 3, 0, 0, 0));
            linearLayout2.addView(textView, vxe.r(-2, -2, 21));
        } else {
            linearLayout2.addView(textView, vxe.r(-2, -2, 16));
            linearLayout2.addView(imageView2, vxe.t(16, 16, 16, 3, 0, 0, 0));
        }
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        cub.X(textView2, etb.o6, null);
        textView2.setGravity(ue6.a0 ? 3 : 5);
        if (ue6.a0) {
            linearLayout.addView(textView2, vxe.r(-2, -2, 19));
            linearLayout.addView(linearLayout2, vxe.p(0, -2, 2.0f, 21));
            return;
        }
        linearLayout.addView(linearLayout2, vxe.p(0, -2, 2.0f, 16));
        linearLayout.addView(textView2, vxe.r(-2, -2, 21));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.e) {
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(64.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
                i = gl.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, etb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }
}
