package defpackage;
public abstract class yog {
    public static final int a = 0;

    static {
        int i = dpg.G;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ":" + message;
            int i = xmg.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static anh b(int i, int i2, fk0 fk0Var, String str, yph yphVar) {
        try {
            hoh s = aph.s();
            int i3 = fk0Var.a;
            s.b();
            aph.r((aph) s.b, i3);
            String str2 = fk0Var.c;
            s.b();
            aph.o((aph) s.b, str2);
            int i4 = fk0Var.b;
            if (i4 != 0) {
                s.b();
                aph.p((aph) s.b, i4);
            }
            if (i != 0) {
                s.b();
                aph.q((aph) s.b, i);
            }
            if (str != null) {
                s.b();
                aph.n((aph) s.b, str);
            }
            omh u = anh.u();
            u.c(s);
            u.b();
            anh.t((anh) u.b, i2);
            if (!yphVar.equals(yph.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                anh.p((anh) u.b, yphVar);
            }
            return (anh) u.a();
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static aoh c(int i, yph yphVar) {
        try {
            inh s = aoh.s();
            s.b();
            aoh.r((aoh) s.b, i);
            if (!yphVar.equals(yph.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                aoh.o((aoh) s.b, yphVar);
            }
            return (aoh) s.a();
        } catch (Exception e) {
            xmg.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
