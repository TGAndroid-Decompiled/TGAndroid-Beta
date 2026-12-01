package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class y62 extends lh8 {
    public ArrayList a = new ArrayList();
    public final b72 b;

    public y62(b72 b72Var) {
        this.b = b72Var;
    }

    @Override
    public final void C() {
        b72 b72Var = this.b;
        b72Var.c();
        b72Var.i(b72Var.Q.e0, false);
    }

    @Override
    public final int D(int i, vjc vjcVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((rr6) this.a.get(i)).C);
            b72 b72Var = this.b;
            int indexOf = b72Var.h.indexOf(valueOf);
            ArrayList arrayList = b72Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    b72Var.h.remove(indexOf);
                    b72Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            b72Var.c();
            return b72Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        rr6 rr6Var;
        ArrayList arrayList;
        b72 b72Var = this.b;
        c72 c72Var = b72Var.Q;
        ArrayList arrayList2 = b72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (rr6Var = (rr6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            a72 a72Var = null;
            z62 z62Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                a72Var = (a72) arrayList2.get(i2);
                if (a72Var != null && (arrayList = a72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        z62 z62Var2 = (z62) arrayList.get(i3);
                        if (z62Var2 != null && z62Var2.b == rr6Var && z62Var2.k > 0.5d) {
                            z62Var = (z62) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (z62Var != null) {
                        break;
                    }
                }
            }
            if (a72Var != null && z62Var != null) {
                sh8 sh8Var = new sh8();
                int[] iArr = new int[2];
                b72Var.getLocationInWindow(iArr);
                sh8Var.b = iArr[0];
                sh8Var.c = iArr[1] + ((int) a72Var.a);
                sh8Var.k = 1.0f;
                sh8Var.d = b72Var;
                ImageReceiver imageReceiver = z62Var.c;
                sh8Var.a = imageReceiver;
                sh8Var.e = imageReceiver.p();
                sh8Var.h = r4;
                RectF rectF = z62Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                sh8Var.j = (int) (-b72Var.getY());
                sh8Var.i = b72Var.getHeight() - ((int) (((-b72Var.getY()) + c72Var.K.getHeight()) - c72Var.d.i0()));
                return sh8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((rr6) obj).C);
        b72 b72Var = this.b;
        if (b72Var.h.size() > 1 && (indexOf = b72Var.h.indexOf(valueOf)) >= 0) {
            b72Var.h.remove(indexOf);
            b72Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        rr6 rr6Var;
        if (i >= 0 && i < this.a.size() && (rr6Var = (rr6) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(rr6Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        rr6 rr6Var;
        ArrayList arrayList;
        boolean z;
        b72 b72Var = this.b;
        ArrayList arrayList2 = b72Var.b;
        if (i >= 0 && i < this.a.size() && (rr6Var = (rr6) this.a.get(i)) != null) {
            int i2 = rr6Var.C;
            b72Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                a72 a72Var = (a72) arrayList2.get(i3);
                if (a72Var != null && (arrayList = a72Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        z62 z62Var = (z62) arrayList.get(i4);
                        if (z62Var != null && z62Var.b.C == i2) {
                            z62Var.f(rr6Var);
                        }
                    }
                    w62 w62Var = a72Var.k;
                    if (w62Var != null && ((ArrayList) w62Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) a72Var.k.f).size(); i5++) {
                            if (((rr6) ((ArrayList) a72Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) a72Var.k.f).set(i5, rr6Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        a72Var.b(a72Var.k, true);
                    }
                }
            }
            b72Var.g();
            b72Var.invalidate();
        }
    }

    @Override
    public final ArrayList d() {
        return this.b.h;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final HashMap u() {
        return this.b.d;
    }

    @Override
    public final boolean w(int i) {
        if (i >= 0 && i < this.a.size()) {
            return this.b.h.contains(Integer.valueOf(((rr6) this.a.get(i)).C));
        }
        return false;
    }
}
