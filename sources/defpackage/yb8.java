package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class yb8 implements Runnable {
    public final byte a;
    public final xc8 b;
    public final hb4 c;

    public yb8(xc8 xc8Var, hb4 hb4Var, byte b) {
        this.a = b;
        this.b = xc8Var;
        this.c = hb4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final hb4 hb4Var = this.c;
        final xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                xc8Var.v0(hb4Var);
                return;
            default:
                tc8 tc8Var = xc8Var.v0;
                jc8 jc8Var = xc8Var.u1;
                bx5 bx5Var = xc8Var.m1;
                LinearLayout linearLayout = new LinearLayout(xc8Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = hb4Var instanceof ah7;
                if (!z) {
                    TextView textView = new TextView(xc8Var.getContext());
                    f8c.X(textView, d7c.y8, bx5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(cn.o());
                    textView.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(uo6.M0(2131747237, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            w4c w4cVar;
                            byte b2 = r3;
                            hb4 hb4Var2 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b2) {
                                case 0:
                                    if (hb4Var2 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var2);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((w4c) hb4Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    xc8Var2.x0(hb4Var2, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var2, new ym7(xc8Var2, hb4Var2, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var2);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (hb4Var2 instanceof nmb) {
                                        ((nmb) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof nk9) {
                                        ((nk9) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var2;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var2).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    hb4Var2.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var2 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var2);
                                        if (hb4Var2 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var2, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            w4cVar = nmbVar;
                                        } else if (hb4Var2 instanceof w4c) {
                                            w4c w4cVar2 = new w4c(xc8Var2.getContext(), (w4c) hb4Var2, K0);
                                            w4cVar2.setDelegate(xc8Var2);
                                            w4cVar2.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar2, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            w4cVar = w4cVar2;
                                        }
                                        xc8Var2.u0(w4cVar);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(w4cVar);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, eff.o(-2, 44));
                }
                if (hb4Var instanceof w4c) {
                    TextView textView2 = new TextView(xc8Var.getContext());
                    f8c.X(textView2, d7c.y8, bx5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(cn.o());
                    textView2.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((jc8Var.c() && !jc8Var.d) || xc8Var.d2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(uo6.M0(2131747000, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                w4c w4cVar;
                                byte b2 = r3;
                                hb4 hb4Var2 = hb4Var;
                                xc8 xc8Var2 = xc8Var;
                                switch (b2) {
                                    case 0:
                                        if (hb4Var2 instanceof r6a) {
                                            kub kubVar = ((ytb) xc8Var2).k2.g1;
                                            if (kubVar != null) {
                                                kubVar.B();
                                            }
                                        } else {
                                            xc8Var2.v0(hb4Var2);
                                        }
                                        o8 o8Var = xc8Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((w4c) hb4Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            rk4.g(e, true);
                                        }
                                        o8 o8Var2 = xc8Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        xc8Var2.x0(hb4Var2, true);
                                        xc8Var2.i0();
                                        o8 o8Var3 = xc8Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        xc8Var2.x0(null, true);
                                        xc8Var2.F0((ar6) hb4Var2, new ym7(xc8Var2, hb4Var2, (byte) 7));
                                        o8 o8Var4 = xc8Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        xc8Var2.x0(null, true);
                                        xc8Var2.E0((wj6) hb4Var2);
                                        o8 o8Var5 = xc8Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (hb4Var2 instanceof nmb) {
                                            ((nmb) hb4Var2).r(true);
                                        } else if (hb4Var2 instanceof nk9) {
                                            ((nk9) hb4Var2).r(true);
                                        } else if (hb4Var2 instanceof r6a) {
                                            r6a r6aVar = (r6a) hb4Var2;
                                            r6aVar.w0 = !r6aVar.w0;
                                            r6aVar.invalidate();
                                        } else {
                                            ((sp8) hb4Var2).r(true);
                                        }
                                        o8 o8Var6 = xc8Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        hb4Var2.bringToFront();
                                        o8 o8Var7 = xc8Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        tc8 tc8Var2 = xc8Var2.v0;
                                        if (hb4Var2 != null) {
                                            PointF K0 = xc8Var2.K0(hb4Var2);
                                            if (hb4Var2 instanceof nmb) {
                                                hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var2, K0);
                                                nmbVar.setDelegate(xc8Var2);
                                                tc8Var2.addView(nmbVar);
                                                xc8Var2.W();
                                                w4cVar = nmbVar;
                                            } else if (hb4Var2 instanceof w4c) {
                                                w4c w4cVar2 = new w4c(xc8Var2.getContext(), (w4c) hb4Var2, K0);
                                                w4cVar2.setDelegate(xc8Var2);
                                                w4cVar2.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                                tc8Var2.addView(w4cVar2, eff.c(-2.0f, -2));
                                                xc8Var2.W();
                                                w4cVar = w4cVar2;
                                            }
                                            xc8Var2.u0(w4cVar);
                                            xc8Var2.x0(null, true);
                                            xc8Var2.U(w4cVar);
                                        }
                                        o8 o8Var8 = xc8Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(uo6.M0(2131747235, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                w4c w4cVar;
                                byte b2 = r3;
                                hb4 hb4Var2 = hb4Var;
                                xc8 xc8Var2 = xc8Var;
                                switch (b2) {
                                    case 0:
                                        if (hb4Var2 instanceof r6a) {
                                            kub kubVar = ((ytb) xc8Var2).k2.g1;
                                            if (kubVar != null) {
                                                kubVar.B();
                                            }
                                        } else {
                                            xc8Var2.v0(hb4Var2);
                                        }
                                        o8 o8Var = xc8Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((w4c) hb4Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            rk4.g(e, true);
                                        }
                                        o8 o8Var2 = xc8Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        xc8Var2.x0(hb4Var2, true);
                                        xc8Var2.i0();
                                        o8 o8Var3 = xc8Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        xc8Var2.x0(null, true);
                                        xc8Var2.F0((ar6) hb4Var2, new ym7(xc8Var2, hb4Var2, (byte) 7));
                                        o8 o8Var4 = xc8Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        xc8Var2.x0(null, true);
                                        xc8Var2.E0((wj6) hb4Var2);
                                        o8 o8Var5 = xc8Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (hb4Var2 instanceof nmb) {
                                            ((nmb) hb4Var2).r(true);
                                        } else if (hb4Var2 instanceof nk9) {
                                            ((nk9) hb4Var2).r(true);
                                        } else if (hb4Var2 instanceof r6a) {
                                            r6a r6aVar = (r6a) hb4Var2;
                                            r6aVar.w0 = !r6aVar.w0;
                                            r6aVar.invalidate();
                                        } else {
                                            ((sp8) hb4Var2).r(true);
                                        }
                                        o8 o8Var6 = xc8Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        hb4Var2.bringToFront();
                                        o8 o8Var7 = xc8Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        tc8 tc8Var2 = xc8Var2.v0;
                                        if (hb4Var2 != null) {
                                            PointF K0 = xc8Var2.K0(hb4Var2);
                                            if (hb4Var2 instanceof nmb) {
                                                hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var2, K0);
                                                nmbVar.setDelegate(xc8Var2);
                                                tc8Var2.addView(nmbVar);
                                                xc8Var2.W();
                                                w4cVar = nmbVar;
                                            } else if (hb4Var2 instanceof w4c) {
                                                w4c w4cVar2 = new w4c(xc8Var2.getContext(), (w4c) hb4Var2, K0);
                                                w4cVar2.setDelegate(xc8Var2);
                                                w4cVar2.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                                tc8Var2.addView(w4cVar2, eff.c(-2.0f, -2));
                                                xc8Var2.W();
                                                w4cVar = w4cVar2;
                                            }
                                            xc8Var2.u0(w4cVar);
                                            xc8Var2.x0(null, true);
                                            xc8Var2.U(w4cVar);
                                        }
                                        o8 o8Var8 = xc8Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, eff.o(-2, 44));
                } else if (hb4Var instanceof ar6) {
                    TextView X = xc8Var.X(1, uo6.M0(2131747235, null));
                    X.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            w4c w4cVar;
                            byte b2 = r3;
                            hb4 hb4Var2 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b2) {
                                case 0:
                                    if (hb4Var2 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var2);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((w4c) hb4Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    xc8Var2.x0(hb4Var2, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var2, new ym7(xc8Var2, hb4Var2, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var2);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (hb4Var2 instanceof nmb) {
                                        ((nmb) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof nk9) {
                                        ((nk9) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var2;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var2).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    hb4Var2.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var2 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var2);
                                        if (hb4Var2 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var2, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            w4cVar = nmbVar;
                                        } else if (hb4Var2 instanceof w4c) {
                                            w4c w4cVar2 = new w4c(xc8Var2.getContext(), (w4c) hb4Var2, K0);
                                            w4cVar2.setDelegate(xc8Var2);
                                            w4cVar2.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar2, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            w4cVar = w4cVar2;
                                        }
                                        xc8Var2.u0(w4cVar);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(w4cVar);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X, eff.o(-2, 44));
                } else if (hb4Var instanceof wj6) {
                    TextView X2 = xc8Var.X(1, uo6.M0(2131747235, null));
                    X2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            w4c w4cVar;
                            byte b2 = r3;
                            hb4 hb4Var2 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b2) {
                                case 0:
                                    if (hb4Var2 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var2);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((w4c) hb4Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    xc8Var2.x0(hb4Var2, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var2, new ym7(xc8Var2, hb4Var2, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var2);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (hb4Var2 instanceof nmb) {
                                        ((nmb) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof nk9) {
                                        ((nk9) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var2;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var2).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    hb4Var2.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var2 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var2);
                                        if (hb4Var2 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var2, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            w4cVar = nmbVar;
                                        } else if (hb4Var2 instanceof w4c) {
                                            w4c w4cVar2 = new w4c(xc8Var2.getContext(), (w4c) hb4Var2, K0);
                                            w4cVar2.setDelegate(xc8Var2);
                                            w4cVar2.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar2, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            w4cVar = w4cVar2;
                                        }
                                        xc8Var2.u0(w4cVar);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(w4cVar);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X2, eff.o(-2, 44));
                }
                if ((hb4Var instanceof nmb) || (hb4Var instanceof r6a) || (hb4Var instanceof sp8) || (hb4Var instanceof nk9)) {
                    TextView X3 = xc8Var.X(4, uo6.M0(2131750608, null));
                    X3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            w4c w4cVar;
                            byte b2 = r3;
                            hb4 hb4Var2 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b2) {
                                case 0:
                                    if (hb4Var2 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var2);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((w4c) hb4Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    xc8Var2.x0(hb4Var2, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var2, new ym7(xc8Var2, hb4Var2, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var2);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (hb4Var2 instanceof nmb) {
                                        ((nmb) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof nk9) {
                                        ((nk9) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var2;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var2).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    hb4Var2.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var2 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var2);
                                        if (hb4Var2 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var2, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            w4cVar = nmbVar;
                                        } else if (hb4Var2 instanceof w4c) {
                                            w4c w4cVar2 = new w4c(xc8Var2.getContext(), (w4c) hb4Var2, K0);
                                            w4cVar2.setDelegate(xc8Var2);
                                            w4cVar2.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar2, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            w4cVar = w4cVar2;
                                        }
                                        xc8Var2.u0(w4cVar);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(w4cVar);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X3, eff.o(-2, 44));
                }
                boolean z2 = hb4Var instanceof sp8;
                if (tc8Var.indexOfChild(hb4Var) != tc8Var.getChildCount() - 1 && !(hb4Var instanceof nk9)) {
                    TextView textView3 = new TextView(xc8Var.getContext());
                    f8c.X(textView3, d7c.y8, bx5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(cn.o());
                    textView3.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(uo6.M0(2131747240, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            w4c w4cVar;
                            byte b2 = r3;
                            hb4 hb4Var2 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b2) {
                                case 0:
                                    if (hb4Var2 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var2);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((w4c) hb4Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    xc8Var2.x0(hb4Var2, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var2, new ym7(xc8Var2, hb4Var2, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var2);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (hb4Var2 instanceof nmb) {
                                        ((nmb) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof nk9) {
                                        ((nk9) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var2;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var2).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    hb4Var2.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var2 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var2);
                                        if (hb4Var2 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var2, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            w4cVar = nmbVar;
                                        } else if (hb4Var2 instanceof w4c) {
                                            w4c w4cVar2 = new w4c(xc8Var2.getContext(), (w4c) hb4Var2, K0);
                                            w4cVar2.setDelegate(xc8Var2);
                                            w4cVar2.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar2, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            w4cVar = w4cVar2;
                                        }
                                        xc8Var2.u0(w4cVar);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(w4cVar);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, eff.o(-2, 44));
                } else if (!(hb4Var instanceof nf1) && !z2 && !z && !(hb4Var instanceof r6a) && !(hb4Var instanceof ar6) && !(hb4Var instanceof njd) && !(hb4Var instanceof wj6) && !(hb4Var instanceof nk9)) {
                    TextView textView4 = new TextView(xc8Var.getContext());
                    f8c.X(textView4, d7c.y8, bx5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(cn.o());
                    textView4.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(uo6.M0(2131747236, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            w4c w4cVar;
                            byte b2 = r3;
                            hb4 hb4Var2 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b2) {
                                case 0:
                                    if (hb4Var2 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var2);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((w4c) hb4Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    xc8Var2.x0(hb4Var2, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var2, new ym7(xc8Var2, hb4Var2, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var2);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (hb4Var2 instanceof nmb) {
                                        ((nmb) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof nk9) {
                                        ((nk9) hb4Var2).r(true);
                                    } else if (hb4Var2 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var2;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var2).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    hb4Var2.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var2 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var2);
                                        if (hb4Var2 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var2, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            w4cVar = nmbVar;
                                        } else if (hb4Var2 instanceof w4c) {
                                            w4c w4cVar2 = new w4c(xc8Var2.getContext(), (w4c) hb4Var2, K0);
                                            w4cVar2.setDelegate(xc8Var2);
                                            w4cVar2.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar2, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            w4cVar = w4cVar2;
                                        }
                                        xc8Var2.u0(w4cVar);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(w4cVar);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, eff.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = d7c.c6;
                    int u0 = d7c.u0(i5, bx5Var);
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
                    f8c.R(childAt, d7c.Y(u0, i, i2, i3, i6), null, f8c.M(i5), bx5Var);
                }
                xc8Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
