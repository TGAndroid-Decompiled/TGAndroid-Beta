package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class xpd implements View.OnApplyWindowInsetsListener {
    public final ppd a;
    public rqd b;

    public xpd(FrameLayout frameLayout, ppd ppdVar) {
        rqd rqdVar;
        hqd dqdVar;
        this.a = ppdVar;
        WeakHashMap weakHashMap = m4d.a;
        rqd a = f4d.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                dqdVar = new gqd(a);
            } else if (i >= 30) {
                dqdVar = new fqd(a);
            } else if (i >= 29) {
                dqdVar = new eqd(a);
            } else {
                dqdVar = new dqd(a);
            }
            rqdVar = dqdVar.b();
        } else {
            rqdVar = null;
        }
        this.b = rqdVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = rqd.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        rqd h = rqd.h(view, windowInsets);
        oqd oqdVar = h.a;
        rqd rqdVar = this.b;
        if (rqdVar == null) {
            WeakHashMap weakHashMap = m4d.a;
            rqdVar = f4d.a(view);
            this.b = rqdVar;
        }
        if (rqdVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            ppd i = ypd.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                rqd rqdVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    b36 f = oqdVar.f(i2);
                    b36 f2 = rqdVar2.a.f(i2);
                    int i3 = f.a;
                    int i4 = f.d;
                    int i5 = f.c;
                    int i6 = f.b;
                    int i7 = f2.a;
                    int i8 = f2.d;
                    int i9 = f2.c;
                    int i10 = f2.b;
                    if (i3 <= i7 && i6 <= i10 && i5 <= i9 && i4 <= i8) {
                        iArr = iArr2;
                        z = false;
                    } else {
                        iArr = iArr2;
                        z = true;
                    }
                    if (i3 >= i7 && i6 >= i10 && i5 >= i9 && i4 >= i8) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z != z2) {
                        if (z) {
                            iArr[0] = iArr[0] | i2;
                        } else {
                            iArr3[0] = iArr3[0] | i2;
                        }
                    }
                    i2 <<= 1;
                    iArr2 = iArr;
                }
                int i11 = iArr2[0];
                int i12 = iArr3[0];
                int i13 = i11 | i12;
                if (i13 == 0) {
                    this.b = h;
                    if (view.getTag(2131296689) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    rqd rqdVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = ypd.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = ypd.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = ypd.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = ypd.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    cqd cqdVar = new cqd(i13, interpolator, j);
                    cqdVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(cqdVar.a.a());
                    b36 f3 = oqdVar.f(i13);
                    b36 f4 = rqdVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    e6b e6bVar = new e6b(b36.b(min, min2, min3, Math.min(i18, i19)), b36.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 9);
                    ypd.f(view, cqdVar, h, false);
                    duration.addUpdateListener(new wpd(cqdVar, h, rqdVar3, i13, view));
                    duration.addListener(new fh8((Object) cqdVar, view, (byte) 27));
                    ig1 ig1Var = new ig1(view, cqdVar, e6bVar, duration, (byte) 1);
                    if (view != null) {
                        ga8 ga8Var = new ga8(view, ig1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(ga8Var);
                        view.addOnAttachStateChangeListener(ga8Var);
                    } else {
                        uod.j("view == null");
                    }
                    this.b = h;
                    if (view.getTag(2131296689) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            }
        }
        return windowInsets;
    }
}
