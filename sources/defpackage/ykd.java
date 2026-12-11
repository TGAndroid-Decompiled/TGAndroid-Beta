package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
public final class ykd implements mh9, xmd, rd6, OnCompleteListener, uha {
    public final byte a;
    public final Object b;

    public ykd(zd4 zd4Var, String[] strArr) {
        this.a = (byte) 5;
        this.b = strArr;
    }

    @Override
    public final void a(nga ngaVar, int i) {
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5f.a(r5fVar, i);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                g98 g98Var = (g98) obj3;
                kjd kjdVar = (kjd) obj;
                Bundle B = kjdVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                bjd bjdVar = new bjd((TaskCompletionSource) obj2, (byte) 0);
                try {
                    jqf jqfVar = (jqf) kjdVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = qud.a;
                    obtain.writeInt(1);
                    g98Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(bjdVar);
                    jqfVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    bjdVar.R(Status.h, null);
                    return;
                }
            case 1:
            case 3:
            case 4:
            default:
                dx5 dx5Var = new dx5((TaskCompletionSource) obj2, (byte) 1);
                hp hpVar = new hp(new bs2(-1, -1, 0, true), false);
                hpVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = gud.a;
                obtain2.writeStrongBinder(dx5Var);
                gud.b(obtain2, (GetCredentialRequest) obj3);
                gud.b(obtain2, hpVar);
                ((wo5) ((yo5) ((or5) obj).k())).a(obtain2, 1);
                return;
            case 2:
                ngf ngfVar = (ngf) ((g1e) obj).k();
                xxd xxdVar = new xxd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = ngfVar.R();
                int i3 = hud.a;
                R.writeInt(1);
                ((ij6) obj3).writeToParcel(R, 0);
                hud.c(R, xxdVar);
                R.writeString(null);
                ngfVar.V(R, 63);
                return;
            case 5:
                p5f p5fVar = new p5f((TaskCompletionSource) obj2, (byte) 0);
                eld eldVar = (eld) ((sif) obj).k();
                Parcel R2 = eldVar.R();
                ztd.d(R2, p5fVar);
                R2.writeStringArray((String[]) obj3);
                eldVar.W(R2, 5);
                return;
            case 6:
                f0f f0fVar = new f0f((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = oud.a;
                obtain3.writeStrongBinder(f0fVar);
                obtain3.writeInt(1);
                ((bv5) obj3).writeToParcel(obtain3, 0);
                ((ece) ((ndf) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final void b(nga ngaVar) {
        dk6 dk6Var = r5f.j;
        dk6Var.b("onSessionStarting", new Object[0]);
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        if (r5fVar.g != null) {
            Log.w(dk6Var.a, dk6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        r5fVar.d();
        sdf sdfVar = r5fVar.c;
        aaf aafVar = r5fVar.g;
        lhf b = sdfVar.b(aafVar);
        if (aafVar.j == 1) {
            zgf m = ahf.m(b.d());
            m.c();
            ahf.r((ahf) m.b, 17);
            b.e((ahf) m.a());
        }
        r5fVar.a.a((nhf) b.a(), 221);
    }

    @Override
    public final void c(Object obj) {
        qd6 qd6Var;
        u55 u55Var = (u55) obj;
        ny nyVar = ((tzd) this.b).b;
        synchronized (nyVar) {
            nyVar.b = false;
            qd6Var = ((sd6) nyVar.c).b;
        }
        if (qd6Var != null) {
            ((zd4) nyVar.d).c(qd6Var, 2441);
        }
    }

    @Override
    public final void d(nga ngaVar, int i) {
        r5f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5fVar.c();
        f5f.h(r5fVar.g);
        r5fVar.a.a(r5fVar.c.a(r5fVar.g, i), 225);
        r5f.b(r5fVar);
        r5fVar.e.removeCallbacks(r5fVar.d);
    }

    @Override
    public final void e(nga ngaVar) {
        ((r5f) this.b).h = (we1) ngaVar;
    }

    @Override
    public final void h(java.lang.String r13, long r14, int r16, defpackage.imd r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ykd.h(java.lang.String, long, int, imd, long, long):void");
    }

    @Override
    public final void i(nga ngaVar, boolean z) {
        r5f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5fVar.c();
        f5f.h(r5fVar.g);
        lhf b = r5fVar.c.b(r5fVar.g);
        zgf m = ahf.m(b.d());
        m.c();
        ahf.p((ahf) m.b, z);
        b.c();
        nhf.p((nhf) b.b, (ahf) m.a());
        r5fVar.a.a((nhf) b.a(), 227);
        r5f.b(r5fVar);
        r5fVar.e();
    }

    @Override
    public final void j(nga ngaVar, int i) {
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5f.a(r5fVar, i);
    }

    @Override
    public final void k(nga ngaVar, int i) {
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5f.a(r5fVar, i);
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        erd erdVar = (erd) this.b;
        try {
            erdVar.a(new nqd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            dk6 dk6Var = ph9.k;
            Log.e(dk6Var.a, dk6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = erdVar.q.i.iterator();
        while (it.hasNext()) {
            ((oh9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void m(defpackage.nga r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ykd.m(nga, java.lang.String):void");
    }

    @Override
    public final void o(nga ngaVar, String str) {
        r5f.j.b("onSessionStarted with sessionId = %s", str);
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5fVar.c();
        aaf aafVar = r5fVar.g;
        aafVar.f = str;
        r5fVar.a.a((nhf) r5fVar.c.b(aafVar).a(), 222);
        r5f.b(r5fVar);
        r5fVar.e();
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((CountDownLatch) obj).countDown();
                return;
            default:
                we1.h((we1) ((hjd) obj).c, "joinApplication", task);
                return;
        }
    }

    public ykd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
