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

    public final qf8 getColorPalette() {
        return qf8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final by2 getContactsController() {
        return by2.r(this.parentAccountInstance.a);
    }

    public final kt3 getDownloadController() {
        return kt3.q(this.parentAccountInstance.a);
    }

    public final wf4 getFileLoader() {
        return wf4.H(this.parentAccountInstance.a);
    }

    public final xg4 getFileRefController() {
        return xg4.n(this.parentAccountInstance.a);
    }

    public final bk6 getLocationController() {
        return bk6.f(this.parentAccountInstance.a);
    }

    public final py6 getMediaDataController() {
        return py6.d0(this.parentAccountInstance.a);
    }

    public final z67 getMemberRequestsController() {
        return z67.a(this.parentAccountInstance.a);
    }

    public final lj7 getMessagesController() {
        return lj7.s1(this.parentAccountInstance.a);
    }

    public final zl7 getMessagesStorage() {
        return zl7.a0(this.parentAccountInstance.a);
    }

    public final rv7 getNotificationCenter() {
        return rv7.f(this.parentAccountInstance.a);
    }

    public final px7 getNotificationsController() {
        return px7.n(this.parentAccountInstance.a);
    }

    public final s6a getSecretChatHelper() {
        return s6a.i(this.parentAccountInstance.a);
    }

    public final qga getSendMessagesHelper() {
        return qga.B(this.parentAccountInstance.a);
    }

    public final wbb getStatsController() {
        return wbb.c(this.parentAccountInstance.a);
    }

    public final dlc getUserConfig() {
        return dlc.h(this.parentAccountInstance.a);
    }
}
