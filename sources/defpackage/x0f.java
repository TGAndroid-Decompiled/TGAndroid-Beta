package defpackage;
public abstract class x0f {
    public static void a(td9 td9Var, wqb wqbVar) {
        boolean o;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        td9Var.p(brb.v0(brb.Fi, wqbVar), o);
    }

    public static int b(ml0 ml0Var) {
        int i = 0;
        if (ml0Var == null) {
            return 0;
        }
        int c = c(ml0Var);
        int max = Math.max(0, ml0Var.c);
        if (max > 0) {
            i = hm.L(bq1.h(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(ml0 ml0Var) {
        int size;
        if (ml0Var == null) {
            size = 0;
        } else {
            size = ml0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return hm.L(((size - 1) << 4) + 12);
    }

    public static int d(ml0 ml0Var) {
        int size;
        if (ml0Var == null) {
            size = 0;
        } else {
            size = ml0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return hm.L(((size - 1) << 4) + 8);
    }
}
