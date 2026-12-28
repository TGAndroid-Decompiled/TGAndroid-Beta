package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class z48 implements Runnable {
    public final byte a;
    public final y58 b;
    public final n74 c;

    public z48(y58 y58Var, n74 n74Var, byte b) {
        this.a = b;
        this.b = y58Var;
        this.c = n74Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final n74 n74Var = this.c;
        final y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.v0(n74Var);
                return;
            default:
                u58 u58Var = y58Var.v0;
                k58 k58Var = y58Var.u1;
                hr5 hr5Var = y58Var.m1;
                LinearLayout linearLayout = new LinearLayout(y58Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = n74Var instanceof ha7;
                if (!z) {
                    TextView textView = new TextView(y58Var.getContext());
                    cke.X(textView, aje.y8, hr5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(nm.o());
                    textView.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(ki6.M0(2131747237, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tge tgeVar;
                            byte b2 = r3;
                            n74 n74Var2 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b2) {
                                case 0:
                                    if (n74Var2 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var2);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tge) n74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y58Var2.x0(n74Var2, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var2, new yf7(y58Var2, n74Var2, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var2);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n74Var2 instanceof xbb) {
                                        ((xbb) n74Var2).r(true);
                                    } else if (n74Var2 instanceof hc9) {
                                        ((hc9) n74Var2).r(true);
                                    } else if (n74Var2 instanceof by9) {
                                        by9 by9Var = (by9) n74Var2;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var2).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n74Var2.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var2 != null) {
                                        PointF K0 = y58Var2.K0(n74Var2);
                                        if (n74Var2 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var2, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            tgeVar = xbbVar;
                                        } else if (n74Var2 instanceof tge) {
                                            tge tgeVar2 = new tge(y58Var2.getContext(), (tge) n74Var2, K0);
                                            tgeVar2.setDelegate(y58Var2);
                                            tgeVar2.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar2, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            tgeVar = tgeVar2;
                                        }
                                        y58Var2.u0(tgeVar);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(tgeVar);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, nqh.o(-2, 44));
                }
                if (n74Var instanceof tge) {
                    TextView textView2 = new TextView(y58Var.getContext());
                    cke.X(textView2, aje.y8, hr5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(nm.o());
                    textView2.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((k58Var.c() && !k58Var.d) || y58Var.d2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(ki6.M0(2131747000, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                tge tgeVar;
                                byte b2 = r3;
                                n74 n74Var2 = n74Var;
                                y58 y58Var2 = y58Var;
                                switch (b2) {
                                    case 0:
                                        if (n74Var2 instanceof by9) {
                                            njb njbVar = ((bjb) y58Var2).k2.g1;
                                            if (njbVar != null) {
                                                njbVar.B();
                                            }
                                        } else {
                                            y58Var2.v0(n74Var2);
                                        }
                                        m8 m8Var = y58Var2.n1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((tge) n74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                        }
                                        m8 m8Var2 = y58Var2.n1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        y58Var2.x0(n74Var2, true);
                                        y58Var2.i0();
                                        m8 m8Var3 = y58Var2.n1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        y58Var2.x0(null, true);
                                        y58Var2.F0((pk6) n74Var2, new yf7(y58Var2, n74Var2, (byte) 7));
                                        m8 m8Var4 = y58Var2.n1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        y58Var2.x0(null, true);
                                        y58Var2.E0((nd6) n74Var2);
                                        m8 m8Var5 = y58Var2.n1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (n74Var2 instanceof xbb) {
                                            ((xbb) n74Var2).r(true);
                                        } else if (n74Var2 instanceof hc9) {
                                            ((hc9) n74Var2).r(true);
                                        } else if (n74Var2 instanceof by9) {
                                            by9 by9Var = (by9) n74Var2;
                                            by9Var.w0 = !by9Var.w0;
                                            by9Var.invalidate();
                                        } else {
                                            ((ei8) n74Var2).r(true);
                                        }
                                        m8 m8Var6 = y58Var2.n1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        n74Var2.bringToFront();
                                        m8 m8Var7 = y58Var2.n1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        u58 u58Var2 = y58Var2.v0;
                                        if (n74Var2 != null) {
                                            PointF K0 = y58Var2.K0(n74Var2);
                                            if (n74Var2 instanceof xbb) {
                                                n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var2, K0);
                                                xbbVar.setDelegate(y58Var2);
                                                u58Var2.addView(xbbVar);
                                                y58Var2.W();
                                                tgeVar = xbbVar;
                                            } else if (n74Var2 instanceof tge) {
                                                tge tgeVar2 = new tge(y58Var2.getContext(), (tge) n74Var2, K0);
                                                tgeVar2.setDelegate(y58Var2);
                                                tgeVar2.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                                u58Var2.addView(tgeVar2, nqh.c(-2.0f, -2));
                                                y58Var2.W();
                                                tgeVar = tgeVar2;
                                            }
                                            y58Var2.u0(tgeVar);
                                            y58Var2.x0(null, true);
                                            y58Var2.U(tgeVar);
                                        }
                                        m8 m8Var8 = y58Var2.n1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(ki6.M0(2131747235, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                tge tgeVar;
                                byte b2 = r3;
                                n74 n74Var2 = n74Var;
                                y58 y58Var2 = y58Var;
                                switch (b2) {
                                    case 0:
                                        if (n74Var2 instanceof by9) {
                                            njb njbVar = ((bjb) y58Var2).k2.g1;
                                            if (njbVar != null) {
                                                njbVar.B();
                                            }
                                        } else {
                                            y58Var2.v0(n74Var2);
                                        }
                                        m8 m8Var = y58Var2.n1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((tge) n74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                        }
                                        m8 m8Var2 = y58Var2.n1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        y58Var2.x0(n74Var2, true);
                                        y58Var2.i0();
                                        m8 m8Var3 = y58Var2.n1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        y58Var2.x0(null, true);
                                        y58Var2.F0((pk6) n74Var2, new yf7(y58Var2, n74Var2, (byte) 7));
                                        m8 m8Var4 = y58Var2.n1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        y58Var2.x0(null, true);
                                        y58Var2.E0((nd6) n74Var2);
                                        m8 m8Var5 = y58Var2.n1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (n74Var2 instanceof xbb) {
                                            ((xbb) n74Var2).r(true);
                                        } else if (n74Var2 instanceof hc9) {
                                            ((hc9) n74Var2).r(true);
                                        } else if (n74Var2 instanceof by9) {
                                            by9 by9Var = (by9) n74Var2;
                                            by9Var.w0 = !by9Var.w0;
                                            by9Var.invalidate();
                                        } else {
                                            ((ei8) n74Var2).r(true);
                                        }
                                        m8 m8Var6 = y58Var2.n1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        n74Var2.bringToFront();
                                        m8 m8Var7 = y58Var2.n1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        u58 u58Var2 = y58Var2.v0;
                                        if (n74Var2 != null) {
                                            PointF K0 = y58Var2.K0(n74Var2);
                                            if (n74Var2 instanceof xbb) {
                                                n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var2, K0);
                                                xbbVar.setDelegate(y58Var2);
                                                u58Var2.addView(xbbVar);
                                                y58Var2.W();
                                                tgeVar = xbbVar;
                                            } else if (n74Var2 instanceof tge) {
                                                tge tgeVar2 = new tge(y58Var2.getContext(), (tge) n74Var2, K0);
                                                tgeVar2.setDelegate(y58Var2);
                                                tgeVar2.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                                u58Var2.addView(tgeVar2, nqh.c(-2.0f, -2));
                                                y58Var2.W();
                                                tgeVar = tgeVar2;
                                            }
                                            y58Var2.u0(tgeVar);
                                            y58Var2.x0(null, true);
                                            y58Var2.U(tgeVar);
                                        }
                                        m8 m8Var8 = y58Var2.n1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            y58Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, nqh.o(-2, 44));
                } else if (n74Var instanceof pk6) {
                    TextView X = y58Var.X(1, ki6.M0(2131747235, null));
                    X.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tge tgeVar;
                            byte b2 = r3;
                            n74 n74Var2 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b2) {
                                case 0:
                                    if (n74Var2 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var2);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tge) n74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y58Var2.x0(n74Var2, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var2, new yf7(y58Var2, n74Var2, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var2);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n74Var2 instanceof xbb) {
                                        ((xbb) n74Var2).r(true);
                                    } else if (n74Var2 instanceof hc9) {
                                        ((hc9) n74Var2).r(true);
                                    } else if (n74Var2 instanceof by9) {
                                        by9 by9Var = (by9) n74Var2;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var2).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n74Var2.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var2 != null) {
                                        PointF K0 = y58Var2.K0(n74Var2);
                                        if (n74Var2 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var2, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            tgeVar = xbbVar;
                                        } else if (n74Var2 instanceof tge) {
                                            tge tgeVar2 = new tge(y58Var2.getContext(), (tge) n74Var2, K0);
                                            tgeVar2.setDelegate(y58Var2);
                                            tgeVar2.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar2, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            tgeVar = tgeVar2;
                                        }
                                        y58Var2.u0(tgeVar);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(tgeVar);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X, nqh.o(-2, 44));
                } else if (n74Var instanceof nd6) {
                    TextView X2 = y58Var.X(1, ki6.M0(2131747235, null));
                    X2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tge tgeVar;
                            byte b2 = r3;
                            n74 n74Var2 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b2) {
                                case 0:
                                    if (n74Var2 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var2);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tge) n74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y58Var2.x0(n74Var2, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var2, new yf7(y58Var2, n74Var2, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var2);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n74Var2 instanceof xbb) {
                                        ((xbb) n74Var2).r(true);
                                    } else if (n74Var2 instanceof hc9) {
                                        ((hc9) n74Var2).r(true);
                                    } else if (n74Var2 instanceof by9) {
                                        by9 by9Var = (by9) n74Var2;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var2).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n74Var2.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var2 != null) {
                                        PointF K0 = y58Var2.K0(n74Var2);
                                        if (n74Var2 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var2, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            tgeVar = xbbVar;
                                        } else if (n74Var2 instanceof tge) {
                                            tge tgeVar2 = new tge(y58Var2.getContext(), (tge) n74Var2, K0);
                                            tgeVar2.setDelegate(y58Var2);
                                            tgeVar2.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar2, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            tgeVar = tgeVar2;
                                        }
                                        y58Var2.u0(tgeVar);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(tgeVar);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X2, nqh.o(-2, 44));
                }
                if ((n74Var instanceof xbb) || (n74Var instanceof by9) || (n74Var instanceof ei8) || (n74Var instanceof hc9)) {
                    TextView X3 = y58Var.X(4, ki6.M0(2131750608, null));
                    X3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tge tgeVar;
                            byte b2 = r3;
                            n74 n74Var2 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b2) {
                                case 0:
                                    if (n74Var2 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var2);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tge) n74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y58Var2.x0(n74Var2, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var2, new yf7(y58Var2, n74Var2, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var2);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n74Var2 instanceof xbb) {
                                        ((xbb) n74Var2).r(true);
                                    } else if (n74Var2 instanceof hc9) {
                                        ((hc9) n74Var2).r(true);
                                    } else if (n74Var2 instanceof by9) {
                                        by9 by9Var = (by9) n74Var2;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var2).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n74Var2.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var2 != null) {
                                        PointF K0 = y58Var2.K0(n74Var2);
                                        if (n74Var2 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var2, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            tgeVar = xbbVar;
                                        } else if (n74Var2 instanceof tge) {
                                            tge tgeVar2 = new tge(y58Var2.getContext(), (tge) n74Var2, K0);
                                            tgeVar2.setDelegate(y58Var2);
                                            tgeVar2.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar2, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            tgeVar = tgeVar2;
                                        }
                                        y58Var2.u0(tgeVar);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(tgeVar);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X3, nqh.o(-2, 44));
                }
                boolean z2 = n74Var instanceof ei8;
                if (u58Var.indexOfChild(n74Var) != u58Var.getChildCount() - 1 && !(n74Var instanceof hc9)) {
                    TextView textView3 = new TextView(y58Var.getContext());
                    cke.X(textView3, aje.y8, hr5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(nm.o());
                    textView3.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ki6.M0(2131747240, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tge tgeVar;
                            byte b2 = r3;
                            n74 n74Var2 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b2) {
                                case 0:
                                    if (n74Var2 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var2);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tge) n74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y58Var2.x0(n74Var2, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var2, new yf7(y58Var2, n74Var2, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var2);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n74Var2 instanceof xbb) {
                                        ((xbb) n74Var2).r(true);
                                    } else if (n74Var2 instanceof hc9) {
                                        ((hc9) n74Var2).r(true);
                                    } else if (n74Var2 instanceof by9) {
                                        by9 by9Var = (by9) n74Var2;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var2).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n74Var2.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var2 != null) {
                                        PointF K0 = y58Var2.K0(n74Var2);
                                        if (n74Var2 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var2, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            tgeVar = xbbVar;
                                        } else if (n74Var2 instanceof tge) {
                                            tge tgeVar2 = new tge(y58Var2.getContext(), (tge) n74Var2, K0);
                                            tgeVar2.setDelegate(y58Var2);
                                            tgeVar2.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar2, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            tgeVar = tgeVar2;
                                        }
                                        y58Var2.u0(tgeVar);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(tgeVar);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, nqh.o(-2, 44));
                } else if (!(n74Var instanceof ae1) && !z2 && !z && !(n74Var instanceof by9) && !(n74Var instanceof pk6) && !(n74Var instanceof nuf) && !(n74Var instanceof nd6) && !(n74Var instanceof hc9)) {
                    TextView textView4 = new TextView(y58Var.getContext());
                    cke.X(textView4, aje.y8, hr5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(nm.o());
                    textView4.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ki6.M0(2131747236, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tge tgeVar;
                            byte b2 = r3;
                            n74 n74Var2 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b2) {
                                case 0:
                                    if (n74Var2 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var2);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tge) n74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    y58Var2.x0(n74Var2, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var2, new yf7(y58Var2, n74Var2, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var2);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n74Var2 instanceof xbb) {
                                        ((xbb) n74Var2).r(true);
                                    } else if (n74Var2 instanceof hc9) {
                                        ((hc9) n74Var2).r(true);
                                    } else if (n74Var2 instanceof by9) {
                                        by9 by9Var = (by9) n74Var2;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var2).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n74Var2.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var2 != null) {
                                        PointF K0 = y58Var2.K0(n74Var2);
                                        if (n74Var2 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var2, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            tgeVar = xbbVar;
                                        } else if (n74Var2 instanceof tge) {
                                            tge tgeVar2 = new tge(y58Var2.getContext(), (tge) n74Var2, K0);
                                            tgeVar2.setDelegate(y58Var2);
                                            tgeVar2.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar2, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            tgeVar = tgeVar2;
                                        }
                                        y58Var2.u0(tgeVar);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(tgeVar);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, nqh.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = aje.c6;
                    int u0 = aje.u0(i5, hr5Var);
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
                    cke.R(childAt, aje.Y(u0, i, i2, i3, i6), null, cke.M(i5), hr5Var);
                }
                y58Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
