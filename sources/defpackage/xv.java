package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class xv implements doc {
    public final byte a;
    public final Object b;

    public xv(Object obj, byte b) {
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
                bw bwVar = (bw) obj;
                bwVar.x = i;
                bwVar.d.invalidate();
                return;
            case 1:
                ((sv5) obj).I = i;
                return;
            case 2:
                vz7 vz7Var = (vz7) obj;
                LinearLayout linearLayout = vz7Var.d;
                doc docVar = vz7Var.c;
                if (docVar != null) {
                    docVar.a(i);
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
                bw bwVar = (bw) obj;
                float measuredWidth = bwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    bwVar.w = z00.c(bwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    bwVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                sv5 sv5Var = (sv5) obj;
                wx0 wx0Var = sv5Var.e;
                wx0Var.b = f;
                wx0Var.c = i;
                wx0Var.invalidate();
                float measuredWidth2 = sv5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (sv5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                vz7 vz7Var = (vz7) obj;
                vz7Var.h = i;
                vz7Var.n = f;
                if (vz7Var.d.getChildAt(i) != null) {
                    vz7Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    vz7Var.invalidate();
                    doc docVar = vz7Var.c;
                    if (docVar != null) {
                        docVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                fy8 fy8Var = (fy8) obj;
                if (!fy8Var.a && Math.abs(i - fy8Var.x) == 1) {
                    int i6 = fy8Var.x;
                    if (i > i6) {
                        fy8Var.i(0, 1, 1);
                    } else if (i < i6) {
                        fy8Var.i(1, 0, 0);
                        fy8Var.i(2, 0, -1);
                    }
                }
                int i7 = fy8Var.x;
                int i8 = fy8Var.y;
                fy8Var.x = i;
                fy8Var.y = i2;
                if (i7 != i || i8 != i2) {
                    fy8Var.I = true;
                    fy8Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                q9a q9aVar = (q9a) obj;
                if (q9aVar.x) {
                    k9a k9aVar = q9aVar.h;
                    k9aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = k9aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            k9aVar.N = null;
                        }
                        float f3 = (k9aVar.s / 2.0f) + ((-k9aVar.getMeasuredWidth()) / 2.0f) + ((i3 + k9aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (k9aVar.s / 2.0f) + ((-k9aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + k9aVar.n));
                        } else {
                            f2 = (k9aVar.s / 2.0f) + ((-k9aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + k9aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            k9aVar.e = f3;
                        } else {
                            k9aVar.e = ol.S1(f3, f2, f);
                        }
                        k9aVar.M = false;
                        k9aVar.invalidate();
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
                sv5 sv5Var = (sv5) obj;
                if (i == 1) {
                    sv5Var.L = true;
                    sv5Var.d.getCurrentItem();
                    sv5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (sv5Var.L) {
                        sv5Var.L = false;
                    }
                    if (sv5Var.x != sv5Var.d.getCurrentItem()) {
                        sv5Var.x = sv5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                vz7 vz7Var = (vz7) obj;
                if (i == 0) {
                    vz7Var.d(vz7Var.e.getCurrentItem(), 0);
                }
                doc docVar = vz7Var.c;
                if (docVar != null) {
                    docVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                q9a q9aVar = (q9a) obj;
                if (i == 1) {
                    q9aVar.x = true;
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
