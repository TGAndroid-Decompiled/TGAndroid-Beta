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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements kr7 {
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
    public final mg6 S0;
    public int T;
    public final mg6 T0;
    public int U;
    public t69 U0;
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
    public ub9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public ttb c;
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
    public dtb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public ctb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public hd r;
    public int r0;
    private int raiseToListenRow;
    public sqa s;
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
        public dtb d;
        public ctb e;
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
            float M = gl.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (gl.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, gl.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (gl.M(7.0f) * this.c), measuredHeight, gl.M(2.0f), paint);
                canvas.drawCircle((gl.M(7.0f) * this.c) + measuredWidth, measuredHeight, gl.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 != 0 && this.c != 1.0f) {
                paint.setColor(i2);
                canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * gl.M(8.0f), paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(ue6.M0(2131751972, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(62.0f), 1073741824));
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
        this.S0 = new mg6(this, (byte) 2);
        this.T0 = new mg6(this, (byte) 2);
        this.f = i;
        F0(true);
    }

    public static void H0(final int i, final atb atbVar, final vhc vhcVar, final Context context) {
        final fg7 s1 = fg7.s1(i);
        final String str = s1.l4.Y2.f;
        String str2 = s1.l4.Z2.f;
        final int f = s1.l4.O0.f();
        if (!TextUtils.isEmpty(str) && s1.l4.l.f) {
            yx0 h = nm9.h(1, atbVar, context, false);
            LinearLayout i2 = nm9.i(context, 1);
            i2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
            h.N = i2;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = gl.M(80.0f);
            int i3 = etb.Fi;
            ShapeDrawable K = etb.K(M, etb.v0(i3, atbVar));
            ytb M2 = cub.M(i3);
            frameLayout.setBackground(K);
            cub.j(frameLayout, K, M2, null, atbVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231188);
            frameLayout.addView(imageView, vxe.e(50, 50, 17));
            i2.addView(frameLayout, vxe.t(80, 80, 1, 0, 20, 0, 8));
            int i4 = etb.j5;
            TextView b = v5f.b(context, 20.0f, i4, true, atbVar);
            b.setText(ue6.M0(2131754292, null));
            b.setGravity(17);
            i2.addView(b, vxe.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = v5f.b(context, 14.0f, i4, false, atbVar);
            b2.setText(gl.T2(ue6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            i2.addView(b2, vxe.t(-1, -2, 7, 24, 0, 24, 0));
            final o51 o51Var = new o51(atbVar, context, true);
            o51Var.i(ue6.M0(2131754298, null), false, true);
            o51Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final o51 o51Var2 = o51.this;
                    if (o51Var2.R) {
                        return;
                    }
                    o51Var2.setLoading(true);
                    final fg7 fg7Var = s1;
                    final String str3 = str;
                    final int i5 = i;
                    final Context context2 = context;
                    final atb atbVar2 = atbVar;
                    final int i6 = f;
                    final vhc vhcVar2 = vhcVar;
                    final yx0[] yx0VarArr = r9;
                    k1f.c(2131624119, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new vhc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final o51 o51Var3 = o51.this;
                            if (!booleanValue) {
                                o51Var3.setLoading(false);
                                return;
                            }
                            final fg7 fg7Var2 = fg7Var;
                            qgc a2 = fg7Var2.a2();
                            final int i7 = i5;
                            final Context context3 = context2;
                            final atb atbVar3 = atbVar2;
                            final int i8 = i6;
                            final vhc vhcVar3 = vhcVar2;
                            final yx0[] yx0VarArr2 = yx0VarArr;
                            a2.a(str3, null, new vhc() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    o51 o51Var4 = o51.this;
                                    if (l == null) {
                                        o51Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User X1 = fg7Var2.X1(l);
                                    if (X1 == null) {
                                        o51Var4.setLoading(false);
                                        return;
                                    }
                                    e S = LaunchActivity.S();
                                    if (S == null) {
                                        o51Var4.setLoading(false);
                                        return;
                                    }
                                    z4d b3 = z4d.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                    final ix0 ix0Var = new ix0(context3, atbVar3);
                                    final int i9 = i8;
                                    final vhc vhcVar4 = vhcVar3;
                                    ?? r6 = new shc() {
                                        @Override
                                        public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                            boolean booleanValue2;
                                            Boolean bool = (Boolean) obj3;
                                            Double d = (Double) obj4;
                                            String str4 = (String) obj5;
                                            Double d2 = (Double) obj6;
                                            if (d != null) {
                                                if (d.doubleValue() >= i9) {
                                                    booleanValue2 = true;
                                                } else {
                                                    booleanValue2 = false;
                                                }
                                            } else {
                                                booleanValue2 = bool.booleanValue();
                                            }
                                            ix0Var.m(false);
                                            vhcVar4.a(Boolean.valueOf(booleanValue2));
                                            e S2 = LaunchActivity.S();
                                            if (booleanValue2 && S2 != null) {
                                                et2.u(null, 2131754294, p31.b0(S2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    ix0Var.M0 = r6;
                                    ax0 ax0Var = ix0Var.E;
                                    if (ax0Var != 0) {
                                        ax0Var.setOnVerifiedAge(r6);
                                    }
                                    ix0Var.B(true);
                                    ix0Var.C0 = false;
                                    ix0Var.m0 = S.getParentActivity();
                                    ix0Var.x(S, b3);
                                    ix0Var.show();
                                    o51Var4.setLoading(false);
                                    yx0VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            i2.addView(o51Var, vxe.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final yx0[] yx0VarArr = {h};
            h.G();
            return;
        }
        vhcVar.a(Boolean.TRUE);
    }

    public static int c0(ThemeActivity themeActivity) {
        return themeActivity.bubbleRadiusRow;
    }

    public static int m0(ThemeActivity themeActivity) {
        return themeActivity.textSizeRow;
    }

    public static String x0() {
        int i = etb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = etb.t;
        int i4 = i3 / 60;
        return ue6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final int A0() {
        return this.sensitiveContentRow;
    }

    public final void B0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        boolean z;
        ub9 ub9Var = this.b;
        if (ub9Var != null && ub9Var.H && (f0Var = this.a) != null) {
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
        if (i == wja.U0) {
            return false;
        }
        wja.U0 = i;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putInt("bubbleRadius", wja.U0);
        edit.commit();
        zc9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof vtb) {
                vtb vtbVar = (vtb) view;
                yc2[] cells = vtbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                vtbVar.invalidate();
            }
        }
        zc9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof ptb) {
                ptb ptbVar = (ptb) view2;
                if (z) {
                    ptbVar.requestLayout();
                } else {
                    ptbVar.invalidate();
                }
            }
        }
        E0();
        return true;
    }

    public final boolean D0(int i) {
        if (i != wja.S0) {
            wja.S0 = i;
            wja.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", wja.S0);
                edit.commit();
                etb.P();
                zc9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof vtb) {
                        yc2[] cells = ((vtb) view).a.getCells();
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
        zsb zsbVar;
        if (this.s == null) {
            return;
        }
        dtb B0 = etb.B0();
        ctb i2 = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.S(2);
            this.s.S(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (gl.P1()) {
            i = 18;
        } else {
            i = 16;
        }
        dtb B02 = etb.B0();
        if (wja.S0 == i && wja.U0 == 17 && B02.T && B02.Z == etb.n && (i2 == null || (zsbVar = i2.y) == null || "d".equals(zsbVar.c))) {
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
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.d6));
        hashSet.add(Integer.valueOf(etb.jd));
        hashSet.add(Integer.valueOf(etb.Db));
        hashSet.add(Integer.valueOf(etb.Cb));
        hashSet.add(Integer.valueOf(etb.Bb));
        hashSet.add(Integer.valueOf(etb.Ab));
        hashSet.add(Integer.valueOf(etb.Wc));
        hashSet.add(Integer.valueOf(etb.ta));
        hashSet.add(Integer.valueOf(etb.tb));
        hashSet.add(Integer.valueOf(etb.sb));
        hashSet.add(Integer.valueOf(etb.wb));
        hashSet.add(Integer.valueOf(etb.vb));
        hashSet.add(Integer.valueOf(etb.ub));
        hashSet.add(Integer.valueOf(etb.rb));
        hashSet.add(Integer.valueOf(etb.Uc));
        hashSet.add(Integer.valueOf(etb.ra));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.Kj));
        hashSet.add(Integer.valueOf(etb.Mj));
        hashSet.add(Integer.valueOf(etb.Di));
        hashSet.add(Integer.valueOf(etb.m6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !etb.i1();
        this.simpleActionBar.setBackButtonImage(2131231246);
        lqa lqaVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            lqaVar.setTitle(ue6.M0(2131752851, "BrowseThemes"));
            rqa F = this.simpleActionBar.F();
            t69 t69Var = new t69(2131624236, gl.M(28.0f), gl.M(28.0f), true, null);
            this.U0 = t69Var;
            if (this.W0) {
                t69Var.H(t69Var.e[0] - 1);
            } else {
                t69Var.H(0);
            }
            t69 t69Var2 = this.U0;
            t69Var2.h = true;
            F.getClass();
            this.s = F.b(5, 0, null, t69Var2, gl.M(48.0f), null);
        } else if (b == 0) {
            lqaVar.setTitle(ue6.M0(2131752167, "ChatSettings"));
            sqa a = this.simpleActionBar.F().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(ue6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232371, ue6.M0(2131745141, "ShareTheme"));
            this.s.e(3, 2131232124, ue6.M0(2131751176, "EditThemeColors"));
            this.s.e(1, 2131232278, ue6.M0(2131751666, "CreateNewThemeMenu"));
            this.s.e(4, 2131232349, ue6.M0(2131743788, "ThemeResetToDefaults"));
            if (getMessagesController().c5 == null) {
                getMessagesController().R0(new lm9(this, (byte) 20));
            }
        } else {
            lqaVar.setTitle(ue6.M0(2131753769, null));
        }
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new otb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new a86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((fd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, vxe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u1a(this, context, (byte) 10));
        if (b == 0) {
            fd3 fd3Var = new fd3();
            fd3Var.n(350L);
            fd3Var.o(q53.h);
            fd3Var.C = false;
            fd3Var.m = false;
            this.b.setItemAnimator(fd3Var);
        }
        if (this.V0) {
            F0(false);
            this.V0 = false;
            this.b.z0(this.a.e.L0 - 1);
            gl.e3(new mtb(this, (byte) 0), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        hd hdVar;
        TLRPC.TL_theme tL_theme;
        int i5;
        int i6;
        if (i == or7.y4) {
            G0(null, true);
        } else if (i != or7.C4 && i != or7.l4) {
            if (i == or7.U5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == or7.t4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.r0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == or7.r4) {
                F0(true);
            } else {
                if (i == or7.L2) {
                    dtb dtbVar = (dtb) objArr[0];
                    ctb ctbVar = (ctb) objArr[1];
                    if (dtbVar == this.h && ctbVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().N2);
                        sb.append("/addtheme/");
                        if (ctbVar != null) {
                            tL_theme = ctbVar.r;
                        } else {
                            tL_theme = dtbVar.G;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new jja(getParentActivity(), null, sb2, false, sb2, false, null));
                        hd hdVar2 = this.r;
                        if (hdVar2 != null) {
                            hdVar2.dismiss();
                        }
                    }
                } else if (i == or7.M2) {
                    dtb dtbVar2 = (dtb) objArr[0];
                    ctb ctbVar2 = (ctb) objArr[1];
                    if (dtbVar2 == this.h && ctbVar2 == this.n && (hdVar = this.r) == null) {
                        hdVar.dismiss();
                    }
                } else if (i == or7.v4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (dtb) objArr[0];
                        this.n = (ctb) objArr[1];
                        hd hdVar3 = new hd(3, null, getParentActivity());
                        this.r = hdVar3;
                        hdVar3.j0 = true;
                        showDialog(hdVar3, new te8(this, (byte) 12));
                    }
                } else if (i == or7.w4) {
                    E0();
                    if (this.f == 3) {
                        boolean i1 = etb.i1();
                        boolean z = !i1;
                        if (this.W0 != z) {
                            this.W0 = z;
                            t69 t69Var = this.U0;
                            if (!i1) {
                                i4 = t69Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            t69Var.K(i4);
                            this.s.getIconView().d();
                        }
                        if (this.q0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof ge3) {
                                    ((ge3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == or7.X4) {
                    int i8 = this.q0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == or7.U3 || i == or7.R3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            ub9 ub9Var = this.b;
            if (ub9Var != null) {
                ub9Var.l1();
            }
            E0();
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 16, new Class[]{vrb.class, bqb.class, li5.class, oz0.class, fwb.class, vtb.class, ptb.class, stb.class, at7.class, org.telegram.ui.Cells.f.class, utb.class, xpb.class, u78.class, olb.class, ge3.class, nr.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        arrayList.add(new eub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.s8));
        int i = etb.q6;
        arrayList.add(new eub(this.b, 0, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.b, 0, new Class[]{xpb.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, i));
        int i2 = etb.M6;
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        int i3 = etb.N6;
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i3));
        arrayList.add(new eub(this.b, 0, new Class[]{stb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.g7));
        arrayList.add(new eub(this.b, 0, new Class[]{stb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.h7));
        arrayList.add(new eub(this.b, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.b, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i3));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Vc));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ld));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Rb));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Nd));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Tb));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Pd));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ub));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Rd));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Wb));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.ee));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.jc));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.fe));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.ec));
        int i4 = etb.H6;
        arrayList.add(new eub(this.b, 0, new Class[]{nr.class}, (Paint) null, (Drawable[]) null, (dub) null, i4));
        int i5 = etb.I6;
        arrayList.add(new eub(this.b, 0, new Class[]{nr.class}, (Paint) null, (Drawable[]) null, (dub) null, i5));
        arrayList.addAll(w4f.a(new e10(this, (byte) 21), i4, etb.G6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        or7.e().b(this, or7.y4);
        or7.e().b(this, or7.C4);
        or7.e().b(this, or7.r4);
        or7.e().b(this, or7.t4);
        or7.e().b(this, or7.l4);
        or7.e().b(this, or7.v4);
        or7.e().b(this, or7.w4);
        or7.e().b(this, or7.X4);
        getNotificationCenter().b(this, or7.R3);
        getNotificationCenter().b(this, or7.U3);
        getNotificationCenter().b(this, or7.L2);
        getNotificationCenter().b(this, or7.M2);
        getNotificationCenter().b(this, or7.U5);
        if (this.f == 0) {
            etb.k1(this.currentAccount, true);
            etb.F(true);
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
        or7.e().n(this, or7.y4);
        or7.e().n(this, or7.C4);
        or7.e().n(this, or7.r4);
        or7.e().n(this, or7.t4);
        or7.e().n(this, or7.l4);
        or7.e().n(this, or7.v4);
        or7.e().n(this, or7.w4);
        or7.e().n(this, or7.X4);
        getNotificationCenter().n(this, or7.R3);
        getNotificationCenter().n(this, or7.U3);
        getNotificationCenter().n(this, or7.L2);
        getNotificationCenter().n(this, or7.M2);
        getNotificationCenter().n(this, or7.U5);
        etb.u1();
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
            gl.W2(getParentActivity(), this.classGuid);
            gl.h3(getParentActivity(), this.classGuid);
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
        String M0 = ue6.M0(2131748001, "NewTheme");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131751668, "CreateNewThemeAlert");
        alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
        alertDialog$Builder.j(ue6.M0(2131751660, "CreateTheme"), new ntb(this, (byte) 1));
        showDialog(hdVar);
    }

    public final void w0() {
        boolean z;
        dtb B0 = etb.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new uvb(B0, false, 1, z, z2));
    }

    public final void y0(pdb pdbVar) {
        Activity parentActivity = getParentActivity();
        H0(this.currentAccount, getResourceProvider(), new zv9(this, pdbVar, (byte) 18), parentActivity);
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
            SharedPreferences e1 = fg7.e1();
            boolean z4 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            wja.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            r88 r88Var = new r88();
            r88Var.I = this;
            presentFragment(r88Var);
        } else if (i == this.H) {
            SharedPreferences e12 = fg7.e1();
            boolean z6 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(z7);
            }
        } else if (i == this.F) {
            wja.o0 = !wja.o0;
            SharedPreferences.Editor edit3 = fg7.e1().edit();
            edit3.putBoolean("raise_to_speak", wja.o0);
            edit3.apply();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(wja.o0);
            }
        } else if (i == this.G) {
            wja.q0 = !wja.q0;
            SharedPreferences.Editor edit4 = fg7.e1().edit();
            edit4.putBoolean("next_media_on_tap", wja.q0);
            edit4.apply();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(wja.q0);
            }
        } else if (i == this.raiseToListenRow) {
            wja.p0 = !wja.p0;
            SharedPreferences.Editor edit5 = fg7.e1().edit();
            edit5.putBoolean("raise_to_listen", wja.p0);
            edit5.apply();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(wja.p0);
            }
            if (!wja.p0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof bqb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((bqb) childAt).setChecked(false);
                        }
                    }
                }
            }
            F0(false);
        } else if (i == this.pauseOnRecordRow) {
            wja.B0 = !wja.B0;
            SharedPreferences.Editor edit6 = fg7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", wja.B0);
            edit6.apply();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(wja.B0);
            }
        } else if (i == this.pauseOnMediaRow) {
            wja.C0 = !wja.C0;
            SharedPreferences.Editor edit7 = fg7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", wja.C0);
            edit7.apply();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(wja.C0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.L) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout i5 = nm9.i(context, 1);
                    CharSequence[] charSequenceArr = {ue6.M0(2131751323, "DistanceUnitsAutomatic"), ue6.M0(2131751322, "DistanceUnitsKilometers"), ue6.M0(2131751321, "DistanceUnitsMiles")};
                    final int i6 = 0;
                    while (i6 < 3) {
                        b79 b79Var = new b79(getParentActivity(), null);
                        float f3 = f2;
                        b79Var.setPadding(gl.M(f2), 0, gl.M(f3), 0);
                        b79Var.a(etb.w0(null, etb.g7, false), etb.w0(null, etb.E5, false));
                        CharSequence charSequence = charSequenceArr[i6];
                        if (i6 == wja.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        b79Var.b(charSequence, z3);
                        int i7 = etb.i6;
                        rf0 f0 = etb.f0(etb.w0(null, i7, false), 2, -1);
                        ytb M = cub.M(i7);
                        b79Var.setBackground(f0);
                        cub.j(b79Var, f0, null, M, null);
                        i5.addView(b79Var);
                        b79Var.setOnClickListener(new View.OnClickListener(this) {
                            public final ThemeActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r4;
                                AtomicReference atomicReference2 = atomicReference;
                                int i8 = i6;
                                ThemeActivity themeActivity = this.b;
                                themeActivity.getClass();
                                switch (b) {
                                    case 0:
                                        wja.o1 = i8;
                                        SharedPreferences.Editor edit8 = fg7.e1().edit();
                                        edit8.putInt("distanceSystemType", wja.o1);
                                        edit8.apply();
                                        ue6.g0 = null;
                                        themeActivity.Q0 = true;
                                        zc9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        wja.m0 = i8;
                                        SharedPreferences.Editor edit9 = fg7.e1().edit();
                                        edit9.putInt("searchEngineType", wja.m0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        zc9 L2 = themeActivity.b.L(themeActivity.M);
                                        if (L2 != null) {
                                            themeActivity.a.t(L2, themeActivity.M);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                }
                            }
                        });
                        i6++;
                        f2 = f3;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.a.S = ue6.M0(2131751320, "DistanceUnitsTitle");
                    alertDialog$Builder.n(i5);
                    alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
                    hd hdVar = alertDialog$Builder.a;
                    atomicReference.set(hdVar);
                    showDialog(hdVar);
                }
            } else if (i == this.M) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout i8 = nm9.i(context, 1);
                    ArrayList b = w0a.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i9 = 0; i9 < size; i9++) {
                        charSequenceArr2[i9] = ((w0a) b.get(i9)).a;
                        b79 b79Var2 = new b79(getParentActivity(), null);
                        b79Var2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        b79Var2.a(etb.w0(null, etb.g7, false), etb.w0(null, etb.E5, false));
                        CharSequence charSequence2 = charSequenceArr2[i9];
                        if (i9 == wja.m0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        b79Var2.b(charSequence2, z2);
                        int i10 = etb.i6;
                        rf0 f02 = etb.f0(etb.w0(null, i10, false), 2, -1);
                        ytb M2 = cub.M(i10);
                        b79Var2.setBackground(f02);
                        cub.j(b79Var2, f02, null, M2, null);
                        i8.addView(b79Var2);
                        b79Var2.setOnClickListener(new View.OnClickListener(this) {
                            public final ThemeActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b2 = r4;
                                AtomicReference atomicReference22 = atomicReference2;
                                int i82 = i9;
                                ThemeActivity themeActivity = this.b;
                                themeActivity.getClass();
                                switch (b2) {
                                    case 0:
                                        wja.o1 = i82;
                                        SharedPreferences.Editor edit8 = fg7.e1().edit();
                                        edit8.putInt("distanceSystemType", wja.o1);
                                        edit8.apply();
                                        ue6.g0 = null;
                                        themeActivity.Q0 = true;
                                        zc9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        wja.m0 = i82;
                                        SharedPreferences.Editor edit9 = fg7.e1().edit();
                                        edit9.putInt("searchEngineType", wja.m0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        zc9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder2.a.S = ue6.M0(2131745514, null);
                    alertDialog$Builder2.n(i8);
                    alertDialog$Builder2.g(ue6.M0(2131752562, "Cancel"), null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(hdVar2);
                    showDialog(hdVar2);
                }
            } else if (i == this.N) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout i11 = nm9.i(context, 1);
                    b79 b79Var3 = new b79(getParentActivity(), null);
                    b79Var3.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                    int i12 = etb.g7;
                    int w0 = etb.w0(null, i12, false);
                    int i13 = etb.E5;
                    b79Var3.a(w0, etb.w0(null, i13, false));
                    b79Var3.b(ue6.M0(2131748181, null), !wja.r0);
                    int i14 = etb.i6;
                    rf0 f03 = etb.f0(etb.w0(null, i14, false), 2, -1);
                    ytb M3 = cub.M(i14);
                    b79Var3.setBackground(f03);
                    cub.j(b79Var3, f03, null, M3, null);
                    i11.addView(b79Var3);
                    b79Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    wja.r0 = false;
                                    wja.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    zc9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    k1f.c(2131624123, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new zv9(themeActivity, atomicReference4, (byte) 17));
                                    wja.r0 = true;
                                    wja.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    zc9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    b79 b79Var4 = new b79(getParentActivity(), null);
                    b79Var4.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                    b79Var4.a(etb.w0(null, i12, false), etb.w0(null, i13, false));
                    String M03 = ue6.M0(2131748178, null);
                    String M04 = ue6.M0(2131748179, null);
                    boolean z8 = wja.r0;
                    b79Var4.a.setText(M03);
                    TextView textView = b79Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    b79Var4.c.a(z8, false);
                    rf0 f04 = etb.f0(etb.w0(null, i14, false), 2, -1);
                    ytb M4 = cub.M(i14);
                    b79Var4.setBackground(f04);
                    cub.j(b79Var4, f04, null, M4, null);
                    i11.addView(b79Var4);
                    b79Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    wja.r0 = false;
                                    wja.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    zc9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    k1f.c(2131624123, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new zv9(themeActivity, atomicReference4, (byte) 17));
                                    wja.r0 = true;
                                    wja.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    zc9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.S = ue6.M0(2131748182, null);
                    alertDialog$Builder3.n(i11);
                    alertDialog$Builder3.g(ue6.M0(2131752562, "Cancel"), null);
                    hd hdVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(hdVar3);
                    showDialog(hdVar3);
                }
            } else if (i == this.E) {
                wja.u0 = !wja.u0;
                SharedPreferences.Editor edit8 = fg7.e1().edit();
                edit8.putBoolean("direct_share", wja.u0);
                edit8.apply();
                npa.n(org.telegram.messenger.a.b);
                nv6.d0(dgc.t0).o();
                if (view instanceof bqb) {
                    ((bqb) view).setChecked(wja.u0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().g5()) {
                    pdb pdbVar = new pdb(this, view, (byte) 12);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.S = ue6.M0(2131751770, null);
                    alertDialog$Builder4.a.U = ue6.M0(2131751771, null);
                    alertDialog$Builder4.j(ue6.M0(2131751774, null), new u1a(this, pdbVar, (byte) 9));
                    alertDialog$Builder4.g(ue6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().S4(false);
                if (view instanceof bqb) {
                    ((bqb) view).setChecked(getMessagesController().g5());
                }
            } else if (i != this.Q) {
                if (i == this.R) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.S = ue6.M0(2131745006, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{ue6.M0(2131751557, "Default"), ue6.M0(2131745002, "SortFirstName"), ue6.M0(2131745001, "SortLastName")}, new wv3(this, i, (byte) 2));
                        alertDialog$Builder5.g(ue6.M0(2131752562, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.t0) {
                    boolean z9 = wja.a;
                    if (!mb6.e(256)) {
                        d = mb6.d(true) | 256;
                    } else {
                        d = mb6.d(true) & (-257);
                    }
                    mb6.i = d;
                    mb6.k();
                    if (view instanceof bqb) {
                        ((bqb) view).setChecked(wja.f());
                    }
                } else if (i == this.nightThemeRow) {
                    if ((ue6.a0 && f <= gl.M(76.0f)) || (!ue6.a0 && f >= view.getMeasuredWidth() - gl.M(76.0f))) {
                        at7 at7Var = (at7) view;
                        if (etb.o == 0) {
                            etb.o = 2;
                            at7Var.setChecked(true);
                        } else {
                            etb.o = 0;
                            at7Var.setChecked(false);
                        }
                        etb.u1();
                        etb.E(true);
                        if (etb.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = etb.A0();
                        } else {
                            M0 = ue6.M0(2131753768, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i15 = etb.o;
                            if (i15 == 1) {
                                M02 = ue6.M0(2131753772, "AutoNightScheduled");
                            } else if (i15 == 3) {
                                M02 = ue6.M0(2131753771, "AutoNightSystemDefault");
                            } else {
                                M02 = ue6.M0(2131753781, "AutoNightAdaptive");
                            }
                            M0 = rw6.o(M02, " ", M0);
                        }
                        at7Var.b(ue6.M0(2131753769, "AutoNightTheme"), M0, 2131231850, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((ue6.a0 && f <= gl.M(76.0f)) || (!ue6.a0 && f >= view.getMeasuredWidth() - gl.M(76.0f))) {
                        at7 at7Var2 = (at7) view;
                        fg7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.I5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        at7Var2.setChecked(getMessagesController().S2());
                        return;
                    }
                    presentFragment(new b3d(null));
                } else if (i == this.S) {
                    if (etb.o != 0) {
                        etb.o = 0;
                        F0(true);
                        etb.E(false);
                    }
                } else if (i == this.T) {
                    if (etb.o != 1) {
                        etb.o = 1;
                        if (etb.p) {
                            G0(null, true);
                        }
                        F0(true);
                        etb.E(false);
                    }
                } else if (i == this.U) {
                    if (etb.o != 2) {
                        etb.o = 2;
                        F0(true);
                        etb.E(false);
                    }
                } else if (i == this.V) {
                    if (etb.o != 3) {
                        etb.o = 3;
                        F0(true);
                        etb.E(false);
                    }
                } else if (i == this.Y) {
                    boolean z10 = !etb.p;
                    etb.p = z10;
                    ((bqb) view).setChecked(z10);
                    F0(true);
                    if (etb.p) {
                        G0(null, true);
                    }
                    etb.E(false);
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
                        presentFragment(new vta());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new ub6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.b0) {
                        i2 = etb.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = etb.s;
                        i3 = i2 / 60;
                    }
                    int i16 = i2 - (i3 * 60);
                    final vrb vrbVar = (vrb) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                            int i19 = (i17 * 60) + i18;
                            int i20 = ThemeActivity.this.b0;
                            int i21 = i;
                            vrb vrbVar2 = vrbVar;
                            if (i21 == i20) {
                                etb.r = i19;
                                vrbVar2.c(ue6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                                return;
                            }
                            etb.s = i19;
                            vrbVar2.c(ue6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        }
                    }, i3, i16, true));
                }
            }
        }
    }
}
