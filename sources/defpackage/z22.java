package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z22 implements e32 {
    public final byte a;
    public final TLRPC.User b;

    public z22(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final String run() {
        d98 f;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                f = d98.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                f = d98.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return mqb.k(sb, str, f);
    }
}
