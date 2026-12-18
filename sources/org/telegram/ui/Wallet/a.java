package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public pd5 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        pd5 pd5Var = this.b;
        this.b = null;
        try {
            this.d.h0(pd5Var, false, new ld5(this, (byte) 0));
        } finally {
            pd5Var.close();
        }
    }
}
