package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class wo9 implements as7 {
    public final int a;
    public final oo3 b;
    public u87 c;
    public pkc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public wo9(int i, ms6 ms6Var, oo3 oo3Var) {
        this.a = i;
        this.b = oo3Var;
    }

    public static boolean c(ms6 ms6Var) {
        ArrayList arrayList;
        if (!ms6Var.b) {
            ArrayList arrayList2 = ms6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = ms6Var.q;
            } else {
                arrayList = ms6Var.p;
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
        oo3 oo3Var = this.b;
        xn9 xn9Var = (xn9) oo3Var.d;
        IdentityHashMap identityHashMap = xn9Var.i4;
        o47 o47Var = (o47) oo3Var.b;
        identityHashMap.remove(o47Var);
        o47Var.a = (byte) 3;
        xn9Var.y4((kl0) oo3Var.c, o47Var);
        xn9Var.p3.onContentChanged();
    }

    public final void d() {
        es7 f = es7.f(this.a);
        f.n(this, es7.a2);
        f.n(this, es7.b2);
        f.n(this, es7.c2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oo3 oo3Var = this.b;
        kl0 kl0Var = (kl0) oo3Var.c;
        o47 o47Var = (o47) oo3Var.b;
        xn9 xn9Var = (xn9) oo3Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == es7.b2) {
                long longValue = ((Long) objArr[3]).longValue();
                o47Var.f = ((Float) objArr[4]).floatValue();
                View J1 = xn9Var.J1(kl0Var);
                if (J1 instanceof uo9) {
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
                    xn9Var.i4.remove(o47Var);
                    o47Var.b = true;
                    o47Var.e = str;
                    if (i3 > 0) {
                        o47Var.j = i3;
                    }
                    if (i4 > 0) {
                        o47Var.k = i4;
                    }
                    o47Var.l = 0;
                    o47Var.m = 0;
                    o47Var.f = 0.0f;
                    xn9Var.v4(kl0Var);
                    xn9Var.V4((kl0) oo3Var.c, o47Var, str, true, o47Var.j, o47Var.k, ceil);
                }
            } else if (i == es7.c2) {
                b();
            }
        }
    }
}
