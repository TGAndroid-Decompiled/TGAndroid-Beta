package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public z35 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        z35 z35Var = this.b;
        this.b = null;
        try {
            this.d.e0(z35Var, false, new v35(this, (byte) 0));
        } finally {
            z35Var.close();
        }
    }
}
