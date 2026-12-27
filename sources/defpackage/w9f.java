package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class w9f {
    public static final w9f b;
    public final t9f a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = s9f.s;
        } else if (i >= 30) {
            b = r9f.r;
        } else {
            b = t9f.b;
        }
    }

    public w9f(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new s9f(this, windowInsets);
        } else if (i >= 30) {
            this.a = new r9f(this, windowInsets);
        } else if (i >= 29) {
            this.a = new q9f(this, windowInsets);
        } else if (i >= 28) {
            this.a = new p9f(this, windowInsets);
        } else {
            this.a = new o9f(this, windowInsets);
        }
    }

    public static t26 e(t26 t26Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, t26Var.a - i);
        int max2 = Math.max(0, t26Var.b - i2);
        int max3 = Math.max(0, t26Var.c - i3);
        int max4 = Math.max(0, t26Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return t26Var;
        }
        return t26.b(max, max2, max3, max4);
    }

    public static w9f h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        w9f w9fVar = new w9f(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = sne.a;
            w9f a = lne.a(view);
            t9f t9fVar = w9fVar.a;
            t9fVar.r(a);
            t9fVar.d(view.getRootView());
            t9fVar.t(view.getWindowSystemUiVisibility());
        }
        return w9fVar;
    }

    public final int a() {
        return this.a.k().d;
    }

    public final int b() {
        return this.a.k().a;
    }

    public final int c() {
        return this.a.k().c;
    }

    public final int d() {
        return this.a.k().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w9f)) {
            return false;
        }
        return Objects.equals(this.a, ((w9f) obj).a);
    }

    public final w9f f(int i, int i2, int i3, int i4) {
        m9f i9fVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            i9fVar = new l9f(this);
        } else if (i5 >= 30) {
            i9fVar = new k9f(this);
        } else if (i5 >= 29) {
            i9fVar = new j9f(this);
        } else {
            i9fVar = new i9f(this);
        }
        i9fVar.h(t26.b(i, i2, i3, i4));
        return i9fVar.b();
    }

    public final WindowInsets g() {
        t9f t9fVar = this.a;
        if (t9fVar instanceof n9f) {
            return ((n9f) t9fVar).c;
        }
        return null;
    }

    public final int hashCode() {
        t9f t9fVar = this.a;
        if (t9fVar == null) {
            return 0;
        }
        return t9fVar.hashCode();
    }

    public w9f() {
        this.a = new t9f(this);
    }
}
