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

    public w8(Activity activity, o6d o6dVar) {
        super(activity);
        this.b = new RectF();
        this.c = o6dVar;
        o6dVar.a(this);
        setText(xo6.M0(2131742745, null));
        setContentDescription(xo6.M0(2131742745, null));
        setTextColor(-1);
        setTypeface(cn.o());
        setPadding(cn.M(14.0f), cn.M(4.0f), cn.M(14.0f), cn.M(4.0f));
    }

    public final void a() {
        do6 do6Var = (do6) this.c;
        lj6 lj6Var = (lj6) this.b;
        if (lj6Var != null && do6Var != null) {
            lj6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                lj6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), lj6Var);
            }
            do6Var.l();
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
                    paint.setColor(l8c.q1(0.45f, l8c.u0(l8c.s6, ((du0) obj).J.c)));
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
                    paint2.setColor(l8c.q1(0.45f, l8c.u0(l8c.s6, (h8c) obj)));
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
                int i = l8c.t6;
                rh6 rh6Var = ((ph6) obj).e;
                int i2 = rh6.Q2;
                paint3.setColor(l8c.q1(0.8f, l8c.u0(i, rh6Var.K0)));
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
                ((w46) obj).h.draw(canvas);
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
                ((do6) this.c).b = -1L;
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
                    ((jh1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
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
                paint.setColor(((qs2) obj).getThemedColor(l8c.xi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - cn.M(14.0f), getWidth(), cn.M(14.0f) + (getHeight() / 2.0f), cn.M(14.0f), cn.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(l8c.u0(l8c.xi, ((p33) obj).K0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - cn.M(14.0f), getWidth(), (getHeight() / 2.0f) + cn.M(14.0f), cn.M(14.0f), cn.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                o6d o6dVar = (o6d) obj;
                o6dVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, cn.M(16.0f), cn.M(16.0f), o6dVar.b());
                super.onDraw(canvas);
                return;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = cn.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((jh1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 8:
                RectF rectF4 = cn.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                d59 d59Var = (d59) obj;
                paintArr[d59Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, cn.M(6.0f), cn.M(6.0f), paintArr[d59Var.y]);
                float f = d59Var.x;
                if (f > 0.0f && (i = d59Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, cn.M(6.0f), cn.M(6.0f), paintArr[d59Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint3 = (Paint) obj2;
                nn0 nn0Var = ((w3a) obj).y;
                if (nn0Var != null && nn0Var.c > 0 && nn0Var.d == 0 && !nn0Var.e) {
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
                super.setTextColor(l8c.q1(0.2f, i));
                ((do6) this.c).h(l8c.q1(0.03f, i), l8c.q1(0.175f, i), l8c.q1(0.2f, i), l8c.q1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public w8(d59 d59Var, Context context) {
        super(context);
        this.c = d59Var;
        this.b = new Paint[d59Var.f.length];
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

    public w8(w3a w3aVar, Context context) {
        super(context);
        this.c = w3aVar;
        this.b = new Paint(1);
    }

    public w8(p33 p33Var, Context context) {
        super(context);
        this.c = p33Var;
        this.b = new Paint(1);
    }

    public w8(qs2 qs2Var, Context context) {
        super(context);
        this.c = qs2Var;
        this.b = new Paint(1);
    }

    public w8(w46 w46Var, Context context) {
        super(context);
        this.c = w46Var;
        jh1 jh1Var = new jh1();
        this.b = jh1Var;
        jh1Var.k = false;
        jh1Var.m = 2.0f;
    }

    public w8(x8 x8Var, Context context) {
        super(context);
        this.c = x8Var;
        jh1 jh1Var = new jh1();
        this.b = jh1Var;
        jh1Var.k = false;
        jh1Var.m = 2.0f;
    }

    public w8(du0 du0Var, Context context) {
        super(context);
        this.c = du0Var;
        this.b = new Paint(1);
    }

    public w8(Context context) {
        super(context);
        lj6 lj6Var = new lj6(true);
        this.b = lj6Var;
        do6 do6Var = new do6();
        this.c = do6Var;
        do6Var.m(lj6Var);
        do6Var.u = 0.65f;
        do6Var.k(4.0f);
        setBackground(do6Var);
    }

    public w8(Context context, h8c h8cVar) {
        super(context);
        this.c = h8cVar;
        this.b = new Paint(1);
    }

    public w8(ph6 ph6Var, Context context) {
        super(context);
        this.c = ph6Var;
        this.b = new Paint(1);
    }
}
