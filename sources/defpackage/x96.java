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
public final class x96 extends gf9 {
    public final fa6 c;

    public x96(fa6 fa6Var) {
        this.c = fa6Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        fa6 fa6Var = this.c;
        int i = fa6Var.Y1;
        if ((i != 11 && i != 34) || fa6Var.P1) {
            int i2 = ig9Var.f;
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
        fa6 fa6Var = this.c;
        if (fa6Var.c2 == i) {
            return 0;
        }
        if (fa6Var.d2 == i) {
            return 2;
        }
        if (fa6Var.e2 == i) {
            return 3;
        }
        if (fa6Var.h2 == i) {
            return 5;
        }
        if (fa6Var.i2 == i) {
            return 6;
        }
        if (fa6Var.Q1 == i) {
            return 7;
        }
        if (fa6Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = fa6Var.l2;
        if (arrayList != null && i >= (i2 = fa6Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = fa6Var.Y1;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        fa6 fa6Var = this.c;
        int i2 = fa6Var.Y1;
        HashSet hashSet = fa6Var.p2;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        ni5 ni5Var = (ni5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) fa6Var.q2.get(i - fa6Var.f2);
                            String str2 = (String) fa6Var.r2.get(i - fa6Var.f2);
                            String str3 = chat.title;
                            if (i == fa6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            ni5Var.e(chat, str3, str2, z3);
                            ni5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) fa6Var.s2.get(i - fa6Var.f2);
                            ArrayList arrayList = fa6Var.t2;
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
                            ni5Var.S = true;
                            ni5Var.R = requirementtocontactpremium;
                            ni5Var.g();
                            if (z) {
                                d0 = kh6.M0(2131748864, null);
                            } else {
                                d0 = kh6.d0(fa6Var.a, user, null, null);
                            }
                            String m = sx2.m(0, user.first_name, user.last_name);
                            if (i == fa6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            ni5Var.e(user, m, d0, z3);
                            ni5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                zk5 zk5Var = (zk5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        zk5Var.setText(kh6.M0(2131742282, null));
                        return;
                    } else {
                        zk5Var.setText(kh6.M0(2131748768, null));
                        return;
                    }
                } else if (fa6Var.P1) {
                    zk5Var.setText(kh6.M0(2131752367, null));
                    return;
                } else if (fa6Var.s2.size() == 1) {
                    zk5Var.setText(kh6.M0(2131752364, null));
                    return;
                } else {
                    zk5Var.setText(kh6.M0(2131752363, null));
                    return;
                }
            }
            int i4 = i - fa6Var.k2;
            ArrayList arrayList2 = fa6Var.l2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                aa6 aa6Var = (aa6) view;
                z96 z96Var = (z96) fa6Var.l2.get(i4);
                rp0 rp0Var = aa6Var.c;
                ImageView imageView = aa6Var.a;
                qua quaVar = aa6Var.b;
                if (z96Var instanceof y96) {
                    aa6Var.f = (y96) z96Var;
                    aa6Var.e = null;
                    imageView.setVisibility(8);
                    quaVar.setVisibility(8);
                    rp0Var.setVisibility(0);
                    qua quaVar2 = aa6Var.d;
                    y96 y96Var = aa6Var.f;
                    if (y96Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    quaVar2.l(kh6.G(y96Var.g, str, new Object[0]), false);
                    return;
                } else if (z96Var != null) {
                    aa6Var.f = null;
                    aa6Var.e = z96Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(aa6Var.e.a);
                    quaVar.setVisibility(0);
                    z96 z96Var2 = aa6Var.e;
                    if (z96Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(aa6Var.e.d);
                        sb.append("_");
                        int i5 = aa6Var.e.e;
                        kh6.D0();
                        sb.append(kh6.f1(kh6.D0().A.a(i5)));
                        String N0 = kh6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = kh6.N0(aa6Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(op9.l(new StringBuilder(), aa6Var.e.e, ""));
                            spannableString.setSpan(new pgc(bm.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        quaVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = kh6.M0(z96Var2.b, null);
                        if (aa6Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(aa6Var.e.c);
                                spannableString2.setSpan(new pgc(bm.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            quaVar.l(spannableStringBuilder2, false);
                        } else {
                            quaVar.l(M0, false);
                        }
                    }
                    rp0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) fa6Var.Z1.get(i - fa6Var.f2);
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
    public final ig9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        int i2;
        da6 da6Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        fa6 fa6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new w96(this), true, 9);
                da6Var = nbVar;
                break;
            case 2:
                int i4 = nwb.a7;
                View skaVar = new ska(context, nwb.w0(i4, fa6Var.H0), 0);
                lxb.h(i4, fa6Var.H0, skaVar);
                da6Var = skaVar;
                break;
            case 3:
                View zk5Var = new zk5(context);
                zk5Var.setPadding(0, 0, 0, bm.M(8.0f));
                da6Var = zk5Var;
                break;
            case 4:
                View ni5Var = new ni5(1, 0, fa6Var.H0, context, false, false);
                int i5 = fa6Var.s0;
                ni5Var.setPadding(i5, 0, i5, 0);
                da6Var = ni5Var;
                break;
            case 5:
                bo4 bo4Var = new bo4(context, null);
                if (fa6Var.Y1 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                bo4Var.setViewType(i2);
                bo4Var.setIsSingleCell(true);
                bo4Var.setIgnoreHeightCheck(true);
                bo4Var.setItemsCount(10);
                da6Var = bo4Var;
                break;
            case 6:
                da6Var = new q82(fa6Var.getContext(), (byte) 11);
                break;
            case 7:
                nbVar = new FrameLayout(fa6Var.getContext());
                nbVar.setPadding(bm.M(6.0f) + fa6Var.s0, 0, bm.M(6.0f) + fa6Var.s0, 0);
                TextView textView = new TextView(context);
                if (fa6Var.H2 == null && we2.N(fa6Var.Z0())) {
                    fa6Var.H2 = new l66(this, (byte) 3);
                }
                int M = bm.M(18.0f);
                int M2 = bm.M(13.0f);
                if (fa6Var.H2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, bm.M(f), bm.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, k1f.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = bm.M(8.0f);
                int i6 = nwb.e7;
                int w0 = nwb.w0(i6, fa6Var.H0);
                int i7 = nwb.i6;
                int o = vo2.o(nwb.w0(i7, fa6Var.H0), 76);
                pg0 i0 = nwb.i0(M3, M3, M3, M3, w0, o, o);
                hxb M4 = lxb.M(i6);
                hxb g = lxb.g(i7, 76);
                iwb iwbVar = fa6Var.H0;
                textView.setBackground(i0);
                lxb.j(textView, i0, M4, g, iwbVar);
                lxb.X(textView, nwb.G6, fa6Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final x96 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        x96 x96Var = this.b;
                        switch (b) {
                            case 0:
                                fa6 fa6Var2 = x96Var.c;
                                lo0.y0(fa6Var2.n1, fa6Var2.H0, fa6Var2.R1, null);
                                return;
                            case 1:
                                fa6 fa6Var3 = x96Var.c;
                                bm.g(fa6Var3.W0());
                                fa6Var3.dismiss();
                                return;
                            case 2:
                                bm.g(x96Var.c.W0());
                                return;
                            default:
                                fa6 fa6Var4 = x96Var.c;
                                fa6Var4.H2.run();
                                fa6Var4.dismiss();
                                return;
                        }
                    }
                });
                if (fa6Var.H2 != null) {
                    ImageView imageView = new ImageView(fa6Var.getContext());
                    imageView.setImageResource(2131232388);
                    lxb.s(imageView, nwb.j5, fa6Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    int M5 = bm.M(20.0f);
                    int o2 = vo2.o(nwb.w0(i7, fa6Var.H0), 76);
                    pg0 i02 = nwb.i0(M5, M5, M5, M5, 0, o2, o2);
                    hxb g2 = lxb.g(i7, 76);
                    iwb iwbVar2 = fa6Var.H0;
                    imageView.setBackground(i02);
                    lxb.j(imageView, i02, null, g2, iwbVar2);
                    nbVar.addView(imageView, k1f.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final x96 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            x96 x96Var = this.b;
                            switch (b) {
                                case 0:
                                    fa6 fa6Var2 = x96Var.c;
                                    lo0.y0(fa6Var2.n1, fa6Var2.H0, fa6Var2.R1, null);
                                    return;
                                case 1:
                                    fa6 fa6Var3 = x96Var.c;
                                    bm.g(fa6Var3.W0());
                                    fa6Var3.dismiss();
                                    return;
                                case 2:
                                    bm.g(x96Var.c.W0());
                                    return;
                                default:
                                    fa6 fa6Var4 = x96Var.c;
                                    fa6Var4.H2.run();
                                    fa6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(fa6Var.W0());
                textView.setGravity(17);
                da6Var = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(bm.M(6.0f) + fa6Var.s0, 0, bm.M(6.0f) + fa6Var.s0, 0);
                linearLayout.setOrientation(1);
                on6 on6Var = new on6(context);
                ic6 ic6Var = new ic6(context, null);
                if (fa6Var.d1()) {
                    i3 = 2131753175;
                } else {
                    i3 = 2131753176;
                }
                SpannableStringBuilder V2 = bm.V2(kh6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131753174, null));
                spannableStringBuilder.setSpan(new j41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = fa6Var.getContext().getResources().getDrawable(2131232069).mutate();
                int i8 = nwb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                wo2 wo2Var = new wo2(0, mutate);
                wo2Var.a(i8);
                wo2Var.c(bm.M(18.0f));
                wo2Var.F = bm.M(11.0f);
                wo2Var.r = -bm.M(5.0f);
                spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
                ic6Var.setText(TextUtils.concat(V2, " ", bm.J2(spannableStringBuilder, spannableString, ">")));
                ic6Var.setTextSize(1, 14.0f);
                ic6Var.setLineSpacing(bm.M(3.0f), 1.0f);
                iwb iwbVar3 = fa6Var.H0;
                if (iwbVar3 instanceof g83) {
                    lxb.X(ic6Var, nwb.y6, iwbVar3);
                } else {
                    lxb.X(ic6Var, nwb.G6, iwbVar3);
                }
                ic6Var.setGravity(1);
                ic6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final x96 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        x96 x96Var = this.b;
                        switch (b) {
                            case 0:
                                fa6 fa6Var2 = x96Var.c;
                                lo0.y0(fa6Var2.n1, fa6Var2.H0, fa6Var2.R1, null);
                                return;
                            case 1:
                                fa6 fa6Var3 = x96Var.c;
                                bm.g(fa6Var3.W0());
                                fa6Var3.dismiss();
                                return;
                            case 2:
                                bm.g(x96Var.c.W0());
                                return;
                            default:
                                fa6 fa6Var4 = x96Var.c;
                                fa6Var4.H2.run();
                                fa6Var4.dismiss();
                                return;
                        }
                    }
                });
                on6Var.setOnClickListener(new tf5(ic6Var, (byte) 19));
                if (fa6Var.e1()) {
                    l61 l61Var = new l61(fa6Var.H0, context, true);
                    l61Var.i(kh6.M0(2131751725, null), false, true);
                    l61Var.setOnClickListener(new View.OnClickListener(this) {
                        public final x96 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            x96 x96Var = this.b;
                            switch (b) {
                                case 0:
                                    fa6 fa6Var2 = x96Var.c;
                                    lo0.y0(fa6Var2.n1, fa6Var2.H0, fa6Var2.R1, null);
                                    return;
                                case 1:
                                    fa6 fa6Var3 = x96Var.c;
                                    bm.g(fa6Var3.W0());
                                    fa6Var3.dismiss();
                                    return;
                                case 2:
                                    bm.g(x96Var.c.W0());
                                    return;
                                default:
                                    fa6 fa6Var4 = x96Var.c;
                                    fa6Var4.H2.run();
                                    fa6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(fa6Var.x2, k1f.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(l61Var, k1f.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, k1f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(fa6Var.w2, k1f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(on6Var, k1f.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(ic6Var, k1f.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                da6Var = linearLayout;
                break;
            case 9:
                da6Var = new aa6(fa6Var, context, fa6Var.H0);
                break;
            default:
                da6 da6Var2 = new da6(fa6Var, context);
                fa6Var.U1 = da6Var2;
                da6Var = da6Var2;
                break;
        }
        return j07.h(da6Var, da6Var, -1, -2);
    }
}
