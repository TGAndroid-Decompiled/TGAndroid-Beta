package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class yi2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static yi2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final gf9 c;
    public final gf9 d;
    public final gf9 e;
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

    public yi2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new gf9(0, false);
        this.d = new gf9(0, false);
        this.e = new gf9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        xob.c("Choreographer60FpsContent must be used on the main thread");
    }

    public static yi2 d() {
        c();
        yi2 yi2Var = s;
        if (yi2Var == null) {
            yi2 yi2Var2 = new yi2();
            s = yi2Var2;
            return yi2Var2;
        }
        return yi2Var;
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
                gf9 gf9Var = this.d;
                gf9 gf9Var2 = this.c;
                gf9 gf9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    xi2 xi2Var = (xi2) sparseArray.valueAt(i);
                    if ((xi2Var.a & j5) != j3) {
                        gf9 gf9Var4 = xi2Var.d;
                        if (gf9Var4 != null) {
                            xi2Var.d = null;
                            Iterator it = gf9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = xi2Var.b.iterator();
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
                                    u89 u89Var = (u89) smVar.b;
                                    int i3 = u89Var.L0 + 1;
                                    u89Var.L0 = i3;
                                    if (i3 > 10) {
                                        u89Var.M0 = true;
                                    }
                                    u89Var.h();
                                    if (!u89Var.P0) {
                                        break;
                                    } else {
                                        u89Var.O0 = true;
                                        u89Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = xi2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = gf9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = gf9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                gf9Var3.clear();
                gf9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = gf9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    gf9Var.clear();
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

    public final xi2 e(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        xi2 xi2Var = (xi2) sparseArray.get(max);
        if (xi2Var == null) {
            xi2 xi2Var2 = new xi2(r[max - 1]);
            sparseArray.put(max, xi2Var2);
            return xi2Var2;
        }
        return xi2Var;
    }

    public final void f(sm smVar) {
        c();
        if (smVar != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size() && !((xi2) sparseArray.valueAt(i)).b.remove(smVar)) {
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
                if (i < sparseArray.size() && !((xi2) sparseArray.valueAt(i)).c.remove(runnable)) {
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
                    gf9 gf9Var = ((xi2) sparseArray.valueAt(i)).d;
                    if (gf9Var == null || !gf9Var.remove(runnable)) {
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
