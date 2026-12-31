package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class wag implements View.OnApplyWindowInsetsListener {
    public final oag a;
    public qbg b;

    public wag(FrameLayout frameLayout, oag oagVar) {
        qbg qbgVar;
        gbg cbgVar;
        this.a = oagVar;
        WeakHashMap weakHashMap = fqf.a;
        qbg a = ypf.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                cbgVar = new fbg(a);
            } else if (i >= 30) {
                cbgVar = new ebg(a);
            } else if (i >= 29) {
                cbgVar = new dbg(a);
            } else {
                cbgVar = new cbg(a);
            }
            qbgVar = cbgVar.b();
        } else {
            qbgVar = null;
        }
        this.b = qbgVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = qbg.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        qbg h = qbg.h(view, windowInsets);
        nbg nbgVar = h.a;
        qbg qbgVar = this.b;
        if (qbgVar == null) {
            WeakHashMap weakHashMap = fqf.a;
            qbgVar = ypf.a(view);
            this.b = qbgVar;
        }
        if (qbgVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            oag i = xag.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                qbg qbgVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    ut5 f = nbgVar.f(i2);
                    ut5 f2 = qbgVar2.a.f(i2);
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
                    qbg qbgVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = xag.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = xag.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = xag.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = xag.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    bbg bbgVar = new bbg(i13, interpolator, j);
                    bbgVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(bbgVar.a.a());
                    ut5 f3 = nbgVar.f(i13);
                    ut5 f4 = qbgVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    xc9 xc9Var = new xc9(ut5.b(min, min2, min3, Math.min(i18, i19)), ut5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 22);
                    xag.f(view, bbgVar, h, false);
                    duration.addUpdateListener(new vag(bbgVar, h, qbgVar3, i13, view));
                    duration.addListener(new j68((Object) bbgVar, view, (byte) 28));
                    fe1 fe1Var = new fe1(view, bbgVar, xc9Var, duration, (byte) 1);
                    if (view != null) {
                        sz7 sz7Var = new sz7(view, fe1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(sz7Var);
                        view.addOnAttachStateChangeListener(sz7Var);
                    } else {
                        scg.i("view == null");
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
