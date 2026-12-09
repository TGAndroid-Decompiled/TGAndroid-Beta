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
public final class yob extends FrameLayout implements fwb {
    public int E;
    public final la9[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public n7b L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final xob h;
    public final String[] n;
    public final int[] r;
    public final ia9[] s;
    public final ia9[] w;
    public final int[] x;
    public final int[] y;

    public yob(Context context, int i) {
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
        this.s = new ia9[6];
        this.w = new ia9[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new la9[2];
        this.H = 1.0f;
        String[] strArr = {kh6.M0(2131743901, null), kh6.M0(2131743900, null), kh6.M0(2131743905, null), kh6.M0(2131743902, null), kh6.M0(2131743904, null), kh6.M0(2131743903, null)};
        int i3 = nwb.c9;
        int[] iArr = {i3, i3, i3, i3, nwb.Y5, nwb.d9};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(bm.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(bm.M(2.0f));
        xob xobVar = new xob(this, context);
        this.h = xobVar;
        this.a = nwb.x0(null, nwb.j5, false);
        xobVar.setMinValue(0);
        xobVar.setDrawDividers(false);
        boolean isEmpty = xi7.s1(i).I0.isEmpty();
        xobVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        xobVar.setAllItemsCount(i2);
        xobVar.setWrapSelectorWheel(true);
        xobVar.setFormatter(new wob(this));
        xobVar.setOnValueChangedListener(new wob(this));
        xobVar.setImportantForAccessibility(2);
        xobVar.setValue(bna.m(i));
        addView(xobVar, k1f.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.F[i4] = new ImageView(context);
            addView(this.F[i4], k1f.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        ia9 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        bm.W3(this.F[0], true, 0.5f, true, false);
        bm.W3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final ia9 a(int i) {
        int i2;
        ia9[] ia9VarArr = this.s;
        if (ia9VarArr[i] == null) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                i2 = 2131624244;
                            } else {
                                i2 = 2131624242;
                            }
                        } else {
                            i2 = 2131624241;
                        }
                    } else {
                        i2 = 2131624243;
                    }
                } else {
                    i2 = 2131623978;
                }
            } else {
                i2 = 2131624245;
            }
            ia9VarArr[i] = new ia9(i2, bm.M(28.0f), bm.M(28.0f), true, null);
            c(i);
        }
        return ia9VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L == null && this.K != (value = this.h.getValue())) {
            this.K = value;
            int i = (this.E + 1) % 2;
            ia9 a = a(value);
            la9[] la9VarArr = this.F;
            if (a != null) {
                if (la9VarArr[i].getVisibility() != 0) {
                    a.J(0, false, false);
                }
                la9VarArr[i].setAnimation(a);
                la9VarArr[i].d();
            } else {
                la9VarArr[i].a();
            }
            bm.W3(la9VarArr[this.E], false, 0.5f, true, true);
            bm.W3(la9VarArr[i], true, 0.5f, true, true);
            this.E = i;
            n7b n7bVar = new n7b(this, (byte) 26);
            this.L = n7bVar;
            bm.g3(n7bVar, 150L);
        }
    }

    public final void c(int i) {
        ia9[] ia9VarArr = this.s;
        if (ia9VarArr[i] != null) {
            int f = vo2.f(0.9f, nwb.x0(null, nwb.d6, false), nwb.x0(null, nwb.c9, false));
            int i2 = nwb.e9;
            int x0 = nwb.x0(null, i2, false);
            ia9 ia9Var = ia9VarArr[i];
            ia9[] ia9VarArr2 = this.w;
            ia9 ia9Var2 = ia9VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (ia9Var != ia9Var2 || x0 != iArr2[i] || f != iArr[i]) {
                ia9VarArr2[i] = ia9Var;
                iArr2[i] = x0;
                iArr[i] = f;
                if (i == 2) {
                    ia9VarArr[i].M(f, "Arrow");
                    ia9VarArr[i].M(x0, "Box2");
                    ia9VarArr[i].M(x0, "Box1");
                    return;
                }
                lxb.x(this, ia9VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int E;
        float f;
        super.onDraw(canvas);
        xob xobVar = this.h;
        if (xobVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.G;
        la9[] la9VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    la9VarArr[0].invalidate();
                    la9VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                la9VarArr[0].invalidate();
                la9VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = nwb.M6;
        int x0 = nwb.x0(null, i, false);
        Paint paint = this.b;
        paint.setColor(x0);
        int x02 = nwb.x0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(x02);
        int D = js8.D(16.0f, bm.M(21.0f) + bm.M(132.0f), getMeasuredWidth());
        int M = bm.M(21.0f);
        float f5 = M;
        float E2 = js8.E(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, E2, D, getMeasuredHeight() - E);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[xobVar.getValue()];
            this.H = 1.0f;
            this.I = vo2.f(0.9f, nwb.x0(null, nwb.d6, false), nwb.x0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[xobVar.getValue()] != this.J) {
                this.I = vo2.f(this.H, this.I, vo2.f(0.9f, nwb.x0(null, nwb.d6, false), nwb.x0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[xobVar.getValue()];
            }
        }
        float f6 = this.H;
        if (f6 != f) {
            float f7 = f6 + 0.16f;
            this.H = f7;
            if (f7 > f) {
                this.H = f;
            } else {
                invalidate();
            }
        }
        int i3 = this.I;
        int i4 = nwb.d6;
        int f8 = vo2.f(this.H, i3, vo2.f(0.9f, nwb.x0(null, i4, false), nwb.x0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint3);
        paint3.setColor(nwb.x0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, E2, D - bm.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-bm.M(1.0f), -bm.M(1.0f));
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(nwb.x0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), bm.M(15.0f), paint3);
        float centerY = rectF.centerY() - bm.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + bm.M(23.0f) + 0.0f, centerY, rectF.right - bm.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + bm.M(6.0f);
        canvas.drawLine(rectF.left + bm.M(23.0f) + 0.0f, centerY2, rectF.right - bm.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            xob xobVar = this.h;
            int value = xobVar.getValue() + 1;
            setContentDescription(this.n[(value > xobVar.getMaxValue() || value < 0) ? 0 : 0]);
            xobVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int x0 = nwb.x0(null, nwb.j5, false);
        this.a = x0;
        xob xobVar = this.h;
        xobVar.setTextColor(x0);
        xobVar.invalidate();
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
