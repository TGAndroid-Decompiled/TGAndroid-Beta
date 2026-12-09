package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class z38 implements Runnable {
    public final byte a;
    public final y48 b;
    public final r64 c;

    public z38(y48 y48Var, r64 r64Var, byte b) {
        this.a = b;
        this.b = y48Var;
        this.c = r64Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final r64 r64Var = this.c;
        final y48 y48Var = this.b;
        switch (b) {
            case 0:
                y48Var.v0(r64Var);
                return;
            default:
                s48 s48Var = y48Var.r0;
                i48 i48Var = y48Var.o1;
                hq5 hq5Var = y48Var.g1;
                LinearLayout linearLayout = new LinearLayout(y48Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = r64Var instanceof z97;
                if (!z) {
                    TextView textView = new TextView(y48Var.getContext());
                    lxb.X(textView, nwb.E8, hq5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(bm.o());
                    textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(kh6.M0(2131747338, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            gub gubVar;
                            byte b2 = r3;
                            r64 r64Var2 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b2) {
                                case 0:
                                    if (r64Var2 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var2);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((gub) r64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y48Var2.x0(r64Var2, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var2, new lg7(y48Var2, r64Var2, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var2);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (r64Var2 instanceof hcb) {
                                        ((hcb) r64Var2).r(true);
                                    } else if (r64Var2 instanceof zb9) {
                                        ((zb9) r64Var2).r(true);
                                    } else if (r64Var2 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var2;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var2).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    r64Var2.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var2 != null) {
                                        PointF K0 = y48Var2.K0(r64Var2);
                                        if (r64Var2 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var2, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            gubVar = hcbVar;
                                        } else if (r64Var2 instanceof gub) {
                                            gub gubVar2 = new gub(y48Var2.getContext(), (gub) r64Var2, K0);
                                            gubVar2.setDelegate(y48Var2);
                                            gubVar2.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar2, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            gubVar = gubVar2;
                                        }
                                        y48Var2.u0(gubVar);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(gubVar);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, k1f.o(-2, 44));
                }
                if (r64Var instanceof gub) {
                    TextView textView2 = new TextView(y48Var.getContext());
                    lxb.X(textView2, nwb.E8, hq5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(bm.o());
                    textView2.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((i48Var.c() && !i48Var.d) || y48Var.X1 > 0) {
                        textView2.setTag(3);
                        textView2.setText(kh6.M0(2131747101, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                gub gubVar;
                                byte b2 = r3;
                                r64 r64Var2 = r64Var;
                                y48 y48Var2 = y48Var;
                                switch (b2) {
                                    case 0:
                                        if (r64Var2 instanceof nx9) {
                                            wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                            if (wjbVar != null) {
                                                wjbVar.B();
                                            }
                                        } else {
                                            y48Var2.v0(r64Var2);
                                        }
                                        o8 o8Var = y48Var2.h1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((gub) r64Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                        }
                                        o8 o8Var2 = y48Var2.h1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        y48Var2.x0(r64Var2, true);
                                        y48Var2.i0();
                                        o8 o8Var3 = y48Var2.h1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        y48Var2.x0(null, true);
                                        y48Var2.F0((pj6) r64Var2, new lg7(y48Var2, r64Var2, (byte) 5));
                                        o8 o8Var4 = y48Var2.h1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        y48Var2.x0(null, true);
                                        y48Var2.E0((lc6) r64Var2);
                                        o8 o8Var5 = y48Var2.h1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (r64Var2 instanceof hcb) {
                                            ((hcb) r64Var2).r(true);
                                        } else if (r64Var2 instanceof zb9) {
                                            ((zb9) r64Var2).r(true);
                                        } else if (r64Var2 instanceof nx9) {
                                            nx9 nx9Var = (nx9) r64Var2;
                                            nx9Var.t0 = !nx9Var.t0;
                                            nx9Var.invalidate();
                                        } else {
                                            ((qh8) r64Var2).r(true);
                                        }
                                        o8 o8Var6 = y48Var2.h1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        r64Var2.bringToFront();
                                        o8 o8Var7 = y48Var2.h1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        s48 s48Var2 = y48Var2.r0;
                                        if (r64Var2 != null) {
                                            PointF K0 = y48Var2.K0(r64Var2);
                                            if (r64Var2 instanceof hcb) {
                                                r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var2, K0);
                                                hcbVar.setDelegate(y48Var2);
                                                s48Var2.addView(hcbVar);
                                                y48Var2.W();
                                                gubVar = hcbVar;
                                            } else if (r64Var2 instanceof gub) {
                                                gub gubVar2 = new gub(y48Var2.getContext(), (gub) r64Var2, K0);
                                                gubVar2.setDelegate(y48Var2);
                                                gubVar2.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                                s48Var2.addView(gubVar2, k1f.c(-2.0f, -2));
                                                y48Var2.W();
                                                gubVar = gubVar2;
                                            }
                                            y48Var2.u0(gubVar);
                                            y48Var2.x0(null, true);
                                            y48Var2.U(gubVar);
                                        }
                                        o8 o8Var8 = y48Var2.h1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(kh6.M0(2131747336, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                gub gubVar;
                                byte b2 = r3;
                                r64 r64Var2 = r64Var;
                                y48 y48Var2 = y48Var;
                                switch (b2) {
                                    case 0:
                                        if (r64Var2 instanceof nx9) {
                                            wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                            if (wjbVar != null) {
                                                wjbVar.B();
                                            }
                                        } else {
                                            y48Var2.v0(r64Var2);
                                        }
                                        o8 o8Var = y48Var2.h1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((gub) r64Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                        }
                                        o8 o8Var2 = y48Var2.h1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        y48Var2.x0(r64Var2, true);
                                        y48Var2.i0();
                                        o8 o8Var3 = y48Var2.h1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        y48Var2.x0(null, true);
                                        y48Var2.F0((pj6) r64Var2, new lg7(y48Var2, r64Var2, (byte) 5));
                                        o8 o8Var4 = y48Var2.h1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        y48Var2.x0(null, true);
                                        y48Var2.E0((lc6) r64Var2);
                                        o8 o8Var5 = y48Var2.h1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (r64Var2 instanceof hcb) {
                                            ((hcb) r64Var2).r(true);
                                        } else if (r64Var2 instanceof zb9) {
                                            ((zb9) r64Var2).r(true);
                                        } else if (r64Var2 instanceof nx9) {
                                            nx9 nx9Var = (nx9) r64Var2;
                                            nx9Var.t0 = !nx9Var.t0;
                                            nx9Var.invalidate();
                                        } else {
                                            ((qh8) r64Var2).r(true);
                                        }
                                        o8 o8Var6 = y48Var2.h1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        r64Var2.bringToFront();
                                        o8 o8Var7 = y48Var2.h1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        s48 s48Var2 = y48Var2.r0;
                                        if (r64Var2 != null) {
                                            PointF K0 = y48Var2.K0(r64Var2);
                                            if (r64Var2 instanceof hcb) {
                                                r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var2, K0);
                                                hcbVar.setDelegate(y48Var2);
                                                s48Var2.addView(hcbVar);
                                                y48Var2.W();
                                                gubVar = hcbVar;
                                            } else if (r64Var2 instanceof gub) {
                                                gub gubVar2 = new gub(y48Var2.getContext(), (gub) r64Var2, K0);
                                                gubVar2.setDelegate(y48Var2);
                                                gubVar2.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                                s48Var2.addView(gubVar2, k1f.c(-2.0f, -2));
                                                y48Var2.W();
                                                gubVar = gubVar2;
                                            }
                                            y48Var2.u0(gubVar);
                                            y48Var2.x0(null, true);
                                            y48Var2.U(gubVar);
                                        }
                                        o8 o8Var8 = y48Var2.h1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            y48Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, k1f.o(-2, 44));
                } else if (r64Var instanceof pj6) {
                    TextView X = y48Var.X(1, kh6.M0(2131747336, null));
                    X.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            gub gubVar;
                            byte b2 = r3;
                            r64 r64Var2 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b2) {
                                case 0:
                                    if (r64Var2 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var2);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((gub) r64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y48Var2.x0(r64Var2, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var2, new lg7(y48Var2, r64Var2, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var2);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (r64Var2 instanceof hcb) {
                                        ((hcb) r64Var2).r(true);
                                    } else if (r64Var2 instanceof zb9) {
                                        ((zb9) r64Var2).r(true);
                                    } else if (r64Var2 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var2;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var2).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    r64Var2.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var2 != null) {
                                        PointF K0 = y48Var2.K0(r64Var2);
                                        if (r64Var2 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var2, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            gubVar = hcbVar;
                                        } else if (r64Var2 instanceof gub) {
                                            gub gubVar2 = new gub(y48Var2.getContext(), (gub) r64Var2, K0);
                                            gubVar2.setDelegate(y48Var2);
                                            gubVar2.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar2, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            gubVar = gubVar2;
                                        }
                                        y48Var2.u0(gubVar);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(gubVar);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X, k1f.o(-2, 44));
                } else if (r64Var instanceof lc6) {
                    TextView X2 = y48Var.X(1, kh6.M0(2131747336, null));
                    X2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            gub gubVar;
                            byte b2 = r3;
                            r64 r64Var2 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b2) {
                                case 0:
                                    if (r64Var2 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var2);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((gub) r64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y48Var2.x0(r64Var2, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var2, new lg7(y48Var2, r64Var2, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var2);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (r64Var2 instanceof hcb) {
                                        ((hcb) r64Var2).r(true);
                                    } else if (r64Var2 instanceof zb9) {
                                        ((zb9) r64Var2).r(true);
                                    } else if (r64Var2 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var2;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var2).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    r64Var2.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var2 != null) {
                                        PointF K0 = y48Var2.K0(r64Var2);
                                        if (r64Var2 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var2, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            gubVar = hcbVar;
                                        } else if (r64Var2 instanceof gub) {
                                            gub gubVar2 = new gub(y48Var2.getContext(), (gub) r64Var2, K0);
                                            gubVar2.setDelegate(y48Var2);
                                            gubVar2.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar2, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            gubVar = gubVar2;
                                        }
                                        y48Var2.u0(gubVar);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(gubVar);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X2, k1f.o(-2, 44));
                }
                if ((r64Var instanceof hcb) || (r64Var instanceof nx9) || (r64Var instanceof qh8) || (r64Var instanceof zb9)) {
                    TextView X3 = y48Var.X(4, kh6.M0(2131750643, null));
                    X3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            gub gubVar;
                            byte b2 = r3;
                            r64 r64Var2 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b2) {
                                case 0:
                                    if (r64Var2 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var2);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((gub) r64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y48Var2.x0(r64Var2, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var2, new lg7(y48Var2, r64Var2, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var2);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (r64Var2 instanceof hcb) {
                                        ((hcb) r64Var2).r(true);
                                    } else if (r64Var2 instanceof zb9) {
                                        ((zb9) r64Var2).r(true);
                                    } else if (r64Var2 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var2;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var2).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    r64Var2.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var2 != null) {
                                        PointF K0 = y48Var2.K0(r64Var2);
                                        if (r64Var2 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var2, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            gubVar = hcbVar;
                                        } else if (r64Var2 instanceof gub) {
                                            gub gubVar2 = new gub(y48Var2.getContext(), (gub) r64Var2, K0);
                                            gubVar2.setDelegate(y48Var2);
                                            gubVar2.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar2, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            gubVar = gubVar2;
                                        }
                                        y48Var2.u0(gubVar);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(gubVar);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X3, k1f.o(-2, 44));
                }
                boolean z2 = r64Var instanceof qh8;
                if (s48Var.indexOfChild(r64Var) != s48Var.getChildCount() - 1 && !(r64Var instanceof zb9)) {
                    TextView textView3 = new TextView(y48Var.getContext());
                    lxb.X(textView3, nwb.E8, hq5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(bm.o());
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(kh6.M0(2131747341, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            gub gubVar;
                            byte b2 = r3;
                            r64 r64Var2 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b2) {
                                case 0:
                                    if (r64Var2 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var2);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((gub) r64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y48Var2.x0(r64Var2, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var2, new lg7(y48Var2, r64Var2, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var2);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (r64Var2 instanceof hcb) {
                                        ((hcb) r64Var2).r(true);
                                    } else if (r64Var2 instanceof zb9) {
                                        ((zb9) r64Var2).r(true);
                                    } else if (r64Var2 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var2;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var2).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    r64Var2.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var2 != null) {
                                        PointF K0 = y48Var2.K0(r64Var2);
                                        if (r64Var2 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var2, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            gubVar = hcbVar;
                                        } else if (r64Var2 instanceof gub) {
                                            gub gubVar2 = new gub(y48Var2.getContext(), (gub) r64Var2, K0);
                                            gubVar2.setDelegate(y48Var2);
                                            gubVar2.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar2, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            gubVar = gubVar2;
                                        }
                                        y48Var2.u0(gubVar);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(gubVar);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, k1f.o(-2, 44));
                } else if (!(r64Var instanceof vd1) && !z2 && !z && !(r64Var instanceof nx9) && !(r64Var instanceof pj6) && !(r64Var instanceof d6d) && !(r64Var instanceof lc6) && !(r64Var instanceof zb9)) {
                    TextView textView4 = new TextView(y48Var.getContext());
                    lxb.X(textView4, nwb.E8, hq5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(bm.o());
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(kh6.M0(2131747337, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            gub gubVar;
                            byte b2 = r3;
                            r64 r64Var2 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b2) {
                                case 0:
                                    if (r64Var2 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var2);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((gub) r64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y48Var2.x0(r64Var2, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var2, new lg7(y48Var2, r64Var2, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var2);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (r64Var2 instanceof hcb) {
                                        ((hcb) r64Var2).r(true);
                                    } else if (r64Var2 instanceof zb9) {
                                        ((zb9) r64Var2).r(true);
                                    } else if (r64Var2 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var2;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var2).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    r64Var2.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var2 != null) {
                                        PointF K0 = y48Var2.K0(r64Var2);
                                        if (r64Var2 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var2, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            gubVar = hcbVar;
                                        } else if (r64Var2 instanceof gub) {
                                            gub gubVar2 = new gub(y48Var2.getContext(), (gub) r64Var2, K0);
                                            gubVar2.setDelegate(y48Var2);
                                            gubVar2.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar2, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            gubVar = gubVar2;
                                        }
                                        y48Var2.u0(gubVar);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(gubVar);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, k1f.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = nwb.i6;
                    int w0 = nwb.w0(i5, hq5Var);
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
                    lxb.R(childAt, nwb.a0(w0, i, i2, i3, i6), null, lxb.M(i5), hq5Var);
                }
                y48Var.i1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
