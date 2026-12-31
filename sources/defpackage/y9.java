package defpackage;
public final class y9 {
    public final byte a;
    public final String b;
    public final w9 c;
    public final qq2 d;

    public y9(qq2 qq2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = qq2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        qq2 qq2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) qq2Var.b.get(str);
                if (num != null) {
                    qq2Var.d.add(str);
                    try {
                        qq2Var.b(num.intValue(), w9Var, obj);
                        return;
                    } catch (Exception e) {
                        qq2Var.d.remove(str);
                        throw e;
                    }
                }
                tk4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) qq2Var.b.get(str);
                if (num2 != null) {
                    qq2Var.d.add(str);
                    try {
                        qq2Var.b(num2.intValue(), w9Var, obj);
                        return;
                    } catch (Exception e2) {
                        qq2Var.d.remove(str);
                        throw e2;
                    }
                }
                tk4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
