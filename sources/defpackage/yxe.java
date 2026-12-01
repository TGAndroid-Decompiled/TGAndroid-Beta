package defpackage;
public abstract class yxe {
    public static final void a(nmc nmcVar, no noVar, c66 c66Var) {
        AutoCloseable autoCloseable;
        noVar.getClass();
        c66Var.getClass();
        omc omcVar = nmcVar.a;
        synchronized (omcVar.a) {
            autoCloseable = (AutoCloseable) omcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        fy9 fy9Var = (fy9) autoCloseable;
        if (fy9Var != null && !fy9Var.c) {
            fy9Var.a(noVar, c66Var);
            b66 b66Var = ((m66) c66Var).b;
            if (b66Var != b66.b && b66Var.compareTo(b66.d) < 0) {
                c66Var.a(new hd3(c66Var, noVar, (byte) 1));
            } else {
                noVar.g();
            }
        }
    }
}
