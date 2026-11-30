package defpackage;

import java.util.List;
public final class z1a {
    public final byte a;
    public final List b;
    public final o4c[] c;
    public final ko d;

    public z1a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new o4c[list.size()];
                ko koVar = new ko(new lvb(this, (byte) 7));
                this.d = koVar;
                koVar.l(3);
                return;
            default:
                this.b = list;
                this.c = new o4c[list.size()];
                this.d = new ko(new ud9(this, (byte) 24));
                return;
        }
    }

    public final void a(long j, b08 b08Var) {
        if (b08Var.a() >= 9) {
            int m = b08Var.m();
            int m2 = b08Var.m();
            int A = b08Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, b08Var);
            }
        }
    }

    public final void b(p84 p84Var, b9c b9cVar) {
        boolean z;
        boolean z2;
        byte b = this.a;
        List list = this.b;
        o4c[] o4cVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < o4cVarArr.length; i++) {
                    b9cVar.a();
                    b9cVar.b();
                    o4c e0 = p84Var.e0(b9cVar.d, 3);
                    ip4 ip4Var = (ip4) list.get(i);
                    String str = ip4Var.t;
                    if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    yye.h(z, "Invalid closed caption MIME type provided: %s", str);
                    String str2 = ip4Var.a;
                    if (str2 == null) {
                        b9cVar.b();
                        str2 = b9cVar.e;
                    }
                    hp4 hp4Var = new hp4();
                    hp4Var.a = str2;
                    hp4Var.r = lh7.n("video/mp2t");
                    hp4Var.s = lh7.n(str);
                    hp4Var.e = ip4Var.e;
                    hp4Var.d = ip4Var.d;
                    hp4Var.S = ip4Var.T;
                    hp4Var.v = ip4Var.w;
                    mqb.v(hp4Var, e0);
                    o4cVarArr[i] = e0;
                }
                return;
            default:
                for (int i2 = 0; i2 < o4cVarArr.length; i2++) {
                    b9cVar.a();
                    b9cVar.b();
                    o4c e02 = p84Var.e0(b9cVar.d, 3);
                    ip4 ip4Var2 = (ip4) list.get(i2);
                    String str3 = ip4Var2.t;
                    if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    yye.h(z2, "Invalid closed caption MIME type provided: %s", str3);
                    hp4 hp4Var2 = new hp4();
                    b9cVar.b();
                    hp4Var2.a = b9cVar.e;
                    hp4Var2.r = lh7.n("video/mp2t");
                    hp4Var2.s = lh7.n(str3);
                    hp4Var2.e = ip4Var2.e;
                    hp4Var2.d = ip4Var2.d;
                    hp4Var2.S = ip4Var2.T;
                    hp4Var2.v = ip4Var2.w;
                    mqb.v(hp4Var2, e02);
                    o4cVarArr[i2] = e02;
                }
                return;
        }
    }
}
