package defpackage;
public final class wka implements Runnable {
    public final byte a;
    public final xka b;

    public wka(xka xkaVar, byte b) {
        this.a = b;
        this.b = xkaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        xka xkaVar = this.b;
        switch (b) {
            case 0:
                String str2 = xkaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = fj6.M0(2131754704, null);
                } else {
                    str = fj6.M0(2131751028, null) + "\n" + xkaVar.b.text;
                }
                qk.r0(xkaVar.c, fj6.M0(2131753848, null), str, null);
                return;
            default:
                qk.r0(xkaVar.c, fj6.M0(2131753848, null), fj6.M0(2131751028, null), null);
                return;
        }
    }
}
