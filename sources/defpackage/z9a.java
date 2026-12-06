package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public class z9a extends FrameLayout implements kvb {
    public int a;
    public final nvb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final je0 f;
    public final Paint h;

    public z9a(Context context, nvb nvbVar) {
        super(context);
        int i;
        float f;
        float f2;
        this.h = new Paint(1);
        this.b = nvbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        er8.v(textView, 1, 20.0f);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        int i2 = svb.j5;
        qwb.X(textView, i2, nvbVar);
        boolean z = fg6.a0;
        if (z) {
            f = 16.0f;
        } else {
            f = 53.0f;
        }
        if (z) {
            f2 = 53.0f;
        } else {
            f2 = 16.0f;
        }
        addView(textView, n0f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        je0 je0Var = new je0(false);
        this.f = je0Var;
        imageView.setImageDrawable(je0Var);
        int w0 = svb.w0(i2, nvbVar);
        this.a = w0;
        je0Var.a(w0);
        je0Var.b(svb.w0(i2, nvbVar));
        je0Var.k = 220.0f;
        addView(imageView, n0f.d(24, 24.0f, (fg6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new gu8(this, (byte) 22));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int w0 = svb.w0(svb.d7, this.b);
        Paint paint = this.h;
        paint.setColor(w0);
        canvas.drawRect(0.0f, getHeight() - ul.g1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return ul.M(56.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeaderHeight(), 1073741824));
    }

    public void setBackImage(int i) {
        this.c.setImageResource(i);
    }

    public void setCloseImageVisible(boolean z) {
        int i;
        float f;
        float f2;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.c.setVisibility(i);
        boolean z2 = fg6.a0;
        if (!z2 && z) {
            f = 53.0f;
        } else {
            f = 22.0f;
        }
        if (z2 && z) {
            f2 = 53.0f;
        } else {
            f2 = 22.0f;
        }
        this.d.setLayoutParams(n0f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        je0 je0Var = this.f;
        if (je0Var != null) {
            try {
                int w0 = svb.w0(svb.j5, this.b);
                if (w0 != this.a) {
                    this.a = w0;
                    je0Var.a(w0);
                    je0Var.b(w0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
