package defpackage;
public final class y9 {
    public final byte a;
    public final String b;
    public final w9 c;
    public final uu2 d;

    public y9(uu2 uu2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = uu2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        uu2 uu2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) uu2Var.b.get(str);
                if (num != null) {
                    uu2Var.d.add(str);
                    try {
                        uu2Var.b(num.intValue(), w9Var, obj);
                        return;
                    } catch (Exception e) {
                        uu2Var.d.remove(str);
                        throw e;
                    }
                }
                ar4.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) uu2Var.b.get(str);
                if (num2 != null) {
                    uu2Var.d.add(str);
                    try {
                        uu2Var.b(num2.intValue(), w9Var, obj);
                        return;
                    } catch (Exception e2) {
                        uu2Var.d.remove(str);
                        throw e2;
                    }
                }
                ar4.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
