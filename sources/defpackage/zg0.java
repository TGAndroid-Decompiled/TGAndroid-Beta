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

    public final rf8 getColorPalette() {
        return rf8.e(this.parentAccountInstance.a);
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

    public final ck6 getLocationController() {
        return ck6.f(this.parentAccountInstance.a);
    }

    public final qy6 getMediaDataController() {
        return qy6.d0(this.parentAccountInstance.a);
    }

    public final a77 getMemberRequestsController() {
        return a77.a(this.parentAccountInstance.a);
    }

    public final mj7 getMessagesController() {
        return mj7.s1(this.parentAccountInstance.a);
    }

    public final am7 getMessagesStorage() {
        return am7.a0(this.parentAccountInstance.a);
    }

    public final sv7 getNotificationCenter() {
        return sv7.f(this.parentAccountInstance.a);
    }

    public final qx7 getNotificationsController() {
        return qx7.n(this.parentAccountInstance.a);
    }

    public final t6a getSecretChatHelper() {
        return t6a.i(this.parentAccountInstance.a);
    }

    public final rga getSendMessagesHelper() {
        return rga.B(this.parentAccountInstance.a);
    }

    public final xbb getStatsController() {
        return xbb.c(this.parentAccountInstance.a);
    }

    public final glc getUserConfig() {
        return glc.h(this.parentAccountInstance.a);
    }
}
