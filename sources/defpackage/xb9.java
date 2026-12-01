package defpackage;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
public final class xb9 implements ulc, yj9, cn9, sk9, m94, fkc, h0a, k3a, nq5, OnCompleteListener, ex4, e9, ya8, ie9, OnSuccessListener, r9 {
    public final byte a;
    public Object b;

    public xb9(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                return;
            default:
                this.b = new HashSet();
                return;
        }
    }

    @Override
    public final hx5 A(View view) {
        return hx5.K((nl9) this.b, view);
    }

    @Override
    public final void B() {
        ((m94) this.b).B();
    }

    @Override
    public final int D() {
        return ((gc9) this.b).F();
    }

    @Override
    public final void E() {
        nl9 nl9Var = (nl9) this.b;
        nl9Var.D0();
        ij3 ij3Var = nl9Var.z0;
        if (ij3Var == null) {
            return;
        }
        ij3Var.setLocked(nl9Var.i0());
    }

    @Override
    public final void E1() {
        switch (this.a) {
            case 3:
                ym9 ym9Var = ((pj9) this.b).P;
                if (ym9Var != null) {
                    en9 en9Var = ym9Var.a;
                    rl9 rl9Var = en9Var.R3;
                    if (rl9Var != null) {
                        rl9Var.g();
                    }
                    en9Var.p3.onContentChanged();
                    return;
                }
                return;
            default:
                xm9 xm9Var = ((bo9) this.b).O;
                if (xm9Var != null) {
                    en9 en9Var2 = xm9Var.a;
                    rl9 rl9Var2 = en9Var2.R3;
                    if (rl9Var2 != null) {
                        rl9Var2.g();
                    }
                    en9Var2.p3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void F(bn9 bn9Var, View view) {
        nl9 nl9Var = (nl9) this.b;
        hx5 K = hx5.K(nl9Var, view);
        K.b0 = true;
        nl9Var.y0 = rn9.c(K, nl9Var, nl9Var.getParentActivity(), nl9Var.getResourceProvider(), bn9Var, false);
    }

    @Override
    public final boolean F1(int i) {
        if (i == ((cja) this.b).r) {
            return true;
        }
        return false;
    }

    public final void G(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final fl6 G0() {
        return null;
    }

    @Override
    public final boolean H(tk9 tk9Var) {
        return false;
    }

    @Override
    public final brb H0() {
        switch (this.a) {
            case 3:
                ym9 ym9Var = ((pj9) this.b).P;
                if (ym9Var == null) {
                    return null;
                }
                return ym9Var.a.getTextSelectionHelper();
            default:
                xm9 xm9Var = ((bo9) this.b).O;
                if (xm9Var == null) {
                    return null;
                }
                return xm9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final Object J(aj9 aj9Var) {
        jx9 jx9Var = (jx9) this.b;
        jx9Var.a = aj9Var;
        return jx9Var;
    }

    public final void K(int i, Object obj, gle gleVar) {
        i6e i6eVar = (i6e) this.b;
        i6eVar.m(i, 3);
        gleVar.c((x1e) obj, i6eVar.a);
        i6eVar.m(i, 4);
    }

    public final void M(int i, Object obj, gle gleVar) {
        x1e x1eVar = (x1e) obj;
        i6e i6eVar = (i6e) this.b;
        i6eVar.o((i << 3) | 2);
        i6eVar.o(x1eVar.b(gleVar));
        gleVar.c(x1eVar, i6eVar.a);
    }

    @Override
    public final int N() {
        gc9 gc9Var = (gc9) this.b;
        return gc9Var.n - gc9Var.B();
    }

    @Override
    public final void O0(CharSequence charSequence) {
        switch (this.a) {
            case 3:
                ym9 ym9Var = ((pj9) this.b).P;
                if (ym9Var != null && charSequence != null && charSequence.length() > 0) {
                    ym9Var.a.A4(charSequence.toString());
                    return;
                }
                return;
            default:
                xm9 xm9Var = ((bo9) this.b).O;
                if (xm9Var != null && charSequence != null && charSequence.length() > 0) {
                    xm9Var.a.A4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final void P(CharSequence charSequence) {
        mm9 mm9Var = ((nq9) this.b).F;
        if (mm9Var != null && charSequence != null && charSequence.length() > 0) {
            mm9Var.a.A4(charSequence.toString());
        }
    }

    @Override
    public final void T(Editable editable) {
        nq9 nq9Var = (nq9) this.b;
        xk0 xk0Var = nq9Var.a;
        if (xk0Var != null) {
            xk0Var.s = true;
            xk0Var.r = nq9Var.r.r2;
        }
        nq9Var.w();
        mm9 mm9Var = nq9Var.F;
        if (mm9Var != null && nq9Var.a != null) {
            mm9Var.a();
        }
    }

    @Override
    public final View X(int i) {
        return ((gc9) this.b).q(i);
    }

    @Override
    public final boolean Y(boolean z) {
        return false;
    }

    @Override
    public final arb Y0() {
        switch (this.a) {
            case 3:
                return (pj9) this.b;
            default:
                return (bo9) this.b;
        }
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        nl9 nl9Var = (nl9) this.b;
        FrameLayout frameLayout = nl9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        nl9Var.y0(z, true);
        return z;
    }

    @Override
    public final int a0(View view) {
        return gc9.v(view) + ((ViewGroup.MarginLayoutParams) ((hc9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        udd uddVar = new udd((TaskCompletionSource) obj2);
        red redVar = (red) ((xdd) obj).k();
        Parcel e = redVar.e();
        int i = ced.a;
        e.writeStrongBinder(uddVar);
        ced.c(e, (sh0) this.b);
        redVar.f(e, 1);
    }

    @Override
    public final void b(ar9 ar9Var, String str) {
        nl9 nl9Var = (nl9) this.b;
        q2c q2cVar = nl9Var.A0;
        if (q2cVar == null) {
            q2cVar = new q2c(new cg9(this, (byte) 3), nl9Var.getResourceProvider());
            nl9Var.A0 = q2cVar;
        }
        q2cVar.e(ar9Var, str);
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        o69 y;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (y = imageReceiver.y()) != null && !zArr[0]) {
            y.I(0, false, false);
            gl.d3(new nl1(y, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final void c(int i) {
        ((nl9) this.b).p0(74, i);
    }

    @Override
    public final x6c c0(int i, int i2) {
        x6c c0 = ((m94) this.b).c0(i, i2);
        if (i2 != 1) {
            return c0;
        }
        return new xq4(c0);
    }

    @Override
    public final void d() {
        int i;
        nl9 nl9Var = (nl9) this.b;
        sm9 sm9Var = nl9Var.Q.v3;
        if (sm9Var != null && sm9Var.w() && nl9Var.Q.K4()) {
            i = 1;
        } else {
            i = 0;
        }
        nl9Var.B0(i, true);
        nl9Var.C0();
        nl9Var.A0();
    }

    @Override
    public final xk0 d1() {
        switch (this.a) {
            case 3:
                return ((pj9) this.b).a;
            default:
                return ((bo9) this.b).a;
        }
    }

    @Override
    public final void e(tk9 tk9Var) {
        switch (this.a) {
            case 3:
                ym9 ym9Var = ((pj9) this.b).P;
                if (ym9Var != null) {
                    en9 en9Var = ym9Var.a;
                    en9Var.o4(tk9Var);
                    en9Var.p3.g(tk9Var, true);
                    return;
                }
                return;
            case 4:
            default:
                mm9 mm9Var = ((nq9) this.b).F;
                if (mm9Var != null) {
                    en9 en9Var2 = mm9Var.a;
                    en9Var2.o4(tk9Var);
                    en9Var2.p3.g(tk9Var, true);
                    return;
                }
                return;
            case 5:
                xm9 xm9Var = ((bo9) this.b).O;
                if (xm9Var != null) {
                    en9 en9Var3 = xm9Var.a;
                    en9Var3.o4(tk9Var);
                    en9Var3.p3.g(tk9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final void f() {
        nl9 nl9Var = (nl9) this.b;
        nl9Var.J0 = nl9Var.L0;
        nl9Var.y0(false, false);
        nl9Var.B0(2, true);
    }

    @Override
    public final void f0(q3a q3aVar) {
        ((m94) this.b).f0(q3aVar);
    }

    @Override
    public final boolean g1() {
        switch (this.a) {
            case 3:
                ym9 ym9Var = ((pj9) this.b).P;
                if (ym9Var == null || !ym9Var.a.b5()) {
                    return false;
                }
                return true;
            default:
                xm9 xm9Var = ((bo9) this.b).O;
                if (xm9Var == null || !xm9Var.a.b5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        jhc jhcVar;
        xra xraVar = (xra) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(xraVar.s)) {
                sb.append(xraVar.s);
            }
            wra wraVar = xraVar.r;
            if (wraVar != null && (jhcVar = wraVar.e) != null) {
                CharSequence charSequence = (CharSequence) jhcVar.g(0, Integer.valueOf(xraVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) xraVar.r.e.g(-1, Integer.valueOf(xraVar.r.b()));
                CharSequence charSequence3 = (CharSequence) xraVar.r.e.g(1, Integer.valueOf(xraVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            zd4.g(th, true);
            return xraVar.s;
        }
    }

    @Override
    public final boolean h() {
        nq9 nq9Var = (nq9) this.b;
        mm9 mm9Var = nq9Var.F;
        if (mm9Var != null && nq9Var.a != null) {
            return mm9Var.a.b5();
        }
        return false;
    }

    public final void i(zd9 zd9Var) {
        for (int i = 0; i < zd9Var.d; i++) {
            ((HashSet) this.b).add(new bea(((Integer) zd9Var.get(i)).intValue()));
        }
    }

    @Override
    public final int j0() {
        wra wraVar = ((xra) this.b).r;
        if (wraVar == null) {
            return 0;
        }
        int[] iArr = wraVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * wraVar.d;
        }
        return wraVar.a() - wraVar.b();
    }

    @Override
    public final void j2() {
        switch (this.a) {
            case 3:
                ym9 ym9Var = ((pj9) this.b).P;
                if (ym9Var != null) {
                    ym9Var.a.c4();
                    return;
                }
                return;
            default:
                xm9 xm9Var = ((bo9) this.b).O;
                if (xm9Var != null) {
                    xm9Var.a.c4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = drd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            drd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final void l(xk0 xk0Var) {
        nl9 nl9Var = (nl9) this.b;
        if (xk0Var != null && (xk0Var.b instanceof TL_iv.pageBlockMap) && gl.I1(nl9Var)) {
            j22 j22Var = new j22(nl9Var.getParentActivity(), nl9Var, false, false, false, nl9Var.getResourceProvider());
            j22Var.d3 = new gpf((byte) 24);
            j22Var.Q0 = true;
            j22Var.B2.setVisibility(8);
            j22Var.v4 = new u88(nl9Var, xk0Var, j22Var, (byte) 6);
            j22Var.v0();
            j22Var.show();
        }
    }

    @Override
    public final void m(int i, int i2) {
        rl9 rl9Var;
        nq9 nq9Var = (nq9) this.b;
        mm9 mm9Var = nq9Var.F;
        if (mm9Var != null && nq9Var.a != null && (rl9Var = mm9Var.a.R3) != null) {
            rl9Var.f(i, i2);
        }
    }

    @Override
    public final void n(boolean z, float f) {
        int[] iArr;
        int round;
        xra xraVar = (xra) this.b;
        wra wraVar = xraVar.r;
        if (wraVar != null && xraVar.n != null) {
            if (wraVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), xraVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), xraVar.r.c.length - 1, 0);
                int[] iArr2 = xraVar.r.c;
                round = Math.round(gl.V1(Math.round(((float) (length - Math.floor(length))) * xraVar.r.d) / xraVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((xraVar.r.a() - xraVar.r.b()) * f) + wraVar.b());
            }
            int i = xraVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = xraVar.f;
            if (i2 != round) {
                if (xraVar.c(i2) != xraVar.c(round)) {
                    gl.X3(xraVar.e);
                }
                xraVar.f = round;
                xraVar.e(round, true);
                phc phcVar = xraVar.n;
                if (phcVar != null) {
                    phcVar.a(Integer.valueOf(xraVar.f));
                }
            }
        }
    }

    @Override
    public final void o(int i) {
        cja cjaVar = (cja) this.b;
        fja fjaVar = cjaVar.L;
        cjaVar.s = i;
        if (cjaVar.w != i) {
            cjaVar.d.clear();
        }
        int i2 = cjaVar.K;
        if (cjaVar.b() == 0 && !cjaVar.e.e() && !cjaVar.J) {
            fjaVar.H1.e(false, true);
        } else {
            fjaVar.o2.b(i2);
        }
        cjaVar.f();
        int i3 = fja.P2;
        fjaVar.y0(true);
    }

    @Override
    public final void onComplete(Task task) {
        jb1 jb1Var = (jb1) this.b;
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                jb1Var.m(null);
                return;
            } else {
                jb1Var.resumeWith(task.getResult());
                return;
            }
        }
        jb1Var.resumeWith(new yi9(exception));
    }

    @Override
    public final void onContentChanged() {
        nl9 nl9Var = (nl9) this.b;
        if (nl9Var.z0 != null) {
            boolean o3 = nl9Var.Q.o3();
            nl9Var.M0 = o3;
            nl9Var.z0.h(o3);
            nl9Var.z0.invalidate();
        }
        ij3 ij3Var = nl9Var.z0;
        if (ij3Var != null) {
            ij3Var.setLocked(nl9Var.i0());
        }
        Runnable runnable = nl9Var.N0;
        gl.r(runnable);
        gl.e3(runnable, 1000L);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((pvb) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        pvb pvbVar = (pvb) this.b;
        Scroller scroller = pvbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            pvbVar.c.fling((int) pvbVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) pvbVar.Y1, 0, Integer.MAX_VALUE);
            pvbVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        pvb pvbVar = (pvb) this.b;
        Scroller scroller = pvbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        pvbVar.Z1 = Utilities.i(pvbVar.Z1 + f, pvbVar.Y1, 0.0f);
        pvbVar.W0();
        pvbVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        fod fodVar = (fod) this.b;
        fodVar.h = (bfa) obj;
        ha1 ha1Var = fodVar.g;
        if (ha1Var != null) {
            ha1Var.a();
        }
    }

    @Override
    public final void p() {
        switch (this.a) {
            case 3:
                pj9 pj9Var = (pj9) this.b;
                ym9 ym9Var = pj9Var.P;
                if (ym9Var != null) {
                    ym9Var.a.Z3(pj9Var.a);
                    return;
                }
                return;
            default:
                bo9 bo9Var = (bo9) this.b;
                xm9 xm9Var = bo9Var.O;
                if (xm9Var != null) {
                    xm9Var.a.Z3(bo9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean r() {
        if (((b3a) this.b).W.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void r1(int i, int i2) {
        rl9 rl9Var;
        rl9 rl9Var2;
        switch (this.a) {
            case 3:
                ym9 ym9Var = ((pj9) this.b).P;
                if (ym9Var != null && (rl9Var = ym9Var.a.R3) != null) {
                    rl9Var.f(i, i2);
                    return;
                }
                return;
            default:
                xm9 xm9Var = ((bo9) this.b).O;
                if (xm9Var != null && (rl9Var2 = xm9Var.a.R3) != null) {
                    rl9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final void s(boolean z, float[] fArr) {
        ((b3a) this.b).W.d(z, fArr);
    }

    @Override
    public final int t(View view) {
        return gc9.y(view) - ((ViewGroup.MarginLayoutParams) ((hc9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void u(tk9 tk9Var, int i, int i2) {
        mm9 mm9Var;
        brb textSelectionHelper;
        nq9 nq9Var = (nq9) this.b;
        if (!nq9Var.H && i != i2 && (mm9Var = nq9Var.F) != null && (textSelectionHelper = mm9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != nq9Var) {
                nq9Var.post(new tz0(this, tk9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final void v(dn9 dn9Var, View view) {
        nl9 nl9Var = (nl9) this.b;
        hx5 K = hx5.K(nl9Var, view);
        K.b0 = true;
        nl9Var.getParentActivity();
        nl9Var.getResourceProvider();
        nl9Var.y0 = rn9.b(K, nl9Var, dn9Var, false);
    }

    @Override
    public final void w() {
        nl9 nl9Var = (nl9) this.b;
        int i = 0;
        nl9Var.y0(false, true);
        int i2 = nl9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        nl9Var.B0(i, true);
    }

    public final void y(ds9 ds9Var) {
        q2c q2cVar = (q2c) this.b;
        q2cVar.b = ds9Var;
        Iterator it = ((LinkedList) q2cVar.c).iterator();
        while (it.hasNext()) {
            ((jcd) it.next()).b();
        }
        ((LinkedList) q2cVar.c).clear();
    }

    @Override
    public final boolean z(tk9 tk9Var) {
        return false;
    }

    public xb9(wdd wddVar, sh0 sh0Var) {
        this.a = (byte) 25;
        this.b = sh0Var;
    }

    @Override
    public final void C() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void x() {
    }

    public xb9(i6e i6eVar) {
        this.a = (byte) 29;
        Charset charset = nde.a;
        this.b = i6eVar;
        i6eVar.a = this;
    }

    public xb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xb9(ArrayList arrayList) {
        this.a = (byte) 14;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void W(tk9 tk9Var) {
    }

    @Override
    public final void a2(ArrayList arrayList) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void q(int i) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    @Override
    public final void g(tk9 tk9Var, boolean z) {
    }
}
