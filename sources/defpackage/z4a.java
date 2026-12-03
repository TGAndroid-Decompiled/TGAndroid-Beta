package defpackage;

import java.util.List;
public final class z4a {
    public final byte a;
    public final List b;
    public final v7c[] c;
    public final kx4 d;

    public z4a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new v7c[list.size()];
                kx4 kx4Var = new kx4(new dzb(this, (byte) 6));
                this.d = kx4Var;
                kx4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new v7c[list.size()];
                this.d = new kx4(new jk9(this, (byte) 23));
                return;
        }
    }

    public final void a(long j, d38 d38Var) {
        if (d38Var.a() >= 9) {
            int m = d38Var.m();
            int m2 = d38Var.m();
            int A = d38Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, d38Var);
            }
        }
    }

    public final void b(ha4 ha4Var, jcc jccVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        v7c[] v7cVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < v7cVarArr.length; i++) {
                    jccVar.a();
                    jccVar.b();
                    v7c e0 = ha4Var.e0(jccVar.d, 3);
                    er4 er4Var = (er4) list.get(i);
                    String str = er4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    v2f.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = er4Var.a;
                    if (str2 == null) {
                        jccVar.b();
                        str2 = jccVar.e;
                    }
                    dr4 dr4Var = new dr4();
                    dr4Var.a = str2;
                    dr4Var.r = jk7.n("video/mp2t");
                    dr4Var.s = jk7.n(str);
                    dr4Var.e = er4Var.e;
                    dr4Var.d = er4Var.d;
                    dr4Var.S = er4Var.T;
                    dr4Var.v = er4Var.w;
                    zzb.v(dr4Var, e0);
                    v7cVarArr[i] = e0;
                }
                return;
            default:
                for (int i2 = 0; i2 < v7cVarArr.length; i2++) {
                    jccVar.a();
                    jccVar.b();
                    v7c e02 = ha4Var.e0(jccVar.d, 3);
                    er4 er4Var2 = (er4) list.get(i2);
                    String str3 = er4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    v2f.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    dr4 dr4Var2 = new dr4();
                    jccVar.b();
                    dr4Var2.a = jccVar.e;
                    dr4Var2.r = jk7.n("video/mp2t");
                    dr4Var2.s = jk7.n(str3);
                    dr4Var2.e = er4Var2.e;
                    dr4Var2.d = er4Var2.d;
                    dr4Var2.S = er4Var2.T;
                    dr4Var2.v = er4Var2.w;
                    zzb.v(dr4Var2, e02);
                    v7cVarArr[i2] = e02;
                }
                return;
        }
    }
}
