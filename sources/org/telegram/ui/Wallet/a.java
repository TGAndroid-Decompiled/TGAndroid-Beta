package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public n65 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        n65 n65Var = this.b;
        this.b = null;
        try {
            this.d.h0(n65Var, false, new j65(this, (byte) 0));
        } finally {
            n65Var.close();
        }
    }
}
