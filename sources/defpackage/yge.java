package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
public final class yge extends ConnectivityManager.NetworkCallback {
    public final fhe a;

    public yge(fhe fheVar) {
        this.a = fheVar;
    }

    @Override
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override
    public final void onLost(Network network) {
        fhe fheVar = this.a;
        synchronized (fheVar.h) {
            if (fheVar.d != null && fheVar.e != null) {
                fhe.j.b("the network is lost", new Object[0]);
                if (fheVar.e.remove(network)) {
                    fheVar.d.remove(network);
                }
                fheVar.b();
            }
        }
    }

    @Override
    public final void onUnavailable() {
        fhe fheVar = this.a;
        synchronized (fheVar.h) {
            if (fheVar.d != null && fheVar.e != null) {
                fhe.j.b("all networks are unavailable.", new Object[0]);
                fheVar.d.clear();
                fheVar.e.clear();
                fheVar.b();
            }
        }
    }

    @Override
    public final void onAvailable(Network network) {
    }
}
