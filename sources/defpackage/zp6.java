package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class zp6 extends FrameLayout {
    public final sva a;
    public final sva b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final rxb h;

    public zp6(Context context, rxb rxbVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = rxbVar;
        sva svaVar = new sva(context);
        this.a = svaVar;
        xyb.W(svaVar, vxb.A6, rxbVar);
        svaVar.setTextSize(16);
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        svaVar.setGravity(i);
        addView(svaVar);
        sva svaVar2 = new sva(context);
        this.b = svaVar2;
        xyb.W(svaVar2, vxb.C6, rxbVar);
        svaVar2.setTextSize(16);
        svaVar2.setGravity(fi6.a0 ? 3 : 5);
        addView(svaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xyb.s(imageView, vxb.g6, rxbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        sva svaVar = this.a;
        rxb rxbVar = this.h;
        xyb.W(svaVar, i2, rxbVar);
        svaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        xyb.s(imageView, i, rxbVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = bm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return bm.M(56.0f);
    }

    public sva getTextView() {
        return this.a;
    }

    public sva getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint T0;
        if (this.d) {
            int i = this.e;
            rxb rxbVar = this.h;
            if (i != 0) {
                vxb.i0.setColor(vxb.u0(i, rxbVar));
            }
            float M = bm.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                T0 = vxb.i0;
            } else {
                T0 = vxb.T0(rxbVar);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth, measuredHeight2, T0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int M;
        int measuredWidth;
        int i6 = i4 - i2;
        int i7 = i3 - i;
        sva svaVar = this.b;
        int textHeight = (i6 - svaVar.getTextHeight()) / 2;
        if (fi6.a0) {
            i5 = bm.M(24.0f);
        } else {
            i5 = 0;
        }
        svaVar.layout(i5, textHeight, svaVar.getMeasuredWidth() + i5, svaVar.getMeasuredHeight() + textHeight);
        sva svaVar2 = this.a;
        int textHeight2 = (i6 - svaVar2.getTextHeight()) / 2;
        if (!fi6.a0) {
            M = bm.M(this.f);
        } else {
            M = bm.M(24.0f);
        }
        svaVar2.layout(M, textHeight2, svaVar2.getMeasuredWidth() + M, svaVar2.getMeasuredHeight() + textHeight2);
        int M2 = bm.M(9.0f);
        boolean z2 = fi6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = bm.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - bm.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(48.0f);
        this.b.measure(zs8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.a.measure(zs8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        setMeasuredDimension(size, getFullHeight() + (this.d ? 1 : 0));
    }

    public void setDividerColor(int i) {
        this.e = i;
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public void setTextLeft(int i) {
        this.f = i;
        requestLayout();
    }
}
