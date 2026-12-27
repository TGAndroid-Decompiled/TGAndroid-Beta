package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class zn2 implements bra, ev2, b7e, mlb, t41, gfa, aoe, pf2, z50, w63, pn6 {
    public final byte a;
    public static final zn2 b = new zn2((byte) 1);
    public static final zn2 c = new zn2((byte) 2);
    public static final zn2 d = new zn2((byte) 3);
    public static final zra e = new zra(null, null, null, null, null);
    public static final zn2 f = new zn2((byte) 5);
    public static final zn2 h = new zn2((byte) 6);
    public static final zn2 n = new zn2((byte) 7);
    public static final zn2 r = new zn2((byte) 8);
    public static final zn2 s = new zn2((byte) 9);
    public static final zn2 w = new zn2((byte) 10);
    public static final zn2 x = new zn2((byte) 11);
    public static final zn2 y = new zn2((byte) 12);
    public static final zn2 H = new zn2((byte) 13);

    public zn2(byte b2) {
        this.a = b2;
    }

    public static byte[] t(t06 t06Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(t06Var.size());
        Iterator<E> it = t06Var.iterator();
        while (it.hasNext()) {
            f93 f93Var = (f93) it.next();
            Bundle a = f93Var.a();
            Bitmap bitmap = f93Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                i4h.q(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(f93.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(a);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    public static void v(ozf ozfVar, yk6 yk6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        ig4[] ig4VarArr;
        IInterface ebfVar;
        IInterface ebfVar2;
        synchronized (ozfVar.G) {
            cyf cyfVar = (cyf) ozfVar.G.remove(yk6Var);
            if (cyfVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            ig4 ig4Var = null;
            cyfVar.b.j().b = null;
            if (z) {
                ryg rygVar = ozfVar.B;
                if (rygVar == null) {
                    ig4VarArr = null;
                } else {
                    ig4VarArr = rygVar.b;
                }
                if (ig4VarArr != null) {
                    int length = ig4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        ig4 ig4Var2 = ig4VarArr[i];
                        if ("location_updates_with_callback".equals(ig4Var2.a)) {
                            ig4Var = ig4Var2;
                            break;
                        }
                        i++;
                    }
                    if (ig4Var != null && ig4Var.b() >= 1) {
                        teh tehVar = (teh) ozfVar.k();
                        awf awfVar = new awf(Boolean.TRUE, taskCompletionSource);
                        Parcel R = tehVar.R();
                        int i2 = psf.a;
                        R.writeInt(1);
                        int r2 = g6h.r(R, 20293);
                        g6h.q(R, 1, 4);
                        R.writeInt(2);
                        g6h.f(R, 3, cyfVar);
                        g6h.s(R, r2);
                        psf.c(R, awfVar);
                        tehVar.V(R, 89);
                    }
                }
                teh tehVar2 = (teh) ozfVar.k();
                mwf mwfVar = new mwf(taskCompletionSource);
                int i3 = cyf.c;
                IInterface queryLocalInterface = cyfVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof tmh) {
                    ebfVar = (tmh) queryLocalInterface;
                } else {
                    ebfVar = new ebf(cyfVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = mwfVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof a4h) {
                    ebfVar2 = (a4h) queryLocalInterface2;
                } else {
                    ebfVar2 = new ebf(mwfVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = tehVar2.R();
                int i4 = psf.a;
                R2.writeInt(1);
                int r3 = g6h.r(R2, 20293);
                g6h.q(R2, 1, 4);
                R2.writeInt(2);
                g6h.f(R2, 5, ebfVar.asBinder());
                g6h.f(R2, 6, ebfVar2.asBinder());
                g6h.s(R2, r3);
                tehVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final yu8 K1() {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override
    public final by1 T() {
        return null;
    }

    @Override
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override
    public final void a() {
        synchronized (jpf.a) {
            Object obj = jpf.b;
            synchronized (obj) {
                if (jpf.c) {
                    return;
                }
                long b2 = jpf.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    jpf.d = b2;
                    jpf.c = true;
                }
            }
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final Object c() {
        return e;
    }

    @Override
    public final void d(u41 u41Var, e41 e41Var, lu0 lu0Var, h82 h82Var) {
        u41Var.setInOutOffset(u41Var.getMeasuredHeight());
        h82Var.accept(Float.valueOf(u41Var.getTranslationY()));
        z8b z8bVar = new z8b((Object) u41Var, u41.IN_OUT_OFFSET_Y, 0.0f);
        z8bVar.m.a(0.8f);
        z8bVar.m.b(400.0f);
        z8bVar.a(new s41(u41Var, lu0Var, (byte) 0));
        z8bVar.b(new r41(h82Var, u41Var, (byte) 1));
        z8bVar.h();
        e41Var.run();
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final Exception e(Status status) {
        return pyf.a(status);
    }

    @Override
    public final void f(Object obj, yce yceVar) {
        byte[] bytes = j96.d.b(zra.Companion.serializer(), (zra) obj).getBytes(kn1.a);
        bytes.getClass();
        yceVar.a.write(bytes);
    }

    @Override
    public final Object g(FileInputStream fileInputStream) {
        try {
            j96 j96Var = j96.d;
            String str = new String(t2g.b(fileInputStream), kn1.a);
            wph wphVar = j96Var.b;
            return (zra) j96Var.a(zra.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    @Override
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        return false;
    }

    @Override
    public final rpd l2() {
        return null;
    }

    @Override
    public final void m(u41 u41Var, e41 e41Var, f41 f41Var, ey eyVar) {
        z8b z8bVar = new z8b(u41Var, u41.IN_OUT_OFFSET_Y, u41Var.getHeight());
        z8bVar.m.a(0.8f);
        z8bVar.m.b(400.0f);
        z8bVar.a(new yy0(f41Var, (byte) 2));
        z8bVar.b(new r41(eyVar, u41Var, (byte) 0));
        z8bVar.h();
        e41Var.run();
    }

    @Override
    public final xne o(Class cls, x63 x63Var) {
        x63Var.getClass();
        return new un6();
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final xne s(sm2 sm2Var, x63 x63Var) {
        return ayb.a(this, sm2Var, x63Var);
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 5:
                return new iw7(jq2Var.G(hw7.class));
            default:
                return new hw7(jq2Var.c(hzf.class));
        }
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void finish() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void B(wf2 wf2Var) {
    }

    @Override
    public final void D(vl3 vl3Var) {
    }

    @Override
    public final void D0(wf2 wf2Var) {
    }

    @Override
    public final void F(wf2 wf2Var) {
    }

    @Override
    public final void H1(wf2 wf2Var) {
    }

    @Override
    public final void J1(wf2 wf2Var) {
    }

    @Override
    public final void L0(wf2 wf2Var) {
    }

    @Override
    public final void P(wf2 wf2Var) {
    }

    @Override
    public final void P1(wf2 wf2Var) {
    }

    @Override
    public final void Q0(wf2 wf2Var) {
    }

    @Override
    public final void R(wf2 wf2Var) {
    }

    @Override
    public final void T0(wf2 wf2Var) {
    }

    @Override
    public final void U(vh7 vh7Var) {
    }

    @Override
    public final void W0(wf2 wf2Var) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void Z0(wf2 wf2Var) {
    }

    @Override
    public final void e0(vh7 vh7Var) {
    }

    @Override
    public final void e2(wf2 wf2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g1(wf2 wf2Var) {
    }

    @Override
    public final void i0(wf2 wf2Var) {
    }

    @Override
    public final void l(float f2) {
    }

    @Override
    public final void m1(sh7 sh7Var) {
    }

    @Override
    public final void m2(wf2 wf2Var) {
    }

    @Override
    public final void n(wf2 wf2Var) {
    }

    @Override
    public final void w1(wf2 wf2Var) {
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void c2(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void f1(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final int k(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void p0(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void H(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
