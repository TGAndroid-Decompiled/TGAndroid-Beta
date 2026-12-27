package defpackage;
public abstract class xuf {
    public static final int a = 0;

    static {
        int i = cvf.G;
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
            int i = vsf.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static zsg b(int i, int i2, yk0 yk0Var, String str, xvg xvgVar) {
        try {
            gug s = zug.s();
            int i3 = yk0Var.a;
            s.b();
            zug.r((zug) s.b, i3);
            String str2 = yk0Var.c;
            s.b();
            zug.o((zug) s.b, str2);
            int i4 = yk0Var.b;
            if (i4 != 0) {
                s.b();
                zug.p((zug) s.b, i4);
            }
            if (i != 0) {
                s.b();
                zug.q((zug) s.b, i);
            }
            if (str != null) {
                s.b();
                zug.n((zug) s.b, str);
            }
            nsg u = zsg.u();
            u.c(s);
            u.b();
            zsg.t((zsg) u.b, i2);
            if (!xvgVar.equals(xvg.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                zsg.p((zsg) u.b, xvgVar);
            }
            return (zsg) u.a();
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static ztg c(int i, xvg xvgVar) {
        try {
            htg s = ztg.s();
            s.b();
            ztg.r((ztg) s.b, i);
            if (!xvgVar.equals(xvg.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                ztg.o((ztg) s.b, xvgVar);
            }
            return (ztg) s.a();
        } catch (Exception e) {
            vsf.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
