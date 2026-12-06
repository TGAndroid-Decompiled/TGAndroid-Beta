package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
public final class x79 extends FrameLayout implements kvb {
    public final uc0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final ii2 e;
    private final Path f;
    public final Paint h;
    public final nvb n;
    public final int[] r;
    public boolean s;

    public x79(Context context, nvb nvbVar) {
        super(context);
        float f;
        float f2;
        float f3;
        float f4;
        this.a = new uc0((nvb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = nvbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        qwb.X(textView, svb.G6, nvbVar);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 16.0f);
        boolean z = fg6.a0;
        if (z) {
            f = 40.0f;
        } else {
            f = 78.0f;
        }
        if (z) {
            f2 = 78.0f;
        } else {
            f2 = 40.0f;
        }
        addView(textView, n0f.d(-1, -2.0f, 7, f, 10.33f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        qwb.X(textView2, svb.z6, nvbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = fg6.a0;
        if (z2) {
            f3 = 40.0f;
        } else {
            f3 = 78.0f;
        }
        if (z2) {
            f4 = 78.0f;
        } else {
            f4 = 40.0f;
        }
        addView(textView2, n0f.d(-1, -2.0f, 7, f3, 32.0f, f4, 0.0f));
        ii2 ii2Var = new ii2(21, nvbVar, getContext());
        this.e = ii2Var;
        ii2Var.b(-1, svb.d6, svb.k7);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(3);
        addView(ii2Var, n0f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (fg6.a0) {
            M = getMeasuredWidth() - ul.M(65.0f);
        } else {
            M = ul.M(9.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, ul.M(11.33f), ul.M(56.0f), ul.M(56.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint V0 = svb.V0("paintDivider", this.n);
            if (V0 == null) {
                V0 = svb.j0;
            }
            Paint paint = V0;
            float f3 = 78.0f;
            if (fg6.a0) {
                f = 0.0f;
            } else {
                f = 78.0f;
            }
            float M2 = ul.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!fg6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - ul.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float measuredWidth;
        int i3;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(78.0f) + (this.s ? 1 : 0), 1073741824));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(ul.O(1.66f));
        paint.setColor(svb.r1(0.85f, svb.w0(svb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (fg6.a0) {
            measuredWidth = ul.O(29.66f);
        } else {
            measuredWidth = getMeasuredWidth() - ul.O(24.33f);
        }
        this.f.moveTo(measuredWidth, measuredHeight - ul.O(5.66f));
        Path path = this.f;
        if (fg6.a0) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        path.lineTo((ul.O(5.33f) * i3) + measuredWidth, measuredHeight);
        this.f.lineTo(measuredWidth, ul.O(5.66f) + measuredHeight);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setColor(svb.r1(0.85f, svb.w0(svb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
