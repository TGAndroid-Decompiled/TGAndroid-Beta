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
public final class ztb extends LinearLayout {
    public final int a;
    public final long b;
    public final bsa c;
    public final ad0 d;
    public final mf0 e;
    public final wq8 f;
    public final jo h;
    public db7 n;
    public boolean r;
    public boolean s;
    public cnc w;
    public boolean x;
    public float y;

    public ztb(int i, long j, cyb cybVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ka1 ka1Var = new ka1((byte) 9, context, this);
        ka1Var.P(mv8.d(null, i, j, gyb.I.o()));
        bsa bsaVar = new bsa(context, i);
        this.c = bsaVar;
        ka1Var.addView(bsaVar, l3f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new ad0((cyb) null);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        ka1Var.addView(mf0Var, l3f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ka1Var, l3f.r(-1, -2, 7));
        wq8 wq8Var = new wq8(context, 0, null, cybVar);
        this.f = wq8Var;
        EditTextBoldCursor textView = wq8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        wq8Var.setTextRight(114);
        ImageView k = jo4.k(context, 2131231793);
        izb.s(k, gyb.s6, cybVar, PorterDuff.Mode.SRC_IN);
        wq8Var.addView(k, l3f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        v9f.a(k);
        k.setOnClickListener(new k(textView, (byte) 3));
        jo joVar = new jo(context, false, true, false);
        this.h = joVar;
        joVar.n = false;
        joVar.setTypeface(bm.o());
        izb.U(joVar, gyb.k7, cybVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(17);
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        wq8Var.addView(joVar, l3f.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new sm6(this, (byte) 19));
        addView(wq8Var, l3f.r(-1, -2, 7));
        bsaVar.setDelegate(new hza(this, textView, false, (byte) 3));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.cyb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ztb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, cyb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, cyb cybVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        oj7 s1 = oj7.s1(i);
        s1.M0(Long.valueOf(-j));
        vy0 g = ss9.g(1, cybVar, context, true);
        LinearLayout i3 = ss9.i(context, 1);
        g.N = i3;
        LinearLayout linearLayout = new LinearLayout(context);
        int i4 = gyb.A6;
        TextView b = obf.b(context, 20.0f, i4, true, null);
        b.setText(ki6.M0(2131748345, null));
        linearLayout.addView(b, l3f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        izb.s(imageView, i4, cybVar, PorterDuff.Mode.SRC_IN);
        int i5 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i5, cybVar), 1, bm.M(18.0f));
        ezb M = izb.M(i5);
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M, cybVar);
        linearLayout.addView(imageView, l3f.t(32, 32, 21, 0, 0, 10, 0));
        i3.addView(linearLayout, l3f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final o61 i6 = n4c.i(24, cybVar, context, true);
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
        i6.setText(ki6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        ztb ztbVar = new ztb(i, j, cybVar, context);
        ztbVar.setClipToOutline(true);
        ztbVar.setOutlineProvider(new ViewOutlineProvider());
        izb.h(gyb.X5, cybVar, ztbVar);
        ztbVar.a(user, str, z, z2, new cnc() {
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
                i6.i(ki6.M0(i7, null), true, true);
            }
        });
        i3.addView(ztbVar, l3f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        qvb qvbVar = new qvb(22, cybVar, context);
        if (wlc.D(user)) {
            a0 = ki6.M0(2131748347, null);
        } else {
            a0 = ki6.a0(null, null, 2131748346, wlc.r(user));
        }
        qvbVar.setText(a0);
        i3.addView(qvbVar, l3f.t(-1, -2, 7, 0, 0, 0, 0));
        i3.addView(i6, l3f.t(-1, 48, 7, 14, 19, 14, 12));
        g.O0 = true;
        g.p0(gyb.U6);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i6.setOnClickListener(new lh1(i6, ztbVar, s1, j, user, strArr, i, g, z4, cybVar));
        imageView.setOnClickListener(new lh(g, (byte) 6));
        g.show();
        EditTextBoldCursor textView = ztbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, cnc cncVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = oj7.s1(i2).y1(user.id);
        oj7 s1 = oj7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        db7 db7Var = new db7(i2, tL_message, true, false);
        this.n = db7Var;
        db7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = bm.q;
        spannableStringBuilder.setSpan(new xc8((int) Math.min(point.x * 0.5f, bm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new xc8((int) Math.min(point.x * 0.44f, bm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        bsa bsaVar = this.c;
        bsaVar.i6 = z3;
        if (bf2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        bsaVar.n6 = z4;
        this.n.n0(null);
        bsaVar.B3(this.n, null, false, false, false, false);
        ad0 ad0Var = this.d;
        ad0Var.q(user);
        this.e.g(user, ad0Var);
        this.w = cncVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748349;
        } else {
            i = 2131748348;
        }
        this.f.o(str, ki6.M0(i, null), false);
        this.x = false;
    }
}
