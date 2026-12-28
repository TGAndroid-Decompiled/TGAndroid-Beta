package defpackage;

import java.util.List;
public final class w7a {
    public final byte a;
    public final List b;
    public final axe[] c;
    public final sz4 d;

    public w7a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new axe[list.size()];
                sz4 sz4Var = new sz4(new uce(this, (byte) 17));
                this.d = sz4Var;
                sz4Var.o(3);
                return;
            default:
                this.b = list;
                this.c = new axe[list.size()];
                this.d = new sz4(new tb9(this, (byte) 28));
                return;
        }
    }

    public final void a(long j, z68 z68Var) {
        if (z68Var.a() >= 9) {
            int m = z68Var.m();
            int m2 = z68Var.m();
            int A = z68Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, z68Var);
            }
        }
    }

    public final void b(yb4 yb4Var, o1f o1fVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        axe[] axeVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < axeVarArr.length; i++) {
                    o1fVar.a();
                    o1fVar.b();
                    axe X0 = yb4Var.X0(o1fVar.d, 3);
                    dt4 dt4Var = (dt4) list.get(i);
                    String str = dt4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    evh.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = dt4Var.a;
                    if (str2 == null) {
                        o1fVar.b();
                        str2 = o1fVar.e;
                    }
                    ct4 ct4Var = new ct4();
                    ct4Var.a = str2;
                    ct4Var.r = sm7.n("video/mp2t");
                    ct4Var.s = sm7.n(str);
                    ct4Var.e = dt4Var.e;
                    ct4Var.d = dt4Var.d;
                    ct4Var.S = dt4Var.T;
                    ct4Var.v = dt4Var.w;
                    emb.u(ct4Var, X0);
                    axeVarArr[i] = X0;
                }
                return;
            default:
                for (int i2 = 0; i2 < axeVarArr.length; i2++) {
                    o1fVar.a();
                    o1fVar.b();
                    axe X02 = yb4Var.X0(o1fVar.d, 3);
                    dt4 dt4Var2 = (dt4) list.get(i2);
                    String str3 = dt4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    evh.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    ct4 ct4Var2 = new ct4();
                    o1fVar.b();
                    ct4Var2.a = o1fVar.e;
                    ct4Var2.r = sm7.n("video/mp2t");
                    ct4Var2.s = sm7.n(str3);
                    ct4Var2.e = dt4Var2.e;
                    ct4Var2.d = dt4Var2.d;
                    ct4Var2.S = dt4Var2.T;
                    ct4Var2.v = dt4Var2.w;
                    emb.u(ct4Var2, X02);
                    axeVarArr[i2] = X02;
                }
                return;
        }
    }
}
