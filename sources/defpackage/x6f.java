package defpackage;
public abstract class x6f {
    public static void a(ui9 ui9Var, ewb ewbVar) {
        boolean o;
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        ui9Var.p(jwb.w0(jwb.Di, ewbVar), o);
    }

    public static int b(wl0 wl0Var) {
        int i = 0;
        if (wl0Var == null) {
            return 0;
        }
        int c = c(wl0Var);
        int max = Math.max(0, wl0Var.c);
        if (max > 0) {
            i = am.M(kq1.j(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(wl0 wl0Var) {
        int size;
        if (wl0Var == null) {
            size = 0;
        } else {
            size = wl0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return am.M(((size - 1) << 4) + 12);
    }

    public static int d(wl0 wl0Var) {
        int size;
        if (wl0Var == null) {
            size = 0;
        } else {
            size = wl0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return am.M(((size - 1) << 4) + 8);
    }
}
