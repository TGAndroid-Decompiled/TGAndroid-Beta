package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public u45 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        u45 u45Var = this.b;
        this.b = null;
        try {
            this.d.h0(u45Var, false, new q45(this, (byte) 0));
        } finally {
            u45Var.close();
        }
    }
}
