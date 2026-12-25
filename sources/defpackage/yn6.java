package defpackage;
public class yn6 extends g3d {
    public static final fo2 d = new fo2((byte) 22);
    public final w6b b = new w6b();
    public boolean c = false;

    @Override
    public final void b() {
        w6b w6bVar = this.b;
        int i = w6bVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            xn6 xn6Var = (xn6) w6bVar.b[i2];
            jvd jvdVar = xn6Var.l;
            jvdVar.b();
            jvdVar.c = true;
            l61 l61Var = xn6Var.n;
            if (l61Var != null) {
                xn6Var.h(l61Var);
            }
            xn6 xn6Var2 = jvdVar.a;
            if (xn6Var2 != null) {
                if (xn6Var2 == xn6Var) {
                    jvdVar.a = null;
                    jvdVar.d = true;
                    jvdVar.b = false;
                    jvdVar.c = false;
                    jvdVar.e = false;
                } else {
                    to6.k("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                qac.g("No listener register");
                return;
            }
        }
        int i3 = w6bVar.c;
        Object[] objArr = w6bVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        w6bVar.c = 0;
    }
}
