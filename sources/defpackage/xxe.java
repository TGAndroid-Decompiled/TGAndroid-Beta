package defpackage;

import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.webkit.WebView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.messenger.ImageReceiver;
import org.telegram.utils.twidget.WidgetEngineService;
public final class xxe implements bye, tz5, ve, g6f, OnCompleteListener, v0c, cr9 {
    public final byte a;
    public final Object b;

    public xxe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cye) obj).M.setShadowLayer(f * 2.0f, f2, -0.0f, gr2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((hp) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        kcf kcfVar = (kcf) obj;
        kcfVar.getClass();
        xcf xcfVar = new xcf((TaskCompletionSource) obj2);
        hq hqVar = new hq(new nu2(-1, -1, 0, true), false);
        hqVar.c = false;
        rcf rcfVar = (rcf) ((vcf) kcfVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = sbf.a;
        obtain.writeStrongBinder(xcfVar);
        obtain.writeInt(1);
        ((ocf) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        hqVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            rcfVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    public final InputStream b(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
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
    public final void c(WebView webView, rz rzVar, Uri uri, boolean z, x76 x76Var) {
        x76 x76Var2;
        x5f x5fVar = (x5f) this.b;
        if (webView == x5fVar.o && z && uri != null && x5fVar.f.equals(uri.toString()) && x5fVar.j(webView)) {
            boolean z2 = rzVar.b;
            if (!z2) {
                rzVar.a(0);
                String str = (String) rzVar.c;
                if (!x5fVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (x5fVar.a) {
                        if (!x5fVar.u && x5fVar.r && x5fVar.p == x76Var) {
                            if (str.length() - 14 > 1398112) {
                                x5fVar.h();
                                return;
                            } else {
                                x5fVar.k.execute(new f4f(x5fVar, str, (byte) 7));
                                return;
                            }
                        }
                        return;
                    }
                }
                x5fVar.i(str, x76Var);
            } else if (z2) {
                synchronized (x5fVar.a) {
                    if (!x5fVar.u && (x76Var2 = x5fVar.p) != null && x76Var2 == x76Var) {
                        rzVar.a(1);
                        byte[] bArr = (byte[]) rzVar.d;
                        Objects.requireNonNull(bArr);
                        x5fVar.k.execute(new f4f(x5fVar, bArr, (byte) 8));
                    }
                }
            }
        }
    }

    @Override
    public final Object f() {
        ira iraVar = (ira) this.b;
        for (ld0 ld0Var : (Iterable) ((w9a) iraVar.c).d(new jv9((byte) 23))) {
            ((t63) iraVar.d).A(ld0Var, 1, false);
        }
        return null;
    }

    @Override
    public final void o(df dfVar, int i) {
        ((f0f) this.b).l0();
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ((maf) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((tze) this.b).d0.h0();
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }
}
