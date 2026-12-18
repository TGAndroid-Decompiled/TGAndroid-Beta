package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public final class zzb implements b2b, mfa, zda, pm2, hca, skd, wrd, fsd, qp9, lzd, wj6, OnCompleteListener, hra {
    public final byte a;
    public final Object b;

    public zzb() {
        this.a = (byte) 2;
        this.b = new SparseArray();
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final cu6 A0() {
        return null;
    }

    @Override
    public final boolean B1(int i) {
        return true;
    }

    @Override
    public final void C(aqa aqaVar, int i) {
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fif.a(fifVar, i);
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final void E() {
        yrd yrdVar = (yrd) this.b;
        Iterator it = ((kt) yrdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((oa5) it.next()).c();
        }
        yrdVar.o.J = Collections.EMPTY_SET;
    }

    @Override
    public final void F(aqa aqaVar, int i) {
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fif.a(fifVar, i);
    }

    @Override
    public final float H() {
        return y40.d(9.66f, zh0.h(((c0c) this.b).f0), 0);
    }

    @Override
    public final int I() {
        return ((c0c) this.b).g0;
    }

    @Override
    public final void L(defpackage.aqa r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zzb.L(aqa, java.lang.String):void");
    }

    @Override
    public final void N() {
        ((htc) this.b).h.c(true);
    }

    @Override
    public final void P(aqa aqaVar, String str) {
        fif.j.b("onSessionStarted with sessionId = %s", str);
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fifVar.c();
        nmf nmfVar = fifVar.g;
        nmfVar.f = str;
        fifVar.a.a((ztf) fifVar.c.b(nmfVar).a(), 222);
        fif.b(fifVar);
        fifVar.e();
    }

    @Override
    public final void R() {
        ((htc) this.b).h.c(false);
    }

    @Override
    public final void a() {
        yrd yrdVar = (yrd) this.b;
        ReentrantLock reentrantLock = yrdVar.a;
        reentrantLock.lock();
        try {
            yrdVar.m = new qrd(yrdVar, yrdVar.j, yrdVar.k, yrdVar.d, yrdVar.l, reentrantLock, yrdVar.c);
            yrdVar.m.E();
            yrdVar.b.signalAll();
        } finally {
            yrdVar.a.unlock();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                fh8 fh8Var = (fh8) obj3;
                ewd ewdVar = (ewd) obj;
                Bundle B = ewdVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                vvd vvdVar = new vvd((TaskCompletionSource) obj2, (byte) 0);
                try {
                    w2g w2gVar = (w2g) ewdVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = c7e.a;
                    obtain.writeInt(1);
                    fh8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(vvdVar);
                    w2gVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    vvdVar.R(Status.h, null);
                    return;
                }
            case 12:
            case 14:
            case 15:
            default:
                h36 h36Var = new h36((TaskCompletionSource) obj2, (byte) 1);
                jp jpVar = new jp(new st2(-1, -1, 0, true), false);
                jpVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = s6e.a;
                obtain2.writeStrongBinder(h36Var);
                s6e.b(obtain2, (GetCredentialRequest) obj3);
                s6e.b(obtain2, jpVar);
                ((ou5) ((qu5) ((gx5) obj).k())).a(obtain2, 1);
                return;
            case 13:
                zsf zsfVar = (zsf) ((rde) obj).k();
                jae jaeVar = new jae((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = zsfVar.R();
                int i3 = t6e.a;
                R.writeInt(1);
                ((op6) obj3).writeToParcel(R, 0);
                t6e.c(R, jaeVar);
                R.writeString(null);
                zsfVar.V(R, 63);
                return;
            case 16:
                dif difVar = new dif((TaskCompletionSource) obj2, (byte) 0);
                uxd uxdVar = (uxd) ((fvf) obj).k();
                Parcel R2 = uxdVar.R();
                l6e.d(R2, difVar);
                R2.writeStringArray((String[]) obj3);
                uxdVar.W(R2, 5);
                return;
            case 17:
                tcf tcfVar = new tcf((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = a7e.a;
                obtain3.writeStrongBinder(tcfVar);
                obtain3.writeInt(1);
                ((w06) obj3).writeToParcel(obtain3, 0);
                ((qoe) ((zpf) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final fi0 b(fi0 fi0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final boolean b0(float f, float f2) {
        int M = cm.M(9.0f);
        RectF rectF = ((htc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override
    public final void c(aqa aqaVar, int i) {
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fif.a(fifVar, i);
    }

    @Override
    public final cu6 c1() {
        return null;
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) m01.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final boolean d0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void e(sw2 sw2Var) {
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            ttdVar.l = sw2Var;
            ttdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void f(Object obj) {
        vj6 vj6Var;
        db5 db5Var = (db5) obj;
        ty tyVar = ((fce) this.b).b;
        synchronized (tyVar) {
            tyVar.b = false;
            vj6Var = ((xj6) tyVar.c).b;
        }
        if (vj6Var != null) {
            ((di4) tyVar.d).c(vj6Var, 2441);
        }
    }

    @Override
    public final void finish() {
        Point point = cm.q;
        if (point.x > point.y) {
            ((hic) this.b).z0.finishPreviewFragment();
        }
    }

    @Override
    public final void g(int i) {
        sw2 sw2Var;
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            if (!ttdVar.n && (sw2Var = ttdVar.m) != null && sw2Var.c()) {
                ttdVar.n = true;
                ttdVar.e.onConnectionSuspended(i);
            } else {
                ttdVar.n = false;
                ttdVar.b.g(i);
                ttdVar.m = null;
                ttdVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) m01.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final void i(aqa aqaVar) {
        jq6 jq6Var = fif.j;
        jq6Var.b("onSessionStarting", new Object[0]);
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        if (fifVar.g != null) {
            Log.w(jq6Var.a, jq6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        fifVar.d();
        eqf eqfVar = fifVar.c;
        nmf nmfVar = fifVar.g;
        xtf b = eqfVar.b(nmfVar);
        if (nmfVar.j == 1) {
            ltf m = mtf.m(b.d());
            m.c();
            mtf.r((mtf) m.b, 17);
            b.e((mtf) m.a());
        }
        fifVar.a.a((ztf) b.a(), 221);
    }

    @Override
    public final void j(String str, long j, long j2, long j3) {
        q3e q3eVar = (q3e) this.b;
        try {
            q3eVar.a(new z2e(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            jq6 jq6Var = tp9.k;
            Log.e(jq6Var.a, jq6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = q3eVar.q.i.iterator();
        while (it.hasNext()) {
            ((sp9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void k(aqa aqaVar, int i) {
        fif.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fifVar.c();
        mif.h(fifVar.g);
        fifVar.a.a(fifVar.c.a(fifVar.g, i), 225);
        fif.b(fifVar);
        fifVar.e.removeCallbacks(fifVar.d);
    }

    @Override
    public final void l(float f) {
        Point point = cm.q;
        if (point.x > point.y) {
            ((hic) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override
    public final void n(boolean z, float f) {
        f9c f9cVar = (f9c) this.b;
        f9cVar.q1 = f;
        f9cVar.x1();
    }

    @Override
    public final void o(int i) {
        nfd nfdVar = (nfd) this.b;
        if (!nfdVar.r && i == nfdVar.N) {
            nfdVar.q0(nfdVar.R.getText().toString().trim());
        }
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((CountDownLatch) obj).countDown();
                return;
            default:
                rf1.h((rf1) ((bwd) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void p(boolean z) {
        c0c c0cVar = (c0c) this.b;
        fo0 fo0Var = c0cVar.c0;
        if (fo0Var != null) {
            fo0Var.a(z, true);
        }
        xb5 xb5Var = c0cVar.s;
        if (xb5Var != null) {
            xb5Var.invalidate();
        }
    }

    @Override
    public final boolean r0() {
        return false;
    }

    @Override
    public final String[] s() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override
    public final void t(aqa aqaVar) {
        ((fif) this.b).h = (rf1) aqaVar;
    }

    @Override
    public final void u(yk3 yk3Var) {
        lic licVar = ((hic) this.b).z0;
        HashSet hashSet = lic.v1;
        licVar.Y0(yk3Var);
    }

    @Override
    public final void v(float f, float f2) {
        Runnable runnable = ((htc) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void x(java.lang.String r13, long r14, int r16, defpackage.ymd r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zzb.x(java.lang.String, long, int, ymd, long, long):void");
    }

    @Override
    public final void y(Bundle bundle) {
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = ttdVar.k;
            if (bundle2 == null) {
                ttdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            ttdVar.l = sw2.f;
            ttdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void z(aqa aqaVar, boolean z) {
        fif.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fifVar.c();
        mif.h(fifVar.g);
        xtf b = fifVar.c.b(fifVar.g);
        ltf m = mtf.m(b.d());
        m.c();
        mtf.p((mtf) m.b, z);
        b.c();
        ztf.p((ztf) b.b, (mtf) m.a());
        fifVar.a.a((ztf) b.a(), 227);
        fif.b(fifVar);
        fifVar.e();
    }

    public zzb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zzb(di4 di4Var, String[] strArr) {
        this.a = (byte) 16;
        this.b = strArr;
    }

    @Override
    public final void w() {
    }

    @Override
    public final void V1(ArrayList arrayList) {
    }

    @Override
    public final void d(Bundle bundle) {
    }

    @Override
    public final void q(int i) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void B(sw2 sw2Var, bp bpVar, boolean z) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }

    @Override
    public final void j0(View view, float f, float f2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
