package defpackage;

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;
public final class wua implements Runnable {
    public final byte a;

    public wua(byte b) {
        this.a = b;
    }

    @Override
    public final void run() {
        c41 Y;
        e c0;
        int i = 0;
        switch (this.a) {
            case 0:
                return;
            case 1:
                e S = LaunchActivity.S();
                if (S != null) {
                    pyc pycVar = new pyc();
                    h1d h1dVar = pycVar.o0;
                    if (h1dVar != null) {
                        h1dVar.b(false);
                    }
                    if (!pycVar.l0) {
                        pycVar.N0 = true;
                    } else {
                        pycVar.N0 = false;
                        pycVar.k0 = 1;
                        is1 is1Var = pycVar.x0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    }
                    S.presentFragment(pycVar);
                    return;
                }
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if ((S2 instanceof ypc) && (c0 = ((ypc) S2).c0()) != null) {
                    S2 = c0;
                }
                if (S2 != null) {
                    Y = c41.b0(S2);
                } else {
                    Y = c41.Y();
                }
                u31 Q = Y.Q(2131624052, 36, ag6.M0(2131750167, null));
                Q.u = true;
                Q.j();
                return;
            case 3:
                wx0.APP_ERROR.a();
                return;
            case 4:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new t6b());
                    return;
                }
                return;
            case 5:
                rt7.f(nic.t0).m(219, new Object[0]);
                return;
            case 6:
                kh7.e1().edit().putInt("storydualhint", kh7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 7:
                pnb.y = null;
                return;
            case 8:
                SharedPreferences.Editor edit = kh7.e1().edit();
                tub.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 9:
                SharedPreferences.Editor edit2 = kh7.e1().edit();
                tub.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 10:
                lvb.N = false;
                lvb.E(false);
                return;
            case 11:
                gac.W = null;
                HashMap hashMap = gac.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    gac.B((e97) obj);
                }
                hashMap.clear();
                return;
            case 12:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 13:
                vsc.b();
                return;
            case 14:
                wsc.c();
                return;
            case 15:
                VoIPPreNotificationService.d();
                return;
            case 16:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 17:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 18:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 19:
                VoIPService.lambda$onDestroy$94();
                return;
            case 20:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 21:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 22:
                PhotoViewer.r0().B(false, false);
                return;
            case 23:
                return;
            case 24:
                break;
            case 25:
                t8d.i();
                return;
            default:
                if (z.a()) {
                    t8d.f.clear();
                    for (q8d q8dVar : t8d.a.values()) {
                        z8d z8dVar = q8dVar.v;
                        if (z8dVar != null && z8dVar.e != null) {
                            z8dVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (sqd.a) {
                    while (sqd.b == 0) {
                        sqd.a.wait();
                    }
                }
                long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
                if (nativeHeapAllocatedSize > 419430400) {
                    Log.e("WidgetEngine", "native heap " + (nativeHeapAllocatedSize >> 20) + " MB, over 400 MB: the engine stops");
                    WidgetEngineService.a();
                }
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public wua(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
