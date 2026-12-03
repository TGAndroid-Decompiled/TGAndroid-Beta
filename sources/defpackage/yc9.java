package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.ThemeActivity;
public class yc9 implements pj, jr5, e29, tlc, d29, sna, zl0, pja, e28, lq6, e4a, v2a, vc8, cf9, gdd, OnFailureListener, yb6, r9 {
    public final byte a;
    public final Object b;

    public yc9(tnc tncVar, snc sncVar, c43 c43Var) {
        this.a = (byte) 17;
        tncVar.getClass();
        sncVar.getClass();
        c43Var.getClass();
        this.b = new ys9(tncVar, sncVar, c43Var);
    }

    @Override
    public final void B() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((sn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final float B0() {
        float f;
        float f2;
        kra kraVar = (kra) this.b;
        zl0 e = e();
        zl0 l = l();
        if (e != null) {
            f = e.B0();
        } else {
            f = -1.0f;
        }
        if (l != null) {
            f2 = l.B0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return pl.T1(f2, f, kraVar.a);
        }
        if (kraVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final boolean D() {
        u31 k = ((q0b) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override
    public final void I() {
        ((uoa) this.b).J.a(-1);
    }

    @Override
    public final a8 J(String str) {
        ira iraVar = ((uoa) this.b).J;
        return iraVar.d(0, 0, null, str, true, true, iraVar.n0);
    }

    @Override
    public final void M(float f) {
        ((f9b) this.b).setOutlineWidth(f);
    }

    @Override
    public final int Q1() {
        int i;
        n67 n67Var;
        kra kraVar = (kra) this.b;
        zl0 e = e();
        if (e != null) {
            i = e.Q1();
        } else {
            i = 0;
        }
        if (kraVar.a < 1.0f && (n67Var = kraVar.d) != null) {
            return mo2.f(kraVar.a, n67Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final void R(Object obj) {
        Location location;
        ln5 ln5Var = ((c45) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        ln5Var.onLocationChanged(location);
    }

    @Override
    public final int V() {
        int i;
        kra kraVar = (kra) this.b;
        zl0 e = e();
        if (e != null && kraVar.d.g()) {
            i = e.V();
        } else {
            i = 0;
        }
        zl0 l = l();
        if (l != null) {
            return mo2.f(kraVar.a, l.V(), i);
        }
        return i;
    }

    @Override
    public final a8 X(int i, Runnable runnable, String str, boolean z, boolean z2) {
        uoa uoaVar = (uoa) this.b;
        a8 e = uoaVar.J.e(0, i, str);
        if (z) {
            int i2 = wtb.p7;
            e.d(uoaVar.e0(i2), uoaVar.e0(i2));
        }
        e.setOnClickListener(new fy2(this, z2, runnable));
        return e;
    }

    @Override
    public final void a(int i, g63 g63Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, g63Var.i, j, i2);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 21:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                ged gedVar = (ged) ((wcd) obj).k();
                Parcel c = gedVar.c();
                mdd.b(c, (vcd) obj3);
                try {
                    gedVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 23:
                dae daeVar = new dae((TaskCompletionSource) obj2, (byte) 0);
                xnf xnfVar = (xnf) ((xif) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(xnfVar.b);
                int i = wrd.a;
                obtain.writeStrongBinder(daeVar);
                obtain.writeInt(1);
                ((g39) obj3).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    xnfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 27:
                ov5 ov5Var = new ov5((TaskCompletionSource) obj2, (byte) 0);
                vo voVar = new vo(new tr2(-1, -1, 0, true), false);
                voVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = zrd.a;
                obtain3.writeStrongBinder(ov5Var);
                zrd.b(obtain3, (y23) obj3);
                zrd.b(obtain3, voVar);
                ((gn5) ((in5) ((xp5) obj).k())).a(obtain3, 6);
                return;
            default:
                j3f j3fVar = new j3f((TaskCompletionSource) obj2, (byte) 2);
                xid xidVar = (xid) ((mgf) obj).k();
                Parcel R = xidVar.R();
                srd.d(R, j3fVar);
                R.writeStringArray((String[]) obj3);
                xidVar.W(R, 7);
                return;
        }
    }

    @Override
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void d(ArrayList arrayList) {
        sn2 sn2Var = (sn2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                cda cdaVar = (cda) arrayList.get(0);
                if (cdaVar.c != null) {
                    File A = qe4.A(4);
                    sn2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point d1 = pl.d1();
                    Bitmap H = dr5.H(cdaVar.c, null, (float) d1.x, (float) d1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) sn2Var.f));
                    ((g2d) sn2Var.e).b((File) sn2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    public final zl0 e() {
        n67 n67Var = ((kra) this.b).d;
        if (n67Var != null) {
            return n67Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void f(su2 su2Var) {
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            sedVar.m = su2Var;
            sedVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void finish() {
        Point point = pl.q;
        if (point.x > point.y) {
            ((n5c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        dh8 dh8Var = secretMediaViewer.E;
        if (dh8Var != null) {
            long U = dh8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override
    public final void g1(Bundle bundle) {
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            sedVar.m = su2.f;
            sedVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final Object mo11get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                return new rz9(rz9.d, (Context) ((oz3) obj).b, "com.google.android.datatransport.events");
            default:
                return new mga((npa) ((d29) obj).mo11get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        nub nubVar = (nub) this.b;
        byte b = nubVar.d;
        return String.valueOf(Math.round((nubVar.b.getProgress() * (nubVar.e - b)) + b));
    }

    @Override
    public final void h(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = q9Var.a;
        if (intent == null) {
            extras = null;
        } else {
            extras = intent.getExtras();
        }
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            gsd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = gsd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            gsd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            gsd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final void i(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        dh8 dh8Var = secretMediaViewer.E;
        if (dh8Var != null) {
            dh8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
        }
    }

    @Override
    public final int i0() {
        nub nubVar = (nub) this.b;
        return nubVar.e - nubVar.d;
    }

    @Override
    public final void j(float f) {
        Point point = pl.q;
        if (point.x > point.y) {
            ((n5c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override
    public final void k(nh3 nh3Var) {
        r5c r5cVar = ((n5c) this.b).w0;
        HashSet hashSet = r5c.s1;
        r5cVar.Q0(nh3Var);
    }

    public final zl0 l() {
        n67 n67Var;
        kra kraVar = (kra) this.b;
        if (kraVar.a < 1.0f && (n67Var = kraVar.d) != null) {
            return n67Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    public final pnc m(Class cls) {
        String str;
        String a;
        ak2 a2 = ce9.a(cls);
        ys9 ys9Var = (ys9) this.b;
        Map map = ak2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = s2e.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = s2e.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return ys9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        pf6.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final int m0() {
        int i;
        zl0 e = e();
        zl0 l = l();
        if (e != null) {
            i = e.m0();
        } else {
            i = 0;
        }
        if (l != null) {
            return mo2.f(((kra) this.b).a, l.m0(), i);
        }
        return i;
    }

    @Override
    public final float m1() {
        float f;
        zl0 e = e();
        zl0 l = l();
        if (e != null) {
            f = e.m1();
        } else {
            f = 0.0f;
        }
        if (l != null) {
            return pl.T1(l.m1(), f, ((kra) this.b).a);
        }
        return f;
    }

    @Override
    public final void n(boolean z, float f) {
        nub nubVar = (nub) this.b;
        ThemeActivity themeActivity = nubVar.r;
        byte b = nubVar.d;
        themeActivity.D0(Math.round(((nubVar.e - b) * f) + b));
    }

    public void o() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ipd ipdVar = (ipd) this.b;
        ipdVar.getClass();
        ki6 ki6Var = ipd.i;
        Log.w(ki6Var.a, ki6Var.d("Fail to store SessionState", new Object[0]), exc);
        ipdVar.b(100);
    }

    public final boolean p() {
        hdd hddVar = ((ucd) this.b).d;
        if (hddVar != null && hddVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final int p1() {
        int i;
        zl0 e = e();
        zl0 l = l();
        if (e != null) {
            i = e.p1();
        } else {
            i = 0;
        }
        if (l != null) {
            return mo2.f(((kra) this.b).a, l.p1(), i);
        }
        return i;
    }

    public void q() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (!view2.isInEditMode() && !view2.onCheckIsTextEditor()) {
                view = view2.getRootView().findFocus();
            } else {
                view2.requestFocus();
                view = view2;
            }
            if (view == null) {
                view = view2.getRootView().findViewById(16908290);
            }
            if (view != null && view.hasWindowFocus()) {
                view.post(new dd(view, (byte) 7));
            }
        }
    }

    public final void r(int i, Object obj, e8f e8fVar) {
        sue sueVar = (sue) this.b;
        xoe xoeVar = (xoe) obj;
        sueVar.c(i, 2);
        int c = xoeVar.c();
        if (c == -1) {
            c = e8fVar.zzb(xoeVar);
            xoeVar.b(c);
        }
        sueVar.g(c);
        e8fVar.d(xoeVar, sueVar.a);
    }

    public final void s(int i, zte zteVar) {
        sue sueVar = (sue) this.b;
        sueVar.c(i, 2);
        sueVar.g(zteVar.i());
        sueVar.k(zteVar.b, zteVar.m(), zteVar.i());
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    public final void t(int i, Object obj, e8f e8fVar) {
        sue sueVar = (sue) this.b;
        sueVar.c(i, 3);
        e8fVar.d((xoe) obj, sueVar.a);
        sueVar.c(i, 4);
    }

    @Override
    public final int v0() {
        int i;
        kra kraVar = (kra) this.b;
        zl0 e = e();
        if (e != null && kraVar.d.g()) {
            i = e.v0();
        } else {
            i = 0;
        }
        zl0 l = l();
        if (l != null) {
            return mo2.f(kraVar.a, l.v0(), i);
        }
        return i;
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
        ((zp9) this.b).u0(true);
    }

    @Override
    public final float x0() {
        float f;
        float f2;
        kra kraVar = (kra) this.b;
        zl0 e = e();
        zl0 l = l();
        if (e != null) {
            f = e.x0();
        } else {
            f = -1.0f;
        }
        if (l != null) {
            f2 = l.x0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return pl.T1(f2, f, kraVar.a);
        }
        if (kraVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final int x1() {
        int i;
        zl0 e = e();
        zl0 l = l();
        if (e != null) {
            i = e.x1();
        } else {
            i = 0;
        }
        if (l != null) {
            return mo2.f(((kra) this.b).a, l.x1(), i);
        }
        return i;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((hm9) this.b).w0(i, i2, z);
    }

    @Override
    public final void z0(int i) {
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            if (sedVar.n) {
                sedVar.n = false;
                sedVar.b.z0(i);
                sedVar.m = null;
                sedVar.l = null;
            } else {
                sedVar.n = true;
                sedVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void c() {
    }

    @Override
    public final void flush() {
    }

    @Override
    public final void shutdown() {
    }

    @Override
    public final void start() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void x() {
    }

    public yc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yc9(sue sueVar) {
        this.a = (byte) 29;
        Charset charset = nze.a;
        this.b = sueVar;
        sueVar.a = this;
    }

    public yc9(tnc tncVar, snc sncVar) {
        this(tncVar, sncVar, a43.b);
        this.a = (byte) 17;
        tncVar.getClass();
    }

    public yc9(s35 s35Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yc9(ds4 ds4Var) {
        this(ds4Var.f(), ds4Var.c(), ds4Var.d());
        this.a = (byte) 17;
        ds4Var.getClass();
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }

    @Override
    public final float get() {
        return ((f9b) this.b).G;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
