package defpackage;

import org.telegram.messenger.a;
public abstract class z0f {
    public static void a(String str, w46 w46Var, v46 v46Var) {
        b(str, w46Var, v46Var, false);
    }

    public static void b(String str, w46 w46Var, v46 v46Var, boolean z) {
        if (z) {
            try {
                mm7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, w46Var, v46Var, true);
                    return;
                }
                v46Var.l(e);
                mf4.g(e, false);
                return;
            } catch (Exception e2) {
                v46Var.l(e2);
                mf4.g(e2, true);
                return;
            } catch (Throwable th) {
                v46Var.l(null);
                mf4.g(th, false);
                return;
            }
        }
        g1f.a().c(str).addOnSuccessListener(new c35(w46Var, (byte) 21)).addOnFailureListener(new c35(v46Var, (byte) 22));
    }
}
