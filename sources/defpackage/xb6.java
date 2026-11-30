package defpackage;
public class xb6 extends ekc {
    public static final og5 d = new og5((byte) 21);
    public final xqa b = new xqa();
    public boolean c = false;

    @Override
    public final void b() {
        xqa xqaVar = this.b;
        int i = xqaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            wb6 wb6Var = (wb6) xqaVar.b[i2];
            jbd jbdVar = wb6Var.l;
            jbdVar.b();
            jbdVar.c = true;
            o31 o31Var = wb6Var.n;
            if (o31Var != null) {
                wb6Var.h(o31Var);
            }
            wb6 wb6Var2 = jbdVar.a;
            if (wb6Var2 != null) {
                if (wb6Var2 == wb6Var) {
                    jbdVar.a = null;
                    jbdVar.d = true;
                    jbdVar.b = false;
                    jbdVar.c = false;
                    jbdVar.e = false;
                } else {
                    kr5.i("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                wtb.i("No listener register");
                return;
            }
        }
        int i3 = xqaVar.c;
        Object[] objArr = xqaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        xqaVar.c = 0;
    }
}
