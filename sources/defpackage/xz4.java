package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xz4 extends ky0 {
    public static final int[] C1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final mo2[] A1;
    public final mo2[] B1;
    public final ff0 h1;
    public final TL_stars.TL_starGiftUnique i1;
    public final String j1;
    public final long k1;
    public final ul5 l1;
    public final TextView m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final TextView q1;
    public final a61 r1;
    public final un s1;
    public final ImageView t1;
    public final ImageView u1;
    public final ls9 v1;
    public vj w1;
    public int x1;
    public int y1;
    public final bxa z1;

    public xz4(final int i, final long j, bxa bxaVar, final stb stbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, stbVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        ls9 ls9Var = new ls9((byte) 4);
        aj2[] aj2VarArr = (aj2[]) ls9Var.b;
        this.v1 = ls9Var;
        this.A1 = new mo2[1];
        this.B1 = new mo2[1];
        this.a = i;
        this.k1 = j;
        this.i1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.j1 = ny6.m(tL_starGiftUnique.num, ',', sb);
        this.z1 = bxaVar;
        this.y = true;
        this.O0 = true;
        int i2 = xtb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        c3b v = c3b.v(i, true);
        if (!v.b) {
            z = false;
            j2 = 0;
        } else {
            a.t();
            if (!d21.a()) {
                a.q();
                TL_stars.StarsAmount m = v.m();
                j2 = 0;
                if (m.nanos == 0 && m.amount == 0) {
                    z = false;
                }
            } else {
                j2 = 0;
            }
            z = true;
        }
        if (j > j2 && zg7.s1(i).Y1(j) == null && (X1 = zg7.s1(i).X1(Long.valueOf(j))) != null) {
            zg7.s1(i).e3(X1, 0, false, null);
        }
        sr srVar = zg7.s1(i).l4;
        wj wjVar = wj.a;
        vj h = vj.h(tL_starGiftUnique.offer_min_stars, wjVar);
        boolean z2 = z;
        vj h2 = vj.h(Math.max(h.a() << 1, srVar.p.f()), wjVar);
        wj wjVar2 = wj.b;
        vj j3 = vj.j(Math.max(h.e(wjVar2).o(2).b, srVar.q.f()), wjVar2);
        vj j4 = vj.j(Math.max(j3.b << 1, srVar.r.f()), wjVar2);
        wj wjVar3 = h.a;
        if (wjVar3 != h2.a) {
            b = 4;
        } else {
            b = 4;
            aj2VarArr[wjVar3.ordinal()] = new aj2(h, h2, (byte) 4);
        }
        wj wjVar4 = j3.a;
        if (wjVar4 == j4.a) {
            aj2VarArr[wjVar4.ordinal()] = new aj2(j3, j4, b);
        }
        LinearLayout j5 = dn9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(pf6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(8388627);
        int i3 = xtb.G6;
        vub.X(textView, i3, stbVar);
        j5.addView(textView, tye.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        if (z2) {
            ul5 ul5Var = new ul5(context, stbVar);
            this.l1 = ul5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(pf6.M0(2131744016, null));
            arrayList.add(pf6.M0(2131744015, null));
            ul5Var.b(arrayList, new ag1(this, (byte) 2));
            j5.addView(ul5Var, tye.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.l1 = null;
        }
        LinearLayout y0 = my7.y0(context, stbVar);
        j5.addView(y0, tye.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        wt2.t(textView2, 1, 15.0f);
        vub.X(textView2, xtb.L6, stbVar);
        y0.addView(textView2, tye.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, tye.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.t1 = imageView;
        imageView.setImageResource(2131232779);
        frameLayout.addView(imageView, tye.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.u1 = imageView2;
        imageView2.setImageResource(2131231964);
        frameLayout.addView(imageView2, tye.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(ol.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i4 = xtb.o6;
        editTextBoldCursor.setCursorColor(xtb.v0(i4, stbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(xtb.v0(xtb.H6, stbVar));
        vub.X(editTextBoldCursor, i3, stbVar);
        frameLayout.addView(editTextBoldCursor, tye.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        un unVar = new un(context, false, false, false);
        this.s1 = unVar;
        int i5 = xtb.y6;
        vub.U(unVar, i5, stbVar);
        unVar.setTextSize(ol.M(17.0f));
        unVar.setGravity(5);
        frameLayout.addView(unVar, tye.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 14.0f);
        j5.addView(textView3, tye.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = my7.y0(context, stbVar);
        y02.setOrientation(0);
        y02.setGravity(16);
        j5.addView(y02, tye.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        jg4.u(16.0f, 2131749667, 1, textView4, null);
        vub.X(textView4, i3, stbVar);
        TextView m2 = op8.m(y02, textView4, tye.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.p1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(ol.M(4.0f));
        vub.X(m2, i4, stbVar);
        y02.addView(m2, tye.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new kj3(this, (byte) 24));
        TextView textView5 = new TextView(context);
        this.q1 = textView5;
        textView5.setTextSize(1, 14.0f);
        vub.X(textView5, i5, stbVar);
        j5.addView(textView5, tye.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        a61 i6 = utb.i(24, stbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                vj vjVar;
                final boolean z3;
                String a0;
                int i7;
                xz4 xz4Var;
                int i8;
                xz4 xz4Var2 = xz4.this;
                if (xz4Var2.r1.e0) {
                    int i9 = i;
                    if (zg7.s1(i9).w2()) {
                        i5.b(i9);
                        return;
                    }
                    c3b u = c3b.u(i9, xz4Var2.w1.a);
                    if (u.e) {
                        vjVar = vj.m(u.m());
                    } else {
                        vjVar = null;
                    }
                    wj wjVar5 = wj.a;
                    wj wjVar6 = wj.b;
                    if (vjVar != null) {
                        long j6 = vjVar.b;
                        vj vjVar2 = xz4Var2.w1;
                        if (j6 >= vjVar2.b) {
                            String str = xz4Var2.j1;
                            long j7 = xz4Var2.k1;
                            String d = vjVar2.d();
                            if (xz4Var2.w1.a == wjVar6) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinearLayout linearLayout = new LinearLayout(xz4Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(xz4Var2.getContext());
                            textView6.setText(pf6.M0(2131749669, null));
                            int i10 = xtb.j5;
                            jg4.w(textView6, i10, xz4Var2.H0, 1, 20.0f);
                            linearLayout.addView(textView6, tye.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(xz4Var2.getContext());
                            vub.X(textView7, i10, xz4Var2.H0);
                            textView7.setTextSize(1, 16.0f);
                            if (xz4Var2.w1.a == wjVar5) {
                                a0 = pf6.a0(null, null, 2131749620, d, uh3.s(j7), str);
                            } else {
                                a0 = pf6.a0(null, null, 2131749619, d, uh3.s(j7), str);
                            }
                            textView7.setText(ol.T2(a0));
                            linearLayout.addView(textView7, tye.t(-1, -2, 48, 24, 4, 24, 4));
                            epb epbVar = new epb(xz4Var2.getContext(), xz4Var2.H0);
                            final long M1 = zg7.s1(xz4Var2.a).M1(j7);
                            final vj h3 = vj.h(M1, wjVar5);
                            epbVar.g(pf6.M0(2131749641, null), f5b.b1(z3, pf6.a0(null, null, 2131749677, d), 0.8f, null), null, null);
                            int i11 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                            if (i11 > 0) {
                                i7 = 0;
                                epbVar.g(pf6.M0(2131749642, null), f5b.b1(false, pf6.a0(null, null, 2131749677, h3.d()), 0.8f, null), null, null);
                            } else {
                                i7 = 0;
                            }
                            epbVar.g(pf6.M0(2131749643, null), pf6.G(xz4Var2.x1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                            linearLayout.addView(epbVar, tye.t(-1, -2, 48, 23, 16, 23, 4));
                            dda.B(xz4Var2.a);
                            final long D = dda.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (i11 == 0) {
                                spannableStringBuilder.append((CharSequence) f5b.V0(pf6.a0(null, null, 2131749649, d), z3));
                                xz4Var = xz4Var2;
                                i8 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(pf6.V(null, null, 2131749648, f5b.V0(pf6.a0(null, null, 2131749647, d), true), f5b.T0(pf6.a0(null, null, 2131749647, h3.d()))));
                                xz4Var = xz4Var2;
                                i8 = 0;
                            } else {
                                xz4Var = xz4Var2;
                                i8 = 0;
                                spannableStringBuilder.append((CharSequence) f5b.T0(pf6.a0(null, null, 2131749649, vj.j(xz4Var2.w1.b + h3.b, wjVar5).d())));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, xz4Var.H0, xz4Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final xz4 xz4Var3 = xz4Var;
                            alertDialog$Builder.j(spannableStringBuilder, new md() {
                                @Override
                                public final void n(pd pdVar, int i12) {
                                    vj vjVar3;
                                    vj j8;
                                    long j9 = M1;
                                    int i13 = (j9 > 0L ? 1 : (j9 == 0L ? 0 : -1));
                                    xz4 xz4Var4 = xz4.this;
                                    if (i13 > 0) {
                                        int i14 = xz4Var4.a;
                                        wj wjVar7 = wj.a;
                                        c3b u2 = c3b.u(i14, wjVar7);
                                        if (u2.e) {
                                            vjVar3 = vj.m(u2.m());
                                        } else {
                                            vjVar3 = null;
                                        }
                                        if (z3) {
                                            j8 = vj.h(j9, wjVar7);
                                        } else {
                                            j8 = vj.j(xz4Var4.w1.b + h3.b, wjVar7);
                                        }
                                        if (vjVar3 == null || vjVar3.b < j8.b) {
                                            new v4b(xz4Var4.getContext(), xz4Var4.H0, j8.a(), 14, null, null, xz4Var4.k1).show();
                                            return;
                                        }
                                    }
                                    j11 g = pdVar.g(-1, true, true);
                                    g.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = xz4Var4.w1.q();
                                    tL_sendStarGiftOffer.peer = zg7.s1(xz4Var4.a).j1(xz4Var4.k1);
                                    tL_sendStarGiftOffer.duration = xz4Var4.x1;
                                    tL_sendStarGiftOffer.slug = xz4Var4.i1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (i13 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j9;
                                    }
                                    ConnectionsManager.getInstance(xz4Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p(xz4Var4, g, pdVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.Y0 = true;
                            pdVar.show();
                            return;
                        }
                    }
                    vj vjVar3 = xz4Var2.w1;
                    wj wjVar7 = vjVar3.a;
                    Context context2 = context;
                    stb stbVar2 = stbVar;
                    if (wjVar7 == wjVar5) {
                        new v4b(context2, stbVar2, vjVar3.a(), 14, null, null, j).show();
                    } else if (wjVar7 == wjVar6) {
                        new onb(context2, stbVar2, vjVar3, null).show();
                    }
                }
            }
        });
        j5.addView(i6, tye.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j5;
        ff0 ff0Var = new ff0(i, stbVar, context);
        this.h1 = ff0Var;
        e5f.a(ff0Var);
        ff0Var.setOnClickListener(new uz4(this, context, stbVar, (byte) 0));
        this.c.addView(ff0Var, tye.d(-2, -2.0f, 49, 0.0f, (ol.m / ol.p) + 8.0f, 0.0f, 0.0f));
        z0(vj.j(0L, wjVar), false, true, false);
        A0(86400, false);
        editTextBoldCursor.addTextChangedListener(new wz4(this));
    }

    public final void A0(int i, boolean z) {
        if (this.x1 != i) {
            this.x1 = i;
            String G = pf6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.p1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(xtb.v0(xtb.o6, this.H0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override
    public final void show() {
        super.show();
        ol.e3(new vl4(this, (byte) 17), 50L);
    }

    public final void y0(boolean z) {
        boolean z2;
        if (this.y1 == 0 && this.w1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        a61 a61Var = this.r1;
        if (a61Var.e0 != z2) {
            a61Var.setEnabled(z2);
            a61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = a61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                op8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            a61Var.setAlpha(f);
        }
    }

    public final void z0(vj vjVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        ?? r16;
        int i;
        int i2;
        int i3;
        boolean z7;
        int i4;
        int i5;
        int i6;
        boolean z8;
        String E;
        mo2[] mo2VarArr;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        vj vjVar2 = vjVar;
        wj wjVar = wj.a;
        wj wjVar2 = wj.b;
        vj vjVar3 = this.w1;
        int i8 = this.y1;
        this.y1 = 0;
        if (vjVar2 != null) {
            this.w1 = vjVar2;
        } else {
            vjVar2 = vj.j(0L, vjVar3.a);
            this.w1 = vjVar2;
            this.y1 |= 1;
        }
        long j = ((vj) ((aj2[]) this.v1.b)[vjVar2.a.ordinal()].c).b;
        vj vjVar4 = this.w1;
        if (j < vjVar4.b) {
            this.y1 |= 4;
        }
        if (!vjVar4.l() && ((vj) ((aj2[]) this.v1.b)[this.w1.a.ordinal()].b).b > this.w1.b) {
            this.y1 |= 2;
        }
        if (!z2 && vjVar3.a == this.w1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && vjVar3.b == this.w1.b) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z2 && i8 == this.y1) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z4) {
            ImageView imageView = this.u1;
            ls9 ls9Var = this.v1;
            TextView textView = this.q1;
            EditTextBoldCursor editTextBoldCursor = this.n1;
            ul5 ul5Var = this.l1;
            boolean z9 = false;
            if (ul5Var != null) {
                if (this.w1.a == wjVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                ul5Var.a(i7, z3);
            }
            String s = uh3.s(this.k1);
            wj wjVar3 = this.w1.a;
            if (wjVar3 == wjVar) {
                dn9.r(null, null, 2131749666, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((vj) ((aj2[]) ls9Var.b)[this.w1.a.ordinal()].c).a()).length())});
            } else if (wjVar3 == wjVar2) {
                dn9.r(null, null, 2131749665, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((vj) ((aj2[]) ls9Var.b)[this.w1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.t1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.w1.a == wjVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.w1.a == wjVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.w1.a == wjVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.w1.a == wjVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.w1.a == wjVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.w1.a == wjVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.w1.a == wjVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.w1.a == wjVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            ff0 ff0Var = this.h1;
            r16 = z9;
            if (ff0Var != null) {
                wj wjVar4 = this.w1.a;
                r16 = z9;
                if (ff0Var.e != wjVar4) {
                    ff0Var.e = wjVar4;
                    ff0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.w1.a == wjVar) {
                i = 2131749636;
            } else {
                i = 2131749628;
            }
            this.m1.setText(pf6.M0(i, null));
            ls9 ls9Var2 = this.v1;
            String str = this.j1;
            TextView textView2 = this.o1;
            wj wjVar5 = this.w1.a;
            int i9 = this.y1;
            if ((i9 & 4) != 0) {
                if (wjVar5 == wjVar) {
                    i6 = 2131749634;
                } else {
                    i6 = 2131749626;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((vj) ((aj2[]) ls9Var2.b)[wjVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                dn9.r(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (wjVar5 == wjVar) {
                    i3 = 2131749633;
                } else {
                    i3 = 2131749625;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((vj) ((aj2[]) ls9Var2.b)[wjVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                dn9.r(null, null, i3, objArr2, textView2);
            } else {
                if (wjVar5 == wjVar) {
                    i2 = 2131749635;
                } else {
                    i2 = 2131749627;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                dn9.r(null, null, i2, objArr3, textView2);
            }
            if ((this.y1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = xtb.q7;
            } else {
                i4 = xtb.y6;
            }
            vub.X(textView2, i4, this.H0);
            EditTextBoldCursor editTextBoldCursor2 = this.n1;
            if (z7) {
                i5 = xtb.q7;
            } else {
                i5 = xtb.G6;
            }
            vub.X(editTextBoldCursor2, i5, this.H0);
        }
        if (z4 || z5 || z6) {
            vj vjVar5 = this.w1;
            if (vjVar5.a == wjVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            a61 a61Var = this.r1;
            if (z8) {
                E = vjVar5.b();
            } else {
                E = pf6.E(vjVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = pf6.a0(null, null, 2131749670, objArr4);
            if (z8) {
                mo2VarArr = this.B1;
            } else {
                mo2VarArr = this.A1;
            }
            a61Var.i(f5b.t1(f5b.Z0(z8, a0, mo2VarArr), z8), z3, true);
            y0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            wj wjVar6 = this.w1.a;
            int i10 = this.a;
            if (wjVar6 == wjVar2) {
                d = zg7.s1(i10).l4.k.i;
            } else {
                d = zg7.s1(i10).l4.B3.i * 1.0E-5d;
            }
            aj0.h();
            sb.append(aj0.f("USD", 2, (long) (this.w1.c() * d * 100.0d), r16));
            this.s1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.w1.b();
            this.n1.setText(b);
            this.n1.setSelection(b.length());
        }
    }
}
