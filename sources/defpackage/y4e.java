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
public final class y4e implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public y4e(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Throwable d;
        Exception exc;
        FileOutputStream y0;
        int i;
        Set set;
        tp5 tp5Var;
        tp5 tp5Var2;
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
                c88 c88Var = (c88) this.c;
                d6e d6eVar = (d6e) this.b;
                if ((d6eVar instanceof g3e) && (d = ((g3e) d6eVar).d()) != null) {
                    c88Var.c(d);
                    return;
                }
                try {
                    if (d6eVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = d6eVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                r1e r1eVar = (r1e) c88Var.e;
                                if (intValue > 0) {
                                    byte b = c88Var.b;
                                    pj0 a = w2e.a(num.intValue(), "Billing override value was set by a license tester.");
                                    r1eVar.E(93, b, a);
                                    ((dw2) c88Var.c).accept(a);
                                    return;
                                }
                                ((Runnable) c88Var.d).run();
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
                        throw new IllegalStateException(qjf.a("Future was expected to be done: %s", d6eVar));
                    }
                } catch (ExecutionException e) {
                    c88Var.c(e.getCause());
                    return;
                } catch (Throwable th2) {
                    c88Var.c(th2);
                    return;
                }
                break;
            case 1:
                ((r9) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = s9.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        s9.e.invoke(obj3, obj2, Boolean.FALSE);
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
                ((ir) ((oq9) this.b).b).k((Typeface) this.c);
                return;
            case 4:
                bd2 bd2Var = (bd2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    bd2Var.B((oe3) obj4);
                }
                arrayList.clear();
                bd2Var.v.remove(arrayList);
                return;
            case 5:
                ((gc1) this.b).C((il5) this.c);
                return;
            case 6:
                rb6 rb6Var = (rb6) this.c;
                d03 d03Var = rb6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        pse.a(t54.a, th4);
                    }
                    Runnable g = rb6Var.g();
                    if (g != null) {
                        this.b = g;
                        i2++;
                        if (i2 >= 16 && d03Var.e(rb6Var)) {
                            d03Var.d(rb6Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                ly lyVar = (ly) this.c;
                Object obj5 = this.b;
                boolean z10 = lyVar.c.get();
                zmd zmdVar = lyVar.e;
                if (z10) {
                    if (zmdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        zmdVar.h = null;
                        zmdVar.a();
                    }
                } else if (zmdVar.g != lyVar) {
                    if (zmdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        zmdVar.h = null;
                        zmdVar.a();
                    }
                } else if (!zmdVar.c) {
                    SystemClock.uptimeMillis();
                    zmdVar.g = null;
                    zh6 zh6Var = zmdVar.a;
                    if (zh6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            zh6Var.i(obj5);
                        } else {
                            zh6Var.g(obj5);
                        }
                    }
                }
                lyVar.b = 3;
                return;
            case 8:
                ((gc1) this.c).C((l84) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                b57 b57Var = new b57(file);
                File file2 = (File) b57Var.c;
                try {
                    y0 = b57Var.y0();
                } catch (Exception e3) {
                    exc = e3;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(y0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj6 = arrayList2.get(i3);
                        i3++;
                        qdf.e(newSerializer, (rva) obj6);
                        i2 = i2;
                    }
                    int i4 = i2;
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    y0.flush();
                    try {
                        y0.getFD().sync();
                        i = 1;
                    } catch (IOException unused2) {
                        i = i4;
                    }
                    if (i == 0) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        y0.close();
                    } catch (IOException e4) {
                        Log.e("AtomicFile", "Failed to close file output stream", e4);
                    }
                    b57.l0(file2, file);
                    return;
                } catch (Exception e5) {
                    exc = e5;
                    fileOutputStream = y0;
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
                    d0a.h("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                pt ptVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    ptVar.putAll(qdf.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(ptVar.values()));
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
                        xhc.h(o40.j("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                vi6.i("path is empty");
                return;
            case 12:
                kv2 kv2Var = (kv2) this.b;
                ald aldVar = (ald) this.c;
                t65 t65Var = aldVar.f;
                k65 k65Var = aldVar.a;
                ykd ykdVar = (ykd) t65Var.s.get(aldVar.b);
                if (ykdVar != null) {
                    if (kv2Var.d()) {
                        aldVar.e = true;
                        if (!k65Var.w()) {
                            try {
                                if (k65Var.w()) {
                                    set = k65Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                k65Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                k65Var.d("Failed to get service from broker.");
                                ykdVar.l(new kv2(10, null, null), null);
                                return;
                            }
                        } else if (aldVar.e && (tp5Var = aldVar.c) != null) {
                            k65Var.j(tp5Var, aldVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    ykdVar.l(kv2Var, null);
                    return;
                }
                return;
            case 13:
                mld mldVar = (mld) this.c;
                gmd gmdVar = (gmd) this.b;
                kv2 kv2Var2 = gmdVar.b;
                if (kv2Var2.d()) {
                    pmd pmdVar = gmdVar.c;
                    saf.h(pmdVar);
                    kv2 kv2Var3 = pmdVar.c;
                    if (!kv2Var3.d()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(kv2Var3)), new Exception());
                        mldVar.k.b(kv2Var3);
                        mldVar.j.c();
                        return;
                    }
                    ald aldVar2 = mldVar.k;
                    IBinder iBinder = pmdVar.b;
                    if (iBinder == null) {
                        tp5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof tp5) {
                            tp5Var2 = (tp5) queryLocalInterface;
                        } else {
                            tp5Var2 = new iid(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = mldVar.f;
                    aldVar2.getClass();
                    if (tp5Var2 != 0 && set2 != null) {
                        aldVar2.c = tp5Var2;
                        aldVar2.d = set2;
                        if (aldVar2.e) {
                            aldVar2.a.j(tp5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        aldVar2.b(new kv2(4, null, null));
                    }
                } else {
                    mldVar.k.b(kv2Var2);
                }
                mldVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    d0e.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                pj0 pj0Var = w2e.i;
                ((ej0) this.b).x(24, 7, pj0Var);
                xxd xxdVar = jyd.b;
                ((lj0) ((mh0) this.c).b).b(pj0Var, t0e.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        n6e n6eVar = (n6e) referenceQueue.remove();
                        if (n6eVar.a.remove(n6eVar)) {
                            n6eVar.clear();
                            n6eVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                fyd fydVar = ((yxd) this.b).c;
                rod rodVar = (rod) this.c;
                ql6 ql6Var = fyd.H;
                vs vsVar = rodVar.d;
                htd htdVar = rodVar.f;
                vs vsVar2 = fydVar.u;
                w0g w0gVar = fydVar.E;
                if (!af1.d(vsVar, vsVar2)) {
                    fydVar.u = vsVar;
                    w0gVar.c();
                }
                double d2 = rodVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - fydVar.w) > 1.0E-7d) {
                    fydVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = rodVar.b;
                if (z11 != fydVar.x) {
                    fydVar.x = z11;
                    z = true;
                }
                ql6 ql6Var2 = fyd.H;
                ql6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(fydVar.n));
                if (w0gVar != null && (z || fydVar.n)) {
                    w0gVar.f();
                }
                Double.isNaN(rodVar.h);
                int i6 = rodVar.c;
                if (i6 != fydVar.y) {
                    fydVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                ql6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(fydVar.n));
                if (w0gVar != null && (z2 || fydVar.n)) {
                    w0gVar.a();
                }
                int i7 = rodVar.e;
                if (i7 != fydVar.z) {
                    fydVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                ql6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(fydVar.n));
                if (w0gVar != null && (z3 || fydVar.n)) {
                    w0gVar.e();
                }
                if (!af1.d(fydVar.A, htdVar)) {
                    fydVar.A = htdVar;
                }
                fydVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (fo7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new fo7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                it2 it2Var = (it2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) it2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                saf.k(z8);
                if (decrementAndGet == 0) {
                    it2Var.e();
                    ((AtomicBoolean) it2Var.c).set(false);
                }
                hvf.a.clear();
                dxf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                wge wgeVar = (wge) this.c;
                ((loe) this.b).getClass();
                try {
                    wgeVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(wgeVar.c);
                    int i8 = h0e.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    wgeVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                a0g a0gVar = (a0g) this.b;
                rod rodVar2 = (rod) this.c;
                ql6 ql6Var3 = a0g.X;
                vs vsVar3 = rodVar2.d;
                htd htdVar2 = rodVar2.f;
                vs vsVar4 = a0gVar.F;
                w0g w0gVar2 = a0gVar.H;
                if (!af1.d(vsVar3, vsVar4)) {
                    a0gVar.F = vsVar3;
                    w0gVar2.c();
                }
                double d3 = rodVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - a0gVar.P) > 1.0E-7d) {
                    a0gVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = rodVar2.b;
                if (z12 != a0gVar.M) {
                    a0gVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(rodVar2.h);
                ql6 ql6Var4 = a0g.X;
                ql6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(a0gVar.O));
                if (w0gVar2 != null && (z4 || a0gVar.O)) {
                    w0gVar2.f();
                }
                int i9 = rodVar2.c;
                if (i9 != a0gVar.R) {
                    a0gVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                ql6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(a0gVar.O));
                if (w0gVar2 != null && (z5 || a0gVar.O)) {
                    w0gVar2.a();
                }
                int i10 = rodVar2.e;
                if (i10 != a0gVar.S) {
                    a0gVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                ql6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(a0gVar.O));
                if (w0gVar2 != null && (z6 || a0gVar.O)) {
                    w0gVar2.e();
                }
                if (!af1.d(a0gVar.Q, htdVar2)) {
                    a0gVar.Q = htdVar2;
                }
                a0gVar.O = false;
                return;
            default:
                a0g a0gVar2 = (a0g) this.b;
                ql6 ql6Var5 = a0g.X;
                String str2 = ((fod) this.c).a;
                if (!af1.d(str2, a0gVar2.L)) {
                    a0gVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                a0g.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(a0gVar2.N));
                w0g w0gVar3 = a0gVar2.H;
                if (w0gVar3 != null && (z7 || a0gVar2.N)) {
                    w0gVar3.d();
                }
                a0gVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                on9 on9Var = new on9(y4e.class.getSimpleName(), (byte) 26);
                awb awbVar = new awb((byte) 12, false);
                ((awb) on9Var.d).c = awbVar;
                on9Var.d = awbVar;
                awbVar.b = (c88) this.c;
                return on9Var.toString();
            default:
                return super.toString();
        }
    }

    public y4e(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public y4e(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
