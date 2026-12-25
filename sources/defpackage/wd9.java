package defpackage;

import android.view.View;
import org.telegram.ui.ProxyListActivity;
public final class wd9 implements kn9, we {
    public final ProxyListActivity a;

    public wd9(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override
    public final boolean d(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i >= proxyListActivity.n && i < proxyListActivity.r) {
            proxyListActivity.a.N(i);
            return true;
        }
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        this.a.m0();
    }
}
