package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class yqb extends FrameLayout implements rle {
    public int H;
    public final lc9[] I;
    public float J;
    public float K;
    public int L;
    public int M;
    public int N;
    public vib O;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final xqb h;
    public final String[] n;
    public final int[] r;
    public final ic9[] s;
    public final ic9[] w;
    public final int[] x;
    public final int[] y;

    public yqb(Context context, int i) {
        super(context);
        int i2;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.n = r7;
        this.r = r8;
        this.s = new ic9[6];
        this.w = new ic9[6];
        this.x = new int[6];
        this.y = new int[6];
        this.I = new lc9[2];
        this.K = 1.0f;
        String[] strArr = {fj6.M0(2131743730, null), fj6.M0(2131743729, null), fj6.M0(2131743734, null), fj6.M0(2131743731, null), fj6.M0(2131743733, null), fj6.M0(2131743732, null)};
        int i3 = yle.W8;
        int[] iArr = {i3, i3, i3, i3, yle.S5, yle.X8};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(nm.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(nm.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(nm.M(2.0f));
        xqb xqbVar = new xqb(this, context);
        this.h = xqbVar;
        this.a = yle.v0(null, yle.d5, false);
        xqbVar.setMinValue(0);
        xqbVar.setDrawDividers(false);
        boolean isEmpty = mk7.w1(i).L0.isEmpty();
        xqbVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        xqbVar.setAllItemsCount(i2);
        xqbVar.setWrapSelectorWheel(true);
        xqbVar.setFormatter(new wqb(this));
        xqbVar.setOnValueChangedListener(new wqb(this));
        xqbVar.setImportantForAccessibility(2);
        xqbVar.setValue(apa.m(i));
        addView(xqbVar, euh.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.H = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.I[i4] = new ImageView(context);
            addView(this.I[i4], euh.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        ic9 a = a(this.h.getValue());
        if (a != null) {
            this.I[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        nm.Y3(this.I[0], true, 0.5f, true, false);
        nm.Y3(this.I[1], false, 0.5f, true, false);
        this.J = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.N = this.h.getValue();
    }

    public final ic9 a(int i) {
        int i2;
        ic9[] ic9VarArr = this.s;
        if (ic9VarArr[i] == null) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                i2 = 2131624258;
                            } else {
                                i2 = 2131624256;
                            }
                        } else {
                            i2 = 2131624255;
                        }
                    } else {
                        i2 = 2131624257;
                    }
                } else {
                    i2 = 2131623978;
                }
            } else {
                i2 = 2131624259;
            }
            ic9VarArr[i] = new ic9(i2, nm.M(28.0f), nm.M(28.0f), true, null);
            c(i);
        }
        return ic9VarArr[i];
    }

    public final void b() {
        int value;
        if (this.O == null && this.N != (value = this.h.getValue())) {
            this.N = value;
            int i = (this.H + 1) % 2;
            ic9 a = a(value);
            lc9[] lc9VarArr = this.I;
            if (a != null) {
                if (lc9VarArr[i].getVisibility() != 0) {
                    a.J(0, false, false);
                }
                lc9VarArr[i].setAnimation(a);
                lc9VarArr[i].d();
            } else {
                lc9VarArr[i].a();
            }
            nm.Y3(lc9VarArr[this.H], false, 0.5f, true, true);
            nm.Y3(lc9VarArr[i], true, 0.5f, true, true);
            this.H = i;
            vib vibVar = new vib(this, (byte) 11);
            this.O = vibVar;
            nm.i3(vibVar, 150L);
        }
    }

    public final void c(int i) {
        ic9[] ic9VarArr = this.s;
        if (ic9VarArr[i] != null) {
            int f = so2.f(0.9f, yle.v0(null, yle.X5, false), yle.v0(null, yle.W8, false));
            int i2 = yle.Y8;
            int v0 = yle.v0(null, i2, false);
            ic9 ic9Var = ic9VarArr[i];
            ic9[] ic9VarArr2 = this.w;
            ic9 ic9Var2 = ic9VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (ic9Var != ic9Var2 || v0 != iArr2[i] || f != iArr[i]) {
                ic9VarArr2[i] = ic9Var;
                iArr2[i] = v0;
                iArr[i] = f;
                if (i == 2) {
                    ic9VarArr[i].M(f, "Arrow");
                    ic9VarArr[i].M(v0, "Box2");
                    ic9VarArr[i].M(v0, "Box1");
                    return;
                }
                ane.x(this, ic9VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int E;
        float f;
        super.onDraw(canvas);
        xqb xqbVar = this.h;
        if (xqbVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.J;
        lc9[] lc9VarArr = this.I;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.J = f3;
                if (f3 > 1.0f) {
                    this.J = 1.0f;
                } else {
                    lc9VarArr[0].invalidate();
                    lc9VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.J = f4;
            if (f4 < 0.0f) {
                this.J = 0.0f;
            } else {
                lc9VarArr[0].invalidate();
                lc9VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = yle.G6;
        int v0 = yle.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        int v02 = yle.v0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(v02);
        int C = nu8.C(16.0f, nm.M(21.0f) + nm.M(132.0f), getMeasuredWidth());
        int M = nm.M(21.0f);
        float f5 = M;
        float E2 = nu8.E(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, E2, C, getMeasuredHeight() - E);
        int i2 = this.M;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.M = iArr[xqbVar.getValue()];
            this.K = 1.0f;
            this.L = so2.f(0.9f, yle.v0(null, yle.X5, false), yle.v0(null, this.M, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[xqbVar.getValue()] != this.M) {
                this.L = so2.f(this.K, this.L, so2.f(0.9f, yle.v0(null, yle.X5, false), yle.v0(null, this.M, false)));
                this.K = 0.0f;
                this.M = iArr[xqbVar.getValue()];
            }
        }
        float f6 = this.K;
        if (f6 != f) {
            float f7 = f6 + 0.16f;
            this.K = f7;
            if (f7 > f) {
                this.K = f;
            } else {
                invalidate();
            }
        }
        int i3 = this.L;
        int i4 = yle.X5;
        int f8 = so2.f(this.K, i3, so2.f(0.9f, yle.v0(null, i4, false), yle.v0(null, this.M, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint3);
        paint3.setColor(yle.v0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, E2, C - nm.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-nm.M(1.0f), -nm.M(1.0f));
        canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(yle.v0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), nm.M(15.0f), paint3);
        float centerY = rectF.centerY() - nm.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + nm.M(23.0f) + 0.0f, centerY, rectF.right - nm.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + nm.M(6.0f);
        canvas.drawLine(rectF.left + nm.M(23.0f) + 0.0f, centerY2, rectF.right - nm.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            xqb xqbVar = this.h;
            int value = xqbVar.getValue() + 1;
            setContentDescription(this.n[(value > xqbVar.getMaxValue() || value < 0) ? 0 : 0]);
            xqbVar.a(true);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setContentDescription(this.n[this.h.getValue()]);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, null));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int v0 = yle.v0(null, yle.d5, false);
        this.a = v0;
        xqb xqbVar = this.h;
        xqbVar.setTextColor(v0);
        xqbVar.invalidate();
    }

    @Override
    public final void updateColors() {
        for (int i = 0; i < this.s.length; i++) {
            c(i);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
