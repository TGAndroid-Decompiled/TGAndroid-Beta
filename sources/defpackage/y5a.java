package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class y5a extends sz0 {
    public iqb R1;
    public final s8d S1;
    public final ze T1;
    public TLObject U1;
    public final FrameLayout V1;
    public final yc W1;
    public final yi8 X1;
    public final x5a Y1;
    public final x5a Z1;
    public final x5a a2;
    public final k61 b2;
    public kgf c2;
    public Context d2;

    public y5a(Activity activity, iqb iqbVar, s8d s8dVar, ze zeVar, wue wueVar) {
        super(2, wueVar, (Context) activity, true);
        this.D1 = pm.M(12.0f);
        this.R0 = true;
        this.R1 = iqbVar;
        this.S1 = s8dVar;
        this.U1 = s8dVar;
        this.T1 = zeVar;
        zhf.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = pm.M(20.0f);
        int i = ave.I5;
        ShapeDrawable Z = ave.Z(M, ave.u0(i, this.K0));
        xve M2 = bwe.M(i);
        frameLayout2.setBackground(Z);
        bwe.j(frameLayout2, Z, M2, null, wueVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232769);
        int i2 = ave.J5;
        bwe.s(imageView, i2, wueVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, g2i.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        yc ycVar = new yc(activity, (byte) 7);
        this.W1 = ycVar;
        bwe.X(ycVar, ave.L5, wueVar);
        bwe.D(ycVar, i2, wueVar);
        ycVar.setTextSize(1, 15.0f);
        ycVar.setSingleLine(true);
        ycVar.setBackground(null);
        ycVar.setCursorWidth(1.5f);
        ycVar.setGravity(112);
        ycVar.setClipToPadding(true);
        ycVar.setPadding(pm.M(46.0f), 0, pm.M(16.0f), 0);
        ycVar.setTranslationY(-pm.M(0.66f));
        ycVar.setInputType(ycVar.getInputType() | 524288);
        ycVar.setImeOptions(33554435);
        ycVar.setTextIsSelectable(false);
        ycVar.setOnEditorActionListener(new u6(this, (byte) 25));
        ycVar.addTextChangedListener(new m00(this));
        ycVar.setHint(rf6.M0(2131745286, null));
        frameLayout2.addView(ycVar, g2i.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, g2i.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.n1));
        float f = this.v0 / pm.p;
        viewGroup.addView(frameLayout, max, g2i.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        yi8 yi8Var = new yi8(activity, (byte) 11);
        this.X1 = yi8Var;
        wf0 wf0Var = new wf0(activity);
        wf0Var.setImageDrawable(new a79(2131624332, pm.M(130.0f), pm.M(130.0f)));
        yi8Var.addView(wf0Var, g2i.e(130, 130, 17));
        x5a x5aVar = new x5a(this.a, iqbVar.id, new dqb((byte) 0));
        x5aVar.e.add(new d5a(this, (byte) 1));
        this.Y1 = x5aVar;
        x5a x5aVar2 = new x5a(this.a, iqbVar.id, new dqb((byte) 3));
        x5aVar2.e.add(new d5a(this, (byte) 1));
        this.Z1 = x5aVar2;
        x5a x5aVar3 = new x5a(this.a, iqbVar.id, new TLObject());
        x5aVar3.e.add(new d5a(this, (byte) 1));
        this.a2 = x5aVar3;
        rb9 rb9Var = this.m1;
        int i3 = this.v0;
        rb9Var.setPadding(i3, 0, i3, pm.M(68.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new t39(this, (byte) 6));
        w5a w5aVar = new w5a(this);
        w5aVar.m = false;
        w5aVar.C = false;
        w5aVar.o(t43.h);
        w5aVar.n(350L);
        this.m1.setItemAnimator(w5aVar);
        this.m1.addOnLayoutChangeListener(new ox0(this, (byte) 3));
        this.m1.l(new q87(this, (byte) 23));
        this.b.addView(new e77(this, getContext()), g2i.e(-1, 68, 87));
        k61 k61Var = new k61(wueVar, getContext(), true);
        k61Var.setRoundRadius(24);
        this.b2 = k61Var;
        k61Var.setColor(ave.u0(ave.l7, this.K0));
        V0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.v0 / pm.p) + 10.0f;
        viewGroup2.addView(k61Var, g2i.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        k61Var.setOnClickListener(new bo8(this, (byte) 27));
        kgf kgfVar = this.c2;
        if (kgfVar != null) {
            kgfVar.O(false);
        }
        x5aVar.b();
        x5aVar2.b();
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, false, new un8(this, (byte) 18), this.K0);
        this.c2 = kgfVar;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131754163, null);
    }

    public final void U0(s8d s8dVar, t0c t0cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        t0c t0cVar2;
        if (getContext() != null) {
            this.d2 = getContext();
        }
        if (this.d2 != null) {
            if (t0cVar != null && !gd2.T(this.R1)) {
                e T = LaunchActivity.T();
                if (T == null) {
                    return;
                }
                gg7.w1(this.a).R(this.d2, this.R1.id, T, new zu(this, s8dVar, t0cVar, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            ?? tLMethod = new TLMethod();
            if (gd2.T(this.R1)) {
                ?? tLObject = new TLObject();
                tLMethod.channel = tLObject;
                iqb iqbVar = this.R1;
                tLObject.channel_id = iqbVar.id;
                tLObject.access_hash = iqbVar.access_hash;
            } else {
                tLMethod.channel = new TLObject();
            }
            if (t0cVar != null) {
                t0cVar2 = t0cVar;
            } else {
                t0cVar2 = new TLObject();
            }
            tLMethod.password = t0cVar2;
            tLMethod.user_id = gg7.w1(this.a).u1(s8dVar);
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new zo0(this, t0cVar, s8dVar, twoStepVerificationActivity, (Object) tLMethod, (byte) 15));
        }
    }

    public final void V0(boolean z) {
        int i;
        int M;
        String str;
        if (gd2.V(this.R1)) {
            i = 2131748639;
        } else {
            i = 2131748630;
        }
        float M2 = pm.M(32.0f);
        k61 k61Var = this.b2;
        if (k61Var.getWidth() > 0) {
            M = k61Var.getWidth();
        } else {
            M = pm.q.x - pm.M(20.0f);
        }
        float max = Math.max(M2, (M - pm.M(16.0f)) - k61Var.getTextPaint().measureText(rf6.M0(i, null)));
        TLObject tLObject = this.U1;
        if (tLObject instanceof s8d) {
            str = iif.l((s8d) tLObject);
        } else if (tLObject instanceof iqb) {
            str = ((iqb) tLObject).title;
        } else {
            str = "";
        }
        k61Var.i(rf6.a0(null, null, i, TextUtils.ellipsize(str, k61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void W0() {
        float f = -pm.M(64.0f);
        int i = 0;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i >= rb9Var.getChildCount()) {
                break;
            }
            View childAt = rb9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.V1.setTranslationY(f);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.Y1.a();
        this.Z1.a();
        this.a2.a();
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            k61 k61Var = this.b2;
            if (k61Var != null) {
                k61Var.setColor(ave.u0(ave.l7, this.K0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
