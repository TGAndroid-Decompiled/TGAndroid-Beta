package defpackage;

import android.content.Intent;
import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.messenger.ImageReceiver;
import org.telegram.utils.twidget.WidgetEngineService;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;
public final class vxb implements nhc, l8, gb9, g26, ed, ura, rlb, jf9, h0a, Continuation, kcb, nq5, NativeLifecycleLock.NativeDisposer, rv7, OnCompleteListener, kwc, m4d, ie9 {
    public final byte a;
    public final Object b;

    public vxb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final fl6 G0() {
        return null;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        b9c b9cVar = (b9c) this.b;
        b9cVar.V1 = str;
        b9cVar.a2.O(true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        qad qadVar = (qad) obj;
        qadVar.getClass();
        dbd dbdVar = new dbd((TaskCompletionSource) obj2);
        ho hoVar = new ho(new fr2(-1, -1, 0, true), false);
        hoVar.c = false;
        xad xadVar = (xad) ((bbd) qadVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = y9d.a;
        obtain.writeStrongBinder(dbdVar);
        obtain.writeInt(1);
        ((uad) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        hoVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            xadVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final void b(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((lwc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, yn2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((gn) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        clc clcVar;
        int i;
        int i2;
        double d;
        double d2;
        int i3;
        int i4;
        int ceil;
        double ceil2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                dlc dlcVar = (dlc) obj;
                ImageReceiver imageReceiver2 = dlcVar.R;
                if (z) {
                    if (dlcVar.O != null || dlcVar.e0 != null) {
                        int M = gl.M(150.0f);
                        wg8 wg8Var = dlcVar.O;
                        if (wg8Var != null) {
                            ArrayList arrayList = wg8Var.w;
                            int indexOf = arrayList.indexOf(wg8Var.b((int) dlcVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = wg8Var.getVideoDuration() / 1000;
                                    z4 = true;
                                    if (videoDuration <= 100) {
                                        ceil2 = Math.ceil(videoDuration);
                                    } else if (videoDuration <= 250) {
                                        ceil2 = Math.ceil(videoDuration / 2.0f);
                                    } else if (videoDuration <= 500) {
                                        ceil2 = Math.ceil(videoDuration / 4.0f);
                                    } else if (videoDuration <= 1000) {
                                        ceil2 = Math.ceil(videoDuration / 5.0f);
                                    } else {
                                        ceil2 = Math.ceil(videoDuration / 10.0f);
                                    }
                                    i4 = Math.min(25, (((int) ceil2) - ((arrayList.size() - 1) * 25)) + 1);
                                } else {
                                    z4 = true;
                                    i4 = 25;
                                }
                            } else {
                                z4 = true;
                                i4 = 0;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            wg8 wg8Var2 = dlcVar.O;
                            int i5 = (int) dlcVar.P;
                            int videoDuration2 = wg8Var2.getVideoDuration() / 1000;
                            if (videoDuration2 <= 100) {
                                ceil = ((int) Math.ceil(i5)) % 25;
                            } else if (videoDuration2 <= 250) {
                                ceil = ((int) Math.ceil(i5 / 2.0f)) % 25;
                            } else if (videoDuration2 <= 500) {
                                ceil = ((int) Math.ceil(i5 / 4.0f)) % 25;
                            } else if (videoDuration2 <= 1000) {
                                ceil = ((int) Math.ceil(i5 / 5.0f)) % 25;
                            } else {
                                ceil = ((int) Math.ceil(i5 / 10.0f)) % 25;
                            }
                            int min = Math.min(ceil, i4 - 1);
                            dlcVar.S = (int) ((min % 5) * q);
                            dlcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            dlcVar.U = i;
                            i2 = (int) o;
                            dlcVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < dlcVar.e0.size()) {
                                    clcVar = (clc) dlcVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = clcVar.a;
                                    }
                                    if (i6 == dlcVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((clc) dlcVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = dlcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    clcVar = null;
                                }
                            }
                            if (clcVar != null) {
                                dlcVar.S = clcVar.b;
                                dlcVar.T = clcVar.c;
                                i = dlcVar.c0;
                                dlcVar.U = i;
                                i2 = dlcVar.d0;
                                dlcVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        dlcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = dlcVar.getLayoutParams();
                        if (dlcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            dlcVar.setVisibility(0);
                            dlcVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((dyc) obj).d0.h0();
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        ((c2c) this.b).K.c(i, view);
        return true;
    }

    @Override
    public final void d() {
        ((lyb) this.b).e();
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final void f(long j, j28 j28Var) {
        c1e.b(j, j28Var, ((f4a) this.b).c);
    }

    @Override
    public final long get() {
        lkc lkcVar = ((cf8) this.b).a.G2;
        if (lkcVar != null) {
            return lkcVar.S();
        }
        return 0L;
    }

    @Override
    public final void i(WebView webView, px pxVar, Uri uri, boolean z, ey5 ey5Var) {
        ey5 ey5Var2;
        e4d e4dVar = (e4d) this.b;
        if (webView == e4dVar.o && z && uri != null && e4dVar.f.equals(uri.toString()) && e4dVar.j(webView)) {
            boolean z2 = pxVar.b;
            if (!z2) {
                pxVar.b(0);
                String str = (String) pxVar.c;
                if (!e4dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (e4dVar.a) {
                        if (!e4dVar.u && e4dVar.r && e4dVar.p == ey5Var) {
                            if (str.length() - 14 > 1398112) {
                                e4dVar.h();
                                return;
                            } else {
                                e4dVar.k.execute(new uzc(e4dVar, str, (byte) 12));
                                return;
                            }
                        }
                        return;
                    }
                }
                e4dVar.i(str, ey5Var);
            } else if (z2) {
                synchronized (e4dVar.a) {
                    if (!e4dVar.u && (ey5Var2 = e4dVar.p) != null && ey5Var2 == ey5Var) {
                        pxVar.b(1);
                        byte[] bArr = (byte[]) pxVar.d;
                        Objects.requireNonNull(bArr);
                        e4dVar.k.execute(new uzc(e4dVar, bArr, (byte) 13));
                    }
                }
            }
        }
    }

    @Override
    public final void j(int i) {
        phc phcVar = ((cdc) this.b).D;
        if (phcVar != null) {
            phcVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ((wxb) this.b).Z((cdc) obj, (View) obj2);
    }

    @Override
    public final Object n() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                tw9 tw9Var = (tw9) ((la0) obj).i;
                SQLiteDatabase a = tw9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + tw9Var.b.e()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                oda odaVar = (oda) obj;
                for (db0 db0Var : (Iterable) ((tw9) odaVar.b).c(new aw9((byte) 14))) {
                    ((un3) odaVar.c).F(db0Var, 1, false);
                }
                return null;
        }
    }

    @Override
    public final void o(int i) {
        bhc bhcVar = (bhc) this.b;
        if (bhcVar.h == null && !bhcVar.f.e()) {
            bhcVar.w.f.e(false, true);
        }
        bhcVar.f();
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                wnd.b((Intent) obj);
                return;
            case 26:
                ((t8d) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    public final InputStream p(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                ZipFile zipFile = (ZipFile) obj;
                String str2 = WidgetEngineService.b;
                ZipEntry entry = zipFile.getEntry("assets/WidgetSandbox/".concat(str));
                if (entry != null) {
                    return zipFile.getInputStream(entry);
                }
                throw new FileNotFoundException(str);
            default:
                String str3 = WidgetEngineService.b;
                return ((AssetManager) obj).open("WidgetSandbox/".concat(str));
        }
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        int i;
        int i2;
        View fragmentView;
        lm6 lm6Var = (lm6) ((hnc) this.b);
        kt5 I0 = gl.I0(b8dVar, false);
        int i3 = I0.a;
        lm6Var.Q = i3;
        int i4 = I0.c;
        lm6Var.R = i4;
        lm6Var.P = I0.d;
        boolean a = lm6Var.H.a();
        if (a) {
            i = gl.M(44.0f);
        } else {
            i = 0;
        }
        lm6Var.H.setPadding(0, 0, 0, lm6Var.P);
        int M = gl.M(72.0f) + lm6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lm6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            lm6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = lm6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) lm6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            lm6Var.c.setLayoutParams(marginLayoutParams2);
        }
        lm6Var.I.setPadding(i3, 0, i4, lm6Var.P);
        if (a) {
            b8dVar = b8dVar.a.m(0, 0, 0, lm6Var.P);
        }
        lm6Var.k0();
        lm6Var.i0();
        SparseArray sparseArray = lm6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            fnc fncVar = (fnc) sparseArray.valueAt(i5);
            if (fncVar != null && (fragmentView = fncVar.a.getFragmentView()) != null) {
                imc.b(fragmentView, b8dVar);
            }
        }
        return b8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((mcc) obj).a.I0(true);
                return;
            default:
                ((oyc) obj).c0();
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void m() {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void a2(ArrayList arrayList) {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void g(int i, Drawable drawable) {
    }
}
