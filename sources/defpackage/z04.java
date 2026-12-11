package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class z04 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public z04(wo3 wo3Var, int i, int i2, int i3, String str) {
        this.f = wo3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        ql7 ql7Var = (ql7) ((ql7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (ql7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = ql7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (ql7Var != null) {
                this.e = ql7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                ql7 ql7Var2 = (ql7) this.e;
                if (ql7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (ql7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = ql7Var2;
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
        z04 z04Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                z04Var = this;
                z04Var.e = new rwc(z04Var, this.a, this.b, this.c, (String) this.d);
            } else {
                z04Var = this;
                z04Var.e = new swc(z04Var, z04Var.a, z04Var.b, z04Var.c);
            }
        } else {
            z04Var = this;
        }
        return (VolumeProvider) z04Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (ql7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        nl7 b = ((ql7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public z04(ql7 ql7Var) {
        this.a = (byte) 1;
        this.d = ql7Var;
        this.e = ql7Var;
    }
}
