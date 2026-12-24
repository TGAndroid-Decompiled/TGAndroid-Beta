package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
import org.telegram.ui.ActionBar.e;
public final class y33 extends sz0 {
    public final FrameLayout O1;
    public final l61 P1;
    public final l61 Q1;
    public final ArrayList R1;
    public final HashSet S1;
    public boolean T1;
    public jmc U1;

    public y33(Activity activity, HashSet hashSet) {
        super((Context) activity, (e) null, false, false, (k0c) new n83());
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.S1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        H(p0c.b5);
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.O1 = frameLayout;
        LinearLayout k = xu2.k(activity, 1);
        frameLayout.addView(k, o6f.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231277);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, o6f.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        cdf.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final y33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y33 y33Var = this.b;
                switch (b) {
                    case 0:
                        y33Var.dismiss();
                        return;
                    case 1:
                        y33Var.U0(false);
                        return;
                    default:
                        y33Var.U0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = bm.M(80.0f);
        int i = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i, this.H0));
        n1c M2 = r1c.M(i);
        k0c k0cVar = this.H0;
        frameLayout2.setBackground(I);
        r1c.j(frameLayout2, I, M2, null, k0cVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231096);
        frameLayout2.addView(imageView2, o6f.e(56, 56, 17));
        k.addView(frameLayout2, o6f.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = p0c.A6;
        ud6 a = tef.a(activity, 20.0f, i2, true, this.H0);
        a.setText(wi6.M0(2131749155, null));
        a.setGravity(17);
        k.addView(a, o6f.t(-1, -2, 1, 2, 0, 2, 4));
        ud6 a2 = tef.a(activity, 14.0f, i2, false, this.H0);
        a2.setText(bm.W2(wi6.M0(2131749156, null)));
        a2.setGravity(17);
        a2.setMaxWidth(in5.a(a2.getText(), a2.getPaint()));
        k.addView(a2, o6f.t(-1, -2, 1, 2, 0, 2, 23));
        jmc jmcVar = this.U1;
        if (jmcVar != null) {
            jmcVar.O(false);
        }
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        this.j1.setOnItemClickListener(new uv2(this, (byte) 6));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout k2 = xu2.k(activity, 0);
        k2.setPadding(bm.M(14.0f) + this.s0, bm.M(14.0f), bm.M(14.0f) + this.s0, bm.M(14.0f));
        frameLayout3.addView(k2, o6f.e(-1, -2, 87));
        l61 l61Var = new l61(this.H0, activity, true);
        this.P1 = l61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new gp2(2131232652, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) wi6.M0(2131749153, null));
        l61Var.i(spannableStringBuilder, false, true);
        k2.addView(l61Var, o6f.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final y33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y33 y33Var = this.b;
                switch (b) {
                    case 0:
                        y33Var.dismiss();
                        return;
                    case 1:
                        y33Var.U0(false);
                        return;
                    default:
                        y33Var.U0(true);
                        return;
                }
            }
        });
        l61 l61Var2 = new l61(this.H0, activity, true);
        this.Q1 = l61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new gp2(2131232654, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) wi6.M0(2131749154, null));
        l61Var2.i(spannableStringBuilder2, false, true);
        k2.addView(l61Var2, o6f.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        l61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final y33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y33 y33Var = this.b;
                switch (b) {
                    case 0:
                        y33Var.dismiss();
                        return;
                    case 1:
                        y33Var.U0(false);
                        return;
                    default:
                        y33Var.U0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, o6f.e(-1, -2, 87));
        bi9 bi9Var = this.j1;
        int i3 = this.s0;
        bi9Var.setPadding(i3, 0, i3, bm.M(76.0f));
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, true, new ka2(this, (byte) 14), this.H0);
        this.U1 = jmcVar;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131749155, null);
    }

    public final void U0(boolean z) {
        l61 l61Var;
        if (this.T1) {
            return;
        }
        this.T1 = true;
        if (z) {
            l61Var = this.Q1;
        } else {
            l61Var = this.P1;
        }
        l61 l61Var2 = l61Var;
        l61Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.S1);
        TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
        tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_createConferenceCall, new bk1(this, l61Var2, z, hashSet, (byte) 3));
    }
}
