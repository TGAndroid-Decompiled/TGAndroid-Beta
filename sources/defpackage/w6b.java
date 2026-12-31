package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.style.CharacterStyle;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.StickersActivity;
public final class w6b implements sha, nhb, lna, u2a, e45, ac2, rz9, bc8, fe9, OnSuccessListener, u9, vlh, tig {
    public final byte a;
    public Object b;

    public w6b(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                return;
            case 20:
                this.b = new ArrayDeque(16);
                return;
            default:
                this.b = new jri((byte) 18);
                return;
        }
    }

    @Override
    public final boolean B0(long j) {
        return false;
    }

    public final void C(int i, Object obj, koh kohVar) {
        e5h e5hVar = (e5h) obj;
        o9h o9hVar = (o9h) this.b;
        o9hVar.o((i << 3) | 2);
        o9hVar.o(e5hVar.b(kohVar));
        kohVar.b(e5hVar, o9hVar.a);
    }

    @Override
    public final void F() {
        ((StickersActivity) this.b).l0();
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override
    public final boolean I() {
        ((StickersActivity) this.b).l0();
        return true;
    }

    @Override
    public final float I0() {
        return c50.d(9.66f, xh0.h(((zoe) this.b).f0), 0);
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L(int i, int i2, float f, float f2, Matrix matrix) {
        ((vk7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final mj8 L1() {
        return null;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean N1(long j) {
        return false;
    }

    @Override
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override
    public final fv1 R() {
        return null;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override
    public final bm6 V() {
        return null;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override
    public final void a(Bitmap bitmap) {
        ((pti) this.b).e(3, bitmap);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 13:
                jhg jhgVar = new jhg((TaskCompletionSource) obj2);
                gig gigVar = (gig) ((mhg) obj).k();
                Parcel e = gigVar.e();
                int i = rhg.a;
                e.writeStrongBinder(jhgVar);
                rhg.c(e, (bj0) this.b);
                gigVar.f(e, 1);
                return;
            case 18:
                b0i b0iVar = new b0i((TaskCompletionSource) obj2, (byte) 0);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = nug.a;
                obtain.writeStrongBinder(b0iVar);
                obtain.writeInt(1);
                ((s64) this.b).writeToParcel(obtain, 0);
                ((bch) ((hdi) obj).k()).a(obtain, 2);
                return;
            default:
                jv5 jv5Var = new jv5((TaskCompletionSource) obj2, (byte) 1);
                wp wpVar = new wp(new jq2(-1, -1, 0, true), false);
                wpVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i3 = fug.a;
                obtain2.writeStrongBinder(jv5Var);
                fug.b(obtain2, (GetCredentialRequest) this.b);
                fug.b(obtain2, wpVar);
                ((tm5) ((vm5) ((kp5) obj).k())).a(obtain2, 1);
                return;
        }
    }

    public final kqf b(Class cls) {
        String str;
        String a;
        ti2 a2 = fd9.a(cls);
        qqf qqfVar = (qqf) this.b;
        Map map = ti2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = rmh.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = rmh.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return qqfVar.b(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        qf6.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final int b1() {
        return ((zoe) this.b).g0;
    }

    @Override
    public final boolean c() {
        return false;
    }

    public final void d(qqf qqfVar) {
        er2 er2Var = (er2) this.b;
        er2Var.a = qqfVar;
        Iterator it = ((LinkedList) er2Var.b).iterator();
        while (it.hasNext()) {
            ((xfg) it.next()).b();
        }
        ((LinkedList) er2Var.b).clear();
    }

    @Override
    public final boolean d2(int i) {
        return false;
    }

    @Override
    public final Object e(qi9 qi9Var) {
        rw9 rw9Var = (rw9) this.b;
        rw9Var.a = qi9Var;
        return rw9Var;
    }

    public final void f(e94 e94Var, b94 b94Var) {
        int b;
        r9f r9fVar = (r9f) this.b;
        r9fVar.c();
        pb6 pb6Var = r9fVar.f;
        zs9 zs9Var = new zs9(this, e94Var, b94Var);
        int i = -1;
        pb6Var.e(-1, zs9Var);
        if (r9fVar.a()) {
            ?? obj = new Object();
            if (Looper.myLooper() == r9fVar.k) {
                dc3 dc3Var = r9fVar.o;
                if (dc3Var == 0) {
                    b = 0;
                } else {
                    b = dc3Var.b(obj);
                }
                if (b == 2) {
                    i = obj.a;
                }
                if (r9fVar.s == null) {
                    r9fVar.d();
                }
                xw3 xw3Var = r9fVar.s;
                xw3Var.getClass();
                xw3Var.f(i, b94Var, e94Var);
            } else {
                une.b("Transformer is accessed on the wrong thread.");
                return;
            }
        }
        r9fVar.o = null;
    }

    public final void g() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        int size = arrayDeque.size();
        long j = j();
        throw new IOException("data item not completed, stackSize: " + size + " scope: " + j);
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        l0f l0fVar = (l0f) this.b;
        if (l0fVar.O.getDelegate() != null) {
            return l0fVar.O.getDelegate().g1(l0fVar.O, p1dVar, z);
        }
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    public final void h(long j) {
        long j2 = j();
        if (j2 != j) {
            if (j2 != -1) {
                if (j2 == -2) {
                    j2 = -2;
                } else {
                    return;
                }
            }
            StringBuilder o = qp8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(j2);
            throw new IOException(o.toString());
        }
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    public final long j() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override
    public final bte j2() {
        return null;
    }

    public final void k(int i, Object obj, yti ytiVar) {
        mri mriVar = (mri) this.b;
        mriVar.i(i, 3);
        ytiVar.d((oqi) obj, mriVar.a);
        mriVar.i(i, 4);
    }

    @Override
    public final boolean k1(int i) {
        return true;
    }

    public final void l(int i, Object obj, koh kohVar) {
        o9h o9hVar = (o9h) this.b;
        o9hVar.m(i, 3);
        kohVar.b((e5h) obj, o9hVar.a);
        o9hVar.m(i, 4);
    }

    @Override
    public final void n(boolean z, float f) {
        kxe kxeVar = (kxe) this.b;
        kxeVar.q1 = f;
        kxeVar.y1();
    }

    @Override
    public final bm6 o0() {
        return null;
    }

    @Override
    public final void onSuccess(Object obj) {
        nrg nrgVar = (nrg) this.b;
        nrgVar.h = (zda) obj;
        va1 va1Var = nrgVar.g;
        if (va1Var != null) {
            va1Var.a();
        }
    }

    public final void p(int i, Object obj, yti ytiVar) {
        oqi oqiVar = (oqi) obj;
        mri mriVar = (mri) this.b;
        mriVar.j((i << 3) | 2);
        mriVar.j(oqiVar.a(ytiVar));
        ytiVar.d(oqiVar, mriVar.a);
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override
    public final void r(int i) {
        m3g m3gVar = (m3g) this.b;
        if (!m3gVar.r && i == m3gVar.N) {
            m3gVar.q0(m3gVar.R.getText().toString().trim());
        }
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void v(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = mug.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.R;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            mug.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final void x(boolean z) {
        zoe zoeVar = (zoe) this.b;
        zn0 zn0Var = zoeVar.c0;
        if (zn0Var != null) {
            zn0Var.a(z, true);
        }
        d65 d65Var = zoeVar.s;
        if (d65Var != null) {
            d65Var.invalidate();
        }
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final long z() {
        return ((vk7) this.b).i0;
    }

    @Override
    public final eoh zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            vlh vlhVar = ((vlh[]) this.b)[i];
            if (vlhVar.zzc(cls)) {
                return vlhVar.zzb(cls);
            }
        }
        w7g.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((vlh[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void J1(hc2 hc2Var) {
    }

    @Override
    public final void K1(hc2 hc2Var) {
    }

    @Override
    public final void N(hc2 hc2Var) {
    }

    @Override
    public final void N0(hc2 hc2Var) {
    }

    @Override
    public final void P(hc2 hc2Var) {
    }

    @Override
    public final void P1(hc2 hc2Var) {
    }

    @Override
    public final void S(z77 z77Var) {
    }

    @Override
    public final void U0(hc2 hc2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(hc2 hc2Var) {
    }

    @Override
    public final void Y0(hc2 hc2Var) {
    }

    @Override
    public final void Z0(hc2 hc2Var) {
    }

    @Override
    public final void a2(hc2 hc2Var) {
    }

    @Override
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void p1(ArrayList arrayList) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    public w6b(lhg lhgVar, bj0 bj0Var) {
        this.a = (byte) 13;
        this.b = bj0Var;
    }

    public w6b(o9h o9hVar) {
        this.a = (byte) 17;
        Charset charset = tgh.a;
        this.b = o9hVar;
        o9hVar.a = this;
    }

    public w6b(mri mriVar) {
        this.a = (byte) 23;
        Charset charset = jsi.a;
        this.b = mriVar;
        mriVar.a = this;
    }

    public w6b(rqf rqfVar, oqf oqfVar) {
        this(rqfVar, oqfVar, k23.b);
        this.a = (byte) 7;
        rqfVar.getClass();
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void M1(String str, String str2) {
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
    }

    public w6b(rqf rqfVar, oqf oqfVar, m23 m23Var) {
        this.a = (byte) 7;
        rqfVar.getClass();
        oqfVar.getClass();
        m23Var.getClass();
        this.b = new qqf(rqfVar, oqfVar, m23Var);
    }

    public w6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public w6b(pr4 pr4Var) {
        this(pr4Var.f(), pr4Var.c(), pr4Var.d());
        this.a = (byte) 7;
        pr4Var.getClass();
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void X1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
