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

    public final nf8 getColorPalette() {
        return nf8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final by2 getContactsController() {
        return by2.r(this.parentAccountInstance.a);
    }

    public final it3 getDownloadController() {
        return it3.q(this.parentAccountInstance.a);
    }

    public final uf4 getFileLoader() {
        return uf4.H(this.parentAccountInstance.a);
    }

    public final vg4 getFileRefController() {
        return vg4.n(this.parentAccountInstance.a);
    }

    public final zj6 getLocationController() {
        return zj6.f(this.parentAccountInstance.a);
    }

    public final my6 getMediaDataController() {
        return my6.d0(this.parentAccountInstance.a);
    }

    public final w67 getMemberRequestsController() {
        return w67.a(this.parentAccountInstance.a);
    }

    public final ij7 getMessagesController() {
        return ij7.s1(this.parentAccountInstance.a);
    }

    public final wl7 getMessagesStorage() {
        return wl7.a0(this.parentAccountInstance.a);
    }

    public final ov7 getNotificationCenter() {
        return ov7.f(this.parentAccountInstance.a);
    }

    public final mx7 getNotificationsController() {
        return mx7.n(this.parentAccountInstance.a);
    }

    public final p6a getSecretChatHelper() {
        return p6a.i(this.parentAccountInstance.a);
    }

    public final nga getSendMessagesHelper() {
        return nga.B(this.parentAccountInstance.a);
    }

    public final tbb getStatsController() {
        return tbb.c(this.parentAccountInstance.a);
    }

    public final wkc getUserConfig() {
        return wkc.h(this.parentAccountInstance.a);
    }
}
