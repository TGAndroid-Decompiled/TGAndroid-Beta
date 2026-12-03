package defpackage;

import java.util.List;
public final class y4a {
    public final byte a;
    public final List b;
    public final u7c[] c;
    public final ix4 d;

    public y4a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new u7c[list.size()];
                ix4 ix4Var = new ix4(new dzb(this, (byte) 6));
                this.d = ix4Var;
                ix4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new u7c[list.size()];
                this.d = new ix4(new ik9(this, (byte) 23));
                return;
        }
    }

    public final void a(long j, c38 c38Var) {
        if (c38Var.a() >= 9) {
            int m = c38Var.m();
            int m2 = c38Var.m();
            int A = c38Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, c38Var);
            }
        }
    }

    public final void b(ga4 ga4Var, icc iccVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        u7c[] u7cVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < u7cVarArr.length; i++) {
                    iccVar.a();
                    iccVar.b();
                    u7c e0 = ga4Var.e0(iccVar.d, 3);
                    cr4 cr4Var = (cr4) list.get(i);
                    String str = cr4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    v2f.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = cr4Var.a;
                    if (str2 == null) {
                        iccVar.b();
                        str2 = iccVar.e;
                    }
                    br4 br4Var = new br4();
                    br4Var.a = str2;
                    br4Var.r = ik7.n("video/mp2t");
                    br4Var.s = ik7.n(str);
                    br4Var.e = cr4Var.e;
                    br4Var.d = cr4Var.d;
                    br4Var.S = cr4Var.T;
                    br4Var.v = cr4Var.w;
                    ttb.v(br4Var, e0);
                    u7cVarArr[i] = e0;
                }
                return;
            default:
                for (int i2 = 0; i2 < u7cVarArr.length; i2++) {
                    iccVar.a();
                    iccVar.b();
                    u7c e02 = ga4Var.e0(iccVar.d, 3);
                    cr4 cr4Var2 = (cr4) list.get(i2);
                    String str3 = cr4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    v2f.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    br4 br4Var2 = new br4();
                    iccVar.b();
                    br4Var2.a = iccVar.e;
                    br4Var2.r = ik7.n("video/mp2t");
                    br4Var2.s = ik7.n(str3);
                    br4Var2.e = cr4Var2.e;
                    br4Var2.d = cr4Var2.d;
                    br4Var2.S = cr4Var2.T;
                    br4Var2.v = cr4Var2.w;
                    ttb.v(br4Var2, e02);
                    u7cVarArr[i2] = e02;
                }
                return;
        }
    }
}
