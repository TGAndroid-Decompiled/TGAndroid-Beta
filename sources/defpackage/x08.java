package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class x08 extends yy0 {
    public static final int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final id6 T1;
    public final ptb U1;
    public final id6 V1;
    public final TextView W1;
    public final o61 X1;
    public final o61 Y1;
    public z85 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final t08 h2;
    public int i2;
    public nn6 j2;
    public final t08 k2;
    public int l2;
    public Runnable m2;
    public cnc n2;
    public yc5 o2;
    public cnc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public s18 s2;
    public boolean t2;

    public x08(Context context, int i, TL_stars.StarGift starGift, cyb cybVar) {
        super(context, cybVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.h2 = new t08(this, (byte) 0);
        this.k2 = new t08(this, (byte) 2);
        this.l2 = 2131749543;
        this.a = i;
        this.R1 = c.D(i);
        G();
        this.O1.setLayoutParams(new tg9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / bm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, l3f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232106);
        izb.s(imageView, gyb.g6, cybVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(gyb.c0(gyb.u0(gyb.c6, cybVar), 1, -1));
        imageView.setContentDescription(ki6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final x08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x08 x08Var = this.b;
                switch (b) {
                    case 0:
                        x08Var.dismiss();
                        return;
                    case 1:
                        if (!x08Var.c2) {
                            x08Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!x08Var.c2 && !x08Var.g2 && x08Var.Z1 != null) {
                            if (x08Var.a2 != null) {
                                x08Var.g2 = true;
                                x08Var.Y1.setLoading(true);
                                bm.g3(x08Var.h2, 5000L);
                                return;
                            }
                            x08Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, l3f.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            m35 m35Var = new m35(i, cybVar, context);
            if (g7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            m35Var.h(starGift, false, false, false, z, false);
            m35Var.setImageSize(bm.M(90.0f));
            m35Var.K.setVisibility(8);
            frameLayout.addView(m35Var, l3f.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = gyb.A6;
        TextView b = obf.b(context, 20.0f, i4, r12, r13);
        this.S1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.O1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, l3f.t(-1, -2, 17, 32, i3, 32, 0));
        id6 id6Var = new id6(context, cybVar);
        this.T1 = id6Var;
        id6Var.setTextSize(r12, 15.0f);
        id6Var.setGravity(17);
        izb.X(id6Var, i4, cybVar);
        izb.G(id6Var, gyb.D6, cybVar);
        this.O1.addView(id6Var, l3f.t(-1, -2, 17, 32, 8, 32, 0));
        ptb ptbVar = new ptb(context, cybVar);
        this.U1 = ptbVar;
        float f2 = f + 14.0f;
        this.O1.addView(ptbVar, l3f.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        id6 id6Var2 = new id6(context, cybVar);
        this.V1 = id6Var2;
        id6Var2.setTextSize(r12, 15.0f);
        id6Var2.setGravity(17);
        izb.X(id6Var2, i4, cybVar);
        id6Var2.setVisibility(i2);
        this.O1.addView(id6Var2, l3f.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = obf.b(context, 14.0f, gyb.s6, false, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, l3f.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        izb.h(gyb.b5, cybVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        o61 o61Var = new o61(cybVar, context, false);
        this.X1 = o61Var;
        o61Var.f();
        o61Var.setBackground(gyb.Y(bm.M(24.0f), gyb.p1(0.07f, gyb.u0(i4, cybVar))));
        o61Var.setTextColorKey(i4);
        o61Var.i(ki6.M0(2131752564, r13), false, r12);
        o61Var.setOnClickListener(new View.OnClickListener(this) {
            public final x08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                x08 x08Var = this.b;
                switch (b3) {
                    case 0:
                        x08Var.dismiss();
                        return;
                    case 1:
                        if (!x08Var.c2) {
                            x08Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!x08Var.c2 && !x08Var.g2 && x08Var.Z1 != null) {
                            if (x08Var.a2 != null) {
                                x08Var.g2 = true;
                                x08Var.Y1.setLoading(true);
                                bm.g3(x08Var.h2, 5000L);
                                return;
                            }
                            x08Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o61Var, l3f.m(1.0f, 0, 48, 0, 6, 0));
        o61 o61Var2 = new o61(cybVar, context, r12);
        this.Y1 = o61Var2;
        o61Var2.f();
        o61Var2.i(ki6.M0(2131751776, r13), false, r12);
        o61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final x08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                x08 x08Var = this.b;
                switch (b3) {
                    case 0:
                        x08Var.dismiss();
                        return;
                    case 1:
                        if (!x08Var.c2) {
                            x08Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!x08Var.c2 && !x08Var.g2 && x08Var.Z1 != null) {
                            if (x08Var.a2 != null) {
                                x08Var.g2 = true;
                                x08Var.Y1.setLoading(true);
                                bm.g3(x08Var.h2, 5000L);
                                return;
                            }
                            x08Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o61Var2, l3f.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, l3f.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, l3f.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, l3f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        gg9 gg9Var = this.j1;
        gg9Var.setPadding(gg9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, cyb cybVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = ki6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = y18.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
        String M0 = ki6.M0(2131742618, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = a0;
        alertDialog$Builder.g(ki6.M0(2131742616, null), null);
        alertDialog$Builder.j(ki6.M0(2131742461, null), new wf(context, i, cybVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (!this.c2 && !this.e2) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                dismiss();
                nn6 nn6Var = this.j2;
                if (nn6Var != null) {
                    nn6Var.run();
                    return;
                }
                return;
            }
            W0();
        }
    }

    public final void V0() {
        long j;
        if (!this.c2 && this.Z1 != null) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                U0();
                return;
            }
            s18 s18Var = this.s2;
            o61 o61Var = this.Y1;
            if (s18Var != null && !this.t2) {
                this.c2 = true;
                o61Var.setLoading(true);
                this.s2.a(new cnc(this) {
                    public final x08 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        x08 x08Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    x08Var.c2 = false;
                                    x08Var.Y1.setLoading(false);
                                    if (x08Var.p2 != null && !c.N(str)) {
                                        x08Var.p2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                x08Var.d2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (x08Var.d2) {
                                    if (!bool.booleanValue()) {
                                        x08Var.d2 = false;
                                        x08Var.c2 = false;
                                        x08Var.Y1.setLoading(false);
                                        if (x08Var.Z1.m) {
                                            x08Var.e2 = true;
                                            x08Var.dismiss();
                                            cnc cncVar = x08Var.p2;
                                            if (cncVar != null) {
                                                cncVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        cnc cncVar2 = x08Var.p2;
                                        if (cncVar2 != null) {
                                            cncVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!x08Var.e2) {
                                        x08Var.e2 = true;
                                        x08Var.d2 = false;
                                        x08Var.c2 = false;
                                        x08Var.dismiss();
                                        Runnable runnable = x08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!x08Var.f2) {
                                        x08Var.f2 = true;
                                        yc5 yc5Var = x08Var.o2;
                                        if (yc5Var != null) {
                                            yc5Var.run();
                                        }
                                    }
                                }
                                cnc cncVar3 = x08Var.n2;
                                if (cncVar3 != null) {
                                    cncVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                z85 z85Var = (z85) obj;
                                x08Var.c2 = false;
                                x08Var.Y1.setLoading(false);
                                if (z85Var != null && !x08Var.e2 && !x08Var.I) {
                                    x08Var.Z1 = z85Var;
                                    x08Var.t2 = true;
                                    x08Var.V0();
                                    x08Var.t2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            z85 z85Var = this.Z1.f;
            c cVar = this.R1;
            if (z85Var != null && cVar.O()) {
                j = this.Z1.f.b;
            } else {
                j = this.Z1.b + this.b2;
            }
            if (cVar.A() < j) {
                Context context = getContext();
                int i = this.a;
                cyb cybVar = this.H0;
                String a0 = ki6.a0(null, null, this.l2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
                String M0 = ki6.M0(2131742618, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = a0;
                alertDialog$Builder.g(ki6.M0(2131742616, null), null);
                alertDialog$Builder.j(ki6.M0(2131742461, null), new wf(context, i, cybVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.c2 = true;
            o61Var.setLoading(true);
            cVar.t0(this.Z1, new cnc(this) {
                public final x08 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    x08 x08Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                x08Var.c2 = false;
                                x08Var.Y1.setLoading(false);
                                if (x08Var.p2 != null && !c.N(str)) {
                                    x08Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            x08Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (x08Var.d2) {
                                if (!bool.booleanValue()) {
                                    x08Var.d2 = false;
                                    x08Var.c2 = false;
                                    x08Var.Y1.setLoading(false);
                                    if (x08Var.Z1.m) {
                                        x08Var.e2 = true;
                                        x08Var.dismiss();
                                        cnc cncVar = x08Var.p2;
                                        if (cncVar != null) {
                                            cncVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    cnc cncVar2 = x08Var.p2;
                                    if (cncVar2 != null) {
                                        cncVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!x08Var.e2) {
                                    x08Var.e2 = true;
                                    x08Var.d2 = false;
                                    x08Var.c2 = false;
                                    x08Var.dismiss();
                                    Runnable runnable = x08Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!x08Var.f2) {
                                    x08Var.f2 = true;
                                    yc5 yc5Var = x08Var.o2;
                                    if (yc5Var != null) {
                                        yc5Var.run();
                                    }
                                }
                            }
                            cnc cncVar3 = x08Var.n2;
                            if (cncVar3 != null) {
                                cncVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            z85 z85Var2 = (z85) obj;
                            x08Var.c2 = false;
                            x08Var.Y1.setLoading(false);
                            if (z85Var2 != null && !x08Var.e2 && !x08Var.I) {
                                x08Var.Z1 = z85Var2;
                                x08Var.t2 = true;
                                x08Var.V0();
                                x08Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new cnc(this) {
                public final x08 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    x08 x08Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                x08Var.c2 = false;
                                x08Var.Y1.setLoading(false);
                                if (x08Var.p2 != null && !c.N(str)) {
                                    x08Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            x08Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (x08Var.d2) {
                                if (!bool.booleanValue()) {
                                    x08Var.d2 = false;
                                    x08Var.c2 = false;
                                    x08Var.Y1.setLoading(false);
                                    if (x08Var.Z1.m) {
                                        x08Var.e2 = true;
                                        x08Var.dismiss();
                                        cnc cncVar = x08Var.p2;
                                        if (cncVar != null) {
                                            cncVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    cnc cncVar2 = x08Var.p2;
                                    if (cncVar2 != null) {
                                        cncVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!x08Var.e2) {
                                    x08Var.e2 = true;
                                    x08Var.d2 = false;
                                    x08Var.c2 = false;
                                    x08Var.dismiss();
                                    Runnable runnable = x08Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!x08Var.f2) {
                                    x08Var.f2 = true;
                                    yc5 yc5Var = x08Var.o2;
                                    if (yc5Var != null) {
                                        yc5Var.run();
                                    }
                                }
                            }
                            cnc cncVar3 = x08Var.n2;
                            if (cncVar3 != null) {
                                cncVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            z85 z85Var2 = (z85) obj;
                            x08Var.c2 = false;
                            x08Var.Y1.setLoading(false);
                            if (z85Var2 != null && !x08Var.e2 && !x08Var.I) {
                                x08Var.Z1 = z85Var2;
                                x08Var.t2 = true;
                                x08Var.V0();
                                x08Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new t08(this, (byte) 1));
        }
    }

    public final void W0() {
        t08 t08Var = this.k2;
        bm.r(t08Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        bm.g3(t08Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, cnc cncVar, cnc cncVar2) {
        this.m2 = runnable;
        this.n2 = cncVar;
        this.p2 = cncVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(z85 z85Var) {
        this.Z1 = z85Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = bm.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new th6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(z85Var, new jy4(this, (byte) 24));
    }

    public final void a1(CharSequence charSequence) {
        int i;
        id6 id6Var = this.V1;
        id6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        id6Var.setVisibility(i);
    }

    public final void b1(CharSequence charSequence, String str) {
        int i;
        this.S1.setText(str);
        setTitle(str);
        id6 id6Var = this.T1;
        id6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        id6Var.setVisibility(i);
    }

    @Override
    public final void dismiss() {
        if (this.d2 && !this.e2) {
            this.e2 = true;
            this.d2 = false;
            Runnable runnable = this.m2;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.g2 = false;
        bm.r(this.h2);
        bm.r(this.k2);
        Runnable runnable2 = this.a2;
        if (runnable2 != null) {
            runnable2.run();
            this.a2 = null;
        }
        super.dismiss();
    }

    @Override
    public final m41 j() {
        return new m41(this.r2, this.H0);
    }
}
