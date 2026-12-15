package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class wh8 extends ul8 {
    public final ci8 a;

    public wh8(ci8 ci8Var) {
        this.a = ci8Var;
    }

    @Override
    public final int D(int i, bpc bpcVar) {
        int c0;
        boolean z;
        ci8 ci8Var = this.a;
        ArrayList arrayList = ci8Var.f;
        ArrayList arrayList2 = ci8Var.c;
        lu6 lu6Var = ci8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (lu6Var != null) {
            if (i >= 0 && i < lu6Var.e.size()) {
                wu6 wu6Var = (wu6) lu6Var.e.get(i);
                c0 = ci8Var.c0(-1, wu6Var);
                if (c0 == -1) {
                    wu6Var.s = bpcVar;
                    c0 = arrayList2.indexOf(Integer.valueOf(wu6Var.C));
                    z = true;
                } else {
                    wu6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            av6 av6Var = (av6) arrayList.get(i);
            c0 = ci8Var.c0(-1, av6Var);
            if (c0 == -1) {
                av6Var.s = bpcVar;
                c0 = arrayList2.indexOf(av6Var.B);
                z = true;
            } else {
                av6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = ci8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = ci8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                wg8 wg8Var = (wg8) childAt;
                if (ci8Var.e) {
                    i2 = c0;
                }
                wg8Var.d(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        ci8Var.o0(i3);
        ci8Var.t0.h();
        return c0;
    }

    @Override
    public final void F() {
        ci8 ci8Var = this.a;
        int childCount = ci8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ci8Var.L.getChildAt(i);
            if (childAt instanceof wg8) {
                ((wg8) childAt).k(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        ci8 ci8Var = this.a;
        ArrayList arrayList = ci8Var.f;
        lu6 lu6Var = ci8Var.K;
        if (ci8Var.b.isEmpty()) {
            if (lu6Var != null) {
                if (i >= 0 && i < lu6Var.e.size()) {
                    wu6 wu6Var = (wu6) lu6Var.e.get(i);
                    wu6Var.s = bpcVar;
                    ci8Var.c0(-1, wu6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                av6 av6Var = (av6) arrayList.get(i);
                av6Var.s = bpcVar;
                ci8Var.c0(-1, av6Var);
            } else {
                return;
            }
        }
        ci8Var.k0(i2, z);
    }

    @Override
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ci8 ci8Var = this.a;
        wg8 e0 = ci8Var.e0(i);
        if (e0 != null) {
            mf0 imageView = e0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            bm8 bm8Var = new bm8();
            bm8Var.b = iArr[0];
            bm8Var.c = iArr[1];
            bm8Var.d = ci8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            bm8Var.a = imageReceiver;
            bm8Var.e = imageReceiver.p();
            bm8Var.k = e0.getScale();
            e0.k(false);
            return bm8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        ci8 ci8Var = this.a;
        ArrayList arrayList = ci8Var.c;
        HashMap hashMap = ci8Var.b;
        if (obj instanceof wu6) {
            obj2 = Integer.valueOf(((wu6) obj).C);
        } else if (obj instanceof av6) {
            obj2 = ((av6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (ci8Var.e) {
                ci8Var.n0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        ci8 ci8Var = this.a;
        lu6 lu6Var = ci8Var.K;
        wg8 e0 = ci8Var.e0(i);
        if (e0 != null) {
            if (lu6Var != null) {
                mf0 imageView = e0.getImageView();
                imageView.r();
                wu6 wu6Var = (wu6) lu6Var.e.get(i);
                String str = wu6Var.c;
                int i2 = wu6Var.C;
                if (str != null) {
                    imageView.p(str, null, gyb.L4);
                    return;
                } else if (wu6Var.I != null) {
                    imageView.s(wu6Var.J, wu6Var.K, true);
                    if (wu6Var.b && !wu6Var.d()) {
                        StringBuilder l = ss9.l(i2, "vthumb://", ":");
                        l.append(wu6Var.I);
                        imageView.p(l.toString(), null, gyb.L4);
                        return;
                    }
                    StringBuilder l2 = ss9.l(i2, "thumb://", ":");
                    l2.append(wu6Var.I);
                    imageView.p(l2.toString(), null, gyb.L4);
                    return;
                } else {
                    imageView.setImageDrawable(gyb.L4);
                    return;
                }
            }
            e0.h((av6) ci8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        ci8 ci8Var = this.a;
        int childCount = ci8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ci8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                wg8 wg8Var = (wg8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                lu6 lu6Var = ci8Var.K;
                if (lu6Var == null ? !(intValue < 0 || intValue >= ci8Var.f.size()) : !(intValue < 0 || intValue >= lu6Var.e.size())) {
                    if (intValue == i) {
                        wg8Var.k(true);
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
    public final yt5 k(int i) {
        wg8 e0 = this.a.e0(i);
        if (e0 != null) {
            return e0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        ci8 ci8Var = this.a;
        ci8Var.t0.l(0, true, true);
        ci8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        ci8 ci8Var = this.a;
        ArrayList arrayList = ci8Var.f;
        HashMap hashMap = ci8Var.b;
        lu6 lu6Var = ci8Var.K;
        if (lu6Var != null) {
            if (i >= 0 && i < lu6Var.e.size() && hashMap.containsKey(Integer.valueOf(((wu6) lu6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((av6) arrayList.get(i)).B)) {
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
