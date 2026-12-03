package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class yv implements eoc {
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
                ((uv5) obj).I = i;
                return;
            case 2:
                wz7 wz7Var = (wz7) obj;
                LinearLayout linearLayout = wz7Var.d;
                eoc eocVar = wz7Var.c;
                if (eocVar != null) {
                    eocVar.a(i);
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
                ((mwb) obj).c0.invalidate();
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
                uv5 uv5Var = (uv5) obj;
                xx0 xx0Var = uv5Var.e;
                xx0Var.b = f;
                xx0Var.c = i;
                xx0Var.invalidate();
                float measuredWidth2 = uv5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (uv5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                wz7 wz7Var = (wz7) obj;
                wz7Var.h = i;
                wz7Var.n = f;
                if (wz7Var.d.getChildAt(i) != null) {
                    wz7Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    wz7Var.invalidate();
                    eoc eocVar = wz7Var.c;
                    if (eocVar != null) {
                        eocVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                hy8 hy8Var = (hy8) obj;
                if (!hy8Var.a && Math.abs(i - hy8Var.x) == 1) {
                    int i6 = hy8Var.x;
                    if (i > i6) {
                        hy8Var.i(0, 1, 1);
                    } else if (i < i6) {
                        hy8Var.i(1, 0, 0);
                        hy8Var.i(2, 0, -1);
                    }
                }
                int i7 = hy8Var.x;
                int i8 = hy8Var.y;
                hy8Var.x = i;
                hy8Var.y = i2;
                if (i7 != i || i8 != i2) {
                    hy8Var.I = true;
                    hy8Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                r9a r9aVar = (r9a) obj;
                if (r9aVar.x) {
                    l9a l9aVar = r9aVar.h;
                    l9aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = l9aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            l9aVar.N = null;
                        }
                        float f3 = (l9aVar.s / 2.0f) + ((-l9aVar.getMeasuredWidth()) / 2.0f) + ((i3 + l9aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (l9aVar.s / 2.0f) + ((-l9aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + l9aVar.n));
                        } else {
                            f2 = (l9aVar.s / 2.0f) + ((-l9aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + l9aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            l9aVar.e = f3;
                        } else {
                            l9aVar.e = pl.T1(f3, f2, f);
                        }
                        l9aVar.M = false;
                        l9aVar.invalidate();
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
                uv5 uv5Var = (uv5) obj;
                if (i == 1) {
                    uv5Var.L = true;
                    uv5Var.d.getCurrentItem();
                    uv5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (uv5Var.L) {
                        uv5Var.L = false;
                    }
                    if (uv5Var.x != uv5Var.d.getCurrentItem()) {
                        uv5Var.x = uv5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                wz7 wz7Var = (wz7) obj;
                if (i == 0) {
                    wz7Var.d(wz7Var.e.getCurrentItem(), 0);
                }
                eoc eocVar = wz7Var.c;
                if (eocVar != null) {
                    eocVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                r9a r9aVar = (r9a) obj;
                if (i == 1) {
                    r9aVar.x = true;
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
