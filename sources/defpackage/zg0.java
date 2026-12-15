package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class zg0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public zg0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final gs getAppGlobalConfig() {
        return getMessagesController().n4;
    }

    public final tf8 getColorPalette() {
        return tf8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final by2 getContactsController() {
        return by2.r(this.parentAccountInstance.a);
    }

    public final lt3 getDownloadController() {
        return lt3.q(this.parentAccountInstance.a);
    }

    public final xf4 getFileLoader() {
        return xf4.H(this.parentAccountInstance.a);
    }

    public final yg4 getFileRefController() {
        return yg4.n(this.parentAccountInstance.a);
    }

    public final ek6 getLocationController() {
        return ek6.f(this.parentAccountInstance.a);
    }

    public final sy6 getMediaDataController() {
        return sy6.d0(this.parentAccountInstance.a);
    }

    public final c77 getMemberRequestsController() {
        return c77.a(this.parentAccountInstance.a);
    }

    public final oj7 getMessagesController() {
        return oj7.s1(this.parentAccountInstance.a);
    }

    public final cm7 getMessagesStorage() {
        return cm7.a0(this.parentAccountInstance.a);
    }

    public final uv7 getNotificationCenter() {
        return uv7.f(this.parentAccountInstance.a);
    }

    public final sx7 getNotificationsController() {
        return sx7.n(this.parentAccountInstance.a);
    }

    public final v6a getSecretChatHelper() {
        return v6a.i(this.parentAccountInstance.a);
    }

    public final tga getSendMessagesHelper() {
        return tga.B(this.parentAccountInstance.a);
    }

    public final zbb getStatsController() {
        return zbb.c(this.parentAccountInstance.a);
    }

    public final ilc getUserConfig() {
        return ilc.h(this.parentAccountInstance.a);
    }
}
