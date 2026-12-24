package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class vw6 extends FrameLayout {
    public final p5b a;
    public final p5b b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final h8c h;

    public vw6(Context context, h8c h8cVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = h8cVar;
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        n9c.W(p5bVar, l8c.A6, h8cVar);
        p5bVar.setTextSize(16);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        p5bVar.setGravity(i);
        addView(p5bVar);
        p5b p5bVar2 = new p5b(context);
        this.b = p5bVar2;
        n9c.W(p5bVar2, l8c.C6, h8cVar);
        p5bVar2.setTextSize(16);
        p5bVar2.setGravity(xo6.a0 ? 3 : 5);
        addView(p5bVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView, l8c.g6, h8cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        p5b p5bVar = this.a;
        h8c h8cVar = this.h;
        n9c.W(p5bVar, i2, h8cVar);
        p5bVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        n9c.s(imageView, i, h8cVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = cn.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return cn.M(56.0f);
    }

    public p5b getTextView() {
        return this.a;
    }

    public p5b getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint V0;
        if (this.d) {
            int i = this.e;
            h8c h8cVar = this.h;
            if (i != 0) {
                l8c.i0.setColor(l8c.u0(i, h8cVar));
            }
            float M = cn.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                V0 = l8c.i0;
            } else {
                V0 = l8c.V0(h8cVar);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth, measuredHeight2, V0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int M;
        int measuredWidth;
        int i6 = i4 - i2;
        int i7 = i3 - i;
        p5b p5bVar = this.b;
        int textHeight = (i6 - p5bVar.getTextHeight()) / 2;
        if (xo6.a0) {
            i5 = cn.M(24.0f);
        } else {
            i5 = 0;
        }
        p5bVar.layout(i5, textHeight, p5bVar.getMeasuredWidth() + i5, p5bVar.getMeasuredHeight() + textHeight);
        p5b p5bVar2 = this.a;
        int textHeight2 = (i6 - p5bVar2.getTextHeight()) / 2;
        if (!xo6.a0) {
            M = cn.M(this.f);
        } else {
            M = cn.M(24.0f);
        }
        p5bVar2.layout(M, textHeight2, p5bVar2.getMeasuredWidth() + M, p5bVar2.getMeasuredHeight() + textHeight2);
        int M2 = cn.M(9.0f);
        boolean z2 = xo6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = cn.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - cn.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = cn.M(48.0f);
        this.b.measure(j19.g(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        this.a.measure(j19.g(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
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
