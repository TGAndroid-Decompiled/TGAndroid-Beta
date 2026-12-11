package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class x1e extends ConnectivityManager.NetworkCallback {
    public final e2e a;

    public x1e(e2e e2eVar) {
        this.a = e2eVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        e2e e2eVar = this.a;
        synchronized (e2eVar.h) {
            if (e2eVar.d != null && e2eVar.e != null) {
                e2e.j.b("the network is lost", new Object[0]);
                if (e2eVar.e.remove(network)) {
                    e2eVar.d.remove(network);
                }
                e2eVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        e2e e2eVar = this.a;
        synchronized (e2eVar.h) {
            if (e2eVar.d != null && e2eVar.e != null) {
                e2e.j.b("all networks are unavailable.", new Object[0]);
                e2eVar.d.clear();
                e2eVar.e.clear();
                e2eVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
