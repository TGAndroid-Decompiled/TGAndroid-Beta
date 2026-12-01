package defpackage;
public class yd6 extends nmc {
    public static final pi5 d = new pi5((byte) 21);
    public final gta b = new gta();
    public boolean c = false;

    @Override
    public final void b() {
        gta gtaVar = this.b;
        int i = gtaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            xd6 xd6Var = (xd6) gtaVar.b[i2];
            bed bedVar = xd6Var.l;
            bedVar.b();
            bedVar.c = true;
            z31 z31Var = xd6Var.n;
            if (z31Var != null) {
                xd6Var.h(z31Var);
            }
            xd6 xd6Var2 = bedVar.a;
            if (xd6Var2 != null) {
                if (xd6Var2 == xd6Var) {
                    bedVar.a = null;
                    bedVar.d = true;
                    bedVar.b = false;
                    bedVar.c = false;
                    bedVar.e = false;
                } else {
                    te6.j("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                nmb.g("No listener register");
                return;
            }
        }
        int i3 = gtaVar.c;
        Object[] objArr = gtaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        gtaVar.c = 0;
    }
}
