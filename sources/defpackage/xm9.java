package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class xm9 extends d01 {
    public final int R1;
    public final d8f S1;
    public o4f T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final xr9 W1;
    public final FrameLayout X1;
    public final px3 Y1;
    public final v61 Z1;
    public boolean a2;
    public int b2;
    public ylc c2;

    public xm9(int i, wie wieVar, d8f d8fVar, Context context) {
        super(context, (e) null, true, false, wieVar);
        this.R1 = i;
        this.S1 = d8fVar;
        int i2 = aje.U6;
        q0(i2);
        F(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131754013, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        int i3 = aje.A6;
        cke.X(textView, i3, wieVar);
        textView.setGravity(19);
        frameLayout.addView(textView, nqh.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.B1 = nm.M(-8.0f);
        ImageView l = rh4.l(context, 2131231278);
        l.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(l, i3, wieVar, PorterDuff.Mode.SRC_IN);
        cxh.a(l);
        l.setOnClickListener(new View.OnClickListener(this) {
            public final xm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xm9 xm9Var = this.b;
                switch (b) {
                    case 0:
                        xm9Var.dismiss();
                        return;
                    default:
                        px3 px3Var = xm9Var.Y1;
                        if (!xm9Var.a2) {
                            ylc ylcVar = xm9Var.c2;
                            if (ylcVar != null) {
                                d8f d8fVar2 = xm9Var.S1;
                                if (d8fVar2 != null) {
                                    d8fVar2.a(ylcVar);
                                }
                                xm9Var.dismiss();
                                return;
                            }
                            String trim = px3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                xm9Var.a2 = true;
                                xm9Var.Z1.setLoading(true);
                                ?? tLMethod = new TLMethod();
                                ?? tLObject = new TLObject();
                                tLObject.custom_prompt = trim;
                                tLMethod.tone = tLObject;
                                xm9Var.b2 = ConnectionsManager.getInstance(xm9Var.R1).sendRequest(tLMethod, new wj5(xm9Var, (byte) 24));
                                nm.x1(px3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(l, nqh.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V1 = frameLayout2;
        xr9 xr9Var = new xr9(i, wieVar, context);
        this.W1 = xr9Var;
        xr9Var.setPadding(nm.M(14.0f), nm.M(12.0f), nm.M(14.0f), nm.M(12.0f));
        int M = nm.M(12.0f);
        int i4 = aje.X5;
        ShapeDrawable Z = aje.Z(M, aje.u0(i4, wieVar));
        yje M2 = cke.M(i4);
        xr9Var.setBackground(Z);
        cke.j(xr9Var, Z, M2, null, wieVar);
        frameLayout2.addView(xr9Var, nqh.c(-2.0f, -1));
        frameLayout2.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        px3 px3Var = new px3(context, ki6.M0(2131754011, null), true, false, gj7.w1(i).r4.i0.f(), wieVar);
        this.Y1 = px3Var;
        ox3 ox3Var = px3Var.d;
        ox3Var.setImeOptions(6);
        ox3Var.setMaxLines(5);
        ShapeDrawable Z2 = aje.Z(nm.M(20.0f), aje.u0(i4, wieVar));
        yje M3 = cke.M(i4);
        px3Var.setBackground(Z2);
        cke.j(px3Var, Z2, M3, null, wieVar);
        ox3Var.addTextChangedListener(new h25(this, (byte) 16));
        frameLayout3.addView(px3Var, nqh.c(-2.0f, -1));
        frameLayout3.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        v61 h = emb.h(24, wieVar, context, true);
        this.Z1 = h;
        h.i(ki6.M0(2131754012, null), false, true);
        h.setOnClickListener(new View.OnClickListener(this) {
            public final xm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xm9 xm9Var = this.b;
                switch (b) {
                    case 0:
                        xm9Var.dismiss();
                        return;
                    default:
                        px3 px3Var2 = xm9Var.Y1;
                        if (!xm9Var.a2) {
                            ylc ylcVar = xm9Var.c2;
                            if (ylcVar != null) {
                                d8f d8fVar2 = xm9Var.S1;
                                if (d8fVar2 != null) {
                                    d8fVar2.a(ylcVar);
                                }
                                xm9Var.dismiss();
                                return;
                            }
                            String trim = px3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                xm9Var.a2 = true;
                                xm9Var.Z1.setLoading(true);
                                ?? tLMethod = new TLMethod();
                                ?? tLObject = new TLObject();
                                tLObject.custom_prompt = trim;
                                tLMethod.tone = tLObject;
                                xm9Var.b2 = ConnectionsManager.getInstance(xm9Var.R1).sendRequest(tLMethod, new wj5(xm9Var, (byte) 24));
                                nm.x1(px3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(h, nqh.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) h.getLayoutParams()).leftMargin += this.v0;
        ((ViewGroup.MarginLayoutParams) h.getLayoutParams()).rightMargin += this.v0;
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        kf9 kf9Var = this.m1;
        int i5 = this.v0;
        kf9Var.setPadding(i5, 0, i5, nm.M(72.0f));
        this.m1.setClipToPadding(false);
        this.T1.O(false);
        U0();
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.R1, 0, true, new xq8(this, (byte) 13), this.K0);
        this.T1 = o4fVar;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131754013, null);
    }

    public final void U0() {
        ylc ylcVar = this.c2;
        v61 v61Var = this.Z1;
        if (ylcVar != null) {
            v61Var.setEnabled(true);
        } else {
            v61Var.setEnabled(!TextUtils.isEmpty(this.Y1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.b2 != 0) {
            ConnectionsManager.getInstance(this.R1).cancelRequest(this.b2, true);
            this.b2 = 0;
        }
        nm.x1(this.Y1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        nm.i3(new vm9(this, (byte) 0), 200L);
    }
}
