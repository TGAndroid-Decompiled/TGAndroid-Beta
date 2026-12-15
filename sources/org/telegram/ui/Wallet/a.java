package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public z85 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        z85 z85Var = this.b;
        this.b = null;
        try {
            this.d.h0(z85Var, false, new v85(this, (byte) 0));
        } finally {
            z85Var.close();
        }
    }
}
