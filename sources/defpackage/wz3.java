package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class wz3 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public wz3(un3 un3Var, int i, int i2, int i3, String str) {
        this.f = un3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        mj7 mj7Var = (mj7) ((mj7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (mj7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = mj7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (mj7Var != null) {
                this.e = mj7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                mj7 mj7Var2 = (mj7) this.e;
                if (mj7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (mj7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = mj7Var2;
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
        wz3 wz3Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                wz3Var = this;
                wz3Var.e = new ptc(wz3Var, this.a, this.b, this.c, (String) this.d);
            } else {
                wz3Var = this;
                wz3Var.e = new qtc(wz3Var, wz3Var.a, wz3Var.b, wz3Var.c);
            }
        } else {
            wz3Var = this;
        }
        return (VolumeProvider) wz3Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (mj7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        jj7 b = ((mj7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public wz3(mj7 mj7Var) {
        this.a = (byte) 1;
        this.d = mj7Var;
        this.e = mj7Var;
    }
}
