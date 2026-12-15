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

    public w8(Activity activity, wtc wtcVar) {
        super(activity);
        this.b = new RectF();
        this.c = wtcVar;
        wtcVar.a(this);
        setText(ki6.M0(2131742857, null));
        setContentDescription(ki6.M0(2131742857, null));
        setTextColor(-1);
        setTypeface(bm.o());
        setPadding(bm.M(14.0f), bm.M(4.0f), bm.M(14.0f), bm.M(4.0f));
    }

    public final void a() {
        qh6 qh6Var = (qh6) this.c;
        yc6 yc6Var = (yc6) this.b;
        if (yc6Var != null && qh6Var != null) {
            yc6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                yc6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), yc6Var);
            }
            qh6Var.l();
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
                int M = bm.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, bm.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(gyb.p1(0.45f, gyb.u0(gyb.s6, ((ps0) obj).a0.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + bm.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + bm.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = bm.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, bm.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(gyb.p1(0.45f, gyb.u0(gyb.s6, (cyb) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + bm.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + bm.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 7:
                Paint paint3 = (Paint) obj2;
                int i = gyb.t6;
                eb6 eb6Var = ((cb6) obj).e;
                int i2 = eb6.N2;
                paint3.setColor(gyb.p1(0.8f, gyb.u0(i, eb6Var.H0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - bm.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + bm.M(8.0f), height, getWidth(), height, paint3);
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
                ((ly5) obj).h.draw(canvas);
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
                ((qh6) this.c).b = -1L;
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
                    RectF rectF = bm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((tf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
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
                paint.setColor(((iq2) obj).getThemedColor(gyb.xi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - bm.M(14.0f), getWidth(), bm.M(14.0f) + (getHeight() / 2.0f), bm.M(14.0f), bm.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(gyb.u0(gyb.xi, ((i13) obj).H0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - bm.M(14.0f), getWidth(), (getHeight() / 2.0f) + bm.M(14.0f), bm.M(14.0f), bm.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                wtc wtcVar = (wtc) obj;
                wtcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), wtcVar.b());
                super.onDraw(canvas);
                return;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = bm.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((tf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 8:
                RectF rectF4 = bm.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                xw8 xw8Var = (xw8) obj;
                paintArr[xw8Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, bm.M(6.0f), bm.M(6.0f), paintArr[xw8Var.y]);
                float f = xw8Var.x;
                if (f > 0.0f && (i = xw8Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, bm.M(6.0f), bm.M(6.0f), paintArr[xw8Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint3 = (Paint) obj2;
                wl0 wl0Var = ((jv9) obj).y;
                if (wl0Var != null && wl0Var.c > 0 && wl0Var.d == 0 && !wl0Var.e) {
                    paint3.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), bm.O(4.3f) / 2.0f, paint3);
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
                if (View.MeasureSpec.getSize(i) > bm.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(320.0f), 1073741824), i2);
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
                super.setTextColor(gyb.p1(0.2f, i));
                ((qh6) this.c).h(gyb.p1(0.03f, i), gyb.p1(0.175f, i), gyb.p1(0.2f, i), gyb.p1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public w8(xw8 xw8Var, Context context) {
        super(context);
        this.c = xw8Var;
        this.b = new Paint[xw8Var.f.length];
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

    public w8(jv9 jv9Var, Context context) {
        super(context);
        this.c = jv9Var;
        this.b = new Paint(1);
    }

    public w8(i13 i13Var, Context context) {
        super(context);
        this.c = i13Var;
        this.b = new Paint(1);
    }

    public w8(iq2 iq2Var, Context context) {
        super(context);
        this.c = iq2Var;
        this.b = new Paint(1);
    }

    public w8(ly5 ly5Var, Context context) {
        super(context);
        this.c = ly5Var;
        tf1 tf1Var = new tf1();
        this.b = tf1Var;
        tf1Var.k = false;
        tf1Var.m = 2.0f;
    }

    public w8(x8 x8Var, Context context) {
        super(context);
        this.c = x8Var;
        tf1 tf1Var = new tf1();
        this.b = tf1Var;
        tf1Var.k = false;
        tf1Var.m = 2.0f;
    }

    public w8(ps0 ps0Var, Context context) {
        super(context);
        this.c = ps0Var;
        this.b = new Paint(1);
    }

    public w8(Context context) {
        super(context);
        yc6 yc6Var = new yc6(true);
        this.b = yc6Var;
        qh6 qh6Var = new qh6();
        this.c = qh6Var;
        qh6Var.m(yc6Var);
        qh6Var.u = 0.65f;
        qh6Var.k(4.0f);
        setBackground(qh6Var);
    }

    public w8(Context context, cyb cybVar) {
        super(context);
        this.c = cybVar;
        this.b = new Paint(1);
    }

    public w8(cb6 cb6Var, Context context) {
        super(context);
        this.c = cb6Var;
        this.b = new Paint(1);
    }
}
