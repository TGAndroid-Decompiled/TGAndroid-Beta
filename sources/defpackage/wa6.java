package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class wa6 extends fg9 {
    public final eb6 c;

    public wa6(eb6 eb6Var) {
        this.c = eb6Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        eb6 eb6Var = this.c;
        int i = eb6Var.Y1;
        if ((i != 11 && i != 34) || eb6Var.P1) {
            int i2 = hh9Var.f;
            if (i2 == 1 || i2 == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.b2;
    }

    @Override
    public final int d(int i) {
        int i2;
        eb6 eb6Var = this.c;
        if (eb6Var.c2 == i) {
            return 0;
        }
        if (eb6Var.d2 == i) {
            return 2;
        }
        if (eb6Var.e2 == i) {
            return 3;
        }
        if (eb6Var.h2 == i) {
            return 5;
        }
        if (eb6Var.i2 == i) {
            return 6;
        }
        if (eb6Var.Q1 == i) {
            return 7;
        }
        if (eb6Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = eb6Var.l2;
        if (arrayList != null && i >= (i2 = eb6Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = eb6Var.Y1;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        eb6 eb6Var = this.c;
        int i2 = eb6Var.Y1;
        HashSet hashSet = eb6Var.p2;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        mj5 mj5Var = (mj5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) eb6Var.q2.get(i - eb6Var.f2);
                            String str2 = (String) eb6Var.r2.get(i - eb6Var.f2);
                            String str3 = chat.title;
                            if (i == eb6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            mj5Var.e(chat, str3, str2, z3);
                            mj5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) eb6Var.s2.get(i - eb6Var.f2);
                            ArrayList arrayList = eb6Var.t2;
                            if (arrayList != null && arrayList.contains(Long.valueOf(user.id))) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                requirementtocontactpremium = new TL_account.requirementToContactPremium();
                            } else {
                                requirementtocontactpremium = null;
                            }
                            mj5Var.S = true;
                            mj5Var.R = requirementtocontactpremium;
                            mj5Var.g();
                            if (z) {
                                d0 = ki6.M0(2131748847, null);
                            } else {
                                d0 = ki6.d0(eb6Var.a, user, null, null);
                            }
                            String m = by2.m(0, user.first_name, user.last_name);
                            if (i == eb6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            mj5Var.e(user, m, d0, z3);
                            mj5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                yl5 yl5Var = (yl5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        yl5Var.setText(ki6.M0(2131742248, null));
                        return;
                    } else {
                        yl5Var.setText(ki6.M0(2131748751, null));
                        return;
                    }
                } else if (eb6Var.P1) {
                    yl5Var.setText(ki6.M0(2131752368, null));
                    return;
                } else if (eb6Var.s2.size() == 1) {
                    yl5Var.setText(ki6.M0(2131752365, null));
                    return;
                } else {
                    yl5Var.setText(ki6.M0(2131752364, null));
                    return;
                }
            }
            int i4 = i - eb6Var.k2;
            ArrayList arrayList2 = eb6Var.l2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                za6 za6Var = (za6) view;
                ya6 ya6Var = (ya6) eb6Var.l2.get(i4);
                sp0 sp0Var = za6Var.c;
                ImageView imageView = za6Var.a;
                yva yvaVar = za6Var.b;
                if (ya6Var instanceof xa6) {
                    za6Var.f = (xa6) ya6Var;
                    za6Var.e = null;
                    imageView.setVisibility(8);
                    yvaVar.setVisibility(8);
                    sp0Var.setVisibility(0);
                    yva yvaVar2 = za6Var.d;
                    xa6 xa6Var = za6Var.f;
                    if (xa6Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    yvaVar2.l(ki6.G(xa6Var.g, str, new Object[0]), false);
                    return;
                } else if (ya6Var != null) {
                    za6Var.f = null;
                    za6Var.e = ya6Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(za6Var.e.a);
                    yvaVar.setVisibility(0);
                    ya6 ya6Var2 = za6Var.e;
                    if (ya6Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(za6Var.e.d);
                        sb.append("_");
                        int i5 = za6Var.e.e;
                        ki6.D0();
                        sb.append(ki6.f1(ki6.D0().A.a(i5)));
                        String N0 = ki6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = ki6.N0(za6Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(ss9.k(new StringBuilder(), za6Var.e.e, ""));
                            spannableString.setSpan(new hic(bm.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        yvaVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = ki6.M0(ya6Var2.b, null);
                        if (za6Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(za6Var.e.c);
                                spannableString2.setSpan(new hic(bm.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            yvaVar.l(spannableStringBuilder2, false);
                        } else {
                            yvaVar.l(M0, false);
                        }
                    }
                    sp0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) eb6Var.Z1.get(i - eb6Var.f2);
        nb nbVar = (nb) view;
        TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
        nbVar.a(chat2, false);
        boolean contains = hashSet.contains(chat2);
        if (currentChannel == chat2) {
            z2 = true;
        }
        nbVar.r.a(contains, z2);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        int i2;
        cb6 cb6Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        eb6 eb6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new va6(this), true, 9);
                cb6Var = nbVar;
                break;
            case 2:
                int i4 = gyb.U6;
                View cmaVar = new cma(context, gyb.u0(i4, eb6Var.H0), 0);
                izb.h(i4, eb6Var.H0, cmaVar);
                cb6Var = cmaVar;
                break;
            case 3:
                View yl5Var = new yl5(context);
                yl5Var.setPadding(0, 0, 0, bm.M(8.0f));
                cb6Var = yl5Var;
                break;
            case 4:
                View mj5Var = new mj5(1, 0, eb6Var.H0, context, false, false);
                int i5 = eb6Var.s0;
                mj5Var.setPadding(i5, 0, i5, 0);
                cb6Var = mj5Var;
                break;
            case 5:
                ro4 ro4Var = new ro4(context, null);
                if (eb6Var.Y1 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                ro4Var.setViewType(i2);
                ro4Var.setIsSingleCell(true);
                ro4Var.setIgnoreHeightCheck(true);
                ro4Var.setItemsCount(10);
                cb6Var = ro4Var;
                break;
            case 6:
                cb6Var = new n82(eb6Var.getContext(), (byte) 11);
                break;
            case 7:
                nbVar = new FrameLayout(eb6Var.getContext());
                nbVar.setPadding(bm.M(6.0f) + eb6Var.s0, 0, bm.M(6.0f) + eb6Var.s0, 0);
                TextView textView = new TextView(context);
                if (eb6Var.H2 == null && bf2.N(eb6Var.Z0())) {
                    eb6Var.H2 = new g76(this, (byte) 3);
                }
                int M = bm.M(18.0f);
                int M2 = bm.M(13.0f);
                if (eb6Var.H2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, bm.M(f), bm.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, l3f.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = bm.M(8.0f);
                int i6 = gyb.Y6;
                int u0 = gyb.u0(i6, eb6Var.H0);
                int i7 = gyb.c6;
                int o = hp2.o(gyb.u0(i7, eb6Var.H0), 76);
                zv9 g0 = gyb.g0(M3, M3, M3, M3, u0, o, o);
                ezb M4 = izb.M(i6);
                ezb g = izb.g(i7, 76);
                cyb cybVar = eb6Var.H0;
                textView.setBackground(g0);
                izb.j(textView, g0, M4, g, cybVar);
                izb.X(textView, gyb.A6, eb6Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final wa6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        wa6 wa6Var = this.b;
                        switch (b) {
                            case 0:
                                eb6 eb6Var2 = wa6Var.c;
                                mo0.y0(eb6Var2.n1, eb6Var2.H0, eb6Var2.R1, null);
                                return;
                            case 1:
                                eb6 eb6Var3 = wa6Var.c;
                                bm.g(eb6Var3.W0());
                                eb6Var3.dismiss();
                                return;
                            case 2:
                                bm.g(wa6Var.c.W0());
                                return;
                            default:
                                eb6 eb6Var4 = wa6Var.c;
                                eb6Var4.H2.run();
                                eb6Var4.dismiss();
                                return;
                        }
                    }
                });
                if (eb6Var.H2 != null) {
                    ImageView imageView = new ImageView(eb6Var.getContext());
                    imageView.setImageResource(2131232388);
                    izb.s(imageView, gyb.d5, eb6Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    int M5 = bm.M(20.0f);
                    int o2 = hp2.o(gyb.u0(i7, eb6Var.H0), 76);
                    zv9 g02 = gyb.g0(M5, M5, M5, M5, 0, o2, o2);
                    ezb g2 = izb.g(i7, 76);
                    cyb cybVar2 = eb6Var.H0;
                    imageView.setBackground(g02);
                    izb.j(imageView, g02, null, g2, cybVar2);
                    nbVar.addView(imageView, l3f.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final wa6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            wa6 wa6Var = this.b;
                            switch (b) {
                                case 0:
                                    eb6 eb6Var2 = wa6Var.c;
                                    mo0.y0(eb6Var2.n1, eb6Var2.H0, eb6Var2.R1, null);
                                    return;
                                case 1:
                                    eb6 eb6Var3 = wa6Var.c;
                                    bm.g(eb6Var3.W0());
                                    eb6Var3.dismiss();
                                    return;
                                case 2:
                                    bm.g(wa6Var.c.W0());
                                    return;
                                default:
                                    eb6 eb6Var4 = wa6Var.c;
                                    eb6Var4.H2.run();
                                    eb6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(eb6Var.W0());
                textView.setGravity(17);
                cb6Var = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(bm.M(6.0f) + eb6Var.s0, 0, bm.M(6.0f) + eb6Var.s0, 0);
                linearLayout.setOrientation(1);
                oo6 oo6Var = new oo6(context);
                id6 id6Var = new id6(context, null);
                if (eb6Var.d1()) {
                    i3 = 2131753176;
                } else {
                    i3 = 2131753177;
                }
                SpannableStringBuilder V2 = bm.V2(ki6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753175, null));
                spannableStringBuilder.setSpan(new j41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = eb6Var.getContext().getResources().getDrawable(2131232069).mutate();
                int i8 = gyb.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                ip2 ip2Var = new ip2(0, mutate);
                ip2Var.a(i8);
                ip2Var.c(bm.M(18.0f));
                ip2Var.F = bm.M(11.0f);
                ip2Var.r = -bm.M(5.0f);
                spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
                id6Var.setText(TextUtils.concat(V2, " ", bm.J2(spannableStringBuilder, spannableString, ">")));
                id6Var.setTextSize(1, 14.0f);
                id6Var.setLineSpacing(bm.M(3.0f), 1.0f);
                cyb cybVar3 = eb6Var.H0;
                if (cybVar3 instanceof s83) {
                    izb.X(id6Var, gyb.s6, cybVar3);
                } else {
                    izb.X(id6Var, gyb.A6, cybVar3);
                }
                id6Var.setGravity(1);
                id6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final wa6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        wa6 wa6Var = this.b;
                        switch (b) {
                            case 0:
                                eb6 eb6Var2 = wa6Var.c;
                                mo0.y0(eb6Var2.n1, eb6Var2.H0, eb6Var2.R1, null);
                                return;
                            case 1:
                                eb6 eb6Var3 = wa6Var.c;
                                bm.g(eb6Var3.W0());
                                eb6Var3.dismiss();
                                return;
                            case 2:
                                bm.g(wa6Var.c.W0());
                                return;
                            default:
                                eb6 eb6Var4 = wa6Var.c;
                                eb6Var4.H2.run();
                                eb6Var4.dismiss();
                                return;
                        }
                    }
                });
                oo6Var.setOnClickListener(new tg5(id6Var, (byte) 20));
                if (eb6Var.e1()) {
                    o61 o61Var = new o61(eb6Var.H0, context, true);
                    o61Var.i(ki6.M0(2131751726, null), false, true);
                    o61Var.setOnClickListener(new View.OnClickListener(this) {
                        public final wa6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            wa6 wa6Var = this.b;
                            switch (b) {
                                case 0:
                                    eb6 eb6Var2 = wa6Var.c;
                                    mo0.y0(eb6Var2.n1, eb6Var2.H0, eb6Var2.R1, null);
                                    return;
                                case 1:
                                    eb6 eb6Var3 = wa6Var.c;
                                    bm.g(eb6Var3.W0());
                                    eb6Var3.dismiss();
                                    return;
                                case 2:
                                    bm.g(wa6Var.c.W0());
                                    return;
                                default:
                                    eb6 eb6Var4 = wa6Var.c;
                                    eb6Var4.H2.run();
                                    eb6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(eb6Var.x2, l3f.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(o61Var, l3f.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, l3f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(eb6Var.w2, l3f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(oo6Var, l3f.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(id6Var, l3f.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                cb6Var = linearLayout;
                break;
            case 9:
                cb6Var = new za6(eb6Var, context, eb6Var.H0);
                break;
            default:
                cb6 cb6Var2 = new cb6(eb6Var, context);
                eb6Var.U1 = cb6Var2;
                cb6Var = cb6Var2;
                break;
        }
        return g37.h(cb6Var, cb6Var, -1, -2);
    }
}
