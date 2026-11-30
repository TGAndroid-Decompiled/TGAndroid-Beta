package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class wl9 implements ap7 {
    public final int a;
    public final zm3 b;
    public y57 c;
    public fhc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public wl9(int i, rp6 rp6Var, zm3 zm3Var) {
        this.a = i;
        this.b = zm3Var;
    }

    public static boolean c(rp6 rp6Var) {
        ArrayList arrayList;
        if (!rp6Var.b) {
            ArrayList arrayList2 = rp6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = rp6Var.q;
            } else {
                arrayList = rp6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    dhc dhcVar = (dhc) arrayList.get(i);
                    if (dhcVar != null) {
                        if (dhcVar.a == 0) {
                            byte b = dhcVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = dhcVar.k;
                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void a() {
        if (!this.n && !this.h) {
            this.h = true;
            if (this.c != null && this.d != null) {
                try {
                    MediaController.z().d(this.c);
                } catch (Throwable unused) {
                }
            }
            d();
        }
    }

    public final void b() {
        if (this.n) {
            return;
        }
        this.n = true;
        d();
        zm3 zm3Var = this.b;
        xk9 xk9Var = (xk9) zm3Var.d;
        IdentityHashMap identityHashMap = xk9Var.i4;
        t17 t17Var = (t17) zm3Var.b;
        identityHashMap.remove(t17Var);
        t17Var.a = (byte) 3;
        xk9Var.u4((mk0) zm3Var.c, t17Var);
        xk9Var.p3.onContentChanged();
    }

    public final void d() {
        ep7 f = ep7.f(this.a);
        f.n(this, ep7.a2);
        f.n(this, ep7.b2);
        f.n(this, ep7.c2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zm3 zm3Var = this.b;
        mk0 mk0Var = (mk0) zm3Var.c;
        t17 t17Var = (t17) zm3Var.b;
        xk9 xk9Var = (xk9) zm3Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == ep7.b2) {
                long longValue = ((Long) objArr[3]).longValue();
                t17Var.f = ((Float) objArr[4]).floatValue();
                View F1 = xk9Var.F1(mk0Var);
                if (F1 instanceof ul9) {
                    F1.requestLayout();
                    F1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    fhc fhcVar = this.d;
                    int i3 = fhcVar.k;
                    int i4 = fhcVar.l;
                    int ceil = (int) Math.ceil(fhcVar.r / 1000.0d);
                    xk9Var.i4.remove(t17Var);
                    t17Var.b = true;
                    t17Var.e = str;
                    if (i3 > 0) {
                        t17Var.j = i3;
                    }
                    if (i4 > 0) {
                        t17Var.k = i4;
                    }
                    t17Var.l = 0;
                    t17Var.m = 0;
                    t17Var.f = 0.0f;
                    xk9Var.r4(mk0Var);
                    xk9Var.R4((mk0) zm3Var.c, t17Var, str, true, t17Var.j, t17Var.k, ceil);
                }
            } else if (i == ep7.c2) {
                b();
            }
        }
    }
}
