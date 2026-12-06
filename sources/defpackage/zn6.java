package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class zn6 extends FrameLayout {
    public final tta a;
    public final tta b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final nvb h;

    public zn6(Context context, nvb nvbVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = nvbVar;
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        qwb.W(ttaVar, svb.G6, nvbVar);
        ttaVar.setTextSize(16);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ttaVar.setGravity(i);
        addView(ttaVar);
        tta ttaVar2 = new tta(context);
        this.b = ttaVar2;
        qwb.W(ttaVar2, svb.I6, nvbVar);
        ttaVar2.setTextSize(16);
        ttaVar2.setGravity(fg6.a0 ? 3 : 5);
        addView(ttaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView, svb.m6, nvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        tta ttaVar = this.a;
        nvb nvbVar = this.h;
        qwb.W(ttaVar, i2, nvbVar);
        ttaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        qwb.s(imageView, i, nvbVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = ul.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return ul.M(56.0f);
    }

    public tta getTextView() {
        return this.a;
    }

    public tta getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint V0;
        if (this.d) {
            int i = this.e;
            nvb nvbVar = this.h;
            if (i != 0) {
                svb.k0.setColor(svb.w0(i, nvbVar));
            }
            float M = ul.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                V0 = svb.k0;
            } else {
                V0 = svb.V0("paintDivider", nvbVar);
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
        tta ttaVar = this.b;
        int textHeight = (i6 - ttaVar.getTextHeight()) / 2;
        if (fg6.a0) {
            i5 = ul.M(24.0f);
        } else {
            i5 = 0;
        }
        ttaVar.layout(i5, textHeight, ttaVar.getMeasuredWidth() + i5, ttaVar.getMeasuredHeight() + textHeight);
        tta ttaVar2 = this.a;
        int textHeight2 = (i6 - ttaVar2.getTextHeight()) / 2;
        if (!fg6.a0) {
            M = ul.M(this.f);
        } else {
            M = ul.M(24.0f);
        }
        ttaVar2.layout(M, textHeight2, ttaVar2.getMeasuredWidth() + M, ttaVar2.getMeasuredHeight() + textHeight2);
        int M2 = ul.M(9.0f);
        boolean z2 = fg6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = ul.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - ul.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = ul.M(48.0f);
        this.b.measure(er8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), 1073741824));
        this.a.measure(er8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), 1073741824));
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
