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
public final class w00 extends wz0 implements b05 {
    public final long O1;
    public final q00 P1;
    public final LinearLayout Q1;
    public final r00 R1;
    public final TextView S1;
    public final t00 T1;
    public yz4 U1;
    public kjc V1;
    public int W1;

    public w00(Context context, rxb rxbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, t25 t25Var, boolean z) {
        super(context, null, false, false, 1, rxbVar);
        ad0 ad0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        rxb rxbVar2;
        dd6 dd6Var;
        long j2 = starGift.id;
        this.O1 = j2;
        this.A1 = bm.M(6.0f);
        this.q1 = 0.2f;
        o0(hp2.f(0.1f, vxb.u0(vxb.c5, this.H0), vxb.u0(vxb.b5, this.H0)));
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        q00 q00Var = new q00(this, context);
        this.P1 = q00Var;
        linearLayout.addView(q00Var);
        o61 o61Var = new o61(rxbVar, context, true);
        o61Var.f();
        FrameLayout.LayoutParams d = x2f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(o61Var, d);
        ag9 ag9Var = this.j1;
        int i3 = this.s0;
        ag9Var.setPadding(i3, 0, i3, bm.M(64.0f));
        this.V1.O(false);
        int i4 = z ? 220 : 208;
        this.U1 = c05.c(this.a).l(j2, this);
        r00 r00Var = new r00(this, context, rxbVar, new uz(this, (byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), i4);
        this.R1 = r00Var;
        r00Var.d(new q3b(1, 1));
        r00Var.setPreviewingAttributes(arrayList);
        r00Var.removeView(r00Var.R);
        q00Var.addView(r00Var, 0, x2f.e(-1, i4, 48));
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(45.0f));
        q00Var.addView(mf0Var, x2f.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User X1 = ij7.s1(i6).X1(Long.valueOf(wkc.h(this.a).e()));
            ad0Var = new ad0(0, X1);
            user = X1;
        } else if (i5 > 0) {
            TLRPC.User X12 = ij7.s1(i6).X1(Long.valueOf(j));
            ad0Var = new ad0(0, X12);
            user = X12;
        } else {
            TLRPC.Chat M0 = ij7.s1(i6).M0(Long.valueOf(-j));
            ad0Var = new ad0(M0);
            user = M0;
        }
        mf0Var.g(user, ad0Var);
        TextView textView = new TextView(context);
        this.S1 = textView;
        zs8.w(textView, 1, 21.0f);
        textView.setText(ri3.s(i5 != 0 ? j : wkc.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, bm.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        q00Var.addView(textView, x2f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(fi6.M0(2131749745, null));
            context2 = context;
            r12 = 0;
            rxbVar2 = rxbVar;
        } else {
            textView2.setText(bm.H2(fi6.M0(2131750300, null), false, bm.M(2.6666667f), bm.M(1.0f)));
            r12 = 0;
            context2 = context;
            rxbVar2 = rxbVar;
            textView2.setOnClickListener(new k00(context, rxbVar, j, starGift, arrayList));
            h9f.b(textView2, 0.02f, 1.5f);
        }
        q00Var.addView(textView2, x2f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        h35 h35Var = new h35(this.a, rxbVar2, context2);
        h35Var.e0 = true;
        rxb rxbVar3 = rxbVar2;
        h35Var.h(starGift, true, false, false, false, false);
        h35Var.setImageSize(bm.M(84.0f));
        h35Var.setImageLayer(7);
        h35Var.K.setVisibility(8);
        h35Var.e.h(r12);
        h35Var.setRibbonTextOneOf(this.U1.d.availability_total);
        linearLayout2.addView(h35Var, x2f.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231246);
        imageView.setScaleX(-1.0f);
        xyb.s(imageView, vxb.g6, rxbVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, x2f.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        t00 t00Var = new t00(this, context, this.a, rxbVar3);
        this.T1 = t00Var;
        t00Var.d.removeView(t00Var.E);
        t00Var.e0 = true;
        t00Var.h(starGift, true, false, false, false, false);
        t00Var.setImageSize(bm.M(100.0f));
        t00Var.setImageLayer(7);
        t00Var.K.setVisibility(8);
        t00Var.e.h(r12);
        t00Var.setRibbonTextOneOf(this.U1.d.availability_total);
        t00Var.setRibbonText(fi6.M0(2131750270, r12));
        linearLayout2.addView(t00Var, x2f.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(fi6.M0(2131749768, r12));
        int i7 = vxb.s6;
        xyb.X(textView3, i7, rxbVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(14.0f);
        int i9 = vxb.X5;
        int u0 = vxb.u0(i9, rxbVar3);
        int i10 = vxb.A6;
        Drawable Y = vxb.Y(M, hp2.f(0.2f, u0, vxb.u0(i10, rxbVar3)));
        frameLayout.setBackground(Y);
        syb o = xyb.o(frameLayout, true);
        o.d = Y;
        o.e = r12;
        o.f = r12;
        ryb rybVar = new ryb();
        o.e = rybVar;
        rybVar.c(i9, i10, 3, 0.2f, rxbVar3);
        rybVar.g = xyb.t(Y);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(bm.o());
        xyb.X(textView4, i10, rxbVar3);
        textView4.setText(fi6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = zs8.l(frameLayout, textView4, x2f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(bm.o());
        xyb.X(l, i10, rxbVar3);
        l.setText(fi6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, x2f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View u00Var = new u00(context, i8);
        int M2 = bm.M(14.0f);
        int i11 = vxb.xi;
        Drawable Y2 = vxb.Y(M2, vxb.u0(i11, rxbVar3));
        tyb M3 = xyb.M(i11);
        u00Var.setBackground(Y2);
        xyb.j(u00Var, Y2, M3, null, rxbVar3);
        frameLayout.addView(u00Var, x2f.e(-1, -1, 119));
        v00 v00Var = new v00(context, i8);
        v00Var.setWillNotDraw(false);
        frameLayout.addView(v00Var, x2f.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(bm.o());
        textView5.setTextColor(-1);
        textView5.setText(fi6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        v00Var.addView(textView5, x2f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(bm.o());
        textView6.setTextColor(-1);
        textView6.setText(fi6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        v00Var.addView(textView6, x2f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        yz4 yz4Var = this.U1;
        if (yz4Var == null || yz4Var.f == null) {
            dd6Var = null;
        } else {
            dd6Var = new dd6(context, null);
            dd6Var.setTextSize(1, 13.0f);
            dd6Var.setGravity(17);
            xyb.X(dd6Var, i7, rxbVar3);
            dd6Var.setText(bm.U2(fi6.V(null, null, 2131750309, fi6.E(starGift.availability_total, ','), Integer.valueOf(this.U1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), bm.H2(bm.Q2(fi6.M0(2131750308, null), -1, 0, new i00(context, rxbVar3, starGift, (byte) 1), null), true, bm.M(2.6666667f), bm.M(1.0f)))));
            xyb.G(dd6Var, vxb.D6, rxbVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(bm.o());
                textView7.setGravity(17);
                textView7.setText(fi6.a0(null, null, 2131749746, starGift.title));
                textView7.setTextSize(1, 20.0f);
                xyb.X(textView7, i10, rxbVar3);
                linearLayout.addView(textView7, x2f.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                go4.u(14.0f, 2131749744, 1, textView8, null);
                xyb.X(textView8, i10, rxbVar3);
                linearLayout.addView(textView8, x2f.t(-1, -2, 17, 20, 0, 20, 16));
                pt8 pt8Var = new pt8(context, rxbVar3);
                pt8Var.a.l(fi6.M0(2131749752, null), false);
                pt8Var.b.setText(fi6.M0(2131749751, null));
                pt8Var.d.setVisibility(8);
                ImageView imageView2 = pt8Var.c;
                imageView2.setImageResource(2131232131);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                xyb.s(imageView2, i10, rxbVar3, mode);
                linearLayout.addView(pt8Var, x2f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                pt8 pt8Var2 = new pt8(context, rxbVar3);
                pt8Var2.a.l(fi6.M0(2131749750, null), false);
                pt8Var2.b.setText(fi6.M0(2131749749, null));
                pt8Var2.d.setVisibility(8);
                ImageView imageView3 = pt8Var2.c;
                imageView3.setImageResource(2131231808);
                xyb.s(imageView3, i10, rxbVar3, mode);
                linearLayout.addView(pt8Var2, x2f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                pt8 pt8Var3 = new pt8(context, rxbVar3);
                pt8Var3.a.l(fi6.M0(2131749748, null), false);
                pt8Var3.b.setText(fi6.M0(2131749747, null));
                pt8Var3.d.setVisibility(8);
                ImageView imageView4 = pt8Var3.c;
                imageView4.setImageResource(2131231919);
                xyb.s(imageView4, i10, rxbVar3, mode);
                linearLayout.addView(pt8Var3, x2f.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            o61Var.i(p4b.g2(fi6.M0(2131743446, null)), false, true);
            o61Var.setOnClickListener(new k1(this, (byte) 13));
            return;
        }
        linearLayout.addView(linearLayout2, x2f.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, x2f.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, x2f.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (dd6Var != null) {
            linearLayout.addView(dd6Var, x2f.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        yz4 yz4Var2 = this.U1;
        if (yz4Var2 != null && yz4Var2.g(currentTime)) {
            o61Var.i(fi6.M0(2131750291, null), false, true);
        } else {
            o61Var.i(fi6.M0(2131750296, null), false, true);
        }
        yz4 yz4Var3 = this.U1;
        if (yz4Var3 != null && yz4Var3.f != null) {
            boolean g = yz4Var3.g(currentTime);
            yz4 yz4Var4 = this.U1;
            if (g) {
                o61Var.g(fi6.a0(null, null, 2131750286, fi6.c0(yz4Var4.f.start_date - currentTime)), false);
            } else {
                o61Var.g(fi6.a0(null, null, 2131750272, fi6.c0(yz4Var4.f.end_date - currentTime)), false);
            }
        }
        o61Var.setOnClickListener(new k00(this, j, context, rxbVar3, t25Var, (byte) 1));
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.H0);
        this.V1 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    @Override
    public final void dismiss() {
        c05.c(this.a).n(this.O1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = hp2.f(0.1f, vxb.u0(vxb.c5, this.H0), vxb.u0(vxb.b5, this.H0));
            if (f != this.W1) {
                this.W1 = f;
                o0(f);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void q(yz4 yz4Var) {
        this.U1 = yz4Var;
    }
}
