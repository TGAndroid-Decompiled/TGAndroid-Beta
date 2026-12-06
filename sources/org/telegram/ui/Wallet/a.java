package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public b75 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        b75 b75Var = this.b;
        this.b = null;
        try {
            this.d.h0(b75Var, false, new x65(this, (byte) 0));
        } finally {
            b75Var.close();
        }
    }
}
