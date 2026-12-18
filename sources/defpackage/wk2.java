package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wk2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static wk2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final oo9 c;
    public final oo9 d;
    public final oo9 e;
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

    public wk2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new oo9(0, false);
        this.d = new oo9(0, false);
        this.e = new oo9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        wzb.b("Choreographer60FpsContent must be used on the main thread");
    }

    public static wk2 e() {
        d();
        wk2 wk2Var = s;
        if (wk2Var == null) {
            wk2 wk2Var2 = new wk2();
            s = wk2Var2;
            return wk2Var2;
        }
        return wk2Var;
    }

    public final void a(int i, Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        h(runnable);
        f(max).c.add(runnable);
    }

    public final void b(fn fnVar, int i) {
        d();
        int max = Math.max(1, Math.min(i, 60));
        g(fnVar);
        f(max).b.add(fnVar);
    }

    public final void c(int i, Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        i(runnable);
        vk2 f = f(max);
        oo9 oo9Var = f.d;
        if (oo9Var == null) {
            oo9Var = new oo9(0, false);
            f.d = oo9Var;
        }
        oo9Var.add(runnable);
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
                oo9 oo9Var = this.d;
                oo9 oo9Var2 = this.c;
                oo9 oo9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    vk2 vk2Var = (vk2) sparseArray.valueAt(i);
                    if ((vk2Var.a & j5) != j3) {
                        oo9 oo9Var4 = vk2Var.d;
                        if (oo9Var4 != null) {
                            vk2Var.d = null;
                            Iterator it = oo9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = vk2Var.b.iterator();
                        while (it2.hasNext()) {
                            fn fnVar = (fn) it2.next();
                            switch (fnVar.a) {
                                case 0:
                                    gn gnVar = (gn) fnVar.b;
                                    int i2 = gnVar.T0 + 1;
                                    gnVar.T0 = i2;
                                    if (i2 > 10) {
                                        gnVar.U0 = true;
                                    }
                                    gnVar.i();
                                    if (!gnVar.X0) {
                                        break;
                                    } else {
                                        gnVar.W0 = true;
                                        gnVar.t();
                                        break;
                                    }
                                case 1:
                                    Field field = EditTextBoldCursor.I1;
                                    ((EditTextBoldCursor) fnVar.b).invalidate();
                                    break;
                                default:
                                    bi9 bi9Var = (bi9) fnVar.b;
                                    int i3 = bi9Var.M0 + 1;
                                    bi9Var.M0 = i3;
                                    if (i3 > 10) {
                                        bi9Var.N0 = true;
                                    }
                                    bi9Var.h();
                                    if (!bi9Var.Q0) {
                                        break;
                                    } else {
                                        bi9Var.P0 = true;
                                        bi9Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = vk2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = oo9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = oo9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                oo9Var3.clear();
                oo9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = oo9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    oo9Var.clear();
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

    public final vk2 f(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        vk2 vk2Var = (vk2) sparseArray.get(max);
        if (vk2Var == null) {
            vk2 vk2Var2 = new vk2(r[max - 1]);
            sparseArray.put(max, vk2Var2);
            return vk2Var2;
        }
        return vk2Var;
    }

    public final void g(fn fnVar) {
        d();
        if (fnVar != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size() && !((vk2) sparseArray.valueAt(i)).b.remove(fnVar)) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void h(Runnable runnable) {
        d();
        if (runnable != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size() && !((vk2) sparseArray.valueAt(i)).c.remove(runnable)) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void i(Runnable runnable) {
        d();
        if (runnable != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size()) {
                    oo9 oo9Var = ((vk2) sparseArray.valueAt(i)).d;
                    if (oo9Var == null || !oo9Var.remove(runnable)) {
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
