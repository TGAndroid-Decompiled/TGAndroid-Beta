package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class xzf extends d0g {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public dx5[] d;
    public dx5 e;
    public g0g f;
    public dx5 g;
    public int h;

    public xzf(g0g g0gVar, WindowInsets windowInsets) {
        super(g0gVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private dx5 u(int i2, boolean z) {
        dx5 dx5Var = dx5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                dx5Var = dx5.a(dx5Var, v(i3, z));
            }
        }
        return dx5Var;
    }

    private dx5 w() {
        g0g g0gVar = this.f;
        if (g0gVar != null) {
            return g0gVar.a.i();
        }
        return dx5.e;
    }

    private dx5 x(View view) {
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
                        return dx5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        qwf.c("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(dx5 dx5Var) {
        this.g = dx5Var;
    }

    @Override
    public void d(View view) {
        dx5 x = x(view);
        if (x == null) {
            x = dx5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        xzf xzfVar = (xzf) obj;
        if (!Objects.equals(this.g, xzfVar.g) || !B(this.h, xzfVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public dx5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public dx5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final dx5 k() {
        dx5 dx5Var = this.e;
        if (dx5Var == null) {
            WindowInsets windowInsets = this.c;
            dx5 b = dx5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return dx5Var;
    }

    @Override
    public g0g m(int i2, int i3, int i4, int i5) {
        wzf szfVar;
        g0g h = g0g.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            szfVar = new vzf(h);
        } else if (i6 >= 30) {
            szfVar = new uzf(h);
        } else if (i6 >= 29) {
            szfVar = new tzf(h);
        } else {
            szfVar = new szf(h);
        }
        szfVar.h(g0g.e(k(), i2, i3, i4, i5));
        szfVar.f(g0g.e(i(), i2, i3, i4, i5));
        return szfVar.b();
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
    public void q(dx5[] dx5VarArr) {
        this.d = dx5VarArr;
    }

    @Override
    public void r(g0g g0gVar) {
        this.f = g0gVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public dx5 v(int i2, boolean z) {
        int i3;
        rs3 e;
        int i4;
        int i5;
        int i6;
        dx5 dx5Var = dx5.e;
        int i7 = 0;
        if (i2 != 1) {
            dx5 dx5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    g0g g0gVar = this.f;
                                    if (g0gVar != null) {
                                        e = g0gVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = sp.n(e.a);
                                            i5 = sp.p(e.a);
                                            i6 = sp.o(e.a);
                                            i7 = sp.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return dx5.b(i4, i5, i6, i7);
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
                    dx5[] dx5VarArr = this.d;
                    if (dx5VarArr != null) {
                        dx5Var2 = dx5VarArr[r2i.a(8)];
                    }
                    if (dx5Var2 != null) {
                        return dx5Var2;
                    }
                    dx5 k2 = k();
                    dx5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return dx5.b(0, 0, 0, i8);
                    }
                    dx5 dx5Var3 = this.g;
                    if (dx5Var3 != null && !dx5Var3.equals(dx5Var) && (i3 = this.g.d) > w.d) {
                        return dx5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                dx5 w2 = w();
                dx5 i9 = i();
                return dx5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                dx5 k3 = k();
                g0g g0gVar2 = this.f;
                if (g0gVar2 != null) {
                    dx5Var2 = g0gVar2.a.i();
                }
                int i10 = k3.d;
                if (dx5Var2 != null) {
                    i10 = Math.min(i10, dx5Var2.d);
                }
                return dx5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return dx5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return dx5.b(0, k().b, 0, 0);
            }
        }
        return dx5Var;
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
        return !v(i2, false).equals(dx5.e);
    }
}
