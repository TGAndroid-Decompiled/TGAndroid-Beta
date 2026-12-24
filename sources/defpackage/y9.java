package defpackage;
public final class y9 {
    public final byte a;
    public final String b;
    public final w9 c;
    public final ss2 d;

    public y9(ss2 ss2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = ss2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        ss2 ss2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) ss2Var.b.get(str);
                if (num != null) {
                    ss2Var.d.add(str);
                    try {
                        ss2Var.b(num.intValue(), w9Var, obj);
                        return;
                    } catch (Exception e) {
                        ss2Var.d.remove(str);
                        throw e;
                    }
                }
                nm4.l("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) ss2Var.b.get(str);
                if (num2 != null) {
                    ss2Var.d.add(str);
                    try {
                        ss2Var.b(num2.intValue(), w9Var, obj);
                        return;
                    } catch (Exception e2) {
                        ss2Var.d.remove(str);
                        throw e2;
                    }
                }
                nm4.l("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
