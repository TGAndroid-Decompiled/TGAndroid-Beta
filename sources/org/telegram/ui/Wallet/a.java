package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public w85 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        w85 w85Var = this.b;
        this.b = null;
        try {
            this.d.h0(w85Var, false, new s85(this, (byte) 0));
        } finally {
            w85Var.close();
        }
    }
}
