package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public h85 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        h85 h85Var = this.b;
        this.b = null;
        try {
            this.d.h0(h85Var, false, new d85(this, (byte) 0));
        } finally {
            h85Var.close();
        }
    }
}
