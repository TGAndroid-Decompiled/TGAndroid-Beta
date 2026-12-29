package defpackage;
public final class w9 {
    public final byte a;
    public final String b;
    public final u9 c;
    public final gs2 d;

    public w9(gs2 gs2Var, String str, u9 u9Var, byte b) {
        this.a = b;
        this.d = gs2Var;
        this.b = str;
        this.c = u9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        gs2 gs2Var = this.d;
        u9 u9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) gs2Var.b.get(str);
                if (num != null) {
                    gs2Var.d.add(str);
                    try {
                        gs2Var.b(num.intValue(), u9Var, obj);
                        return;
                    } catch (Exception e) {
                        gs2Var.d.remove(str);
                        throw e;
                    }
                }
                gn4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", u9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) gs2Var.b.get(str);
                if (num2 != null) {
                    gs2Var.d.add(str);
                    try {
                        gs2Var.b(num2.intValue(), u9Var, obj);
                        return;
                    } catch (Exception e2) {
                        gs2Var.d.remove(str);
                        throw e2;
                    }
                }
                gn4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", u9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
