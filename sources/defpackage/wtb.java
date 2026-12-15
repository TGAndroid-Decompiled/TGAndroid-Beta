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
public final class wtb extends LinearLayout {
    public final int a;
    public final long b;
    public final zra c;
    public final ad0 d;
    public final mf0 e;
    public final uq8 f;
    public final jo h;
    public bb7 n;
    public boolean r;
    public boolean s;
    public zmc w;
    public boolean x;
    public float y;

    public wtb(int i, long j, ayb aybVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ka1 ka1Var = new ka1((byte) 9, context, this);
        ka1Var.P(kv8.d(null, i, j, eyb.I.o()));
        zra zraVar = new zra(context, i);
        this.c = zraVar;
        ka1Var.addView(zraVar, j3f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        ka1Var.addView(mf0Var, j3f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ka1Var, j3f.r(-1, -2, 7));
        uq8 uq8Var = new uq8(context, 0, null, aybVar);
        this.f = uq8Var;
        EditTextBoldCursor textView = uq8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        uq8Var.setTextRight(114);
        ImageView k = jo4.k(context, 2131231793);
        gzb.s(k, eyb.s6, aybVar, PorterDuff.Mode.SRC_IN);
        uq8Var.addView(k, j3f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        t9f.a(k);
        k.setOnClickListener(new k(textView, (byte) 3));
        jo joVar = new jo(context, false, true, false);
        this.h = joVar;
        joVar.n = false;
        joVar.setTypeface(bm.o());
        gzb.U(joVar, eyb.k7, aybVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(17);
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        uq8Var.addView(joVar, j3f.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new qm6(this, (byte) 19));
        addView(uq8Var, j3f.r(-1, -2, 7));
        zraVar.setDelegate(new fza(this, textView, false, (byte) 3));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.ayb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, ayb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, ayb aybVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        mj7 s1 = mj7.s1(i);
        s1.M0(Long.valueOf(-j));
        vy0 g = qs9.g(1, aybVar, context, true);
        LinearLayout i3 = qs9.i(context, 1);
        g.N = i3;
        LinearLayout linearLayout = new LinearLayout(context);
        int i4 = eyb.A6;
        TextView b = mbf.b(context, 20.0f, i4, true, null);
        b.setText(ii6.M0(2131748345, null));
        linearLayout.addView(b, j3f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        gzb.s(imageView, i4, aybVar, PorterDuff.Mode.SRC_IN);
        int i5 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i5, aybVar), 1, bm.M(18.0f));
        czb M = gzb.M(i5);
        imageView.setBackground(c0);
        gzb.j(imageView, c0, null, M, aybVar);
        linearLayout.addView(imageView, j3f.t(32, 32, 21, 0, 0, 10, 0));
        i3.addView(linearLayout, j3f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final o61 i6 = l4c.i(24, aybVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748350;
        } else if (z3) {
            i2 = 2131748351;
        } else {
            i2 = 2131748352;
        }
        i6.setText(ii6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        wtb wtbVar = new wtb(i, j, aybVar, context);
        wtbVar.setClipToOutline(true);
        wtbVar.setOutlineProvider(new ViewOutlineProvider());
        gzb.h(eyb.X5, aybVar, wtbVar);
        wtbVar.a(user, str, z, z2, new zmc() {
            @Override
            public final void a(Object obj) {
                int i7;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i7 = 2131748350;
                } else if (z6) {
                    i7 = 2131748351;
                } else {
                    i7 = 2131748352;
                }
                i6.i(ii6.M0(i7, null), true, true);
            }
        });
        i3.addView(wtbVar, j3f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        ovb ovbVar = new ovb(22, aybVar, context);
        if (tlc.D(user)) {
            a0 = ii6.M0(2131748347, null);
        } else {
            a0 = ii6.a0(null, null, 2131748346, tlc.r(user));
        }
        ovbVar.setText(a0);
        i3.addView(ovbVar, j3f.t(-1, -2, 7, 0, 0, 0, 0));
        i3.addView(i6, j3f.t(-1, 48, 7, 14, 19, 14, 12));
        g.O0 = true;
        g.p0(eyb.U6);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i6.setOnClickListener(new lh1(i6, wtbVar, s1, j, user, strArr, i, g, z4, aybVar));
        imageView.setOnClickListener(new lh(g, (byte) 6));
        g.show();
        EditTextBoldCursor textView = wtbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, zmc zmcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = mj7.s1(i2).y1(user.id);
        mj7 s1 = mj7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        bb7 bb7Var = new bb7(i2, tL_message, true, false);
        this.n = bb7Var;
        bb7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = bm.q;
        spannableStringBuilder.setSpan(new vc8((int) Math.min(point.x * 0.5f, bm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new vc8((int) Math.min(point.x * 0.44f, bm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = mj7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        zra zraVar = this.c;
        zraVar.i6 = z3;
        if (bf2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        zraVar.n6 = z4;
        this.n.n0(null);
        zraVar.B3(this.n, null, false, false, false, false);
        ad0 ad0Var = this.d;
        ad0Var.q(user);
        this.e.g(user, ad0Var);
        this.w = zmcVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748349;
        } else {
            i = 2131748348;
        }
        this.f.o(str, ii6.M0(i, null), false);
        this.x = false;
    }
}
