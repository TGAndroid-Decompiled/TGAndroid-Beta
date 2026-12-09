package defpackage;

import org.json.JSONException;
public final class z43 implements Runnable {
    public final byte a;
    public final d53 b;
    public final JSONException c;

    public z43(d53 d53Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = d53Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        a43 a43Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        d53 d53Var = this.b;
        switch (b) {
            case 0:
                p43 p43Var = d53Var.f;
                if (p43Var != null) {
                    p43Var.F(new a43(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            default:
                p43 p43Var2 = d53Var.f;
                if (p43Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        a43Var = new a43(new i1((byte) 4), message);
                    } else {
                        a43Var = new a43(new i1((byte) 4), "Unknown error");
                    }
                    p43Var2.F(a43Var);
                    return;
                }
                hx5.e("callback");
                throw null;
        }
    }
}
