package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class y01 extends te4 {
    public final byte o = 0;
    public final Rect p;
    public final View q;

    public y01(c11 c11Var, c11 c11Var2) {
        super(c11Var2);
        this.q = c11Var;
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                c11 c11Var = (c11) view;
                ArrayList arrayList = c11Var.V;
                if (c11Var.c0 >= 0.5f) {
                    k3a k3aVar = c11Var.m0;
                    if (k3aVar != null && k3aVar.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        b11 b11Var = (b11) arrayList.get(size);
                        float f3 = b11Var.i;
                        RectF rectF = b11Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = b11Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - cn.M(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            default:
                nm9 nm9Var = (nm9) view;
                if (Math.abs(f - nm9Var.o0) <= cn.M(30.0f) && Math.abs(f2 - nm9Var.n0) <= cn.M(30.0f) && !nm9Var.b() && !nm9Var.y0) {
                    return 0;
                }
                if (Math.abs(f - nm9Var.p0) <= cn.M(30.0f) && Math.abs(f2 - nm9Var.n0) <= cn.M(30.0f) && !nm9Var.b() && !nm9Var.y0) {
                    return 2;
                }
                if (Math.abs(f - nm9Var.m0) <= cn.M(60.0f) && Math.abs(f2 - nm9Var.n0) <= cn.M(60.0f)) {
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
                c11 c11Var = (c11) view;
                ArrayList arrayList2 = c11Var.V;
                if (c11Var.c0 >= 0.5f) {
                    k3a k3aVar = c11Var.m0;
                    if (k3aVar != null && !k3aVar.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        b11 b11Var = (b11) arrayList2.get(i);
                        if (Math.abs(b11Var.i) < 0.4f && !b11Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!b11Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                nm9 nm9Var = (nm9) view;
                if (!nm9Var.b() && !nm9Var.y0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!nm9Var.b() && !nm9Var.y0) {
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
                c11 c11Var = (c11) view;
                ArrayList arrayList = c11Var.V;
                if (i2 != 16) {
                    return false;
                }
                if (i == 1) {
                    u01 u01Var = c11Var.a;
                    if (u01Var != null) {
                        u01Var.f();
                    }
                    c11Var.a(false);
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
                    b11 b11Var = (b11) arrayList.get(i3);
                    u01 u01Var2 = c11Var.a;
                    if (z) {
                        if (u01Var2 != null) {
                            u01Var2.g(b11Var.c, new x0(this, b11Var, (byte) 12));
                        }
                    } else if (u01Var2 != null) {
                        c11Var.a(false);
                        b11Var.getClass();
                        c11Var.a.e(b11Var.c);
                    }
                }
                return true;
            default:
                nm9 nm9Var = (nm9) view;
                if (nm9Var.a == null || nm9Var.y0 || i2 != 16) {
                    return false;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2 || nm9Var.b()) {
                            return false;
                        }
                        nm9Var.d(180.0f);
                        ((utb) nm9Var.a).b();
                    } else if (nm9Var.b()) {
                        ((utb) nm9Var.a).a();
                    } else if (nm9Var.v0) {
                        nm9Var.v0 = false;
                        nm9Var.D0 = false;
                        nm9Var.z0 = SystemClock.elapsedRealtime();
                        nm9Var.y0 = true;
                        ((utb) nm9Var.a).e(false);
                        nm9Var.invalidate();
                    } else {
                        boolean z2 = nm9Var.s0;
                        mm9 mm9Var = nm9Var.a;
                        if (z2) {
                            if (((utb) mm9Var).a.Z()) {
                                nm9Var.V = 0L;
                                nm9Var.U = System.currentTimeMillis();
                                nm9Var.E0 = false;
                                ((utb) nm9Var.a).f(new s69(this, (byte) 20), false);
                            }
                        } else {
                            ((utb) mm9Var).d();
                        }
                    }
                } else if (nm9Var.b()) {
                    return false;
                } else {
                    if (nm9Var.v0 && nm9Var.E0) {
                        nm9Var.D0 = false;
                        nm9Var.K0.f(true, 1.0f);
                        os5 os5Var = ((utb) nm9Var.a).a.X0;
                        os5Var.a.t(uo6.M0(2131744111, null), true, true);
                        os5Var.invalidate();
                        nm9Var.invalidate();
                    } else {
                        ((utb) nm9Var.a).c();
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
                c11 c11Var = (c11) view;
                ArrayList arrayList = c11Var.V;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i == 1) {
                    k3a k3aVar = c11Var.m0;
                    if (k3aVar != null) {
                        rect.set(k3aVar.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(uo6.M0(2131753054, null));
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
                    b11 b11Var = (b11) arrayList.get(i2);
                    t01 t01Var = b11Var.c;
                    RectF rectF = b11Var.a;
                    if (t01Var != null && t01Var.b() != null) {
                        str = b11Var.c.b();
                    }
                    if (z) {
                        Rect bounds = b11Var.d.l.getBounds();
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + cn.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + cn.M(24.0f) + bounds.bottom));
                        v4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            k2 = uo6.M0(2131751964, null);
                        } else {
                            k2 = y50.k(new StringBuilder(uo6.M0(2131751964, null)), ", ", str);
                        }
                        v4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = uo6.M0(2131747382, null);
                    } else {
                        k = y50.k(new StringBuilder(uo6.M0(2131747382, null)), ", ", str);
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
                nm9 nm9Var = (nm9) view;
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
                        float f = nm9Var.p0;
                        float f2 = M;
                        float f3 = nm9Var.n0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(uo6.M0(2131754747, null));
                        if (nm9Var.y0 || nm9Var.b()) {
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
                    float f4 = nm9Var.m0;
                    float f5 = M2;
                    float f6 = nm9Var.n0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (nm9Var.b()) {
                        M02 = uo6.M0(2131745196, null);
                    } else if (nm9Var.v0) {
                        M02 = uo6.M0(2131754749, null);
                    } else if (nm9Var.s0) {
                        M02 = uo6.M0(2131754753, null);
                    } else {
                        M02 = uo6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!nm9Var.y0);
                    if (!nm9Var.y0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = cn.M(22.0f);
                float f7 = nm9Var.o0;
                float f8 = M3;
                float f9 = nm9Var.n0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (nm9Var.v0 && nm9Var.E0) {
                    M0 = uo6.M0(2131754841, null);
                } else {
                    M0 = uo6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (nm9Var.y0 || nm9Var.b()) {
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

    public y01(nm9 nm9Var, nm9 nm9Var2) {
        super(nm9Var2);
        this.q = nm9Var;
        this.p = new Rect();
    }
}
