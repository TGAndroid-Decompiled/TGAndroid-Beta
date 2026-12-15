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
public final class x99 extends FrameLayout implements vxb {
    public final ad0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final yi2 e;
    private final Path f;
    public final Paint h;
    public final yxb n;
    public final int[] r;
    public boolean s;

    public x99(Context context, yxb yxbVar) {
        super(context);
        float f;
        float f2;
        float f3;
        float f4;
        this.a = new ad0((yxb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = yxbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        ezb.X(textView, cyb.A6, yxbVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = hi6.a0;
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
        addView(textView, h3f.d(-1, -2.0f, 7, f, 10.33f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        ezb.X(textView2, cyb.t6, yxbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = hi6.a0;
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
        addView(textView2, h3f.d(-1, -2.0f, 7, f3, 32.0f, f4, 0.0f));
        yi2 yi2Var = new yi2(21, yxbVar, getContext());
        this.e = yi2Var;
        yi2Var.b(-1, cyb.X5, cyb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, h3f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (hi6.a0) {
            M = getMeasuredWidth() - bm.M(65.0f);
        } else {
            M = bm.M(9.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, bm.M(11.33f), bm.M(56.0f), bm.M(56.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint T0 = cyb.T0(this.n);
            if (T0 == null) {
                T0 = cyb.h0;
            }
            Paint paint = T0;
            float f3 = 78.0f;
            if (hi6.a0) {
                f = 0.0f;
            } else {
                f = 78.0f;
            }
            float M2 = bm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!hi6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - bm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float measuredWidth;
        int i3;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f) + (this.s ? 1 : 0), 1073741824));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(bm.O(1.66f));
        paint.setColor(cyb.p1(0.85f, cyb.u0(cyb.t6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (hi6.a0) {
            measuredWidth = bm.O(29.66f);
        } else {
            measuredWidth = getMeasuredWidth() - bm.O(24.33f);
        }
        this.f.moveTo(measuredWidth, measuredHeight - bm.O(5.66f));
        Path path = this.f;
        if (hi6.a0) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        path.lineTo((bm.O(5.33f) * i3) + measuredWidth, measuredHeight);
        this.f.lineTo(measuredWidth, bm.O(5.66f) + measuredHeight);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setColor(cyb.p1(0.85f, cyb.u0(cyb.t6, this.n)));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
