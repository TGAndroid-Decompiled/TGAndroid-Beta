package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class z3e extends ConnectivityManager.NetworkCallback {
    public final g4e a;

    public z3e(g4e g4eVar) {
        this.a = g4eVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        g4e g4eVar = this.a;
        synchronized (g4eVar.h) {
            if (g4eVar.d != null && g4eVar.e != null) {
                g4e.j.b("the network is lost", new Object[0]);
                if (g4eVar.e.remove(network)) {
                    g4eVar.d.remove(network);
                }
                g4eVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        g4e g4eVar = this.a;
        synchronized (g4eVar.h) {
            if (g4eVar.d != null && g4eVar.e != null) {
                g4e.j.b("all networks are unavailable.", new Object[0]);
                g4eVar.d.clear();
                g4eVar.e.clear();
                g4eVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
