package defpackage;

import java.util.List;
public final class vx7 implements ia4 {
    public ka4 a;
    public mkb b;
    public boolean c;

    @Override
    public final int b(defpackage.ja4 r25, defpackage.z21 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vx7.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        try {
            return g((hd3) ja4Var);
        } catch (u48 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        mkb mkbVar = this.b;
        if (mkbVar != null) {
            xx7 xx7Var = mkbVar.a;
            yx7 yx7Var = xx7Var.a;
            yx7Var.a = (short) 0;
            yx7Var.b = 0L;
            yx7Var.c = (short) 0;
            yx7Var.d = 0;
            yx7Var.e = 0;
            xx7Var.b.K(0);
            xx7Var.c = -1;
            xx7Var.e = false;
            if (j == 0) {
                mkbVar.d(!mkbVar.l);
            } else if (mkbVar.h != 0) {
                long j3 = (mkbVar.i * j2) / 1000000;
                mkbVar.e = j3;
                zx7 zx7Var = mkbVar.d;
                String str = dkc.a;
                zx7Var.o0(j3);
                mkbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.a = ka4Var;
    }

    public final boolean g(hd3 hd3Var) {
        boolean z;
        yx7 yx7Var = new yx7();
        if (yx7Var.a(hd3Var, true) && (yx7Var.a & 2) == 2) {
            int min = Math.min(yx7Var.e, 8);
            r48 r48Var = new r48(min);
            hd3Var.d(r48Var.a, 0, min, false);
            r48Var.N(0);
            if (r48Var.a() >= 5 && r48Var.A() == 127 && r48Var.C() == 1179402563) {
                this.b = new mkb();
                return true;
            }
            r48Var.N(0);
            try {
                z = nbf.c(1, r48Var, true);
            } catch (u48 unused) {
                z = false;
            }
            if (z) {
                this.b = new mkb();
            } else {
                r48Var.N(0);
                if (p08.e(r48Var, p08.o)) {
                    this.b = new mkb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
