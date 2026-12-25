package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xl2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static xl2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final hp9 c;
    public final hp9 d;
    public final hp9 e;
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

    public xl2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new hp9(0, false);
        this.d = new hp9(0, false);
        this.e = new hp9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        qac.g("Choreographer60FpsContent must be used on the main thread");
    }

    public static xl2 e() {
        d();
        xl2 xl2Var = s;
        if (xl2Var == null) {
            xl2 xl2Var2 = new xl2();
            s = xl2Var2;
            return xl2Var2;
        }
        return xl2Var;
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

    public final void b(go goVar, int i) {
        d();
        int max = Math.max(1, Math.min(i, 60));
        g(goVar);
        f(max).b.add(goVar);
    }

    public final void c(int i, Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        i(runnable);
        wl2 f = f(max);
        hp9 hp9Var = f.d;
        if (hp9Var == null) {
            hp9Var = new hp9(0, false);
            f.d = hp9Var;
        }
        hp9Var.add(runnable);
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
                hp9 hp9Var = this.d;
                hp9 hp9Var2 = this.c;
                hp9 hp9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    wl2 wl2Var = (wl2) sparseArray.valueAt(i);
                    if ((wl2Var.a & j5) != j3) {
                        hp9 hp9Var4 = wl2Var.d;
                        if (hp9Var4 != null) {
                            wl2Var.d = null;
                            Iterator it = hp9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = wl2Var.b.iterator();
                        while (it2.hasNext()) {
                            go goVar = (go) it2.next();
                            switch (goVar.a) {
                                case 0:
                                    ho hoVar = (ho) goVar.b;
                                    int i2 = hoVar.T0 + 1;
                                    hoVar.T0 = i2;
                                    if (i2 > 10) {
                                        hoVar.U0 = true;
                                    }
                                    hoVar.i();
                                    if (!hoVar.X0) {
                                        break;
                                    } else {
                                        hoVar.W0 = true;
                                        hoVar.t();
                                        break;
                                    }
                                case 1:
                                    Field field = EditTextBoldCursor.I1;
                                    ((EditTextBoldCursor) goVar.b).invalidate();
                                    break;
                                default:
                                    vi9 vi9Var = (vi9) goVar.b;
                                    int i3 = vi9Var.M0 + 1;
                                    vi9Var.M0 = i3;
                                    if (i3 > 10) {
                                        vi9Var.N0 = true;
                                    }
                                    vi9Var.h();
                                    if (!vi9Var.Q0) {
                                        break;
                                    } else {
                                        vi9Var.P0 = true;
                                        vi9Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = wl2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = hp9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = hp9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                hp9Var3.clear();
                hp9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = hp9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    hp9Var.clear();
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

    public final wl2 f(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        wl2 wl2Var = (wl2) sparseArray.get(max);
        if (wl2Var == null) {
            wl2 wl2Var2 = new wl2(r[max - 1]);
            sparseArray.put(max, wl2Var2);
            return wl2Var2;
        }
        return wl2Var;
    }

    public final void g(go goVar) {
        d();
        if (goVar != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size() && !((wl2) sparseArray.valueAt(i)).b.remove(goVar)) {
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
                if (i < sparseArray.size() && !((wl2) sparseArray.valueAt(i)).c.remove(runnable)) {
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
                    hp9 hp9Var = ((wl2) sparseArray.valueAt(i)).d;
                    if (hp9Var == null || !hp9Var.remove(runnable)) {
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
