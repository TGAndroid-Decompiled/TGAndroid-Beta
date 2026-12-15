package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class y43 extends FrameLayout {
    public final vva a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public y43(int i, yxb yxbVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        vva vvaVar = new vva(context);
        this.a = vvaVar;
        vvaVar.setTextSize(16);
        if (hi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        vvaVar.setGravity(i2);
        int i3 = cyb.i6;
        ezb.W(vvaVar, i3, yxbVar);
        vvaVar.setTag(Integer.valueOf(i3));
        addView(vvaVar);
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
            canvas.drawLine(bm.M(this.d), getMeasuredHeight() - 1, bm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), cyb.h0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        vva vvaVar = this.a;
        int textHeight = ((i4 - i2) - vvaVar.getTextHeight()) / 2;
        boolean z2 = hi6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - vvaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - bm.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = bm.M(f);
        }
        vvaVar.layout(M, textHeight, vvaVar.getMeasuredWidth() + M, vvaVar.getMeasuredHeight() + textHeight);
        if (!hi6.a0) {
            measuredWidth = (bm.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - bm.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = bm.a;
        this.a.measure(ct8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}
