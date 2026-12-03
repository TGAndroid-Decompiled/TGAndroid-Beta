package defpackage;
public abstract class zye {
    public static final void a(pnc pncVar, bp bpVar, y66 y66Var) {
        AutoCloseable autoCloseable;
        bpVar.getClass();
        y66Var.getClass();
        qnc qncVar = pncVar.a;
        synchronized (qncVar.a) {
            autoCloseable = (AutoCloseable) qncVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        zy9 zy9Var = (zy9) autoCloseable;
        if (zy9Var != null && !zy9Var.c) {
            zy9Var.a(bpVar, y66Var);
            x66 x66Var = ((i76) y66Var).b;
            if (x66Var != x66.b && x66Var.compareTo(x66.d) < 0) {
                y66Var.a(new be3(y66Var, bpVar, (byte) 1));
            } else {
                bpVar.g();
            }
        }
    }
}
