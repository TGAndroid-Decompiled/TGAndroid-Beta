package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z52 implements e62 {
    public final byte a;
    public final TLRPC.User b;

    public z52(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final String run() {
        wn8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = wn8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = wn8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return ayb.k(sb, str, g);
    }
}
