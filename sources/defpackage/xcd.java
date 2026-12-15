package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class xcd implements View.OnApplyWindowInsetsListener {
    public final pcd a;
    public rdd b;

    public xcd(FrameLayout frameLayout, pcd pcdVar) {
        rdd rddVar;
        hdd dddVar;
        this.a = pcdVar;
        WeakHashMap weakHashMap = vrc.a;
        rdd a = orc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                dddVar = new gdd(a);
            } else if (i >= 30) {
                dddVar = new fdd(a);
            } else if (i >= 29) {
                dddVar = new edd(a);
            } else {
                dddVar = new ddd(a);
            }
            rddVar = dddVar.b();
        } else {
            rddVar = null;
        }
        this.b = rddVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = rdd.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        rdd h = rdd.h(view, windowInsets);
        odd oddVar = h.a;
        rdd rddVar = this.b;
        if (rddVar == null) {
            WeakHashMap weakHashMap = vrc.a;
            rddVar = orc.a(view);
            this.b = rddVar;
        }
        if (rddVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            pcd i = ycd.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                rdd rddVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    xw5 f = oddVar.f(i2);
                    xw5 f2 = rddVar2.a.f(i2);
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
                    rdd rddVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = ycd.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = ycd.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = ycd.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = ycd.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    cdd cddVar = new cdd(i13, interpolator, j);
                    cddVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(cddVar.a.a());
                    xw5 f3 = oddVar.f(i13);
                    xw5 f4 = rddVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    hza hzaVar = new hza(xw5.b(min, min2, min3, Math.min(i18, i19)), xw5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 8);
                    ycd.f(view, cddVar, h, false);
                    duration.addUpdateListener(new wcd(cddVar, h, rddVar3, i13, view));
                    duration.addListener(new c98((Object) cddVar, view, (byte) 27));
                    re1 re1Var = new re1(view, cddVar, hzaVar, duration, (byte) 1);
                    if (view != null) {
                        f28 f28Var = new f28(view, re1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(f28Var);
                        view.addOnAttachStateChangeListener(f28Var);
                    } else {
                        bbd.f("view == null");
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
