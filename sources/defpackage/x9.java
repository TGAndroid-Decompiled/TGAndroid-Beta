package defpackage;
public final class x9 {
    public final byte a;
    public final String b;
    public final v9 c;
    public final is2 d;

    public x9(is2 is2Var, String str, v9 v9Var, byte b) {
        this.a = b;
        this.d = is2Var;
        this.b = str;
        this.c = v9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        is2 is2Var = this.d;
        v9 v9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) is2Var.b.get(str);
                if (num != null) {
                    is2Var.d.add(str);
                    try {
                        is2Var.b(num.intValue(), v9Var, obj);
                        return;
                    } catch (Exception e) {
                        is2Var.d.remove(str);
                        throw e;
                    }
                }
                ul4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", v9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) is2Var.b.get(str);
                if (num2 != null) {
                    is2Var.d.add(str);
                    try {
                        is2Var.b(num2.intValue(), v9Var, obj);
                        return;
                    } catch (Exception e2) {
                        is2Var.d.remove(str);
                        throw e2;
                    }
                }
                ul4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", v9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
