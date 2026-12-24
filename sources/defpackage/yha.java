package defpackage;

import java.util.List;
public final class yha {
    public final byte a;
    public final List b;
    public final vmc[] c;
    public final y35 d;

    public yha(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new vmc[list.size()];
                y35 y35Var = new y35(new jzb(this, (byte) 18));
                this.d = y35Var;
                y35Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new vmc[list.size()];
                this.d = new y35(new jk9(this, (byte) 29));
                return;
        }
    }

    public final void a(long j, ye8 ye8Var) {
        if (ye8Var.a() >= 9) {
            int m = ye8Var.m();
            int m2 = ye8Var.m();
            int A = ye8Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, ye8Var);
            }
        }
    }

    public final void b(vf4 vf4Var, rrc rrcVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        vmc[] vmcVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < vmcVarArr.length; i++) {
                    rrcVar.a();
                    rrcVar.b();
                    vmc n1 = vf4Var.n1(rrcVar.d, 3);
                    ix4 ix4Var = (ix4) list.get(i);
                    String str = ix4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    alf.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = ix4Var.a;
                    if (str2 == null) {
                        rrcVar.b();
                        str2 = rrcVar.e;
                    }
                    hx4 hx4Var = new hx4();
                    hx4Var.a = str2;
                    hx4Var.r = zt7.n("video/mp2t");
                    hx4Var.s = zt7.n(str);
                    hx4Var.e = ix4Var.e;
                    hx4Var.d = ix4Var.d;
                    hx4Var.S = ix4Var.T;
                    hx4Var.v = ix4Var.w;
                    xyb.t(hx4Var, n1);
                    vmcVarArr[i] = n1;
                }
                return;
            default:
                for (int i2 = 0; i2 < vmcVarArr.length; i2++) {
                    rrcVar.a();
                    rrcVar.b();
                    vmc n12 = vf4Var.n1(rrcVar.d, 3);
                    ix4 ix4Var2 = (ix4) list.get(i2);
                    String str3 = ix4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    alf.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    hx4 hx4Var2 = new hx4();
                    rrcVar.b();
                    hx4Var2.a = rrcVar.e;
                    hx4Var2.r = zt7.n("video/mp2t");
                    hx4Var2.s = zt7.n(str3);
                    hx4Var2.e = ix4Var2.e;
                    hx4Var2.d = ix4Var2.d;
                    hx4Var2.S = ix4Var2.T;
                    hx4Var2.v = ix4Var2.w;
                    xyb.t(hx4Var2, n12);
                    vmcVarArr[i2] = n12;
                }
                return;
        }
    }
}
