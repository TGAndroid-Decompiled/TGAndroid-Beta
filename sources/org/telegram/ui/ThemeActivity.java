package org.telegram.ui;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.location.LocationManager;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements zr7 {
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public int E;
    public int E0;
    public int F;
    public int F0;
    public int G;
    public int G0;
    public int H;
    public int H0;
    public int I;
    public int I0;
    public int J;
    public int J0;
    public int K;
    public int K0;
    public int L;
    public int L0;
    public int M;
    public boolean M0;
    public int N;
    public int N0;
    public int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public final gh6 S0;
    public int T;
    public final gh6 T0;
    public int U;
    public k79 U0;
    public int V;
    public boolean V0;
    public int W;
    public boolean W0;
    public int X;
    public int Y;
    public int Z;
    public f0 a;
    public int a0;
    private int appIconSelectorRow;
    public lc9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public lub c;
    public int c0;
    private int changeUserColor;
    private int createNewThemeRow;
    public final ArrayList d;
    public int d0;
    public final ArrayList e;
    public int e0;
    public final byte f;
    public int f0;
    public int g0;
    public vtb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public utb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public pd r;
    public int r0;
    private int raiseToListenRow;
    public hra s;
    public int s0;
    private int sensitiveContentRow;
    private int stickersRow;
    public int t0;
    private int textSizeRow;
    public int u0;
    public int v0;
    public boolean w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public int y0;
    public int z0;

    public static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public vtb d;
        public utb e;
        public boolean f;

        public InnerAccentView(Context context) {
            super(context);
            this.a = new Paint(1);
        }

        public final void a(boolean z) {
            boolean z2;
            if (this.d.Z == this.e.a) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f = z2;
            ObjectAnimator objectAnimator = this.b;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            boolean z3 = this.f;
            float f = 0.0f;
            if (z) {
                if (z3) {
                    f = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "checkedState", f);
                this.b = ofFloat;
                ofFloat.setDuration(200L);
                this.b.start();
                return;
            }
            if (z3) {
                f = 1.0f;
            }
            setCheckedState(f);
        }

        public float getCheckedState() {
            return this.c;
        }

        @Override
        public final void onAttachedToWindow() {
            super.onAttachedToWindow();
            a(false);
        }

        @Override
        public final void onDraw(Canvas canvas) {
            float M = ol.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ol.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (ol.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, ol.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (ol.M(7.0f) * this.c), measuredHeight, ol.M(2.0f), paint);
                canvas.drawCircle((ol.M(7.0f) * this.c) + measuredWidth, measuredHeight, ol.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 != 0 && this.c != 1.0f) {
                paint.setColor(i2);
                canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * ol.M(8.0f), paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(of6.M0(2131751972, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(62.0f), 1073741824));
        }

        public void setCheckedState(float f) {
            this.c = f;
            invalidate();
        }
    }

    public ThemeActivity(int i) {
        super(null);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.S0 = new gh6(this, (byte) 2);
        this.T0 = new gh6(this, (byte) 2);
        this.f = i;
        F0(true);
    }

    public static void H0(final int i, final rtb rtbVar, final pic picVar, final Context context) {
        final yg7 s1 = yg7.s1(i);
        final String str = s1.l4.Z2.f;
        String str2 = s1.l4.a3.f;
        final int f = s1.l4.P0.f();
        if (!TextUtils.isEmpty(str) && s1.l4.l.f) {
            ky0 h = cn9.h(1, rtbVar, context, false);
            LinearLayout j = cn9.j(context, 1);
            j.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
            j.setClipChildren(false);
            j.setClipToPadding(false);
            h.N = j;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = ol.M(80.0f);
            int i2 = wtb.Fi;
            ShapeDrawable K = wtb.K(M, wtb.v0(i2, rtbVar));
            qub M2 = uub.M(i2);
            frameLayout.setBackground(K);
            uub.j(frameLayout, K, M2, null, rtbVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231188);
            frameLayout.addView(imageView, sye.e(50, 50, 17));
            j.addView(frameLayout, sye.t(80, 80, 1, 0, 20, 0, 8));
            int i3 = wtb.j5;
            TextView b = t6f.b(context, 20.0f, i3, true, rtbVar);
            b.setText(of6.M0(2131754292, null));
            b.setGravity(17);
            j.addView(b, sye.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = t6f.b(context, 14.0f, i3, false, rtbVar);
            b2.setText(ol.T2(of6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            j.addView(b2, sye.t(-1, -2, 7, 24, 0, 24, 0));
            final a61 a61Var = new a61(rtbVar, context, true);
            a61Var.i(of6.M0(2131754298, null), false, true);
            a61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final a61 a61Var2 = a61.this;
                    if (a61Var2.R) {
                        return;
                    }
                    a61Var2.setLoading(true);
                    final yg7 yg7Var = s1;
                    final String str3 = str;
                    final int i4 = i;
                    final Context context2 = context;
                    final rtb rtbVar2 = rtbVar;
                    final int i5 = f;
                    final pic picVar2 = picVar;
                    final ky0[] ky0VarArr = r9;
                    h2f.c(2131624119, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new pic() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final a61 a61Var3 = a61.this;
                            if (!booleanValue) {
                                a61Var3.setLoading(false);
                                return;
                            }
                            final yg7 yg7Var2 = yg7Var;
                            khc a2 = yg7Var2.a2();
                            final int i6 = i4;
                            final Context context3 = context2;
                            final rtb rtbVar3 = rtbVar2;
                            final int i7 = i5;
                            final pic picVar3 = picVar2;
                            final ky0[] ky0VarArr2 = ky0VarArr;
                            a2.a(str3, null, new pic() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    a61 a61Var4 = a61.this;
                                    if (l == null) {
                                        a61Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User X1 = yg7Var2.X1(l);
                                    if (X1 == null) {
                                        a61Var4.setLoading(false);
                                        return;
                                    }
                                    e S = LaunchActivity.S();
                                    if (S == null) {
                                        a61Var4.setLoading(false);
                                        return;
                                    }
                                    w5d b3 = w5d.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                    final ux0 ux0Var = new ux0(context3, rtbVar3);
                                    final int i8 = i7;
                                    final pic picVar4 = picVar3;
                                    ?? r6 = new mic() {
                                        @Override
                                        public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                            boolean booleanValue2;
                                            Boolean bool = (Boolean) obj3;
                                            Double d = (Double) obj4;
                                            String str4 = (String) obj5;
                                            Double d2 = (Double) obj6;
                                            if (d != null) {
                                                if (d.doubleValue() >= i8) {
                                                    booleanValue2 = true;
                                                } else {
                                                    booleanValue2 = false;
                                                }
                                            } else {
                                                booleanValue2 = bool.booleanValue();
                                            }
                                            ux0Var.m(false);
                                            picVar4.a(Boolean.valueOf(booleanValue2));
                                            e S2 = LaunchActivity.S();
                                            if (booleanValue2 && S2 != null) {
                                                wt2.v(null, 2131754294, b41.b0(S2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    ux0Var.M0 = r6;
                                    mx0 mx0Var = ux0Var.E;
                                    if (mx0Var != 0) {
                                        mx0Var.setOnVerifiedAge(r6);
                                    }
                                    ux0Var.B(true);
                                    ux0Var.C0 = false;
                                    ux0Var.m0 = S.getParentActivity();
                                    ux0Var.x(S, b3);
                                    ux0Var.show();
                                    a61Var4.setLoading(false);
                                    ky0VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            j.addView(a61Var, sye.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final ky0[] ky0VarArr = {h};
            h.F();
            return;
        }
        picVar.a(Boolean.TRUE);
    }

    public static int c0(ThemeActivity themeActivity) {
        return themeActivity.bubbleRadiusRow;
    }

    public static int m0(ThemeActivity themeActivity) {
        return themeActivity.textSizeRow;
    }

    public static String x0() {
        int i = wtb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = wtb.t;
        int i4 = i3 / 60;
        return of6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final int A0() {
        return this.sensitiveContentRow;
    }

    public final void B0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        boolean z;
        lc9 lc9Var = this.b;
        if (lc9Var != null && lc9Var.H && (f0Var = this.a) != null) {
            int i = this.sensitiveContentRow;
            boolean z2 = false;
            if (i >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (contentsettings != null && contentsettings.sensitive_can_change) {
                z2 = true;
            }
            if (z == z2) {
                f0Var.g(i);
            } else {
                F0(true);
            }
        }
    }

    public final boolean C0(int i, boolean z) {
        if (i == lka.T0) {
            return false;
        }
        lka.T0 = i;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putInt("bubbleRadius", lka.T0);
        edit.commit();
        od9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof nub) {
                nub nubVar = (nub) view;
                ld2[] cells = nubVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                nubVar.invalidate();
            }
        }
        od9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof hub) {
                hub hubVar = (hub) view2;
                if (z) {
                    hubVar.requestLayout();
                } else {
                    hubVar.invalidate();
                }
            }
        }
        E0();
        return true;
    }

    public final boolean D0(int i) {
        if (i != lka.R0) {
            lka.R0 = i;
            lka.S0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", lka.R0);
                edit.commit();
                wtb.P();
                od9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof nub) {
                        ld2[] cells = ((nub) view).a.getCells();
                        for (int i2 = 0; i2 < cells.length; i2++) {
                            cells[i2].getMessageObject().S1 = false;
                            cells[i2].requestLayout();
                        }
                    }
                }
                E0();
                return true;
            }
        }
        return false;
    }

    public final void E0() {
        int i;
        qtb qtbVar;
        if (this.s == null) {
            return;
        }
        vtb B0 = wtb.B0();
        utb i2 = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.S(2);
            this.s.S(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (ol.P1()) {
            i = 18;
        } else {
            i = 16;
        }
        vtb B02 = wtb.B0();
        if (lka.R0 == i && lka.T0 == 17 && B02.T && B02.Z == wtb.n && (i2 == null || (qtbVar = i2.y) == null || "d".equals(qtbVar.c))) {
            this.s.u(4);
        } else {
            this.s.S(4);
        }
    }

    public final void F0(boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.F0(boolean):void");
    }

    public final void G0(android.location.Location r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.G0(android.location.Location, boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.jd));
        hashSet.add(Integer.valueOf(wtb.Db));
        hashSet.add(Integer.valueOf(wtb.Cb));
        hashSet.add(Integer.valueOf(wtb.Bb));
        hashSet.add(Integer.valueOf(wtb.Ab));
        hashSet.add(Integer.valueOf(wtb.Wc));
        hashSet.add(Integer.valueOf(wtb.ta));
        hashSet.add(Integer.valueOf(wtb.tb));
        hashSet.add(Integer.valueOf(wtb.sb));
        hashSet.add(Integer.valueOf(wtb.wb));
        hashSet.add(Integer.valueOf(wtb.vb));
        hashSet.add(Integer.valueOf(wtb.ub));
        hashSet.add(Integer.valueOf(wtb.rb));
        hashSet.add(Integer.valueOf(wtb.Uc));
        hashSet.add(Integer.valueOf(wtb.ra));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.Kj));
        hashSet.add(Integer.valueOf(wtb.Mj));
        hashSet.add(Integer.valueOf(wtb.Di));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !wtb.i1();
        this.simpleActionBar.setBackButtonImage(2131231246);
        ara araVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            araVar.setTitle(of6.M0(2131752851, "BrowseThemes"));
            gra E = this.simpleActionBar.E();
            k79 k79Var = new k79(2131624236, ol.M(28.0f), ol.M(28.0f), true, null);
            this.U0 = k79Var;
            if (this.W0) {
                k79Var.I(k79Var.e[0] - 1);
            } else {
                k79Var.I(0);
            }
            k79 k79Var2 = this.U0;
            k79Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, k79Var2, ol.M(48.0f), null);
        } else if (b == 0) {
            araVar.setTitle(of6.M0(2131752167, "ChatSettings"));
            hra a = this.simpleActionBar.E().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(of6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232371, of6.M0(2131745141, "ShareTheme"));
            this.s.e(3, 2131232124, of6.M0(2131751176, "EditThemeColors"));
            this.s.e(1, 2131232278, of6.M0(2131751666, "CreateNewThemeMenu"));
            this.s.e(4, 2131232349, of6.M0(2131743787, "ThemeResetToDefaults"));
            if (getMessagesController().c5 == null) {
                getMessagesController().R0(new an9(this, (byte) 20));
            }
        } else {
            araVar.setTitle(of6.M0(2131753769, null));
        }
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new gub(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        lc9 lc9Var = new lc9(context, null);
        this.b = lc9Var;
        lc9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new u86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((yd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new j2a(this, context, (byte) 10));
        if (b == 0) {
            yd3 yd3Var = new yd3();
            yd3Var.n(350L);
            yd3Var.o(j63.h);
            yd3Var.C = false;
            yd3Var.m = false;
            this.b.setItemAnimator(yd3Var);
        }
        if (this.V0) {
            F0(false);
            this.V0 = false;
            this.b.z0(this.a.e.L0 - 1);
            ol.e3(new eub(this, (byte) 0), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        pd pdVar;
        TLRPC.TL_theme tL_theme;
        int i5;
        int i6;
        if (i == ds7.y4) {
            G0(null, true);
        } else if (i != ds7.C4 && i != ds7.l4) {
            if (i == ds7.U5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == ds7.t4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.r0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == ds7.r4) {
                F0(true);
            } else {
                if (i == ds7.L2) {
                    vtb vtbVar = (vtb) objArr[0];
                    utb utbVar = (utb) objArr[1];
                    if (vtbVar == this.h && utbVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().N2);
                        sb.append("/addtheme/");
                        if (utbVar != null) {
                            tL_theme = utbVar.r;
                        } else {
                            tL_theme = vtbVar.G;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new yja(getParentActivity(), null, sb2, false, sb2, false, null));
                        pd pdVar2 = this.r;
                        if (pdVar2 != null) {
                            pdVar2.dismiss();
                        }
                    }
                } else if (i == ds7.M2) {
                    vtb vtbVar2 = (vtb) objArr[0];
                    utb utbVar2 = (utb) objArr[1];
                    if (vtbVar2 == this.h && utbVar2 == this.n && (pdVar = this.r) == null) {
                        pdVar.dismiss();
                    }
                } else if (i == ds7.v4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (vtb) objArr[0];
                        this.n = (utb) objArr[1];
                        pd pdVar3 = new pd(3, null, getParentActivity());
                        this.r = pdVar3;
                        pdVar3.j0 = true;
                        showDialog(pdVar3, new if8(this, (byte) 12));
                    }
                } else if (i == ds7.w4) {
                    E0();
                    if (this.f == 3) {
                        boolean i1 = wtb.i1();
                        boolean z = !i1;
                        if (this.W0 != z) {
                            this.W0 = z;
                            k79 k79Var = this.U0;
                            if (!i1) {
                                i4 = k79Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            k79Var.L(i4);
                            this.s.getIconView().d();
                        }
                        if (this.q0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof ze3) {
                                    ((ze3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == ds7.X4) {
                    int i8 = this.q0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == ds7.U3 || i == ds7.R3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            lc9 lc9Var = this.b;
            if (lc9Var != null) {
                lc9Var.m1();
            }
            E0();
        }
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 16, new Class[]{nsb.class, tqb.class, fj5.class, a01.class, xwb.class, nub.class, hub.class, kub.class, pt7.class, org.telegram.ui.Cells.f.class, mub.class, pqb.class, j88.class, gmb.class, ze3.class, as.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
        int i = wtb.q6;
        arrayList.add(new wub(this.b, 0, new Class[]{pqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.b, 0, new Class[]{pqb.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.M6;
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        int i3 = wtb.N6;
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.b, 0, new Class[]{kub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.g7));
        arrayList.add(new wub(this.b, 0, new Class[]{kub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.h7));
        arrayList.add(new wub(this.b, 0, new Class[]{pt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.b, 0, new Class[]{pt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Vc));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ld));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rb));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nd));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Tb));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Pd));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ub));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rd));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wb));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.ee));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.jc));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.fe));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.ec));
        int i4 = wtb.H6;
        arrayList.add(new wub(this.b, 0, new Class[]{as.class}, (Paint) null, (Drawable[]) null, (vub) null, i4));
        int i5 = wtb.I6;
        arrayList.add(new wub(this.b, 0, new Class[]{as.class}, (Paint) null, (Drawable[]) null, (vub) null, i5));
        arrayList.addAll(u5f.a(new r10(this, (byte) 21), i4, wtb.G6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        ds7.e().b(this, ds7.y4);
        ds7.e().b(this, ds7.C4);
        ds7.e().b(this, ds7.r4);
        ds7.e().b(this, ds7.t4);
        ds7.e().b(this, ds7.l4);
        ds7.e().b(this, ds7.v4);
        ds7.e().b(this, ds7.w4);
        ds7.e().b(this, ds7.X4);
        getNotificationCenter().b(this, ds7.R3);
        getNotificationCenter().b(this, ds7.U3);
        getNotificationCenter().b(this, ds7.L2);
        getNotificationCenter().b(this, ds7.M2);
        getNotificationCenter().b(this, ds7.U5);
        if (this.f == 0) {
            wtb.k1(this.currentAccount, true);
            wtb.F(true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.M0 = false;
        LocationManager locationManager = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
        locationManager.removeUpdates(this.S0);
        locationManager.removeUpdates(this.T0);
        ds7.e().n(this, ds7.y4);
        ds7.e().n(this, ds7.C4);
        ds7.e().n(this, ds7.r4);
        ds7.e().n(this, ds7.t4);
        ds7.e().n(this, ds7.l4);
        ds7.e().n(this, ds7.v4);
        ds7.e().n(this, ds7.w4);
        ds7.e().n(this, ds7.X4);
        getNotificationCenter().n(this, ds7.R3);
        getNotificationCenter().n(this, ds7.U3);
        getNotificationCenter().n(this, ds7.L2);
        getNotificationCenter().n(this, ds7.M2);
        getNotificationCenter().n(this, ds7.U5);
        wtb.u1();
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.a != null) {
            F0(true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            ol.W2(getParentActivity(), this.classGuid);
            ol.h3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = of6.M0(2131748001, "NewTheme");
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131751668, "CreateNewThemeAlert");
        alertDialog$Builder.g(of6.M0(2131752562, "Cancel"), null);
        alertDialog$Builder.j(of6.M0(2131751660, "CreateTheme"), new fub(this, (byte) 1));
        showDialog(pdVar);
    }

    public final void w0() {
        boolean z;
        vtb B0 = wtb.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new mwb(B0, false, 1, z, z2));
    }

    public final void y0(heb hebVar) {
        Activity parentActivity = getParentActivity();
        H0(this.currentAccount, getResourceProvider(), new ow9(this, hebVar, (byte) 18), parentActivity);
    }

    public final void z0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        boolean z;
        String M0;
        String M02;
        int d;
        boolean z2;
        boolean z3;
        if (i == this.O) {
            SharedPreferences e1 = yg7.e1();
            boolean z4 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            lka.x1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof tqb) {
                ((tqb) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            g98 g98Var = new g98();
            g98Var.I = this;
            presentFragment(g98Var);
        } else if (i == this.H) {
            SharedPreferences e12 = yg7.e1();
            boolean z6 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof tqb) {
                ((tqb) view).setChecked(z7);
            }
        } else if (i == this.F) {
            lka.n0 = !lka.n0;
            SharedPreferences.Editor edit3 = yg7.e1().edit();
            edit3.putBoolean("raise_to_speak", lka.n0);
            edit3.apply();
            if (view instanceof tqb) {
                ((tqb) view).setChecked(lka.n0);
            }
        } else if (i == this.G) {
            lka.p0 = !lka.p0;
            SharedPreferences.Editor edit4 = yg7.e1().edit();
            edit4.putBoolean("next_media_on_tap", lka.p0);
            edit4.apply();
            if (view instanceof tqb) {
                ((tqb) view).setChecked(lka.p0);
            }
        } else if (i == this.raiseToListenRow) {
            lka.o0 = !lka.o0;
            SharedPreferences.Editor edit5 = yg7.e1().edit();
            edit5.putBoolean("raise_to_listen", lka.o0);
            edit5.apply();
            if (view instanceof tqb) {
                ((tqb) view).setChecked(lka.o0);
            }
            if (!lka.o0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof tqb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((tqb) childAt).setChecked(false);
                        }
                    }
                }
            }
            F0(false);
        } else if (i == this.pauseOnRecordRow) {
            lka.A0 = !lka.A0;
            SharedPreferences.Editor edit6 = yg7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", lka.A0);
            edit6.apply();
            if (view instanceof tqb) {
                ((tqb) view).setChecked(lka.A0);
            }
        } else if (i == this.pauseOnMediaRow) {
            lka.B0 = !lka.B0;
            SharedPreferences.Editor edit7 = yg7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", lka.B0);
            edit7.apply();
            if (view instanceof tqb) {
                ((tqb) view).setChecked(lka.B0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.L) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout j = cn9.j(context, 1);
                    CharSequence[] charSequenceArr = {of6.M0(2131751323, "DistanceUnitsAutomatic"), of6.M0(2131751322, "DistanceUnitsKilometers"), of6.M0(2131751321, "DistanceUnitsMiles")};
                    final int i5 = 0;
                    while (i5 < 3) {
                        s79 s79Var = new s79(getParentActivity(), null);
                        float f3 = f2;
                        s79Var.setPadding(ol.M(f2), 0, ol.M(f3), 0);
                        s79Var.a(wtb.w0(null, wtb.g7, false), wtb.w0(null, wtb.E5, false));
                        CharSequence charSequence = charSequenceArr[i5];
                        if (i5 == lka.n1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        s79Var.b(charSequence, z3);
                        int i6 = wtb.i6;
                        eg0 f0 = wtb.f0(wtb.w0(null, i6, false), 2, -1);
                        qub M = uub.M(i6);
                        s79Var.setBackground(f0);
                        uub.j(s79Var, f0, null, M, null);
                        j.addView(s79Var);
                        s79Var.setOnClickListener(new View.OnClickListener(this) {
                            public final ThemeActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r4;
                                AtomicReference atomicReference2 = atomicReference;
                                int i7 = i5;
                                ThemeActivity themeActivity = this.b;
                                themeActivity.getClass();
                                switch (b) {
                                    case 0:
                                        lka.n1 = i7;
                                        SharedPreferences.Editor edit8 = yg7.e1().edit();
                                        edit8.putInt("distanceSystemType", lka.n1);
                                        edit8.apply();
                                        of6.g0 = null;
                                        themeActivity.Q0 = true;
                                        od9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        lka.l0 = i7;
                                        SharedPreferences.Editor edit9 = yg7.e1().edit();
                                        edit9.putInt("searchEngineType", lka.l0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        od9 L2 = themeActivity.b.L(themeActivity.M);
                                        if (L2 != null) {
                                            themeActivity.a.t(L2, themeActivity.M);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                }
                            }
                        });
                        i5++;
                        f2 = f3;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.a.S = of6.M0(2131751320, "DistanceUnitsTitle");
                    alertDialog$Builder.n(j);
                    alertDialog$Builder.g(of6.M0(2131752562, "Cancel"), null);
                    pd pdVar = alertDialog$Builder.a;
                    atomicReference.set(pdVar);
                    showDialog(pdVar);
                }
            } else if (i == this.M) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout j2 = cn9.j(context, 1);
                    ArrayList b = l1a.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i7 = 0; i7 < size; i7++) {
                        charSequenceArr2[i7] = ((l1a) b.get(i7)).a;
                        s79 s79Var2 = new s79(getParentActivity(), null);
                        s79Var2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                        s79Var2.a(wtb.w0(null, wtb.g7, false), wtb.w0(null, wtb.E5, false));
                        CharSequence charSequence2 = charSequenceArr2[i7];
                        if (i7 == lka.l0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        s79Var2.b(charSequence2, z2);
                        int i8 = wtb.i6;
                        eg0 f02 = wtb.f0(wtb.w0(null, i8, false), 2, -1);
                        qub M2 = uub.M(i8);
                        s79Var2.setBackground(f02);
                        uub.j(s79Var2, f02, null, M2, null);
                        j2.addView(s79Var2);
                        s79Var2.setOnClickListener(new View.OnClickListener(this) {
                            public final ThemeActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b2 = r4;
                                AtomicReference atomicReference22 = atomicReference2;
                                int i72 = i7;
                                ThemeActivity themeActivity = this.b;
                                themeActivity.getClass();
                                switch (b2) {
                                    case 0:
                                        lka.n1 = i72;
                                        SharedPreferences.Editor edit8 = yg7.e1().edit();
                                        edit8.putInt("distanceSystemType", lka.n1);
                                        edit8.apply();
                                        of6.g0 = null;
                                        themeActivity.Q0 = true;
                                        od9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        lka.l0 = i72;
                                        SharedPreferences.Editor edit9 = yg7.e1().edit();
                                        edit9.putInt("searchEngineType", lka.l0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        od9 L2 = themeActivity.b.L(themeActivity.M);
                                        if (L2 != null) {
                                            themeActivity.a.t(L2, themeActivity.M);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                }
                            }
                        });
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder2.a.S = of6.M0(2131745514, null);
                    alertDialog$Builder2.n(j2);
                    alertDialog$Builder2.g(of6.M0(2131752562, "Cancel"), null);
                    pd pdVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(pdVar2);
                    showDialog(pdVar2);
                }
            } else if (i == this.N) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout j3 = cn9.j(context, 1);
                    s79 s79Var3 = new s79(getParentActivity(), null);
                    s79Var3.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                    int i9 = wtb.g7;
                    int w0 = wtb.w0(null, i9, false);
                    int i10 = wtb.E5;
                    s79Var3.a(w0, wtb.w0(null, i10, false));
                    s79Var3.b(of6.M0(2131748181, null), !lka.q0);
                    int i11 = wtb.i6;
                    eg0 f03 = wtb.f0(wtb.w0(null, i11, false), 2, -1);
                    qub M3 = uub.M(i11);
                    s79Var3.setBackground(f03);
                    uub.j(s79Var3, f03, null, M3, null);
                    j3.addView(s79Var3);
                    s79Var3.setOnClickListener(new View.OnClickListener(this) {
                        public final ThemeActivity b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r3;
                            AtomicReference atomicReference4 = atomicReference3;
                            ThemeActivity themeActivity = this.b;
                            themeActivity.getClass();
                            switch (b2) {
                                case 0:
                                    lka.q0 = false;
                                    lka.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    od9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    h2f.c(2131624123, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new ow9(themeActivity, atomicReference4, (byte) 17));
                                    lka.q0 = true;
                                    lka.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    od9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    s79 s79Var4 = new s79(getParentActivity(), null);
                    s79Var4.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                    s79Var4.a(wtb.w0(null, i9, false), wtb.w0(null, i10, false));
                    String M03 = of6.M0(2131748178, null);
                    String M04 = of6.M0(2131748179, null);
                    boolean z8 = lka.q0;
                    s79Var4.a.setText(M03);
                    TextView textView = s79Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    s79Var4.c.a(z8, false);
                    eg0 f04 = wtb.f0(wtb.w0(null, i11, false), 2, -1);
                    qub M4 = uub.M(i11);
                    s79Var4.setBackground(f04);
                    uub.j(s79Var4, f04, null, M4, null);
                    j3.addView(s79Var4);
                    s79Var4.setOnClickListener(new View.OnClickListener(this) {
                        public final ThemeActivity b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r3;
                            AtomicReference atomicReference4 = atomicReference3;
                            ThemeActivity themeActivity = this.b;
                            themeActivity.getClass();
                            switch (b2) {
                                case 0:
                                    lka.q0 = false;
                                    lka.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    od9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    h2f.c(2131624123, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new ow9(themeActivity, atomicReference4, (byte) 17));
                                    lka.q0 = true;
                                    lka.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    od9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.S = of6.M0(2131748182, null);
                    alertDialog$Builder3.n(j3);
                    alertDialog$Builder3.g(of6.M0(2131752562, "Cancel"), null);
                    pd pdVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(pdVar3);
                    showDialog(pdVar3);
                }
            } else if (i == this.E) {
                lka.t0 = !lka.t0;
                SharedPreferences.Editor edit8 = yg7.e1().edit();
                edit8.putBoolean("direct_share", lka.t0);
                edit8.apply();
                cqa.n(org.telegram.messenger.a.b);
                gw6.d0(xgc.t0).o();
                if (view instanceof tqb) {
                    ((tqb) view).setChecked(lka.t0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().f5()) {
                    heb hebVar = new heb(this, view, (byte) 12);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.S = of6.M0(2131751770, null);
                    alertDialog$Builder4.a.U = of6.M0(2131751771, null);
                    alertDialog$Builder4.j(of6.M0(2131751774, null), new j2a(this, hebVar, (byte) 9));
                    alertDialog$Builder4.g(of6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().R4(false);
                if (view instanceof tqb) {
                    ((tqb) view).setChecked(getMessagesController().f5());
                }
            } else if (i != this.Q) {
                if (i == this.R) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.S = of6.M0(2131745006, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{of6.M0(2131751557, "Default"), of6.M0(2131745002, "SortFirstName"), of6.M0(2131745001, "SortLastName")}, new qw3(this, i, (byte) 2));
                        alertDialog$Builder5.g(of6.M0(2131752562, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.t0) {
                    boolean z9 = lka.a;
                    if (!fc6.e(256)) {
                        d = fc6.d(true) | 256;
                    } else {
                        d = fc6.d(true) & (-257);
                    }
                    fc6.i = d;
                    fc6.k();
                    if (view instanceof tqb) {
                        ((tqb) view).setChecked(lka.f());
                    }
                } else if (i == this.nightThemeRow) {
                    if ((of6.a0 && f <= ol.M(76.0f)) || (!of6.a0 && f >= view.getMeasuredWidth() - ol.M(76.0f))) {
                        pt7 pt7Var = (pt7) view;
                        if (wtb.o == 0) {
                            wtb.o = 2;
                            pt7Var.setChecked(true);
                        } else {
                            wtb.o = 0;
                            pt7Var.setChecked(false);
                        }
                        wtb.u1();
                        wtb.E(true);
                        if (wtb.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = wtb.A0();
                        } else {
                            M0 = of6.M0(2131753768, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i12 = wtb.o;
                            if (i12 == 1) {
                                M02 = of6.M0(2131753772, "AutoNightScheduled");
                            } else if (i12 == 3) {
                                M02 = of6.M0(2131753771, "AutoNightSystemDefault");
                            } else {
                                M02 = of6.M0(2131753781, "AutoNightAdaptive");
                            }
                            M0 = ig4.y(M02, " ", M0);
                        }
                        pt7Var.b(of6.M0(2131753769, "AutoNightTheme"), M0, 2131231850, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((of6.a0 && f <= ol.M(76.0f)) || (!of6.a0 && f >= view.getMeasuredWidth() - ol.M(76.0f))) {
                        pt7 pt7Var2 = (pt7) view;
                        yg7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.H5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        pt7Var2.setChecked(getMessagesController().R2());
                        return;
                    }
                    presentFragment(new z3d(null));
                } else if (i == this.S) {
                    if (wtb.o != 0) {
                        wtb.o = 0;
                        F0(true);
                        wtb.E(false);
                    }
                } else if (i == this.T) {
                    if (wtb.o != 1) {
                        wtb.o = 1;
                        if (wtb.p) {
                            G0(null, true);
                        }
                        F0(true);
                        wtb.E(false);
                    }
                } else if (i == this.U) {
                    if (wtb.o != 2) {
                        wtb.o = 2;
                        F0(true);
                        wtb.E(false);
                    }
                } else if (i == this.V) {
                    if (wtb.o != 3) {
                        wtb.o = 3;
                        F0(true);
                        wtb.E(false);
                    }
                } else if (i == this.Y) {
                    boolean z10 = !wtb.p;
                    wtb.p = z10;
                    ((tqb) view).setChecked(z10);
                    F0(true);
                    if (wtb.p) {
                        G0(null, true);
                    }
                    wtb.E(false);
                } else if (i != this.b0 && i != this.c0) {
                    if (i == this.Z) {
                        G0(null, true);
                    } else if (i == this.createNewThemeRow) {
                        v0();
                    } else if (i == this.z0) {
                        w0();
                    } else if (i == this.stickersRow) {
                        presentFragment(new StickersActivity(0, null));
                    } else if (i == this.B0) {
                        presentFragment(new nua());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new nc6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.b0) {
                        i2 = wtb.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = wtb.s;
                        i3 = i2 / 60;
                    }
                    int i13 = i2 - (i3 * 60);
                    final nsb nsbVar = (nsb) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                            int i16 = (i14 * 60) + i15;
                            int i17 = ThemeActivity.this.b0;
                            int i18 = i;
                            nsb nsbVar2 = nsbVar;
                            if (i18 == i17) {
                                wtb.r = i16;
                                nsbVar2.c(of6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                                return;
                            }
                            wtb.s = i16;
                            nsbVar2.c(of6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        }
                    }, i3, i13, true));
                }
            }
        }
    }
}
