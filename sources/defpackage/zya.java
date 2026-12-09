package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Trace;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;
public final class zya implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public zya(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        bkb bkbVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                m41.b0((y7b) obj).I(2131624224, kh6.M0(2131750173, null), kh6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                m41.b0((hab) obj).I(2131624224, kh6.M0(2131750173, null), kh6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e e0 = hab.e0(xi7.s1(((reb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    gkb gkbVar = gkb.H2;
                    if (gkbVar != null && gkbVar.d) {
                        ?? obj2 = new Object();
                        obj2.a = true;
                        Q.showAsSheet(e0, obj2);
                        return;
                    }
                    Q.presentFragment(e0);
                    return;
                }
                return;
            case 4:
                ml7 ml7Var = ((cfb) obj).b;
                SQLiteDatabase sQLiteDatabase = ml7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    ml7Var.p(th, true);
                    return;
                }
            case 5:
                fib fibVar = (fib) obj;
                Context context = fibVar.getContext();
                kib kibVar = fibVar.a0;
                e eVar = kibVar.f1;
                int i2 = kib.T1;
                dk.P(context, eVar, kibVar.H0, new q12(fibVar, j, (byte) 12));
                return;
            case 6:
                gkb gkbVar2 = (gkb) obj;
                bkb bkbVar2 = gkbVar2.G;
                if (bkbVar2 != null) {
                    bkbVar2.f(true);
                    gkbVar2.G = null;
                }
                xjb xjbVar = gkbVar2.y;
                if (xjbVar != null) {
                    bkbVar = xjbVar.a(j);
                } else {
                    bkbVar = null;
                }
                gkbVar2.G = bkbVar;
                if (bkbVar != null) {
                    gkbVar2.K = bkbVar.a;
                    gkbVar2.r.c();
                    tjb tjbVar = gkbVar2.i0;
                    boolean z = gkbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    tjbVar.setBackgroundColor(i);
                    gkbVar2.I.set(gkbVar2.G.c);
                    bkb bkbVar3 = gkbVar2.G;
                    gkbVar2.H = bkbVar3.b;
                    bkbVar3.e();
                    if (bna.o() > 1) {
                        be6.e(360928);
                    }
                }
                gkbVar2.y = null;
                Activity activity = gkbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new pib(gkbVar2, (byte) 6));
                    return;
                } else {
                    gkbVar2.p(true);
                    return;
                }
            case 7:
                s0c s0cVar = ((y0c) obj).a;
                if (s0cVar != null) {
                    s0cVar.B(j, false);
                    return;
                }
                return;
            case 8:
                ((VideoPlayerHolderBase) obj).lambda$seekTo$11(j);
                return;
            default:
                z zVar = (z) obj;
                Trace.beginSection("WidgetSandbox:Destroy");
                try {
                    zVar.c.d(j);
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }
}
