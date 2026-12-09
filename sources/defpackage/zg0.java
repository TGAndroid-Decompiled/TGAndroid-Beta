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

    public final ue8 getColorPalette() {
        return ue8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final sx2 getContactsController() {
        return sx2.r(this.parentAccountInstance.a);
    }

    public final ws3 getDownloadController() {
        return ws3.q(this.parentAccountInstance.a);
    }

    public final hf4 getFileLoader() {
        return hf4.H(this.parentAccountInstance.a);
    }

    public final ig4 getFileRefController() {
        return ig4.n(this.parentAccountInstance.a);
    }

    public final ej6 getLocationController() {
        return ej6.f(this.parentAccountInstance.a);
    }

    public final dy6 getMediaDataController() {
        return dy6.d0(this.parentAccountInstance.a);
    }

    public final n67 getMemberRequestsController() {
        return n67.a(this.parentAccountInstance.a);
    }

    public final xi7 getMessagesController() {
        return xi7.s1(this.parentAccountInstance.a);
    }

    public final ml7 getMessagesStorage() {
        return ml7.a0(this.parentAccountInstance.a);
    }

    public final dv7 getNotificationCenter() {
        return dv7.f(this.parentAccountInstance.a);
    }

    public final cx7 getNotificationsController() {
        return cx7.n(this.parentAccountInstance.a);
    }

    public final t5a getSecretChatHelper() {
        return t5a.i(this.parentAccountInstance.a);
    }

    public final qfa getSendMessagesHelper() {
        return qfa.B(this.parentAccountInstance.a);
    }

    public final lab getStatsController() {
        return lab.c(this.parentAccountInstance.a);
    }

    public final njc getUserConfig() {
        return njc.h(this.parentAccountInstance.a);
    }
}
