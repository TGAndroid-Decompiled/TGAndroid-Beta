package defpackage;

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;
public final class x66 implements Runnable {
    public final byte a;
    public final LaunchActivity b;

    public x66(LaunchActivity launchActivity, byte b) {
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
                String str = LaunchActivity.G1;
                launchActivity.y1 = null;
                return;
            case 1:
                String str2 = LaunchActivity.G1;
                launchActivity.z1 = null;
                return;
            case 2:
                String str3 = LaunchActivity.G1;
                launchActivity.getClass();
                i31 i31Var = new i31(launchActivity, null);
                i31Var.h(2131624009, new String[0]);
                i31Var.b.setText(wi6.M0(2131742185, null));
                e R = LaunchActivity.R();
                if (R != null) {
                    b41.g(R, i31Var, 1500).j();
                    try {
                        R.fragmentView.performHapticFeedback(3, 2);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 3:
                String str4 = LaunchActivity.G1;
                if (launchActivity.T0 != null) {
                    File file = new File(a.h(), j47.p(new StringBuilder("remote"), launchActivity.T0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = launchActivity.T0;
                    o0c r = p0c.r(file, tL_theme.title, tL_theme, true);
                    if (r != null) {
                        launchActivity.u0(new k3c(r, true, 0, false, false));
                    }
                    launchActivity.j0();
                    return;
                }
                return;
            case 4:
                String str5 = LaunchActivity.G1;
                if (!launchActivity.A1) {
                    try {
                        de z = dk.z(launchActivity);
                        z.setOnDismissListener(new a76(launchActivity, (byte) 0));
                        launchActivity.A1 = true;
                        z.show();
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                return;
            case 5:
                String str6 = LaunchActivity.G1;
                if (!launchActivity.p0.getFragmentStack().isEmpty()) {
                    launchActivity.p0.getFragmentStack().get(0).showDialog(new ngb(launchActivity, launchActivity.k0, launchActivity.i0, launchActivity.j0));
                    return;
                }
                return;
            case 6:
                String str7 = LaunchActivity.G1;
                qh5.g0 = false;
                qh5.k(launchActivity);
                return;
            case 7:
                String str8 = LaunchActivity.G1;
                if (bm.g != -10 && bm.f == -10 && launchActivity.getResources().getConfiguration().smallestScreenWidthDp < 600 && (weakReference = bm.i) != null && weakReference.get() == launchActivity) {
                    int i = bm.h;
                    int i2 = bm.g;
                    bm.g = -10;
                    bm.h = -10;
                    bm.i = null;
                    try {
                        launchActivity.setRequestedOrientation(i);
                        launchActivity.setRequestedOrientation(i2);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                return;
            case 8:
                String str9 = LaunchActivity.G1;
                if (launchActivity.W0) {
                    launchActivity.W0 = false;
                    launchActivity.I(false, false, true);
                    return;
                }
                return;
            case 9:
                String str10 = LaunchActivity.G1;
                launchActivity.I(false, true, false);
                if (LaunchActivity.R() != null && LaunchActivity.R().getLastStoryViewer() != null) {
                    LaunchActivity.R().getLastStoryViewer().U();
                    return;
                }
                return;
            case 10:
                String str11 = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.e0;
                ArrayList arrayList2 = launchActivity.f0;
                if (bm.S1()) {
                    if (!arrayList2.isEmpty()) {
                        eVar = (e) o40.h(1, arrayList2);
                    }
                } else if (!arrayList.isEmpty()) {
                    eVar = (e) o40.h(1, arrayList);
                }
                if (!(eVar instanceof ProxyListActivity) && !(eVar instanceof q89)) {
                    launchActivity.u0(new ProxyListActivity());
                    return;
                }
                return;
            default:
                String str12 = LaunchActivity.G1;
                launchActivity.u0(new vf6());
                return;
        }
    }
}
