package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class yad implements View.OnApplyWindowInsetsListener {
    public final qad a;
    public sbd b;

    public yad(FrameLayout frameLayout, qad qadVar) {
        sbd sbdVar;
        ibd ebdVar;
        this.a = qadVar;
        WeakHashMap weakHashMap = aqc.a;
        sbd a = tpc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                ebdVar = new hbd(a);
            } else if (i >= 30) {
                ebdVar = new gbd(a);
            } else if (i >= 29) {
                ebdVar = new fbd(a);
            } else {
                ebdVar = new ebd(a);
            }
            sbdVar = ebdVar.b();
        } else {
            sbdVar = null;
        }
        this.b = sbdVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = sbd.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        sbd h = sbd.h(view, windowInsets);
        pbd pbdVar = h.a;
        sbd sbdVar = this.b;
        if (sbdVar == null) {
            WeakHashMap weakHashMap = aqc.a;
            sbdVar = tpc.a(view);
            this.b = sbdVar;
        }
        if (sbdVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            qad i = zad.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                sbd sbdVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    yv5 f = pbdVar.f(i2);
                    yv5 f2 = sbdVar2.a.f(i2);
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
                    sbd sbdVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = zad.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = zad.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = zad.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = zad.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    dbd dbdVar = new dbd(i13, interpolator, j);
                    dbdVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(dbdVar.a.a());
                    yv5 f3 = pbdVar.f(i13);
                    yv5 f4 = sbdVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    yxa yxaVar = new yxa(yv5.b(min, min2, min3, Math.min(i18, i19)), yv5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 8);
                    zad.f(view, dbdVar, h, false);
                    duration.addUpdateListener(new xad(dbdVar, h, sbdVar3, i13, view));
                    duration.addListener(new qj8((Object) dbdVar, view, (byte) 26));
                    oe1 oe1Var = new oe1(view, dbdVar, yxaVar, duration, (byte) 1);
                    if (view != null) {
                        i18 i18Var = new i18(view, oe1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(i18Var);
                        view.addOnAttachStateChangeListener(i18Var);
                    } else {
                        c9d.i("view == null");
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
