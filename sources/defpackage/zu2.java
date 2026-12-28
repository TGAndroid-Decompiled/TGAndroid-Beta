package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class zu2 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final int d;

    public zu2(boolean z, int i, int i2) {
        this.a = (byte) 2;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ConnectionsManager.lambda$onPremiumFloodWait$21(this.b, this.c, this.d);
                return;
            case 1:
                ConnectionsManager.lambda$onRequestNewServerIpAndPort$16(this.b, this.c, this.d);
                return;
            default:
                ConnectionsManager.lambda$onPremiumFloodWait$20(this.c, this.b, this.d);
                return;
        }
    }

    public zu2(int i, boolean z, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = z;
        this.d = i2;
    }
}
