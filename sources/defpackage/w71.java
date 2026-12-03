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
public final class w71 extends la {
    public final byte d;
    public final Context e;
    public final e f;

    public w71(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i;
        switch (this.d) {
            case 0:
                y71 y71Var = (y71) this.f;
                if (pd9Var.b() != y71Var.K && (((i = pd9Var.f) != 2 || y71Var.H <= 0 || y71Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = pd9Var.f;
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
                return ((y71) eVar).g0.size();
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
                return ((u71) ((y71) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList.size()) {
                    return ((ou7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2;
        String str;
        qqb qqbVar;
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
                y71 y71Var = (y71) eVar;
                ArrayList arrayList = y71Var.g0;
                u71 u71Var = (u71) arrayList.get(i);
                int i3 = pd9Var.f;
                View view = pd9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            y71Var.y0();
                                            return;
                                        case 10:
                                            m71 m71Var = y71Var.Y;
                                            if (m71Var != null && !y71Var.L) {
                                                long j = y71Var.H;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = y71Var.I;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = y71Var.J;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                m71Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            ji2 ji2Var = (ji2) view;
                                            int i5 = u71Var.f;
                                            if (i5 < 0) {
                                                z = y71Var.o0();
                                            } else {
                                                z = y71Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = u71Var.d;
                                            int[] iArr = y71Var.V;
                                            int i6 = u71Var.f;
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
                                            spannableString.setSpan(new zdc(pl.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = pl.j0(u71Var.g, false, false);
                                            if (u71Var.f >= 0 ? !u71Var.j : !y71Var.M) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            ji2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = u71Var.h;
                                            int i9 = wtb.k7;
                                            ei2 ei2Var = ji2Var.r;
                                            if (ei2Var != null) {
                                                ei2Var.b(i8, i8, i9);
                                            }
                                            if (u71Var.f < 0) {
                                                bool = Boolean.valueOf(y71Var.M);
                                            } else {
                                                bool = null;
                                            }
                                            ji2Var.setCollapsed(bool);
                                            if (u71Var.f == -1) {
                                                ji2Var.d(new k1(this, (byte) 28), new t(this, ji2Var, (byte) 27));
                                            } else {
                                                ji2Var.d(null, null);
                                            }
                                            ji2Var.setPad(u71Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                qqb qqbVar2 = (qqb) view;
                                v61 v61Var = y71Var.getMessagesController().k4;
                                int i10 = u71Var.c;
                                int size = v61Var.d(((u71) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = qf6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = v61.f(v61Var.c(i10));
                                if (((u71) arrayList.get(i)).c == 0) {
                                    qqbVar = qqbVar2;
                                    qqbVar.r(qf6.M0(2131746469, null), f4, true, 2131232157, -11565578, -13276952, true);
                                } else {
                                    qqbVar = qqbVar2;
                                    if (((u71) arrayList.get(i)).c == 1) {
                                        qqbVar.r(qf6.M0(2131749203, null), f4, true, 2131232156, -11154873, -14175180, true);
                                    } else if (((u71) arrayList.get(i)).c == 2) {
                                        qqbVar.r(qf6.M0(2131752623, null), f4, true, 2131232155, -1007845, -1996271, true);
                                    } else if (((u71) arrayList.get(i)).c == 3) {
                                        qqbVar.r(qf6.M0(2131752619, null), f4, false, 2131232162, -765355, -2148011, false);
                                    }
                                }
                                qqbVar.setSubtitle(str);
                                return;
                            }
                            hj5 hj5Var = (hj5) view;
                            hj5Var.setText(((u71) arrayList.get(i)).d);
                            ((u71) arrayList.get(i)).getClass();
                            hj5Var.setTopMargin(15);
                            ((u71) arrayList.get(i)).getClass();
                            hj5Var.setBottomMargin(0);
                            return;
                        }
                        final zab zabVar = (zab) view;
                        boolean z6 = y71Var.L;
                        long j4 = y71Var.e;
                        long j5 = y71Var.H;
                        long j6 = y71Var.J;
                        long j7 = y71Var.I;
                        qk4 qk4Var = zabVar.J;
                        View view2 = zabVar.x;
                        TextView textView = zabVar.n;
                        TextView textView2 = zabVar.h;
                        TextView textView3 = zabVar.w;
                        osb osbVar = zabVar.E;
                        zabVar.e = z6;
                        TextView textView4 = zabVar.r;
                        textView4.setText(qf6.a0("TotalDeviceFreeSize", null, 2131743612, pl.j0(j6, false, false)));
                        TextView textView5 = zabVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(qf6.a0("TotalDeviceSize", null, 2131743611, pl.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            osbVar.setVisibility(8);
                            zabVar.F = 0.0f;
                            zabVar.G = 0.0f;
                            if (qk4Var != null) {
                                qk4Var.e(textView3);
                            }
                        } else {
                            if (qk4Var != null) {
                                qk4Var.F(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                osbVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                osbVar.c(qf6.M0(2131752004, null), pl.j0(j5, false, false), false, true);
                                textView2.setText(qf6.a0("TelegramCacheSize", null, 2131743883, pl.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(qf6.a0("LocalDatabaseSize", null, 2131748512, pl.j0(j4, false, false)));
                                view2.setVisibility(8);
                                osbVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (zabVar.F != f6) {
                                ValueAnimator valueAnimator = zabVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(zabVar.F, f6);
                                zabVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        zab zabVar2 = zabVar;
                                        zabVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                zabVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                zabVar2.invalidate();
                                                return;
                                            default:
                                                zabVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                zabVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                zabVar.H.start();
                            }
                            if (zabVar.G != f7) {
                                ValueAnimator valueAnimator2 = zabVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(zabVar.G, f7);
                                zabVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        zab zabVar2 = zabVar;
                                        zabVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                zabVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                zabVar2.invalidate();
                                                return;
                                            default:
                                                zabVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                zabVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                zabVar.I.start();
                            }
                        }
                        uub.X(osbVar.getTextView(), wtb.G6, null);
                        zabVar.requestLayout();
                        return;
                    }
                    ((grb) view).setText(pl.U2(u71Var.e));
                    return;
                }
                osb osbVar2 = (osb) view;
                if (i == y71Var.K) {
                    osbVar2.c(qf6.M0(2131748177, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    ou7 ou7Var = (ou7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((ou7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = pd9Var.f;
                    View view3 = pd9Var.a;
                    switch (i12) {
                        case 0:
                            ((hj5) view3).setText(ou7Var.e);
                            return;
                        case 1:
                            ((uqb) view3).f(String.valueOf(ou7Var.e), ou7Var.i, z3);
                            return;
                        case 2:
                            ((vgc) view3).f(ou7Var.g, null, z3);
                            return;
                        case 3:
                            ((wqb) view3).b(ou7Var.h, String.valueOf(ou7Var.e), z3);
                            return;
                        case 4:
                            grb grbVar = (grb) view3;
                            if (ou7Var.e == null) {
                                grbVar.setFixedSize(12);
                                grbVar.setText(null);
                                return;
                            }
                            grbVar.setFixedSize(0);
                            grbVar.setText(ou7Var.e);
                            return;
                        case 5:
                            ((osb) view3).c(ou7Var.e, ou7Var.f, false, z3);
                            return;
                        case 6:
                            qt7 qt7Var = (qt7) view3;
                            qt7Var.setDrawLine(true);
                            qt7Var.setChecked(ou7Var.i);
                            qt7Var.b(ou7Var.e, ou7Var.f, ou7Var.d, ou7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            qqb qqbVar3 = (qqb) view3;
                            if (ou7Var.d == 0) {
                                qqbVar3.g(-1, wtb.p7);
                                qqbVar3.k(String.valueOf(ou7Var.e), z3);
                                return;
                            }
                            qqbVar3.g(wtb.v6, wtb.u6);
                            qqbVar3.o(ou7Var.d, String.valueOf(ou7Var.e), z3);
                            return;
                        case 8:
                            nu7 nu7Var = (nu7) view3;
                            nu7Var.g(wtb.v6, wtb.u6);
                            String str3 = ou7Var.e;
                            if (ou7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = nu7Var.a0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            op8.t(animate.rotation(f3), k63.h, 340L);
                            nu7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        mn4 mn4Var;
        int i2;
        v71 v71Var;
        stb stbVar;
        FrameLayout qt7Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                y71 y71Var = (y71) eVar;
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
                            hf1 hf1Var = new hf1(220, 255);
                            frameLayout.M = hf1Var;
                            frameLayout.setWillNotDraw(false);
                            hf1Var.k = false;
                            paint.setStrokeWidth(pl.M(6.0f));
                            paint2.setStrokeWidth(pl.M(6.0f));
                            paint3.setStrokeWidth(pl.M(6.0f));
                            paint4.setStrokeWidth(pl.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            yv8 yv8Var = new yv8((byte) 11, context, frameLayout);
                            frameLayout.f = yv8Var;
                            frameLayout.addView(yv8Var, sye.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, sye.c(-2.0f, -1));
                            sw8 sw8Var = new sw8(context, (byte) 14);
                            linearLayout.addView(sw8Var, sye.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = wtb.y6;
                            uub.X(textView, i4, null);
                            String M0 = qf6.M0(2131752616, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                qk4 qk4Var = new qk4(textView);
                                frameLayout.J = qk4Var;
                                qk4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(pl.M(6.0f));
                            uub.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(pl.M(6.0f));
                            uub.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(pl.M(6.0f));
                            uub.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(pl.M(6.0f));
                            uub.X(textView5, i4, null);
                            frameLayout.y = wtb.w0(null, wtb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(pl.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), mo2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(pl.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), mo2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(pl.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(pl.M(6.0f));
                            sw8Var.addView(textView, sye.c(-2.0f, -2));
                            sw8Var.addView(textView3, sye.c(-2.0f, -2));
                            sw8Var.addView(textView2, sye.c(-2.0f, -2));
                            sw8Var.addView(textView5, sye.c(-2.0f, -2));
                            sw8Var.addView(textView4, sye.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, sye.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            uub.h(wtb.d7, null, view);
                            osb osbVar = new osb(frameLayout.getContext());
                            frameLayout.E = osbVar;
                            linearLayout.addView(osbVar, sye.o(-1, -2));
                            mn4Var = frameLayout;
                            break;
                        case 3:
                            mn4Var = new hj5(context);
                            break;
                        case 4:
                            ssa ssaVar = new ssa(context, null);
                            ssaVar.setCallback(new pn0((byte) 15));
                            int i5 = mka.E;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            ssaVar.b(i2, null, qf6.G(3, "Days", new Object[0]), qf6.G(1, "Weeks", new Object[0]), qf6.G(1, "Months", new Object[0]), qf6.M0(2131748805, null));
                            mn4Var = ssaVar;
                            break;
                        case 5:
                            mn4Var = new x71(y71Var.getParentActivity(), y71Var.getResourceProvider());
                            break;
                        case 6:
                            mn4 mn4Var2 = new mn4(y71Var.getParentActivity(), null);
                            mn4Var2.setIsSingleCell(true);
                            mn4Var2.setItemsCount(3);
                            mn4Var2.setIgnoreHeightCheck(true);
                            mn4Var2.setViewType(25);
                            mn4Var = mn4Var2;
                            break;
                        case 7:
                            mn4Var = new qqb(context);
                            break;
                        case 8:
                            nqa nqaVar = y71Var.c0;
                            nqaVar.getClass();
                            View yv8Var2 = new yv8((byte) 8, context, nqaVar);
                            yv8Var2.setTag(-33024);
                            yv8Var2.setLayoutParams(new bd9(-1, -1));
                            v71Var = yv8Var2;
                            mn4Var = v71Var;
                            break;
                        case 9:
                            v71 v71Var2 = new v71(this, context);
                            y71Var.X = v71Var2;
                            v71Var2.setTag(-33024);
                            v71Var = v71Var2;
                            mn4Var = v71Var;
                            break;
                        case 10:
                            m71 m71Var = new m71(y71Var, context);
                            y71Var.Y = m71Var;
                            m71Var.setTag(-33024);
                            mn4Var = m71Var;
                            break;
                        case 11:
                            v71Var = new ji2(this.e, 4, 21, false, y71Var.getResourceProvider());
                            mn4Var = v71Var;
                            break;
                        case 12:
                            mn4 mn4Var3 = new mn4(y71Var.getParentActivity(), null);
                            mn4Var3.setIsSingleCell(true);
                            mn4Var3.setItemsCount(1);
                            mn4Var3.setIgnoreHeightCheck(true);
                            mn4Var3.setViewType(26);
                            mn4Var = mn4Var3;
                            break;
                        case 13:
                            q71 q71Var = new q71(y71Var, context);
                            y71Var.Z = q71Var;
                            mn4Var = q71Var;
                            break;
                        case 14:
                            ssa ssaVar2 = new ssa(context, null);
                            float f = ((int) ((y71Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i6] = qf6.M0(2131747920, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            ssaVar2.setCallback(new bh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(mka.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            ssaVar2.b(indexOf2, null, strArr);
                            mn4Var = ssaVar2;
                            break;
                        default:
                            mn4Var = new grb(context);
                            break;
                    }
                } else {
                    mn4Var = new osb(context);
                }
                return new pd9(mn4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        qt7Var = new hj5(context);
                        break;
                    case 1:
                        qt7Var = new uqb(context);
                        break;
                    case 2:
                        qt7Var = new vgc(context, 6, 0, false);
                        break;
                    case 3:
                        qt7Var = new wqb(context, null);
                        break;
                    case 4:
                        qt7Var = new grb(context);
                        break;
                    case 5:
                        qt7Var = new osb(context);
                        break;
                    case 6:
                        stbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        qt7Var = new qt7(this.e, 21, 64, true, stbVar);
                        break;
                    case 7:
                    default:
                        qt7Var = new qqb(context);
                        break;
                    case 8:
                        ?? qqbVar = new qqb(context);
                        ImageView imageView = new ImageView(context);
                        qqbVar.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        uub.s(imageView, wtb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232138);
                        if (qf6.a0) {
                            i3 = 3;
                        }
                        qqbVar.addView(imageView, sye.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        qt7Var = qqbVar;
                        break;
                }
                return new pd9(qt7Var);
        }
    }

    @Override
    public final void y(pd9 pd9Var) {
        boolean v;
        ou7 ou7Var;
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
                    int b = pd9Var.b();
                    View view = pd9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        ou7Var = (ou7) arrayList3.get(b);
                    } else {
                        ou7Var = null;
                    }
                    if (ou7Var == null || ou7Var.c != 102) {
                        int i2 = pd9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((osb) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((wqb) view).a(null, v);
                                return;
                            }
                            ((uqb) view).e(null, v);
                            return;
                        }
                        ((hj5) view).a(null, v);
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
