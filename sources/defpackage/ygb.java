package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ygb extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final vo d;
    public final vo e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public ygb(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        setWillNotDraw(false);
        paint.setColor(-16777216);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231134);
        imageView.setColorFilter(new PorterDuffColorFilter(-15033089, PorterDuff.Mode.SRC_IN));
        addView(imageView, nqh.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new gi2(nm.M(20.0f), nm.M(2.4f), -15033089));
        addView(imageView2, nqh.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        vo voVar = new vo(context, false, false, false);
        this.d = voVar;
        voVar.setTextColor(-15033089);
        voVar.setTextSize(nm.M(14.21f));
        voVar.setTypeface(nm.o());
        voVar.setEllipsizeByGradient(true);
        uo drawable = voVar.getDrawable();
        Point point = nm.q;
        drawable.N = point.x;
        addView(voVar, nqh.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        vo voVar2 = new vo(context, false, false, false);
        this.e = voVar2;
        voVar2.setTextColor(-8355712);
        voVar2.setTextSize(nm.M(14.21f));
        voVar2.setEllipsizeByGradient(true);
        voVar2.getDrawable().N = point.x;
        addView(voVar2, nqh.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = voVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        th6 th6Var = new th6(nm.M(200.0f), voVar);
        th6Var.e = 0.8f;
        th6Var.a(aje.q1(0.4f, textColor), aje.q1(0.08f, textColor));
        spannableString.setSpan(th6Var, 0, spannableString.length(), 33);
        int textColor2 = voVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        th6 th6Var2 = new th6(nm.M(140.0f), voVar2);
        th6Var2.e = 0.8f;
        th6Var2.a(aje.q1(0.4f, textColor2), aje.q1(0.08f, textColor2));
        spannableString2.setSpan(th6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(2131231509);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(aje.d0(436207615, 1, nm.M(18.0f)));
        addView(imageView3, nqh.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, getWidth(), nm.i1(), paint);
        canvas.drawRect(0.0f, getHeight() - nm.i1(), getWidth(), getHeight(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }
}
