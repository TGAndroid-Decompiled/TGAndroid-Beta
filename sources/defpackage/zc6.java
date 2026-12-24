package defpackage;

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;
public final class zc6 implements Runnable {
    public final byte a;
    public final LaunchActivity b;

    public zc6(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void run() {
        WeakReference weakReference;
        byte b = this.a;
        e eVar = null;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                launchActivity.B1 = null;
                return;
            case 1:
                String str2 = LaunchActivity.J1;
                launchActivity.C1 = null;
                return;
            case 2:
                String str3 = LaunchActivity.J1;
                launchActivity.getClass();
                d51 d51Var = new d51(launchActivity, null);
                d51Var.h(2131624009, new String[0]);
                d51Var.b.setText(xo6.M0(2131742154, null));
                e R = LaunchActivity.R();
                if (R != null) {
                    w51.g(R, d51Var, 1500).j();
                    try {
                        R.fragmentView.performHapticFeedback(3, 2);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 3:
                String str4 = LaunchActivity.J1;
                if (launchActivity.W0 != null) {
                    File file = new File(a.h(), yz6.p(new StringBuilder("remote"), launchActivity.W0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = launchActivity.W0;
                    k8c r = l8c.r(file, tL_theme.title, tL_theme, true);
                    if (r != null) {
                        launchActivity.u0(new hbc(r, true, 0, false, false));
                    }
                    launchActivity.j0();
                    return;
                }
                return;
            case 4:
                String str5 = LaunchActivity.J1;
                if (!launchActivity.D1) {
                    try {
                        ef z = el.z(launchActivity);
                        z.setOnDismissListener(new cd6(launchActivity, (byte) 0));
                        launchActivity.D1 = true;
                        z.show();
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                return;
            case 5:
                String str6 = LaunchActivity.J1;
                if (!launchActivity.s0.getFragmentStack().isEmpty()) {
                    launchActivity.s0.getFragmentStack().get(0).showDialog(new iob(launchActivity, launchActivity.n0, launchActivity.l0, launchActivity.m0));
                    return;
                }
                return;
            case 6:
                String str7 = LaunchActivity.J1;
                fn5.j0 = false;
                fn5.k(launchActivity);
                return;
            case 7:
                String str8 = LaunchActivity.J1;
                if (cn.g != -10 && cn.f == -10 && launchActivity.getResources().getConfiguration().smallestScreenWidthDp < 600 && (weakReference = cn.i) != null && weakReference.get() == launchActivity) {
                    int i = cn.h;
                    int i2 = cn.g;
                    cn.g = -10;
                    cn.h = -10;
                    cn.i = null;
                    try {
                        launchActivity.setRequestedOrientation(i);
                        launchActivity.setRequestedOrientation(i2);
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
            case 8:
                String str9 = LaunchActivity.J1;
                if (launchActivity.Z0) {
                    launchActivity.Z0 = false;
                    launchActivity.H(false, false, true);
                    return;
                }
                return;
            case 9:
                String str10 = LaunchActivity.J1;
                launchActivity.H(false, true, false);
                if (LaunchActivity.R() != null && LaunchActivity.R().getLastStoryViewer() != null) {
                    LaunchActivity.R().getLastStoryViewer().U();
                    return;
                }
                return;
            case 10:
                String str11 = LaunchActivity.J1;
                ArrayList arrayList = launchActivity.h0;
                ArrayList arrayList2 = launchActivity.i0;
                if (cn.S1()) {
                    if (!arrayList2.isEmpty()) {
                        eVar = (e) y50.g(1, arrayList2);
                    }
                } else if (!arrayList.isEmpty()) {
                    eVar = (e) y50.g(1, arrayList);
                }
                if (!(eVar instanceof ProxyListActivity) && !(eVar instanceof gf9)) {
                    launchActivity.u0(new ProxyListActivity());
                    return;
                }
                return;
            default:
                String str12 = LaunchActivity.J1;
                launchActivity.u0(new wl6());
                return;
        }
    }
}
