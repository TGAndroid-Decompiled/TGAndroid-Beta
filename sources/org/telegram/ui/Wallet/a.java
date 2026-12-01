package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public s55 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        s55 s55Var = this.b;
        this.b = null;
        try {
            this.d.h0(s55Var, false, new o55(this, (byte) 0));
        } finally {
            s55Var.close();
        }
    }
}
