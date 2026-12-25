package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zo8 extends ws8 {
    public final gp8 a;

    public zo8(gp8 gp8Var) {
        this.a = gp8Var;
    }

    @Override
    public final int D(int i, bzc bzcVar) {
        int i0;
        boolean z;
        gp8 gp8Var = this.a;
        ArrayList arrayList = gp8Var.f;
        ArrayList arrayList2 = gp8Var.c;
        b17 b17Var = gp8Var.N;
        int i2 = -1;
        int i3 = 1;
        if (b17Var != null) {
            if (i >= 0 && i < b17Var.e.size()) {
                l17 l17Var = (l17) b17Var.e.get(i);
                i0 = gp8Var.i0(-1, l17Var);
                if (i0 == -1) {
                    l17Var.s = bzcVar;
                    i0 = arrayList2.indexOf(Integer.valueOf(l17Var.C));
                    z = true;
                } else {
                    l17Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            p17 p17Var = (p17) arrayList.get(i);
            i0 = gp8Var.i0(-1, p17Var);
            if (i0 == -1) {
                p17Var.s = bzcVar;
                i0 = arrayList2.indexOf(p17Var.B);
                z = true;
            } else {
                p17Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = gp8Var.O.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = gp8Var.O.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                yn8 yn8Var = (yn8) childAt;
                if (gp8Var.e) {
                    i2 = i0;
                }
                yn8Var.e(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        gp8Var.v0(i3);
        gp8Var.w0.n();
        return i0;
    }

    @Override
    public final void F() {
        gp8 gp8Var = this.a;
        int childCount = gp8Var.O.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gp8Var.O.getChildAt(i);
            if (childAt instanceof yn8) {
                ((yn8) childAt).k(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        gp8 gp8Var = this.a;
        ArrayList arrayList = gp8Var.f;
        b17 b17Var = gp8Var.N;
        if (gp8Var.b.isEmpty()) {
            if (b17Var != null) {
                if (i >= 0 && i < b17Var.e.size()) {
                    l17 l17Var = (l17) b17Var.e.get(i);
                    l17Var.s = bzcVar;
                    gp8Var.i0(-1, l17Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                p17 p17Var = (p17) arrayList.get(i);
                p17Var.s = bzcVar;
                gp8Var.i0(-1, p17Var);
            } else {
                return;
            }
        }
        gp8Var.q0(i2, z);
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gp8 gp8Var = this.a;
        yn8 k0 = gp8Var.k0(i);
        if (k0 != null) {
            yg0 imageView = k0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            dt8 dt8Var = new dt8();
            dt8Var.b = iArr[0];
            dt8Var.c = iArr[1];
            dt8Var.d = gp8Var.O;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            dt8Var.a = imageReceiver;
            dt8Var.e = imageReceiver.o();
            dt8Var.k = k0.getScale();
            k0.k(false);
            return dt8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        gp8 gp8Var = this.a;
        ArrayList arrayList = gp8Var.c;
        HashMap hashMap = gp8Var.b;
        if (obj instanceof l17) {
            obj2 = Integer.valueOf(((l17) obj).C);
        } else if (obj instanceof p17) {
            obj2 = ((p17) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (gp8Var.e) {
                gp8Var.t0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        gp8 gp8Var = this.a;
        b17 b17Var = gp8Var.N;
        yn8 k0 = gp8Var.k0(i);
        if (k0 != null) {
            if (b17Var != null) {
                yg0 imageView = k0.getImageView();
                imageView.r();
                l17 l17Var = (l17) b17Var.e.get(i);
                String str = l17Var.c;
                int i2 = l17Var.C;
                if (str != null) {
                    imageView.p(str, null, d7c.L4);
                    return;
                } else if (l17Var.I != null) {
                    imageView.s(l17Var.J, l17Var.K, true);
                    if (l17Var.b && !l17Var.d()) {
                        StringBuilder l = bxb.l(i2, "vthumb://", ":");
                        l.append(l17Var.I);
                        imageView.p(l.toString(), null, d7c.L4);
                        return;
                    }
                    StringBuilder l2 = bxb.l(i2, "thumb://", ":");
                    l2.append(l17Var.I);
                    imageView.p(l2.toString(), null, d7c.L4);
                    return;
                } else {
                    imageView.setImageDrawable(d7c.L4);
                    return;
                }
            }
            k0.i((p17) gp8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        gp8 gp8Var = this.a;
        int childCount = gp8Var.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = gp8Var.O.getChildAt(i2);
            if (childAt.getTag() != null) {
                yn8 yn8Var = (yn8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                b17 b17Var = gp8Var.N;
                if (b17Var == null ? !(intValue < 0 || intValue >= gp8Var.f.size()) : !(intValue < 0 || intValue >= b17Var.e.size())) {
                    if (intValue == i) {
                        yn8Var.k(true);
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
    public final vz5 k(int i) {
        yn8 k0 = this.a.k0(i);
        if (k0 != null) {
            return k0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean t() {
        gp8 gp8Var = this.a;
        gp8Var.w0.L(0, true, true);
        gp8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        gp8 gp8Var = this.a;
        ArrayList arrayList = gp8Var.f;
        HashMap hashMap = gp8Var.b;
        b17 b17Var = gp8Var.N;
        if (b17Var != null) {
            if (i >= 0 && i < b17Var.e.size() && hashMap.containsKey(Integer.valueOf(((l17) b17Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((p17) arrayList.get(i)).B)) {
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
