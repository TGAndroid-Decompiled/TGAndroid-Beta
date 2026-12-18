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

    public w8(Activity activity, e4d e4dVar) {
        super(activity);
        this.b = new RectF();
        this.c = e4dVar;
        e4dVar.a(this);
        setText(on6.M0(2131742821, null));
        setContentDescription(on6.M0(2131742821, null));
        setTextColor(-1);
        setTypeface(cm.o());
        setPadding(cm.M(14.0f), cm.M(4.0f), cm.M(14.0f), cm.M(4.0f));
    }

    public final void a() {
        um6 um6Var = (um6) this.c;
        ci6 ci6Var = (ci6) this.b;
        if (ci6Var != null && um6Var != null) {
            ci6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                ci6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), ci6Var);
            }
            um6Var.l();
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
                int M = cm.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, cm.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(j6c.p1(0.45f, j6c.u0(j6c.s6, ((dt0) obj).J.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + cm.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + cm.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = cm.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, cm.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(j6c.p1(0.45f, j6c.u0(j6c.s6, (f6c) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + cm.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + cm.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 7:
                Paint paint3 = (Paint) obj2;
                int i = j6c.t6;
                ig6 ig6Var = ((gg6) obj).e;
                int i2 = ig6.Q2;
                paint3.setColor(j6c.p1(0.8f, j6c.u0(i, ig6Var.K0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - cm.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + cm.M(8.0f), height, getWidth(), height, paint3);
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
                ((o36) obj).h.draw(canvas);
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
                ((um6) this.c).b = -1L;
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
                    RectF rectF = cm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((lg1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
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
                paint.setColor(((nr2) obj).getThemedColor(j6c.xi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - cm.M(14.0f), getWidth(), cm.M(14.0f) + (getHeight() / 2.0f), cm.M(14.0f), cm.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(j6c.u0(j6c.xi, ((n23) obj).K0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - cm.M(14.0f), getWidth(), (getHeight() / 2.0f) + cm.M(14.0f), cm.M(14.0f), cm.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                e4d e4dVar = (e4d) obj;
                e4dVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, cm.M(16.0f), cm.M(16.0f), e4dVar.b());
                super.onDraw(canvas);
                return;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = cm.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((lg1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 8:
                RectF rectF4 = cm.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                q39 q39Var = (q39) obj;
                paintArr[q39Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, cm.M(6.0f), cm.M(6.0f), paintArr[q39Var.y]);
                float f = q39Var.x;
                if (f > 0.0f && (i = q39Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, cm.M(6.0f), cm.M(6.0f), paintArr[q39Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint3 = (Paint) obj2;
                mm0 mm0Var = ((g2a) obj).y;
                if (mm0Var != null && mm0Var.c > 0 && mm0Var.d == 0 && !mm0Var.e) {
                    paint3.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), cm.O(4.3f) / 2.0f, paint3);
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
                if (View.MeasureSpec.getSize(i) > cm.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(320.0f), 1073741824), i2);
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
                super.setTextColor(j6c.p1(0.2f, i));
                ((um6) this.c).h(j6c.p1(0.03f, i), j6c.p1(0.175f, i), j6c.p1(0.2f, i), j6c.p1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public w8(q39 q39Var, Context context) {
        super(context);
        this.c = q39Var;
        this.b = new Paint[q39Var.f.length];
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

    public w8(g2a g2aVar, Context context) {
        super(context);
        this.c = g2aVar;
        this.b = new Paint(1);
    }

    public w8(n23 n23Var, Context context) {
        super(context);
        this.c = n23Var;
        this.b = new Paint(1);
    }

    public w8(nr2 nr2Var, Context context) {
        super(context);
        this.c = nr2Var;
        this.b = new Paint(1);
    }

    public w8(o36 o36Var, Context context) {
        super(context);
        this.c = o36Var;
        lg1 lg1Var = new lg1();
        this.b = lg1Var;
        lg1Var.k = false;
        lg1Var.m = 2.0f;
    }

    public w8(x8 x8Var, Context context) {
        super(context);
        this.c = x8Var;
        lg1 lg1Var = new lg1();
        this.b = lg1Var;
        lg1Var.k = false;
        lg1Var.m = 2.0f;
    }

    public w8(dt0 dt0Var, Context context) {
        super(context);
        this.c = dt0Var;
        this.b = new Paint(1);
    }

    public w8(Context context) {
        super(context);
        ci6 ci6Var = new ci6(true);
        this.b = ci6Var;
        um6 um6Var = new um6();
        this.c = um6Var;
        um6Var.m(ci6Var);
        um6Var.u = 0.65f;
        um6Var.k(4.0f);
        setBackground(um6Var);
    }

    public w8(Context context, f6c f6cVar) {
        super(context);
        this.c = f6cVar;
        this.b = new Paint(1);
    }

    public w8(gg6 gg6Var, Context context) {
        super(context);
        this.c = gg6Var;
        this.b = new Paint(1);
    }
}
