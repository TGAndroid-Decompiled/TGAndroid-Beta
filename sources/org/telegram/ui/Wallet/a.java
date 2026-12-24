package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public ye5 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        ye5 ye5Var = this.b;
        this.b = null;
        try {
            this.d.k0(ye5Var, false, new ue5(this, (byte) 0));
        } finally {
            ye5Var.close();
        }
    }
}
