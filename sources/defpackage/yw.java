package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.Trace;
import android.util.SparseIntArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
public final class yw implements Runnable {
    public static final yw b = new yw((byte) 14);
    public final byte a;

    public yw(ina inaVar, int i) {
        this.a = (byte) 1;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                ArrayList arrayList = vq3.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = vq3.j;
                    vq3.j = null;
                    if (vq3.k == null) {
                        int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                        ?? obj = new Object();
                        obj.a = new ArrayList(10);
                        obj.b = new SparseIntArray();
                        obj.c = new ArrayList(10);
                        obj.i = new o1(obj, (byte) 28);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        vq3.k = obj;
                    }
                    Utilities.e.b(new lg(arrayList2, (byte) 4));
                    return;
                }
                vq3.j = null;
                return;
            case 7:
                try {
                    int i = b8f.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (mz3.j == null) {
                        z = false;
                    }
                    if (z) {
                        mz3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = b8f.a;
                    Trace.endSection();
                    throw th;
                }
            case 8:
                return;
            case 9:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                return;
            case 10:
                Utilities.b.nextInt();
                g65[] g65VarArr = h9b.a;
                ws7.f(zhf.w0).k(2, 0);
                pm.i3(h9b.o, 1000L);
                LaunchActivity.R().getFragmentView();
                return;
            case 11:
                ave.j = false;
                ave.l(false);
                return;
            case 12:
                ave.k = false;
                ave.l(true);
                return;
            case 13:
                duf dufVar = duf.X;
                if (dufVar != null) {
                    cuf cufVar = dufVar.b;
                    int i3 = cuf.h;
                    pm.r(cufVar.f.R);
                    return;
                }
                return;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return;
        }
    }

    public yw(x53 x53Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public yw(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public yw(Object obj, byte b2) {
        this.a = b2;
    }

    public yw(byte b2) {
        this.a = b2;
    }

    public yw(x53 x53Var, int i, Bundle bundle) {
        this.a = (byte) 2;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    private final void k() {
    }

    private final void l() {
    }

    private final void m() {
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }
}
