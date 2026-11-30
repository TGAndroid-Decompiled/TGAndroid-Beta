package defpackage;
public abstract class zue {
    public static final void a(ekc ekcVar, oo ooVar, c46 c46Var) {
        AutoCloseable autoCloseable;
        ooVar.getClass();
        c46Var.getClass();
        fkc fkcVar = ekcVar.a;
        synchronized (fkcVar.a) {
            autoCloseable = (AutoCloseable) fkcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        yv9 yv9Var = (yv9) autoCloseable;
        if (yv9Var != null && !yv9Var.c) {
            yv9Var.a(ooVar, c46Var);
            b46 b46Var = ((m46) c46Var).b;
            if (b46Var != b46.b && b46Var.compareTo(b46.d) < 0) {
                c46Var.a(new kc3(c46Var, ooVar, (byte) 1));
            } else {
                ooVar.g();
            }
        }
    }
}
