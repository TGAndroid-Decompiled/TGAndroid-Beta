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
public final class y61 extends la {
    public final byte d;
    public final Context e;
    public final e f;

    public y61(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i;
        switch (this.d) {
            case 0:
                a71 a71Var = (a71) this.f;
                if (ub9Var.b() != a71Var.K && (((i = ub9Var.f) != 2 || a71Var.H <= 0 || a71Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = ub9Var.f;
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
                return ((a71) eVar).g0.size();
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
                return ((w61) ((a71) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList.size()) {
                    return ((ts7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2;
        String str;
        pob pobVar;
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
                a71 a71Var = (a71) eVar;
                ArrayList arrayList = a71Var.g0;
                w61 w61Var = (w61) arrayList.get(i);
                int i3 = ub9Var.f;
                View view = ub9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            a71Var.x0();
                                            return;
                                        case 10:
                                            o61 o61Var = a71Var.Y;
                                            if (o61Var != null && !a71Var.L) {
                                                long j = a71Var.H;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = a71Var.I;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = a71Var.J;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                o61Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            ch2 ch2Var = (ch2) view;
                                            int i5 = w61Var.f;
                                            if (i5 < 0) {
                                                z = a71Var.n0();
                                            } else {
                                                z = a71Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = w61Var.d;
                                            int[] iArr = a71Var.V;
                                            int i6 = w61Var.f;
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
                                            spannableString.setSpan(new xbc(hl.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = hl.j0(w61Var.g, false, false);
                                            if (w61Var.f >= 0 ? !w61Var.j : !a71Var.M) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            ch2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = w61Var.h;
                                            int i9 = xrb.k7;
                                            yg2 yg2Var = ch2Var.r;
                                            if (yg2Var != null) {
                                                yg2Var.b(i8, i8, i9);
                                            }
                                            if (w61Var.f < 0) {
                                                bool = Boolean.valueOf(a71Var.M);
                                            } else {
                                                bool = null;
                                            }
                                            ch2Var.setCollapsed(bool);
                                            if (w61Var.f == -1) {
                                                ch2Var.d(new k1(this, (byte) 28), new t(this, ch2Var, (byte) 27));
                                            } else {
                                                ch2Var.d(null, null);
                                            }
                                            ch2Var.setPad(w61Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                pob pobVar2 = (pob) view;
                                x51 x51Var = a71Var.getMessagesController().i4;
                                int i10 = w61Var.c;
                                int size = x51Var.d(((w61) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = xd6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = x51.f(x51Var.c(i10));
                                if (((w61) arrayList.get(i)).c == 0) {
                                    pobVar = pobVar2;
                                    pobVar.r(xd6.M0(2131746474, null), f4, true, 2131232157, -11565578, -13276952, true);
                                } else {
                                    pobVar = pobVar2;
                                    if (((w61) arrayList.get(i)).c == 1) {
                                        pobVar.r(xd6.M0(2131749203, null), f4, true, 2131232156, -11154873, -14175180, true);
                                    } else if (((w61) arrayList.get(i)).c == 2) {
                                        pobVar.r(xd6.M0(2131752623, null), f4, true, 2131232155, -1007845, -1996271, true);
                                    } else if (((w61) arrayList.get(i)).c == 3) {
                                        pobVar.r(xd6.M0(2131752619, null), f4, false, 2131232162, -765355, -2148011, false);
                                    }
                                }
                                pobVar.setSubtitle(str);
                                return;
                            }
                            oh5 oh5Var = (oh5) view;
                            oh5Var.setText(((w61) arrayList.get(i)).d);
                            ((w61) arrayList.get(i)).getClass();
                            oh5Var.setTopMargin(15);
                            ((w61) arrayList.get(i)).getClass();
                            oh5Var.setBottomMargin(0);
                            return;
                        }
                        final b9b b9bVar = (b9b) view;
                        boolean z6 = a71Var.L;
                        long j4 = a71Var.e;
                        long j5 = a71Var.H;
                        long j6 = a71Var.J;
                        long j7 = a71Var.I;
                        zi4 zi4Var = b9bVar.J;
                        View view2 = b9bVar.x;
                        TextView textView = b9bVar.n;
                        TextView textView2 = b9bVar.h;
                        TextView textView3 = b9bVar.w;
                        oqb oqbVar = b9bVar.E;
                        b9bVar.e = z6;
                        TextView textView4 = b9bVar.r;
                        textView4.setText(xd6.a0("TotalDeviceFreeSize", null, 2131743620, hl.j0(j6, false, false)));
                        TextView textView5 = b9bVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(xd6.a0("TotalDeviceSize", null, 2131743619, hl.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            oqbVar.setVisibility(8);
                            b9bVar.F = 0.0f;
                            b9bVar.G = 0.0f;
                            if (zi4Var != null) {
                                zi4Var.c(textView3);
                            }
                        } else {
                            if (zi4Var != null) {
                                zi4Var.F(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                oqbVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                oqbVar.c(xd6.M0(2131752004, null), hl.j0(j5, false, false), false, true);
                                textView2.setText(xd6.a0("TelegramCacheSize", null, 2131743891, hl.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(xd6.a0("LocalDatabaseSize", null, 2131748515, hl.j0(j4, false, false)));
                                view2.setVisibility(8);
                                oqbVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (b9bVar.F != f6) {
                                ValueAnimator valueAnimator = b9bVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(b9bVar.F, f6);
                                b9bVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        b9b b9bVar2 = b9bVar;
                                        b9bVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                b9bVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                b9bVar2.invalidate();
                                                return;
                                            default:
                                                b9bVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                b9bVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                b9bVar.H.start();
                            }
                            if (b9bVar.G != f7) {
                                ValueAnimator valueAnimator2 = b9bVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(b9bVar.G, f7);
                                b9bVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        b9b b9bVar2 = b9bVar;
                                        b9bVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                b9bVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                b9bVar2.invalidate();
                                                return;
                                            default:
                                                b9bVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                b9bVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                b9bVar.I.start();
                            }
                        }
                        vsb.X(oqbVar.getTextView(), xrb.G6, null);
                        b9bVar.requestLayout();
                        return;
                    }
                    ((fpb) view).setText(hl.T2(w61Var.e));
                    return;
                }
                oqb oqbVar2 = (oqb) view;
                if (i == a71Var.K) {
                    oqbVar2.c(xd6.M0(2131748180, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    ts7 ts7Var = (ts7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((ts7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = ub9Var.f;
                    View view3 = ub9Var.a;
                    switch (i12) {
                        case 0:
                            ((oh5) view3).setText(ts7Var.e);
                            return;
                        case 1:
                            ((tob) view3).f(String.valueOf(ts7Var.e), ts7Var.i, z3);
                            return;
                        case 2:
                            ((tec) view3).f(ts7Var.g, null, z3);
                            return;
                        case 3:
                            ((vob) view3).b(ts7Var.h, String.valueOf(ts7Var.e), z3);
                            return;
                        case 4:
                            fpb fpbVar = (fpb) view3;
                            if (ts7Var.e == null) {
                                fpbVar.setFixedSize(12);
                                fpbVar.setText(null);
                                return;
                            }
                            fpbVar.setFixedSize(0);
                            fpbVar.setText(ts7Var.e);
                            return;
                        case 5:
                            ((oqb) view3).c(ts7Var.e, ts7Var.f, false, z3);
                            return;
                        case 6:
                            wr7 wr7Var = (wr7) view3;
                            wr7Var.setDrawLine(true);
                            wr7Var.setChecked(ts7Var.i);
                            wr7Var.b(ts7Var.e, ts7Var.f, ts7Var.d, ts7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            pob pobVar3 = (pob) view3;
                            if (ts7Var.d == 0) {
                                pobVar3.g(-1, xrb.p7);
                                pobVar3.k(String.valueOf(ts7Var.e), z3);
                                return;
                            }
                            pobVar3.g(xrb.v6, xrb.u6);
                            pobVar3.o(ts7Var.d, String.valueOf(ts7Var.e), z3);
                            return;
                        case 8:
                            ss7 ss7Var = (ss7) view3;
                            ss7Var.g(xrb.v6, xrb.u6);
                            String str3 = ts7Var.e;
                            if (ts7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = ss7Var.a0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            tn8.t(animate.rotation(f3), v43.h, 340L);
                            ss7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ul4 ul4Var;
        int i2;
        x61 x61Var;
        trb trbVar;
        FrameLayout wr7Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                a71 a71Var = (a71) eVar;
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
                            he1 he1Var = new he1(220, 255);
                            frameLayout.M = he1Var;
                            frameLayout.setWillNotDraw(false);
                            he1Var.k = false;
                            paint.setStrokeWidth(hl.M(6.0f));
                            paint2.setStrokeWidth(hl.M(6.0f));
                            paint3.setStrokeWidth(hl.M(6.0f));
                            paint4.setStrokeWidth(hl.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            eu8 eu8Var = new eu8((byte) 12, context, frameLayout);
                            frameLayout.f = eu8Var;
                            frameLayout.addView(eu8Var, rwe.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, rwe.c(-2.0f, -1));
                            xu8 xu8Var = new xu8(context, (byte) 14);
                            linearLayout.addView(xu8Var, rwe.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = xrb.y6;
                            vsb.X(textView, i4, null);
                            String M0 = xd6.M0(2131752616, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                zi4 zi4Var = new zi4(textView);
                                frameLayout.J = zi4Var;
                                zi4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(hl.M(6.0f));
                            vsb.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(hl.M(6.0f));
                            vsb.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(hl.M(6.0f));
                            vsb.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(hl.M(6.0f));
                            vsb.X(textView5, i4, null);
                            frameLayout.y = xrb.w0(null, xrb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(xrb.K(hl.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(hl.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(xrb.K(hl.M(10.0f), fn2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(hl.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(xrb.K(hl.M(10.0f), fn2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(hl.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(xrb.K(hl.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(hl.M(6.0f));
                            xu8Var.addView(textView, rwe.c(-2.0f, -2));
                            xu8Var.addView(textView3, rwe.c(-2.0f, -2));
                            xu8Var.addView(textView2, rwe.c(-2.0f, -2));
                            xu8Var.addView(textView5, rwe.c(-2.0f, -2));
                            xu8Var.addView(textView4, rwe.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, rwe.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            vsb.h(xrb.d7, null, view);
                            oqb oqbVar = new oqb(frameLayout.getContext());
                            frameLayout.E = oqbVar;
                            linearLayout.addView(oqbVar, rwe.o(-1, -2));
                            ul4Var = frameLayout;
                            break;
                        case 3:
                            ul4Var = new oh5(context);
                            break;
                        case 4:
                            uqa uqaVar = new uqa(context, null);
                            uqaVar.setCallback(new rm0((byte) 15));
                            int i5 = qia.F;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            uqaVar.b(i2, null, xd6.G(3, "Days", new Object[0]), xd6.G(1, "Weeks", new Object[0]), xd6.G(1, "Months", new Object[0]), xd6.M0(2131748805, null));
                            ul4Var = uqaVar;
                            break;
                        case 5:
                            ul4Var = new z61(a71Var.getParentActivity(), a71Var.getResourceProvider());
                            break;
                        case 6:
                            ul4 ul4Var2 = new ul4(a71Var.getParentActivity(), null);
                            ul4Var2.setIsSingleCell(true);
                            ul4Var2.setItemsCount(3);
                            ul4Var2.setIgnoreHeightCheck(true);
                            ul4Var2.setViewType(25);
                            ul4Var = ul4Var2;
                            break;
                        case 7:
                            ul4Var = new pob(context);
                            break;
                        case 8:
                            poa poaVar = a71Var.c0;
                            poaVar.getClass();
                            View eu8Var2 = new eu8((byte) 8, context, poaVar);
                            eu8Var2.setTag(-33024);
                            eu8Var2.setLayoutParams(new gb9(-1, -1));
                            x61Var = eu8Var2;
                            ul4Var = x61Var;
                            break;
                        case 9:
                            x61 x61Var2 = new x61(this, context);
                            a71Var.X = x61Var2;
                            x61Var2.setTag(-33024);
                            x61Var = x61Var2;
                            ul4Var = x61Var;
                            break;
                        case 10:
                            o61 o61Var = new o61(a71Var, context);
                            a71Var.Y = o61Var;
                            o61Var.setTag(-33024);
                            ul4Var = o61Var;
                            break;
                        case 11:
                            x61Var = new ch2(this.e, 4, 21, false, a71Var.getResourceProvider());
                            ul4Var = x61Var;
                            break;
                        case 12:
                            ul4 ul4Var3 = new ul4(a71Var.getParentActivity(), null);
                            ul4Var3.setIsSingleCell(true);
                            ul4Var3.setItemsCount(1);
                            ul4Var3.setIgnoreHeightCheck(true);
                            ul4Var3.setViewType(26);
                            ul4Var = ul4Var3;
                            break;
                        case 13:
                            s61 s61Var = new s61(a71Var, context);
                            a71Var.Z = s61Var;
                            ul4Var = s61Var;
                            break;
                        case 14:
                            uqa uqaVar2 = new uqa(context, null);
                            float f = ((int) ((a71Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i6] = xd6.M0(2131747925, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            uqaVar2.setCallback(new tg0(arrayList, (byte) 23));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(qia.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            uqaVar2.b(indexOf2, null, strArr);
                            ul4Var = uqaVar2;
                            break;
                        default:
                            ul4Var = new fpb(context);
                            break;
                    }
                } else {
                    ul4Var = new oqb(context);
                }
                return new ub9(ul4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        wr7Var = new oh5(context);
                        break;
                    case 1:
                        wr7Var = new tob(context);
                        break;
                    case 2:
                        wr7Var = new tec(context, 6, 0, false);
                        break;
                    case 3:
                        wr7Var = new vob(context, null);
                        break;
                    case 4:
                        wr7Var = new fpb(context);
                        break;
                    case 5:
                        wr7Var = new oqb(context);
                        break;
                    case 6:
                        trbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        wr7Var = new wr7(this.e, 21, 64, true, trbVar);
                        break;
                    case 7:
                    default:
                        wr7Var = new pob(context);
                        break;
                    case 8:
                        ?? pobVar = new pob(context);
                        ImageView imageView = new ImageView(context);
                        pobVar.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        vsb.s(imageView, xrb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232138);
                        if (xd6.a0) {
                            i3 = 3;
                        }
                        pobVar.addView(imageView, rwe.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        wr7Var = pobVar;
                        break;
                }
                return new ub9(wr7Var);
        }
    }

    @Override
    public final void y(ub9 ub9Var) {
        boolean v;
        ts7 ts7Var;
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
                    int b = ub9Var.b();
                    View view = ub9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        ts7Var = (ts7) arrayList3.get(b);
                    } else {
                        ts7Var = null;
                    }
                    if (ts7Var == null || ts7Var.c != 102) {
                        int i2 = ub9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((oqb) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((vob) view).a(null, v);
                                return;
                            }
                            ((tob) view).e(null, v);
                            return;
                        }
                        ((oh5) view).a(null, v);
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
