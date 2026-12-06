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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class vx5 extends ujc implements ut7 {
    public final qm6 J1;
    public final ux5 K1;
    public final kd L1;
    public final rx5 M1;
    public int N1;
    public int O1;
    public int P1;
    public int Q1;
    public int R1;
    public int S1;
    public AnimatorSet T1;
    public final ArrayList U1;
    public final qm6 V1;
    public boolean W1;
    public float X1;
    public ValueAnimator Y1;
    public ih5 Z1;
    public int a2;
    public ug5 b2;
    public ow3 c2;
    public ArrayList d2;
    public int e2;
    public final float f2;
    public final e g2;
    public final h6 h2;
    public int i2;
    public final ct4 j2;
    public int k2;
    public final long l2;
    public boolean m2;
    public float n2;
    public boolean o2;
    public TLRPC.TL_chatInviteExported p2;

    public vx5(Context context, int i, qm6 qm6Var, long j, e eVar, nvb nvbVar) {
        super(i, nvbVar, context);
        this.U1 = new ArrayList();
        this.V1 = new qm6();
        this.X1 = 0.0f;
        this.h2 = new h6(this, (byte) 7);
        this.J1 = qm6Var;
        this.w1 = false;
        this.g2 = eVar;
        this.l2 = j;
        F();
        this.r1.L.setHint(fg6.M0(2131745443, null));
        this.f2 = ViewConfiguration.get(context).getScaledTouchSlop();
        rx5 rx5Var = new rx5(this);
        this.M1 = rx5Var;
        this.k1 = rx5Var;
        j3a j3aVar = this.j1;
        px5 px5Var = new px5(this);
        this.l1 = px5Var;
        j3aVar.setAdapter(px5Var);
        this.p1.e(false, false);
        this.p1.setVisibility(8);
        ArrayList arrayList = nx2.r(i).f0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User X1 = qh7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (X1 != null && !X1.self && !X1.deleted) {
                this.U1.add(X1);
            }
        }
        ux5 ux5Var = new ux5(this, context);
        this.K1 = ux5Var;
        this.j1.setOnItemClickListener(new wh1(this, j, eVar, qm6Var, context));
        j3a j3aVar2 = this.j1;
        ee3 ee3Var = new ee3();
        ee3Var.o = n63.f;
        ee3Var.e = (short) 150;
        ee3Var.c = (short) 150;
        ee3Var.d = (short) 150;
        this.d0 = false;
        j3aVar2.setItemAnimator(ee3Var);
        J0();
        kd kdVar = new kd(this, context, (byte) 3);
        this.L1 = kdVar;
        kdVar.setVisibility(8);
        kdVar.setClipChildren(false);
        kdVar.addView(ux5Var);
        this.b.addView(kdVar);
        ct4 ct4Var = new ct4(nvbVar, context, false);
        this.j2 = ct4Var;
        ct4Var.setImageResource(2131231201);
        ct4Var.setOnClickListener(new rg(this, context, j, (byte) 4));
        ct4Var.e(false, false);
        ct4Var.setContentDescription(fg6.M0(2131747929, null));
        this.b.addView(ct4Var, ct4.b());
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).topMargin = ul.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).leftMargin = ul.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).rightMargin = ul.M(4.0f);
    }

    @Override
    public final void B0(String str) {
        rx5 rx5Var = this.M1;
        if (rx5Var.h != null) {
            Utilities.g.a(rx5Var.h);
            rx5Var.h = null;
        }
        rx5Var.c.clear();
        rx5Var.d.clear();
        rx5Var.e.f(null, null);
        rx5Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        rx5Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        j3a j3aVar = rx5Var.n.j1;
        if (!isEmpty) {
            ie9 adapter = j3aVar.getAdapter();
            vx5 vx5Var = rx5Var.n;
            be9 be9Var = vx5Var.k1;
            if (adapter != be9Var) {
                vx5Var.j1.setAdapter(be9Var);
            }
            rx5Var.n.p1.e(true, false);
            ar3 ar3Var = Utilities.g;
            qx5 qx5Var = new qx5(rx5Var, str, (byte) 0);
            rx5Var.h = qx5Var;
            ar3Var.c(qx5Var, 300L);
            return;
        }
        ie9 adapter2 = j3aVar.getAdapter();
        vx5 vx5Var2 = rx5Var.n;
        be9 be9Var2 = vx5Var2.l1;
        if (adapter2 != be9Var2) {
            vx5Var2.j1.setAdapter(be9Var2);
        }
    }

    @Override
    public final void E() {
        super.E();
        if (this.m2) {
            Activity X = ul.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
                if (eVar instanceof gw1) {
                    ((gw1) eVar).ia(true, true);
                }
            }
        }
    }

    public boolean H0() {
        return true;
    }

    public final void I0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (this.V1.m() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.W1 != z2) {
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.Y1.cancel();
            }
            this.W1 = z2;
            kd kdVar = this.L1;
            if (z2) {
                kdVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.X1;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.Y1 = ofFloat;
                ofFloat.addUpdateListener(new dc4(this, (byte) 20));
                this.Y1.addListener(new oi4((byte) 9, this, z2));
                this.Y1.setDuration(150L);
                this.Y1.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.X1 = f;
                this.b.invalidate();
                if (!z2) {
                    kdVar.setVisibility(8);
                }
            }
            if (!this.W1 && this.c2 == null) {
                z3 = false;
            }
            this.j2.e(z3, z);
        }
    }

    public final void J0() {
        int i;
        this.O1 = -1;
        this.P1 = -1;
        this.N1 = -1;
        this.Q1 = -1;
        boolean z = true;
        this.S1 = 1;
        if (this.c2 == null) {
            qh7 s1 = qh7.s1(this.a);
            long j = this.l2;
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
            TLRPC.ChatFull N0 = qh7.s1(this.a).N0(j);
            if ((M0 == null || TextUtils.isEmpty(se2.K(M0, false))) && (N0 == null || N0.exported_invite == null)) {
                z = H0();
            }
            if (z) {
                int i2 = this.S1;
                this.S1 = i2 + 1;
                this.N1 = i2;
            }
            ArrayList arrayList = this.U1;
            int size = arrayList.size();
            int i3 = this.S1;
            if (size != 0) {
                this.O1 = i3;
                i = arrayList.size() + i3;
                this.S1 = i;
                this.P1 = i;
            } else {
                i = i3 + 1;
                this.S1 = i;
                this.Q1 = i3;
            }
        } else {
            int size2 = this.d2.size();
            int i4 = this.S1;
            if (size2 != 0) {
                this.O1 = i4;
                i = this.d2.size() + i4;
                this.S1 = i;
                this.P1 = i;
            } else {
                i = i4 + 1;
                this.S1 = i;
                this.Q1 = i4;
            }
        }
        this.S1 = i + 1;
        this.R1 = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.r && this.c2 != null && this.d2.isEmpty()) {
            this.d2 = new ArrayList(qh7.s1(this.a).F);
            this.l1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yt7.f(this.a).n(this, yt7.r);
    }

    @Override
    public final sjc y0(Context context) {
        return new nx5(this, context);
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.n2 = this.t1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.n2) < this.f2 && !this.m2) {
            Activity X = ul.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof gw1) {
                boolean ea = ((gw1) eVar).ea();
                this.m2 = true;
                uh5 uh5Var = new uh5(this, n7Var, (byte) 14);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                ul.f3(uh5Var, j);
                return;
            }
            this.m2 = true;
            r0(true);
            n7Var.requestFocus();
            ul.e3(new mx5(n7Var, (byte) 0));
        }
    }
}
