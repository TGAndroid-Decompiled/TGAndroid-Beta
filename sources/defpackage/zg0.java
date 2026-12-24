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

    public final hh8 getColorPalette() {
        return hh8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final yx2 getContactsController() {
        return yx2.r(this.parentAccountInstance.a);
    }

    public final ot3 getDownloadController() {
        return ot3.q(this.parentAccountInstance.a);
    }

    public final uf4 getFileLoader() {
        return uf4.I(this.parentAccountInstance.a);
    }

    public final vg4 getFileRefController() {
        return vg4.n(this.parentAccountInstance.a);
    }

    public final qk6 getLocationController() {
        return qk6.f(this.parentAccountInstance.a);
    }

    public final uz6 getMediaDataController() {
        return uz6.e0(this.parentAccountInstance.a);
    }

    public final f87 getMemberRequestsController() {
        return f87.a(this.parentAccountInstance.a);
    }

    public final pk7 getMessagesController() {
        return pk7.u1(this.parentAccountInstance.a);
    }

    public final en7 getMessagesStorage() {
        return en7.a0(this.parentAccountInstance.a);
    }

    public final xw7 getNotificationCenter() {
        return xw7.f(this.parentAccountInstance.a);
    }

    public final vy7 getNotificationsController() {
        return vy7.n(this.parentAccountInstance.a);
    }

    public final q8a getSecretChatHelper() {
        return q8a.i(this.parentAccountInstance.a);
    }

    public final pia getSendMessagesHelper() {
        return pia.B(this.parentAccountInstance.a);
    }

    public final tdb getStatsController() {
        return tdb.c(this.parentAccountInstance.a);
    }

    public final znc getUserConfig() {
        return znc.h(this.parentAccountInstance.a);
    }
}
