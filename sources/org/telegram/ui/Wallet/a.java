package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public v45 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        v45 v45Var = this.b;
        this.b = null;
        try {
            this.d.e0(v45Var, false, new r45(this, (byte) 0));
        } finally {
            v45Var.close();
        }
    }
}
