package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class zl4 extends FrameLayout implements tie {
    public ValueAnimator H;
    public boolean I;
    public final sn J;
    public final Paint K;
    public final FiltersSetupActivity L;
    public final hua a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final yl4 n;
    public boolean r;
    public final qh6 s;
    public boolean w;
    public float x;
    public ni7 y;

    public zl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        wie wieVar;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        float f3;
        float f4;
        int i7;
        float f5;
        float f6;
        int i8;
        this.L = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.J = new sn(this, 0L, 420L, h63.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231637);
        int i9 = aje.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView, i9, null, mode);
        imageView.setContentDescription(ki6.M0(2131750628, null));
        imageView.setClickable(true);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, nqh.d(48, 48.0f, i | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(view, nqh.d(20, 20.0f, i2 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        hua huaVar = new hua(context);
        this.a = huaVar;
        huaVar.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        cke.W(huaVar, aje.A6, null);
        huaVar.setTextSize(16);
        huaVar.setMaxLines(1);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        huaVar.setGravity(i3 | 16);
        Drawable drawable = getContext().getDrawable(2131232505);
        cke.x(this, drawable, i9, null, mode);
        huaVar.i(drawable);
        int i10 = aje.xi;
        wieVar = ((e) filtersSetupActivity).resourceProvider;
        huaVar.setEmojiColor(aje.u0(i10, wieVar));
        boolean z = ki6.a0;
        if (z) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i11 = i4 | 48;
        if (z) {
            f = 80.0f;
        } else {
            f = 64.0f;
        }
        if (z) {
            f2 = 64.0f;
        } else {
            f2 = 80.0f;
        }
        addView(huaVar, nqh.d(-1, -2.0f, i11, f, 10.0f, f2, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        cke.X(textView, aje.t6, null);
        textView.setTextSize(1, 13.0f);
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView.setGravity(i5);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = ki6.a0;
        if (z2) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i12 = i6 | 48;
        if (z2) {
            f3 = 80.0f;
        } else {
            f3 = 64.0f;
        }
        if (z2) {
            f4 = 64.0f;
        } else {
            f4 = 80.0f;
        }
        addView(textView, nqh.d(-2, -2.0f, i12, f3, 35.0f, f4, 0.0f));
        textView.setVisibility(8);
        qh6 qh6Var = new qh6();
        this.s = qh6Var;
        qh6Var.D = true;
        qh6Var.t = 2.0f;
        int i13 = aje.c6;
        int v0 = aje.v0(null, i13, false);
        qh6Var.h(aje.q1(0.4f, v0), aje.q1(1.0f, v0), aje.q1(0.9f, v0), aje.q1(1.7f, v0));
        int M = nm.M(1.0f);
        qh6Var.x.setStrokeWidth(M);
        qh6Var.k(40.0f);
        yl4 yl4Var = new yl4(this, context, M, (byte) 0);
        this.n = yl4Var;
        qh6Var.setCallback(yl4Var);
        yl4Var.setFocusable(false);
        yl4Var.setScaleType(scaleType);
        wu9 d0 = aje.d0(v0, 1, -1);
        yje M2 = cke.M(i13);
        yl4Var.setBackground(d0);
        cke.j(yl4Var, d0, null, M2, null);
        cke.s(yl4Var, i9, null, mode);
        yl4Var.setContentDescription(ki6.M0(2131750627, null));
        yl4Var.setVisibility(8);
        yl4Var.setImageResource(2131232222);
        cke.s(yl4Var, i9, null, mode);
        boolean z3 = ki6.a0;
        if (z3) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        int i14 = i7 | 16;
        if (z3) {
            f5 = 52.0f;
        } else {
            f5 = 6.0f;
        }
        if (z3) {
            f6 = 6.0f;
        } else {
            f6 = 52.0f;
        }
        addView(yl4Var, nqh.d(40, 40.0f, i14, f5, 0.0f, f6, 0.0f));
        yl4Var.setOnClickListener(new th3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        wu9 d02 = aje.d0(aje.v0(null, i13, false), 1, -1);
        yje M3 = cke.M(i13);
        imageView2.setBackground(d02);
        cke.j(imageView2, d02, null, M3, null);
        cke.s(imageView2, i9, null, mode);
        imageView2.setImageResource(2131232056);
        imageView2.setContentDescription(ki6.M0(2131754834, null));
        if (ki6.a0) {
            i8 = 3;
        } else {
            i8 = 5;
        }
        addView(imageView2, nqh.d(40, 40.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ni7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.J.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        float e = this.J.e(this.I);
        int i = 0;
        if (e > 0.0f) {
            int v0 = aje.v0(null, aje.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(nm.M(12.0f) * e, 0.0f, nm.M(3.0f), aje.q1(e, 301989888));
            float M2 = nm.M(8.0f) * e;
            float M3 = nm.M(12.0f) * e;
            canvas.drawRoundRect(M2, 0.0f, getWidth() - M2, getHeight(), M3, M3, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = aje.h0.getAlpha();
            aje.h0.setAlpha((int) ((1.0f - e) * alpha));
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(62.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = nm.M(62.0f);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, aje.h0);
            aje.h0.setAlpha(alpha);
        }
        ni7 ni7Var = this.y;
        if (ni7Var != null) {
            boolean z = ni7Var.p;
            float f = this.x;
            if (z) {
                if (f != 1.0f) {
                    this.x = f + 0.10666667f;
                    invalidate();
                }
            } else if (f != 0.0f) {
                this.x = f - 0.10666667f;
                invalidate();
            }
        }
        float i2 = Utilities.i(this.x, 1.0f, 0.0f);
        this.x = i2;
        hua huaVar = this.a;
        huaVar.setRightDrawableScale(i2);
        huaVar.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
    }

    public void setDragging(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        invalidate();
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        this.h.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.c.setOnTouchListener(onTouchListener);
    }

    @Override
    public final void updateColors() {
        wie wieVar;
        try {
            hua huaVar = this.a;
            if (huaVar != null) {
                int i = aje.xi;
                wieVar = ((e) this.L).resourceProvider;
                huaVar.setEmojiColor(aje.u0(i, wieVar));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
