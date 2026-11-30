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
        ka8 f;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                f = ka8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                f = ka8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return irb.l(sb, str, f);
    }
}
