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
public final class yz extends zy0 implements cy4 {
    public final long O1;
    public final sz P1;
    public final LinearLayout Q1;
    public final tz R1;
    public final TextView S1;
    public final vz T1;
    public zx4 U1;
    public oec V1;
    public int W1;

    public yz(Context context, ysb ysbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, tz4 tz4Var, boolean z) {
        super(context, null, false, false, 1, ysbVar);
        bc0 bc0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        ysb ysbVar2;
        t96 t96Var;
        long j2 = starGift.id;
        this.O1 = j2;
        this.A1 = gl.M(6.0f);
        this.q1 = 0.2f;
        o0(yn2.f(0.1f, ctb.v0(ctb.i5, this.H0), ctb.v0(ctb.h5, this.H0)));
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        sz szVar = new sz(this, context);
        this.P1 = szVar;
        linearLayout.addView(szVar);
        o51 o51Var = new o51(ysbVar, context, true);
        o51Var.f();
        FrameLayout.LayoutParams d = uxe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(o51Var, d);
        tb9 tb9Var = this.j1;
        int i3 = this.s0;
        tb9Var.setPadding(i3, 0, i3, gl.M(64.0f));
        this.V1.O(false);
        int i4 = z ? 220 : 208;
        this.U1 = dy4.c(this.a).l(j2, this);
        tz tzVar = new tz(this, context, ysbVar, new rz(this, (byte) 0), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1), i4);
        this.R1 = tzVar;
        tzVar.d(new yya(1, 1));
        tzVar.setPreviewingAttributes(arrayList);
        tzVar.removeView(tzVar.Q);
        szVar.addView(tzVar, 0, uxe.e(-1, i4, 48));
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(45.0f));
        szVar.addView(ne0Var, uxe.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User X1 = fg7.s1(i6).X1(Long.valueOf(bgc.h(this.a).e()));
            bc0Var = new bc0(0, X1);
            user = X1;
        } else if (i5 > 0) {
            TLRPC.User X12 = fg7.s1(i6).X1(Long.valueOf(j));
            bc0Var = new bc0(0, X12);
            user = X12;
        } else {
            TLRPC.Chat M0 = fg7.s1(i6).M0(Long.valueOf(-j));
            bc0Var = new bc0(M0);
            user = M0;
        }
        ne0Var.g(user, bc0Var);
        TextView textView = new TextView(context);
        this.S1 = textView;
        yo8.v(textView, 1, 21.0f);
        textView.setText(bh3.s(i5 != 0 ? j : bgc.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, gl.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        szVar.addView(textView, uxe.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(ve6.M0(2131749746, null));
            context2 = context;
            r12 = 0;
            ysbVar2 = ysbVar;
        } else {
            textView2.setText(gl.F2(ve6.M0(2131750302, null), false, gl.M(2.6666667f), gl.M(1.0f)));
            r12 = 0;
            context2 = context;
            ysbVar2 = ysbVar;
            textView2.setOnClickListener(new lz(context, ysbVar, j, starGift, arrayList));
            f4f.b(textView2, 0.02f, 1.5f);
        }
        szVar.addView(textView2, uxe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        h05 h05Var = new h05(this.a, ysbVar2, context2);
        h05Var.d0 = true;
        ysb ysbVar3 = ysbVar2;
        h05Var.h(starGift, true, false, false, false, false);
        h05Var.setImageSize(gl.M(84.0f));
        h05Var.setImageLayer(7);
        h05Var.K.setVisibility(8);
        h05Var.e.g(r12);
        h05Var.setRibbonTextOneOf(this.U1.d.availability_total);
        linearLayout2.addView(h05Var, uxe.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231246);
        imageView.setScaleX(-1.0f);
        aub.s(imageView, ctb.m6, ysbVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, uxe.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        vz vzVar = new vz(this, context, this.a, ysbVar3);
        this.T1 = vzVar;
        vzVar.d.removeView(vzVar.E);
        vzVar.d0 = true;
        vzVar.h(starGift, true, false, false, false, false);
        vzVar.setImageSize(gl.M(100.0f));
        vzVar.setImageLayer(7);
        vzVar.K.setVisibility(8);
        vzVar.e.g(r12);
        vzVar.setRibbonTextOneOf(this.U1.d.availability_total);
        vzVar.setRibbonText(ve6.M0(2131750272, r12));
        linearLayout2.addView(vzVar, uxe.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(ve6.M0(2131749769, r12));
        int i7 = ctb.y6;
        aub.X(textView3, i7, ysbVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(14.0f);
        int i9 = ctb.d6;
        int v0 = ctb.v0(i9, ysbVar3);
        int i10 = ctb.G6;
        Drawable b0 = ctb.b0(M, yn2.f(0.2f, v0, ctb.v0(i10, ysbVar3)));
        frameLayout.setBackground(b0);
        vtb o = aub.o(frameLayout, true);
        o.d = b0;
        o.e = r12;
        o.f = r12;
        utb utbVar = new utb();
        o.e = utbVar;
        utbVar.c(i9, i10, 3, 0.2f, ysbVar3);
        utbVar.g = aub.t(b0);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(gl.o());
        aub.X(textView4, i10, ysbVar3);
        textView4.setText(ve6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = yo8.l(frameLayout, textView4, uxe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(gl.o());
        aub.X(l, i10, ysbVar3);
        l.setText(ve6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, uxe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View wzVar = new wz(context, i8);
        int M2 = gl.M(14.0f);
        int i11 = ctb.Fi;
        Drawable b02 = ctb.b0(M2, ctb.v0(i11, ysbVar3));
        wtb M3 = aub.M(i11);
        wzVar.setBackground(b02);
        aub.j(wzVar, b02, M3, null, ysbVar3);
        frameLayout.addView(wzVar, uxe.e(-1, -1, 119));
        xz xzVar = new xz(context, i8);
        xzVar.setWillNotDraw(false);
        frameLayout.addView(xzVar, uxe.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(gl.o());
        textView5.setTextColor(-1);
        textView5.setText(ve6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        xzVar.addView(textView5, uxe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(gl.o());
        textView6.setTextColor(-1);
        textView6.setText(ve6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        xzVar.addView(textView6, uxe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        zx4 zx4Var = this.U1;
        if (zx4Var == null || zx4Var.f == null) {
            t96Var = null;
        } else {
            t96Var = new t96(context, null);
            t96Var.setTextSize(1, 13.0f);
            t96Var.setGravity(17);
            aub.X(t96Var, i7, ysbVar3);
            t96Var.setText(gl.S2(ve6.V(null, null, 2131750311, ve6.E(starGift.availability_total, ','), Integer.valueOf(this.U1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), gl.F2(gl.O2(ve6.M0(2131750310, null), -1, 0, new jz(context, ysbVar3, starGift, (byte) 1), null), true, gl.M(2.6666667f), gl.M(1.0f)))));
            aub.G(t96Var, ctb.J6, ysbVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(gl.o());
                textView7.setGravity(17);
                textView7.setText(ve6.a0(null, null, 2131749747, starGift.title));
                textView7.setTextSize(1, 20.0f);
                aub.X(textView7, i10, ysbVar3);
                linearLayout.addView(textView7, uxe.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                of4.v(14.0f, 2131749745, 1, textView8, null);
                aub.X(textView8, i10, ysbVar3);
                linearLayout.addView(textView8, uxe.t(-1, -2, 17, 20, 0, 20, 16));
                op8 op8Var = new op8(context, ysbVar3);
                op8Var.a.l(ve6.M0(2131749753, null), false);
                op8Var.b.setText(ve6.M0(2131749752, null));
                op8Var.d.setVisibility(8);
                ImageView imageView2 = op8Var.c;
                imageView2.setImageResource(2131232129);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                aub.s(imageView2, i10, ysbVar3, mode);
                linearLayout.addView(op8Var, uxe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                op8 op8Var2 = new op8(context, ysbVar3);
                op8Var2.a.l(ve6.M0(2131749751, null), false);
                op8Var2.b.setText(ve6.M0(2131749750, null));
                op8Var2.d.setVisibility(8);
                ImageView imageView3 = op8Var2.c;
                imageView3.setImageResource(2131231807);
                aub.s(imageView3, i10, ysbVar3, mode);
                linearLayout.addView(op8Var2, uxe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                op8 op8Var3 = new op8(context, ysbVar3);
                op8Var3.a.l(ve6.M0(2131749749, null), false);
                op8Var3.b.setText(ve6.M0(2131749748, null));
                op8Var3.d.setVisibility(8);
                ImageView imageView4 = op8Var3.c;
                imageView4.setImageResource(2131231918);
                aub.s(imageView4, i10, ysbVar3, mode);
                linearLayout.addView(op8Var3, uxe.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            o51Var.i(wza.f2(ve6.M0(2131743535, null)), false, true);
            o51Var.setOnClickListener(new k1(this, (byte) 12));
            return;
        }
        linearLayout.addView(linearLayout2, uxe.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, uxe.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, uxe.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (t96Var != null) {
            linearLayout.addView(t96Var, uxe.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        zx4 zx4Var2 = this.U1;
        if (zx4Var2 != null && zx4Var2.g(currentTime)) {
            o51Var.i(ve6.M0(2131750293, null), false, true);
        } else {
            o51Var.i(ve6.M0(2131750298, null), false, true);
        }
        zx4 zx4Var3 = this.U1;
        if (zx4Var3 != null && zx4Var3.f != null) {
            boolean g = zx4Var3.g(currentTime);
            zx4 zx4Var4 = this.U1;
            if (g) {
                o51Var.g(ve6.a0(null, null, 2131750288, ve6.c0(zx4Var4.f.start_date - currentTime)), false);
            } else {
                o51Var.g(ve6.a0(null, null, 2131750274, ve6.c0(zx4Var4.f.end_date - currentTime)), false);
            }
        }
        o51Var.setOnClickListener(new lz(this, j, context, ysbVar3, tz4Var, (byte) 1));
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.H0);
        this.V1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    @Override
    public final void dismiss() {
        dy4.c(this.a).n(this.O1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = yn2.f(0.1f, ctb.v0(ctb.i5, this.H0), ctb.v0(ctb.h5, this.H0));
            if (f != this.W1) {
                this.W1 = f;
                o0(f);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void q(zx4 zx4Var) {
        this.U1 = zx4Var;
    }
}
