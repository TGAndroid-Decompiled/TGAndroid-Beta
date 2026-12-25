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

    public w8(Activity activity, d5d d5dVar) {
        super(activity);
        this.b = new RectF();
        this.c = d5dVar;
        d5dVar.a(this);
        setText(uo6.M0(2131742748, null));
        setContentDescription(uo6.M0(2131742748, null));
        setTextColor(-1);
        setTypeface(cn.o());
        setPadding(cn.M(14.0f), cn.M(4.0f), cn.M(14.0f), cn.M(4.0f));
    }

    public final void a() {
        ao6 ao6Var = (ao6) this.c;
        jj6 jj6Var = (jj6) this.b;
        if (jj6Var != null && ao6Var != null) {
            jj6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                jj6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), jj6Var);
            }
            ao6Var.l();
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
                int M = cn.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, cn.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(d7c.q1(0.45f, d7c.u0(d7c.s6, ((cu0) obj).J.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + cn.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + cn.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = cn.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, cn.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(d7c.q1(0.45f, d7c.u0(d7c.s6, (z6c) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + cn.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + cn.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 7:
                Paint paint3 = (Paint) obj2;
                int i = d7c.t6;
                ph6 ph6Var = ((nh6) obj).e;
                int i2 = ph6.Q2;
                paint3.setColor(d7c.q1(0.8f, d7c.u0(i, ph6Var.K0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - cn.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + cn.M(8.0f), height, getWidth(), height, paint3);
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
                ((t46) obj).h.draw(canvas);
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
                ((ao6) this.c).b = -1L;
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
                    RectF rectF = cn.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((hh1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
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
                paint.setColor(((os2) obj).getThemedColor(d7c.xi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - cn.M(14.0f), getWidth(), cn.M(14.0f) + (getHeight() / 2.0f), cn.M(14.0f), cn.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(d7c.u0(d7c.xi, ((n33) obj).K0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - cn.M(14.0f), getWidth(), (getHeight() / 2.0f) + cn.M(14.0f), cn.M(14.0f), cn.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                d5d d5dVar = (d5d) obj;
                d5dVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, cn.M(16.0f), cn.M(16.0f), d5dVar.b());
                super.onDraw(canvas);
                return;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = cn.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((hh1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 8:
                RectF rectF4 = cn.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                e49 e49Var = (e49) obj;
                paintArr[e49Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, cn.M(6.0f), cn.M(6.0f), paintArr[e49Var.y]);
                float f = e49Var.x;
                if (f > 0.0f && (i = e49Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, cn.M(6.0f), cn.M(6.0f), paintArr[e49Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint3 = (Paint) obj2;
                mn0 mn0Var = ((v2a) obj).y;
                if (mn0Var != null && mn0Var.c > 0 && mn0Var.d == 0 && !mn0Var.e) {
                    paint3.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), cn.O(4.3f) / 2.0f, paint3);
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
                if (View.MeasureSpec.getSize(i) > cn.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(320.0f), 1073741824), i2);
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
                super.setTextColor(d7c.q1(0.2f, i));
                ((ao6) this.c).h(d7c.q1(0.03f, i), d7c.q1(0.175f, i), d7c.q1(0.2f, i), d7c.q1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public w8(e49 e49Var, Context context) {
        super(context);
        this.c = e49Var;
        this.b = new Paint[e49Var.f.length];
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

    public w8(v2a v2aVar, Context context) {
        super(context);
        this.c = v2aVar;
        this.b = new Paint(1);
    }

    public w8(n33 n33Var, Context context) {
        super(context);
        this.c = n33Var;
        this.b = new Paint(1);
    }

    public w8(os2 os2Var, Context context) {
        super(context);
        this.c = os2Var;
        this.b = new Paint(1);
    }

    public w8(t46 t46Var, Context context) {
        super(context);
        this.c = t46Var;
        hh1 hh1Var = new hh1();
        this.b = hh1Var;
        hh1Var.k = false;
        hh1Var.m = 2.0f;
    }

    public w8(x8 x8Var, Context context) {
        super(context);
        this.c = x8Var;
        hh1 hh1Var = new hh1();
        this.b = hh1Var;
        hh1Var.k = false;
        hh1Var.m = 2.0f;
    }

    public w8(cu0 cu0Var, Context context) {
        super(context);
        this.c = cu0Var;
        this.b = new Paint(1);
    }

    public w8(Context context) {
        super(context);
        jj6 jj6Var = new jj6(true);
        this.b = jj6Var;
        ao6 ao6Var = new ao6();
        this.c = ao6Var;
        ao6Var.m(jj6Var);
        ao6Var.u = 0.65f;
        ao6Var.k(4.0f);
        setBackground(ao6Var);
    }

    public w8(Context context, z6c z6cVar) {
        super(context);
        this.c = z6cVar;
        this.b = new Paint(1);
    }

    public w8(nh6 nh6Var, Context context) {
        super(context);
        this.c = nh6Var;
        this.b = new Paint(1);
    }
}
