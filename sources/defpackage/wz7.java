package defpackage;

import java.util.List;
public final class wz7 implements wb4 {
    public yb4 a;
    public zkb b;
    public boolean c;

    @Override
    public final int b(defpackage.xb4 r25, defpackage.o31 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz7.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        try {
            return g((sd3) xb4Var);
        } catch (c78 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        zkb zkbVar = this.b;
        if (zkbVar != null) {
            yz7 yz7Var = zkbVar.a;
            zz7 zz7Var = yz7Var.a;
            zz7Var.a = (short) 0;
            zz7Var.b = 0L;
            zz7Var.c = (short) 0;
            zz7Var.d = 0;
            zz7Var.e = 0;
            yz7Var.b.K(0);
            yz7Var.c = -1;
            yz7Var.e = false;
            if (j == 0) {
                zkbVar.d(!zkbVar.l);
            } else if (zkbVar.h != 0) {
                long j3 = (zkbVar.i * j2) / 1000000;
                zkbVar.e = j3;
                a08 a08Var = zkbVar.d;
                String str = t7f.a;
                a08Var.L0(j3);
                zkbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.a = yb4Var;
    }

    public final boolean g(sd3 sd3Var) {
        boolean z;
        zz7 zz7Var = new zz7();
        if (zz7Var.a(sd3Var, true) && (zz7Var.a & 2) == 2) {
            int min = Math.min(zz7Var.e, 8);
            z68 z68Var = new z68(min);
            sd3Var.i(z68Var.a, 0, min, false);
            z68Var.N(0);
            if (z68Var.a() >= 5 && z68Var.A() == 127 && z68Var.C() == 1179402563) {
                this.b = new zkb();
                return true;
            }
            z68Var.N(0);
            try {
                z = j2i.c(1, z68Var, true);
            } catch (c78 unused) {
                z = false;
            }
            if (z) {
                this.b = new zkb();
            } else {
                z68Var.N(0);
                if (x28.e(z68Var, x28.o)) {
                    this.b = new zkb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
