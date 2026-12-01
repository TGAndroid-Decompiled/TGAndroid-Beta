package defpackage;

import org.json.JSONException;
public final class w33 implements Runnable {
    public final byte a;
    public final a43 b;
    public final JSONException c;

    public w33(a43 a43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = a43Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        w23 w23Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        a43 a43Var = this.b;
        switch (b) {
            case 0:
                l33 l33Var = a43Var.f;
                if (l33Var != null) {
                    l33Var.a(new w23(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
            default:
                l33 l33Var2 = a43Var.f;
                if (l33Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        w23Var = new w23(new i1((byte) 4), message);
                    } else {
                        w23Var = new w23(new i1((byte) 4), "Unknown error");
                    }
                    l33Var2.a(w23Var);
                    return;
                }
                uu5.e("callback");
                throw null;
        }
    }
}
