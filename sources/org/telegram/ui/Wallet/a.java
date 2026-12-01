package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public r55 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        r55 r55Var = this.b;
        this.b = null;
        try {
            this.d.h0(r55Var, false, new n55(this, (byte) 0));
        } finally {
            r55Var.close();
        }
    }
}
