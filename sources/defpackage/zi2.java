package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zi2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static zi2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final be9 c;
    public final be9 d;
    public final be9 e;
    public long f;
    public long h;
    public int n;

    static {
        int i;
        boolean z;
        int i2;
        int i3 = 60;
        long[] jArr = new long[60];
        int i4 = 0;
        while (i4 < i3) {
            int i5 = i4 + 1;
            int i6 = 2;
            int i7 = 1;
            for (int i8 = 2; i8 <= i3; i8++) {
                if (i3 % i8 == 0 && Math.abs(i8 - i5) < Math.abs(i7 - i5)) {
                    i7 = i8;
                }
            }
            int i9 = i3 / i7;
            long j = 0;
            for (int i10 = 0; i10 < i3; i10 += i9) {
                j |= 1 << i10;
            }
            int i11 = i5 - i7;
            int abs = Math.abs(i11);
            int i12 = 0;
            while (i12 < abs) {
                int i13 = (((i12 << 1) + 1) * 60) / (abs << 1);
                int i14 = 0;
                while (true) {
                    i = i3;
                    if (i14 < i3) {
                        int i15 = 0;
                        while (i15 < i6) {
                            if (i15 == 0) {
                                i2 = i14;
                            } else {
                                i2 = -i14;
                            }
                            int i16 = ((i13 + i2) + 60) % 60;
                            long j2 = 1 << i16;
                            long j3 = j & j2;
                            if (i11 > 0) {
                                if (j3 == 0 && (i9 % 2 != 0 || i16 % 2 != 0)) {
                                    j |= j2;
                                    z = true;
                                    break;
                                }
                                i15++;
                                i6 = 2;
                            } else if (j3 == 0) {
                                i15++;
                                i6 = 2;
                            } else {
                                j &= ~j2;
                                z = true;
                                break;
                            }
                        }
                        z = false;
                        if (!z) {
                            i14++;
                            i3 = i;
                            i6 = 2;
                        }
                    }
                }
                i12++;
                i3 = i;
                i6 = 2;
            }
            jArr[i4] = j;
            i4 = i5;
        }
        r = jArr;
    }

    public zi2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new be9(0, false);
        this.d = new be9(0, false);
        this.e = new be9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        knb.g("Choreographer60FpsContent must be used on the main thread");
    }

    public static zi2 d() {
        c();
        zi2 zi2Var = s;
        if (zi2Var == null) {
            zi2 zi2Var2 = new zi2();
            s = zi2Var2;
            return zi2Var2;
        }
        return zi2Var;
    }

    public final void a(int i, Runnable runnable) {
        c();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        g(runnable);
        e(max).c.add(runnable);
    }

    public final void b(sm smVar, int i) {
        c();
        int max = Math.max(1, Math.min(i, 60));
        f(smVar);
        e(max).b.add(smVar);
    }

    @Override
    public final void doFrame(long j) {
        long j2 = this.h;
        long j3 = 0;
        if (j2 == 0) {
            this.h = j;
        } else {
            long j4 = (j - j2) + this.f;
            this.f = j4;
            this.h = j;
            if (j4 >= 16666666) {
                this.f = j4 % 16666666;
                be9 be9Var = this.d;
                be9 be9Var2 = this.c;
                be9 be9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    yi2 yi2Var = (yi2) sparseArray.valueAt(i);
                    if ((yi2Var.a & j5) != j3) {
                        be9 be9Var4 = yi2Var.d;
                        if (be9Var4 != null) {
                            yi2Var.d = null;
                            Iterator it = be9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = yi2Var.b.iterator();
                        while (it2.hasNext()) {
                            sm smVar = (sm) it2.next();
                            switch (smVar.a) {
                                case 0:
                                    tm tmVar = (tm) smVar.b;
                                    int i2 = tmVar.R0 + 1;
                                    tmVar.R0 = i2;
                                    if (i2 > 10) {
                                        tmVar.S0 = true;
                                    }
                                    tmVar.i();
                                    if (!tmVar.V0) {
                                        break;
                                    } else {
                                        tmVar.U0 = true;
                                        tmVar.t();
                                        break;
                                    }
                                case 1:
                                    Field field = EditTextBoldCursor.F1;
                                    ((EditTextBoldCursor) smVar.b).invalidate();
                                    break;
                                default:
                                    l79 l79Var = (l79) smVar.b;
                                    int i3 = l79Var.L0 + 1;
                                    l79Var.L0 = i3;
                                    if (i3 > 10) {
                                        l79Var.M0 = true;
                                    }
                                    l79Var.h();
                                    if (!l79Var.P0) {
                                        break;
                                    } else {
                                        l79Var.O0 = true;
                                        l79Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = yi2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = be9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = be9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                be9Var3.clear();
                be9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = be9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    be9Var.clear();
                }
                int i4 = this.n + 1;
                this.n = i4;
                if (i4 == 60) {
                    this.n = 0;
                }
            }
        }
        this.a.postFrameCallback(this);
    }

    public final yi2 e(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        yi2 yi2Var = (yi2) sparseArray.get(max);
        if (yi2Var == null) {
            yi2 yi2Var2 = new yi2(r[max - 1]);
            sparseArray.put(max, yi2Var2);
            return yi2Var2;
        }
        return yi2Var;
    }

    public final void f(sm smVar) {
        c();
        if (smVar != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size() && !((yi2) sparseArray.valueAt(i)).b.remove(smVar)) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void g(Runnable runnable) {
        c();
        if (runnable != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size() && !((yi2) sparseArray.valueAt(i)).c.remove(runnable)) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void h(Runnable runnable) {
        c();
        if (runnable != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size()) {
                    be9 be9Var = ((yi2) sparseArray.valueAt(i)).d;
                    if (be9Var == null || !be9Var.remove(runnable)) {
                        i++;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }
}
