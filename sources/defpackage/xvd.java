package defpackage;
public abstract class xvd {
    public static final int a = 0;

    static {
        int i = cwd.D;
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
            int i = wtd.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static cue b(int i, int i2, fj0 fj0Var, String str, bxe bxeVar) {
        try {
            jve s = cwe.s();
            int i3 = fj0Var.a;
            s.b();
            cwe.r((cwe) s.b, i3);
            String str2 = fj0Var.c;
            s.b();
            cwe.o((cwe) s.b, str2);
            int i4 = fj0Var.b;
            if (i4 != 0) {
                s.b();
                cwe.p((cwe) s.b, i4);
            }
            if (i != 0) {
                s.b();
                cwe.q((cwe) s.b, i);
            }
            if (str != null) {
                s.b();
                cwe.n((cwe) s.b, str);
            }
            qte u = cue.u();
            u.c(s);
            u.b();
            cue.t((cue) u.b, i2);
            if (!bxeVar.equals(bxe.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                cue.p((cue) u.b, bxeVar);
            }
            return (cue) u.a();
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static cve c(int i, bxe bxeVar) {
        try {
            kue s = cve.s();
            s.b();
            cve.r((cve) s.b, i);
            if (!bxeVar.equals(bxe.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                cve.o((cve) s.b, bxeVar);
            }
            return (cve) s.a();
        } catch (Exception e) {
            wtd.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
