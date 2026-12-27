package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class z8b {
    public static final ez3 o = new ez3((byte) 1);
    public static final ez3 p = new ez3((byte) 2);
    public static final ez3 q = new ez3((byte) 3);
    public static final ez3 r = new ez3((byte) 4);
    public static final ez3 s = new ez3((byte) 5);
    public static final ez3 t = new ez3((byte) 6);
    public static final ez3 u = new ez3((byte) 7);
    public static final ez3 v = new ez3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final kt4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public a9b m;
    public float n;

    public z8b(Object obj, kt4 kt4Var, int i) {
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
        this.e = kt4Var;
        if (kt4Var != s && kt4Var != t && kt4Var != u) {
            if (kt4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (kt4Var != q && kt4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(fz3 fz3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(fz3Var)) {
            arrayList.add(fz3Var);
        }
    }

    public final void b(gz3 gz3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(gz3Var)) {
                arrayList.add(gz3Var);
                return;
            }
            return;
        }
        y5f.c("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        a9b a9bVar = this.m;
        if (a9bVar == null) {
            a9bVar = new a9b(f);
            this.m = a9bVar;
        }
        a9bVar.i = f;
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
        ThreadLocal threadLocal = op.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new op());
        }
        op opVar = (op) threadLocal.get();
        opVar.a.remove(this);
        ArrayList arrayList2 = opVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            opVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((fz3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            po6.j("Minimum visible change must be positive.");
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
                ((gz3) arrayList.get(i)).a(this, this.b, this.a);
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
        a9b a9bVar = this.m;
        if (a9bVar != null) {
            double d = (float) a9bVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    a9bVar.d = abs;
                    a9bVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = op.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new op());
                                }
                                op opVar = (op) threadLocal.get();
                                ArrayList arrayList = opVar.b;
                                if (arrayList.size() == 0) {
                                    ta7 ta7Var = opVar.d;
                                    if (ta7Var == null) {
                                        ta7Var = new ta7(opVar.c);
                                        opVar.d = ta7Var;
                                    }
                                    ((Choreographer) ta7Var.c).postFrameCallback((np) ta7Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            po6.j("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                y5f.c("Final position of the spring cannot be less than the min value.");
                return;
            }
            y5f.c("Final position of the spring cannot be greater than the max value.");
            return;
        }
        y5f.c("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public z8b(Object obj, kt4 kt4Var, float f) {
        this(obj, kt4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new a9b(f);
    }

    public z8b(mt4 mt4Var) {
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
        this.e = new so(mt4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public z8b(Object obj, kt4 kt4Var) {
        this(obj, kt4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
