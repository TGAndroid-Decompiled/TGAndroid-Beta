package defpackage;
public abstract class zhc {
    public static final bl9 a = new bl9("UNDEFINED", (byte) 1);
    public static final bl9 b = new bl9("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj != null && !b(i, obj)) {
            ClassCastException classCastException = new ClassCastException(jo4.x(obj.getClass().getName(), " cannot be cast to ", ss9.j(i, "kotlin.jvm.functions.Function")));
            gy5.d(classCastException, zhc.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof kw4) {
            if (obj instanceof tw4) {
                i2 = ((tw4) obj).getArity();
            } else if (obj instanceof tv4) {
                i2 = 0;
            } else if (obj instanceof vv4) {
                i2 = 1;
            } else if (obj instanceof jw4) {
                i2 = 2;
            } else if (obj instanceof lw4) {
                i2 = 3;
            } else {
                i2 = -1;
            }
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(qz2 qz2Var, Object obj) {
        Object js2Var;
        hjc hjcVar;
        if (qz2Var instanceof yr3) {
            yr3 yr3Var = (yr3) qz2Var;
            g03 g03Var = yr3Var.d;
            rz2 rz2Var = yr3Var.e;
            Throwable a2 = fn9.a(obj);
            if (a2 == null) {
                js2Var = obj;
            } else {
                js2Var = new js2(a2, false);
            }
            if (g03Var.d(rz2Var.getContext())) {
                yr3Var.f = js2Var;
                yr3Var.c = 1;
                g03Var.c(rz2Var.getContext(), yr3Var);
                return;
            }
            y74 a3 = o1c.a();
            if (a3.c >= 4294967296L) {
                yr3Var.f = js2Var;
                yr3Var.c = 1;
                kt ktVar = a3.e;
                if (ktVar == null) {
                    ktVar = new kt();
                    a3.e = ktVar;
                }
                ktVar.addLast(yr3Var);
                return;
            }
            a3.g(true);
            try {
                u16 u16Var = (u16) rz2Var.getContext().get(cm5.c);
                if (u16Var != null && !u16Var.isActive()) {
                    yr3Var.resumeWith(e9f.a(u16Var.getCancellationException()));
                } else {
                    Object obj2 = yr3Var.h;
                    d03 context = rz2Var.getContext();
                    Object c = itd.c(context, obj2);
                    if (c != itd.a) {
                        hjcVar = hpe.c(rz2Var, context, c);
                    } else {
                        hjcVar = null;
                    }
                    rz2Var.resumeWith(obj);
                    if (hjcVar == null || hjcVar.S()) {
                        itd.a(context, c);
                    }
                }
                do {
                } while (a3.i());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        qz2Var.resumeWith(obj);
    }
}
