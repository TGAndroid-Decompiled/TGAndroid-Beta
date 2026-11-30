package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class wbd implements ma1, y86, dw2, cg8, xs7, lx9, q12, yeb, lc1, yb2, gj, c37, b94, by9, j43, vb6 {
    public static wbd c;
    public static final dv4 d = new dv4((byte) 1);
    public static final gmf e = new gmf((byte) 1);
    public final byte a;
    public Object b;

    public wbd(byte b) {
        qnf qnfVar;
        k57 k57Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    qnfVar = (qnf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    qnfVar = e;
                }
                nnf nnfVar = new nnf(gmf.b, qnfVar);
                Charset charset = rmf.a;
                this.b = nnfVar;
                return;
            case 7:
                this.b = new AtomicInteger(0);
                return;
            case 9:
                this.b = new CopyOnWriteArrayList();
                return;
            case 24:
                return;
            case 26:
                this.b = new t29(iv4.l, (byte) 2);
                return;
            default:
                uy8 uy8Var = uy8.c;
                try {
                    k57Var = (k57) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    k57Var = d;
                }
                k57[] k57VarArr = {dv4.b, k57Var};
                ?? obj = new Object();
                obj.a = k57VarArr;
                Charset charset2 = ps5.a;
                this.b = obj;
                return;
        }
    }

    public static synchronized wbd B1(Context context) {
        wbd wbdVar;
        synchronized (wbd.class) {
            wbdVar = c;
            if (wbdVar == null) {
                wbdVar = new wbd(context);
                c = wbdVar;
            }
        }
        return wbdVar;
    }

    public static synchronized wbd s1(Context context) {
        wbd B1;
        synchronized (wbd.class) {
            B1 = B1(context.getApplicationContext());
        }
        return B1;
    }

    @Override
    public final boolean A1(gm gmVar) {
        return false;
    }

    @Override
    public final boolean B(String str, fa1 fa1Var) {
        return false;
    }

    @Override
    public final boolean B0(int i, View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void C(int i, int i2) {
        ((r99) this.b).p(i, i2);
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final TextureView D() {
        return null;
    }

    @Override
    public final ej6 D0() {
        return null;
    }

    @Override
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H0(int i, int i2, CharSequence charSequence, boolean z) {
        s12 s12Var = (s12) this.b;
        if (s12Var.V0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s12Var.V0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                yv3.l(spannableStringBuilder, s12Var.V0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            s12Var.V0().setText(spannableStringBuilder);
            s12Var.V0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override
    public final String I() {
        return null;
    }

    @Override
    public final fg8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final String M0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final void O0(vq0 vq0Var) {
        ep7.f(h41.d0((h41) this.b)).d(vq0Var);
    }

    @Override
    public final int P(ec2 ec2Var) {
        return 0;
    }

    @Override
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final void R0(ij0 ij0Var, hj0 hj0Var) {
        ir4 ir4Var = (ir4) this.b;
        if (ir4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (ir4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            ir4 ir4Var2 = (ir4) this.b;
            bj0 bj0Var = (bj0) ir4Var2.D("androidx.biometric.BiometricFragment");
            if (bj0Var == null) {
                bj0Var = new bj0();
                kd0 kd0Var = new kd0(ir4Var2);
                kd0Var.f(0, bj0Var, "androidx.biometric.BiometricFragment");
                kd0Var.e(true, true);
                ir4Var2.A(true);
                ir4Var2.E();
            }
            hq4 k = bj0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            bj0Var.m0.d = ij0Var;
            int a = kud.a(ij0Var, hj0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && hj0Var == null) {
                bj0Var.m0.e = eie.a();
            } else {
                bj0Var.m0.e = hj0Var;
            }
            boolean R = bj0Var.R();
            mj0 mj0Var = bj0Var.m0;
            if (R) {
                mj0Var.i = bj0Var.q(2131689577);
            } else {
                mj0Var.i = null;
            }
            if (bj0Var.R() && new fj0(new ej0(k, (byte) 0)).a(255) != 0) {
                bj0Var.m0.l = true;
                bj0Var.T();
            } else if (bj0Var.m0.n) {
                bj0Var.l0.postDelayed(new aj0(bj0Var), 600L);
            } else {
                bj0Var.Y();
            }
        }
    }

    @Override
    public final boolean R1(y57 y57Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    @Override
    public final void S0(Object obj) {
        bj0 bj0Var = (bj0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (bj0Var.S()) {
                bj0Var.X(bj0Var.q(2131689614));
            }
            mj0 mj0Var = bj0Var.m0;
            if (!mj0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = mj0Var.b;
                if (executor == null) {
                    executor = new zi0((byte) 1);
                }
                executor.execute(new si0(bj0Var, (byte) 0));
            }
            mj0 mj0Var2 = bj0Var.m0;
            al7 al7Var = mj0Var2.s;
            if (al7Var == null) {
                al7Var = new al7();
                mj0Var2.s = al7Var;
            }
            mj0.f(al7Var, Boolean.FALSE);
        }
    }

    @Override
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        return false;
    }

    public final d63 W0() {
        Context context = (Context) this.b;
        if (context != null) {
            ?? obj = new Object();
            obj.a = aq3.a(xgd.a);
            or5 or5Var = new or5(context);
            obj.b = or5Var;
            obj.c = aq3.a(new rn4(or5Var, new k23(or5Var, (byte) 0), (byte) 12));
            or5 or5Var2 = obj.b;
            obj.d = new us8(or5Var2, (byte) 11);
            az8 a = aq3.a(new vn4(obj.d, aq3.a(new k23(or5Var2, (byte) 1)), (byte) 21));
            obj.e = a;
            w9f w9fVar = new w9f((byte) 25);
            or5 or5Var3 = obj.b;
            uq9 uq9Var = new uq9(or5Var3, a, w9fVar, (byte) 2);
            az8 az8Var = obj.a;
            az8 az8Var2 = obj.c;
            jm2 jm2Var = new jm2(az8Var, az8Var2, uq9Var, a, a, (byte) 4);
            ?? obj2 = new Object();
            obj2.a = or5Var3;
            obj2.b = az8Var2;
            obj2.c = a;
            obj2.d = uq9Var;
            obj2.e = az8Var;
            obj2.f = a;
            obj2.h = a;
            obj.f = aq3.a(new uq9(jm2Var, (Object) obj2, new i1d(az8Var, a, uq9Var, a, (byte) 19), (byte) 9));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }

    @Override
    public final boolean W1(ec2 ec2Var) {
        return false;
    }

    @Override
    public final void X(int i, int i2) {
        ((r99) this.b).q(i, i2);
    }

    public final defpackage.ea3 X0(defpackage.si4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wbd.X0(si4):ea3");
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final ej6 Z0() {
        return null;
    }

    @Override
    public final void a(float f) {
        switch (this.a) {
            case 12:
                return;
            default:
                kg3 kg3Var = (kg3) this.b;
                jg3[] jg3VarArr = kg3Var.f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i != 0 || jg3VarArr[1].getVisibility() == 0) {
                    if (kg3Var.r) {
                        jg3 jg3Var = jg3VarArr[0];
                        jg3Var.setTranslationX((-f) * jg3Var.getMeasuredWidth());
                        jg3VarArr[1].setTranslationX(jg3VarArr[0].getMeasuredWidth() - (f * jg3VarArr[0].getMeasuredWidth()));
                    } else {
                        jg3 jg3Var2 = jg3VarArr[0];
                        jg3Var2.setTranslationX(jg3Var2.getMeasuredWidth() * f);
                        jg3VarArr[1].setTranslationX((f * jg3VarArr[0].getMeasuredWidth()) - jg3VarArr[0].getMeasuredWidth());
                    }
                    if (i == 0) {
                        jg3 jg3Var3 = jg3VarArr[0];
                        jg3VarArr[0] = jg3VarArr[1];
                        jg3VarArr[1] = jg3Var3;
                        jg3Var3.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final CharacterStyle a0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final void b0() {
        ((u33) this.b).d.invalidate();
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        switch (this.a) {
            case 12:
                lo0 lo0Var = ((eo0) this.b).d;
                lo0Var.e0 = i;
                lo0Var.I0(true);
                return;
            default:
                kg3 kg3Var = (kg3) this.b;
                jg3[] jg3VarArr = kg3Var.f;
                if (jg3VarArr[0].f != i) {
                    if (i == kg3Var.e.getFirstTabId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    kg3Var.x = z2;
                    jg3 jg3Var = jg3VarArr[1];
                    jg3Var.f = i;
                    jg3Var.setVisibility(0);
                    kg3Var.p0(true);
                    kg3Var.r = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final void e() {
        byte b = this.a;
    }

    @Override
    public final void g() {
        r63 r63Var = (r63) this.b;
        r63Var.F.g();
        IOException iOException = r63Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    public final void g1() {
        ((nx0) this.b).p0 = false;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final void i() {
        a.t();
        boolean z = g11.a;
        a.q();
        n01.u(((vf1) this.b).n.getParentActivity(), g11.g);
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
    public final boolean j(long j, int i, int i2, int i3, zeb zebVar) {
        l81 l81Var = (l81) this.b;
        if (l81Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= l81Var.b.getChildCount()) {
                    break;
                }
                View childAt = l81Var.b.getChildAt(i4);
                if (childAt instanceof i81) {
                    i81 i81Var = (i81) childAt;
                    if (i81Var.n != null) {
                        for (int i5 = 0; i5 < i81Var.n.size(); i5++) {
                            ArrayList arrayList = ((j81) i81Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = i81Var.n.keyAt(i5);
                                l81Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) i81Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    zebVar.c = imageReceiver;
                                    tg0 tg0Var = l81Var.j0;
                                    if (tg0Var == null) {
                                        tg0Var = new tg0(this, (byte) 24);
                                        l81Var.j0 = tg0Var;
                                    }
                                    zebVar.e = tg0Var;
                                    zebVar.a = i81Var;
                                    zebVar.g = l81Var.fragmentView;
                                    zebVar.h = gl.M(36.0f);
                                    zebVar.i = l81Var.fragmentView.getBottom();
                                    zebVar.b = null;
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
    public final boolean j1(y57 y57Var) {
        return dp1.a(y57Var);
    }

    @Override
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        return false;
    }

    @Override
    public final void k(y57 y57Var) {
        m mVar = ((o) this.b).v0[0];
        if (mVar != null) {
            mVar.b.L0(true);
        }
    }

    @Override
    public final boolean k0(ec2 ec2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(ec2 ec2Var, int i) {
        return false;
    }

    @Override
    public final rob l2() {
        return null;
    }

    public final void m1(ml1 ml1Var) {
        ((nx0) this.b).I0 = ml1Var;
    }

    @Override
    public final void n(int i, int i2) {
        ((r99) this.b).j(i, i2);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        return false;
    }

    public final void o1() {
        ((nx0) this.b).show();
    }

    @Override
    public final void p(int i) {
        gl.d3(new ee2(this, (byte) 3));
    }

    public final void p1(int i, Object obj, ow9 ow9Var) {
        gl2 gl2Var = (gl2) this.b;
        gl2Var.A(i, 3);
        ow9Var.g((p3) obj, gl2Var.a);
        gl2Var.A(i, 4);
    }

    @Override
    public final void q(String str) {
        u8 u8Var = (u8) this.b;
        u8Var.finishFragment(false);
        d44 d44Var = u8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) d44Var.b;
        String str2 = LaunchActivity.C1;
        hd hdVar = new hd(3, null, launchActivity);
        hdVar.j0 = false;
        hdVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new vw3(hdVar, (u8) d44Var.c, (byte) 13));
    }

    @Override
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        ((z82) this.b).h0(f);
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(ec2Var.getContext(), str);
    }

    @Override
    public final void v0(float f, int i) {
        z82 z82Var = (z82) this.b;
        z82Var.c.setLayerType(0, null);
        if (f == 0.0f && !z82Var.P) {
            z82Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                z82Var.F.setFocusableInTouchMode(false);
            }
        }
        ep7.e().k(ep7.k1, 512);
    }

    @Override
    public final Paint.FontMetricsInt w() {
        return ((s12) this.b).B2.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final boolean w0(ec2 ec2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final void x(long j, int i, v78 v78Var) {
        l81 l81Var = (l81) this.b;
        if (l81Var.b == null) {
            v78Var.run();
        }
        l81Var.b.post(v78Var);
    }

    @Override
    public final void x0(int i, int i2) {
        ((r99) this.b).n(i, i2, null);
    }

    public final synchronized void x1() {
        q7b q7bVar = (q7b) this.b;
        ReentrantLock reentrantLock = q7bVar.a;
        reentrantLock.lock();
        q7bVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((ew1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    private final void d1() {
    }

    private final void e1() {
    }

    @Override
    public final void L0() {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    private final void b1(float f) {
    }

    @Override
    public final void A(ec2 ec2Var) {
    }

    @Override
    public final void C0(ec2 ec2Var) {
    }

    @Override
    public final void F0(boolean z) {
    }

    @Override
    public final void G(ec2 ec2Var) {
    }

    @Override
    public final void G1(ec2 ec2Var) {
    }

    @Override
    public final void I1(ec2 ec2Var) {
    }

    @Override
    public final void J(y57 y57Var) {
    }

    @Override
    public final void J0(ec2 ec2Var) {
    }

    @Override
    public final void N0(ec2 ec2Var) {
    }

    @Override
    public final void N1(ec2 ec2Var) {
    }

    @Override
    public final void O(ec2 ec2Var) {
    }

    @Override
    public final void Q(ec2 ec2Var) {
    }

    @Override
    public final void T(y57 y57Var) {
    }

    @Override
    public final void T0(String str) {
    }

    @Override
    public final void U0(ec2 ec2Var) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(ec2 ec2Var) {
    }

    @Override
    public final void a1(ec2 ec2Var) {
    }

    @Override
    public final void d0(y57 y57Var) {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void e2(ec2 ec2Var) {
    }

    @Override
    public final void f(boolean z) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(ec2 ec2Var) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void j0(ec2 ec2Var) {
    }

    @Override
    public final void l(ec2 ec2Var) {
    }

    @Override
    public final void m2(ec2 ec2Var) {
    }

    @Override
    public final void n1(v57 v57Var) {
    }

    @Override
    public final void p0(oj7 oj7Var) {
    }

    @Override
    public final void t0(boolean z) {
    }

    @Override
    public final void v1(ec2 ec2Var) {
    }

    @Override
    public final void A0(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(ec2 ec2Var, q58 q58Var) {
    }

    @Override
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ec2 ec2Var, int i) {
    }

    @Override
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void q1(ec2 ec2Var, int i) {
    }

    @Override
    public final void u0(ec2 ec2Var, long j) {
    }

    @Override
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
    }

    @Override
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void f1(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void n0(ec2 ec2Var, int i, int i2) {
    }

    @Override
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void s(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void v(ec2 ec2Var, float f, float f2) {
    }

    public wbd(Context context) {
        String e2;
        this.a = (byte) 0;
        q7b a = q7b.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(q7b.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public wbd(gl2 gl2Var) {
        this.a = (byte) 22;
        Charset charset = ps5.a;
        this.b = gl2Var;
        gl2Var.a = this;
    }

    public wbd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wbd(LaunchActivity launchActivity, Executor executor, ovd ovdVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            kr5.i("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            ir4 u = launchActivity.u();
            mj0 mj0Var = (mj0) new us8(launchActivity).n(mj0.class);
            this.b = u;
            mj0Var.b = executor;
            mj0Var.c = ovdVar;
        } else {
            kr5.i("Executor must not be null.");
            throw null;
        }
    }

    public wbd(Context context, kqb kqbVar) {
        this.a = (byte) 13;
        nx0 nx0Var = new nx0(1, kqbVar, context, false);
        this.b = nx0Var;
        nx0Var.J();
    }

    @Override
    public final void W(ec2 ec2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(ec2 ec2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(ec2 ec2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
