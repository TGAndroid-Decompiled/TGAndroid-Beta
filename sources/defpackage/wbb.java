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
public final class wbb implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                e T = LaunchActivity.T();
                if (T != null) {
                    pxe pxeVar = new pxe();
                    k0f k0fVar = pxeVar.r0;
                    if (k0fVar != null) {
                        k0fVar.b(false);
                    }
                    if (!pxeVar.o0) {
                        pxeVar.Q0 = true;
                    } else {
                        pxeVar.Q0 = false;
                        pxeVar.n0 = 1;
                        zt1 zt1Var = pxeVar.A0;
                        if (zt1Var != null) {
                            zt1Var.setPosition(1);
                        }
                    }
                    T.presentFragment(pxeVar);
                    return;
                }
                return;
            case 1:
                oz0.APP_ERROR.a();
                return;
            case 2:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new wib());
                    return;
                }
                return;
            case 3:
                e38.f(mfe.w0).m(222, new Object[0]);
                return;
            case 4:
                kq7.g1().edit().putInt("storydualhint", kq7.g1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 5:
                j0c.x = null;
                return;
            case 6:
                SharedPreferences.Editor edit = kq7.g1().edit();
                xqd.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 7:
                SharedPreferences.Editor edit2 = kq7.g1().edit();
                xqd.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 8:
                ord.N = false;
                ord.B(false);
                return;
            case 9:
                v6e.X = null;
                HashMap hashMap = v6e.W;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    v6e.B((vh7) obj);
                }
                hashMap.clear();
                return;
            case 10:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 11:
                sre.b();
                return;
            case 12:
                tre.d();
                return;
            case 13:
                VoIPPreNotificationService.d();
                return;
            case 14:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 15:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 16:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 17:
                VoIPService.lambda$onDestroy$94();
                return;
            case 18:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 19:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 20:
                PhotoViewer.s0().B(false, false);
                return;
            case 21:
                return;
            case 22:
                break;
            case 23:
                v7f.i();
                return;
            default:
                if (z.a()) {
                    v7f.f.clear();
                    for (r7f r7fVar : v7f.a.values()) {
                        b8f b8fVar = r7fVar.v;
                        if (b8fVar != null && b8fVar.e != null) {
                            b8fVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (tpf.a) {
                    while (tpf.b == 0) {
                        tpf.a.wait();
                    }
                }
                long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
                if (nativeHeapAllocatedSize > 419430400) {
                    Log.e("WidgetEngine", "native heap " + (nativeHeapAllocatedSize >> 20) + " MB, over 400 MB: the engine stops");
                    WidgetEngineService.exitNow(1);
                }
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public wbb(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
