package defpackage;
public final class y9 {
    public final byte a;
    public final String b;
    public final w9 c;
    public final cv2 d;

    public y9(cv2 cv2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = cv2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        cv2 cv2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) cv2Var.b.get(str);
                if (num != null) {
                    cv2Var.d.add(str);
                    try {
                        cv2Var.b(num.intValue(), w9Var, obj);
                        return;
                    } catch (Exception e) {
                        cv2Var.d.remove(str);
                        throw e;
                    }
                }
                jr4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            default:
                Integer num2 = (Integer) cv2Var.b.get(str);
                if (num2 != null) {
                    cv2Var.d.add(str);
                    try {
                        cv2Var.b(num2.intValue(), w9Var, obj);
                        return;
                    } catch (Exception e2) {
                        cv2Var.d.remove(str);
                        throw e2;
                    }
                }
                jr4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
        }
    }
}
