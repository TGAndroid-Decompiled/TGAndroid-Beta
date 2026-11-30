package defpackage;
public abstract class ywe {
    public static final void a(mlc mlcVar, oo ooVar, f56 f56Var) {
        AutoCloseable autoCloseable;
        ooVar.getClass();
        f56Var.getClass();
        nlc nlcVar = mlcVar.a;
        synchronized (nlcVar.a) {
            autoCloseable = (AutoCloseable) nlcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        gx9 gx9Var = (gx9) autoCloseable;
        if (gx9Var != null && !gx9Var.c) {
            gx9Var.a(ooVar, f56Var);
            e56 e56Var = ((p56) f56Var).b;
            if (e56Var != e56.b && e56Var.compareTo(e56.d) < 0) {
                f56Var.a(new nc3(f56Var, ooVar, (byte) 1));
            } else {
                ooVar.g();
            }
        }
    }
}
