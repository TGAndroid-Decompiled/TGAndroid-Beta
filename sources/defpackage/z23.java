package defpackage;

import org.json.JSONException;
public final class z23 implements Runnable {
    public final byte a;
    public final d33 b;
    public final JSONException c;

    public z23(d33 d33Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = d33Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        a23 a23Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        d33 d33Var = this.b;
        switch (b) {
            case 0:
                p23 p23Var = d33Var.f;
                if (p23Var != null) {
                    p23Var.f(new a23(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
            default:
                p23 p23Var2 = d33Var.f;
                if (p23Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        a23Var = new a23(new h1((byte) 4), message);
                    } else {
                        a23Var = new a23(new h1((byte) 4), "Unknown error");
                    }
                    p23Var2.f(a23Var);
                    return;
                }
                lv5.f("callback");
                throw null;
        }
    }
}
