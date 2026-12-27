package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class y63 extends FrameLayout {
    public final i5b a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public y63(int i, krd krdVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        i5bVar.setTextSize(16);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        i5bVar.setGravity(i2);
        int i3 = ord.i6;
        qsd.W(i5bVar, i3, krdVar);
        i5bVar.setTag(Integer.valueOf(i3));
        addView(i5bVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.c) {
            canvas.drawLine(an.M(this.d), getMeasuredHeight() - 1, an.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), ord.h0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        i5b i5bVar = this.a;
        int textHeight = ((i4 - i2) - i5bVar.getTextHeight()) / 2;
        boolean z2 = qo6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - i5bVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - an.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = an.M(f);
        }
        i5bVar.layout(M, textHeight, i5bVar.getMeasuredWidth() + M, i5bVar.getMeasuredHeight() + textHeight);
        if (!qo6.a0) {
            measuredWidth = (an.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - an.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = an.a;
        this.a.measure(g19.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
        setMeasuredDimension(size, an.M(50.0f));
    }
}
