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
public final class z91 extends oa {
    public final byte d;
    public final Context e;
    public final e f;

    public z91(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i;
        switch (this.d) {
            case 0:
                ba1 ba1Var = (ba1) this.f;
                if (vo9Var.b() != ba1Var.N && (((i = vo9Var.f) != 2 || ba1Var.K <= 0 || ba1Var.O) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = vo9Var.f;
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
                return ((ba1) eVar).j0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).M.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((w91) ((ba1) eVar).j0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList.size()) {
                    return ((c58) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        int i2;
        String str;
        w3c w3cVar;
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
                ba1 ba1Var = (ba1) eVar;
                ArrayList arrayList = ba1Var.j0;
                w91 w91Var = (w91) arrayList.get(i);
                int i3 = vo9Var.f;
                View view = vo9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            ba1Var.G0();
                                            return;
                                        case 10:
                                            o91 o91Var = ba1Var.b0;
                                            if (o91Var != null && !ba1Var.O) {
                                                long j = ba1Var.K;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = ba1Var.L;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = ba1Var.M;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                o91Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            hl2 hl2Var = (hl2) view;
                                            int i5 = w91Var.f;
                                            if (i5 < 0) {
                                                z = ba1Var.w0();
                                            } else {
                                                z = ba1Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = w91Var.d;
                                            int[] iArr = ba1Var.Y;
                                            int i6 = w91Var.f;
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
                                            spannableString.setSpan(new vrc(cn.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = cn.j0(w91Var.g, false, false);
                                            if (w91Var.f >= 0 ? !w91Var.j : !ba1Var.P) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            hl2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = w91Var.h;
                                            int i9 = d7c.e7;
                                            dl2 dl2Var = hl2Var.r;
                                            if (dl2Var != null) {
                                                dl2Var.b(i8, i8, i9);
                                            }
                                            if (w91Var.f < 0) {
                                                bool = Boolean.valueOf(ba1Var.P);
                                            } else {
                                                bool = null;
                                            }
                                            hl2Var.setCollapsed(bool);
                                            if (w91Var.f == -1) {
                                                hl2Var.d(new x91(this, (byte) 0), new s(this, hl2Var, (byte) 27));
                                            } else {
                                                hl2Var.d(null, null);
                                            }
                                            hl2Var.setPad(w91Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                w3c w3cVar2 = (w3c) view;
                                x81 x81Var = ba1Var.getMessagesController().n4;
                                int i10 = w91Var.c;
                                int size = x81Var.d(((w91) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = uo6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = x81.f(x81Var.c(i10));
                                if (((w91) arrayList.get(i)).c == 0) {
                                    w3cVar = w3cVar2;
                                    w3cVar.r(uo6.M0(2131746319, null), f4, true, 2131232164, -11565578, -13276952, true);
                                } else {
                                    w3cVar = w3cVar2;
                                    if (((w91) arrayList.get(i)).c == 1) {
                                        w3cVar.r(uo6.M0(2131749099, null), f4, true, 2131232163, -11154873, -14175180, true);
                                    } else if (((w91) arrayList.get(i)).c == 2) {
                                        w3cVar.r(uo6.M0(2131752593, null), f4, true, 2131232162, -1007845, -1996271, true);
                                    } else if (((w91) arrayList.get(i)).c == 3) {
                                        w3cVar.r(uo6.M0(2131752589, null), f4, false, 2131232169, -765355, -2148011, false);
                                    }
                                }
                                w3cVar.setSubtitle(str);
                                return;
                            }
                            tr5 tr5Var = (tr5) view;
                            tr5Var.setText(((w91) arrayList.get(i)).d);
                            ((w91) arrayList.get(i)).getClass();
                            tr5Var.setTopMargin(15);
                            ((w91) arrayList.get(i)).getClass();
                            tr5Var.setBottomMargin(0);
                            return;
                        }
                        final wnb wnbVar = (wnb) view;
                        boolean z6 = ba1Var.O;
                        long j4 = ba1Var.e;
                        long j5 = ba1Var.K;
                        long j6 = ba1Var.M;
                        long j7 = ba1Var.L;
                        tq4 tq4Var = wnbVar.M;
                        View view2 = wnbVar.x;
                        TextView textView = wnbVar.n;
                        TextView textView2 = wnbVar.h;
                        TextView textView3 = wnbVar.w;
                        u5c u5cVar = wnbVar.H;
                        wnbVar.e = z6;
                        TextView textView4 = wnbVar.r;
                        textView4.setText(uo6.a0("TotalDeviceFreeSize", null, 2131743422, cn.j0(j6, false, false)));
                        TextView textView5 = wnbVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(uo6.a0("TotalDeviceSize", null, 2131743421, cn.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            u5cVar.setVisibility(8);
                            wnbVar.I = 0.0f;
                            wnbVar.J = 0.0f;
                            if (tq4Var != null) {
                                tq4Var.c(textView3);
                            }
                        } else {
                            if (tq4Var != null) {
                                tq4Var.C(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                u5cVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                u5cVar.c(uo6.M0(2131751970, null), cn.j0(j5, false, false), false, true);
                                textView2.setText(uo6.a0("TelegramCacheSize", null, 2131743695, cn.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(uo6.a0("LocalDatabaseSize", null, 2131748408, cn.j0(j4, false, false)));
                                view2.setVisibility(8);
                                u5cVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (wnbVar.I != f6) {
                                ValueAnimator valueAnimator = wnbVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(wnbVar.I, f6);
                                wnbVar.K = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        wnb wnbVar2 = wnbVar;
                                        wnbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                wnbVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                wnbVar2.invalidate();
                                                return;
                                            default:
                                                wnbVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                wnbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                wnbVar.K.start();
                            }
                            if (wnbVar.J != f7) {
                                ValueAnimator valueAnimator2 = wnbVar.L;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(wnbVar.J, f7);
                                wnbVar.L = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        wnb wnbVar2 = wnbVar;
                                        wnbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                wnbVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                wnbVar2.invalidate();
                                                return;
                                            default:
                                                wnbVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                wnbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                wnbVar.L.start();
                            }
                        }
                        f8c.X(u5cVar.getTextView(), d7c.A6, null);
                        wnbVar.requestLayout();
                        return;
                    }
                    ((m4c) view).setText(cn.W2(w91Var.e));
                    return;
                }
                u5c u5cVar2 = (u5c) view;
                if (i == ba1Var.N) {
                    u5cVar2.c(uo6.M0(2131748068, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList2.size()) {
                    c58 c58Var = (c58) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((c58) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = vo9Var.f;
                    View view3 = vo9Var.a;
                    switch (i12) {
                        case 0:
                            ((tr5) view3).setText(c58Var.e);
                            return;
                        case 1:
                            ((a4c) view3).f(String.valueOf(c58Var.e), c58Var.i, z3);
                            return;
                        case 2:
                            ((vuc) view3).f(c58Var.g, null, z3);
                            return;
                        case 3:
                            ((c4c) view3).b(c58Var.h, String.valueOf(c58Var.e), z3);
                            return;
                        case 4:
                            m4c m4cVar = (m4c) view3;
                            if (c58Var.e == null) {
                                m4cVar.setFixedSize(12);
                                m4cVar.setText(null);
                                return;
                            }
                            m4cVar.setFixedSize(0);
                            m4cVar.setText(c58Var.e);
                            return;
                        case 5:
                            ((u5c) view3).c(c58Var.e, c58Var.f, false, z3);
                            return;
                        case 6:
                            g48 g48Var = (g48) view3;
                            g48Var.setDrawLine(true);
                            g48Var.setChecked(c58Var.i);
                            g48Var.b(c58Var.e, c58Var.f, c58Var.d, c58Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            w3c w3cVar3 = (w3c) view3;
                            if (c58Var.d == 0) {
                                w3cVar3.g(-1, d7c.j7);
                                w3cVar3.k(String.valueOf(c58Var.e), z3);
                                return;
                            }
                            w3cVar3.g(d7c.p6, d7c.o6);
                            w3cVar3.o(c58Var.d, String.valueOf(c58Var.e), z3);
                            return;
                        case 8:
                            b58 b58Var = (b58) view3;
                            b58Var.g(d7c.p6, d7c.o6);
                            String str3 = c58Var.e;
                            if (c58Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = b58Var.e0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            k09.u(animate.rotation(f3), k93.h, 340L);
                            b58Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        nt4 nt4Var;
        int i2;
        y91 y91Var;
        z6c z6cVar;
        FrameLayout g48Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                ba1 ba1Var = (ba1) eVar;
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
                            hh1 hh1Var = new hh1(220, 255);
                            frameLayout.P = hh1Var;
                            frameLayout.setWillNotDraw(false);
                            hh1Var.k = false;
                            paint.setStrokeWidth(cn.M(6.0f));
                            paint2.setStrokeWidth(cn.M(6.0f));
                            paint3.setStrokeWidth(cn.M(6.0f));
                            paint4.setStrokeWidth(cn.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            a79 a79Var = new a79((byte) 12, context, frameLayout);
                            frameLayout.f = a79Var;
                            frameLayout.addView(a79Var, eff.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, eff.c(-2.0f, -1));
                            s79 s79Var = new s79(context, (byte) 13);
                            linearLayout.addView(s79Var, eff.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = d7c.s6;
                            f8c.X(textView, i4, null);
                            String M0 = uo6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                tq4 tq4Var = new tq4(textView);
                                frameLayout.M = tq4Var;
                                tq4Var.K(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(cn.M(6.0f));
                            f8c.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(cn.M(6.0f));
                            f8c.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(cn.M(6.0f));
                            f8c.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(cn.M(6.0f));
                            f8c.X(textView5, i4, null);
                            frameLayout.y = d7c.v0(null, d7c.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(d7c.I(cn.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(cn.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(d7c.I(cn.M(10.0f), mr2.p(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(cn.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(d7c.I(cn.M(10.0f), mr2.p(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(cn.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(d7c.I(cn.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(cn.M(6.0f));
                            s79Var.addView(textView, eff.c(-2.0f, -2));
                            s79Var.addView(textView3, eff.c(-2.0f, -2));
                            s79Var.addView(textView2, eff.c(-2.0f, -2));
                            s79Var.addView(textView5, eff.c(-2.0f, -2));
                            s79Var.addView(textView4, eff.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, eff.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            f8c.h(d7c.X6, null, view);
                            u5c u5cVar = new u5c(frameLayout.getContext());
                            frameLayout.H = u5cVar;
                            linearLayout.addView(u5cVar, eff.o(-1, -2));
                            nt4Var = frameLayout;
                            break;
                        case 3:
                            nt4Var = new tr5(context);
                            break;
                        case 4:
                            m5b m5bVar = new m5b(context, null);
                            m5bVar.setCallback(new oo0((byte) 17));
                            int i5 = xwa.E;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            m5bVar.b(i2, null, uo6.G(3, "Days", new Object[0]), uo6.G(1, "Weeks", new Object[0]), uo6.G(1, "Months", new Object[0]), uo6.M0(2131748701, null));
                            nt4Var = m5bVar;
                            break;
                        case 5:
                            nt4Var = new aa1(ba1Var.getParentActivity(), ba1Var.getResourceProvider());
                            break;
                        case 6:
                            nt4 nt4Var2 = new nt4(ba1Var.getParentActivity(), null);
                            nt4Var2.setIsSingleCell(true);
                            nt4Var2.setItemsCount(3);
                            nt4Var2.setIgnoreHeightCheck(true);
                            nt4Var2.setViewType(25);
                            nt4Var = nt4Var2;
                            break;
                        case 7:
                            nt4Var = new w3c(context);
                            break;
                        case 8:
                            s2b s2bVar = ba1Var.f0;
                            s2bVar.getClass();
                            View a79Var2 = new a79((byte) 9, context, s2bVar);
                            a79Var2.setTag(-33024);
                            a79Var2.setLayoutParams(new ho9(-1, -1));
                            y91Var = a79Var2;
                            nt4Var = y91Var;
                            break;
                        case 9:
                            y91 y91Var2 = new y91(this, context);
                            ba1Var.a0 = y91Var2;
                            y91Var2.setTag(-33024);
                            y91Var = y91Var2;
                            nt4Var = y91Var;
                            break;
                        case 10:
                            o91 o91Var = new o91(ba1Var, context);
                            ba1Var.b0 = o91Var;
                            o91Var.setTag(-33024);
                            nt4Var = o91Var;
                            break;
                        case 11:
                            nt4Var = new hl2(4, 21, ba1Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            nt4 nt4Var3 = new nt4(ba1Var.getParentActivity(), null);
                            nt4Var3.setIsSingleCell(true);
                            nt4Var3.setItemsCount(1);
                            nt4Var3.setIgnoreHeightCheck(true);
                            nt4Var3.setViewType(26);
                            nt4Var = nt4Var3;
                            break;
                        case 13:
                            s91 s91Var = new s91(ba1Var, context);
                            ba1Var.c0 = s91Var;
                            nt4Var = s91Var;
                            break;
                        case 14:
                            m5b m5bVar2 = new m5b(context, null);
                            float f = ((int) ((ba1Var.L / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i6] = uo6.M0(2131747771, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            m5bVar2.setCallback(new wg0(arrayList, (byte) 26));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(xwa.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            m5bVar2.b(indexOf2, null, strArr);
                            nt4Var = m5bVar2;
                            break;
                        default:
                            nt4Var = new m4c(context);
                            break;
                    }
                } else {
                    nt4Var = new u5c(context);
                }
                return new vo9(nt4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        g48Var = new tr5(context);
                        break;
                    case 1:
                        g48Var = new a4c(context);
                        break;
                    case 2:
                        g48Var = new vuc(context, 6, 0, false);
                        break;
                    case 3:
                        g48Var = new c4c(context, null);
                        break;
                    case 4:
                        g48Var = new m4c(context);
                        break;
                    case 5:
                        g48Var = new u5c(context);
                        break;
                    case 6:
                        z6cVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        g48Var = new g48(21, 64, z6cVar, this.e, true);
                        break;
                    case 7:
                    default:
                        g48Var = new w3c(context);
                        break;
                    case 8:
                        ?? w3cVar = new w3c(context);
                        ImageView imageView = new ImageView(context);
                        w3cVar.e0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        f8c.s(imageView, d7c.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232145);
                        if (uo6.a0) {
                            i3 = 3;
                        }
                        w3cVar.addView(imageView, eff.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        g48Var = w3cVar;
                        break;
                }
                return new vo9(g48Var);
        }
    }

    @Override
    public final void y(vo9 vo9Var) {
        boolean v;
        c58 c58Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.d) {
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.f;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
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
                    int b = vo9Var.b();
                    View view = vo9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        c58Var = (c58) arrayList3.get(b);
                    } else {
                        c58Var = null;
                    }
                    if (c58Var == null || c58Var.c != 102) {
                        int i2 = vo9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((u5c) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((c4c) view).a(null, v);
                                return;
                            }
                            ((a4c) view).e(null, v);
                            return;
                        }
                        ((tr5) view).a(null, v);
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
