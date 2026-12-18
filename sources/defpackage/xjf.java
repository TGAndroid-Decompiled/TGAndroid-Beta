package defpackage;
public abstract class xjf {
    public static void a(ar9 ar9Var, f6c f6cVar) {
        boolean o;
        if (f6cVar != null) {
            o = f6cVar.a();
        } else {
            o = j6c.I.o();
        }
        ar9Var.p(j6c.u0(j6c.xi, f6cVar), o);
    }

    public static int b(mm0 mm0Var) {
        int i = 0;
        if (mm0Var == null) {
            return 0;
        }
        int c = c(mm0Var);
        int max = Math.max(0, mm0Var.c);
        if (max > 0) {
            i = cm.M(fr1.i(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(mm0 mm0Var) {
        int size;
        if (mm0Var == null) {
            size = 0;
        } else {
            size = mm0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return cm.M(((size - 1) << 4) + 12);
    }

    public static int d(mm0 mm0Var) {
        int size;
        if (mm0Var == null) {
            size = 0;
        } else {
            size = mm0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return cm.M(((size - 1) << 4) + 8);
    }
}
