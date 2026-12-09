package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class yg8 extends xk8 {
    public final eh8 a;

    public yg8(eh8 eh8Var) {
        this.a = eh8Var;
    }

    @Override
    public final int D(int i, gnc gncVar) {
        int b0;
        boolean z;
        eh8 eh8Var = this.a;
        ArrayList arrayList = eh8Var.f;
        ArrayList arrayList2 = eh8Var.c;
        xt6 xt6Var = eh8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (xt6Var != null) {
            if (i >= 0 && i < xt6Var.e.size()) {
                hu6 hu6Var = (hu6) xt6Var.e.get(i);
                b0 = eh8Var.b0(-1, hu6Var);
                if (b0 == -1) {
                    hu6Var.s = gncVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(hu6Var.C));
                    z = true;
                } else {
                    hu6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            lu6 lu6Var = (lu6) arrayList.get(i);
            b0 = eh8Var.b0(-1, lu6Var);
            if (b0 == -1) {
                lu6Var.s = gncVar;
                b0 = arrayList2.indexOf(lu6Var.B);
                z = true;
            } else {
                lu6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = eh8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = eh8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                xf8 xf8Var = (xf8) childAt;
                if (eh8Var.e) {
                    i2 = b0;
                }
                xf8Var.c(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        eh8Var.n0(i3);
        eh8Var.t0.g();
        return b0;
    }

    @Override
    public final void F() {
        eh8 eh8Var = this.a;
        int childCount = eh8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = eh8Var.L.getChildAt(i);
            if (childAt instanceof xf8) {
                ((xf8) childAt).h(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        eh8 eh8Var = this.a;
        ArrayList arrayList = eh8Var.f;
        xt6 xt6Var = eh8Var.K;
        if (eh8Var.b.isEmpty()) {
            if (xt6Var != null) {
                if (i >= 0 && i < xt6Var.e.size()) {
                    hu6 hu6Var = (hu6) xt6Var.e.get(i);
                    hu6Var.s = gncVar;
                    eh8Var.b0(-1, hu6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                lu6 lu6Var = (lu6) arrayList.get(i);
                lu6Var.s = gncVar;
                eh8Var.b0(-1, lu6Var);
            } else {
                return;
            }
        }
        eh8Var.j0(i2, z);
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        eh8 eh8Var = this.a;
        xf8 d0 = eh8Var.d0(i);
        if (d0 != null) {
            lf0 imageView = d0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            el8 el8Var = new el8();
            el8Var.b = iArr[0];
            el8Var.c = iArr[1];
            el8Var.d = eh8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            el8Var.a = imageReceiver;
            el8Var.e = imageReceiver.p();
            el8Var.k = d0.getScale();
            d0.h(false);
            return el8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        eh8 eh8Var = this.a;
        ArrayList arrayList = eh8Var.c;
        HashMap hashMap = eh8Var.b;
        if (obj instanceof hu6) {
            obj2 = Integer.valueOf(((hu6) obj).C);
        } else if (obj instanceof lu6) {
            obj2 = ((lu6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (eh8Var.e) {
                eh8Var.m0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        eh8 eh8Var = this.a;
        xt6 xt6Var = eh8Var.K;
        xf8 d0 = eh8Var.d0(i);
        if (d0 != null) {
            if (xt6Var != null) {
                lf0 imageView = d0.getImageView();
                imageView.r();
                hu6 hu6Var = (hu6) xt6Var.e.get(i);
                String str = hu6Var.c;
                int i2 = hu6Var.C;
                if (str != null) {
                    imageView.p(str, null, nwb.R4);
                    return;
                } else if (hu6Var.I != null) {
                    imageView.s(hu6Var.J, hu6Var.K, true);
                    if (hu6Var.b && !hu6Var.d()) {
                        StringBuilder m = op9.m(i2, "vthumb://", ":");
                        m.append(hu6Var.I);
                        imageView.p(m.toString(), null, nwb.R4);
                        return;
                    }
                    StringBuilder m2 = op9.m(i2, "thumb://", ":");
                    m2.append(hu6Var.I);
                    imageView.p(m2.toString(), null, nwb.R4);
                    return;
                } else {
                    imageView.setImageDrawable(nwb.R4);
                    return;
                }
            }
            d0.f((lu6) eh8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        eh8 eh8Var = this.a;
        int childCount = eh8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = eh8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                xf8 xf8Var = (xf8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                xt6 xt6Var = eh8Var.K;
                if (xt6Var == null ? !(intValue < 0 || intValue >= eh8Var.f.size()) : !(intValue < 0 || intValue >= xt6Var.e.size())) {
                    if (intValue == i) {
                        xf8Var.h(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final ArrayList d() {
        return this.a.c;
    }

    @Override
    public final zs5 k(int i) {
        xf8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        eh8 eh8Var = this.a;
        eh8Var.t0.z(0, true, true);
        eh8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        eh8 eh8Var = this.a;
        ArrayList arrayList = eh8Var.f;
        HashMap hashMap = eh8Var.b;
        xt6 xt6Var = eh8Var.K;
        if (xt6Var != null) {
            if (i >= 0 && i < xt6Var.e.size() && hashMap.containsKey(Integer.valueOf(((hu6) xt6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((lu6) arrayList.get(i)).B)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final boolean y() {
        return this.a.F;
    }
}
