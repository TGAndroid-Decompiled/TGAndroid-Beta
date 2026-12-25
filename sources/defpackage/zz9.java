package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class zz9 implements r28 {
    public final int a;
    public final xg8 b;
    public qh7 c;
    public bzc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public zz9(int i, l17 l17Var, xg8 xg8Var) {
        this.a = i;
        this.b = xg8Var;
    }

    public static boolean c(l17 l17Var) {
        ArrayList arrayList;
        if (!l17Var.b) {
            ArrayList arrayList2 = l17Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = l17Var.q;
            } else {
                arrayList = l17Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    zyc zycVar = (zyc) arrayList.get(i);
                    if (zycVar != null) {
                        if (zycVar.a == 0) {
                            byte b = zycVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = zycVar.k;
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
                    MediaController.x().c(this.c);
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
        xg8 xg8Var = this.b;
        az9 az9Var = (az9) xg8Var.d;
        IdentityHashMap identityHashMap = az9Var.l4;
        ld7 ld7Var = (ld7) xg8Var.b;
        identityHashMap.remove(ld7Var);
        ld7Var.a = (byte) 3;
        az9Var.A4((mn0) xg8Var.c, ld7Var);
        az9Var.s3.onContentChanged();
    }

    public final void d() {
        v28 f = v28.f(this.a);
        f.n(this, v28.c2);
        f.n(this, v28.d2);
        f.n(this, v28.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xg8 xg8Var = this.b;
        mn0 mn0Var = (mn0) xg8Var.c;
        ld7 ld7Var = (ld7) xg8Var.b;
        az9 az9Var = (az9) xg8Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == v28.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                ld7Var.f = ((Float) objArr[4]).floatValue();
                View L1 = az9Var.L1(mn0Var);
                if (L1 instanceof xz9) {
                    L1.requestLayout();
                    L1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    bzc bzcVar = this.d;
                    int i3 = bzcVar.k;
                    int i4 = bzcVar.l;
                    int ceil = (int) Math.ceil(bzcVar.r / 1000.0d);
                    az9Var.l4.remove(ld7Var);
                    ld7Var.b = true;
                    ld7Var.e = str;
                    if (i3 > 0) {
                        ld7Var.j = i3;
                    }
                    if (i4 > 0) {
                        ld7Var.k = i4;
                    }
                    ld7Var.l = 0;
                    ld7Var.m = 0;
                    ld7Var.f = 0.0f;
                    az9Var.x4(mn0Var);
                    az9Var.X4((mn0) xg8Var.c, ld7Var, str, true, ld7Var.j, ld7Var.k, ceil);
                }
            } else if (i == v28.e2) {
                b();
            }
        }
    }
}
