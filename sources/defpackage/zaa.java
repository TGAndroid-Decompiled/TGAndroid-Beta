package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public class zaa extends FrameLayout implements tie {
    public int a;
    public final wie b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final ff0 f;
    public final Paint h;

    public zaa(Context context, wie wieVar) {
        super(context);
        int i;
        float f;
        float f2;
        this.h = new Paint(1);
        this.b = wieVar;
        TextView textView = new TextView(context);
        this.d = textView;
        vs8.w(textView, 1, 20.0f);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        int i2 = aje.d5;
        cke.X(textView, i2, wieVar);
        boolean z = ki6.a0;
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
        addView(textView, nqh.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ff0 ff0Var = new ff0(false);
        this.f = ff0Var;
        imageView.setImageDrawable(ff0Var);
        int u0 = aje.u0(i2, wieVar);
        this.a = u0;
        ff0Var.a(u0);
        ff0Var.b(aje.u0(i2, wieVar));
        ff0Var.k = 220.0f;
        addView(imageView, nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new fr8(this, (byte) 28));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = aje.u0(aje.X6, this.b);
        Paint paint = this.h;
        paint.setColor(u0);
        canvas.drawRect(0.0f, getHeight() - nm.i1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return nm.M(56.0f);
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
        boolean z2 = ki6.a0;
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
        this.d.setLayoutParams(nqh.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        ff0 ff0Var = this.f;
        if (ff0Var != null) {
            try {
                int u0 = aje.u0(aje.d5, this.b);
                if (u0 != this.a) {
                    this.a = u0;
                    ff0Var.a(u0);
                    ff0Var.b(u0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
