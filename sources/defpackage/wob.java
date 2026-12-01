package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wob extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final atb c;
    public final mna d;
    public final bc0 e;
    public final ne0 f;
    public final pm8 h;
    public final hn n;
    public z77 r;
    public boolean s;
    public boolean w;
    public vhc x;
    public boolean y;

    public wob(int i, long j, atb atbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = atbVar;
        setOrientation(1);
        k91 k91Var = new k91((byte) 9, context, this);
        k91Var.U(er8.d(null, i, j, etb.I.o()));
        mna mnaVar = new mna(context, i);
        this.d = mnaVar;
        k91Var.addView(mnaVar, vxe.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.f = ne0Var;
        ne0Var.setRoundRadius(gl.M(21.0f));
        k91Var.addView(ne0Var, vxe.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(k91Var, vxe.r(-1, -2, 7));
        pm8 pm8Var = new pm8(context, 0, null, atbVar);
        this.h = pm8Var;
        EditTextBoldCursor textView = pm8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        pm8Var.setTextRight(114);
        ImageView k = nf4.k(context, 2131231792);
        cub.s(k, etb.y6, atbVar, PorterDuff.Mode.SRC_IN);
        pm8Var.addView(k, vxe.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        g4f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        hn hnVar = new hn(context, false, true, false);
        this.n = hnVar;
        hnVar.n = false;
        hnVar.setTypeface(gl.o());
        cub.U(hnVar, etb.q7, atbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(17);
        hnVar.setAllowCancel(true);
        hnVar.setScaleProperty(0.6f);
        pm8Var.addView(hnVar, vxe.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new uk6(this, (byte) 17));
        addView(pm8Var, vxe.r(-1, -2, 7));
        mnaVar.setDelegate(new qob(this, textView, (byte) 0));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.atb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wob.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, atb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, atb atbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        fg7 s1 = fg7.s1(i);
        s1.M0(Long.valueOf(-j));
        yx0 h = nm9.h(1, atbVar, context, true);
        LinearLayout i3 = nm9.i(context, 1);
        h.N = i3;
        LinearLayout linearLayout = new LinearLayout(context);
        int i4 = etb.G6;
        TextView b = v5f.b(context, 20.0f, i4, true, null);
        b.setText(ue6.M0(2131748373, null));
        linearLayout.addView(b, vxe.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        cub.s(imageView, i4, atbVar, PorterDuff.Mode.SRC_IN);
        int i5 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i5, atbVar), 1, gl.M(18.0f));
        ytb M = cub.M(i5);
        imageView.setBackground(f0);
        cub.j(imageView, f0, null, M, atbVar);
        linearLayout.addView(imageView, vxe.t(32, 32, 21, 0, 0, 10, 0));
        i3.addView(linearLayout, vxe.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final o51 i6 = psb.i(24, atbVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748378;
        } else if (z3) {
            i2 = 2131748379;
        } else {
            i2 = 2131748380;
        }
        i6.setText(ue6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        wob wobVar = new wob(i, j, atbVar, context);
        wobVar.setClipToOutline(true);
        wobVar.setOutlineProvider(new ViewOutlineProvider());
        cub.h(etb.d6, atbVar, wobVar);
        wobVar.a(user, str, z, z2, new vhc() {
            @Override
            public final void a(Object obj) {
                int i7;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i7 = 2131748378;
                } else if (z6) {
                    i7 = 2131748379;
                } else {
                    i7 = 2131748380;
                }
                i6.i(ue6.M0(i7, null), true, true);
            }
        });
        i3.addView(wobVar, vxe.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        nqb nqbVar = new nqb(22, atbVar, context);
        if (rgc.D(user)) {
            a0 = ue6.M0(2131748375, null);
        } else {
            a0 = ue6.a0(null, null, 2131748374, rgc.r(user));
        }
        nqbVar.setText(a0);
        i3.addView(nqbVar, vxe.t(-1, -2, 7, 0, 0, 0, 0));
        i3.addView(i6, vxe.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(etb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i6.setOnClickListener(new ng1(i6, wobVar, s1, j, user, strArr, i, h, z4, atbVar));
        imageView.setOnClickListener(new qg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = wobVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, vhc vhcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = fg7.s1(i2).y1(user.id);
        fg7 s1 = fg7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        z77 z77Var = new z77(i2, tL_message, true, false);
        this.r = z77Var;
        z77Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = gl.q;
        spannableStringBuilder.setSpan(new o88((int) Math.min(point.x * 0.5f, gl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new o88((int) Math.min(point.x * 0.44f, gl.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        mna mnaVar = this.d;
        mnaVar.f6 = z3;
        if (ae2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        mnaVar.k6 = z4;
        this.r.n0(null);
        mnaVar.z3(this.r, null, false, false, false, false);
        bc0 bc0Var = this.e;
        bc0Var.q(user);
        this.f.g(user, bc0Var);
        this.x = vhcVar;
        this.y = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748377;
        } else {
            i = 2131748376;
        }
        this.h.o(str, ue6.M0(i, null), false);
        this.y = false;
    }
}
