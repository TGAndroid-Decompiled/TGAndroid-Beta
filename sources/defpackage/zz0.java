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
public final class zz0 extends TextView {
    public final byte a;
    public Object b;

    public zz0(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.b = new j03(this, (byte) 2);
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
            oy4 oy4Var = fragmentContextView.d;
            oy4Var.setPadding(oy4Var.getPaddingLeft(), fragmentContextView.d.getPaddingTop(), (fragmentContextView.d.getPaddingRight() - fragmentContextView.Q) + i, fragmentContextView.d.getPaddingBottom());
            fragmentContextView.Q = i;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.draw(canvas);
                int M = cn.M(1.0f);
                RectF rectF = cn.P;
                float f = M;
                rectF.set(f, f, getWidth() - M, getHeight() - M);
                ((FragmentContextView) this.b).R.a(cn.M(16.0f), canvas, rectF, this);
                return;
            case 6:
                super.draw(canvas);
                vsa vsaVar = (vsa) this.b;
                hh1 hh1Var = vsaVar.c;
                if (hh1Var.g <= 1.0f) {
                    SessionsActivity sessionsActivity = vsaVar.f;
                    if (sessionsActivity.Z && sessionsActivity.a0) {
                        RectF rectF2 = cn.P;
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                        hh1Var.f = getMeasuredWidth();
                        hh1Var.a(cn.M(8.0f), canvas, rectF2, null);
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
                v28.e().b((j03) this.b, 269);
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
                v28.e().n((j03) this.b, 269);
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
                hh1 hh1Var = (hh1) this.b;
                if (hh1Var == null) {
                    hh1Var = new hh1();
                    this.b = hh1Var;
                    hh1Var.k = false;
                    hh1Var.m = 2.0f;
                }
                hh1Var.f = getMeasuredWidth();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((hh1) this.b).a(cn.M(22.0f), canvas, rectF, null);
                invalidate();
                return;
            case 7:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(getCurrentTextColor());
                RectF rectF2 = cn.P;
                rectF2.set(cn.M(1.0f), cn.M(1.0f), getMeasuredWidth() - cn.M(1.0f), getMeasuredHeight() - cn.M(1.0f));
                canvas.drawRoundRect(rectF2, cn.M(4.0f), cn.M(4.0f), paint);
                return;
            case 10:
                kdd kddVar = (kdd) this.b;
                float f = kddVar.l0.f(false, kddVar.j0);
                TextPaint paint2 = getPaint();
                Objects.requireNonNull(paint2);
                kddVar.c(f, new gf1(paint2, (byte) 3), new l9d(this, canvas, (byte) 12));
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
                    ((h6d) this.b).y();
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
                h01 h01Var = (h01) this.b;
                if (h01Var.T) {
                    int measuredHeight = getMeasuredHeight();
                    ViewGroup viewGroup = h01Var.Q;
                    if (viewGroup != null) {
                        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin = measuredHeight;
                        return;
                    } else if (h01Var.b != null) {
                        for (int i3 = 1; i3 < h01Var.b.getChildCount(); i3++) {
                            View childAt = h01Var.b.getChildAt(i3);
                            if (childAt instanceof b01) {
                                ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin = measuredHeight;
                                measuredHeight = cn.M(48.0f) + measuredHeight;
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
                if (uo6.a0) {
                    ((lnc) this.b).b.setPivotX(getMeasuredWidth());
                    return;
                }
                return;
            case 11:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round(getMeasuredHeight() * ((kgd) this.b).b0));
                return;
            case 12:
                super.onMeasure(i, i2);
                ((zjd) this.b).c.setPivotY(getMeasuredHeight() / 2.0f);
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
                if (Math.abs(((um5) this.b).R.getAlpha() - 1.0f) > 0.001f) {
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
                ((y42) this.b).E(true);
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

    public zz0(Activity activity, Paint paint) {
        super(activity);
        this.a = (byte) 7;
        this.b = paint;
    }

    public zz0(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
