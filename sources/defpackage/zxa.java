package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class zxa {
    public static final yu3 o = new yu3((byte) 1);
    public static final yu3 p = new yu3((byte) 2);
    public static final yu3 q = new yu3((byte) 3);
    public static final yu3 r = new yu3((byte) 4);
    public static final yu3 s = new yu3((byte) 5);
    public static final yu3 t = new yu3((byte) 6);
    public static final yu3 u = new yu3((byte) 7);
    public static final yu3 v = new yu3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final co4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public aya m;
    public float n;

    public zxa(Object obj, co4 co4Var, int i) {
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
        this.e = co4Var;
        if (co4Var != s && co4Var != t && co4Var != u) {
            if (co4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (co4Var != q && co4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(zu3 zu3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(zu3Var)) {
            arrayList.add(zu3Var);
        }
    }

    public final void b(av3 av3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(av3Var)) {
                arrayList.add(av3Var);
                return;
            }
            return;
        }
        odc.f("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        aya ayaVar = this.m;
        if (ayaVar == null) {
            ayaVar = new aya(f);
            this.m = ayaVar;
        }
        ayaVar.i = f;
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
        ThreadLocal threadLocal = oo.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new oo());
        }
        oo ooVar = (oo) threadLocal.get();
        ooVar.a.remove(this);
        ArrayList arrayList2 = ooVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            ooVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((zu3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            ih6.i("Minimum visible change must be positive.");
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
                ((av3) arrayList.get(i)).a(this, this.b, this.a);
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
        aya ayaVar = this.m;
        if (ayaVar != null) {
            double d = (float) ayaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    ayaVar.d = abs;
                    ayaVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = oo.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new oo());
                                }
                                oo ooVar = (oo) threadLocal.get();
                                ArrayList arrayList = ooVar.b;
                                if (arrayList.size() == 0) {
                                    x27 x27Var = ooVar.d;
                                    if (x27Var == null) {
                                        x27Var = new x27(ooVar.c);
                                        ooVar.d = x27Var;
                                    }
                                    ((Choreographer) x27Var.c).postFrameCallback((no) x27Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            ih6.i("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                odc.f("Final position of the spring cannot be less than the min value.");
                return;
            }
            odc.f("Final position of the spring cannot be greater than the max value.");
            return;
        }
        odc.f("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public zxa(Object obj, co4 co4Var, float f) {
        this(obj, co4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new aya(f);
    }

    public zxa(eo4 eo4Var) {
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
        this.e = new rn(eo4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public zxa(Object obj, co4 co4Var) {
        this(obj, co4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
