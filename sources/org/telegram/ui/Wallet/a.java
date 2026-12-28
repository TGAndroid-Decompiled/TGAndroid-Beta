package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public oa5 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        oa5 oa5Var = this.b;
        this.b = null;
        try {
            this.d.k0(oa5Var, false, new ka5(this, (byte) 0));
        } finally {
            oa5Var.close();
        }
    }
}
