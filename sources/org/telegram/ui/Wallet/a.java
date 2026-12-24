package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public j95 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        j95 j95Var = this.b;
        this.b = null;
        try {
            this.d.k0(j95Var, false, new f95(this, (byte) 0));
        } finally {
            j95Var.close();
        }
    }
}
