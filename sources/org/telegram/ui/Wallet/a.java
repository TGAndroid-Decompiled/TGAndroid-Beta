package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public b95 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        b95 b95Var = this.b;
        this.b = null;
        try {
            this.d.h0(b95Var, false, new x85(this, (byte) 0));
        } finally {
            b95Var.close();
        }
    }
}
