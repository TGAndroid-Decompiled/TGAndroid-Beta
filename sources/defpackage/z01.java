package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class z01 extends ve4 {
    public final byte o = 0;
    public final Rect p;
    public final View q;

    public z01(d11 d11Var, d11 d11Var2) {
        super(d11Var2);
        this.q = d11Var;
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                d11 d11Var = (d11) view;
                ArrayList arrayList = d11Var.V;
                if (d11Var.c0 >= 0.5f) {
                    l4a l4aVar = d11Var.m0;
                    if (l4aVar != null && l4aVar.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        c11 c11Var = (c11) arrayList.get(size);
                        float f3 = c11Var.i;
                        RectF rectF = c11Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = c11Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - cn.M(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            default:
                nn9 nn9Var = (nn9) view;
                if (Math.abs(f - nn9Var.o0) <= cn.M(30.0f) && Math.abs(f2 - nn9Var.n0) <= cn.M(30.0f) && !nn9Var.b() && !nn9Var.y0) {
                    return 0;
                }
                if (Math.abs(f - nn9Var.p0) <= cn.M(30.0f) && Math.abs(f2 - nn9Var.n0) <= cn.M(30.0f) && !nn9Var.b() && !nn9Var.y0) {
                    return 2;
                }
                if (Math.abs(f - nn9Var.m0) <= cn.M(60.0f) && Math.abs(f2 - nn9Var.n0) <= cn.M(60.0f)) {
                    return 1;
                }
                return Integer.MIN_VALUE;
        }
    }

    @Override
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                d11 d11Var = (d11) view;
                ArrayList arrayList2 = d11Var.V;
                if (d11Var.c0 >= 0.5f) {
                    l4a l4aVar = d11Var.m0;
                    if (l4aVar != null && !l4aVar.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        c11 c11Var = (c11) arrayList2.get(i);
                        if (Math.abs(c11Var.i) < 0.4f && !c11Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!c11Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                nn9 nn9Var = (nn9) view;
                if (!nn9Var.b() && !nn9Var.y0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!nn9Var.b() && !nn9Var.y0) {
                    arrayList.add(2);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        int i3;
        boolean z;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                d11 d11Var = (d11) view;
                ArrayList arrayList = d11Var.V;
                if (i2 != 16) {
                    return false;
                }
                if (i == 1) {
                    v01 v01Var = d11Var.a;
                    if (v01Var != null) {
                        v01Var.f();
                    }
                    d11Var.a(false);
                } else {
                    if (i >= 2000) {
                        i3 = i - 2000;
                        z = true;
                    } else if (i < 1000) {
                        return false;
                    } else {
                        i3 = i - 1000;
                        z = false;
                    }
                    if (i3 < 0 || i3 >= arrayList.size()) {
                        return false;
                    }
                    c11 c11Var = (c11) arrayList.get(i3);
                    v01 v01Var2 = d11Var.a;
                    if (z) {
                        if (v01Var2 != null) {
                            v01Var2.g(c11Var.c, new x0(this, c11Var, (byte) 12));
                        }
                    } else if (v01Var2 != null) {
                        d11Var.a(false);
                        c11Var.getClass();
                        d11Var.a.e(c11Var.c);
                    }
                }
                return true;
            default:
                nn9 nn9Var = (nn9) view;
                if (nn9Var.a == null || nn9Var.y0 || i2 != 16) {
                    return false;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2 || nn9Var.b()) {
                            return false;
                        }
                        nn9Var.d(180.0f);
                        ((sub) nn9Var.a).b();
                    } else if (nn9Var.b()) {
                        ((sub) nn9Var.a).a();
                    } else if (nn9Var.v0) {
                        nn9Var.v0 = false;
                        nn9Var.D0 = false;
                        nn9Var.z0 = SystemClock.elapsedRealtime();
                        nn9Var.y0 = true;
                        ((sub) nn9Var.a).e(false);
                        nn9Var.invalidate();
                    } else {
                        boolean z2 = nn9Var.s0;
                        mn9 mn9Var = nn9Var.a;
                        if (z2) {
                            if (((sub) mn9Var).a.Z()) {
                                nn9Var.V = 0L;
                                nn9Var.U = System.currentTimeMillis();
                                nn9Var.E0 = false;
                                ((sub) nn9Var.a).f(new h99(this, (byte) 18), false);
                            }
                        } else {
                            ((sub) mn9Var).d();
                        }
                    }
                } else if (nn9Var.b()) {
                    return false;
                } else {
                    if (nn9Var.v0 && nn9Var.E0) {
                        nn9Var.D0 = false;
                        nn9Var.K0.f(true, 1.0f);
                        ss5 ss5Var = ((sub) nn9Var.a).a.X0;
                        ss5Var.a.t(xo6.M0(2131744108, null), true, true);
                        ss5Var.invalidate();
                        nn9Var.invalidate();
                    } else {
                        ((sub) nn9Var.a).c();
                    }
                }
                return true;
        }
    }

    @Override
    public final void l(int i, v4 v4Var) {
        int i2;
        boolean z;
        String k;
        String k2;
        String M0;
        String M02;
        byte b = this.o;
        String str = "";
        View view = this.q;
        Rect rect = this.p;
        boolean z2 = true;
        switch (b) {
            case 0:
                d11 d11Var = (d11) view;
                ArrayList arrayList = d11Var.V;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i == 1) {
                    l4a l4aVar = d11Var.m0;
                    if (l4aVar != null) {
                        rect.set(l4aVar.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(xo6.M0(2131753054, null));
                    return;
                }
                if (i >= 2000) {
                    i2 = i - 2000;
                    z = true;
                } else if (i >= 1000) {
                    i2 = i - 1000;
                    z = false;
                } else {
                    rect.set(0, 0, 1, 1);
                    v4Var.h(rect);
                    v4Var.p(false);
                    return;
                }
                if (i2 >= 0 && i2 < arrayList.size()) {
                    c11 c11Var = (c11) arrayList.get(i2);
                    u01 u01Var = c11Var.c;
                    RectF rectF = c11Var.a;
                    if (u01Var != null && u01Var.b() != null) {
                        str = c11Var.c.b();
                    }
                    if (z) {
                        Rect bounds = c11Var.d.l.getBounds();
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + cn.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + cn.M(24.0f) + bounds.bottom));
                        v4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            k2 = xo6.M0(2131751964, null);
                        } else {
                            k2 = y50.k(new StringBuilder(xo6.M0(2131751964, null)), ", ", str);
                        }
                        v4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = xo6.M0(2131747379, null);
                    } else {
                        k = y50.k(new StringBuilder(xo6.M0(2131747379, null)), ", ", str);
                    }
                    v4Var.j(k);
                    return;
                }
                rect.set(0, 0, 1, 1);
                v4Var.h(rect);
                v4Var.p(false);
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                nn9 nn9Var = (nn9) view;
                v4Var.i("android.widget.Button");
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            rect.set(0, 0, 1, 1);
                            v4Var.h(rect);
                            v4Var.p(false);
                            v4Var.j("");
                            return;
                        }
                        int M = cn.M(22.0f);
                        float f = nn9Var.p0;
                        float f2 = M;
                        float f3 = nn9Var.n0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(xo6.M0(2131754747, null));
                        if (nn9Var.y0 || nn9Var.b()) {
                            z2 = false;
                        }
                        accessibilityNodeInfo.setEnabled(z2);
                        if (z2) {
                            v4Var.b(s4.e);
                            return;
                        }
                        return;
                    }
                    int M2 = cn.M(40.0f);
                    float f4 = nn9Var.m0;
                    float f5 = M2;
                    float f6 = nn9Var.n0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (nn9Var.b()) {
                        M02 = xo6.M0(2131745193, null);
                    } else if (nn9Var.v0) {
                        M02 = xo6.M0(2131754749, null);
                    } else if (nn9Var.s0) {
                        M02 = xo6.M0(2131754753, null);
                    } else {
                        M02 = xo6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!nn9Var.y0);
                    if (!nn9Var.y0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = cn.M(22.0f);
                float f7 = nn9Var.o0;
                float f8 = M3;
                float f9 = nn9Var.n0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (nn9Var.v0 && nn9Var.E0) {
                    M0 = xo6.M0(2131754841, null);
                } else {
                    M0 = xo6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (nn9Var.y0 || nn9Var.b()) {
                    z2 = false;
                }
                accessibilityNodeInfo.setEnabled(z2);
                if (z2) {
                    v4Var.b(s4.e);
                    return;
                }
                return;
        }
    }

    public z01(nn9 nn9Var, nn9 nn9Var2) {
        super(nn9Var2);
        this.q = nn9Var;
        this.p = new Rect();
    }
}
