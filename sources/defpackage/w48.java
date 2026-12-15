package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class w48 implements Runnable {
    public final byte a;
    public final u58 b;
    public final h74 c;

    public w48(u58 u58Var, h74 h74Var, byte b) {
        this.a = b;
        this.b = u58Var;
        this.c = h74Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final h74 h74Var = this.c;
        final u58 u58Var = this.b;
        switch (b) {
            case 0:
                u58Var.v0(h74Var);
                return;
            default:
                p58 p58Var = u58Var.s0;
                f58 f58Var = u58Var.p1;
                gr5 gr5Var = u58Var.h1;
                LinearLayout linearLayout = new LinearLayout(u58Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = h74Var instanceof na7;
                if (!z) {
                    TextView textView = new TextView(u58Var.getContext());
                    izb.X(textView, gyb.y8, gr5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(bm.o());
                    textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(ki6.M0(2131747314, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            awb awbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            u58 u58Var2 = u58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof qy9) {
                                        plb plbVar = ((dlb) u58Var2).f2.d1;
                                        if (plbVar != null) {
                                            plbVar.B();
                                        }
                                    } else {
                                        u58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = u58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((awb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = u58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    u58Var2.x0(h74Var2, true);
                                    u58Var2.i0();
                                    o8 o8Var3 = u58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    u58Var2.x0(null, true);
                                    u58Var2.F0((pk6) h74Var2, new eh7(u58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = u58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    u58Var2.x0(null, true);
                                    u58Var2.E0((ld6) h74Var2);
                                    o8 o8Var5 = u58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof wdb) {
                                        ((wdb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof xc9) {
                                        ((xc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof qy9) {
                                        qy9 qy9Var = (qy9) h74Var2;
                                        qy9Var.t0 = !qy9Var.t0;
                                        qy9Var.invalidate();
                                    } else {
                                        ((oi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = u58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = u58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    p58 p58Var2 = u58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = u58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof wdb) {
                                            h74 wdbVar = new wdb(u58Var2.getContext(), (wdb) h74Var2, K0);
                                            wdbVar.setDelegate(u58Var2);
                                            p58Var2.addView(wdbVar);
                                            u58Var2.W();
                                            awbVar = wdbVar;
                                        } else if (h74Var2 instanceof awb) {
                                            awb awbVar2 = new awb(u58Var2.getContext(), (awb) h74Var2, K0);
                                            awbVar2.setDelegate(u58Var2);
                                            awbVar2.setMaxWidth(u58Var2.s1 - bm.M(32.0f));
                                            p58Var2.addView(awbVar2, l3f.c(-2.0f, -2));
                                            u58Var2.W();
                                            awbVar = awbVar2;
                                        }
                                        u58Var2.u0(awbVar);
                                        u58Var2.x0(null, true);
                                        u58Var2.U(awbVar);
                                    }
                                    o8 o8Var8 = u58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, l3f.o(-2, 44));
                }
                if (h74Var instanceof awb) {
                    TextView textView2 = new TextView(u58Var.getContext());
                    izb.X(textView2, gyb.y8, gr5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(bm.o());
                    textView2.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((f58Var.c() && !f58Var.d) || u58Var.Y1 > 0) {
                        textView2.setTag(3);
                        textView2.setText(ki6.M0(2131747077, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                awb awbVar;
                                byte b2 = r3;
                                h74 h74Var2 = h74Var;
                                u58 u58Var2 = u58Var;
                                switch (b2) {
                                    case 0:
                                        if (h74Var2 instanceof qy9) {
                                            plb plbVar = ((dlb) u58Var2).f2.d1;
                                            if (plbVar != null) {
                                                plbVar.B();
                                            }
                                        } else {
                                            u58Var2.v0(h74Var2);
                                        }
                                        o8 o8Var = u58Var2.i1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((awb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            cg4.g(e, true);
                                        }
                                        o8 o8Var2 = u58Var2.i1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        u58Var2.x0(h74Var2, true);
                                        u58Var2.i0();
                                        o8 o8Var3 = u58Var2.i1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        u58Var2.x0(null, true);
                                        u58Var2.F0((pk6) h74Var2, new eh7(u58Var2, h74Var2, (byte) 5));
                                        o8 o8Var4 = u58Var2.i1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        u58Var2.x0(null, true);
                                        u58Var2.E0((ld6) h74Var2);
                                        o8 o8Var5 = u58Var2.i1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (h74Var2 instanceof wdb) {
                                            ((wdb) h74Var2).r(true);
                                        } else if (h74Var2 instanceof xc9) {
                                            ((xc9) h74Var2).r(true);
                                        } else if (h74Var2 instanceof qy9) {
                                            qy9 qy9Var = (qy9) h74Var2;
                                            qy9Var.t0 = !qy9Var.t0;
                                            qy9Var.invalidate();
                                        } else {
                                            ((oi8) h74Var2).r(true);
                                        }
                                        o8 o8Var6 = u58Var2.i1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        h74Var2.bringToFront();
                                        o8 o8Var7 = u58Var2.i1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        p58 p58Var2 = u58Var2.s0;
                                        if (h74Var2 != null) {
                                            PointF K0 = u58Var2.K0(h74Var2);
                                            if (h74Var2 instanceof wdb) {
                                                h74 wdbVar = new wdb(u58Var2.getContext(), (wdb) h74Var2, K0);
                                                wdbVar.setDelegate(u58Var2);
                                                p58Var2.addView(wdbVar);
                                                u58Var2.W();
                                                awbVar = wdbVar;
                                            } else if (h74Var2 instanceof awb) {
                                                awb awbVar2 = new awb(u58Var2.getContext(), (awb) h74Var2, K0);
                                                awbVar2.setDelegate(u58Var2);
                                                awbVar2.setMaxWidth(u58Var2.s1 - bm.M(32.0f));
                                                p58Var2.addView(awbVar2, l3f.c(-2.0f, -2));
                                                u58Var2.W();
                                                awbVar = awbVar2;
                                            }
                                            u58Var2.u0(awbVar);
                                            u58Var2.x0(null, true);
                                            u58Var2.U(awbVar);
                                        }
                                        o8 o8Var8 = u58Var2.i1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(ki6.M0(2131747312, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                awb awbVar;
                                byte b2 = r3;
                                h74 h74Var2 = h74Var;
                                u58 u58Var2 = u58Var;
                                switch (b2) {
                                    case 0:
                                        if (h74Var2 instanceof qy9) {
                                            plb plbVar = ((dlb) u58Var2).f2.d1;
                                            if (plbVar != null) {
                                                plbVar.B();
                                            }
                                        } else {
                                            u58Var2.v0(h74Var2);
                                        }
                                        o8 o8Var = u58Var2.i1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((awb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            cg4.g(e, true);
                                        }
                                        o8 o8Var2 = u58Var2.i1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        u58Var2.x0(h74Var2, true);
                                        u58Var2.i0();
                                        o8 o8Var3 = u58Var2.i1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        u58Var2.x0(null, true);
                                        u58Var2.F0((pk6) h74Var2, new eh7(u58Var2, h74Var2, (byte) 5));
                                        o8 o8Var4 = u58Var2.i1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        u58Var2.x0(null, true);
                                        u58Var2.E0((ld6) h74Var2);
                                        o8 o8Var5 = u58Var2.i1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (h74Var2 instanceof wdb) {
                                            ((wdb) h74Var2).r(true);
                                        } else if (h74Var2 instanceof xc9) {
                                            ((xc9) h74Var2).r(true);
                                        } else if (h74Var2 instanceof qy9) {
                                            qy9 qy9Var = (qy9) h74Var2;
                                            qy9Var.t0 = !qy9Var.t0;
                                            qy9Var.invalidate();
                                        } else {
                                            ((oi8) h74Var2).r(true);
                                        }
                                        o8 o8Var6 = u58Var2.i1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        h74Var2.bringToFront();
                                        o8 o8Var7 = u58Var2.i1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        p58 p58Var2 = u58Var2.s0;
                                        if (h74Var2 != null) {
                                            PointF K0 = u58Var2.K0(h74Var2);
                                            if (h74Var2 instanceof wdb) {
                                                h74 wdbVar = new wdb(u58Var2.getContext(), (wdb) h74Var2, K0);
                                                wdbVar.setDelegate(u58Var2);
                                                p58Var2.addView(wdbVar);
                                                u58Var2.W();
                                                awbVar = wdbVar;
                                            } else if (h74Var2 instanceof awb) {
                                                awb awbVar2 = new awb(u58Var2.getContext(), (awb) h74Var2, K0);
                                                awbVar2.setDelegate(u58Var2);
                                                awbVar2.setMaxWidth(u58Var2.s1 - bm.M(32.0f));
                                                p58Var2.addView(awbVar2, l3f.c(-2.0f, -2));
                                                u58Var2.W();
                                                awbVar = awbVar2;
                                            }
                                            u58Var2.u0(awbVar);
                                            u58Var2.x0(null, true);
                                            u58Var2.U(awbVar);
                                        }
                                        o8 o8Var8 = u58Var2.i1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            u58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, l3f.o(-2, 44));
                } else if (h74Var instanceof pk6) {
                    TextView X = u58Var.X(1, ki6.M0(2131747312, null));
                    X.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            awb awbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            u58 u58Var2 = u58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof qy9) {
                                        plb plbVar = ((dlb) u58Var2).f2.d1;
                                        if (plbVar != null) {
                                            plbVar.B();
                                        }
                                    } else {
                                        u58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = u58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((awb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = u58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    u58Var2.x0(h74Var2, true);
                                    u58Var2.i0();
                                    o8 o8Var3 = u58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    u58Var2.x0(null, true);
                                    u58Var2.F0((pk6) h74Var2, new eh7(u58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = u58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    u58Var2.x0(null, true);
                                    u58Var2.E0((ld6) h74Var2);
                                    o8 o8Var5 = u58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof wdb) {
                                        ((wdb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof xc9) {
                                        ((xc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof qy9) {
                                        qy9 qy9Var = (qy9) h74Var2;
                                        qy9Var.t0 = !qy9Var.t0;
                                        qy9Var.invalidate();
                                    } else {
                                        ((oi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = u58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = u58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    p58 p58Var2 = u58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = u58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof wdb) {
                                            h74 wdbVar = new wdb(u58Var2.getContext(), (wdb) h74Var2, K0);
                                            wdbVar.setDelegate(u58Var2);
                                            p58Var2.addView(wdbVar);
                                            u58Var2.W();
                                            awbVar = wdbVar;
                                        } else if (h74Var2 instanceof awb) {
                                            awb awbVar2 = new awb(u58Var2.getContext(), (awb) h74Var2, K0);
                                            awbVar2.setDelegate(u58Var2);
                                            awbVar2.setMaxWidth(u58Var2.s1 - bm.M(32.0f));
                                            p58Var2.addView(awbVar2, l3f.c(-2.0f, -2));
                                            u58Var2.W();
                                            awbVar = awbVar2;
                                        }
                                        u58Var2.u0(awbVar);
                                        u58Var2.x0(null, true);
                                        u58Var2.U(awbVar);
                                    }
                                    o8 o8Var8 = u58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X, l3f.o(-2, 44));
                } else if (h74Var instanceof ld6) {
                    TextView X2 = u58Var.X(1, ki6.M0(2131747312, null));
                    X2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            awb awbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            u58 u58Var2 = u58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof qy9) {
                                        plb plbVar = ((dlb) u58Var2).f2.d1;
                                        if (plbVar != null) {
                                            plbVar.B();
                                        }
                                    } else {
                                        u58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = u58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((awb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = u58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    u58Var2.x0(h74Var2, true);
                                    u58Var2.i0();
                                    o8 o8Var3 = u58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    u58Var2.x0(null, true);
                                    u58Var2.F0((pk6) h74Var2, new eh7(u58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = u58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    u58Var2.x0(null, true);
                                    u58Var2.E0((ld6) h74Var2);
                                    o8 o8Var5 = u58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof wdb) {
                                        ((wdb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof xc9) {
                                        ((xc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof qy9) {
                                        qy9 qy9Var = (qy9) h74Var2;
                                        qy9Var.t0 = !qy9Var.t0;
                                        qy9Var.invalidate();
                                    } else {
                                        ((oi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = u58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = u58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    p58 p58Var2 = u58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = u58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof wdb) {
                                            h74 wdbVar = new wdb(u58Var2.getContext(), (wdb) h74Var2, K0);
                                            wdbVar.setDelegate(u58Var2);
                                            p58Var2.addView(wdbVar);
                                            u58Var2.W();
                                            awbVar = wdbVar;
                                        } else if (h74Var2 instanceof awb) {
                                            awb awbVar2 = new awb(u58Var2.getContext(), (awb) h74Var2, K0);
                                            awbVar2.setDelegate(u58Var2);
                                            awbVar2.setMaxWidth(u58Var2.s1 - bm.M(32.0f));
                                            p58Var2.addView(awbVar2, l3f.c(-2.0f, -2));
                                            u58Var2.W();
                                            awbVar = awbVar2;
                                        }
                                        u58Var2.u0(awbVar);
                                        u58Var2.x0(null, true);
                                        u58Var2.U(awbVar);
                                    }
                                    o8 o8Var8 = u58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X2, l3f.o(-2, 44));
                }
                if ((h74Var instanceof wdb) || (h74Var instanceof qy9) || (h74Var instanceof oi8) || (h74Var instanceof xc9)) {
                    TextView X3 = u58Var.X(4, ki6.M0(2131750644, null));
                    X3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            awb awbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            u58 u58Var2 = u58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof qy9) {
                                        plb plbVar = ((dlb) u58Var2).f2.d1;
                                        if (plbVar != null) {
                                            plbVar.B();
                                        }
                                    } else {
                                        u58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = u58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((awb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = u58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    u58Var2.x0(h74Var2, true);
                                    u58Var2.i0();
                                    o8 o8Var3 = u58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    u58Var2.x0(null, true);
                                    u58Var2.F0((pk6) h74Var2, new eh7(u58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = u58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    u58Var2.x0(null, true);
                                    u58Var2.E0((ld6) h74Var2);
                                    o8 o8Var5 = u58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof wdb) {
                                        ((wdb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof xc9) {
                                        ((xc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof qy9) {
                                        qy9 qy9Var = (qy9) h74Var2;
                                        qy9Var.t0 = !qy9Var.t0;
                                        qy9Var.invalidate();
                                    } else {
                                        ((oi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = u58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = u58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    p58 p58Var2 = u58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = u58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof wdb) {
                                            h74 wdbVar = new wdb(u58Var2.getContext(), (wdb) h74Var2, K0);
                                            wdbVar.setDelegate(u58Var2);
                                            p58Var2.addView(wdbVar);
                                            u58Var2.W();
                                            awbVar = wdbVar;
                                        } else if (h74Var2 instanceof awb) {
                                            awb awbVar2 = new awb(u58Var2.getContext(), (awb) h74Var2, K0);
                                            awbVar2.setDelegate(u58Var2);
                                            awbVar2.setMaxWidth(u58Var2.s1 - bm.M(32.0f));
                                            p58Var2.addView(awbVar2, l3f.c(-2.0f, -2));
                                            u58Var2.W();
                                            awbVar = awbVar2;
                                        }
                                        u58Var2.u0(awbVar);
                                        u58Var2.x0(null, true);
                                        u58Var2.U(awbVar);
                                    }
                                    o8 o8Var8 = u58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X3, l3f.o(-2, 44));
                }
                boolean z2 = h74Var instanceof oi8;
                if (p58Var.indexOfChild(h74Var) != p58Var.getChildCount() - 1 && !(h74Var instanceof xc9)) {
                    TextView textView3 = new TextView(u58Var.getContext());
                    izb.X(textView3, gyb.y8, gr5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(bm.o());
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ki6.M0(2131747317, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            awb awbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            u58 u58Var2 = u58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof qy9) {
                                        plb plbVar = ((dlb) u58Var2).f2.d1;
                                        if (plbVar != null) {
                                            plbVar.B();
                                        }
                                    } else {
                                        u58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = u58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((awb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = u58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    u58Var2.x0(h74Var2, true);
                                    u58Var2.i0();
                                    o8 o8Var3 = u58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    u58Var2.x0(null, true);
                                    u58Var2.F0((pk6) h74Var2, new eh7(u58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = u58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    u58Var2.x0(null, true);
                                    u58Var2.E0((ld6) h74Var2);
                                    o8 o8Var5 = u58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof wdb) {
                                        ((wdb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof xc9) {
                                        ((xc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof qy9) {
                                        qy9 qy9Var = (qy9) h74Var2;
                                        qy9Var.t0 = !qy9Var.t0;
                                        qy9Var.invalidate();
                                    } else {
                                        ((oi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = u58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = u58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    p58 p58Var2 = u58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = u58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof wdb) {
                                            h74 wdbVar = new wdb(u58Var2.getContext(), (wdb) h74Var2, K0);
                                            wdbVar.setDelegate(u58Var2);
                                            p58Var2.addView(wdbVar);
                                            u58Var2.W();
                                            awbVar = wdbVar;
                                        } else if (h74Var2 instanceof awb) {
                                            awb awbVar2 = new awb(u58Var2.getContext(), (awb) h74Var2, K0);
                                            awbVar2.setDelegate(u58Var2);
                                            awbVar2.setMaxWidth(u58Var2.s1 - bm.M(32.0f));
                                            p58Var2.addView(awbVar2, l3f.c(-2.0f, -2));
                                            u58Var2.W();
                                            awbVar = awbVar2;
                                        }
                                        u58Var2.u0(awbVar);
                                        u58Var2.x0(null, true);
                                        u58Var2.U(awbVar);
                                    }
                                    o8 o8Var8 = u58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, l3f.o(-2, 44));
                } else if (!(h74Var instanceof yd1) && !z2 && !z && !(h74Var instanceof qy9) && !(h74Var instanceof pk6) && !(h74Var instanceof b8d) && !(h74Var instanceof ld6) && !(h74Var instanceof xc9)) {
                    TextView textView4 = new TextView(u58Var.getContext());
                    izb.X(textView4, gyb.y8, gr5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(bm.o());
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ki6.M0(2131747313, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            awb awbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            u58 u58Var2 = u58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof qy9) {
                                        plb plbVar = ((dlb) u58Var2).f2.d1;
                                        if (plbVar != null) {
                                            plbVar.B();
                                        }
                                    } else {
                                        u58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = u58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((awb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = u58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    u58Var2.x0(h74Var2, true);
                                    u58Var2.i0();
                                    o8 o8Var3 = u58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    u58Var2.x0(null, true);
                                    u58Var2.F0((pk6) h74Var2, new eh7(u58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = u58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    u58Var2.x0(null, true);
                                    u58Var2.E0((ld6) h74Var2);
                                    o8 o8Var5 = u58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof wdb) {
                                        ((wdb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof xc9) {
                                        ((xc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof qy9) {
                                        qy9 qy9Var = (qy9) h74Var2;
                                        qy9Var.t0 = !qy9Var.t0;
                                        qy9Var.invalidate();
                                    } else {
                                        ((oi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = u58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = u58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    p58 p58Var2 = u58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = u58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof wdb) {
                                            h74 wdbVar = new wdb(u58Var2.getContext(), (wdb) h74Var2, K0);
                                            wdbVar.setDelegate(u58Var2);
                                            p58Var2.addView(wdbVar);
                                            u58Var2.W();
                                            awbVar = wdbVar;
                                        } else if (h74Var2 instanceof awb) {
                                            awb awbVar2 = new awb(u58Var2.getContext(), (awb) h74Var2, K0);
                                            awbVar2.setDelegate(u58Var2);
                                            awbVar2.setMaxWidth(u58Var2.s1 - bm.M(32.0f));
                                            p58Var2.addView(awbVar2, l3f.c(-2.0f, -2));
                                            u58Var2.W();
                                            awbVar = awbVar2;
                                        }
                                        u58Var2.u0(awbVar);
                                        u58Var2.x0(null, true);
                                        u58Var2.U(awbVar);
                                    }
                                    o8 o8Var8 = u58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        u58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, l3f.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = gyb.c6;
                    int u0 = gyb.u0(i5, gr5Var);
                    int i6 = 8;
                    if (i4 == 0) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    if (i4 == linearLayout.getChildCount() - 1) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    if (i4 == linearLayout.getChildCount() - 1) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (i4 != 0) {
                        i6 = 0;
                    }
                    izb.R(childAt, gyb.X(u0, i, i2, i3, i6), null, izb.M(i5), gr5Var);
                }
                u58Var.j1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
