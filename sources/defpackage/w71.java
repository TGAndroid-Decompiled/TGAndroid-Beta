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
    public final boolean D(ue9 ue9Var) {
        int i;
        switch (this.d) {
            case 0:
                y71 y71Var = (y71) this.f;
                if (ue9Var.b() != y71Var.K && (((i = ue9Var.f) != 2 || y71Var.H <= 0 || y71Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = ue9Var.f;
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
                    return ((yv7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        int i2;
        String str;
        dsb dsbVar;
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
                int i3 = ue9Var.f;
                View view = ue9Var.a;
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
                                            ii2 ii2Var = (ii2) view;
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
                                            spannableString.setSpan(new ofc(pl.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = pl.j0(u71Var.g, false, false);
                                            if (u71Var.f >= 0 ? !u71Var.j : !y71Var.M) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            ii2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = u71Var.h;
                                            int i9 = lvb.k7;
                                            di2 di2Var = ii2Var.r;
                                            if (di2Var != null) {
                                                di2Var.b(i8, i8, i9);
                                            }
                                            if (u71Var.f < 0) {
                                                bool = Boolean.valueOf(y71Var.M);
                                            } else {
                                                bool = null;
                                            }
                                            ii2Var.setCollapsed(bool);
                                            if (u71Var.f == -1) {
                                                ii2Var.d(new k1(this, (byte) 28), new t(this, ii2Var, (byte) 27));
                                            } else {
                                                ii2Var.d(null, null);
                                            }
                                            ii2Var.setPad(u71Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                dsb dsbVar2 = (dsb) view;
                                v61 v61Var = y71Var.getMessagesController().k4;
                                int i10 = u71Var.c;
                                int size = v61Var.d(((u71) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = ag6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = v61.f(v61Var.c(i10));
                                if (((u71) arrayList.get(i)).c == 0) {
                                    dsbVar = dsbVar2;
                                    dsbVar.r(ag6.M0(2131746429, null), f4, true, 2131232157, -11565578, -13276952, true);
                                } else {
                                    dsbVar = dsbVar2;
                                    if (((u71) arrayList.get(i)).c == 1) {
                                        dsbVar.r(ag6.M0(2131749203, null), f4, true, 2131232156, -11154873, -14175180, true);
                                    } else if (((u71) arrayList.get(i)).c == 2) {
                                        dsbVar.r(ag6.M0(2131752623, null), f4, true, 2131232155, -1007845, -1996271, true);
                                    } else if (((u71) arrayList.get(i)).c == 3) {
                                        dsbVar.r(ag6.M0(2131752619, null), f4, false, 2131232162, -765355, -2148011, false);
                                    }
                                }
                                dsbVar.setSubtitle(str);
                                return;
                            }
                            pj5 pj5Var = (pj5) view;
                            pj5Var.setText(((u71) arrayList.get(i)).d);
                            ((u71) arrayList.get(i)).getClass();
                            pj5Var.setTopMargin(15);
                            ((u71) arrayList.get(i)).getClass();
                            pj5Var.setBottomMargin(0);
                            return;
                        }
                        final ocb ocbVar = (ocb) view;
                        boolean z6 = y71Var.L;
                        long j4 = y71Var.e;
                        long j5 = y71Var.H;
                        long j6 = y71Var.J;
                        long j7 = y71Var.I;
                        bl4 bl4Var = ocbVar.J;
                        View view2 = ocbVar.x;
                        TextView textView = ocbVar.n;
                        TextView textView2 = ocbVar.h;
                        TextView textView3 = ocbVar.w;
                        bub bubVar = ocbVar.E;
                        ocbVar.e = z6;
                        TextView textView4 = ocbVar.r;
                        textView4.setText(ag6.a0("TotalDeviceFreeSize", null, 2131743569, pl.j0(j6, false, false)));
                        TextView textView5 = ocbVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(ag6.a0("TotalDeviceSize", null, 2131743568, pl.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            bubVar.setVisibility(8);
                            ocbVar.F = 0.0f;
                            ocbVar.G = 0.0f;
                            if (bl4Var != null) {
                                bl4Var.c(textView3);
                            }
                        } else {
                            if (bl4Var != null) {
                                bl4Var.F(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                bubVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                bubVar.c(ag6.M0(2131752004, null), pl.j0(j5, false, false), false, true);
                                textView2.setText(ag6.a0("TelegramCacheSize", null, 2131743840, pl.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(ag6.a0("LocalDatabaseSize", null, 2131748512, pl.j0(j4, false, false)));
                                view2.setVisibility(8);
                                bubVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (ocbVar.F != f6) {
                                ValueAnimator valueAnimator = ocbVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(ocbVar.F, f6);
                                ocbVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        ocb ocbVar2 = ocbVar;
                                        ocbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                ocbVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                ocbVar2.invalidate();
                                                return;
                                            default:
                                                ocbVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                ocbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                ocbVar.H.start();
                            }
                            if (ocbVar.G != f7) {
                                ValueAnimator valueAnimator2 = ocbVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ocbVar.G, f7);
                                ocbVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        ocb ocbVar2 = ocbVar;
                                        ocbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                ocbVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                ocbVar2.invalidate();
                                                return;
                                            default:
                                                ocbVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                ocbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                ocbVar.I.start();
                            }
                        }
                        jwb.X(bubVar.getTextView(), lvb.G6, null);
                        ocbVar.requestLayout();
                        return;
                    }
                    ((tsb) view).setText(pl.U2(u71Var.e));
                    return;
                }
                bub bubVar2 = (bub) view;
                if (i == y71Var.K) {
                    bubVar2.c(ag6.M0(2131748177, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    yv7 yv7Var = (yv7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((yv7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = ue9Var.f;
                    View view3 = ue9Var.a;
                    switch (i12) {
                        case 0:
                            ((pj5) view3).setText(yv7Var.e);
                            return;
                        case 1:
                            ((hsb) view3).f(String.valueOf(yv7Var.e), yv7Var.i, z3);
                            return;
                        case 2:
                            ((kic) view3).f(yv7Var.g, null, z3);
                            return;
                        case 3:
                            ((jsb) view3).b(yv7Var.h, String.valueOf(yv7Var.e), z3);
                            return;
                        case 4:
                            tsb tsbVar = (tsb) view3;
                            if (yv7Var.e == null) {
                                tsbVar.setFixedSize(12);
                                tsbVar.setText(null);
                                return;
                            }
                            tsbVar.setFixedSize(0);
                            tsbVar.setText(yv7Var.e);
                            return;
                        case 5:
                            ((bub) view3).c(yv7Var.e, yv7Var.f, false, z3);
                            return;
                        case 6:
                            cv7 cv7Var = (cv7) view3;
                            cv7Var.setDrawLine(true);
                            cv7Var.setChecked(yv7Var.i);
                            cv7Var.b(yv7Var.e, yv7Var.f, yv7Var.d, yv7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            dsb dsbVar3 = (dsb) view3;
                            if (yv7Var.d == 0) {
                                dsbVar3.g(-1, lvb.p7);
                                dsbVar3.k(String.valueOf(yv7Var.e), z3);
                                return;
                            }
                            dsbVar3.g(lvb.v6, lvb.u6);
                            dsbVar3.o(yv7Var.d, String.valueOf(yv7Var.e), z3);
                            return;
                        case 8:
                            xv7 xv7Var = (xv7) view3;
                            xv7Var.g(lvb.v6, lvb.u6);
                            String str3 = yv7Var.e;
                            if (yv7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = xv7Var.a0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            xq8.t(animate.rotation(f3), j63.h, 340L);
                            xv7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        vn4 vn4Var;
        int i2;
        v71 v71Var;
        hvb hvbVar;
        FrameLayout cv7Var;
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
                            gf1 gf1Var = new gf1(220, 255);
                            frameLayout.M = gf1Var;
                            frameLayout.setWillNotDraw(false);
                            gf1Var.k = false;
                            paint.setStrokeWidth(pl.M(6.0f));
                            paint2.setStrokeWidth(pl.M(6.0f));
                            paint3.setStrokeWidth(pl.M(6.0f));
                            paint4.setStrokeWidth(pl.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            fx8 fx8Var = new fx8((byte) 11, context, frameLayout);
                            frameLayout.f = fx8Var;
                            frameLayout.addView(fx8Var, j0f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, j0f.c(-2.0f, -1));
                            yx8 yx8Var = new yx8(context, (byte) 14);
                            linearLayout.addView(yx8Var, j0f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = lvb.y6;
                            jwb.X(textView, i4, null);
                            String M0 = ag6.M0(2131752616, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                bl4 bl4Var = new bl4(textView);
                                frameLayout.J = bl4Var;
                                bl4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(pl.M(6.0f));
                            jwb.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(pl.M(6.0f));
                            jwb.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(pl.M(6.0f));
                            jwb.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(pl.M(6.0f));
                            jwb.X(textView5, i4, null);
                            frameLayout.y = lvb.w0(null, lvb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(pl.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), mo2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(pl.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), mo2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(pl.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(pl.M(6.0f));
                            yx8Var.addView(textView, j0f.c(-2.0f, -2));
                            yx8Var.addView(textView3, j0f.c(-2.0f, -2));
                            yx8Var.addView(textView2, j0f.c(-2.0f, -2));
                            yx8Var.addView(textView5, j0f.c(-2.0f, -2));
                            yx8Var.addView(textView4, j0f.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, j0f.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            jwb.h(lvb.d7, null, view);
                            bub bubVar = new bub(frameLayout.getContext());
                            frameLayout.E = bubVar;
                            linearLayout.addView(bubVar, j0f.o(-1, -2));
                            vn4Var = frameLayout;
                            break;
                        case 3:
                            vn4Var = new pj5(context);
                            break;
                        case 4:
                            eua euaVar = new eua(context, null);
                            euaVar.setCallback(new pn0((byte) 15));
                            int i5 = tla.E;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            euaVar.b(i2, null, ag6.G(3, "Days", new Object[0]), ag6.G(1, "Weeks", new Object[0]), ag6.G(1, "Months", new Object[0]), ag6.M0(2131748805, null));
                            vn4Var = euaVar;
                            break;
                        case 5:
                            vn4Var = new x71(y71Var.getParentActivity(), y71Var.getResourceProvider());
                            break;
                        case 6:
                            vn4 vn4Var2 = new vn4(y71Var.getParentActivity(), null);
                            vn4Var2.setIsSingleCell(true);
                            vn4Var2.setItemsCount(3);
                            vn4Var2.setIgnoreHeightCheck(true);
                            vn4Var2.setViewType(25);
                            vn4Var = vn4Var2;
                            break;
                        case 7:
                            vn4Var = new dsb(context);
                            break;
                        case 8:
                            tra traVar = y71Var.c0;
                            traVar.getClass();
                            View fx8Var2 = new fx8((byte) 8, context, traVar);
                            fx8Var2.setTag(-33024);
                            fx8Var2.setLayoutParams(new ge9(-1, -1));
                            v71Var = fx8Var2;
                            vn4Var = v71Var;
                            break;
                        case 9:
                            v71 v71Var2 = new v71(this, context);
                            y71Var.X = v71Var2;
                            v71Var2.setTag(-33024);
                            v71Var = v71Var2;
                            vn4Var = v71Var;
                            break;
                        case 10:
                            m71 m71Var = new m71(y71Var, context);
                            y71Var.Y = m71Var;
                            m71Var.setTag(-33024);
                            vn4Var = m71Var;
                            break;
                        case 11:
                            v71Var = new ii2(this.e, 4, 21, false, y71Var.getResourceProvider());
                            vn4Var = v71Var;
                            break;
                        case 12:
                            vn4 vn4Var3 = new vn4(y71Var.getParentActivity(), null);
                            vn4Var3.setIsSingleCell(true);
                            vn4Var3.setItemsCount(1);
                            vn4Var3.setIgnoreHeightCheck(true);
                            vn4Var3.setViewType(26);
                            vn4Var = vn4Var3;
                            break;
                        case 13:
                            q71 q71Var = new q71(y71Var, context);
                            y71Var.Z = q71Var;
                            vn4Var = q71Var;
                            break;
                        case 14:
                            eua euaVar2 = new eua(context, null);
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
                                    strArr[i6] = ag6.M0(2131747880, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            euaVar2.setCallback(new bh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(tla.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            euaVar2.b(indexOf2, null, strArr);
                            vn4Var = euaVar2;
                            break;
                        default:
                            vn4Var = new tsb(context);
                            break;
                    }
                } else {
                    vn4Var = new bub(context);
                }
                return new ue9(vn4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        cv7Var = new pj5(context);
                        break;
                    case 1:
                        cv7Var = new hsb(context);
                        break;
                    case 2:
                        cv7Var = new kic(context, 6, 0, false);
                        break;
                    case 3:
                        cv7Var = new jsb(context, null);
                        break;
                    case 4:
                        cv7Var = new tsb(context);
                        break;
                    case 5:
                        cv7Var = new bub(context);
                        break;
                    case 6:
                        hvbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        cv7Var = new cv7(this.e, 21, 64, true, hvbVar);
                        break;
                    case 7:
                    default:
                        cv7Var = new dsb(context);
                        break;
                    case 8:
                        ?? dsbVar = new dsb(context);
                        ImageView imageView = new ImageView(context);
                        dsbVar.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        jwb.s(imageView, lvb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232138);
                        if (ag6.a0) {
                            i3 = 3;
                        }
                        dsbVar.addView(imageView, j0f.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        cv7Var = dsbVar;
                        break;
                }
                return new ue9(cv7Var);
        }
    }

    @Override
    public final void y(ue9 ue9Var) {
        boolean v;
        yv7 yv7Var;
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
                    int b = ue9Var.b();
                    View view = ue9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        yv7Var = (yv7) arrayList3.get(b);
                    } else {
                        yv7Var = null;
                    }
                    if (yv7Var == null || yv7Var.c != 102) {
                        int i2 = ue9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((bub) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((jsb) view).a(null, v);
                                return;
                            }
                            ((hsb) view).e(null, v);
                            return;
                        }
                        ((pj5) view).a(null, v);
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
