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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements as7 {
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
    public final hh6 S0;
    public int T;
    public final hh6 T0;
    public int U;
    public l79 U0;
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
    public mc9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public mub c;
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
    public wtb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public vtb n;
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
    public ira s;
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
        public wtb d;
        public vtb e;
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
            accessibilityNodeInfo.setText(pf6.M0(2131751972, "ColorPickerMainColor"));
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
        this.S0 = new hh6(this, (byte) 2);
        this.T0 = new hh6(this, (byte) 2);
        this.f = i;
        F0(true);
    }

    public static void H0(final int i, final stb stbVar, final qic qicVar, final Context context) {
        final zg7 s1 = zg7.s1(i);
        final String str = s1.l4.Y2.f;
        String str2 = s1.l4.Z2.f;
        final int f = s1.l4.O0.f();
        if (!TextUtils.isEmpty(str) && s1.l4.l.f) {
            ky0 h = dn9.h(1, stbVar, context, false);
            LinearLayout j = dn9.j(context, 1);
            j.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
            j.setClipChildren(false);
            j.setClipToPadding(false);
            h.N = j;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = ol.M(80.0f);
            int i2 = xtb.Fi;
            ShapeDrawable K = xtb.K(M, xtb.v0(i2, stbVar));
            rub M2 = vub.M(i2);
            frameLayout.setBackground(K);
            vub.j(frameLayout, K, M2, null, stbVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231188);
            frameLayout.addView(imageView, tye.e(50, 50, 17));
            j.addView(frameLayout, tye.t(80, 80, 1, 0, 20, 0, 8));
            int i3 = xtb.j5;
            TextView b = u6f.b(context, 20.0f, i3, true, stbVar);
            b.setText(pf6.M0(2131754292, null));
            b.setGravity(17);
            j.addView(b, tye.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = u6f.b(context, 14.0f, i3, false, stbVar);
            b2.setText(ol.T2(pf6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            j.addView(b2, tye.t(-1, -2, 7, 24, 0, 24, 0));
            final a61 a61Var = new a61(stbVar, context, true);
            a61Var.i(pf6.M0(2131754298, null), false, true);
            a61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final a61 a61Var2 = a61.this;
                    if (a61Var2.R) {
                        return;
                    }
                    a61Var2.setLoading(true);
                    final zg7 zg7Var = s1;
                    final String str3 = str;
                    final int i4 = i;
                    final Context context2 = context;
                    final stb stbVar2 = stbVar;
                    final int i5 = f;
                    final qic qicVar2 = qicVar;
                    final ky0[] ky0VarArr = r9;
                    i2f.c(2131624119, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new qic() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final a61 a61Var3 = a61.this;
                            if (!booleanValue) {
                                a61Var3.setLoading(false);
                                return;
                            }
                            final zg7 zg7Var2 = zg7Var;
                            lhc a2 = zg7Var2.a2();
                            final int i6 = i4;
                            final Context context3 = context2;
                            final stb stbVar3 = stbVar2;
                            final int i7 = i5;
                            final qic qicVar3 = qicVar2;
                            final ky0[] ky0VarArr2 = ky0VarArr;
                            a2.a(str3, null, new qic() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    a61 a61Var4 = a61.this;
                                    if (l == null) {
                                        a61Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User X1 = zg7Var2.X1(l);
                                    if (X1 == null) {
                                        a61Var4.setLoading(false);
                                        return;
                                    }
                                    e S = LaunchActivity.S();
                                    if (S == null) {
                                        a61Var4.setLoading(false);
                                        return;
                                    }
                                    x5d b3 = x5d.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                    final ux0 ux0Var = new ux0(context3, stbVar3);
                                    final int i8 = i7;
                                    final qic qicVar4 = qicVar3;
                                    ?? r6 = new nic() {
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
                                            qicVar4.a(Boolean.valueOf(booleanValue2));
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
            j.addView(a61Var, tye.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final ky0[] ky0VarArr = {h};
            h.F();
            return;
        }
        qicVar.a(Boolean.TRUE);
    }

    public static int c0(ThemeActivity themeActivity) {
        return themeActivity.bubbleRadiusRow;
    }

    public static int m0(ThemeActivity themeActivity) {
        return themeActivity.textSizeRow;
    }

    public static String x0() {
        int i = xtb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = xtb.t;
        int i4 = i3 / 60;
        return pf6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final int A0() {
        return this.sensitiveContentRow;
    }

    public final void B0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        boolean z;
        mc9 mc9Var = this.b;
        if (mc9Var != null && mc9Var.H && (f0Var = this.a) != null) {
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
        if (i == mka.T0) {
            return false;
        }
        mka.T0 = i;
        SharedPreferences.Editor edit = zg7.e1().edit();
        edit.putInt("bubbleRadius", mka.T0);
        edit.commit();
        pd9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof oub) {
                oub oubVar = (oub) view;
                ld2[] cells = oubVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                oubVar.invalidate();
            }
        }
        pd9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof iub) {
                iub iubVar = (iub) view2;
                if (z) {
                    iubVar.requestLayout();
                } else {
                    iubVar.invalidate();
                }
            }
        }
        E0();
        return true;
    }

    public final boolean D0(int i) {
        if (i != mka.R0) {
            mka.R0 = i;
            mka.S0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", mka.R0);
                edit.commit();
                xtb.P();
                pd9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof oub) {
                        ld2[] cells = ((oub) view).a.getCells();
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
        rtb rtbVar;
        if (this.s == null) {
            return;
        }
        wtb B0 = xtb.B0();
        vtb i2 = B0.i(false);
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
        wtb B02 = xtb.B0();
        if (mka.R0 == i && mka.T0 == 17 && B02.T && B02.Z == xtb.n && (i2 == null || (rtbVar = i2.y) == null || "d".equals(rtbVar.c))) {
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
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.d6));
        hashSet.add(Integer.valueOf(xtb.jd));
        hashSet.add(Integer.valueOf(xtb.Db));
        hashSet.add(Integer.valueOf(xtb.Cb));
        hashSet.add(Integer.valueOf(xtb.Bb));
        hashSet.add(Integer.valueOf(xtb.Ab));
        hashSet.add(Integer.valueOf(xtb.Wc));
        hashSet.add(Integer.valueOf(xtb.ta));
        hashSet.add(Integer.valueOf(xtb.tb));
        hashSet.add(Integer.valueOf(xtb.sb));
        hashSet.add(Integer.valueOf(xtb.wb));
        hashSet.add(Integer.valueOf(xtb.vb));
        hashSet.add(Integer.valueOf(xtb.ub));
        hashSet.add(Integer.valueOf(xtb.rb));
        hashSet.add(Integer.valueOf(xtb.Uc));
        hashSet.add(Integer.valueOf(xtb.ra));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.Kj));
        hashSet.add(Integer.valueOf(xtb.Mj));
        hashSet.add(Integer.valueOf(xtb.Di));
        hashSet.add(Integer.valueOf(xtb.m6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.I6));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !xtb.i1();
        this.simpleActionBar.setBackButtonImage(2131231246);
        bra braVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            braVar.setTitle(pf6.M0(2131752851, "BrowseThemes"));
            hra E = this.simpleActionBar.E();
            l79 l79Var = new l79(2131624236, ol.M(28.0f), ol.M(28.0f), true, null);
            this.U0 = l79Var;
            if (this.W0) {
                l79Var.H(l79Var.e[0] - 1);
            } else {
                l79Var.H(0);
            }
            l79 l79Var2 = this.U0;
            l79Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, l79Var2, ol.M(48.0f), null);
        } else if (b == 0) {
            braVar.setTitle(pf6.M0(2131752167, "ChatSettings"));
            ira a = this.simpleActionBar.E().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(pf6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232371, pf6.M0(2131745141, "ShareTheme"));
            this.s.e(3, 2131232124, pf6.M0(2131751176, "EditThemeColors"));
            this.s.e(1, 2131232278, pf6.M0(2131751666, "CreateNewThemeMenu"));
            this.s.e(4, 2131232349, pf6.M0(2131743787, "ThemeResetToDefaults"));
            if (getMessagesController().c5 == null) {
                getMessagesController().R0(new bn9(this, (byte) 20));
            }
        } else {
            braVar.setTitle(pf6.M0(2131753769, null));
        }
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new hub(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new v86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((yd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, tye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k2a(this, context, (byte) 10));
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
            ol.e3(new fub(this, (byte) 0), 200L);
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
        if (i == es7.y4) {
            G0(null, true);
        } else if (i != es7.C4 && i != es7.l4) {
            if (i == es7.U5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == es7.t4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.r0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == es7.r4) {
                F0(true);
            } else {
                if (i == es7.L2) {
                    wtb wtbVar = (wtb) objArr[0];
                    vtb vtbVar = (vtb) objArr[1];
                    if (wtbVar == this.h && vtbVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().N2);
                        sb.append("/addtheme/");
                        if (vtbVar != null) {
                            tL_theme = vtbVar.r;
                        } else {
                            tL_theme = wtbVar.G;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new zja(getParentActivity(), null, sb2, false, sb2, false, null));
                        pd pdVar2 = this.r;
                        if (pdVar2 != null) {
                            pdVar2.dismiss();
                        }
                    }
                } else if (i == es7.M2) {
                    wtb wtbVar2 = (wtb) objArr[0];
                    vtb vtbVar2 = (vtb) objArr[1];
                    if (wtbVar2 == this.h && vtbVar2 == this.n && (pdVar = this.r) == null) {
                        pdVar.dismiss();
                    }
                } else if (i == es7.v4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (wtb) objArr[0];
                        this.n = (vtb) objArr[1];
                        pd pdVar3 = new pd(3, null, getParentActivity());
                        this.r = pdVar3;
                        pdVar3.j0 = true;
                        showDialog(pdVar3, new jf8(this, (byte) 12));
                    }
                } else if (i == es7.w4) {
                    E0();
                    if (this.f == 3) {
                        boolean i1 = xtb.i1();
                        boolean z = !i1;
                        if (this.W0 != z) {
                            this.W0 = z;
                            l79 l79Var = this.U0;
                            if (!i1) {
                                i4 = l79Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            l79Var.K(i4);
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
                } else if (i == es7.X4) {
                    int i8 = this.q0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == es7.U3 || i == es7.R3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            mc9 mc9Var = this.b;
            if (mc9Var != null) {
                mc9Var.m1();
            }
            E0();
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.b, 16, new Class[]{osb.class, uqb.class, gj5.class, a01.class, ywb.class, oub.class, iub.class, lub.class, qt7.class, org.telegram.ui.Cells.f.class, nub.class, qqb.class, k88.class, hmb.class, ze3.class, as.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        arrayList.add(new xub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.s8));
        int i = xtb.q6;
        arrayList.add(new xub(this.b, 0, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.b, 0, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, i));
        int i2 = xtb.M6;
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i2));
        int i3 = xtb.N6;
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(this.b, 0, new Class[]{lub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.g7));
        arrayList.add(new xub(this.b, 0, new Class[]{lub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.h7));
        arrayList.add(new xub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Vc));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ld));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Rb));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Nd));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Tb));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Pd));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ub));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Rd));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Wb));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.ee));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.jc));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.fe));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.ec));
        int i4 = xtb.H6;
        arrayList.add(new xub(this.b, 0, new Class[]{as.class}, (Paint) null, (Drawable[]) null, (wub) null, i4));
        int i5 = xtb.I6;
        arrayList.add(new xub(this.b, 0, new Class[]{as.class}, (Paint) null, (Drawable[]) null, (wub) null, i5));
        arrayList.addAll(v5f.a(new r10(this, (byte) 21), i4, xtb.G6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        es7.e().b(this, es7.y4);
        es7.e().b(this, es7.C4);
        es7.e().b(this, es7.r4);
        es7.e().b(this, es7.t4);
        es7.e().b(this, es7.l4);
        es7.e().b(this, es7.v4);
        es7.e().b(this, es7.w4);
        es7.e().b(this, es7.X4);
        getNotificationCenter().b(this, es7.R3);
        getNotificationCenter().b(this, es7.U3);
        getNotificationCenter().b(this, es7.L2);
        getNotificationCenter().b(this, es7.M2);
        getNotificationCenter().b(this, es7.U5);
        if (this.f == 0) {
            xtb.k1(this.currentAccount, true);
            xtb.F(true);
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
        es7.e().n(this, es7.y4);
        es7.e().n(this, es7.C4);
        es7.e().n(this, es7.r4);
        es7.e().n(this, es7.t4);
        es7.e().n(this, es7.l4);
        es7.e().n(this, es7.v4);
        es7.e().n(this, es7.w4);
        es7.e().n(this, es7.X4);
        getNotificationCenter().n(this, es7.R3);
        getNotificationCenter().n(this, es7.U3);
        getNotificationCenter().n(this, es7.L2);
        getNotificationCenter().n(this, es7.M2);
        getNotificationCenter().n(this, es7.U5);
        xtb.u1();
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
        String M0 = pf6.M0(2131748001, "NewTheme");
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131751668, "CreateNewThemeAlert");
        alertDialog$Builder.g(pf6.M0(2131752562, "Cancel"), null);
        alertDialog$Builder.j(pf6.M0(2131751660, "CreateTheme"), new gub(this, (byte) 1));
        showDialog(pdVar);
    }

    public final void w0() {
        boolean z;
        wtb B0 = xtb.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new nwb(B0, false, 1, z, z2));
    }

    public final void y0(ieb iebVar) {
        Activity parentActivity = getParentActivity();
        H0(this.currentAccount, getResourceProvider(), new pw9(this, iebVar, (byte) 18), parentActivity);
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
            SharedPreferences e1 = zg7.e1();
            boolean z4 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            mka.x1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            h98 h98Var = new h98();
            h98Var.I = this;
            presentFragment(h98Var);
        } else if (i == this.H) {
            SharedPreferences e12 = zg7.e1();
            boolean z6 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(z7);
            }
        } else if (i == this.F) {
            mka.n0 = !mka.n0;
            SharedPreferences.Editor edit3 = zg7.e1().edit();
            edit3.putBoolean("raise_to_speak", mka.n0);
            edit3.apply();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.n0);
            }
        } else if (i == this.G) {
            mka.p0 = !mka.p0;
            SharedPreferences.Editor edit4 = zg7.e1().edit();
            edit4.putBoolean("next_media_on_tap", mka.p0);
            edit4.apply();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.p0);
            }
        } else if (i == this.raiseToListenRow) {
            mka.o0 = !mka.o0;
            SharedPreferences.Editor edit5 = zg7.e1().edit();
            edit5.putBoolean("raise_to_listen", mka.o0);
            edit5.apply();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.o0);
            }
            if (!mka.o0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof uqb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((uqb) childAt).setChecked(false);
                        }
                    }
                }
            }
            F0(false);
        } else if (i == this.pauseOnRecordRow) {
            mka.A0 = !mka.A0;
            SharedPreferences.Editor edit6 = zg7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", mka.A0);
            edit6.apply();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.A0);
            }
        } else if (i == this.pauseOnMediaRow) {
            mka.B0 = !mka.B0;
            SharedPreferences.Editor edit7 = zg7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", mka.B0);
            edit7.apply();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.B0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.L) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout j = dn9.j(context, 1);
                    CharSequence[] charSequenceArr = {pf6.M0(2131751323, "DistanceUnitsAutomatic"), pf6.M0(2131751322, "DistanceUnitsKilometers"), pf6.M0(2131751321, "DistanceUnitsMiles")};
                    final int i5 = 0;
                    while (i5 < 3) {
                        t79 t79Var = new t79(getParentActivity(), null);
                        float f3 = f2;
                        t79Var.setPadding(ol.M(f2), 0, ol.M(f3), 0);
                        t79Var.a(xtb.w0(null, xtb.g7, false), xtb.w0(null, xtb.E5, false));
                        CharSequence charSequence = charSequenceArr[i5];
                        if (i5 == mka.n1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        t79Var.b(charSequence, z3);
                        int i6 = xtb.i6;
                        eg0 f0 = xtb.f0(xtb.w0(null, i6, false), 2, -1);
                        rub M = vub.M(i6);
                        t79Var.setBackground(f0);
                        vub.j(t79Var, f0, null, M, null);
                        j.addView(t79Var);
                        t79Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        mka.n1 = i7;
                                        SharedPreferences.Editor edit8 = zg7.e1().edit();
                                        edit8.putInt("distanceSystemType", mka.n1);
                                        edit8.apply();
                                        pf6.g0 = null;
                                        themeActivity.Q0 = true;
                                        pd9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        mka.l0 = i7;
                                        SharedPreferences.Editor edit9 = zg7.e1().edit();
                                        edit9.putInt("searchEngineType", mka.l0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        pd9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder.a.S = pf6.M0(2131751320, "DistanceUnitsTitle");
                    alertDialog$Builder.n(j);
                    alertDialog$Builder.g(pf6.M0(2131752562, "Cancel"), null);
                    pd pdVar = alertDialog$Builder.a;
                    atomicReference.set(pdVar);
                    showDialog(pdVar);
                }
            } else if (i == this.M) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout j2 = dn9.j(context, 1);
                    ArrayList b = m1a.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i7 = 0; i7 < size; i7++) {
                        charSequenceArr2[i7] = ((m1a) b.get(i7)).a;
                        t79 t79Var2 = new t79(getParentActivity(), null);
                        t79Var2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                        t79Var2.a(xtb.w0(null, xtb.g7, false), xtb.w0(null, xtb.E5, false));
                        CharSequence charSequence2 = charSequenceArr2[i7];
                        if (i7 == mka.l0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        t79Var2.b(charSequence2, z2);
                        int i8 = xtb.i6;
                        eg0 f02 = xtb.f0(xtb.w0(null, i8, false), 2, -1);
                        rub M2 = vub.M(i8);
                        t79Var2.setBackground(f02);
                        vub.j(t79Var2, f02, null, M2, null);
                        j2.addView(t79Var2);
                        t79Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        mka.n1 = i72;
                                        SharedPreferences.Editor edit8 = zg7.e1().edit();
                                        edit8.putInt("distanceSystemType", mka.n1);
                                        edit8.apply();
                                        pf6.g0 = null;
                                        themeActivity.Q0 = true;
                                        pd9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        mka.l0 = i72;
                                        SharedPreferences.Editor edit9 = zg7.e1().edit();
                                        edit9.putInt("searchEngineType", mka.l0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        pd9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder2.a.S = pf6.M0(2131745514, null);
                    alertDialog$Builder2.n(j2);
                    alertDialog$Builder2.g(pf6.M0(2131752562, "Cancel"), null);
                    pd pdVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(pdVar2);
                    showDialog(pdVar2);
                }
            } else if (i == this.N) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout j3 = dn9.j(context, 1);
                    t79 t79Var3 = new t79(getParentActivity(), null);
                    t79Var3.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                    int i9 = xtb.g7;
                    int w0 = xtb.w0(null, i9, false);
                    int i10 = xtb.E5;
                    t79Var3.a(w0, xtb.w0(null, i10, false));
                    t79Var3.b(pf6.M0(2131748181, null), !mka.q0);
                    int i11 = xtb.i6;
                    eg0 f03 = xtb.f0(xtb.w0(null, i11, false), 2, -1);
                    rub M3 = vub.M(i11);
                    t79Var3.setBackground(f03);
                    vub.j(t79Var3, f03, null, M3, null);
                    j3.addView(t79Var3);
                    t79Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    mka.q0 = false;
                                    mka.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    pd9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    i2f.c(2131624123, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new pw9(themeActivity, atomicReference4, (byte) 17));
                                    mka.q0 = true;
                                    mka.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    pd9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    t79 t79Var4 = new t79(getParentActivity(), null);
                    t79Var4.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                    t79Var4.a(xtb.w0(null, i9, false), xtb.w0(null, i10, false));
                    String M03 = pf6.M0(2131748178, null);
                    String M04 = pf6.M0(2131748179, null);
                    boolean z8 = mka.q0;
                    t79Var4.a.setText(M03);
                    TextView textView = t79Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    t79Var4.c.a(z8, false);
                    eg0 f04 = xtb.f0(xtb.w0(null, i11, false), 2, -1);
                    rub M4 = vub.M(i11);
                    t79Var4.setBackground(f04);
                    vub.j(t79Var4, f04, null, M4, null);
                    j3.addView(t79Var4);
                    t79Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    mka.q0 = false;
                                    mka.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    pd9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    i2f.c(2131624123, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new pw9(themeActivity, atomicReference4, (byte) 17));
                                    mka.q0 = true;
                                    mka.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    pd9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.S = pf6.M0(2131748182, null);
                    alertDialog$Builder3.n(j3);
                    alertDialog$Builder3.g(pf6.M0(2131752562, "Cancel"), null);
                    pd pdVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(pdVar3);
                    showDialog(pdVar3);
                }
            } else if (i == this.E) {
                mka.t0 = !mka.t0;
                SharedPreferences.Editor edit8 = zg7.e1().edit();
                edit8.putBoolean("direct_share", mka.t0);
                edit8.apply();
                dqa.n(org.telegram.messenger.a.b);
                hw6.d0(ygc.t0).o();
                if (view instanceof uqb) {
                    ((uqb) view).setChecked(mka.t0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().f5()) {
                    ieb iebVar = new ieb(this, view, (byte) 12);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.S = pf6.M0(2131751770, null);
                    alertDialog$Builder4.a.U = pf6.M0(2131751771, null);
                    alertDialog$Builder4.j(pf6.M0(2131751774, null), new k2a(this, iebVar, (byte) 9));
                    alertDialog$Builder4.g(pf6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().R4(false);
                if (view instanceof uqb) {
                    ((uqb) view).setChecked(getMessagesController().f5());
                }
            } else if (i != this.Q) {
                if (i == this.R) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.S = pf6.M0(2131745006, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{pf6.M0(2131751557, "Default"), pf6.M0(2131745002, "SortFirstName"), pf6.M0(2131745001, "SortLastName")}, new qw3(this, i, (byte) 2));
                        alertDialog$Builder5.g(pf6.M0(2131752562, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.t0) {
                    boolean z9 = mka.a;
                    if (!gc6.e(256)) {
                        d = gc6.d(true) | 256;
                    } else {
                        d = gc6.d(true) & (-257);
                    }
                    gc6.i = d;
                    gc6.k();
                    if (view instanceof uqb) {
                        ((uqb) view).setChecked(mka.f());
                    }
                } else if (i == this.nightThemeRow) {
                    if ((pf6.a0 && f <= ol.M(76.0f)) || (!pf6.a0 && f >= view.getMeasuredWidth() - ol.M(76.0f))) {
                        qt7 qt7Var = (qt7) view;
                        if (xtb.o == 0) {
                            xtb.o = 2;
                            qt7Var.setChecked(true);
                        } else {
                            xtb.o = 0;
                            qt7Var.setChecked(false);
                        }
                        xtb.u1();
                        xtb.E(true);
                        if (xtb.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = xtb.A0();
                        } else {
                            M0 = pf6.M0(2131753768, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i12 = xtb.o;
                            if (i12 == 1) {
                                M02 = pf6.M0(2131753772, "AutoNightScheduled");
                            } else if (i12 == 3) {
                                M02 = pf6.M0(2131753771, "AutoNightSystemDefault");
                            } else {
                                M02 = pf6.M0(2131753781, "AutoNightAdaptive");
                            }
                            M0 = jg4.y(M02, " ", M0);
                        }
                        qt7Var.b(pf6.M0(2131753769, "AutoNightTheme"), M0, 2131231850, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((pf6.a0 && f <= ol.M(76.0f)) || (!pf6.a0 && f >= view.getMeasuredWidth() - ol.M(76.0f))) {
                        qt7 qt7Var2 = (qt7) view;
                        zg7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.H5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        qt7Var2.setChecked(getMessagesController().R2());
                        return;
                    }
                    presentFragment(new a4d(null));
                } else if (i == this.S) {
                    if (xtb.o != 0) {
                        xtb.o = 0;
                        F0(true);
                        xtb.E(false);
                    }
                } else if (i == this.T) {
                    if (xtb.o != 1) {
                        xtb.o = 1;
                        if (xtb.p) {
                            G0(null, true);
                        }
                        F0(true);
                        xtb.E(false);
                    }
                } else if (i == this.U) {
                    if (xtb.o != 2) {
                        xtb.o = 2;
                        F0(true);
                        xtb.E(false);
                    }
                } else if (i == this.V) {
                    if (xtb.o != 3) {
                        xtb.o = 3;
                        F0(true);
                        xtb.E(false);
                    }
                } else if (i == this.Y) {
                    boolean z10 = !xtb.p;
                    xtb.p = z10;
                    ((uqb) view).setChecked(z10);
                    F0(true);
                    if (xtb.p) {
                        G0(null, true);
                    }
                    xtb.E(false);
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
                        presentFragment(new oua());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new oc6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.b0) {
                        i2 = xtb.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = xtb.s;
                        i3 = i2 / 60;
                    }
                    int i13 = i2 - (i3 * 60);
                    final osb osbVar = (osb) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                            int i16 = (i14 * 60) + i15;
                            int i17 = ThemeActivity.this.b0;
                            int i18 = i;
                            osb osbVar2 = osbVar;
                            if (i18 == i17) {
                                xtb.r = i16;
                                osbVar2.c(pf6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                                return;
                            }
                            xtb.s = i16;
                            osbVar2.c(pf6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        }
                    }, i3, i13, true));
                }
            }
        }
    }
}
