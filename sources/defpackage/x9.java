package defpackage;
public final class x9 {
    public final byte a;
    public final String b;
    public final v9 c;
    public final es2 d;

    public x9(es2 es2Var, String str, v9 v9Var, byte b) {
        this.a = b;
        this.d = es2Var;
        this.b = str;
        this.c = v9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        es2 es2Var = this.d;
        v9 v9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) es2Var.b.get(str);
                if (num != null) {
                    es2Var.d.add(str);
                    try {
                        es2Var.b(num.intValue(), v9Var, obj);
                        return;
                    } catch (Exception e) {
                        es2Var.d.remove(str);
                        throw e;
                    }
                }
                ql4.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", v9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) es2Var.b.get(str);
                if (num2 != null) {
                    es2Var.d.add(str);
                    try {
                        es2Var.b(num2.intValue(), v9Var, obj);
                        return;
                    } catch (Exception e2) {
                        es2Var.d.remove(str);
                        throw e2;
                    }
                }
                ql4.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", v9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
