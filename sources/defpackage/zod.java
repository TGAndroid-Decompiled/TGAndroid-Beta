package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class zod extends fpd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public x26[] d;
    public x26 e;
    public ipd f;
    public x26 g;
    public int h;

    public zod(ipd ipdVar, WindowInsets windowInsets) {
        super(ipdVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private x26 u(int i2, boolean z) {
        x26 x26Var = x26.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                x26Var = x26.a(x26Var, v(i3, z));
            }
        }
        return x26Var;
    }

    private x26 w() {
        ipd ipdVar = this.f;
        if (ipdVar != null) {
            return ipdVar.a.i();
        }
        return x26.e;
    }

    private x26 x(View view) {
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
                        return x26.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        bid.c("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(x26 x26Var) {
        this.g = x26Var;
    }

    @Override
    public void d(View view) {
        x26 x = x(view);
        if (x == null) {
            x = x26.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        zod zodVar = (zod) obj;
        if (!Objects.equals(this.g, zodVar.g) || !B(this.h, zodVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public x26 f(int i2) {
        return u(i2, false);
    }

    @Override
    public x26 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final x26 k() {
        x26 x26Var = this.e;
        if (x26Var == null) {
            WindowInsets windowInsets = this.c;
            x26 b = x26.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return x26Var;
    }

    @Override
    public ipd m(int i2, int i3, int i4, int i5) {
        yod uodVar;
        ipd h = ipd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            uodVar = new xod(h);
        } else if (i6 >= 30) {
            uodVar = new wod(h);
        } else if (i6 >= 29) {
            uodVar = new vod(h);
        } else {
            uodVar = new uod(h);
        }
        uodVar.h(ipd.e(k(), i2, i3, i4, i5));
        uodVar.f(ipd.e(i(), i2, i3, i4, i5));
        return uodVar.b();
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
    public void q(x26[] x26VarArr) {
        this.d = x26VarArr;
    }

    @Override
    public void r(ipd ipdVar) {
        this.f = ipdVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public x26 v(int i2, boolean z) {
        int i3;
        wv3 e;
        int i4;
        int i5;
        int i6;
        x26 x26Var = x26.e;
        int i7 = 0;
        if (i2 != 1) {
            x26 x26Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    ipd ipdVar = this.f;
                                    if (ipdVar != null) {
                                        e = ipdVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = hq.n(e.a);
                                            i5 = hq.p(e.a);
                                            i6 = hq.o(e.a);
                                            i7 = hq.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return x26.b(i4, i5, i6, i7);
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
                    x26[] x26VarArr = this.d;
                    if (x26VarArr != null) {
                        x26Var2 = x26VarArr[sqf.a(8)];
                    }
                    if (x26Var2 != null) {
                        return x26Var2;
                    }
                    x26 k2 = k();
                    x26 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return x26.b(0, 0, 0, i8);
                    }
                    x26 x26Var3 = this.g;
                    if (x26Var3 != null && !x26Var3.equals(x26Var) && (i3 = this.g.d) > w.d) {
                        return x26.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                x26 w2 = w();
                x26 i9 = i();
                return x26.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                x26 k3 = k();
                ipd ipdVar2 = this.f;
                if (ipdVar2 != null) {
                    x26Var2 = ipdVar2.a.i();
                }
                int i10 = k3.d;
                if (x26Var2 != null) {
                    i10 = Math.min(i10, x26Var2.d);
                }
                return x26.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return x26.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return x26.b(0, k().b, 0, 0);
            }
        }
        return x26Var;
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
        return !v(i2, false).equals(x26.e);
    }
}
