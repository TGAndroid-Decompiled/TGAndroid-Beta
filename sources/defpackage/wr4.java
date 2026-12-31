package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class wr4 implements Runnable {
    public final byte a;
    public final FragmentContextView b;

    public wr4(FragmentContextView fragmentContextView, byte b) {
        this.a = b;
        this.b = fragmentContextView;
    }

    @Override
    public final void run() {
        String k0;
        byte b = this.a;
        FragmentContextView fragmentContextView = this.b;
        switch (b) {
            case 0:
                e eVar = fragmentContextView.h;
                if (fragmentContextView.j0 != null && (eVar instanceof wu1)) {
                    ed2 groupCall = fragmentContextView.n.getGroupCall();
                    if (groupCall != null && groupCall.k()) {
                        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
                        if (currentTime >= 86400) {
                            k0 = rf6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]);
                        } else {
                            k0 = pm.k0(currentTime);
                        }
                        wo woVar = fragmentContextView.m0;
                        if (!fragmentContextView.l0) {
                            k0 = rf6.M0(2131742848, null);
                        }
                        woVar.t(k0, true, true);
                        pm.i3(fragmentContextView.p0, 1000L);
                        fragmentContextView.r.invalidate();
                        return;
                    }
                    fragmentContextView.k0 = false;
                    fragmentContextView.o0 = false;
                    return;
                }
                fragmentContextView.o0 = false;
                return;
            default:
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.f();
                pm.i3(fragmentContextView.w0, 1000L);
                return;
        }
    }
}
