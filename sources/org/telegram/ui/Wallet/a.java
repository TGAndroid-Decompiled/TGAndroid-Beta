package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public v65 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        v65 v65Var = this.b;
        this.b = null;
        try {
            this.d.h0(v65Var, false, new r65(this, (byte) 0));
        } finally {
            v65Var.close();
        }
    }
}
