package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public pa5 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        pa5 pa5Var = this.b;
        this.b = null;
        try {
            this.d.k0(pa5Var, false, new la5(this, (byte) 0));
        } finally {
            pa5Var.close();
        }
    }
}
