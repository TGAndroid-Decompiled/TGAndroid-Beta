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
public class yy5 extends ekc implements nu7 {
    public final vn6 J1;
    public final xy5 K1;
    public final id L1;
    public final uy5 M1;
    public int N1;
    public int O1;
    public int P1;
    public int Q1;
    public int R1;
    public int S1;
    public AnimatorSet T1;
    public final ArrayList U1;
    public final vn6 V1;
    public boolean W1;
    public float X1;
    public ValueAnimator Y1;
    public li5 Z1;
    public int a2;
    public yh5 b2;
    public lw3 c2;
    public ArrayList d2;
    public int e2;
    public final float f2;
    public final e g2;
    public final h6 h2;
    public int i2;
    public final gt4 j2;
    public int k2;
    public final long l2;
    public boolean m2;
    public float n2;
    public boolean o2;
    public TLRPC.TL_chatInviteExported p2;

    public yy5(Context context, int i, vn6 vn6Var, long j, e eVar, ewb ewbVar) {
        super(i, ewbVar, context);
        this.U1 = new ArrayList();
        this.V1 = new vn6();
        this.X1 = 0.0f;
        this.h2 = new h6(this, (byte) 7);
        this.J1 = vn6Var;
        this.w1 = false;
        this.g2 = eVar;
        this.l2 = j;
        F();
        this.r1.L.setHint(jh6.M0(2131745426, null));
        this.f2 = ViewConfiguration.get(context).getScaledTouchSlop();
        uy5 uy5Var = new uy5(this);
        this.M1 = uy5Var;
        this.k1 = uy5Var;
        k3a k3aVar = this.j1;
        ry5 ry5Var = new ry5(this);
        this.l1 = ry5Var;
        k3aVar.setAdapter(ry5Var);
        this.p1.e(false, false);
        this.p1.setVisibility(8);
        ArrayList arrayList = px2.r(i).f0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User X1 = li7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (X1 != null && !X1.self && !X1.deleted) {
                this.U1.add(X1);
            }
        }
        xy5 xy5Var = new xy5(this, context);
        this.K1 = xy5Var;
        this.j1.setOnItemClickListener(new yh1(this, j, eVar, vn6Var, context));
        k3a k3aVar2 = this.j1;
        he3 he3Var = new he3();
        he3Var.o = r63.f;
        he3Var.e = (short) 150;
        he3Var.c = (short) 150;
        he3Var.d = (short) 150;
        this.d0 = false;
        k3aVar2.setItemAnimator(he3Var);
        J0();
        id idVar = new id(this, context, (byte) 3);
        this.L1 = idVar;
        idVar.setVisibility(8);
        idVar.setClipChildren(false);
        idVar.addView(xy5Var);
        this.b.addView(idVar);
        gt4 gt4Var = new gt4(ewbVar, context, false);
        this.j2 = gt4Var;
        gt4Var.setImageResource(2131231201);
        gt4Var.setOnClickListener(new wg(this, context, j, (byte) 4));
        gt4Var.e(false, false);
        gt4Var.setContentDescription(jh6.M0(2131747912, null));
        this.b.addView(gt4Var, gt4.b());
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).topMargin = am.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).leftMargin = am.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).rightMargin = am.M(4.0f);
    }

    @Override
    public final void B0(String str) {
        uy5 uy5Var = this.M1;
        if (uy5Var.h != null) {
            Utilities.g.a(uy5Var.h);
            uy5Var.h = null;
        }
        uy5Var.c.clear();
        uy5Var.d.clear();
        uy5Var.e.f(null, null);
        uy5Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        uy5Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        k3a k3aVar = uy5Var.n.j1;
        if (!isEmpty) {
            df9 adapter = k3aVar.getAdapter();
            yy5 yy5Var = uy5Var.n;
            xe9 xe9Var = yy5Var.k1;
            if (adapter != xe9Var) {
                yy5Var.j1.setAdapter(xe9Var);
            }
            uy5Var.n.p1.e(true, false);
            cr3 cr3Var = Utilities.g;
            sy5 sy5Var = new sy5(uy5Var, str, (byte) 0);
            uy5Var.h = sy5Var;
            cr3Var.c(sy5Var, 300L);
            return;
        }
        df9 adapter2 = k3aVar.getAdapter();
        yy5 yy5Var2 = uy5Var.n;
        xe9 xe9Var2 = yy5Var2.l1;
        if (adapter2 != xe9Var2) {
            yy5Var2.j1.setAdapter(xe9Var2);
        }
    }

    @Override
    public final void E() {
        super.E();
        if (this.m2) {
            Activity X = am.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
                if (eVar instanceof hw1) {
                    ((hw1) eVar).ja(true, true);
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
            id idVar = this.L1;
            if (z2) {
                idVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.X1;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.Y1 = ofFloat;
                ofFloat.addUpdateListener(new wc4(this, (byte) 22));
                this.Y1.addListener(new ri4((byte) 9, this, z2));
                this.Y1.setDuration(150L);
                this.Y1.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.X1 = f;
                this.b.invalidate();
                if (!z2) {
                    idVar.setVisibility(8);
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
            li7 s1 = li7.s1(this.a);
            long j = this.l2;
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
            TLRPC.ChatFull N0 = li7.s1(this.a).N0(j);
            if ((M0 == null || TextUtils.isEmpty(ve2.K(M0, false))) && (N0 == null || N0.exported_invite == null)) {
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
        if (i == ru7.r && this.c2 != null && this.d2.isEmpty()) {
            this.d2 = new ArrayList(li7.s1(this.a).F);
            this.l1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ru7.f(this.a).n(this, ru7.r);
    }

    @Override
    public final bkc y0(Context context) {
        return new py5(this, context);
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.n2 = this.t1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.n2) < this.f2 && !this.m2) {
            Activity X = am.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof hw1) {
                boolean fa = ((hw1) eVar).fa();
                this.m2 = true;
                ti5 ti5Var = new ti5(this, n7Var, (byte) 17);
                if (fa) {
                    j = 200;
                } else {
                    j = 0;
                }
                am.g3(ti5Var, j);
                return;
            }
            this.m2 = true;
            r0(true);
            n7Var.requestFocus();
            am.f3(new oy5(n7Var, (byte) 0));
        }
    }
}
