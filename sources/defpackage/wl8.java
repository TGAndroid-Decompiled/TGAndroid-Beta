package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;
public final class wl8 implements h31, im0, q45, mpc, dn9, hq9, xn9, oa4, xnc, o3a, q6a, bt5, OnCompleteListener, sy4, g9 {
    public final byte a;
    public Object b;

    public wl8(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new HashSet();
                return;
            default:
                this.b = new xu9((byte) 22);
                return;
        }
    }

    @Override
    public final void A() {
        ((oa4) this.b).A();
    }

    @Override
    public final int B() {
        tf9 tf9Var = (tf9) this.b;
        return tf9Var.n - tf9Var.B();
    }

    @Override
    public final void C(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        ((xl8) this.b).g(false, s21Var, t21Var, dxVar);
    }

    @Override
    public final int C0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        wm0 wm0Var = profileActivity.a6;
        return vo2.f(profileActivity.m2(), 352321535, wm0Var.a(wm0Var.d));
    }

    @Override
    public final wz5 D(View view) {
        return wz5.K((so9) this.b, view);
    }

    @Override
    public final boolean D1(int i) {
        if (i == ((kma) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean E(yn9 yn9Var) {
        return false;
    }

    @Override
    public final wn6 E0() {
        return null;
    }

    @Override
    public final int E1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        wm0 wm0Var = profileActivity.a6;
        return nwb.r1(profileActivity.m2(), wm0Var.a(wm0Var.b));
    }

    @Override
    public final void F() {
        so9 so9Var = (so9) this.b;
        so9Var.E0();
        lk3 lk3Var = so9Var.z0;
        if (lk3Var == null) {
            return;
        }
        lk3Var.setLocked(so9Var.j0());
    }

    @Override
    public final pub F0() {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var == null) {
                    return null;
                }
                return dq9Var.a.getTextSelectionHelper();
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var == null) {
                    return null;
                }
                return cq9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final float G0() {
        return -1.0f;
    }

    @Override
    public final void H(gq9 gq9Var, View view) {
        so9 so9Var = (so9) this.b;
        wz5 K = wz5.K(so9Var, view);
        K.h0 = true;
        so9Var.y0 = wq9.c(K, so9Var, so9Var.getParentActivity(), so9Var.getResourceProvider(), gq9Var, false);
    }

    @Override
    public final View I(int i) {
        return ((tf9) this.b).q(i);
    }

    @Override
    public final float I0() {
        return -1.0f;
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        s09 s09Var = (s09) this.b;
        RectF rectF = s09Var.q;
        r45 r45Var = s09Var.h;
        if (s09Var.b == null) {
            return;
        }
        r45Var.b.set(s09Var.f);
        rectF.set(f, f2, f3, f4);
        r45Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override
    public final void L(CharSequence charSequence) {
        rp9 rp9Var = ((rt9) this.b).F;
        if (rp9Var != null && charSequence != null && charSequence.length() > 0) {
            rp9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null && charSequence != null && charSequence.length() > 0) {
                    dq9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null && charSequence != null && charSequence.length() > 0) {
                    cq9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final int M(View view) {
        return tf9.v(view) + ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).bottomMargin;
    }

    public final void N(mh9 mh9Var) {
        for (int i = 0; i < mh9Var.d; i++) {
            ((HashSet) this.b).add(new hha(((Integer) mh9Var.get(i)).intValue()));
        }
    }

    public final defpackage.xo3 O(defpackage.jj2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl8.O(jj2):xo3");
    }

    public final void P(kv9 kv9Var) {
        d6c d6cVar = (d6c) this.b;
        d6cVar.b = kv9Var;
        Iterator it = ((LinkedList) d6cVar.c).iterator();
        while (it.hasNext()) {
            ((zfd) it.next()).b();
        }
        ((LinkedList) d6cVar.c).clear();
    }

    @Override
    public final void Q(Editable editable) {
        rt9 rt9Var = (rt9) this.b;
        vl0 vl0Var = rt9Var.a;
        if (vl0Var != null) {
            vl0Var.s = true;
            vl0Var.r = rt9Var.r.r2;
        }
        rt9Var.w();
        rp9 rp9Var = rt9Var.F;
        if (rp9Var != null && rt9Var.a != null) {
            rp9Var.a();
        }
    }

    public final void R(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final oub T0() {
        switch (this.a) {
            case 9:
                return (um9) this.b;
            default:
                return (gr9) this.b;
        }
    }

    @Override
    public final int U() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        wm0 wm0Var = profileActivity.a6;
        return vo2.f(profileActivity.m2(), 553648127, wm0Var.a(wm0Var.c));
    }

    @Override
    public final boolean V(boolean z) {
        return false;
    }

    @Override
    public final vl0 Y0() {
        switch (this.a) {
            case 9:
                return ((um9) this.b).a;
            default:
                return ((gr9) this.b).a;
        }
    }

    @Override
    public final wn6 Z0() {
        return null;
    }

    @Override
    public final int Z1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        wm0 wm0Var = profileActivity.a6;
        return nwb.r1(profileActivity.m2(), wm0Var.a(wm0Var.e));
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        so9 so9Var = (so9) this.b;
        FrameLayout frameLayout = so9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        so9Var.z0(z, true);
        return z;
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ia9 y;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (y = imageReceiver.y()) != null && !zArr[0]) {
            y.J(0, false, false);
            bm.f3(new lm1(y, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final void b(fu9 fu9Var, String str) {
        so9 so9Var = (so9) this.b;
        d6c d6cVar = so9Var.A0;
        if (d6cVar == null) {
            d6cVar = new d6c(new qj9(this, (byte) 3), so9Var.getResourceProvider());
            so9Var.A0 = d6cVar;
        }
        d6cVar.e(fu9Var, str);
    }

    @Override
    public final void c(i31 i31Var, s21 s21Var, ct0 ct0Var, s62 s62Var) {
        ((xl8) this.b).g(true, s21Var, ct0Var, s62Var);
    }

    @Override
    public final void d(yn9 yn9Var) {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null) {
                    jq9 jq9Var = dq9Var.a;
                    jq9Var.p4(yn9Var);
                    jq9Var.q3.m(yn9Var, true);
                    return;
                }
                return;
            case 10:
            default:
                rp9 rp9Var = ((rt9) this.b).F;
                if (rp9Var != null) {
                    jq9 jq9Var2 = rp9Var.a;
                    jq9Var2.p4(yn9Var);
                    jq9Var2.q3.m(yn9Var, true);
                    return;
                }
                return;
            case 11:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null) {
                    jq9 jq9Var3 = cq9Var.a;
                    jq9Var3.p4(yn9Var);
                    jq9Var3.q3.m(yn9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean d1() {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var == null || !dq9Var.a.c5()) {
                    return false;
                }
                return true;
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var == null || !cq9Var.a.c5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void e(int i) {
        ((so9) this.b).q0(74, i);
    }

    @Override
    public final int f(View view) {
        return tf9.y(view) - ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void g() {
        int i;
        so9 so9Var = (so9) this.b;
        xp9 xp9Var = so9Var.Q.w3;
        if (xp9Var != null && xp9Var.w() && so9Var.Q.L4()) {
            i = 1;
        } else {
            i = 0;
        }
        so9Var.C0(i, true);
        so9Var.D0();
        so9Var.B0();
    }

    @Override
    public final void g2() {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null) {
                    dq9Var.a.d4();
                    return;
                }
                return;
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null) {
                    cq9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        alc alcVar;
        mva mvaVar = (mva) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(mvaVar.s)) {
                sb.append(mvaVar.s);
            }
            lva lvaVar = mvaVar.r;
            if (lvaVar != null && (alcVar = lvaVar.e) != null) {
                CharSequence charSequence = (CharSequence) alcVar.g(0, Integer.valueOf(mvaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) mvaVar.r.e.g(-1, Integer.valueOf(mvaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) mvaVar.r.e.g(1, Integer.valueOf(mvaVar.r.a()));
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
            mf4.g(th, true);
            return mvaVar.s;
        }
    }

    @Override
    public final boolean h() {
        rt9 rt9Var = (rt9) this.b;
        rp9 rp9Var = rt9Var.F;
        if (rp9Var != null && rt9Var.a != null) {
            return rp9Var.a.c5();
        }
        return false;
    }

    @Override
    public final int i0() {
        lva lvaVar = ((mva) this.b).r;
        if (lvaVar == null) {
            return 0;
        }
        int[] iArr = lvaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * lvaVar.d;
        }
        return lvaVar.a() - lvaVar.b();
    }

    @Override
    public final void j() {
        so9 so9Var = (so9) this.b;
        so9Var.J0 = so9Var.L0;
        so9Var.z0(false, false);
        so9Var.C0(2, true);
    }

    @Override
    public final void k(int i, int i2) {
        wo9 wo9Var;
        rt9 rt9Var = (rt9) this.b;
        rp9 rp9Var = rt9Var.F;
        if (rp9Var != null && rt9Var.a != null && (wo9Var = rp9Var.a.S3) != null) {
            wo9Var.f(i, i2);
        }
    }

    @Override
    public final void k1(int i, int i2) {
        wo9 wo9Var;
        wo9 wo9Var2;
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null && (wo9Var = dq9Var.a.S3) != null) {
                    wo9Var.f(i, i2);
                    return;
                }
                return;
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null && (wo9Var2 = cq9Var.a.S3) != null) {
                    wo9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean l() {
        if (((h6a) this.b).W.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final jac m0(int i, int i2) {
        jac m0 = ((oa4) this.b).m0(i, i2);
        if (i2 != 1) {
            return m0;
        }
        return new is4(m0);
    }

    @Override
    public final void n(boolean z, float f) {
        int[] iArr;
        int round;
        mva mvaVar = (mva) this.b;
        lva lvaVar = mvaVar.r;
        if (lvaVar != null && mvaVar.n != null) {
            if (lvaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), mvaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), mvaVar.r.c.length - 1, 0);
                int[] iArr2 = mvaVar.r.c;
                round = Math.round(bm.X1(Math.round(((float) (length - Math.floor(length))) * mvaVar.r.d) / mvaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((mvaVar.r.a() - mvaVar.r.b()) * f) + lvaVar.b());
            }
            int i = mvaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = mvaVar.f;
            if (i2 != round) {
                if (mvaVar.c(i2) != mvaVar.c(round)) {
                    bm.Z3(mvaVar.e);
                }
                mvaVar.f = round;
                mvaVar.e(round, true);
                glc glcVar = mvaVar.n;
                if (glcVar != null) {
                    glcVar.a(Integer.valueOf(mvaVar.f));
                }
            }
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 9:
                um9 um9Var = (um9) this.b;
                dq9 dq9Var = um9Var.P;
                if (dq9Var != null) {
                    dq9Var.a.a4(um9Var.a);
                    return;
                }
                return;
            default:
                gr9 gr9Var = (gr9) this.b;
                cq9 cq9Var = gr9Var.O;
                if (cq9Var != null) {
                    cq9Var.a.a4(gr9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        gc1 gc1Var = (gc1) this.b;
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                gc1Var.m(null);
                return;
            } else {
                gc1Var.resumeWith(task.getResult());
                return;
            }
        }
        gc1Var.resumeWith(new cm9(exception));
    }

    @Override
    public final void onContentChanged() {
        so9 so9Var = (so9) this.b;
        if (so9Var.z0 != null) {
            boolean p3 = so9Var.Q.p3();
            so9Var.M0 = p3;
            so9Var.z0.h(p3);
            so9Var.z0.invalidate();
        }
        lk3 lk3Var = so9Var.z0;
        if (lk3Var != null) {
            lk3Var.setLocked(so9Var.j0());
        }
        Runnable runnable = so9Var.N0;
        bm.r(runnable);
        bm.g3(runnable, 1000L);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((dzb) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        dzb dzbVar = (dzb) this.b;
        Scroller scroller = dzbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            dzbVar.c.fling((int) dzbVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) dzbVar.Y1, 0, Integer.MAX_VALUE);
            dzbVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        dzb dzbVar = (dzb) this.b;
        Scroller scroller = dzbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        dzbVar.Z1 = Utilities.i(dzbVar.Z1 + f, dzbVar.Y1, 0.0f);
        dzbVar.X0();
        dzbVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void p(int i) {
        kma kmaVar = (kma) this.b;
        nma nmaVar = kmaVar.L;
        kmaVar.s = i;
        if (kmaVar.w != i) {
            kmaVar.d.clear();
        }
        int i2 = kmaVar.K;
        if (kmaVar.b() == 0 && !kmaVar.e.e() && !kmaVar.J) {
            nmaVar.H1.e(false, true);
        } else {
            nmaVar.o2.b(i2);
        }
        kmaVar.f();
        int i3 = nma.P2;
        nmaVar.y0(true);
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final float q1() {
        return 0.0f;
    }

    @Override
    public final void r(boolean z, float[] fArr) {
        ((h6a) this.b).W.d(z, fArr);
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final void s(vl0 vl0Var) {
        so9 so9Var = (so9) this.b;
        if (vl0Var != null && (vl0Var.b instanceof TL_iv.pageBlockMap) && bm.K1(so9Var)) {
            f32 f32Var = new f32(so9Var.getParentActivity(), so9Var, false, false, false, so9Var.getResourceProvider());
            f32Var.d3 = new xsf((byte) 24);
            f32Var.Q0 = true;
            f32Var.B2.setVisibility(8);
            f32Var.v4 = new ic8(so9Var, vl0Var, f32Var, (byte) 6);
            f32Var.v0();
            f32Var.show();
        }
    }

    @Override
    public final void t(yn9 yn9Var, int i, int i2) {
        rp9 rp9Var;
        pub textSelectionHelper;
        rt9 rt9Var = (rt9) this.b;
        if (!rt9Var.H && i != i2 && (rp9Var = rt9Var.F) != null && (textSelectionHelper = rp9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != rt9Var) {
                rt9Var.post(new q01(this, yn9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final void v(iq9 iq9Var, View view) {
        so9 so9Var = (so9) this.b;
        wz5 K = wz5.K(so9Var, view);
        K.h0 = true;
        so9Var.getParentActivity();
        so9Var.getResourceProvider();
        so9Var.y0 = wq9.b(K, so9Var, iq9Var, false);
    }

    @Override
    public final int x() {
        return ((tf9) this.b).F();
    }

    @Override
    public final void x0(w6a w6aVar) {
        ((oa4) this.b).x0(w6aVar);
    }

    @Override
    public final boolean y(yn9 yn9Var) {
        return false;
    }

    @Override
    public final void z() {
        so9 so9Var = (so9) this.b;
        int i = 0;
        so9Var.z0(false, true);
        int i2 = so9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        so9Var.C0(i, true);
    }

    @Override
    public final void z1() {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null) {
                    jq9 jq9Var = dq9Var.a;
                    wo9 wo9Var = jq9Var.S3;
                    if (wo9Var != null) {
                        wo9Var.g();
                    }
                    jq9Var.q3.onContentChanged();
                    return;
                }
                return;
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null) {
                    jq9 jq9Var2 = cq9Var.a;
                    wo9 wo9Var2 = jq9Var2.S3;
                    if (wo9Var2 != null) {
                        wo9Var2.g();
                    }
                    jq9Var2.q3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void G() {
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void T(yn9 yn9Var) {
    }

    @Override
    public final void Y1(ArrayList arrayList) {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void u(int i) {
    }

    @Override
    public final void w() {
    }

    public wl8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wl8(byte b, boolean z) {
        this.a = b;
    }

    public wl8(ArrayList arrayList) {
        this.a = (byte) 20;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void m(yn9 yn9Var, boolean z) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
