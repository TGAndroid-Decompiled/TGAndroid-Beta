package defpackage;
public final class yja implements Runnable {
    public final byte a;
    public final zja b;

    public yja(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                String str2 = zjaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = fi6.M0(2131754704, null);
                } else {
                    str = fi6.M0(2131751064, null) + "\n" + zjaVar.b.text;
                }
                dk.r0(zjaVar.c, fi6.M0(2131753880, null), str, null);
                return;
            default:
                dk.r0(zjaVar.c, fi6.M0(2131753880, null), fi6.M0(2131751064, null), null);
                return;
        }
    }
}
