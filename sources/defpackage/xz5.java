package defpackage;
public final class xz5 extends vv4 implements lv4 {
    public static final xz5 a = new vv4(3, a06.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        a06 a06Var = (a06) obj;
        if (obj2 == null) {
            int i = a06.c;
            do {
                v = a06Var.v();
                if (!(v instanceof jt5)) {
                    throw null;
                }
            } while (a06Var.K(v) < 0);
            tye.c(a06Var, true, new uz5(a06Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
