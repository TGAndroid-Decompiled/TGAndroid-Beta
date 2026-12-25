package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.TLMethod_auth_acceptLoginToken;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class wvd implements md1, zk6, q03, zt8, n68, fca, s42, jvb, mf1, wf2, cl, d14, fi5, fg4, vca, a93, wn6 {
    public static wvd c;
    public static final c45 d = new c45((byte) 1);
    public static final w5g e = new w5g((byte) 1);
    public final byte a;
    public final Object b;

    public wvd(byte b) {
        g7g g7gVar;
        ch7 ch7Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    g7gVar = (g7g) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    g7gVar = e;
                }
                d7g d7gVar = new d7g(w5g.b, g7gVar);
                Charset charset = h6g.a;
                this.b = d7gVar;
                return;
            case 7:
                this.b = new AtomicInteger(0);
                return;
            case 25:
                this.b = new r29(h45.l, (byte) 6);
                return;
            case 27:
                this.b = new ConcurrentHashMap(16);
                return;
            default:
                gd9 gd9Var = gd9.c;
                try {
                    ch7Var = (ch7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    ch7Var = d;
                }
                ch7[] ch7VarArr = {c45.b, ch7Var};
                ?? obj = new Object();
                obj.a = ch7VarArr;
                Charset charset2 = i46.a;
                this.b = obj;
                return;
        }
    }

    public static synchronized wvd C1(Context context) {
        wvd wvdVar;
        synchronized (wvd.class) {
            wvdVar = c;
            if (wvdVar == null) {
                wvdVar = new wvd(context);
                c = wvdVar;
            }
        }
        return wvdVar;
    }

    public static wvd a1(int i) {
        boolean z;
        Point point = cn.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new wvd(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new wvd(i2, i3, new int[]{i3, i2});
        }
        boolean z2 = true;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (i2 >= i3) {
            z2 = false;
        }
        if (z == z2) {
            return new wvd(i2, i3, new int[0]);
        }
        return new wvd(i3, i2, new int[0]);
    }

    public static synchronized wvd z1(Context context) {
        wvd C1;
        synchronized (wvd.class) {
            C1 = C1(context.getApplicationContext());
        }
        return C1;
    }

    @Override
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final synchronized void A1() {
        rnb rnbVar = (rnb) this.b;
        ReentrantLock reentrantLock = rnbVar.a;
        reentrantLock.lock();
        rnbVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ((dz1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override
    public final void C(String str) {
        x8 x8Var = (x8) this.b;
        x8Var.finishFragment(false);
        v44 v44Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) v44Var.b;
        String str2 = LaunchActivity.I1;
        ef efVar = new ef(3, null, launchActivity);
        efVar.m0 = false;
        efVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLMethod_auth_acceptLoginToken tLMethod_auth_acceptLoginToken = new TLMethod_auth_acceptLoginToken();
        tLMethod_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(tLMethod_auth_acceptLoginToken, new o34(efVar, (x8) v44Var.c, (byte) 14));
    }

    @Override
    public final void C0(int i, int i2) {
        ((zn9) this.b).q(i, i2);
    }

    @Override
    public final void D0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).T.drawChild(canvas, view, j);
    }

    @Override
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final jv6 G0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final cu8 G1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I1(long j) {
        return false;
    }

    @Override
    public final TextureView J() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean L(String str, fd1 fd1Var) {
        return false;
    }

    @Override
    public final void M(int i, int i2) {
        ((zn9) this.b).p(i, i2);
    }

    @Override
    public final boolean M0() {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(dg2 dg2Var) {
        return null;
    }

    @Override
    public final int P(dg2 dg2Var) {
        return 0;
    }

    @Override
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(qh7 qh7Var) {
        return true;
    }

    @Override
    public final gy1 R() {
        return null;
    }

    @Override
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final void V0(int i, int i2) {
        ((zn9) this.b).n(i, i2, null);
    }

    @Override
    public final boolean V1(dg2 dg2Var) {
        return false;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final CharacterStyle X(dg2 dg2Var) {
        return null;
    }

    @Override
    public final boolean X0(int i, View view) {
        return false;
    }

    @Override
    public final void Z(long j, int i, tl8 tl8Var) {
        mb1 mb1Var = (mb1) this.b;
        if (mb1Var.b == null) {
            tl8Var.run();
        }
        mb1Var.b.post(tl8Var);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final int c(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.b).b1(view);
    }

    @Override
    public final void d(int i, boolean z) {
        jr0 jr0Var = ((cr0) this.b).d;
        jr0Var.h0 = i;
        jr0Var.R0(true);
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final int e0() {
        return cn.M(16.0f);
    }

    @Override
    public final boolean e1(qh7 qh7Var) {
        return bs1.a(qh7Var);
    }

    @Override
    public final boolean e2(int i) {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean f1(dg2 dg2Var, int i) {
        return false;
    }

    @Override
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        return false;
    }

    @Override
    public final void g() {
        lb3 lb3Var = (lb3) this.b;
        lb3Var.F.g();
        IOException iOException = lb3Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean h1(int i) {
        switch (this.a) {
            case 21:
                return true;
            default:
                if (i == ((lea) this.b).h0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final g5c h2() {
        return null;
    }

    @Override
    public final int i() {
        return ((ChatAttachAlertPhotoLayout) this.b).d.i4;
    }

    @Override
    public final void j() {
        a.t();
        boolean z = e41.a;
        a.q();
        k31.u(((vi1) this.b).n.getParentActivity(), e41.g);
    }

    @Override
    public final void j1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        wl0 wl0Var = (wl0) this.b;
        if (charSequence != null) {
            if (wl0Var.S()) {
                wl0Var.X(charSequence);
            }
            hm0 hm0Var = wl0Var.p0;
            bx7 bx7Var = hm0Var.q;
            if (bx7Var == null) {
                bx7Var = new bx7();
                hm0Var.q = bx7Var;
            }
            hm0.f(bx7Var, null);
        }
    }

    @Override
    public final void k1(ArrayList arrayList) {
        boolean z;
        switch (this.a) {
            case 21:
                return;
            default:
                lea leaVar = (lea) this.b;
                for (int i = 0; i < arrayList.size(); i++) {
                    leaVar.N.add(((uca) arrayList.get(i)).a);
                }
                np3 np3Var = leaVar.Y;
                if (np3Var != null) {
                    if (leaVar.H0 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    np3Var.d(z, false);
                }
                leaVar.f();
                return;
        }
    }

    @Override
    public final void l(int i) {
        boolean z;
        switch (this.a) {
            case 21:
                cn.g3(new dd2(this, (byte) 7));
                return;
            default:
                lea leaVar = (lea) this.b;
                leaVar.H0--;
                leaVar.i0 = i;
                if (leaVar.j0 != i) {
                    leaVar.s.clear();
                }
                if (leaVar.k0 != i) {
                    leaVar.M.clear();
                }
                leaVar.R = true;
                np3 np3Var = leaVar.Y;
                if (np3Var != null) {
                    if (leaVar.H0 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    np3Var.d(z, true);
                }
                leaVar.f();
                np3 np3Var2 = leaVar.Y;
                if (np3Var2 != null) {
                    np3Var2.c();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void m(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).i0.k(canvas, f, f2, f3, f4, z);
    }

    public final void m1() {
        ((h01) this.b).q0 = false;
    }

    public final defpackage.cf3 n(defpackage.tq4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wvd.n(tq4):cf3");
    }

    @Override
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final int p(boolean z) {
        int i;
        int i2;
        String str;
        y42 y42Var = (y42) this.b;
        if (y42Var.o()) {
            i = y42Var.F3;
        } else {
            i = y42Var.E3;
        }
        if (i <= 0) {
            SharedPreferences f1 = cq7.f1();
            if (y42Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = f1.getInt(str, cn.M(200.0f));
        }
        int i3 = i + y42Var.W.e;
        if (z) {
            i3 += cn.M(200.0f);
        }
        int i4 = y42Var.k0;
        if (i4 > 0) {
            e14 i0 = y42Var.i0();
            if (i0 != null) {
                i2 = i0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(cn.M(100.0f), Math.min(i3, ((i4 - y42Var.W.c) - y42Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final void p0() {
        ((l83) this.b).d.invalidate();
    }

    @Override
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k31.u(dg2Var.getContext(), str);
    }

    @Override
    public final boolean r(long j, int i, int i2, int i3, kvb kvbVar) {
        mb1 mb1Var = (mb1) this.b;
        if (mb1Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= mb1Var.b.getChildCount()) {
                    break;
                }
                View childAt = mb1Var.b.getChildAt(i4);
                if (childAt instanceof jb1) {
                    jb1 jb1Var = (jb1) childAt;
                    if (jb1Var.n != null) {
                        for (int i5 = 0; i5 < jb1Var.n.size(); i5++) {
                            ArrayList arrayList = ((kb1) jb1Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = jb1Var.n.keyAt(i5);
                                mb1Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) jb1Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    kvbVar.c = imageReceiver;
                                    wg0 wg0Var = mb1Var.m0;
                                    if (wg0Var == null) {
                                        wg0Var = new wg0(this, (byte) 27);
                                        mb1Var.m0 = wg0Var;
                                    }
                                    kvbVar.e = wg0Var;
                                    kvbVar.a = jb1Var;
                                    kvbVar.g = mb1Var.fragmentView;
                                    kvbVar.h = cn.M(36.0f);
                                    kvbVar.i = mb1Var.fragmentView.getBottom();
                                    kvbVar.b = null;
                                    return true;
                                }
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    @Override
    public final boolean r0(dg2 dg2Var) {
        return false;
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final boolean s1() {
        return false;
    }

    @Override
    public final void t(qh7 qh7Var) {
        m mVar = ((o) this.b).y0[0];
        if (mVar != null) {
            mVar.b.P0(true);
        }
    }

    @Override
    public final jv6 t0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void u(o1 o1Var) {
        v28.f(e71.m0((e71) this.b)).d(o1Var);
    }

    @Override
    public final void u0(float f, int i) {
        tc2 tc2Var = (tc2) this.b;
        tc2Var.c.setLayerType(0, null);
        if (f == 0.0f && !tc2Var.S) {
            tc2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                tc2Var.I.setFocusableInTouchMode(false);
            }
        }
        v28.e().k(v28.m1, 512);
    }

    public final void u1(io1 io1Var) {
        ((h01) this.b).J0 = io1Var;
    }

    @Override
    public final String v0() {
        return null;
    }

    public final void v1() {
        ((h01) this.b).show();
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        ((tc2) this.b).q0(f);
    }

    @Override
    public final boolean w0(long j) {
        return false;
    }

    @Override
    public final void x(int i, int i2) {
        ((zn9) this.b).j(i, i2);
    }

    @Override
    public final boolean x1(co coVar) {
        return false;
    }

    public final void y1(int i, Object obj, jba jbaVar) {
        mp2 mp2Var = (mp2) this.b;
        mp2Var.A(i, 3);
        jbaVar.g((p3) obj, mp2Var.a);
        mp2Var.A(i, 4);
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void j0() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void w1() {
    }

    private final void l1(ArrayList arrayList) {
    }

    @Override
    public final void A0(TLRPC.User user) {
    }

    @Override
    public final void B0(dg2 dg2Var) {
    }

    @Override
    public final void D1(dg2 dg2Var) {
    }

    @Override
    public final void E(dg2 dg2Var) {
    }

    @Override
    public final void E0(boolean z) {
    }

    @Override
    public final void F1(dg2 dg2Var) {
    }

    @Override
    public final void J0(nv7 nv7Var) {
    }

    @Override
    public final void K0(dg2 dg2Var) {
    }

    @Override
    public final void M1(dg2 dg2Var) {
    }

    @Override
    public final void O(dg2 dg2Var) {
    }

    @Override
    public final void O0(dg2 dg2Var) {
    }

    @Override
    public final void Q(dg2 dg2Var) {
    }

    @Override
    public final void R0(dg2 dg2Var) {
    }

    @Override
    public final void S(qh7 qh7Var) {
    }

    @Override
    public final void T0(boolean z) {
    }

    @Override
    public final void U0(dg2 dg2Var) {
    }

    @Override
    public final void V(int i) {
    }

    @Override
    public final void W0(dg2 dg2Var) {
    }

    @Override
    public final void Y(qh7 qh7Var) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void b0(qh7 qh7Var) {
    }

    @Override
    public final void b2(dg2 dg2Var) {
    }

    @Override
    public final void c0(String str) {
    }

    @Override
    public final void c1(dg2 dg2Var) {
    }

    @Override
    public final void f0(dg2 dg2Var) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void i1(nh7 nh7Var) {
    }

    @Override
    public final void i2(dg2 dg2Var) {
    }

    @Override
    public final void k(dg2 dg2Var) {
    }

    @Override
    public final void r1(dg2 dg2Var) {
    }

    @Override
    public final void x0(Object obj) {
    }

    @Override
    public final void z(dg2 dg2Var) {
    }

    @Override
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void H1(String str, String str2) {
    }

    @Override
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
    }

    @Override
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void d0(dg2 dg2Var, int i) {
    }

    @Override
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void n1(dg2 dg2Var, int i) {
    }

    @Override
    public final void q0(dg2 dg2Var, long j) {
    }

    @Override
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
    }

    @Override
    public final void z0(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void L0(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void Z1(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void b1(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void k0(dg2 dg2Var, int i, int i2) {
    }

    @Override
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(dg2 dg2Var, float f, float f2) {
    }

    public wvd(Context context) {
        String e2;
        this.a = (byte) 0;
        rnb a = rnb.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(rnb.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public wvd(mp2 mp2Var) {
        this.a = (byte) 22;
        Charset charset = i46.a;
        this.b = mp2Var;
        mp2Var.a = this;
    }

    public wvd(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        e46[] e46VarArr = new e46[(iArr.length / 2) + 1];
        this.b = e46VarArr;
        e46 e46Var = new e46(i, i2);
        int i3 = 0;
        e46VarArr[0] = e46Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((e46[]) this.b)[i4] = new e46(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public wvd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wvd(TextView textView) {
        this.a = (byte) 29;
        this.b = new a64(textView);
    }

    public wvd(Context context, z6c z6cVar) {
        this.a = (byte) 12;
        h01 h01Var = new h01(1, z6cVar, context, false);
        this.b = h01Var;
        h01Var.E();
    }

    @Override
    public final void U(dg2 dg2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m0(dg2 dg2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(dg2 dg2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
