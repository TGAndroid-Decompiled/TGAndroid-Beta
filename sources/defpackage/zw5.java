package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class zw5 extends fjf implements ss7 {
    public final bm6 M1;
    public final yw5 N1;
    public final je O1;
    public final b32 P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public int U1;
    public int V1;
    public AnimatorSet W1;
    public final ArrayList X1;
    public final bm6 Y1;
    public boolean Z1;
    public float a2;
    public ValueAnimator b2;
    public sg5 c2;
    public int d2;
    public gg5 e2;
    public et3 f2;
    public ArrayList g2;
    public int h2;
    public final float i2;
    public final e j2;
    public final i6 k2;
    public int l2;
    public final ds4 m2;
    public int n2;
    public final long o2;
    public boolean p2;
    public float q2;
    public boolean r2;
    public kxb s2;

    public zw5(Context context, int i, bm6 bm6Var, long j, e eVar, wue wueVar) {
        super(i, wueVar, context);
        this.X1 = new ArrayList();
        this.Y1 = new bm6();
        this.a2 = 0.0f;
        this.k2 = new i6(this, (byte) 7);
        this.M1 = bm6Var;
        this.z1 = false;
        this.j2 = eVar;
        this.o2 = j;
        D();
        this.u1.O.setHint(rf6.M0(2131745299, null));
        this.i2 = ViewConfiguration.get(context).getScaledTouchSlop();
        b32 b32Var = new b32(this);
        this.P1 = b32Var;
        this.n1 = b32Var;
        u98 u98Var = this.m1;
        uw5 uw5Var = new uw5(this);
        this.o1 = uw5Var;
        u98Var.setAdapter(uw5Var);
        this.s1.e(false, false);
        this.s1.setVisibility(8);
        ArrayList arrayList = uv2.r(i).i0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            s8d b2 = gg7.w1(this.a).b2(Long.valueOf(((jub) arrayList.get(i2)).user_id));
            if (b2 != null && !b2.self && !b2.deleted) {
                this.X1.add(b2);
            }
        }
        yw5 yw5Var = new yw5(this, context);
        this.N1 = yw5Var;
        this.m1.setOnItemClickListener(new oh1(this, j, eVar, bm6Var, context));
        u98 u98Var2 = this.m1;
        ad3 ad3Var = new ad3();
        ad3Var.o = t43.f;
        ad3Var.e = (short) 150;
        ad3Var.c = (short) 150;
        ad3Var.d = (short) 150;
        this.g0 = false;
        u98Var2.setItemAnimator(ad3Var);
        K0();
        je jeVar = new je(this, context, (byte) 3);
        this.O1 = jeVar;
        jeVar.setVisibility(8);
        jeVar.setClipChildren(false);
        jeVar.addView(yw5Var);
        this.b.addView(jeVar);
        ds4 ds4Var = new ds4(wueVar, context, false);
        this.m2 = ds4Var;
        ds4Var.setImageResource(2131231204);
        ds4Var.setOnClickListener(new wh(this, context, j, (byte) 4));
        ds4Var.e(false, false);
        ds4Var.setContentDescription(rf6.M0(2131747786, null));
        this.b.addView(ds4Var, ds4.b());
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).topMargin = pm.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).leftMargin = pm.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).rightMargin = pm.M(4.0f);
    }

    @Override
    public final void B0(String str) {
        b32 b32Var = this.P1;
        if (b32Var.n != null) {
            Utilities.g.a(b32Var.n);
            b32Var.n = null;
        }
        b32Var.d.clear();
        b32Var.e.clear();
        ((sz9) b32Var.h).f(null, null);
        ((sz9) b32Var.h).g(null, true, false, false, false, 0L, false, 0, 0);
        b32Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        u98 u98Var = ((zw5) b32Var.r).m1;
        if (!isEmpty) {
            vb9 adapter = u98Var.getAdapter();
            zw5 zw5Var = (zw5) b32Var.r;
            qb9 qb9Var = zw5Var.n1;
            if (adapter != qb9Var) {
                zw5Var.m1.setAdapter(qb9Var);
            }
            ((zw5) b32Var.r).s1.e(true, false);
            tq3 tq3Var = Utilities.g;
            vw5 vw5Var = new vw5(b32Var, str, (byte) 0);
            b32Var.n = vw5Var;
            tq3Var.c(vw5Var, 300L);
            return;
        }
        vb9 adapter2 = u98Var.getAdapter();
        zw5 zw5Var2 = (zw5) b32Var.r;
        qb9 qb9Var2 = zw5Var2.o1;
        if (adapter2 != qb9Var2) {
            zw5Var2.m1.setAdapter(qb9Var2);
        }
    }

    @Override
    public final void C() {
        super.C();
        if (this.p2) {
            Activity X = pm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
                if (eVar instanceof wu1) {
                    ((wu1) eVar).ta(true, true);
                }
            }
        }
    }

    public boolean I0() {
        return true;
    }

    public final void J0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (this.Y1.m() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.Z1 != z2) {
            ValueAnimator valueAnimator = this.b2;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.b2.cancel();
            }
            this.Z1 = z2;
            je jeVar = this.O1;
            if (z2) {
                jeVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.a2;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.b2 = ofFloat;
                ofFloat.addUpdateListener(new nb4(this, (byte) 25));
                this.b2.addListener(new ij4(this, z2, (byte) 8));
                this.b2.setDuration(150L);
                this.b2.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.a2 = f;
                this.b.invalidate();
                if (!z2) {
                    jeVar.setVisibility(8);
                }
            }
            if (!this.Z1 && this.f2 == null) {
                z3 = false;
            }
            this.m2.e(z3, z);
        }
    }

    public final void K0() {
        int i;
        this.R1 = -1;
        this.S1 = -1;
        this.Q1 = -1;
        this.T1 = -1;
        boolean z = true;
        this.V1 = 1;
        if (this.f2 == null) {
            gg7 w1 = gg7.w1(this.a);
            long j = this.o2;
            iqb O0 = w1.O0(Long.valueOf(j));
            lqb P0 = gg7.w1(this.a).P0(j);
            if ((O0 == null || TextUtils.isEmpty(gd2.K(false, O0))) && (P0 == null || P0.exported_invite == null)) {
                z = I0();
            }
            if (z) {
                int i2 = this.V1;
                this.V1 = i2 + 1;
                this.Q1 = i2;
            }
            ArrayList arrayList = this.X1;
            int size = arrayList.size();
            int i3 = this.V1;
            if (size != 0) {
                this.R1 = i3;
                i = arrayList.size() + i3;
                this.V1 = i;
                this.S1 = i;
            } else {
                i = i3 + 1;
                this.V1 = i;
                this.T1 = i3;
            }
        } else {
            int size2 = this.g2.size();
            int i4 = this.V1;
            if (size2 != 0) {
                this.R1 = i4;
                i = this.g2.size() + i4;
                this.V1 = i;
                this.S1 = i;
            } else {
                i = i4 + 1;
                this.V1 = i;
                this.T1 = i4;
            }
        }
        this.V1 = i + 1;
        this.U1 = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r && this.f2 != null && this.g2.isEmpty()) {
            this.g2 = new ArrayList(gg7.w1(this.a).I);
            this.o1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ws7.f(this.a).n(this, ws7.r);
    }

    @Override
    public final djf y0(Context context) {
        return new sw5(this, context);
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.q2 = this.w1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.q2) < this.i2 && !this.p2) {
            Activity X = pm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof wu1) {
                boolean pa = ((wu1) eVar).pa();
                this.p2 = true;
                b85 b85Var = new b85(this, n7Var, (byte) 25);
                if (pa) {
                    j = 200;
                } else {
                    j = 0;
                }
                pm.i3(b85Var, j);
                return;
            }
            this.p2 = true;
            r0(true);
            n7Var.requestFocus();
            pm.h3(new rw5(n7Var, (byte) 0));
        }
    }
}
