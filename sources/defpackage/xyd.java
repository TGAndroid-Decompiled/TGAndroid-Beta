package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.xmlpull.v1.XmlSerializer;
public final class xyd implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public xyd(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Throwable d;
        Exception exc;
        FileOutputStream x0;
        int i;
        Set set;
        fn5 fn5Var;
        fn5 fn5Var2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        FileOutputStream fileOutputStream = null;
        int i2 = 0;
        boolean z8 = true;
        switch (this.a) {
            case 0:
                h48 h48Var = (h48) this.c;
                b0e b0eVar = (b0e) this.b;
                if ((b0eVar instanceof exd) && (d = ((exd) b0eVar).d()) != null) {
                    h48Var.b(d);
                    return;
                }
                try {
                    if (b0eVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = b0eVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                pvd pvdVar = (pvd) h48Var.e;
                                if (intValue > 0) {
                                    byte b = h48Var.b;
                                    kj0 a = uwd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    pvdVar.F(93, b, a);
                                    ((pv2) h48Var.c).accept(a);
                                    return;
                                }
                                ((Runnable) h48Var.d).run();
                                return;
                            } catch (InterruptedException unused) {
                                z9 = true;
                            } catch (Throwable th) {
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th;
                            }
                        }
                    } else {
                        throw new IllegalStateException(qdf.a("Future was expected to be done: %s", b0eVar));
                    }
                } catch (ExecutionException e) {
                    h48Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    h48Var.b(th2);
                    return;
                }
                break;
            case 1:
                ((q9) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = r9.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        r9.e.invoke(obj3, obj2, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e2) {
                    if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                        throw e2;
                    }
                    return;
                } catch (Throwable th3) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th3);
                    return;
                }
            case 3:
                ((ar) ((cp8) this.b).b).k((Typeface) this.c);
                return;
            case 4:
                uc2 uc2Var = (uc2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    uc2Var.B((ce3) obj4);
                }
                arrayList.clear();
                uc2Var.v.remove(arrayList);
                return;
            case 5:
                ((bc1) this.b).C((ui5) this.c);
                return;
            case 6:
                a96 a96Var = (a96) this.c;
                rz2 rz2Var = a96Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        ume.a(c54.a, th4);
                    }
                    Runnable f = a96Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && rz2Var.d(a96Var)) {
                            rz2Var.c(a96Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                gy gyVar = (gy) this.c;
                Object obj5 = this.b;
                boolean z10 = gyVar.c.get();
                zgd zgdVar = gyVar.e;
                if (z10) {
                    if (zgdVar.h == gyVar) {
                        SystemClock.uptimeMillis();
                        zgdVar.h = null;
                        zgdVar.a();
                    }
                } else if (zgdVar.g != gyVar) {
                    if (zgdVar.h == gyVar) {
                        SystemClock.uptimeMillis();
                        zgdVar.h = null;
                        zgdVar.a();
                    }
                } else if (!zgdVar.c) {
                    SystemClock.uptimeMillis();
                    zgdVar.g = null;
                    if6 if6Var = zgdVar.a;
                    if (if6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            if6Var.i(obj5);
                        } else {
                            if6Var.g(obj5);
                        }
                    }
                }
                gyVar.b = 3;
                return;
            case 8:
                ((bc1) this.c).C((u74) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                f27 f27Var = new f27(file);
                File file2 = (File) f27Var.c;
                try {
                    x0 = f27Var.x0();
                } catch (Exception e3) {
                    exc = e3;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(x0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj6 = arrayList2.get(i3);
                        i3++;
                        p7f.e(newSerializer, (xra) obj6);
                        i2 = i2;
                    }
                    int i4 = i2;
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    x0.flush();
                    try {
                        x0.getFD().sync();
                        i = 1;
                    } catch (IOException unused2) {
                        i = i4;
                    }
                    if (i == 0) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        x0.close();
                    } catch (IOException e4) {
                        Log.e("AtomicFile", "Failed to close file output stream", e4);
                    }
                    f27.l0(file2, file);
                    return;
                } catch (Exception e5) {
                    exc = e5;
                    fileOutputStream = x0;
                    Log.e("ShortcutInfoCompatSaver", "Failed to write to file " + file, exc);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.getFD().sync();
                        } catch (IOException unused3) {
                            Log.e("AtomicFile", "Failed to sync file output stream");
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e6) {
                            Log.e("AtomicFile", "Failed to close file output stream", e6);
                        }
                        if (!file2.delete()) {
                            Log.e("AtomicFile", "Failed to delete new file " + file2);
                        }
                    }
                    kw9.f("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                ht htVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    htVar.putAll(p7f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(htVar.values()));
                    return;
                } catch (Exception e7) {
                    Log.w("ShortcutInfoCompatSaver", "ShortcutInfoCompatSaver started with an exceptions ", e7);
                    return;
                }
            case 11:
                Bitmap bitmap = (Bitmap) this.b;
                String str = (String) this.c;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(new File(str));
                        try {
                            if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2)) {
                                fileOutputStream2.close();
                                return;
                            }
                            Log.wtf("ShortcutInfoCompatSaver", "Unable to compress bitmap");
                            throw new RuntimeException("Unable to compress bitmap for saving " + str);
                        } catch (Throwable th5) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                            }
                            throw th5;
                        }
                    } catch (IOException | OutOfMemoryError | RuntimeException e8) {
                        Log.wtf("ShortcutInfoCompatSaver", "Unable to write bitmap to file", e8);
                        lec.g(f10.i("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                eg6.i("path is empty");
                return;
            case 12:
                wu2 wu2Var = (wu2) this.b;
                zed zedVar = (zed) this.c;
                m45 m45Var = zedVar.f;
                c45 c45Var = zedVar.a;
                xed xedVar = (xed) m45Var.s.get(zedVar.b);
                if (xedVar != null) {
                    if (wu2Var.c()) {
                        zedVar.e = true;
                        if (!c45Var.w()) {
                            try {
                                if (c45Var.w()) {
                                    set = c45Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                c45Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                c45Var.d("Failed to get service from broker.");
                                xedVar.l(new wu2(10, null, null), null);
                                return;
                            }
                        } else if (zedVar.e && (fn5Var = zedVar.c) != null) {
                            c45Var.j(fn5Var, zedVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    xedVar.l(wu2Var, null);
                    return;
                }
                return;
            case 13:
                lfd lfdVar = (lfd) this.c;
                fgd fgdVar = (fgd) this.b;
                wu2 wu2Var2 = fgdVar.b;
                if (wu2Var2.c()) {
                    ogd ogdVar = fgdVar.c;
                    r4f.h(ogdVar);
                    wu2 wu2Var3 = ogdVar.c;
                    if (!wu2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(wu2Var3)), new Exception());
                        lfdVar.k.b(wu2Var3);
                        lfdVar.j.c();
                        return;
                    }
                    zed zedVar2 = lfdVar.k;
                    IBinder iBinder = ogdVar.b;
                    if (iBinder == null) {
                        fn5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof fn5) {
                            fn5Var2 = (fn5) queryLocalInterface;
                        } else {
                            fn5Var2 = new hcd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = lfdVar.f;
                    zedVar2.getClass();
                    if (fn5Var2 != 0 && set2 != null) {
                        zedVar2.c = fn5Var2;
                        zedVar2.d = set2;
                        if (zedVar2.e) {
                            zedVar2.a.j(fn5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        zedVar2.b(new wu2(4, null, null));
                    }
                } else {
                    lfdVar.k.b(wu2Var2);
                }
                lfdVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    bud.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                kj0 kj0Var = uwd.i;
                ((yi0) this.b).y(24, 7, kj0Var);
                xrd xrdVar = jsd.b;
                ((fj0) ((wh0) this.c).b).g(kj0Var, rud.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        m0e m0eVar = (m0e) referenceQueue.remove();
                        if (m0eVar.a.remove(m0eVar)) {
                            m0eVar.clear();
                            m0eVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                fsd fsdVar = ((yrd) this.b).c;
                rid ridVar = (rid) this.c;
                zi6 zi6Var = fsd.H;
                os osVar = ridVar.d;
                hnd hndVar = ridVar.f;
                os osVar2 = fsdVar.u;
                xuf xufVar = fsdVar.E;
                if (!we1.d(osVar, osVar2)) {
                    fsdVar.u = osVar;
                    xufVar.c();
                }
                double d2 = ridVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - fsdVar.w) > 1.0E-7d) {
                    fsdVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = ridVar.b;
                if (z11 != fsdVar.x) {
                    fsdVar.x = z11;
                    z = true;
                }
                zi6 zi6Var2 = fsd.H;
                zi6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(fsdVar.n));
                if (xufVar != null && (z || fsdVar.n)) {
                    xufVar.f();
                }
                Double.isNaN(ridVar.h);
                int i6 = ridVar.c;
                if (i6 != fsdVar.y) {
                    fsdVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                zi6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(fsdVar.n));
                if (xufVar != null && (z2 || fsdVar.n)) {
                    xufVar.a();
                }
                int i7 = ridVar.e;
                if (i7 != fsdVar.z) {
                    fsdVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                zi6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(fsdVar.n));
                if (xufVar != null && (z3 || fsdVar.n)) {
                    xufVar.e();
                }
                if (!we1.d(fsdVar.A, hndVar)) {
                    fsdVar.A = hndVar;
                }
                fsdVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (hl7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new hl7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                us2 us2Var = (us2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) us2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                r4f.k(z8);
                if (decrementAndGet == 0) {
                    us2Var.e();
                    ((AtomicBoolean) us2Var.c).set(false);
                }
                hpf.a.clear();
                drf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                vae vaeVar = (vae) this.c;
                ((kie) this.b).getClass();
                try {
                    vaeVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(vaeVar.c);
                    int i8 = fud.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    vaeVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                auf aufVar = (auf) this.b;
                rid ridVar2 = (rid) this.c;
                zi6 zi6Var3 = auf.X;
                os osVar3 = ridVar2.d;
                hnd hndVar2 = ridVar2.f;
                os osVar4 = aufVar.F;
                xuf xufVar2 = aufVar.H;
                if (!we1.d(osVar3, osVar4)) {
                    aufVar.F = osVar3;
                    xufVar2.c();
                }
                double d3 = ridVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - aufVar.P) > 1.0E-7d) {
                    aufVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = ridVar2.b;
                if (z12 != aufVar.M) {
                    aufVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(ridVar2.h);
                zi6 zi6Var4 = auf.X;
                zi6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(aufVar.O));
                if (xufVar2 != null && (z4 || aufVar.O)) {
                    xufVar2.f();
                }
                int i9 = ridVar2.c;
                if (i9 != aufVar.R) {
                    aufVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                zi6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(aufVar.O));
                if (xufVar2 != null && (z5 || aufVar.O)) {
                    xufVar2.a();
                }
                int i10 = ridVar2.e;
                if (i10 != aufVar.S) {
                    aufVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                zi6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(aufVar.O));
                if (xufVar2 != null && (z6 || aufVar.O)) {
                    xufVar2.e();
                }
                if (!we1.d(aufVar.Q, hndVar2)) {
                    aufVar.Q = hndVar2;
                }
                aufVar.O = false;
                return;
            default:
                auf aufVar2 = (auf) this.b;
                zi6 zi6Var5 = auf.X;
                String str2 = ((fid) this.c).a;
                if (!we1.d(str2, aufVar2.L)) {
                    aufVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                auf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(aufVar2.N));
                xuf xufVar3 = aufVar2.H;
                if (xufVar3 != null && (z7 || aufVar2.N)) {
                    xufVar3.d();
                }
                aufVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                ou9 ou9Var = new ou9(xyd.class.getSimpleName(), (byte) 23);
                cxa cxaVar = new cxa((byte) 15, false);
                ((cxa) ou9Var.d).c = cxaVar;
                ou9Var.d = cxaVar;
                cxaVar.b = (h48) this.c;
                return ou9Var.toString();
            default:
                return super.toString();
        }
    }

    public xyd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public xyd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
