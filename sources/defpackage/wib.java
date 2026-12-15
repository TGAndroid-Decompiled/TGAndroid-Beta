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
public final class wib extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final jo d;
    public final jo e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public wib(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        setWillNotDraw(false);
        paint.setColor(-16777216);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231133);
        imageView.setColorFilter(new PorterDuffColorFilter(-15033089, PorterDuff.Mode.SRC_IN));
        addView(imageView, l3f.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new vi2(bm.M(20.0f), bm.M(2.4f), -15033089));
        addView(imageView2, l3f.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.d = joVar;
        joVar.setTextColor(-15033089);
        joVar.setTextSize(bm.M(14.21f));
        joVar.setTypeface(bm.o());
        joVar.setEllipsizeByGradient(true);
        io drawable = joVar.getDrawable();
        Point point = bm.q;
        drawable.N = point.x;
        addView(joVar, l3f.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        jo joVar2 = new jo(context, false, false, false);
        this.e = joVar2;
        joVar2.setTextColor(-8355712);
        joVar2.setTextSize(bm.M(14.21f));
        joVar2.setEllipsizeByGradient(true);
        joVar2.getDrawable().N = point.x;
        addView(joVar2, l3f.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = joVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        th6 th6Var = new th6(bm.M(200.0f), joVar);
        th6Var.e = 0.8f;
        th6Var.a(gyb.p1(0.4f, textColor), gyb.p1(0.08f, textColor));
        spannableString.setSpan(th6Var, 0, spannableString.length(), 33);
        int textColor2 = joVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        th6 th6Var2 = new th6(bm.M(140.0f), joVar2);
        th6Var2.e = 0.8f;
        th6Var2.a(gyb.p1(0.4f, textColor2), gyb.p1(0.08f, textColor2));
        spannableString2.setSpan(th6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(2131231506);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(gyb.c0(436207615, 1, bm.M(18.0f)));
        addView(imageView3, l3f.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, getWidth(), bm.h1(), paint);
        canvas.drawRect(0.0f, getHeight() - bm.h1(), getWidth(), getHeight(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }
}
