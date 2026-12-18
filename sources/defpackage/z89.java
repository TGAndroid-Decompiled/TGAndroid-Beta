package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RadialProgress2;
public final class z89 extends xf0 implements mw5 {
    public final int K;
    public RadialProgress2 L;
    public ValueAnimator M;
    public float N;
    public long O;
    public boolean P;
    public final int Q;
    public final Paint R;
    public v89 S;
    public final f99 T;

    public z89(f99 f99Var, Context context, int i, Paint paint) {
        super(context);
        this.T = f99Var;
        this.K = cm.M(64.0f);
        this.O = -1L;
        this.Q = i;
        this.R = paint;
        setLayerNum(f99Var.p1);
    }

    @Override
    public final void a(v89 v89Var) {
        this.S = v89Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        f99 f99Var = this.T;
        if (f99Var.k1) {
            f99Var.invalidate();
        }
        v89 v89Var = this.S;
        if (v89Var != null) {
            v89Var.run();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        py6 py6Var;
        long j;
        f99 f99Var = this.T;
        float[] fArr = f99Var.S0;
        ArrayList arrayList = f99Var.f1;
        RectF rectF = f99Var.R0;
        qt8 qt8Var = f99Var.l1;
        if (qt8Var == null || !qt8Var.n) {
            if (this.L != null) {
                int k = f99Var.H0.k(this.Q);
                if (f99Var.m1) {
                    k--;
                }
                Drawable s = getImageReceiver().s();
                long j2 = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? !(s == null || (this.P && (!(s instanceof gn) || ((gn) s).d[4] <= 0))) : ((Float) arrayList.get(k)).floatValue() >= 1.0f) {
                    if (this.M == null) {
                        RadialProgress2 radialProgress2 = this.L;
                        if (radialProgress2.c) {
                            py6Var = radialProgress2.j;
                        } else {
                            py6Var = radialProgress2.i;
                        }
                        if (py6Var.w < 1.0f) {
                            radialProgress2.n(true, 1.0f);
                            j2 = 100;
                        }
                        this.N = this.L.E;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.M = ofFloat;
                        ofFloat.setStartDelay(j2);
                        this.M.setDuration(this.N * 250.0f);
                        this.M.setInterpolator(i83.f);
                        this.M.addUpdateListener(new v79(this, (byte) 1));
                        this.M.addListener(new fo(this, k, (byte) 7));
                        this.M.start();
                    }
                } else {
                    if (this.O < 0) {
                        this.O = System.currentTimeMillis();
                    } else {
                        long currentTimeMillis = System.currentTimeMillis() - this.O;
                        if (this.P) {
                            j = 250;
                        } else {
                            j = 750;
                        }
                        if (currentTimeMillis <= 250 + j && currentTimeMillis > j) {
                            this.L.E = i83.f.getInterpolation(((float) (currentTimeMillis - j)) / 250.0f);
                        }
                    }
                    if (f99Var.k1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                }
                int i = f99Var.q1;
                Paint paint = this.R;
                if (i == 0 && f99Var.r1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == f99Var.r1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = f99Var.q1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    f99Var.Q0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = f99Var.q1;
                        fArr[i2 + 4] = f99Var.r1;
                    }
                    f99Var.Q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(f99Var.Q0, paint);
                }
            }
            super.onDraw(canvas);
            RadialProgress2 radialProgress22 = this.L;
            if (radialProgress22 != null && radialProgress22.E > 0.0f) {
                radialProgress22.draw(canvas);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.L != null) {
            if (this.T.D0.getOccupyStatusBar()) {
                i5 = cm.m;
            } else {
                i5 = 0;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i5;
            int N = cm.N(80.0f);
            RadialProgress2 radialProgress2 = this.L;
            int i6 = this.K;
            int i7 = (i2 - currentActionBarHeight) - N;
            radialProgress2.o((i - i6) / 2, wz8.g(i7, i6, 2, currentActionBarHeight), (i + i6) / 2, ((i7 + i6) / 2) + currentActionBarHeight);
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        v89 v89Var = this.S;
        if (v89Var != null) {
            v89Var.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        v89 v89Var = this.S;
        if (v89Var != null) {
            v89Var.run();
        }
    }
}
