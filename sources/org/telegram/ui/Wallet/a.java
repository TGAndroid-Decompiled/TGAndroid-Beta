package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public ue5 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        ue5 ue5Var = this.b;
        this.b = null;
        try {
            this.d.k0(ue5Var, false, new qe5(this, (byte) 0));
        } finally {
            ue5Var.close();
        }
    }
}
