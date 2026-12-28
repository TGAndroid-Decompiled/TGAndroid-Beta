package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.StickersActivity;
public final class x6b implements jsa, hma, qmb, z6a, hd2, f9, rff, dg8, ywf, z3g, i4g, xh9, obg, ue6, OnCompleteListener, iia {
    public final byte a;
    public Object b;

    public x6b(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                return;
            default:
                this.b = new egi((byte) 18);
                return;
        }
    }

    @Override
    public final float A0() {
        int h;
        switch (this.a) {
            case 0:
                h = di0.h(((s7b) this.b).f0);
                break;
            default:
                h = di0.h(((ade) this.b).f0);
                break;
        }
        return h50.d(9.66f, h, 0);
    }

    @Override
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override
    public final void B(gha ghaVar) {
        ((fuh) this.b).h = (cf1) ghaVar;
    }

    @Override
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        ule uleVar = (ule) this.b;
        ghb ghbVar = uleVar.I;
        if (uleVar.a()) {
            uleVar.H = 2;
            nm.r(ghbVar);
            nm.i3(ghbVar, 5000L);
        }
    }

    @Override
    public final void C(gha ghaVar, boolean z) {
        fuh.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuhVar.c();
        dvh.h(fuhVar.g);
        z5i b = fuhVar.c.b(fuhVar.g);
        n5i m = o5i.m(b.d());
        m.c();
        o5i.p((o5i) m.b, z);
        b.c();
        b6i.p((b6i) b.b, (o5i) m.a());
        fuhVar.a.a((b6i) b.a(), 227);
        fuh.b(fuhVar);
        fuhVar.e();
    }

    @Override
    public final boolean C0(long j) {
        return false;
    }

    @Override
    public final void D(gha ghaVar, int i) {
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuh.a(fuhVar, i);
    }

    @Override
    public final boolean E1() {
        return false;
    }

    @Override
    public final int F0() {
        switch (this.a) {
            case 0:
                return ((s7b) this.b).g0;
            default:
                return ((ade) this.b).g0;
        }
    }

    @Override
    public final void G() {
        ((StickersActivity) this.b).m0();
    }

    @Override
    public final void H(od2 od2Var, int i, float f, float f2, boolean z) {
        ule uleVar = (ule) this.b;
        ghb ghbVar = uleVar.I;
        if (uleVar.a()) {
            uleVar.H = 0;
            od2Var.invalidate();
            nm.r(ghbVar);
            nm.i3(ghbVar, 5000L);
        }
    }

    @Override
    public final void I(int i) {
        vu2 vu2Var;
        w5g w5gVar = (w5g) this.b;
        ReentrantLock reentrantLock = w5gVar.o;
        reentrantLock.lock();
        try {
            if (!w5gVar.n && (vu2Var = w5gVar.m) != null && vu2Var.d()) {
                w5gVar.n = true;
                w5gVar.e.onConnectionSuspended(i);
            } else {
                w5gVar.n = false;
                w5gVar.b.I(i);
                w5gVar.m = null;
                w5gVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override
    public final om8 Q1() {
        return null;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final void S(gha ghaVar, int i) {
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuh.a(fuhVar, i);
    }

    @Override
    public final boolean S1(long j) {
        return false;
    }

    @Override
    public final String[] U() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override
    public final void V(java.lang.String r13, long r14, int r16, defpackage.czf r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x6b.V(java.lang.String, long, int, czf, long, long):void");
    }

    @Override
    public final void W(ArrayList arrayList) {
        lff lffVar = ((tff) this.b).P;
        if (lffVar == null) {
            return;
        }
        lffVar.a(arrayList);
    }

    @Override
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    @Override
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        tff tffVar = (tff) this.b;
        View[] viewArr = tffVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                tffVar.G();
                tffVar.h.put(tffVar.f[1], viewArr[1]);
                tffVar.removeView(viewArr[1]);
                tffVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            tffVar.A(tffVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (tffVar.H) {
            tffVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            tffVar.F(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            tffVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            tffVar.F(view3, view3.getMeasuredWidth() * f);
        }
        tffVar.x(false);
    }

    @Override
    public final void a0(Bundle bundle) {
        w5g w5gVar = (w5g) this.b;
        ReentrantLock reentrantLock = w5gVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = w5gVar.k;
            if (bundle2 == null) {
                w5gVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            w5gVar.l = vu2.f;
            w5gVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 15:
                oa8 oa8Var = (oa8) this.b;
                g8g g8gVar = (g8g) obj;
                Bundle B = g8gVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                w7g w7gVar = new w7g((TaskCompletionSource) obj2, (byte) 0);
                try {
                    wei weiVar = (wei) g8gVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = gjg.a;
                    obtain.writeInt(1);
                    oa8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(w7gVar);
                    weiVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    w7gVar.R(Status.h, null);
                    return;
                }
            case 16:
            case 18:
            case 19:
            default:
                sy5 sy5Var = new sy5((TaskCompletionSource) obj2, (byte) 1);
                up upVar = new up(new yr2(-1, -1, 0, true), false);
                upVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = wig.a;
                obtain2.writeStrongBinder(sy5Var);
                wig.b(obtain2, (GetCredentialRequest) this.b);
                wig.b(obtain2, upVar);
                ((xp5) ((zp5) ((ps5) obj).k())).a(obtain2, 1);
                return;
            case 17:
                b5i b5iVar = (b5i) ((vpg) obj).k();
                nmg nmgVar = new nmg((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = b5iVar.R();
                int i3 = xig.a;
                R.writeInt(1);
                ((jk6) this.b).writeToParcel(R, 0);
                xig.c(R, nmgVar);
                R.writeString(null);
                b5iVar.V(R, 63);
                return;
            case 20:
                duh duhVar = new duh((TaskCompletionSource) obj2, (byte) 0);
                w9g w9gVar = (w9g) ((g7i) obj).k();
                Parcel R2 = w9gVar.R();
                pig.d(R2, duhVar);
                R2.writeStringArray((String[]) this.b);
                w9gVar.W(R2, 5);
                return;
            case 21:
                toh tohVar = new toh((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = ejg.a;
                obtain3.writeStrongBinder(tohVar);
                obtain3.writeInt(1);
                ((fw5) this.b).writeToParcel(obtain3, 0);
                ((t0h) ((a2i) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final void b(int i, boolean z) {
        tff tffVar = (tff) this.b;
        tffVar.H = z;
        tffVar.d = i;
        tffVar.K(1);
        tffVar.z(i, z);
        View[] viewArr = tffVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                tffVar.F(view2, i2);
            } else {
                tffVar.F(view2, -i2);
            }
        }
    }

    @Override
    public final boolean b0() {
        return ((ule) this.b).a();
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 5:
                return ((ule) this.b).a();
            default:
                tff tffVar = (tff) this.b;
                if (!tffVar.y && !tffVar.L) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) f01.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final void d() {
        b4g b4gVar = (b4g) this.b;
        ReentrantLock reentrantLock = b4gVar.a;
        reentrantLock.lock();
        try {
            b4gVar.m = new t3g(b4gVar, b4gVar.j, b4gVar.k, b4gVar.d, b4gVar.l, reentrantLock, b4gVar.c);
            b4gVar.m.q0();
            b4gVar.b.signalAll();
        } finally {
            b4gVar.a.unlock();
        }
    }

    @Override
    public final ji0 e(ji0 ji0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final void f() {
        ((tff) this.b).r();
    }

    @Override
    public final void g(gha ghaVar, int i) {
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuh.a(fuhVar, i);
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) f01.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final void h(vu2 vu2Var) {
        w5g w5gVar = (w5g) this.b;
        ReentrantLock reentrantLock = w5gVar.o;
        reentrantLock.lock();
        try {
            w5gVar.l = vu2Var;
            w5gVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final boolean j0() {
        return true;
    }

    @Override
    public final void k(gha ghaVar) {
        el6 el6Var = fuh.j;
        el6Var.b("onSessionStarting", new Object[0]);
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        if (fuhVar.g != null) {
            Log.w(el6Var.a, el6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        fuhVar.d();
        f2i f2iVar = fuhVar.c;
        oyh oyhVar = fuhVar.g;
        z5i b = f2iVar.b(oyhVar);
        if (oyhVar.j == 1) {
            n5i m = o5i.m(b.d());
            m.c();
            o5i.r((o5i) m.b, 17);
            b.e((o5i) m.a());
        }
        fuhVar.a.a((b6i) b.a(), 221);
    }

    @Override
    public final dhe k2() {
        return null;
    }

    @Override
    public final boolean l(int i) {
        lff lffVar = ((tff) this.b).P;
        if (lffVar == null) {
            return false;
        }
        return lffVar.c(i);
    }

    @Override
    public final void l0(defpackage.gha r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x6b.l0(gha, java.lang.String):void");
    }

    @Override
    public final void m(ArrayList arrayList) {
        un2 un2Var = (un2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                ufa ufaVar = (ufa) arrayList.get(0);
                if (ufaVar.c != null) {
                    File B = og4.B(4);
                    un2Var.f = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = nm.f1();
                    Bitmap H = xt5.H(ufaVar.c, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) un2Var.f));
                    ((ktf) un2Var.e).b((File) un2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    @Override
    public final boolean n0() {
        ((StickersActivity) this.b).m0();
        return true;
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final void o(boolean z, float f) {
        ple pleVar = (ple) this.b;
        pleVar.q1 = f;
        pleVar.x1();
    }

    @Override
    public final void o0(gha ghaVar, String str) {
        fuh.j.b("onSessionStarted with sessionId = %s", str);
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuhVar.c();
        oyh oyhVar = fuhVar.g;
        oyhVar.f = str;
        fuhVar.a.a((b6i) fuhVar.c.b(oyhVar).a(), 222);
        fuh.b(fuhVar);
        fuhVar.e();
    }

    @Override
    public final boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 19:
                ((CountDownLatch) this.b).countDown();
                return;
            default:
                cf1.h((cf1) ((d8g) this.b).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final boolean p1(od2 od2Var, int i) {
        if (i == ((ule) this.b).H) {
            return true;
        }
        return false;
    }

    @Override
    public final void q(Object obj) {
        te6 te6Var;
        d85 d85Var = (d85) obj;
        cz czVar = ((log) this.b).b;
        synchronized (czVar) {
            czVar.b = false;
            te6Var = ((ve6) czVar.c).b;
        }
        if (te6Var != null) {
            ((hf4) czVar.d).c(te6Var, 2441);
        }
    }

    @Override
    public final void q0() {
        b4g b4gVar = (b4g) this.b;
        Iterator it = ((ut) b4gVar.f.values()).iterator();
        while (it.hasNext()) {
            ((p75) it.next()).c();
        }
        b4gVar.o.J = Collections.EMPTY_SET;
    }

    @Override
    public final void r0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((un2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void s(gha ghaVar, int i) {
        fuh.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuhVar.c();
        dvh.h(fuhVar.g);
        fuhVar.a.a(fuhVar.c.a(fuhVar.g, i), 225);
        fuh.b(fuhVar);
        fuhVar.e.removeCallbacks(fuhVar.d);
    }

    @Override
    public final void v(String str, long j, long j2, long j3) {
        sfg sfgVar = (sfg) this.b;
        try {
            sfgVar.a(new bfg(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            el6 el6Var = ai9.k;
            Log.e(el6Var.a, el6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = sfgVar.q.i.iterator();
        while (it.hasNext()) {
            ((zh9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final void x(boolean z) {
        switch (this.a) {
            case 0:
                s7b s7bVar = (s7b) this.b;
                fo0 fo0Var = s7bVar.c0;
                if (fo0Var != null) {
                    fo0Var.a(z, true);
                }
                x85 x85Var = s7bVar.s;
                if (x85Var != null) {
                    x85Var.invalidate();
                    return;
                }
                return;
            default:
                ade adeVar = (ade) this.b;
                fo0 fo0Var2 = adeVar.c0;
                if (fo0Var2 != null) {
                    fo0Var2.a(z, true);
                }
                x85 x85Var2 = adeVar.s;
                if (x85Var2 != null) {
                    x85Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override
    public final void x1(od2 od2Var, int i) {
        ule uleVar = (ule) this.b;
        ghb ghbVar = uleVar.I;
        if (uleVar.a()) {
            uleVar.H = 2;
            od2Var.invalidate();
            nm.r(ghbVar);
            nm.i3(ghbVar, 5000L);
        }
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void b1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void u0() {
    }

    @Override
    public final void y() {
    }

    public x6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public x6b(hf4 hf4Var, String[] strArr) {
        this.a = (byte) 20;
        this.b = strArr;
    }

    @Override
    public final void A(od2 od2Var) {
    }

    @Override
    public final void D1(od2 od2Var) {
    }

    @Override
    public final void F(od2 od2Var) {
    }

    @Override
    public final void H0(od2 od2Var) {
    }

    @Override
    public final void M(int i) {
    }

    @Override
    public final void O(od2 od2Var) {
    }

    @Override
    public final void O1(od2 od2Var) {
    }

    @Override
    public final void P1(od2 od2Var) {
    }

    @Override
    public final void Q(od2 od2Var) {
    }

    @Override
    public final void S0(od2 od2Var) {
    }

    @Override
    public final void T(xa7 xa7Var) {
    }

    @Override
    public final void V1(od2 od2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void Y0(od2 od2Var) {
    }

    @Override
    public final void c1(od2 od2Var) {
    }

    @Override
    public final void d0(xa7 xa7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(od2 od2Var) {
    }

    @Override
    public final void e2(od2 od2Var) {
    }

    @Override
    public final void f1(od2 od2Var) {
    }

    @Override
    public final void h0(od2 od2Var) {
    }

    @Override
    public final void i(Bundle bundle) {
    }

    @Override
    public final void k1(od2 od2Var) {
    }

    @Override
    public final void l2(od2 od2Var) {
    }

    @Override
    public final void p(od2 od2Var) {
    }

    @Override
    public final void t1(ta7 ta7Var) {
    }

    @Override
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void R1(String str, String str2) {
    }

    @Override
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(od2 od2Var, int i) {
    }

    @Override
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override
    public final void w0(od2 od2Var, long j) {
    }

    @Override
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void b2(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override
    public final void p0(vu2 vu2Var, mp mpVar, boolean z) {
    }

    @Override
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
    }

    @Override
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void s0(od2 od2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
    }
}
