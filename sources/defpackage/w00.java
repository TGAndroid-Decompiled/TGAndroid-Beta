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
public final class w00 extends wz0 implements g05 {
    public final long O1;
    public final q00 P1;
    public final LinearLayout Q1;
    public final r00 R1;
    public final TextView S1;
    public final t00 T1;
    public d05 U1;
    public vjc V1;
    public int W1;

    public w00(Context context, cyb cybVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, y25 y25Var, boolean z) {
        super(context, null, false, false, 1, cybVar);
        ad0 ad0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        cyb cybVar2;
        id6 id6Var;
        long j2 = starGift.id;
        this.O1 = j2;
        this.A1 = bm.M(6.0f);
        this.q1 = 0.2f;
        o0(hp2.f(0.1f, gyb.u0(gyb.c5, this.H0), gyb.u0(gyb.b5, this.H0)));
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
        o61 o61Var = new o61(cybVar, context, true);
        o61Var.f();
        FrameLayout.LayoutParams d = l3f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(o61Var, d);
        gg9 gg9Var = this.j1;
        int i3 = this.s0;
        gg9Var.setPadding(i3, 0, i3, bm.M(64.0f));
        this.V1.O(false);
        int i4 = z ? 220 : 208;
        this.U1 = h05.c(this.a).l(j2, this);
        r00 r00Var = new r00(this, context, cybVar, new uz(this, (byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), i4);
        this.R1 = r00Var;
        r00Var.d(new w3b(1, 1));
        r00Var.setPreviewingAttributes(arrayList);
        r00Var.removeView(r00Var.R);
        q00Var.addView(r00Var, 0, l3f.e(-1, i4, 48));
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(45.0f));
        q00Var.addView(mf0Var, l3f.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User X1 = oj7.s1(i6).X1(Long.valueOf(ilc.h(this.a).e()));
            ad0Var = new ad0(0, X1);
            user = X1;
        } else if (i5 > 0) {
            TLRPC.User X12 = oj7.s1(i6).X1(Long.valueOf(j));
            ad0Var = new ad0(0, X12);
            user = X12;
        } else {
            TLRPC.Chat M0 = oj7.s1(i6).M0(Long.valueOf(-j));
            ad0Var = new ad0(M0);
            user = M0;
        }
        mf0Var.g(user, ad0Var);
        TextView textView = new TextView(context);
        this.S1 = textView;
        ft8.w(textView, 1, 21.0f);
        textView.setText(si3.s(i5 != 0 ? j : ilc.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, bm.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        q00Var.addView(textView, l3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(ki6.M0(2131749745, null));
            context2 = context;
            r12 = 0;
            cybVar2 = cybVar;
        } else {
            textView2.setText(bm.H2(ki6.M0(2131750300, null), false, bm.M(2.6666667f), bm.M(1.0f)));
            r12 = 0;
            context2 = context;
            cybVar2 = cybVar;
            textView2.setOnClickListener(new k00(context, cybVar, j, starGift, arrayList));
            v9f.b(textView2, 0.02f, 1.5f);
        }
        q00Var.addView(textView2, l3f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        m35 m35Var = new m35(this.a, cybVar2, context2);
        m35Var.e0 = true;
        cyb cybVar3 = cybVar2;
        m35Var.h(starGift, true, false, false, false, false);
        m35Var.setImageSize(bm.M(84.0f));
        m35Var.setImageLayer(7);
        m35Var.K.setVisibility(8);
        m35Var.e.h(r12);
        m35Var.setRibbonTextOneOf(this.U1.d.availability_total);
        linearLayout2.addView(m35Var, l3f.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231246);
        imageView.setScaleX(-1.0f);
        izb.s(imageView, gyb.g6, cybVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, l3f.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        t00 t00Var = new t00(this, context, this.a, cybVar3);
        this.T1 = t00Var;
        t00Var.d.removeView(t00Var.E);
        t00Var.e0 = true;
        t00Var.h(starGift, true, false, false, false, false);
        t00Var.setImageSize(bm.M(100.0f));
        t00Var.setImageLayer(7);
        t00Var.K.setVisibility(8);
        t00Var.e.h(r12);
        t00Var.setRibbonTextOneOf(this.U1.d.availability_total);
        t00Var.setRibbonText(ki6.M0(2131750270, r12));
        linearLayout2.addView(t00Var, l3f.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(ki6.M0(2131749768, r12));
        int i7 = gyb.s6;
        izb.X(textView3, i7, cybVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(14.0f);
        int i9 = gyb.X5;
        int u0 = gyb.u0(i9, cybVar3);
        int i10 = gyb.A6;
        Drawable Y = gyb.Y(M, hp2.f(0.2f, u0, gyb.u0(i10, cybVar3)));
        frameLayout.setBackground(Y);
        dzb o = izb.o(frameLayout, true);
        o.d = Y;
        o.e = r12;
        o.f = r12;
        czb czbVar = new czb();
        o.e = czbVar;
        czbVar.c(i9, i10, 3, 0.2f, cybVar3);
        czbVar.g = izb.t(Y);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(bm.o());
        izb.X(textView4, i10, cybVar3);
        textView4.setText(ki6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = ft8.l(frameLayout, textView4, l3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(bm.o());
        izb.X(l, i10, cybVar3);
        l.setText(ki6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, l3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View u00Var = new u00(context, i8);
        int M2 = bm.M(14.0f);
        int i11 = gyb.xi;
        Drawable Y2 = gyb.Y(M2, gyb.u0(i11, cybVar3));
        ezb M3 = izb.M(i11);
        u00Var.setBackground(Y2);
        izb.j(u00Var, Y2, M3, null, cybVar3);
        frameLayout.addView(u00Var, l3f.e(-1, -1, 119));
        v00 v00Var = new v00(context, i8);
        v00Var.setWillNotDraw(false);
        frameLayout.addView(v00Var, l3f.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(bm.o());
        textView5.setTextColor(-1);
        textView5.setText(ki6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        v00Var.addView(textView5, l3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(bm.o());
        textView6.setTextColor(-1);
        textView6.setText(ki6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        v00Var.addView(textView6, l3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        d05 d05Var = this.U1;
        if (d05Var == null || d05Var.f == null) {
            id6Var = null;
        } else {
            id6Var = new id6(context, null);
            id6Var.setTextSize(1, 13.0f);
            id6Var.setGravity(17);
            izb.X(id6Var, i7, cybVar3);
            id6Var.setText(bm.U2(ki6.V(null, null, 2131750309, ki6.E(starGift.availability_total, ','), Integer.valueOf(this.U1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), bm.H2(bm.Q2(ki6.M0(2131750308, null), -1, 0, new i00(context, cybVar3, starGift, (byte) 1), null), true, bm.M(2.6666667f), bm.M(1.0f)))));
            izb.G(id6Var, gyb.D6, cybVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(bm.o());
                textView7.setGravity(17);
                textView7.setText(ki6.a0(null, null, 2131749746, starGift.title));
                textView7.setTextSize(1, 20.0f);
                izb.X(textView7, i10, cybVar3);
                linearLayout.addView(textView7, l3f.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                jo4.u(14.0f, 2131749744, 1, textView8, null);
                izb.X(textView8, i10, cybVar3);
                linearLayout.addView(textView8, l3f.t(-1, -2, 17, 20, 0, 20, 16));
                vt8 vt8Var = new vt8(context, cybVar3);
                vt8Var.a.l(ki6.M0(2131749752, null), false);
                vt8Var.b.setText(ki6.M0(2131749751, null));
                vt8Var.d.setVisibility(8);
                ImageView imageView2 = vt8Var.c;
                imageView2.setImageResource(2131232131);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                izb.s(imageView2, i10, cybVar3, mode);
                linearLayout.addView(vt8Var, l3f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                vt8 vt8Var2 = new vt8(context, cybVar3);
                vt8Var2.a.l(ki6.M0(2131749750, null), false);
                vt8Var2.b.setText(ki6.M0(2131749749, null));
                vt8Var2.d.setVisibility(8);
                ImageView imageView3 = vt8Var2.c;
                imageView3.setImageResource(2131231808);
                izb.s(imageView3, i10, cybVar3, mode);
                linearLayout.addView(vt8Var2, l3f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                vt8 vt8Var3 = new vt8(context, cybVar3);
                vt8Var3.a.l(ki6.M0(2131749748, null), false);
                vt8Var3.b.setText(ki6.M0(2131749747, null));
                vt8Var3.d.setVisibility(8);
                ImageView imageView4 = vt8Var3.c;
                imageView4.setImageResource(2131231919);
                izb.s(imageView4, i10, cybVar3, mode);
                linearLayout.addView(vt8Var3, l3f.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            o61Var.i(v4b.g2(ki6.M0(2131743446, null)), false, true);
            o61Var.setOnClickListener(new k1(this, (byte) 13));
            return;
        }
        linearLayout.addView(linearLayout2, l3f.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, l3f.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, l3f.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (id6Var != null) {
            linearLayout.addView(id6Var, l3f.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        d05 d05Var2 = this.U1;
        if (d05Var2 != null && d05Var2.g(currentTime)) {
            o61Var.i(ki6.M0(2131750291, null), false, true);
        } else {
            o61Var.i(ki6.M0(2131750296, null), false, true);
        }
        d05 d05Var3 = this.U1;
        if (d05Var3 != null && d05Var3.f != null) {
            boolean g = d05Var3.g(currentTime);
            d05 d05Var4 = this.U1;
            if (g) {
                o61Var.g(ki6.a0(null, null, 2131750286, ki6.c0(d05Var4.f.start_date - currentTime)), false);
            } else {
                o61Var.g(ki6.a0(null, null, 2131750272, ki6.c0(d05Var4.f.end_date - currentTime)), false);
            }
        }
        o61Var.setOnClickListener(new k00(this, j, context, cybVar3, y25Var, (byte) 1));
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.H0);
        this.V1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    @Override
    public final void dismiss() {
        h05.c(this.a).n(this.O1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = hp2.f(0.1f, gyb.u0(gyb.c5, this.H0), gyb.u0(gyb.b5, this.H0));
            if (f != this.W1) {
                this.W1 = f;
                o0(f);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void q(d05 d05Var) {
        this.U1 = d05Var;
    }
}
