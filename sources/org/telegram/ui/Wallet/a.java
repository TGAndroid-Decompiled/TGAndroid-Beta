package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public g85 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        g85 g85Var = this.b;
        this.b = null;
        try {
            this.d.h0(g85Var, false, new c85(this, (byte) 0));
        } finally {
            g85Var.close();
        }
    }
}
