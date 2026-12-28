package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.SessionsActivity;
public final class vy0 extends TextView {
    public final byte a;
    public Object b;

    public vy0(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.b = new jx2(this, (byte) 3);
                return;
            default:
                return;
        }
    }

    public final void a(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final void b(int i) {
        FragmentContextView fragmentContextView = (FragmentContextView) this.b;
        if (fragmentContextView.Q != i) {
            ku4 ku4Var = fragmentContextView.d;
            ku4Var.setPadding(ku4Var.getPaddingLeft(), fragmentContextView.d.getPaddingTop(), (fragmentContextView.d.getPaddingRight() - fragmentContextView.Q) + i, fragmentContextView.d.getPaddingBottom());
            fragmentContextView.Q = i;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.draw(canvas);
                int M = nm.M(1.0f);
                RectF rectF = nm.P;
                float f = M;
                rectF.set(f, f, getWidth() - M, getHeight() - M);
                ((FragmentContextView) this.b).R.a(nm.M(16.0f), canvas, rectF, this);
                return;
            case 6:
                super.draw(canvas);
                eja ejaVar = (eja) this.b;
                uf1 uf1Var = ejaVar.c;
                if (uf1Var.g <= 1.0f) {
                    SessionsActivity sessionsActivity = ejaVar.f;
                    if (sessionsActivity.Z && sessionsActivity.a0) {
                        RectF rectF2 = nm.P;
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                        uf1Var.f = getMeasuredWidth();
                        uf1Var.a(nm.M(8.0f), canvas, rectF2, null);
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 5:
                super.onAttachedToWindow();
                yv7.e().b((jx2) this.b, 269);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 5:
                super.onDetachedFromWindow();
                yv7.e().n((jx2) this.b, 269);
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                uf1 uf1Var = (uf1) this.b;
                if (uf1Var == null) {
                    uf1Var = new uf1();
                    this.b = uf1Var;
                    uf1Var.k = false;
                    uf1Var.m = 2.0f;
                }
                uf1Var.f = getMeasuredWidth();
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((uf1) this.b).a(nm.M(22.0f), canvas, rectF, null);
                invalidate();
                return;
            case 7:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(getCurrentTextColor());
                RectF rectF2 = nm.P;
                rectF2.set(nm.M(1.0f), nm.M(1.0f), getMeasuredWidth() - nm.M(1.0f), getMeasuredHeight() - nm.M(1.0f));
                canvas.drawRoundRect(rectF2, nm.M(4.0f), nm.M(4.0f), paint);
                return;
            case 10:
                oof oofVar = (oof) this.b;
                float f = oofVar.l0.f(false, oofVar.j0);
                TextPaint paint2 = getPaint();
                Objects.requireNonNull(paint2);
                oofVar.c(f, new td1(paint2, (byte) 3), new qkf(this, canvas, (byte) 11));
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                if (z) {
                    ((lhf) this.b).y();
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                dz0 dz0Var = (dz0) this.b;
                if (dz0Var.T) {
                    int measuredHeight = getMeasuredHeight();
                    ViewGroup viewGroup = dz0Var.Q;
                    if (viewGroup != null) {
                        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin = measuredHeight;
                        return;
                    } else if (dz0Var.b != null) {
                        for (int i3 = 1; i3 < dz0Var.b.getChildCount(); i3++) {
                            View childAt = dz0Var.b.getChildAt(i3);
                            if (childAt instanceof xy0) {
                                ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin = measuredHeight;
                                measuredHeight = nm.M(48.0f) + measuredHeight;
                            }
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 3:
                super.onMeasure(i, i2);
                b(getMeasuredWidth());
                return;
            case 8:
                super.onMeasure(i, i2);
                if (ki6.a0) {
                    ((wye) this.b).b.setPivotX(getMeasuredWidth());
                    return;
                }
                return;
            case 11:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round(getMeasuredHeight() * ((nrf) this.b).b0));
                return;
            case 12:
                super.onMeasure(i, i2);
                ((xuf) this.b).c.setPivotY(getMeasuredHeight() / 2.0f);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                ((FragmentContextView) this.b).R.f = getWidth();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                if (Math.abs(((lh5) this.b).R.getAlpha() - 1.0f) > 0.001f) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        switch (this.a) {
            case 2:
                super.setText(charSequence, bufferType);
                ((v22) this.b).D(true);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                if (i != 0) {
                    b(0);
                    ((FragmentContextView) this.b).Q = 0;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public vy0(Activity activity, Paint paint) {
        super(activity);
        this.a = (byte) 7;
        this.b = paint;
    }

    public vy0(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
