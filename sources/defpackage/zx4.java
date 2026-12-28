package defpackage;

import android.app.Application;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlSerializer;
public final class zx4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public zx4(m16 m16Var, i16 i16Var, int i) {
        this.a = (byte) 8;
        this.c = m16Var;
        this.b = i16Var;
    }

    @Override
    public final void run() {
        h87 h87Var;
        Exception exc;
        FileOutputStream r0;
        boolean z;
        Set set;
        jp5 jp5Var;
        jp5 jp5Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Throwable th = null;
        FileOutputStream fileOutputStream = null;
        th = null;
        boolean z9 = true;
        switch (this.a) {
            case 0:
                yx4 yx4Var = (yx4) this.c;
                se6 se6Var = (se6) this.b;
                if (se6Var instanceof t2) {
                    t2 t2Var = (t2) se6Var;
                    if (t2Var instanceof o2) {
                        Object obj = t2Var.a;
                        if (obj instanceof j2) {
                            th = ((j2) obj).a;
                        }
                    }
                    if (th != null) {
                        yx4Var.h(th);
                        return;
                    }
                }
                try {
                    yx4Var.onSuccess(bmh.a(se6Var));
                    return;
                } catch (ExecutionException e) {
                    yx4Var.h(e.getCause());
                    return;
                } catch (Throwable th2) {
                    yx4Var.h(th2);
                    return;
                }
            case 1:
                z8 z8Var = (z8) this.b;
                c9 c9Var = (c9) this.c;
                j87 j87Var = c9Var.c;
                if (j87Var != null && (h87Var = j87Var.e) != null) {
                    h87Var.n(j87Var);
                }
                View view = (View) c9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!z8Var.b()) {
                        if (z8Var.e != null) {
                            z8Var.d(0, 0, false, false);
                        }
                    }
                    c9Var.M = z8Var;
                }
                c9Var.O = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((p9) this.c);
                return;
            case 3:
                kl0 kl0Var = ((zk0) this.c).p0;
                yrg yrgVar = kl0Var.c;
                yrg yrgVar2 = yrgVar;
                if (yrgVar == null) {
                    ?? obj2 = new Object();
                    kl0Var.c = obj2;
                    yrgVar2 = obj2;
                }
                yrgVar2.c((el0) this.b);
                return;
            case 4:
                yv1 yv1Var = ((mu1) this.c).b;
                if (this == yv1Var.g6) {
                    yv1Var.Fb((CharSequence) this.b, false);
                    yv1Var.g6 = null;
                    return;
                }
                return;
            case 5:
                wfe wfeVar = (wfe) this.b;
                boolean z10 = wfeVar.d.h;
                wfeVar.setChecked(!z10);
                uh2 uh2Var = ((qh2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = uh2Var.H;
                tL_chatBannedRights.send_media = z10;
                tL_chatBannedRights.send_gifs = z10;
                tL_chatBannedRights.send_inline = z10;
                tL_chatBannedRights.send_games = z10;
                tL_chatBannedRights.send_photos = z10;
                tL_chatBannedRights.send_videos = z10;
                tL_chatBannedRights.send_stickers = z10;
                tL_chatBannedRights.send_audios = z10;
                tL_chatBannedRights.send_docs = z10;
                tL_chatBannedRights.send_voices = z10;
                tL_chatBannedRights.send_roundvideos = z10;
                tL_chatBannedRights.embed_links = z10;
                tL_chatBannedRights.send_polls = z10;
                tL_chatBannedRights.send_reactions = z10;
                nm.a4(uh2Var.c);
                oh2 I0 = uh2Var.I0();
                uh2Var.N0();
                uh2Var.L0(I0);
                return;
            case 6:
                qe3 qe3Var = (qe3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    oe3 oe3Var = (oe3) obj3;
                    qe3Var.B(oe3Var);
                    qe3Var.x.add(oe3Var);
                }
                arrayList.clear();
                qe3Var.v.remove(arrayList);
                return;
            case 7:
                ((n41) this.b).j();
                ((rz3) this.c).I = null;
                return;
            case 8:
                i16 i16Var = (i16) this.b;
                kg9 kg9Var = i16Var.e;
                m16 m16Var = (m16) this.c;
                RecyclerView recyclerView = m16Var.L;
                if (recyclerView != null && recyclerView.K && !i16Var.w && kg9Var.b() != -1) {
                    tf9 itemAnimator = m16Var.L.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = m16Var.J;
                        int size2 = arrayList2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            if (((i16) arrayList2.get(i2)).x) {
                            }
                        }
                        m16Var.y.r(kg9Var);
                        return;
                    }
                    m16Var.L.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    if (arrayList3.get(i3) != null && ((gg2) arrayList3.get(i3)).a != null) {
                        ((gg2) arrayList3.get(i3)).a.n(0);
                    }
                }
                nm.h3(new vm6(this, arrayList3, (byte) 23));
                return;
            case 10:
                ((rs4) this.b).accept(this.c);
                return;
            case 11:
                ea4 ea4Var = (ea4) this.c;
                rx5 rx5Var = (rx5) this.b;
                rx5Var.removeCallbacks(this);
                if (ox9.n0 == this) {
                    ox9.n0 = null;
                }
                ea4Var.T0(rx5Var);
                ea4Var.h1();
                return;
            case 12:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList4);
                File file = shortcutInfoCompatSaverImpl.f;
                w37 w37Var = new w37(file);
                File file2 = (File) w37Var.c;
                try {
                    r0 = w37Var.r0();
                } catch (Exception e2) {
                    exc = e2;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(r0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj4 = arrayList4.get(i4);
                        i4++;
                        oxh.e(newSerializer, (bsa) obj4);
                    }
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    r0.flush();
                    try {
                        r0.getFD().sync();
                        z = true;
                    } catch (IOException unused) {
                        z = false;
                    }
                    if (!z) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        r0.close();
                    } catch (IOException e3) {
                        Log.e("AtomicFile", "Failed to close file output stream", e3);
                    }
                    w37.e0(file2, file);
                    return;
                } catch (Exception e4) {
                    exc = e4;
                    fileOutputStream = r0;
                    Log.e("ShortcutInfoCompatSaver", "Failed to write to file " + file, exc);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.getFD().sync();
                        } catch (IOException unused2) {
                            Log.e("AtomicFile", "Failed to sync file output stream");
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            Log.e("AtomicFile", "Failed to close file output stream", e5);
                        }
                        if (!file2.delete()) {
                            Log.e("AtomicFile", "Failed to delete new file " + file2);
                        }
                    }
                    dm9.d("Failed to write to file ", file, exc);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                bu buVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    buVar.putAll(oxh.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(buVar.values()));
                    return;
                } catch (Exception e6) {
                    Log.w("ShortcutInfoCompatSaver", "ShortcutInfoCompatSaver started with an exceptions ", e6);
                    return;
                }
            case 14:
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
                        } catch (Throwable th3) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (IOException | OutOfMemoryError | RuntimeException e7) {
                        Log.wtf("ShortcutInfoCompatSaver", "Unable to write bitmap to file", e7);
                        wte.i(h50.i("Unable to write bitmap to file ", str), e7);
                        return;
                    }
                }
                ji6.l("path is empty");
                return;
            case 15:
                vu2 vu2Var = (vu2) this.b;
                g4g g4gVar = (g4g) this.c;
                z75 z75Var = g4gVar.f;
                p75 p75Var = g4gVar.a;
                e4g e4gVar = (e4g) z75Var.s.get(g4gVar.b);
                if (e4gVar != null) {
                    if (vu2Var.d()) {
                        g4gVar.e = true;
                        if (!p75Var.w()) {
                            try {
                                if (p75Var.w()) {
                                    set = p75Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                p75Var.j(null, set);
                                return;
                            } catch (SecurityException e8) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                                p75Var.d("Failed to get service from broker.");
                                e4gVar.l(new vu2(10, null, null), null);
                                return;
                            }
                        } else if (g4gVar.e && (jp5Var = g4gVar.c) != null) {
                            p75Var.j(jp5Var, g4gVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    e4gVar.l(vu2Var, null);
                    return;
                }
                return;
            case 16:
                s4g s4gVar = (s4g) this.c;
                m5g m5gVar = (m5g) this.b;
                vu2 vu2Var2 = m5gVar.b;
                if (vu2Var2.d()) {
                    x5g x5gVar = m5gVar.c;
                    dvh.h(x5gVar);
                    vu2 vu2Var3 = x5gVar.c;
                    if (!vu2Var3.d()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(vu2Var3)), new Exception());
                        s4gVar.k.b(vu2Var3);
                        s4gVar.j.c();
                        return;
                    }
                    g4g g4gVar2 = s4gVar.k;
                    IBinder iBinder = x5gVar.b;
                    if (iBinder == null) {
                        jp5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof jp5) {
                            jp5Var2 = (jp5) queryLocalInterface;
                        } else {
                            jp5Var2 = new o1g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = s4gVar.f;
                    g4gVar2.getClass();
                    if (jp5Var2 != 0 && set2 != null) {
                        g4gVar2.c = jp5Var2;
                        g4gVar2.d = set2;
                        if (g4gVar2.e) {
                            g4gVar2.a.j(jp5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        g4gVar2.b(new vu2(4, null, null));
                    }
                } else {
                    s4gVar.k.b(vu2Var2);
                }
                s4gVar.j.c();
                return;
            case 17:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    djg.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                fk0 fk0Var = wlg.i;
                ((uj0) this.b).x(24, 7, fk0Var);
                xgg xggVar = khg.b;
                ((bk0) ((ag0) this.c).b).e(fk0Var, tjg.e);
                return;
            case 19:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        npg npgVar = (npg) referenceQueue.remove();
                        if (npgVar.a.remove(npgVar)) {
                            npgVar.clear();
                            npgVar.b.getClass();
                        }
                    } catch (InterruptedException unused3) {
                    }
                }
                return;
            case 20:
                ghg ghgVar = ((ygg) this.b).c;
                x7g x7gVar = (x7g) this.c;
                el6 el6Var = ghg.H;
                ht htVar = x7gVar.d;
                kcg kcgVar = x7gVar.f;
                ht htVar2 = ghgVar.u;
                uji ujiVar = ghgVar.E;
                if (!gf1.d(htVar, htVar2)) {
                    ghgVar.u = htVar;
                    ujiVar.c();
                }
                double d = x7gVar.a;
                if (!Double.isNaN(d) && Math.abs(d - ghgVar.w) > 1.0E-7d) {
                    ghgVar.w = d;
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z11 = x7gVar.b;
                if (z11 != ghgVar.x) {
                    ghgVar.x = z11;
                    z2 = true;
                }
                el6 el6Var2 = ghg.H;
                el6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(ghgVar.n));
                if (ujiVar != null && (z2 || ghgVar.n)) {
                    ujiVar.f();
                }
                Double.isNaN(x7gVar.h);
                int i6 = x7gVar.c;
                if (i6 != ghgVar.y) {
                    ghgVar.y = i6;
                    z3 = true;
                } else {
                    z3 = false;
                }
                el6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(ghgVar.n));
                if (ujiVar != null && (z3 || ghgVar.n)) {
                    ujiVar.a();
                }
                int i7 = x7gVar.e;
                if (i7 != ghgVar.z) {
                    ghgVar.z = i7;
                    z4 = true;
                } else {
                    z4 = false;
                }
                el6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(ghgVar.n));
                if (ujiVar != null && (z4 || ghgVar.n)) {
                    ujiVar.e();
                }
                if (!gf1.d(ghgVar.A, kcgVar)) {
                    ghgVar.A = kcgVar;
                }
                ghgVar.n = false;
                return;
            case 21:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (zm7 e9) {
                    taskCompletionSource.setException(e9);
                    return;
                } catch (Exception e10) {
                    taskCompletionSource.setException(new zm7("Internal error has occurred when executing ML Kit tasks", e10));
                    return;
                }
            case 22:
                vs2 vs2Var = (vs2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) vs2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z9 = false;
                }
                dvh.k(z9);
                if (decrementAndGet == 0) {
                    vs2Var.l();
                    ((AtomicBoolean) vs2Var.c).set(false);
                }
                fei.a.clear();
                bgi.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 23:
                wzg wzgVar = (wzg) this.c;
                ((l7h) this.b).getClass();
                try {
                    wzgVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(wzgVar.c);
                    int i8 = hjg.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    wzgVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e11) {
                    Log.e("WearableLS", "Failed to send a response back", e11);
                    return;
                }
            case 24:
                yii yiiVar = (yii) this.b;
                x7g x7gVar2 = (x7g) this.c;
                el6 el6Var3 = yii.X;
                ht htVar3 = x7gVar2.d;
                kcg kcgVar2 = x7gVar2.f;
                ht htVar4 = yiiVar.F;
                uji ujiVar2 = yiiVar.H;
                if (!gf1.d(htVar3, htVar4)) {
                    yiiVar.F = htVar3;
                    ujiVar2.c();
                }
                double d2 = x7gVar2.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - yiiVar.P) > 1.0E-7d) {
                    yiiVar.P = d2;
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z12 = x7gVar2.b;
                if (z12 != yiiVar.M) {
                    yiiVar.M = z12;
                    z5 = true;
                }
                Double.isNaN(x7gVar2.h);
                el6 el6Var4 = yii.X;
                el6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(yiiVar.O));
                if (ujiVar2 != null && (z5 || yiiVar.O)) {
                    ujiVar2.f();
                }
                int i9 = x7gVar2.c;
                if (i9 != yiiVar.R) {
                    yiiVar.R = i9;
                    z6 = true;
                } else {
                    z6 = false;
                }
                el6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(yiiVar.O));
                if (ujiVar2 != null && (z6 || yiiVar.O)) {
                    ujiVar2.a();
                }
                int i10 = x7gVar2.e;
                if (i10 != yiiVar.S) {
                    yiiVar.S = i10;
                    z7 = true;
                } else {
                    z7 = false;
                }
                el6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(yiiVar.O));
                if (ujiVar2 != null && (z7 || yiiVar.O)) {
                    ujiVar2.e();
                }
                if (!gf1.d(yiiVar.Q, kcgVar2)) {
                    yiiVar.Q = kcgVar2;
                }
                yiiVar.O = false;
                return;
            default:
                yii yiiVar2 = (yii) this.b;
                el6 el6Var5 = yii.X;
                String str2 = ((l7g) this.c).a;
                if (!gf1.d(str2, yiiVar2.L)) {
                    yiiVar2.L = str2;
                    z8 = true;
                } else {
                    z8 = false;
                }
                yii.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z8), Boolean.valueOf(yiiVar2.N));
                uji ujiVar3 = yiiVar2.H;
                if (ujiVar3 != null && (z8 || yiiVar2.N)) {
                    ujiVar3.d();
                }
                yiiVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                wa7 wa7Var = new wa7(zx4.class.getSimpleName(), (byte) 3);
                dy3 dy3Var = new dy3((byte) 20, false);
                ((dy3) wa7Var.d).c = dy3Var;
                wa7Var.d = dy3Var;
                dy3Var.b = (yx4) this.c;
                return wa7Var.toString();
            default:
                return super.toString();
        }
    }

    public zx4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public zx4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public zx4(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }
}
