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
public final class w00 extends wz0 implements pz4 {
    public final long O1;
    public final q00 P1;
    public final LinearLayout Q1;
    public final r00 R1;
    public final TextView S1;
    public final t00 T1;
    public mz4 U1;
    public bic V1;
    public int W1;

    public w00(Context context, iwb iwbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, g25 g25Var, boolean z) {
        super(context, null, false, false, 1, iwbVar);
        zc0 zc0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        iwb iwbVar2;
        ic6 ic6Var;
        long j2 = starGift.id;
        this.O1 = j2;
        this.A1 = bm.M(6.0f);
        this.q1 = 0.2f;
        o0(vo2.f(0.1f, nwb.w0(nwb.i5, this.H0), nwb.w0(nwb.h5, this.H0)));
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
        l61 l61Var = new l61(iwbVar, context, true);
        l61Var.f();
        FrameLayout.LayoutParams d = k1f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(l61Var, d);
        hf9 hf9Var = this.j1;
        int i3 = this.s0;
        hf9Var.setPadding(i3, 0, i3, bm.M(64.0f));
        this.V1.O(false);
        int i4 = z ? 220 : 208;
        this.U1 = qz4.c(this.a).l(j2, this);
        r00 r00Var = new r00(this, context, iwbVar, new bz(this, (byte) 2), new g20((byte) 1), new g20((byte) 1), new g20((byte) 1), new g20((byte) 1), new g20((byte) 1), new g20((byte) 1), i4);
        this.R1 = r00Var;
        r00Var.d(new j2b(1, 1));
        r00Var.setPreviewingAttributes(arrayList);
        r00Var.removeView(r00Var.R);
        q00Var.addView(r00Var, 0, k1f.e(-1, i4, 48));
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(bm.M(45.0f));
        q00Var.addView(lf0Var, k1f.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User X1 = xi7.s1(i6).X1(Long.valueOf(njc.h(this.a).e()));
            zc0Var = new zc0(0, X1);
            user = X1;
        } else if (i5 > 0) {
            TLRPC.User X12 = xi7.s1(i6).X1(Long.valueOf(j));
            zc0Var = new zc0(0, X12);
            user = X12;
        } else {
            TLRPC.Chat M0 = xi7.s1(i6).M0(Long.valueOf(-j));
            zc0Var = new zc0(M0);
            user = M0;
        }
        lf0Var.g(user, zc0Var);
        TextView textView = new TextView(context);
        this.S1 = textView;
        js8.v(textView, 1, 21.0f);
        textView.setText(gi3.s(i5 != 0 ? j : njc.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, bm.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        q00Var.addView(textView, k1f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(kh6.M0(2131749748, null));
            context2 = context;
            r12 = 0;
            iwbVar2 = iwbVar;
        } else {
            textView2.setText(bm.H2(kh6.M0(2131750303, null), false, bm.M(2.6666667f), bm.M(1.0f)));
            r12 = 0;
            context2 = context;
            iwbVar2 = iwbVar;
            textView2.setOnClickListener(new k00(context, iwbVar, j, starGift, arrayList));
            w7f.b(textView2, 0.02f, 1.5f);
        }
        q00Var.addView(textView2, k1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        u25 u25Var = new u25(this.a, iwbVar2, context2);
        u25Var.e0 = true;
        iwb iwbVar3 = iwbVar2;
        u25Var.h(starGift, true, false, false, false, false);
        u25Var.setImageSize(bm.M(84.0f));
        u25Var.setImageLayer(7);
        u25Var.K.setVisibility(8);
        u25Var.e.h(r12);
        u25Var.setRibbonTextOneOf(this.U1.d.availability_total);
        linearLayout2.addView(u25Var, k1f.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231246);
        imageView.setScaleX(-1.0f);
        lxb.s(imageView, nwb.m6, iwbVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, k1f.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        t00 t00Var = new t00(this, context, this.a, iwbVar3);
        this.T1 = t00Var;
        t00Var.d.removeView(t00Var.E);
        t00Var.e0 = true;
        t00Var.h(starGift, true, false, false, false, false);
        t00Var.setImageSize(bm.M(100.0f));
        t00Var.setImageLayer(7);
        t00Var.K.setVisibility(8);
        t00Var.e.h(r12);
        t00Var.setRibbonTextOneOf(this.U1.d.availability_total);
        t00Var.setRibbonText(kh6.M0(2131750273, r12));
        linearLayout2.addView(t00Var, k1f.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(kh6.M0(2131749771, r12));
        int i7 = nwb.y6;
        lxb.X(textView3, i7, iwbVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(14.0f);
        int i9 = nwb.d6;
        int w0 = nwb.w0(i9, iwbVar3);
        int i10 = nwb.G6;
        Drawable b0 = nwb.b0(M, vo2.f(0.2f, w0, nwb.w0(i10, iwbVar3)));
        frameLayout.setBackground(b0);
        gxb o = lxb.o(frameLayout, true);
        o.d = b0;
        o.e = r12;
        o.f = r12;
        fxb fxbVar = new fxb();
        o.e = fxbVar;
        fxbVar.c(i9, i10, 3, 0.2f, iwbVar3);
        fxbVar.g = lxb.t(b0);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(bm.o());
        lxb.X(textView4, i10, iwbVar3);
        textView4.setText(kh6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = js8.l(frameLayout, textView4, k1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(bm.o());
        lxb.X(l, i10, iwbVar3);
        l.setText(kh6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, k1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View u00Var = new u00(context, i8);
        int M2 = bm.M(14.0f);
        int i11 = nwb.Di;
        Drawable b02 = nwb.b0(M2, nwb.w0(i11, iwbVar3));
        hxb M3 = lxb.M(i11);
        u00Var.setBackground(b02);
        lxb.j(u00Var, b02, M3, null, iwbVar3);
        frameLayout.addView(u00Var, k1f.e(-1, -1, 119));
        v00 v00Var = new v00(context, i8);
        v00Var.setWillNotDraw(false);
        frameLayout.addView(v00Var, k1f.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(bm.o());
        textView5.setTextColor(-1);
        textView5.setText(kh6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        v00Var.addView(textView5, k1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(bm.o());
        textView6.setTextColor(-1);
        textView6.setText(kh6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        v00Var.addView(textView6, k1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        mz4 mz4Var = this.U1;
        if (mz4Var == null || mz4Var.f == null) {
            ic6Var = null;
        } else {
            ic6Var = new ic6(context, null);
            ic6Var.setTextSize(1, 13.0f);
            ic6Var.setGravity(17);
            lxb.X(ic6Var, i7, iwbVar3);
            ic6Var.setText(bm.U2(kh6.V(null, null, 2131750312, kh6.E(starGift.availability_total, ','), Integer.valueOf(this.U1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), bm.H2(bm.Q2(kh6.M0(2131750311, null), -1, 0, new i00(context, iwbVar3, starGift, (byte) 1), null), true, bm.M(2.6666667f), bm.M(1.0f)))));
            lxb.G(ic6Var, nwb.J6, iwbVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(bm.o());
                textView7.setGravity(17);
                textView7.setText(kh6.a0(null, null, 2131749749, starGift.title));
                textView7.setTextSize(1, 20.0f);
                lxb.X(textView7, i10, iwbVar3);
                linearLayout.addView(textView7, k1f.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                bh4.u(14.0f, 2131749747, 1, textView8, null);
                lxb.X(textView8, i10, iwbVar3);
                linearLayout.addView(textView8, k1f.t(-1, -2, 17, 20, 0, 20, 16));
                zs8 zs8Var = new zs8(context, iwbVar3);
                zs8Var.a.l(kh6.M0(2131749755, null), false);
                zs8Var.b.setText(kh6.M0(2131749754, null));
                zs8Var.d.setVisibility(8);
                ImageView imageView2 = zs8Var.c;
                imageView2.setImageResource(2131232131);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                lxb.s(imageView2, i10, iwbVar3, mode);
                linearLayout.addView(zs8Var, k1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                zs8 zs8Var2 = new zs8(context, iwbVar3);
                zs8Var2.a.l(kh6.M0(2131749753, null), false);
                zs8Var2.b.setText(kh6.M0(2131749752, null));
                zs8Var2.d.setVisibility(8);
                ImageView imageView3 = zs8Var2.c;
                imageView3.setImageResource(2131231808);
                lxb.s(imageView3, i10, iwbVar3, mode);
                linearLayout.addView(zs8Var2, k1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                zs8 zs8Var3 = new zs8(context, iwbVar3);
                zs8Var3.a.l(kh6.M0(2131749751, null), false);
                zs8Var3.b.setText(kh6.M0(2131749750, null));
                zs8Var3.d.setVisibility(8);
                ImageView imageView4 = zs8Var3.c;
                imageView4.setImageResource(2131231919);
                lxb.s(imageView4, i10, iwbVar3, mode);
                linearLayout.addView(zs8Var3, k1f.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            l61Var.i(h3b.f2(kh6.M0(2131743476, null)), false, true);
            l61Var.setOnClickListener(new k1(this, (byte) 13));
            return;
        }
        linearLayout.addView(linearLayout2, k1f.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, k1f.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, k1f.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (ic6Var != null) {
            linearLayout.addView(ic6Var, k1f.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        mz4 mz4Var2 = this.U1;
        if (mz4Var2 != null && mz4Var2.g(currentTime)) {
            l61Var.i(kh6.M0(2131750294, null), false, true);
        } else {
            l61Var.i(kh6.M0(2131750299, null), false, true);
        }
        mz4 mz4Var3 = this.U1;
        if (mz4Var3 != null && mz4Var3.f != null) {
            boolean g = mz4Var3.g(currentTime);
            mz4 mz4Var4 = this.U1;
            if (g) {
                l61Var.g(kh6.a0(null, null, 2131750289, kh6.c0(mz4Var4.f.start_date - currentTime)), false);
            } else {
                l61Var.g(kh6.a0(null, null, 2131750275, kh6.c0(mz4Var4.f.end_date - currentTime)), false);
            }
        }
        l61Var.setOnClickListener(new k00(this, j, context, iwbVar3, g25Var, (byte) 1));
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.H0);
        this.V1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    @Override
    public final void dismiss() {
        qz4.c(this.a).n(this.O1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = vo2.f(0.1f, nwb.w0(nwb.i5, this.H0), nwb.w0(nwb.h5, this.H0));
            if (f != this.W1) {
                this.W1 = f;
                o0(f);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void q(mz4 mz4Var) {
        this.U1 = mz4Var;
    }
}
