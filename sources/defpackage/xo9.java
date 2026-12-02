package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class xo9 implements as7 {
    public final int a;
    public final no3 b;
    public t87 c;
    public pkc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public xo9(int i, ls6 ls6Var, no3 no3Var) {
        this.a = i;
        this.b = no3Var;
    }

    public static boolean c(ls6 ls6Var) {
        ArrayList arrayList;
        if (!ls6Var.b) {
            ArrayList arrayList2 = ls6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = ls6Var.q;
            } else {
                arrayList = ls6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    nkc nkcVar = (nkc) arrayList.get(i);
                    if (nkcVar != null) {
                        if (nkcVar.a == 0) {
                            byte b = nkcVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = nkcVar.k;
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
                    MediaController.y().d(this.c);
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
        no3 no3Var = this.b;
        yn9 yn9Var = (yn9) no3Var.d;
        IdentityHashMap identityHashMap = yn9Var.i4;
        n47 n47Var = (n47) no3Var.b;
        identityHashMap.remove(n47Var);
        n47Var.a = (byte) 3;
        yn9Var.y4((jl0) no3Var.c, n47Var);
        yn9Var.p3.onContentChanged();
    }

    public final void d() {
        es7 f = es7.f(this.a);
        f.n(this, es7.a2);
        f.n(this, es7.b2);
        f.n(this, es7.c2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        no3 no3Var = this.b;
        jl0 jl0Var = (jl0) no3Var.c;
        n47 n47Var = (n47) no3Var.b;
        yn9 yn9Var = (yn9) no3Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == es7.b2) {
                long longValue = ((Long) objArr[3]).longValue();
                n47Var.f = ((Float) objArr[4]).floatValue();
                View J1 = yn9Var.J1(jl0Var);
                if (J1 instanceof vo9) {
                    J1.requestLayout();
                    J1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    pkc pkcVar = this.d;
                    int i3 = pkcVar.k;
                    int i4 = pkcVar.l;
                    int ceil = (int) Math.ceil(pkcVar.r / 1000.0d);
                    yn9Var.i4.remove(n47Var);
                    n47Var.b = true;
                    n47Var.e = str;
                    if (i3 > 0) {
                        n47Var.j = i3;
                    }
                    if (i4 > 0) {
                        n47Var.k = i4;
                    }
                    n47Var.l = 0;
                    n47Var.m = 0;
                    n47Var.f = 0.0f;
                    yn9Var.v4(jl0Var);
                    yn9Var.V4((jl0) no3Var.c, n47Var, str, true, n47Var.j, n47Var.k, ceil);
                }
            } else if (i == es7.c2) {
                b();
            }
        }
    }
}
