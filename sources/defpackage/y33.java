package defpackage;

import org.json.JSONException;
public final class y33 implements Runnable {
    public final byte a;
    public final c43 b;
    public final JSONException c;

    public y33(c43 c43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = c43Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        y23 y23Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        c43 c43Var = this.b;
        switch (b) {
            case 0:
                o33 o33Var = c43Var.f;
                if (o33Var != null) {
                    o33Var.a(new y23(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            default:
                o33 o33Var2 = c43Var.f;
                if (o33Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        y23Var = new y23(new i1((byte) 4), message);
                    } else {
                        y23Var = new y23(new i1((byte) 4), "Unknown error");
                    }
                    o33Var2.a(y23Var);
                    return;
                }
                pt5.e("callback");
                throw null;
        }
    }
}
