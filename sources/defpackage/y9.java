package defpackage;
public final class y9 {
    public final byte a;
    public final String b;
    public final w9 c;
    public final us2 d;

    public y9(us2 us2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = us2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        us2 us2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) us2Var.b.get(str);
                if (num != null) {
                    us2Var.d.add(str);
                    try {
                        us2Var.b(num.intValue(), w9Var, obj);
                        return;
                    } catch (Exception e) {
                        us2Var.d.remove(str);
                        throw e;
                    }
                }
                km4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) us2Var.b.get(str);
                if (num2 != null) {
                    us2Var.d.add(str);
                    try {
                        us2Var.b(num2.intValue(), w9Var, obj);
                        return;
                    } catch (Exception e2) {
                        us2Var.d.remove(str);
                        throw e2;
                    }
                }
                km4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
