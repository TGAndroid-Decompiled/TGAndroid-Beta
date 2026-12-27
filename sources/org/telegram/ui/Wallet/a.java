package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public re5 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        re5 re5Var = this.b;
        this.b = null;
        try {
            this.d.k0(re5Var, false, new ne5(this, (byte) 0));
        } finally {
            re5Var.close();
        }
    }
}
