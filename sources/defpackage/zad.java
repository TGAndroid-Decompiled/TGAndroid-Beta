package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class zad {
    public static final zad b;
    public final wad a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = vad.s;
        } else if (i >= 30) {
            b = uad.r;
        } else {
            b = wad.b;
        }
    }

    public zad(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new vad(this, windowInsets);
        } else if (i >= 30) {
            this.a = new uad(this, windowInsets);
        } else if (i >= 29) {
            this.a = new tad(this, windowInsets);
        } else if (i >= 28) {
            this.a = new sad(this, windowInsets);
        } else {
            this.a = new rad(this, windowInsets);
        }
    }

    public static uu5 e(uu5 uu5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, uu5Var.a - i);
        int max2 = Math.max(0, uu5Var.b - i2);
        int max3 = Math.max(0, uu5Var.c - i3);
        int max4 = Math.max(0, uu5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return uu5Var;
        }
        return uu5.b(max, max2, max3, max4);
    }

    public static zad h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        zad zadVar = new zad(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = gpc.a;
            zad a = zoc.a(view);
            wad wadVar = zadVar.a;
            wadVar.r(a);
            wadVar.d(view.getRootView());
            wadVar.t(view.getWindowSystemUiVisibility());
        }
        return zadVar;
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
        if (!(obj instanceof zad)) {
            return false;
        }
        return Objects.equals(this.a, ((zad) obj).a);
    }

    public final zad f(int i, int i2, int i3, int i4) {
        pad ladVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            ladVar = new oad(this);
        } else if (i5 >= 30) {
            ladVar = new nad(this);
        } else if (i5 >= 29) {
            ladVar = new mad(this);
        } else {
            ladVar = new lad(this);
        }
        ladVar.g(uu5.b(i, i2, i3, i4));
        return ladVar.b();
    }

    public final WindowInsets g() {
        wad wadVar = this.a;
        if (wadVar instanceof qad) {
            return ((qad) wadVar).c;
        }
        return null;
    }

    public final int hashCode() {
        wad wadVar = this.a;
        if (wadVar == null) {
            return 0;
        }
        return wadVar.hashCode();
    }

    public zad() {
        this.a = new wad(this);
    }
}
