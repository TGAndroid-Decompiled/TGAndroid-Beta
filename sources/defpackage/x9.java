package defpackage;
public final class x9 {
    public final byte a;
    public final String b;
    public final v9 c;
    public final js2 d;

    public x9(js2 js2Var, String str, v9 v9Var, byte b) {
        this.a = b;
        this.d = js2Var;
        this.b = str;
        this.c = v9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        js2 js2Var = this.d;
        v9 v9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) js2Var.b.get(str);
                if (num != null) {
                    js2Var.d.add(str);
                    try {
                        js2Var.b(num.intValue(), v9Var, obj);
                        return;
                    } catch (Exception e) {
                        js2Var.d.remove(str);
                        throw e;
                    }
                }
                ul4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", v9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) js2Var.b.get(str);
                if (num2 != null) {
                    js2Var.d.add(str);
                    try {
                        js2Var.b(num2.intValue(), v9Var, obj);
                        return;
                    } catch (Exception e2) {
                        js2Var.d.remove(str);
                        throw e2;
                    }
                }
                ul4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", v9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
