package org.telegram.ui.Wallet;
public final class a {
    public String a;
    public m65 b;
    public byte[] c;
    public final c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        m65 m65Var = this.b;
        this.b = null;
        try {
            this.d.h0(m65Var, false, new i65(this, (byte) 0));
        } finally {
            m65Var.close();
        }
    }
}
