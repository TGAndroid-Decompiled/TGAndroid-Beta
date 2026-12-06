package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class w7a extends FrameLayout {
    public final TextView a;
    public final g99 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final r8a f;

    public w7a(r8a r8aVar, Context context, boolean z) {
        super(context);
        int i;
        this.f = r8aVar;
        LinearLayout j = to9.j(context, 0);
        if (z) {
            i = 3;
        } else {
            i = 17;
        }
        addView(j, n0f.e(-2, -2, i));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624313, 20, 20, null);
        int i2 = svb.Lf;
        nvb nvbVar = r8aVar.a1;
        qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.SRC_ATOP);
        j.addView((View) imageView, n0f.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        qwb.X(textView, i2, nvbVar);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, n0f.r(-2, -2, 17));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232104);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView2, svb.Nf, nvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, n0f.e(24, 24, 21));
    }

    public final void a(String str, boolean z) {
        this.a.setText(str);
        b(z);
    }

    public final void b(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = f;
        float M = (1.0f - this.d) * ul.M(-8.0f);
        g99 g99Var = this.b;
        g99Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * ul.M(-8.0f));
        g99Var.setAlpha(this.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(30.0f), 1073741824));
    }
}
