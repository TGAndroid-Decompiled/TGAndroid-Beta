package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public y85 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        y85 y85Var = this.b;
        this.b = null;
        try {
            this.d.h0(y85Var, false, new u85(this, (byte) 0));
        } finally {
            y85Var.close();
        }
    }
}
