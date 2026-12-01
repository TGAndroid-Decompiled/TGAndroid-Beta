package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class w19 implements kb9, ed {
    public final ProxyListActivity a;

    public w19(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override
    public final boolean c(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i >= proxyListActivity.n && i < proxyListActivity.r) {
            proxyListActivity.a.P(i);
            return true;
        }
        return false;
    }

    @Override
    public final void r(hd hdVar, int i) {
        this.a.f0();
    }
}
