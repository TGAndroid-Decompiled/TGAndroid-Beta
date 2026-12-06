package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class w04 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public w04(uo3 uo3Var, int i, int i2, int i3, String str) {
        this.f = uo3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        xk7 xk7Var = (xk7) ((xk7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (xk7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = xk7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (xk7Var != null) {
                this.e = xk7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                xk7 xk7Var2 = (xk7) this.e;
                if (xk7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (xk7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = xk7Var2;
                        c();
                    }
                } else {
                    c();
                }
            }
            i2 = i3;
        }
        this.b = i;
        return i2;
    }

    public final VolumeProvider b() {
        w04 w04Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                w04Var = this;
                w04Var.e = new gwc(w04Var, this.a, this.b, this.c, (String) this.d);
            } else {
                w04Var = this;
                w04Var.e = new hwc(w04Var, w04Var.a, w04Var.b, w04Var.c);
            }
        } else {
            w04Var = this;
        }
        return (VolumeProvider) w04Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (xk7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        uk7 b = ((xk7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public w04(xk7 xk7Var) {
        this.a = (byte) 1;
        this.d = xk7Var;
        this.e = xk7Var;
    }
}
