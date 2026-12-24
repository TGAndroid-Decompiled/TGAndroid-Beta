package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class yp8 extends wt8 {
    public final gq8 a;

    public yp8(gq8 gq8Var) {
        this.a = gq8Var;
    }

    @Override
    public final int D(int i, n0d n0dVar) {
        int i0;
        boolean z;
        gq8 gq8Var = this.a;
        ArrayList arrayList = gq8Var.f;
        ArrayList arrayList2 = gq8Var.c;
        q17 q17Var = gq8Var.N;
        int i2 = -1;
        int i3 = 1;
        if (q17Var != null) {
            if (i >= 0 && i < q17Var.e.size()) {
                a27 a27Var = (a27) q17Var.e.get(i);
                i0 = gq8Var.i0(-1, a27Var);
                if (i0 == -1) {
                    a27Var.s = n0dVar;
                    i0 = arrayList2.indexOf(Integer.valueOf(a27Var.C));
                    z = true;
                } else {
                    a27Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            e27 e27Var = (e27) arrayList.get(i);
            i0 = gq8Var.i0(-1, e27Var);
            if (i0 == -1) {
                e27Var.s = n0dVar;
                i0 = arrayList2.indexOf(e27Var.B);
                z = true;
            } else {
                e27Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = gq8Var.O.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = gq8Var.O.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                yo8 yo8Var = (yo8) childAt;
                if (gq8Var.e) {
                    i2 = i0;
                }
                yo8Var.e(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        gq8Var.u0(i3);
        gq8Var.w0.n();
        return i0;
    }

    @Override
    public final void F() {
        gq8 gq8Var = this.a;
        int childCount = gq8Var.O.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gq8Var.O.getChildAt(i);
            if (childAt instanceof yo8) {
                ((yo8) childAt).k(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        gq8 gq8Var = this.a;
        ArrayList arrayList = gq8Var.f;
        q17 q17Var = gq8Var.N;
        if (gq8Var.b.isEmpty()) {
            if (q17Var != null) {
                if (i >= 0 && i < q17Var.e.size()) {
                    a27 a27Var = (a27) q17Var.e.get(i);
                    a27Var.s = n0dVar;
                    gq8Var.i0(-1, a27Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                e27 e27Var = (e27) arrayList.get(i);
                e27Var.s = n0dVar;
                gq8Var.i0(-1, e27Var);
            } else {
                return;
            }
        }
        gq8Var.q0(i2, z);
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gq8 gq8Var = this.a;
        yo8 k0 = gq8Var.k0(i);
        if (k0 != null) {
            yg0 imageView = k0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            du8 du8Var = new du8();
            du8Var.b = iArr[0];
            du8Var.c = iArr[1];
            du8Var.d = gq8Var.O;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            du8Var.a = imageReceiver;
            du8Var.e = imageReceiver.o();
            du8Var.k = k0.getScale();
            k0.k(false);
            return du8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        gq8 gq8Var = this.a;
        ArrayList arrayList = gq8Var.c;
        HashMap hashMap = gq8Var.b;
        if (obj instanceof a27) {
            obj2 = Integer.valueOf(((a27) obj).C);
        } else if (obj instanceof e27) {
            obj2 = ((e27) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (gq8Var.e) {
                gq8Var.t0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        gq8 gq8Var = this.a;
        q17 q17Var = gq8Var.N;
        yo8 k0 = gq8Var.k0(i);
        if (k0 != null) {
            if (q17Var != null) {
                yg0 imageView = k0.getImageView();
                imageView.r();
                a27 a27Var = (a27) q17Var.e.get(i);
                String str = a27Var.c;
                int i2 = a27Var.C;
                if (str != null) {
                    imageView.p(str, null, l8c.L4);
                    return;
                } else if (a27Var.I != null) {
                    imageView.s(a27Var.J, a27Var.K, true);
                    if (a27Var.b && !a27Var.d()) {
                        StringBuilder k = xyb.k(i2, "vthumb://", ":");
                        k.append(a27Var.I);
                        imageView.p(k.toString(), null, l8c.L4);
                        return;
                    }
                    StringBuilder k2 = xyb.k(i2, "thumb://", ":");
                    k2.append(a27Var.I);
                    imageView.p(k2.toString(), null, l8c.L4);
                    return;
                } else {
                    imageView.setImageDrawable(l8c.L4);
                    return;
                }
            }
            k0.i((e27) gq8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        gq8 gq8Var = this.a;
        int childCount = gq8Var.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = gq8Var.O.getChildAt(i2);
            if (childAt.getTag() != null) {
                yo8 yo8Var = (yo8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                q17 q17Var = gq8Var.N;
                if (q17Var == null ? !(intValue < 0 || intValue >= gq8Var.f.size()) : !(intValue < 0 || intValue >= q17Var.e.size())) {
                    if (intValue == i) {
                        yo8Var.k(true);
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
    public final zz5 k(int i) {
        yo8 k0 = this.a.k0(i);
        if (k0 != null) {
            return k0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean t() {
        gq8 gq8Var = this.a;
        gq8Var.w0.L(0, true, true);
        gq8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        gq8 gq8Var = this.a;
        ArrayList arrayList = gq8Var.f;
        HashMap hashMap = gq8Var.b;
        q17 q17Var = gq8Var.N;
        if (q17Var != null) {
            if (i >= 0 && i < q17Var.e.size() && hashMap.containsKey(Integer.valueOf(((a27) q17Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((e27) arrayList.get(i)).B)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final boolean y() {
        return this.a.I;
    }
}
