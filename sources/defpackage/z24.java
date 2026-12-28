package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class z24 implements kc4, af9, z2a, y55 {
    public final byte a;
    public final t54 b;

    public z24(t54 t54Var, byte b) {
        this.a = b;
        this.b = t54Var;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        this.b.R();
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        h54 h54Var;
        byte b = this.a;
        t54 t54Var = this.b;
        switch (b) {
            case 2:
                a54 a54Var = t54Var.m0;
                int i7 = t54Var.g1;
                z44 z44Var = t54Var.r0;
                c54 c54Var = t54Var.o0;
                if (i != t54Var.w0 || !z44Var.y.isEmpty()) {
                    t54Var.l0.I0();
                    t54Var.t0.k(i, 0);
                    if (i != t54Var.v0 && i != t54Var.w0) {
                        ArrayList arrayList = gj7.w1(i7).D3;
                        t54Var.n0.H((String) arrayList.get(i - t54Var.x0));
                        int i8 = i - t54Var.x0;
                        if (i8 > 0) {
                            c54Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - t54Var.x0 < arrayList.size() - 1) {
                            c54Var.a((String) arrayList.get((i - t54Var.x0) + 1), true);
                        }
                    } else {
                        t54Var.s0.d.setText("");
                        if (i == t54Var.w0 && (i3 = z44Var.M) >= 1) {
                            a54Var.g1(i3, -nm.M(4.0f));
                        } else {
                            v44 v44Var = t54Var.x1;
                            if (v44Var != null && v44Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            a54Var.g1(i2, 0);
                        }
                        if (i == t54Var.w0) {
                            ArrayList arrayList2 = gj7.w1(i7).D3;
                            if (!arrayList2.isEmpty()) {
                                c54Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    t54Var.C(2);
                    return;
                }
                return;
            default:
                h34 h34Var = t54Var.K0;
                ArrayList arrayList3 = t54Var.h1;
                o34 o34Var = t54Var.F0;
                l54 l54Var = t54Var.C0;
                j34 j34Var = t54Var.H0;
                if (!t54Var.W0) {
                    if (i == t54Var.L1) {
                        t54Var.x1.f(new g1f(t54Var.getContext(), new u34(t54Var), t54Var.B1, t54Var.C1, t54Var.D1, null, t54Var.d2));
                        return;
                    }
                    if (h34Var != null && (h54Var = h34Var.r) != null && h54Var.getSelectedCategory() != null) {
                        h34Var.b(null, false);
                        h54Var.R1(null);
                    }
                    if (i == t54Var.J1) {
                        j34Var.I0();
                        t54Var.E(l54Var.E("recent"), 0);
                        t54Var.C(0);
                        int i9 = t54Var.J1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = t54Var.I1;
                        }
                        o34Var.k(i9, i6);
                        return;
                    } else if (i == t54Var.K1) {
                        j34Var.I0();
                        t54Var.E(l54Var.E("fav"), 0);
                        t54Var.C(0);
                        int i10 = t54Var.K1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = t54Var.I1;
                        }
                        o34Var.k(i10, i5);
                        return;
                    } else if (i == t54Var.M1) {
                        j34Var.I0();
                        t54Var.E(l54Var.E("premium"), 0);
                        t54Var.C(0);
                        int i11 = t54Var.M1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = t54Var.I1;
                        }
                        o34Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - t54Var.I1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            t54Var.M0 = false;
                            j34Var.I0();
                            t54Var.E(l54Var.E(arrayList3.get(i12)), 0);
                            t54Var.C(0);
                            t54Var.m(0);
                            int i13 = t54Var.K1;
                            if (i13 <= 0 && (i13 = t54Var.J1) <= 0) {
                                i13 = t54Var.I1;
                            }
                            o34Var.k(i, i13);
                            t54Var.b2 = false;
                            t54Var.Y();
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean f(int i, View view) {
        String str;
        String str2;
        boolean z;
        boolean z2;
        String str3;
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        boolean z3;
        t54 t54Var = this.b;
        int i7 = t54Var.G1;
        int[] iArr = t54Var.H1;
        h44 h44Var = t54Var.T;
        x04 x04Var = t54Var.F1;
        if (view instanceof d54) {
            d54 d54Var = (d54) view;
            kg9 kg9Var = null;
            if (d54Var.b) {
                View I = h44Var.I(view);
                if (I != null) {
                    kg9Var = h44Var.W(I);
                }
                if (kg9Var != null && kg9Var.b() <= t54Var.getRecentEmoji().size()) {
                    t54Var.x1.n();
                }
                h44Var.J1(view);
                return true;
            } else if (d54Var.getSpan() == null && (str = (String) d54Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!d54Var.b) {
                    str2 = (String) nz3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (lt2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || f14.k.contains(replace)) {
                    t54Var.V1 = d54Var;
                    t54Var.Y1 = t54Var.W1;
                    t54Var.Z1 = t54Var.X1;
                    if (z) {
                        replace = t54.b(replace, str2);
                    } else {
                        int indexOf = lt2.a.indexOf(str2) + 1;
                        w04 w04Var = x04Var.c;
                        int[] iArr2 = w04Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            w04Var.invalidate();
                        }
                    }
                    x04Var.getClass();
                    w04 w04Var2 = x04Var.c;
                    int i8 = x04Var.e;
                    if (lt2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    x04Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = w04Var2.b;
                    int[] iArr3 = w04Var2.n;
                    w04Var2.f = z2;
                    w04Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = lt2.a(replace, -1, -1);
                        drawableArr[1] = lt2.a(w04Var2.e, 0, -2);
                        drawableArr[2] = lt2.a(w04Var2.e, 1, -2);
                        drawableArr[3] = lt2.a(w04Var2.e, 2, -2);
                        drawableArr[4] = lt2.a(w04Var2.e, 3, -2);
                        drawableArr[5] = lt2.a(w04Var2.e, 4, -2);
                        drawableArr[6] = lt2.a(w04Var2.e, -2, 0);
                        drawableArr[7] = lt2.a(w04Var2.e, -2, 1);
                        drawableArr[8] = lt2.a(w04Var2.e, -2, 2);
                        drawableArr[9] = lt2.a(w04Var2.e, -2, 3);
                        drawableArr[10] = lt2.a(w04Var2.e, -2, 4);
                        Pair c = lt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                w04Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                w04Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            w04Var2.K = z3;
                        }
                        w04Var2.M = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = t54.b(replace, (String) lt2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = nz3.f(str3);
                        }
                    }
                    w04Var2.invalidate();
                    int i12 = i8 * 6;
                    if (x04Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    x04Var.setWidth(nm.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (x04Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = nm.M(f);
                    if (x04Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    x04Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!x04Var.d) {
                        i9 = 0;
                    }
                    int M2 = nm.M(i9 + 30) + i13;
                    if (x04Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = nm.M(f3);
                    if (x04Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    d54Var.getLocationOnScreen(iArr);
                    if (!x04Var.d) {
                        int i15 = w04Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!nm.S1()) {
                            i10 = 1;
                        }
                        i5 = nm.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < nm.M(5.0f)) {
                        i5 = mq1.h(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = nm.q;
                        if (i18 > point.x - nm.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - nm.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (d54Var.getTop() < 0) {
                        i6 = d54Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (nm.S1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    w04Var2.setArrowX((nm.M(f2) - i19) + ((int) nm.O(0.5f)));
                    x04Var.setFocusable(true);
                    x04Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    t54Var.h.requestDisallowInterceptTouchEvent(true);
                    h44Var.j1(true);
                    h44Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void q(int i) {
        t54 t54Var = this.b;
        iu3 iu3Var = t54Var.m2;
        if (Build.VERSION.SDK_INT >= 31 && iu3Var != null) {
            if (esg.a(i, 4)) {
                iu3Var.h(t54Var.p2.e());
            }
            iu3Var.e(t54Var.n2, t54Var.getWidth(), t54Var.getHeight());
        }
    }

    @Override
    public final void a0(float f, int i) {
    }
}
