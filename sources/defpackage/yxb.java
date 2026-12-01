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
public final class yxb implements qhc, l8, jb9, h26, ed, xra, ulb, mf9, k0a, Continuation, ncb, oq5, NativeLifecycleLock.NativeDisposer, uv7, OnCompleteListener, nwc, p4d, le9 {
    public final byte a;
    public final Object b;

    public yxb(Object obj, byte b) {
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
    public final gl6 G0() {
        return null;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        e9c e9cVar = (e9c) this.b;
        e9cVar.V1 = str;
        e9cVar.a2.O(true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        tad tadVar = (tad) obj;
        tadVar.getClass();
        gbd gbdVar = new gbd((TaskCompletionSource) obj2);
        ho hoVar = new ho(new fr2(-1, -1, 0, true), false);
        hoVar.c = false;
        abd abdVar = (abd) ((ebd) tadVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = bad.a;
        obtain.writeStrongBinder(gbdVar);
        obtain.writeInt(1);
        ((xad) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        hoVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            abdVar.a.transact(3, obtain, obtain2, 0);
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
                ((owc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, yn2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((gn) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        flc flcVar;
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
                glc glcVar = (glc) obj;
                ImageReceiver imageReceiver2 = glcVar.R;
                if (z) {
                    if (glcVar.O != null || glcVar.e0 != null) {
                        int M = gl.M(150.0f);
                        zg8 zg8Var = glcVar.O;
                        if (zg8Var != null) {
                            ArrayList arrayList = zg8Var.w;
                            int indexOf = arrayList.indexOf(zg8Var.b((int) glcVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = zg8Var.getVideoDuration() / 1000;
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
                            zg8 zg8Var2 = glcVar.O;
                            int i5 = (int) glcVar.P;
                            int videoDuration2 = zg8Var2.getVideoDuration() / 1000;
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
                            glcVar.S = (int) ((min % 5) * q);
                            glcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            glcVar.U = i;
                            i2 = (int) o;
                            glcVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < glcVar.e0.size()) {
                                    flcVar = (flc) glcVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = flcVar.a;
                                    }
                                    if (i6 == glcVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((flc) glcVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = glcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    flcVar = null;
                                }
                            }
                            if (flcVar != null) {
                                glcVar.S = flcVar.b;
                                glcVar.T = flcVar.c;
                                i = glcVar.c0;
                                glcVar.U = i;
                                i2 = glcVar.d0;
                                glcVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        glcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = glcVar.getLayoutParams();
                        if (glcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            glcVar.setVisibility(0);
                            glcVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((gyc) obj).d0.h0();
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        ((f2c) this.b).K.c(i, view);
        return true;
    }

    @Override
    public final void d() {
        ((oyb) this.b).e();
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final gl6 e1() {
        return null;
    }

    @Override
    public final void f(long j, m28 m28Var) {
        f1e.b(j, m28Var, ((i4a) this.b).c);
    }

    @Override
    public final long get() {
        okc okcVar = ((ff8) this.b).a.G2;
        if (okcVar != null) {
            return okcVar.S();
        }
        return 0L;
    }

    @Override
    public final void i(WebView webView, px pxVar, Uri uri, boolean z, fy5 fy5Var) {
        fy5 fy5Var2;
        h4d h4dVar = (h4d) this.b;
        if (webView == h4dVar.o && z && uri != null && h4dVar.f.equals(uri.toString()) && h4dVar.j(webView)) {
            boolean z2 = pxVar.b;
            if (!z2) {
                pxVar.b(0);
                String str = (String) pxVar.c;
                if (!h4dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (h4dVar.a) {
                        if (!h4dVar.u && h4dVar.r && h4dVar.p == fy5Var) {
                            if (str.length() - 14 > 1398112) {
                                h4dVar.h();
                                return;
                            } else {
                                h4dVar.k.execute(new xzc(h4dVar, str, (byte) 12));
                                return;
                            }
                        }
                        return;
                    }
                }
                h4dVar.i(str, fy5Var);
            } else if (z2) {
                synchronized (h4dVar.a) {
                    if (!h4dVar.u && (fy5Var2 = h4dVar.p) != null && fy5Var2 == fy5Var) {
                        pxVar.b(1);
                        byte[] bArr = (byte[]) pxVar.d;
                        Objects.requireNonNull(bArr);
                        h4dVar.k.execute(new xzc(h4dVar, bArr, (byte) 13));
                    }
                }
            }
        }
    }

    @Override
    public final void j(int i) {
        shc shcVar = ((fdc) this.b).D;
        if (shcVar != null) {
            shcVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ((zxb) this.b).Z((fdc) obj, (View) obj2);
    }

    @Override
    public final Object n() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                ww9 ww9Var = (ww9) ((la0) obj).i;
                SQLiteDatabase a = ww9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + ww9Var.b.e()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                rda rdaVar = (rda) obj;
                for (db0 db0Var : (Iterable) ((ww9) rdaVar.b).c(new dw9((byte) 14))) {
                    ((vn3) rdaVar.c).F(db0Var, 1, false);
                }
                return null;
        }
    }

    @Override
    public final void o(int i) {
        ehc ehcVar = (ehc) this.b;
        if (ehcVar.h == null && !ehcVar.f.e()) {
            ehcVar.w.f.e(false, true);
        }
        ehcVar.f();
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                znd.b((Intent) obj);
                return;
            case 26:
                ((w8d) obj).b.trySetResult(null);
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
    public final e8d q0(View view, e8d e8dVar) {
        int i;
        int i2;
        View fragmentView;
        mm6 mm6Var = (mm6) ((knc) this.b);
        lt5 I0 = gl.I0(e8dVar, false);
        int i3 = I0.a;
        mm6Var.Q = i3;
        int i4 = I0.c;
        mm6Var.R = i4;
        mm6Var.P = I0.d;
        boolean a = mm6Var.H.a();
        if (a) {
            i = gl.M(44.0f);
        } else {
            i = 0;
        }
        mm6Var.H.setPadding(0, 0, 0, mm6Var.P);
        int M = gl.M(72.0f) + mm6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mm6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            mm6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = mm6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) mm6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            mm6Var.c.setLayoutParams(marginLayoutParams2);
        }
        mm6Var.I.setPadding(i3, 0, i4, mm6Var.P);
        if (a) {
            e8dVar = e8dVar.a.m(0, 0, 0, mm6Var.P);
        }
        mm6Var.k0();
        mm6Var.i0();
        SparseArray sparseArray = mm6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            inc incVar = (inc) sparseArray.valueAt(i5);
            if (incVar != null && (fragmentView = incVar.a.getFragmentView()) != null) {
                lmc.b(fragmentView, e8dVar);
            }
        }
        return e8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((pcc) obj).a.I0(true);
                return;
            default:
                ((ryc) obj).c0();
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void a2(ArrayList arrayList) {
    }

    @Override
    public final void m() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void g(int i, Drawable drawable) {
    }
}
