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
public final class zfb extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final vn d;
    public final vn e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public zfb(Context context) {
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
        addView(imageView, j0f.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new ai2(pl.M(20.0f), pl.M(2.4f), -15033089));
        addView(imageView2, j0f.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        vn vnVar = new vn(context, false, false, false);
        this.d = vnVar;
        vnVar.setTextColor(-15033089);
        vnVar.setTextSize(pl.M(14.21f));
        vnVar.setTypeface(pl.o());
        vnVar.setEllipsizeByGradient(true);
        un drawable = vnVar.getDrawable();
        Point point = pl.q;
        drawable.N = point.x;
        addView(vnVar, j0f.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        vn vnVar2 = new vn(context, false, false, false);
        this.e = vnVar2;
        vnVar2.setTextColor(-8355712);
        vnVar2.setTextSize(pl.M(14.21f));
        vnVar2.setEllipsizeByGradient(true);
        vnVar2.getDrawable().N = point.x;
        addView(vnVar2, j0f.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = vnVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        jf6 jf6Var = new jf6(pl.M(200.0f), vnVar);
        jf6Var.e = 0.8f;
        jf6Var.a(lvb.p1(0.4f, textColor), lvb.p1(0.08f, textColor));
        spannableString.setSpan(jf6Var, 0, spannableString.length(), 33);
        int textColor2 = vnVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        jf6 jf6Var2 = new jf6(pl.M(140.0f), vnVar2);
        jf6Var2.e = 0.8f;
        jf6Var2.a(lvb.p1(0.4f, textColor2), lvb.p1(0.08f, textColor2));
        spannableString2.setSpan(jf6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(2131231506);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(lvb.f0(436207615, 1, pl.M(18.0f)));
        addView(imageView3, j0f.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, getWidth(), pl.g1(), paint);
        canvas.drawRect(0.0f, getHeight() - pl.g1(), getWidth(), getHeight(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
    }
}
