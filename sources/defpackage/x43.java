package defpackage;

import org.json.JSONException;
public final class x43 implements Runnable {
    public final byte a;
    public final b53 b;
    public final JSONException c;

    public x43(b53 b53Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = b53Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        y33 y33Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        b53 b53Var = this.b;
        switch (b) {
            case 0:
                n43 n43Var = b53Var.f;
                if (n43Var != null) {
                    n43Var.D(new y33(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            default:
                n43 n43Var2 = b53Var.f;
                if (n43Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        y33Var = new y33(new i1((byte) 4), message);
                    } else {
                        y33Var = new y33(new i1((byte) 4), "Unknown error");
                    }
                    n43Var2.D(y33Var);
                    return;
                }
                fx5.e("callback");
                throw null;
        }
    }
}
