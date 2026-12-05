package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class yv implements tpc {
    public final byte a;
    public final Object b;

    public yv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cw cwVar = (cw) obj;
                cwVar.x = i;
                cwVar.d.invalidate();
                return;
            case 1:
                ((cw5) obj).I = i;
                return;
            case 2:
                d18 d18Var = (d18) obj;
                LinearLayout linearLayout = d18Var.d;
                tpc tpcVar = d18Var.c;
                if (tpcVar != null) {
                    tpcVar.a(i);
                }
                for (int i2 = 0; i2 < linearLayout.getChildCount(); i2++) {
                    View childAt = linearLayout.getChildAt(i2);
                    if (i2 == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    childAt.setSelected(z);
                }
                return;
            case 3:
            case 4:
                return;
            default:
                ((cyb) obj).c0.invalidate();
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        LinearLayout linearLayout;
        int i3;
        int i4;
        float f2;
        int i5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cw cwVar = (cw) obj;
                float measuredWidth = cwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    cwVar.w = a10.c(cwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    cwVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                cw5 cw5Var = (cw5) obj;
                xx0 xx0Var = cw5Var.e;
                xx0Var.b = f;
                xx0Var.c = i;
                xx0Var.invalidate();
                float measuredWidth2 = cw5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (cw5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                d18 d18Var = (d18) obj;
                d18Var.h = i;
                d18Var.n = f;
                if (d18Var.d.getChildAt(i) != null) {
                    d18Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    d18Var.invalidate();
                    tpc tpcVar = d18Var.c;
                    if (tpcVar != null) {
                        tpcVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                oz8 oz8Var = (oz8) obj;
                if (!oz8Var.a && Math.abs(i - oz8Var.x) == 1) {
                    int i6 = oz8Var.x;
                    if (i > i6) {
                        oz8Var.i(0, 1, 1);
                    } else if (i < i6) {
                        oz8Var.i(1, 0, 0);
                        oz8Var.i(2, 0, -1);
                    }
                }
                int i7 = oz8Var.x;
                int i8 = oz8Var.y;
                oz8Var.x = i;
                oz8Var.y = i2;
                if (i7 != i || i8 != i2) {
                    oz8Var.I = true;
                    oz8Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                zaa zaaVar = (zaa) obj;
                if (zaaVar.x) {
                    taa taaVar = zaaVar.h;
                    taaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = taaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            taaVar.N = null;
                        }
                        float f3 = (taaVar.s / 2.0f) + ((-taaVar.getMeasuredWidth()) / 2.0f) + ((i3 + taaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (taaVar.s / 2.0f) + ((-taaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + taaVar.n));
                        } else {
                            f2 = (taaVar.s / 2.0f) + ((-taaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + taaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            taaVar.e = f3;
                        } else {
                            taaVar.e = pl.T1(f3, f2, f);
                        }
                        taaVar.M = false;
                        taaVar.invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return;
            case 1:
                cw5 cw5Var = (cw5) obj;
                if (i == 1) {
                    cw5Var.L = true;
                    cw5Var.d.getCurrentItem();
                    cw5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (cw5Var.L) {
                        cw5Var.L = false;
                    }
                    if (cw5Var.x != cw5Var.d.getCurrentItem()) {
                        cw5Var.x = cw5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                d18 d18Var = (d18) obj;
                if (i == 0) {
                    d18Var.d(d18Var.e.getCurrentItem(), 0);
                }
                tpc tpcVar = d18Var.c;
                if (tpcVar != null) {
                    tpcVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                zaa zaaVar = (zaa) obj;
                if (i == 1) {
                    zaaVar.x = true;
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void d(int i) {
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }

    private final void h(int i) {
    }

    private final void i(int i) {
    }

    private final void g(float f, int i, int i2) {
    }
}
