package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class x71 extends la {
    public final byte d;
    public final Context e;
    public final e f;

    public x71(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i;
        switch (this.d) {
            case 0:
                z71 z71Var = (z71) this.f;
                if (xa9Var.b() != z71Var.K && (((i = xa9Var.f) != 2 || z71Var.H <= 0 || z71Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = xa9Var.f;
                if (i2 == 0 || i2 == 4) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((z71) eVar).g0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).J.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((v71) ((z71) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList.size()) {
                    return ((wr7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        int i2;
        String str;
        tnb tnbVar;
        float f;
        float f2;
        boolean z;
        String format;
        boolean z2;
        Boolean bool;
        boolean z3;
        float f3;
        byte b = this.d;
        e eVar = this.f;
        boolean z4 = true;
        switch (b) {
            case 0:
                z71 z71Var = (z71) eVar;
                ArrayList arrayList = z71Var.g0;
                v71 v71Var = (v71) arrayList.get(i);
                int i3 = xa9Var.f;
                View view = xa9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            z71Var.y0();
                                            return;
                                        case 10:
                                            n71 n71Var = z71Var.Y;
                                            if (n71Var != null && !z71Var.L) {
                                                long j = z71Var.H;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = z71Var.I;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = z71Var.J;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                n71Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            ai2 ai2Var = (ai2) view;
                                            int i5 = v71Var.f;
                                            if (i5 < 0) {
                                                z = z71Var.o0();
                                            } else {
                                                z = z71Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = v71Var.d;
                                            int[] iArr = z71Var.V;
                                            int i6 = v71Var.f;
                                            if (i6 < 0) {
                                                i6 = 9;
                                            }
                                            int i7 = iArr[i6];
                                            if (i7 <= 0) {
                                                format = String.format("<%.1f%%", Float.valueOf(1.0f));
                                            } else {
                                                format = String.format("%d%%", Integer.valueOf(i7));
                                            }
                                            SpannableString spannableString = new SpannableString(format);
                                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                                            spannableString.setSpan(new bbc(hm.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String i0 = hm.i0(v71Var.g, false, false);
                                            if (v71Var.f >= 0 ? !v71Var.j : !z71Var.M) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            ai2Var.e(spannableStringBuilder, i0, z5, z2, false);
                                            int i8 = v71Var.h;
                                            int i9 = brb.k7;
                                            vh2 vh2Var = ai2Var.r;
                                            if (vh2Var != null) {
                                                vh2Var.b(i8, i8, i9);
                                            }
                                            if (v71Var.f < 0) {
                                                bool = Boolean.valueOf(z71Var.M);
                                            } else {
                                                bool = null;
                                            }
                                            ai2Var.setCollapsed(bool);
                                            if (v71Var.f == -1) {
                                                ai2Var.d(new k1(this, (byte) 29), new t(this, ai2Var, (byte) 27));
                                            } else {
                                                ai2Var.d(null, null);
                                            }
                                            ai2Var.setPad(v71Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                tnb tnbVar2 = (tnb) view;
                                w61 w61Var = z71Var.getMessagesController().i4;
                                int i10 = v71Var.c;
                                int size = w61Var.d(((v71) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = nd6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = w61.f(w61Var.c(i10));
                                if (((v71) arrayList.get(i)).c == 0) {
                                    tnbVar = tnbVar2;
                                    tnbVar.r(nd6.M0(2131746450, null), f4, true, 2131232155, -11565578, -13276952, true);
                                } else {
                                    tnbVar = tnbVar2;
                                    if (((v71) arrayList.get(i)).c == 1) {
                                        tnbVar.r(nd6.M0(2131749179, null), f4, true, 2131232154, -11154873, -14175180, true);
                                    } else if (((v71) arrayList.get(i)).c == 2) {
                                        tnbVar.r(nd6.M0(2131752599, null), f4, true, 2131232153, -1007845, -1996271, true);
                                    } else if (((v71) arrayList.get(i)).c == 3) {
                                        tnbVar.r(nd6.M0(2131752595, null), f4, false, 2131232160, -765355, -2148011, false);
                                    }
                                }
                                tnbVar.setSubtitle(str);
                                return;
                            }
                            fh5 fh5Var = (fh5) view;
                            fh5Var.setText(((v71) arrayList.get(i)).d);
                            ((v71) arrayList.get(i)).getClass();
                            fh5Var.setTopMargin(15);
                            ((v71) arrayList.get(i)).getClass();
                            fh5Var.setBottomMargin(0);
                            return;
                        }
                        final b8b b8bVar = (b8b) view;
                        boolean z6 = z71Var.L;
                        long j4 = z71Var.e;
                        long j5 = z71Var.H;
                        long j6 = z71Var.J;
                        long j7 = z71Var.I;
                        bj4 bj4Var = b8bVar.J;
                        View view2 = b8bVar.x;
                        TextView textView = b8bVar.n;
                        TextView textView2 = b8bVar.h;
                        TextView textView3 = b8bVar.w;
                        rpb rpbVar = b8bVar.E;
                        b8bVar.e = z6;
                        TextView textView4 = b8bVar.r;
                        textView4.setText(nd6.a0("TotalDeviceFreeSize", null, 2131743596, hm.i0(j6, false, false)));
                        TextView textView5 = b8bVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(nd6.a0("TotalDeviceSize", null, 2131743595, hm.i0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            rpbVar.setVisibility(8);
                            b8bVar.F = 0.0f;
                            b8bVar.G = 0.0f;
                            if (bj4Var != null) {
                                bj4Var.c(textView3);
                            }
                        } else {
                            if (bj4Var != null) {
                                bj4Var.F(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                rpbVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                rpbVar.c(nd6.M0(2131751980, null), hm.i0(j5, false, false), false, true);
                                textView2.setText(nd6.a0("TelegramCacheSize", null, 2131743867, hm.i0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(nd6.a0("LocalDatabaseSize", null, 2131748491, hm.i0(j4, false, false)));
                                view2.setVisibility(8);
                                rpbVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (b8bVar.F != f6) {
                                ValueAnimator valueAnimator = b8bVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(b8bVar.F, f6);
                                b8bVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        b8b b8bVar2 = b8bVar;
                                        b8bVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                b8bVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                b8bVar2.invalidate();
                                                return;
                                            default:
                                                b8bVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                b8bVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                b8bVar.H.start();
                            }
                            if (b8bVar.G != f7) {
                                ValueAnimator valueAnimator2 = b8bVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(b8bVar.G, f7);
                                b8bVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        b8b b8bVar2 = b8bVar;
                                        b8bVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                b8bVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                b8bVar2.invalidate();
                                                return;
                                            default:
                                                b8bVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                b8bVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                b8bVar.I.start();
                            }
                        }
                        asb.X(rpbVar.getTextView(), brb.G6, null);
                        b8bVar.requestLayout();
                        return;
                    }
                    ((job) view).setText(hm.S2(v71Var.e));
                    return;
                }
                rpb rpbVar2 = (rpb) view;
                if (i == z71Var.K) {
                    rpbVar2.c(nd6.M0(2131748156, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    wr7 wr7Var = (wr7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((wr7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = xa9Var.f;
                    View view3 = xa9Var.a;
                    switch (i12) {
                        case 0:
                            ((fh5) view3).setText(wr7Var.e);
                            return;
                        case 1:
                            ((xnb) view3).f(String.valueOf(wr7Var.e), wr7Var.i, z3);
                            return;
                        case 2:
                            ((xdc) view3).f(wr7Var.g, null, z3);
                            return;
                        case 3:
                            ((znb) view3).b(wr7Var.h, String.valueOf(wr7Var.e), z3);
                            return;
                        case 4:
                            job jobVar = (job) view3;
                            if (wr7Var.e == null) {
                                jobVar.setFixedSize(12);
                                jobVar.setText(null);
                                return;
                            }
                            jobVar.setFixedSize(0);
                            jobVar.setText(wr7Var.e);
                            return;
                        case 5:
                            ((rpb) view3).c(wr7Var.e, wr7Var.f, false, z3);
                            return;
                        case 6:
                            zq7 zq7Var = (zq7) view3;
                            zq7Var.setDrawLine(true);
                            zq7Var.setChecked(wr7Var.i);
                            zq7Var.b(wr7Var.e, wr7Var.f, wr7Var.d, wr7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            tnb tnbVar3 = (tnb) view3;
                            if (wr7Var.d == 0) {
                                tnbVar3.g(-1, brb.p7);
                                tnbVar3.k(String.valueOf(wr7Var.e), z3);
                                return;
                            }
                            tnbVar3.g(brb.v6, brb.u6);
                            tnbVar3.o(wr7Var.d, String.valueOf(wr7Var.e), z3);
                            return;
                        case 8:
                            vr7 vr7Var = (vr7) view3;
                            vr7Var.g(brb.v6, brb.u6);
                            String str3 = wr7Var.e;
                            if (wr7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = vr7Var.a0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            um8.t(animate.rotation(f3), r53.h, 340L);
                            vr7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        xl4 xl4Var;
        int i2;
        w71 w71Var;
        wqb wqbVar;
        FrameLayout zq7Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                z71 z71Var = (z71) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            ?? frameLayout = new FrameLayout(context);
                            Paint paint = new Paint(1);
                            frameLayout.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            frameLayout.b = paint3;
                            Paint paint4 = new Paint(1);
                            frameLayout.c = paint4;
                            frameLayout.d = new Paint();
                            ff1 ff1Var = new ff1(220, 255);
                            frameLayout.M = ff1Var;
                            frameLayout.setWillNotDraw(false);
                            ff1Var.k = false;
                            paint.setStrokeWidth(hm.L(6.0f));
                            paint2.setStrokeWidth(hm.L(6.0f));
                            paint3.setStrokeWidth(hm.L(6.0f));
                            paint4.setStrokeWidth(hm.L(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            fi9 fi9Var = new fi9((byte) 11, context, frameLayout);
                            frameLayout.f = fi9Var;
                            frameLayout.addView(fi9Var, dve.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, dve.c(-2.0f, -1));
                            xt8 xt8Var = new xt8(context, (byte) 14);
                            linearLayout.addView(xt8Var, dve.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = brb.y6;
                            asb.X(textView, i4, null);
                            String M0 = nd6.M0(2131752592, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                bj4 bj4Var = new bj4(textView);
                                frameLayout.J = bj4Var;
                                bj4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(hm.L(6.0f));
                            asb.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(hm.L(6.0f));
                            asb.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(hm.L(6.0f));
                            asb.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(hm.L(6.0f));
                            asb.X(textView5, i4, null);
                            frameLayout.y = brb.w0(null, brb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(hm.L(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), co2.p(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(hm.L(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), co2.p(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(hm.L(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(hm.L(6.0f));
                            xt8Var.addView(textView, dve.c(-2.0f, -2));
                            xt8Var.addView(textView3, dve.c(-2.0f, -2));
                            xt8Var.addView(textView2, dve.c(-2.0f, -2));
                            xt8Var.addView(textView5, dve.c(-2.0f, -2));
                            xt8Var.addView(textView4, dve.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, dve.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            asb.h(brb.d7, null, view);
                            rpb rpbVar = new rpb(frameLayout.getContext());
                            frameLayout.E = rpbVar;
                            linearLayout.addView(rpbVar, dve.o(-1, -2));
                            xl4Var = frameLayout;
                            break;
                        case 3:
                            xl4Var = new fh5(context);
                            break;
                        case 4:
                            upa upaVar = new upa(context, null);
                            upaVar.setCallback(new rn0((byte) 15));
                            int i5 = rha.F;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            upaVar.b(i2, null, nd6.G(3, "Days", new Object[0]), nd6.G(1, "Weeks", new Object[0]), nd6.G(1, "Months", new Object[0]), nd6.M0(2131748781, null));
                            xl4Var = upaVar;
                            break;
                        case 5:
                            xl4Var = new y71(z71Var.getParentActivity(), z71Var.getResourceProvider());
                            break;
                        case 6:
                            xl4 xl4Var2 = new xl4(z71Var.getParentActivity(), null);
                            xl4Var2.setIsSingleCell(true);
                            xl4Var2.setItemsCount(3);
                            xl4Var2.setIgnoreHeightCheck(true);
                            xl4Var2.setViewType(25);
                            xl4Var = xl4Var2;
                            break;
                        case 7:
                            xl4Var = new tnb(context);
                            break;
                        case 8:
                            rna rnaVar = z71Var.c0;
                            rnaVar.getClass();
                            View fi9Var2 = new fi9((byte) 7, context, rnaVar);
                            fi9Var2.setTag(-33024);
                            fi9Var2.setLayoutParams(new ja9(-1, -1));
                            w71Var = fi9Var2;
                            xl4Var = w71Var;
                            break;
                        case 9:
                            w71 w71Var2 = new w71(this, context);
                            z71Var.X = w71Var2;
                            w71Var2.setTag(-33024);
                            w71Var = w71Var2;
                            xl4Var = w71Var;
                            break;
                        case 10:
                            n71 n71Var = new n71(z71Var, context);
                            z71Var.Y = n71Var;
                            n71Var.setTag(-33024);
                            xl4Var = n71Var;
                            break;
                        case 11:
                            w71Var = new ai2(this.e, 4, 21, false, z71Var.getResourceProvider());
                            xl4Var = w71Var;
                            break;
                        case 12:
                            xl4 xl4Var3 = new xl4(z71Var.getParentActivity(), null);
                            xl4Var3.setIsSingleCell(true);
                            xl4Var3.setItemsCount(1);
                            xl4Var3.setIgnoreHeightCheck(true);
                            xl4Var3.setViewType(26);
                            xl4Var = xl4Var3;
                            break;
                        case 13:
                            r71 r71Var = new r71(z71Var, context);
                            z71Var.Z = r71Var;
                            xl4Var = r71Var;
                            break;
                        case 14:
                            upa upaVar2 = new upa(context, null);
                            float f = ((int) ((z71Var.I / 1024) / 1024)) / 1000.0f;
                            ArrayList arrayList = new ArrayList();
                            if (f <= 17.0f) {
                                arrayList.add(2);
                            }
                            if (f > 5.0f) {
                                arrayList.add(5);
                            }
                            if (f > 16.0f) {
                                arrayList.add(16);
                            }
                            if (f > 32.0f) {
                                arrayList.add(32);
                            }
                            arrayList.add(Integer.MAX_VALUE);
                            String[] strArr = new String[arrayList.size()];
                            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                if (((Integer) arrayList.get(i6)).intValue() == 1) {
                                    strArr[i6] = "300 MB";
                                } else if (((Integer) arrayList.get(i6)).intValue() == Integer.MAX_VALUE) {
                                    strArr[i6] = nd6.M0(2131747901, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            upaVar2.setCallback(new zg0(arrayList, (byte) 25));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(rha.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            upaVar2.b(indexOf2, null, strArr);
                            xl4Var = upaVar2;
                            break;
                        default:
                            xl4Var = new job(context);
                            break;
                    }
                } else {
                    xl4Var = new rpb(context);
                }
                return new xa9(xl4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        zq7Var = new fh5(context);
                        break;
                    case 1:
                        zq7Var = new xnb(context);
                        break;
                    case 2:
                        zq7Var = new xdc(context, 6, 0, false);
                        break;
                    case 3:
                        zq7Var = new znb(context, null);
                        break;
                    case 4:
                        zq7Var = new job(context);
                        break;
                    case 5:
                        zq7Var = new rpb(context);
                        break;
                    case 6:
                        wqbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        zq7Var = new zq7(this.e, 21, 64, true, wqbVar);
                        break;
                    case 7:
                    default:
                        zq7Var = new tnb(context);
                        break;
                    case 8:
                        ?? tnbVar = new tnb(context);
                        ImageView imageView = new ImageView(context);
                        tnbVar.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        asb.s(imageView, brb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232136);
                        if (nd6.a0) {
                            i3 = 3;
                        }
                        tnbVar.addView(imageView, dve.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        zq7Var = tnbVar;
                        break;
                }
                return new xa9(zq7Var);
        }
    }

    @Override
    public final void y(xa9 xa9Var) {
        boolean v;
        wr7 wr7Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.d) {
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.f;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                int i = notificationsCustomSettingsActivity.s;
                if (i == 3 || ((arrayList2 = notificationsCustomSettingsActivity.x) != null && arrayList2.isEmpty())) {
                    if (i == 3) {
                        Boolean bool = notificationsCustomSettingsActivity.n;
                        if (bool != null && !bool.booleanValue() && ((arrayList = notificationsCustomSettingsActivity.x) == null || arrayList.isEmpty())) {
                            v = false;
                        } else {
                            v = true;
                        }
                    } else {
                        v = notificationsCustomSettingsActivity.getNotificationsController().v(i);
                    }
                    int b = xa9Var.b();
                    View view = xa9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        wr7Var = (wr7) arrayList3.get(b);
                    } else {
                        wr7Var = null;
                    }
                    if (wr7Var == null || wr7Var.c != 102) {
                        int i2 = xa9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((rpb) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((znb) view).a(null, v);
                                return;
                            }
                            ((xnb) view).e(null, v);
                            return;
                        }
                        ((fh5) view).a(null, v);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }
}
