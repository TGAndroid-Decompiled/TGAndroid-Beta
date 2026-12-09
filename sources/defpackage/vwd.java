package defpackage;
public abstract class vwd {
    public static final int a = 0;

    static {
        int i = axd.D;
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
            int i = tud.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static ave b(int i, int i2, pj0 pj0Var, String str, yxe yxeVar) {
        try {
            hwe s = axe.s();
            int i3 = pj0Var.a;
            s.b();
            axe.r((axe) s.b, i3);
            String str2 = pj0Var.c;
            s.b();
            axe.o((axe) s.b, str2);
            int i4 = pj0Var.b;
            if (i4 != 0) {
                s.b();
                axe.p((axe) s.b, i4);
            }
            if (i != 0) {
                s.b();
                axe.q((axe) s.b, i);
            }
            if (str != null) {
                s.b();
                axe.n((axe) s.b, str);
            }
            oue u = ave.u();
            u.c(s);
            u.b();
            ave.t((ave) u.b, i2);
            if (!yxeVar.equals(yxe.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                ave.p((ave) u.b, yxeVar);
            }
            return (ave) u.a();
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static awe c(int i, yxe yxeVar) {
        try {
            ive s = awe.s();
            s.b();
            awe.r((awe) s.b, i);
            if (!yxeVar.equals(yxe.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                awe.o((awe) s.b, yxeVar);
            }
            return (awe) s.a();
        } catch (Exception e) {
            tud.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
