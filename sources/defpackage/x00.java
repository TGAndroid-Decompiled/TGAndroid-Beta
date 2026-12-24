package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class x00 extends sz0 implements k05 {
    public final long O1;
    public final r00 P1;
    public final LinearLayout Q1;
    public final s00 R1;
    public final TextView S1;
    public final u00 T1;
    public h05 U1;
    public jmc V1;
    public int W1;

    public x00(Context context, k0c k0cVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, g35 g35Var, boolean z) {
        super(context, null, false, false, 1, k0cVar);
        int i;
        ad0 ad0Var;
        TLRPC.User user;
        long e;
        ?? r12;
        Context context2;
        k0c k0cVar2;
        ud6 ud6Var;
        long j2 = starGift.id;
        this.O1 = j2;
        this.A1 = bm.M(6.0f);
        this.q1 = 0.2f;
        p0(fp2.f(0.1f, p0c.u0(p0c.c5, this.H0), p0c.u0(p0c.b5, this.H0)));
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        r00 r00Var = new r00(this, context);
        this.P1 = r00Var;
        linearLayout.addView(r00Var);
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.f();
        FrameLayout.LayoutParams d = o6f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i2 = d.leftMargin;
        int i3 = this.s0;
        d.leftMargin = i2 + i3;
        d.rightMargin += i3;
        this.b.addView(l61Var, d);
        bi9 bi9Var = this.j1;
        int i4 = this.s0;
        bi9Var.setPadding(i4, 0, i4, bm.M(64.0f));
        this.V1.O(false);
        if (z) {
            i = 220;
        } else {
            i = 208;
        }
        int i5 = i;
        this.U1 = l05.c(this.a).l(j2, this);
        s00 s00Var = new s00(this, context, k0cVar, new vz(this, (byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), i5);
        this.R1 = s00Var;
        s00Var.d(new q5b(1, 1));
        s00Var.setPreviewingAttributes(arrayList);
        s00Var.removeView(s00Var.R);
        r00Var.addView(s00Var, 0, o6f.e(-1, i5, 48));
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(45.0f));
        r00Var.addView(mf0Var, o6f.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i7 = this.a;
        if (i6 == 0) {
            TLRPC.User Z1 = pk7.u1(i7).Z1(Long.valueOf(znc.h(this.a).e()));
            ad0Var = new ad0(0, Z1);
            user = Z1;
        } else if (i6 > 0) {
            TLRPC.User Z12 = pk7.u1(i7).Z1(Long.valueOf(j));
            ad0Var = new ad0(0, Z12);
            user = Z12;
        } else {
            TLRPC.Chat M0 = pk7.u1(i7).M0(Long.valueOf(-j));
            ad0Var = new ad0(M0);
            user = M0;
        }
        mf0Var.g(user, ad0Var);
        TextView textView = new TextView(context);
        this.S1 = textView;
        vu8.w(textView, 1, 21.0f);
        if (i6 != 0) {
            e = j;
        } else {
            e = znc.h(this.a).e();
        }
        textView.setText(qi3.s(e));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, bm.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        r00Var.addView(textView, o6f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(wi6.M0(2131749708, null));
            context2 = context;
            r12 = 0;
            k0cVar2 = k0cVar;
        } else {
            textView2.setText(bm.I2(wi6.M0(2131750263, null), false, bm.M(2.6666667f), bm.M(1.0f)));
            r12 = 0;
            context2 = context;
            k0cVar2 = k0cVar;
            textView2.setOnClickListener(new l00(context, k0cVar, j, starGift, arrayList));
            cdf.b(textView2, 0.02f, 1.5f);
        }
        r00Var.addView(textView2, o6f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        u35 u35Var = new u35(this.a, k0cVar2, context2);
        u35Var.e0 = true;
        k0c k0cVar3 = k0cVar2;
        u35Var.h(starGift, true, false, false, false, false);
        u35Var.setImageSize(bm.M(84.0f));
        u35Var.setImageLayer(7);
        u35Var.K.setVisibility(8);
        u35Var.e.g(r12);
        u35Var.setRibbonTextOneOf(this.U1.d.availability_total);
        linearLayout2.addView(u35Var, o6f.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231248);
        imageView.setScaleX(-1.0f);
        r1c.s(imageView, p0c.g6, k0cVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, o6f.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        u00 u00Var = new u00(this, context, this.a, k0cVar3);
        this.T1 = u00Var;
        u00Var.d.removeView(u00Var.E);
        u00Var.e0 = true;
        u00Var.h(starGift, true, false, false, false, false);
        u00Var.setImageSize(bm.M(100.0f));
        u00Var.setImageLayer(7);
        u00Var.K.setVisibility(8);
        u00Var.e.g(r12);
        u00Var.setRibbonTextOneOf(this.U1.d.availability_total);
        u00Var.setRibbonText(wi6.M0(2131750233, r12));
        linearLayout2.addView(u00Var, o6f.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(wi6.M0(2131749731, r12));
        int i8 = p0c.s6;
        r1c.X(textView3, i8, k0cVar3);
        float i9 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(14.0f);
        int i10 = p0c.X5;
        int u0 = p0c.u0(i10, k0cVar3);
        int i11 = p0c.A6;
        Drawable Z = p0c.Z(M, fp2.f(0.2f, u0, p0c.u0(i11, k0cVar3)));
        frameLayout.setBackground(Z);
        m1c o = r1c.o(frameLayout, true);
        o.d = Z;
        o.e = r12;
        o.f = r12;
        l1c l1cVar = new l1c();
        o.e = l1cVar;
        l1cVar.c(i10, i11, 3, 0.2f, k0cVar3);
        l1cVar.g = r1c.t(Z);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(bm.o());
        r1c.X(textView4, i11, k0cVar3);
        textView4.setText(wi6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView m = vu8.m(frameLayout, textView4, o6f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m.setTextSize(1, 13.0f);
        m.setGravity(21);
        m.setTypeface(bm.o());
        r1c.X(m, i11, k0cVar3);
        m.setText(wi6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(m, o6f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View v00Var = new v00(context, i9);
        int M2 = bm.M(14.0f);
        int i12 = p0c.xi;
        Drawable Z2 = p0c.Z(M2, p0c.u0(i12, k0cVar3));
        n1c M3 = r1c.M(i12);
        v00Var.setBackground(Z2);
        r1c.j(v00Var, Z2, M3, null, k0cVar3);
        frameLayout.addView(v00Var, o6f.e(-1, -1, 119));
        w00 w00Var = new w00(context, i9);
        w00Var.setWillNotDraw(false);
        frameLayout.addView(w00Var, o6f.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(bm.o());
        textView5.setTextColor(-1);
        textView5.setText(wi6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        w00Var.addView(textView5, o6f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(bm.o());
        textView6.setTextColor(-1);
        textView6.setText(wi6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        w00Var.addView(textView6, o6f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        h05 h05Var = this.U1;
        if (h05Var != null && h05Var.f != null) {
            ud6Var = new ud6(context, null);
            ud6Var.setTextSize(1, 13.0f);
            ud6Var.setGravity(17);
            r1c.X(ud6Var, i8, k0cVar3);
            ud6Var.setText(bm.V2(wi6.V(null, null, 2131750272, wi6.E(starGift.availability_total, ','), Integer.valueOf(this.U1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), bm.I2(bm.R2(wi6.M0(2131750271, null), -1, 0, new j00(context, k0cVar3, starGift, (byte) 1), null), true, bm.M(2.6666667f), bm.M(1.0f)))));
            r1c.G(ud6Var, p0c.D6, k0cVar3);
        } else {
            ud6Var = null;
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(bm.o());
                textView7.setGravity(17);
                textView7.setText(wi6.a0(null, null, 2131749709, starGift.title));
                textView7.setTextSize(1, 20.0f);
                r1c.X(textView7, i11, k0cVar3);
                linearLayout.addView(textView7, o6f.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                ho4.u(14.0f, 2131749707, 1, textView8, null);
                r1c.X(textView8, i11, k0cVar3);
                linearLayout.addView(textView8, o6f.t(-1, -2, 17, 20, 0, 20, 16));
                mv8 mv8Var = new mv8(context, k0cVar3);
                mv8Var.a.l(wi6.M0(2131749715, null), false);
                mv8Var.b.setText(wi6.M0(2131749714, null));
                mv8Var.d.setVisibility(8);
                ImageView imageView2 = mv8Var.c;
                imageView2.setImageResource(2131232135);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                r1c.s(imageView2, i11, k0cVar3, mode);
                linearLayout.addView(mv8Var, o6f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                mv8 mv8Var2 = new mv8(context, k0cVar3);
                mv8Var2.a.l(wi6.M0(2131749713, null), false);
                mv8Var2.b.setText(wi6.M0(2131749712, null));
                mv8Var2.d.setVisibility(8);
                ImageView imageView3 = mv8Var2.c;
                imageView3.setImageResource(2131231812);
                r1c.s(imageView3, i11, k0cVar3, mode);
                linearLayout.addView(mv8Var2, o6f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                mv8 mv8Var3 = new mv8(context, k0cVar3);
                mv8Var3.a.l(wi6.M0(2131749711, null), false);
                mv8Var3.b.setText(wi6.M0(2131749710, null));
                mv8Var3.d.setVisibility(8);
                ImageView imageView4 = mv8Var3.c;
                imageView4.setImageResource(2131231923);
                r1c.s(imageView4, i11, k0cVar3, mode);
                linearLayout.addView(mv8Var3, o6f.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            l61Var.i(o6b.k2(wi6.M0(2131743365, null)), false, true);
            l61Var.setOnClickListener(new k1(this, (byte) 13));
            return;
        }
        linearLayout.addView(linearLayout2, o6f.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, o6f.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, o6f.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (ud6Var != null) {
            linearLayout.addView(ud6Var, o6f.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        h05 h05Var2 = this.U1;
        if (h05Var2 != null && h05Var2.g(currentTime)) {
            l61Var.i(wi6.M0(2131750254, null), false, true);
        } else {
            l61Var.i(wi6.M0(2131750259, null), false, true);
        }
        h05 h05Var3 = this.U1;
        if (h05Var3 != null && h05Var3.f != null) {
            boolean g = h05Var3.g(currentTime);
            h05 h05Var4 = this.U1;
            if (g) {
                l61Var.g(wi6.a0(null, null, 2131750249, wi6.c0(h05Var4.f.start_date - currentTime)), false);
            } else {
                l61Var.g(wi6.a0(null, null, 2131750235, wi6.c0(h05Var4.f.end_date - currentTime)), false);
            }
        }
        l61Var.setOnClickListener(new l00(this, j, context, k0cVar3, g35Var, (byte) 1));
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.H0);
        this.V1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return "";
    }

    @Override
    public final void dismiss() {
        l05.c(this.a).n(this.O1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = fp2.f(0.1f, p0c.u0(p0c.c5, this.H0), p0c.u0(p0c.b5, this.H0));
            if (f != this.W1) {
                this.W1 = f;
                p0(f);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void q(h05 h05Var) {
        this.U1 = h05Var;
    }
}
