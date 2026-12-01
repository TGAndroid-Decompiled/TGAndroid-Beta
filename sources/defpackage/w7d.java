package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class w7d extends c8d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public kt5[] d;
    public kt5 e;
    public f8d f;
    public kt5 g;
    public int h;

    public w7d(f8d f8dVar, WindowInsets windowInsets) {
        super(f8dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private kt5 u(int i2, boolean z) {
        kt5 kt5Var = kt5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                kt5Var = kt5.a(kt5Var, v(i3, z));
            }
        }
        return kt5Var;
    }

    private kt5 w() {
        f8d f8dVar = this.f;
        if (f8dVar != null) {
            return f8dVar.a.i();
        }
        return kt5.e;
    }

    private kt5 x(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            if (!i) {
                z();
            }
            Method method = j;
            if (method != null && k != null && l != null) {
                try {
                    Object invoke = method.invoke(view, null);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) l.get(m.get(invoke));
                    if (rect != null) {
                        return kt5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        nic.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        return null;
    }

    private static void z() {
        try {
            j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            k = cls;
            l = cls.getDeclaredField("mVisibleInsets");
            m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            l.setAccessible(true);
            m.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        i = true;
    }

    public void A(kt5 kt5Var) {
        this.g = kt5Var;
    }

    @Override
    public void d(View view) {
        kt5 x = x(view);
        if (x == null) {
            x = kt5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        w7d w7dVar = (w7d) obj;
        if (!Objects.equals(this.g, w7dVar.g) || !B(this.h, w7dVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public kt5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public kt5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final kt5 k() {
        kt5 kt5Var = this.e;
        if (kt5Var == null) {
            WindowInsets windowInsets = this.c;
            kt5 b = kt5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return kt5Var;
    }

    @Override
    public f8d m(int i2, int i3, int i4, int i5) {
        v7d r7dVar;
        f8d h = f8d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            r7dVar = new u7d(h);
        } else if (i6 >= 30) {
            r7dVar = new t7d(h);
        } else if (i6 >= 29) {
            r7dVar = new s7d(h);
        } else {
            r7dVar = new r7d(h);
        }
        r7dVar.g(f8d.e(k(), i2, i3, i4, i5));
        r7dVar.e(f8d.e(i(), i2, i3, i4, i5));
        return r7dVar.b();
    }

    @Override
    public boolean o() {
        return this.c.isRound();
    }

    @Override
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void q(kt5[] kt5VarArr) {
        this.d = kt5VarArr;
    }

    @Override
    public void r(f8d f8dVar) {
        this.f = f8dVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public kt5 v(int i2, boolean z) {
        int i3;
        iq3 e;
        int i4;
        int i5;
        int i6;
        kt5 kt5Var = kt5.e;
        int i7 = 0;
        if (i2 != 1) {
            kt5 kt5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    f8d f8dVar = this.f;
                                    if (f8dVar != null) {
                                        e = f8dVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = fo.n(e.a);
                                            i5 = fo.p(e.a);
                                            i6 = fo.o(e.a);
                                            i7 = fo.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return kt5.b(i4, i5, i6, i7);
                                    }
                                }
                            } else {
                                return l();
                            }
                        } else {
                            return h();
                        }
                    } else {
                        return j();
                    }
                } else {
                    kt5[] kt5VarArr = this.d;
                    if (kt5VarArr != null) {
                        kt5Var2 = kt5VarArr[x8f.a(8)];
                    }
                    if (kt5Var2 != null) {
                        return kt5Var2;
                    }
                    kt5 k2 = k();
                    kt5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return kt5.b(0, 0, 0, i8);
                    }
                    kt5 kt5Var3 = this.g;
                    if (kt5Var3 != null && !kt5Var3.equals(kt5Var) && (i3 = this.g.d) > w.d) {
                        return kt5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                kt5 w2 = w();
                kt5 i9 = i();
                return kt5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                kt5 k3 = k();
                f8d f8dVar2 = this.f;
                if (f8dVar2 != null) {
                    kt5Var2 = f8dVar2.a.i();
                }
                int i10 = k3.d;
                if (kt5Var2 != null) {
                    i10 = Math.min(i10, kt5Var2.d);
                }
                return kt5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return kt5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return kt5.b(0, k().b, 0, 0);
            }
        }
        return kt5Var;
    }

    public boolean y(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !v(i2, false).equals(kt5.e);
    }
}
