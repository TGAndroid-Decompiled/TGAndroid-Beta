package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public v75 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        v75 v75Var = this.b;
        this.b = null;
        try {
            this.d.k0(v75Var, false, new r75(this, (byte) 0));
        } finally {
            v75Var.close();
        }
    }
}
