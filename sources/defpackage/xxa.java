package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class xxa {
    public static final dw3 o = new dw3((byte) 1);
    public static final dw3 p = new dw3((byte) 2);
    public static final dw3 q = new dw3((byte) 3);
    public static final dw3 r = new dw3((byte) 4);
    public static final dw3 s = new dw3((byte) 5);
    public static final dw3 t = new dw3((byte) 6);
    public static final dw3 u = new dw3((byte) 7);
    public static final dw3 v = new dw3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final mp4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public yxa m;
    public float n;

    public xxa(Object obj, mp4 mp4Var, int i) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = obj;
        this.e = mp4Var;
        if (mp4Var != s && mp4Var != t && mp4Var != u) {
            if (mp4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (mp4Var != q && mp4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(ew3 ew3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(ew3Var)) {
            arrayList.add(ew3Var);
        }
    }

    public final void b(fw3 fw3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(fw3Var)) {
                arrayList.add(fw3Var);
                return;
            }
            return;
        }
        qwf.c("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        yxa yxaVar = this.m;
        if (yxaVar == null) {
            yxaVar = new yxa(f);
            this.m = yxaVar;
        }
        yxaVar.i = f;
        h();
    }

    public final void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.f) {
                e(true);
                return;
            }
            return;
        }
        throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
    }

    public final void e(boolean z) {
        ArrayList arrayList;
        int i = 0;
        this.f = false;
        ThreadLocal threadLocal = bp.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new bp());
        }
        bp bpVar = (bp) threadLocal.get();
        bpVar.a.remove(this);
        ArrayList arrayList2 = bpVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            bpVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((ew3) arrayList.get(i)).a(this, z, this.b, this.a);
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void f(float f) {
        if (f > 0.0f) {
            this.j = f;
        } else {
            ji6.l("Minimum visible change must be positive.");
        }
    }

    public final void g(float f) {
        ArrayList arrayList;
        this.e.b(this.d, f);
        int i = 0;
        while (true) {
            arrayList = this.l;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((fw3) arrayList.get(i)).a(this, this.b, this.a);
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void h() {
        yxa yxaVar = this.m;
        if (yxaVar != null) {
            double d = (float) yxaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    yxaVar.d = abs;
                    yxaVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = bp.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new bp());
                                }
                                bp bpVar = (bp) threadLocal.get();
                                ArrayList arrayList = bpVar.b;
                                if (arrayList.size() == 0) {
                                    w37 w37Var = bpVar.d;
                                    if (w37Var == null) {
                                        w37Var = new w37(bpVar.c);
                                        bpVar.d = w37Var;
                                    }
                                    ((Choreographer) w37Var.c).postFrameCallback((ap) w37Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            ji6.l("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                qwf.c("Final position of the spring cannot be less than the min value.");
                return;
            }
            qwf.c("Final position of the spring cannot be greater than the max value.");
            return;
        }
        qwf.c("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public xxa(Object obj, mp4 mp4Var, float f) {
        this(obj, mp4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new yxa(f);
    }

    public xxa(op4 op4Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = null;
        this.e = new fo(op4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public xxa(Object obj, mp4 mp4Var) {
        this(obj, mp4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
