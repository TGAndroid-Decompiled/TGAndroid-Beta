package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xe4 implements Runnable {
    public final byte a;
    public final df4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public xe4(df4 df4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = df4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        df4 df4Var = this.b;
        switch (b) {
            case 0:
                df4Var.f0(document, z);
                return;
            default:
                df4Var.c0(document, z);
                return;
        }
    }
}
