package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.view.View;
import android.widget.TextView;
public final class w8 extends TextView {
    public final byte a = 5;
    public final Object b;
    public final Object c;

    public w8(Activity activity, upe upeVar) {
        super(activity);
        this.b = new RectF();
        this.c = upeVar;
        upeVar.a(this);
        setText(qo6.M0(2131742748, null));
        setContentDescription(qo6.M0(2131742748, null));
        setTextColor(-1);
        setTypeface(an.o());
        setPadding(an.M(14.0f), an.M(4.0f), an.M(14.0f), an.M(4.0f));
    }

    public final void a() {
        wn6 wn6Var = (wn6) this.c;
        fj6 fj6Var = (fj6) this.b;
        if (fj6Var != null && wn6Var != null) {
            fj6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                fj6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), fj6Var);
            }
            wn6Var.l();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                Paint paint = (Paint) obj2;
                int M = an.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, an.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(ord.q1(0.45f, ord.u0(ord.s6, ((yt0) obj).J.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + an.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + an.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = an.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, an.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(ord.q1(0.45f, ord.u0(ord.s6, (krd) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + an.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + an.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 7:
                Paint paint3 = (Paint) obj2;
                int i = ord.t6;
                kh6 kh6Var = ((ih6) obj).e;
                int i2 = kh6.Q2;
                paint3.setColor(ord.q1(0.8f, ord.u0(i, kh6Var.K0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - an.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + an.M(8.0f), height, getWidth(), height, paint3);
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((x8) obj).b.draw(canvas);
                super.draw(canvas);
                return;
            case 6:
                ((o46) obj).h.draw(canvas);
                super.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 10:
                super.onDetachedFromWindow();
                ((wn6) this.c).b = -1L;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                super.onDraw(canvas);
                if (((x8) obj).x) {
                    RectF rectF = an.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((dh1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
                    invalidate();
                    return;
                }
                return;
            case 1:
            case 2:
            case 7:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                Paint paint = (Paint) obj2;
                paint.setColor(((is2) obj).getThemedColor(ord.xi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - an.M(14.0f), getWidth(), an.M(14.0f) + (getHeight() / 2.0f), an.M(14.0f), an.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(ord.u0(ord.xi, ((h33) obj).K0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - an.M(14.0f), getWidth(), (getHeight() / 2.0f) + an.M(14.0f), an.M(14.0f), an.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                upe upeVar = (upe) obj;
                upeVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, an.M(16.0f), an.M(16.0f), upeVar.b());
                super.onDraw(canvas);
                return;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = an.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((dh1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 8:
                RectF rectF4 = an.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                y49 y49Var = (y49) obj;
                paintArr[y49Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, an.M(6.0f), an.M(6.0f), paintArr[y49Var.y]);
                float f = y49Var.x;
                if (f > 0.0f && (i = y49Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, an.M(6.0f), an.M(6.0f), paintArr[y49Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint3 = (Paint) obj2;
                jn0 jn0Var = ((p3a) obj).y;
                if (jn0Var != null && jn0Var.c > 0 && jn0Var.d == 0 && !jn0Var.e) {
                    paint3.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), an.O(4.3f) / 2.0f, paint3);
                    return;
                }
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 6:
                if (View.MeasureSpec.getSize(i) > an.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(320.0f), 1073741824), i2);
                    return;
                } else {
                    super.onMeasure(i, i2);
                    return;
                }
            case 10:
                super.onMeasure(i, i2);
                a();
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w8.onSizeChanged(int, int, int, int):void");
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        switch (this.a) {
            case 10:
                super.setText(charSequence, bufferType);
                a();
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    @Override
    public final void setTextColor(int i) {
        switch (this.a) {
            case 10:
                super.setTextColor(ord.q1(0.2f, i));
                ((wn6) this.c).h(ord.q1(0.03f, i), ord.q1(0.175f, i), ord.q1(0.2f, i), ord.q1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public w8(y49 y49Var, Context context) {
        super(context);
        this.c = y49Var;
        this.b = new Paint[y49Var.f.length];
        int i = 0;
        while (true) {
            Paint[] paintArr = (Paint[]) this.b;
            if (i >= paintArr.length) {
                return;
            }
            paintArr[i] = new Paint(1);
            i++;
        }
    }

    public w8(p3a p3aVar, Context context) {
        super(context);
        this.c = p3aVar;
        this.b = new Paint(1);
    }

    public w8(h33 h33Var, Context context) {
        super(context);
        this.c = h33Var;
        this.b = new Paint(1);
    }

    public w8(is2 is2Var, Context context) {
        super(context);
        this.c = is2Var;
        this.b = new Paint(1);
    }

    public w8(o46 o46Var, Context context) {
        super(context);
        this.c = o46Var;
        dh1 dh1Var = new dh1();
        this.b = dh1Var;
        dh1Var.k = false;
        dh1Var.m = 2.0f;
    }

    public w8(x8 x8Var, Context context) {
        super(context);
        this.c = x8Var;
        dh1 dh1Var = new dh1();
        this.b = dh1Var;
        dh1Var.k = false;
        dh1Var.m = 2.0f;
    }

    public w8(yt0 yt0Var, Context context) {
        super(context);
        this.c = yt0Var;
        this.b = new Paint(1);
    }

    public w8(Context context) {
        super(context);
        fj6 fj6Var = new fj6(true);
        this.b = fj6Var;
        wn6 wn6Var = new wn6();
        this.c = wn6Var;
        wn6Var.m(fj6Var);
        wn6Var.u = 0.65f;
        wn6Var.k(4.0f);
        setBackground(wn6Var);
    }

    public w8(Context context, krd krdVar) {
        super(context);
        this.c = krdVar;
        this.b = new Paint(1);
    }

    public w8(ih6 ih6Var, Context context) {
        super(context);
        this.c = ih6Var;
        this.b = new Paint(1);
    }
}
