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

    public final fs getAppGlobalConfig() {
        return getMessagesController().n4;
    }

    public final le8 getColorPalette() {
        return le8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final px2 getContactsController() {
        return px2.r(this.parentAccountInstance.a);
    }

    public final us3 getDownloadController() {
        return us3.q(this.parentAccountInstance.a);
    }

    public final gf4 getFileLoader() {
        return gf4.H(this.parentAccountInstance.a);
    }

    public final hg4 getFileRefController() {
        return hg4.n(this.parentAccountInstance.a);
    }

    public final dj6 getLocationController() {
        return dj6.f(this.parentAccountInstance.a);
    }

    public final rx6 getMediaDataController() {
        return rx6.d0(this.parentAccountInstance.a);
    }

    public final b67 getMemberRequestsController() {
        return b67.a(this.parentAccountInstance.a);
    }

    public final li7 getMessagesController() {
        return li7.s1(this.parentAccountInstance.a);
    }

    public final zk7 getMessagesStorage() {
        return zk7.a0(this.parentAccountInstance.a);
    }

    public final ru7 getNotificationCenter() {
        return ru7.f(this.parentAccountInstance.a);
    }

    public final pw7 getNotificationsController() {
        return pw7.n(this.parentAccountInstance.a);
    }

    public final l5a getSecretChatHelper() {
        return l5a.i(this.parentAccountInstance.a);
    }

    public final ifa getSendMessagesHelper() {
        return ifa.B(this.parentAccountInstance.a);
    }

    public final gab getStatsController() {
        return gab.c(this.parentAccountInstance.a);
    }

    public final djc getUserConfig() {
        return djc.h(this.parentAccountInstance.a);
    }
}
