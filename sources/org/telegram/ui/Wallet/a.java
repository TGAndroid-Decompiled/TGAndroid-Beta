package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public l65 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        l65 l65Var = this.b;
        this.b = null;
        try {
            this.d.h0(l65Var, false, new h65(this, (byte) 0));
        } finally {
            l65Var.close();
        }
    }
}
