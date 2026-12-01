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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements gr7 {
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
    public o69 U0;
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
    public qb9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public otb c;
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
    public ysb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public xsb n;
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
    public oqa s;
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
        public ysb d;
        public xsb e;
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
        E0(true);
    }

    public static void G0(final int i, final vsb vsbVar, final phc phcVar, final Context context) {
        final fg7 s1 = fg7.s1(i);
        final String str = s1.l4.Y2.f;
        String str2 = s1.l4.Z2.f;
        final int f = s1.l4.O0.f();
        if (!TextUtils.isEmpty(str) && s1.l4.l.f) {
            yx0 h = jm9.h(1, vsbVar, context, false);
            LinearLayout i2 = jm9.i(context, 1);
            i2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
            h.N = i2;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = gl.M(80.0f);
            int i3 = zsb.Fi;
            ShapeDrawable K = zsb.K(M, zsb.v0(i3, vsbVar));
            ttb M2 = xtb.M(i3);
            frameLayout.setBackground(K);
            xtb.j(frameLayout, K, M2, null, vsbVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231188);
            frameLayout.addView(imageView, rxe.e(50, 50, 17));
            i2.addView(frameLayout, rxe.t(80, 80, 1, 0, 20, 0, 8));
            int i4 = zsb.j5;
            TextView b = r5f.b(context, 20.0f, i4, true, vsbVar);
            b.setText(ue6.M0(2131754292, null));
            b.setGravity(17);
            i2.addView(b, rxe.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = r5f.b(context, 14.0f, i4, false, vsbVar);
            b2.setText(gl.T2(ue6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            i2.addView(b2, rxe.t(-1, -2, 7, 24, 0, 24, 0));
            final o51 o51Var = new o51(vsbVar, context, true);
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
                    final vsb vsbVar2 = vsbVar;
                    final int i6 = f;
                    final phc phcVar2 = phcVar;
                    final yx0[] yx0VarArr = r9;
                    g1f.c(2131624119, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new phc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final o51 o51Var3 = o51.this;
                            if (!booleanValue) {
                                o51Var3.setLoading(false);
                                return;
                            }
                            final fg7 fg7Var2 = fg7Var;
                            kgc a2 = fg7Var2.a2();
                            final int i7 = i5;
                            final Context context3 = context2;
                            final vsb vsbVar3 = vsbVar2;
                            final int i8 = i6;
                            final phc phcVar3 = phcVar2;
                            final yx0[] yx0VarArr2 = yx0VarArr;
                            a2.a(str3, null, new phc() {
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
                                    u4d b3 = u4d.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                    final ix0 ix0Var = new ix0(context3, vsbVar3);
                                    final int i9 = i8;
                                    final phc phcVar4 = phcVar3;
                                    ?? r6 = new mhc() {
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
                                            phcVar4.a(Boolean.valueOf(booleanValue2));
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
            i2.addView(o51Var, rxe.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final yx0[] yx0VarArr = {h};
            h.G();
            return;
        }
        phcVar.a(Boolean.TRUE);
    }

    public static int b0(ThemeActivity themeActivity) {
        return themeActivity.bubbleRadiusRow;
    }

    public static int l0(ThemeActivity themeActivity) {
        return themeActivity.textSizeRow;
    }

    public static String w0() {
        int i = zsb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = zsb.t;
        int i4 = i3 / 60;
        return ue6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final void A0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        boolean z;
        qb9 qb9Var = this.b;
        if (qb9Var != null && qb9Var.H && (f0Var = this.a) != null) {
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
                E0(true);
            }
        }
    }

    public final boolean B0(int i, boolean z) {
        if (i == sja.U0) {
            return false;
        }
        sja.U0 = i;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putInt("bubbleRadius", sja.U0);
        edit.commit();
        vc9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof qtb) {
                qtb qtbVar = (qtb) view;
                yc2[] cells = qtbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                qtbVar.invalidate();
            }
        }
        vc9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof ktb) {
                ktb ktbVar = (ktb) view2;
                if (z) {
                    ktbVar.requestLayout();
                } else {
                    ktbVar.invalidate();
                }
            }
        }
        D0();
        return true;
    }

    public final boolean C0(int i) {
        if (i != sja.S0) {
            sja.S0 = i;
            sja.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", sja.S0);
                edit.commit();
                zsb.P();
                vc9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof qtb) {
                        yc2[] cells = ((qtb) view).a.getCells();
                        for (int i2 = 0; i2 < cells.length; i2++) {
                            cells[i2].getMessageObject().S1 = false;
                            cells[i2].requestLayout();
                        }
                    }
                }
                D0();
                return true;
            }
        }
        return false;
    }

    public final void D0() {
        int i;
        usb usbVar;
        if (this.s == null) {
            return;
        }
        ysb B0 = zsb.B0();
        xsb i2 = B0.i(false);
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
        ysb B02 = zsb.B0();
        if (sja.S0 == i && sja.U0 == 17 && B02.T && B02.Z == zsb.n && (i2 == null || (usbVar = i2.y) == null || "d".equals(usbVar.c))) {
            this.s.u(4);
        } else {
            this.s.S(4);
        }
    }

    public final void E0(boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.E0(boolean):void");
    }

    public final void F0(android.location.Location r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.F0(android.location.Location, boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.d6));
        hashSet.add(Integer.valueOf(zsb.jd));
        hashSet.add(Integer.valueOf(zsb.Db));
        hashSet.add(Integer.valueOf(zsb.Cb));
        hashSet.add(Integer.valueOf(zsb.Bb));
        hashSet.add(Integer.valueOf(zsb.Ab));
        hashSet.add(Integer.valueOf(zsb.Wc));
        hashSet.add(Integer.valueOf(zsb.ta));
        hashSet.add(Integer.valueOf(zsb.tb));
        hashSet.add(Integer.valueOf(zsb.sb));
        hashSet.add(Integer.valueOf(zsb.wb));
        hashSet.add(Integer.valueOf(zsb.vb));
        hashSet.add(Integer.valueOf(zsb.ub));
        hashSet.add(Integer.valueOf(zsb.rb));
        hashSet.add(Integer.valueOf(zsb.Uc));
        hashSet.add(Integer.valueOf(zsb.ra));
        hashSet.add(Integer.valueOf(zsb.z6));
        hashSet.add(Integer.valueOf(zsb.Kj));
        hashSet.add(Integer.valueOf(zsb.Mj));
        hashSet.add(Integer.valueOf(zsb.Di));
        hashSet.add(Integer.valueOf(zsb.m6));
        hashSet.add(Integer.valueOf(zsb.L6));
        hashSet.add(Integer.valueOf(zsb.I6));
        hashSet.add(Integer.valueOf(zsb.B6));
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
        hashSet.add(Integer.valueOf(zsb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !zsb.i1();
        this.simpleActionBar.setBackButtonImage(2131231246);
        hqa hqaVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            hqaVar.setTitle(ue6.M0(2131752851, "BrowseThemes"));
            nqa F = this.simpleActionBar.F();
            o69 o69Var = new o69(2131624236, gl.M(28.0f), gl.M(28.0f), true, null);
            this.U0 = o69Var;
            if (this.W0) {
                o69Var.H(o69Var.e[0] - 1);
            } else {
                o69Var.H(0);
            }
            o69 o69Var2 = this.U0;
            o69Var2.h = true;
            F.getClass();
            this.s = F.b(5, 0, null, o69Var2, gl.M(48.0f), null);
        } else if (b == 0) {
            hqaVar.setTitle(ue6.M0(2131752167, "ChatSettings"));
            oqa a = this.simpleActionBar.F().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(ue6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232371, ue6.M0(2131745146, "ShareTheme"));
            this.s.e(3, 2131232124, ue6.M0(2131751176, "EditThemeColors"));
            this.s.e(1, 2131232278, ue6.M0(2131751666, "CreateNewThemeMenu"));
            this.s.e(4, 2131232349, ue6.M0(2131743793, "ThemeResetToDefaults"));
            if (getMessagesController().c5 == null) {
                getMessagesController().R0(new hm9(this, (byte) 20));
            }
        } else {
            hqaVar.setTitle(ue6.M0(2131753769, null));
        }
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new jtb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        qb9 qb9Var = new qb9(context, null);
        this.b = qb9Var;
        qb9Var.x1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new a86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((fd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, rxe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new q1a(this, context, (byte) 10));
        if (b == 0) {
            fd3 fd3Var = new fd3();
            fd3Var.n(350L);
            fd3Var.o(q53.h);
            fd3Var.C = false;
            fd3Var.m = false;
            this.b.setItemAnimator(fd3Var);
        }
        if (this.V0) {
            E0(false);
            this.V0 = false;
            this.b.z0(this.a.e.L0 - 1);
            gl.e3(new htb(this, (byte) 0), 200L);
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
        if (i == kr7.y4) {
            F0(null, true);
        } else if (i != kr7.C4 && i != kr7.l4) {
            if (i == kr7.U5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == kr7.t4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.r0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == kr7.r4) {
                E0(true);
            } else {
                if (i == kr7.L2) {
                    ysb ysbVar = (ysb) objArr[0];
                    xsb xsbVar = (xsb) objArr[1];
                    if (ysbVar == this.h && xsbVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().N2);
                        sb.append("/addtheme/");
                        if (xsbVar != null) {
                            tL_theme = xsbVar.r;
                        } else {
                            tL_theme = ysbVar.G;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new fja(getParentActivity(), null, sb2, false, sb2, false, null));
                        hd hdVar2 = this.r;
                        if (hdVar2 != null) {
                            hdVar2.dismiss();
                        }
                    }
                } else if (i == kr7.M2) {
                    ysb ysbVar2 = (ysb) objArr[0];
                    xsb xsbVar2 = (xsb) objArr[1];
                    if (ysbVar2 == this.h && xsbVar2 == this.n && (hdVar = this.r) == null) {
                        hdVar.dismiss();
                    }
                } else if (i == kr7.v4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (ysb) objArr[0];
                        this.n = (xsb) objArr[1];
                        hd hdVar3 = new hd(3, null, getParentActivity());
                        this.r = hdVar3;
                        hdVar3.j0 = true;
                        showDialog(hdVar3, new pe8(this, (byte) 12));
                    }
                } else if (i == kr7.w4) {
                    D0();
                    if (this.f == 3) {
                        boolean i1 = zsb.i1();
                        boolean z = !i1;
                        if (this.W0 != z) {
                            this.W0 = z;
                            o69 o69Var = this.U0;
                            if (!i1) {
                                i4 = o69Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            o69Var.K(i4);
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
                } else if (i == kr7.X4) {
                    int i8 = this.q0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == kr7.U3 || i == kr7.R3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            qb9 qb9Var = this.b;
            if (qb9Var != null) {
                qb9Var.l1();
            }
            D0();
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ztb(this.b, 16, new Class[]{qrb.class, wpb.class, li5.class, oz0.class, awb.class, qtb.class, ktb.class, ntb.class, ws7.class, org.telegram.ui.Cells.f.class, ptb.class, spb.class, q78.class, klb.class, ge3.class, nr.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.d6));
        arrayList.add(new ztb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.s8));
        int i = zsb.q6;
        arrayList.add(new ztb(this.b, 0, new Class[]{spb.class}, new String[]{"textView"}, (Drawable[]) null, (ytb) null, i));
        arrayList.add(new ztb(this.b, 0, new Class[]{spb.class}, new String[]{"imageView"}, (Drawable[]) null, (ytb) null, i));
        int i2 = zsb.M6;
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i2));
        int i3 = zsb.N6;
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i3));
        arrayList.add(new ztb(this.b, 0, new Class[]{ntb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.g7));
        arrayList.add(new ztb(this.b, 0, new Class[]{ntb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.h7));
        arrayList.add(new ztb(this.b, 0, new Class[]{ws7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i2));
        arrayList.add(new ztb(this.b, 0, new Class[]{ws7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i3));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Vc));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Ld));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Rb));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Nd));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Tb));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Pd));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Ub));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Rd));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Wb));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.ee));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.jc));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.fe));
        arrayList.add(new ztb(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.ec));
        int i4 = zsb.H6;
        arrayList.add(new ztb(this.b, 0, new Class[]{nr.class}, (Paint) null, (Drawable[]) null, (ytb) null, i4));
        int i5 = zsb.I6;
        arrayList.add(new ztb(this.b, 0, new Class[]{nr.class}, (Paint) null, (Drawable[]) null, (ytb) null, i5));
        arrayList.addAll(s4f.a(new e10(this, (byte) 21), i4, zsb.G6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        kr7.e().b(this, kr7.y4);
        kr7.e().b(this, kr7.C4);
        kr7.e().b(this, kr7.r4);
        kr7.e().b(this, kr7.t4);
        kr7.e().b(this, kr7.l4);
        kr7.e().b(this, kr7.v4);
        kr7.e().b(this, kr7.w4);
        kr7.e().b(this, kr7.X4);
        getNotificationCenter().b(this, kr7.R3);
        getNotificationCenter().b(this, kr7.U3);
        getNotificationCenter().b(this, kr7.L2);
        getNotificationCenter().b(this, kr7.M2);
        getNotificationCenter().b(this, kr7.U5);
        if (this.f == 0) {
            zsb.k1(this.currentAccount, true);
            zsb.F(true);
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
        kr7.e().n(this, kr7.y4);
        kr7.e().n(this, kr7.C4);
        kr7.e().n(this, kr7.r4);
        kr7.e().n(this, kr7.t4);
        kr7.e().n(this, kr7.l4);
        kr7.e().n(this, kr7.v4);
        kr7.e().n(this, kr7.w4);
        kr7.e().n(this, kr7.X4);
        getNotificationCenter().n(this, kr7.R3);
        getNotificationCenter().n(this, kr7.U3);
        getNotificationCenter().n(this, kr7.L2);
        getNotificationCenter().n(this, kr7.M2);
        getNotificationCenter().n(this, kr7.U5);
        zsb.u1();
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.a != null) {
            E0(true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            gl.W2(getParentActivity(), this.classGuid);
            gl.h3(getParentActivity(), this.classGuid);
        }
    }

    public final void u0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ue6.M0(2131748004, "NewTheme");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131751668, "CreateNewThemeAlert");
        alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
        alertDialog$Builder.j(ue6.M0(2131751660, "CreateTheme"), new itb(this, (byte) 1));
        showDialog(hdVar);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        boolean z;
        ysb B0 = zsb.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new pvb(B0, false, 1, z, z2));
    }

    public final void x0(pdb pdbVar) {
        Activity parentActivity = getParentActivity();
        G0(this.currentAccount, getResourceProvider(), new vv9(this, pdbVar, (byte) 18), parentActivity);
    }

    public final void y0(Context context, View view, final int i, float f) {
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
            sja.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof wpb) {
                ((wpb) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            n88 n88Var = new n88();
            n88Var.I = this;
            presentFragment(n88Var);
        } else if (i == this.H) {
            SharedPreferences e12 = fg7.e1();
            boolean z6 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof wpb) {
                ((wpb) view).setChecked(z7);
            }
        } else if (i == this.F) {
            sja.o0 = !sja.o0;
            SharedPreferences.Editor edit3 = fg7.e1().edit();
            edit3.putBoolean("raise_to_speak", sja.o0);
            edit3.apply();
            if (view instanceof wpb) {
                ((wpb) view).setChecked(sja.o0);
            }
        } else if (i == this.G) {
            sja.q0 = !sja.q0;
            SharedPreferences.Editor edit4 = fg7.e1().edit();
            edit4.putBoolean("next_media_on_tap", sja.q0);
            edit4.apply();
            if (view instanceof wpb) {
                ((wpb) view).setChecked(sja.q0);
            }
        } else if (i == this.raiseToListenRow) {
            sja.p0 = !sja.p0;
            SharedPreferences.Editor edit5 = fg7.e1().edit();
            edit5.putBoolean("raise_to_listen", sja.p0);
            edit5.apply();
            if (view instanceof wpb) {
                ((wpb) view).setChecked(sja.p0);
            }
            if (!sja.p0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof wpb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((wpb) childAt).setChecked(false);
                        }
                    }
                }
            }
            E0(false);
        } else if (i == this.pauseOnRecordRow) {
            sja.B0 = !sja.B0;
            SharedPreferences.Editor edit6 = fg7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", sja.B0);
            edit6.apply();
            if (view instanceof wpb) {
                ((wpb) view).setChecked(sja.B0);
            }
        } else if (i == this.pauseOnMediaRow) {
            sja.C0 = !sja.C0;
            SharedPreferences.Editor edit7 = fg7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", sja.C0);
            edit7.apply();
            if (view instanceof wpb) {
                ((wpb) view).setChecked(sja.C0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.L) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout i5 = jm9.i(context, 1);
                    CharSequence[] charSequenceArr = {ue6.M0(2131751323, "DistanceUnitsAutomatic"), ue6.M0(2131751322, "DistanceUnitsKilometers"), ue6.M0(2131751321, "DistanceUnitsMiles")};
                    final int i6 = 0;
                    while (i6 < 3) {
                        w69 w69Var = new w69(getParentActivity(), null);
                        float f3 = f2;
                        w69Var.setPadding(gl.M(f2), 0, gl.M(f3), 0);
                        w69Var.a(zsb.w0(null, zsb.g7, false), zsb.w0(null, zsb.E5, false));
                        CharSequence charSequence = charSequenceArr[i6];
                        if (i6 == sja.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        w69Var.b(charSequence, z3);
                        int i7 = zsb.i6;
                        rf0 f0 = zsb.f0(zsb.w0(null, i7, false), 2, -1);
                        ttb M = xtb.M(i7);
                        w69Var.setBackground(f0);
                        xtb.j(w69Var, f0, null, M, null);
                        i5.addView(w69Var);
                        w69Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        sja.o1 = i8;
                                        SharedPreferences.Editor edit8 = fg7.e1().edit();
                                        edit8.putInt("distanceSystemType", sja.o1);
                                        edit8.apply();
                                        ue6.g0 = null;
                                        themeActivity.Q0 = true;
                                        vc9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        sja.m0 = i8;
                                        SharedPreferences.Editor edit9 = fg7.e1().edit();
                                        edit9.putInt("searchEngineType", sja.m0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        vc9 L2 = themeActivity.b.L(themeActivity.M);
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
                    LinearLayout i8 = jm9.i(context, 1);
                    ArrayList b = s0a.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i9 = 0; i9 < size; i9++) {
                        charSequenceArr2[i9] = ((s0a) b.get(i9)).a;
                        w69 w69Var2 = new w69(getParentActivity(), null);
                        w69Var2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        w69Var2.a(zsb.w0(null, zsb.g7, false), zsb.w0(null, zsb.E5, false));
                        CharSequence charSequence2 = charSequenceArr2[i9];
                        if (i9 == sja.m0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        w69Var2.b(charSequence2, z2);
                        int i10 = zsb.i6;
                        rf0 f02 = zsb.f0(zsb.w0(null, i10, false), 2, -1);
                        ttb M2 = xtb.M(i10);
                        w69Var2.setBackground(f02);
                        xtb.j(w69Var2, f02, null, M2, null);
                        i8.addView(w69Var2);
                        w69Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        sja.o1 = i82;
                                        SharedPreferences.Editor edit8 = fg7.e1().edit();
                                        edit8.putInt("distanceSystemType", sja.o1);
                                        edit8.apply();
                                        ue6.g0 = null;
                                        themeActivity.Q0 = true;
                                        vc9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        sja.m0 = i82;
                                        SharedPreferences.Editor edit9 = fg7.e1().edit();
                                        edit9.putInt("searchEngineType", sja.m0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        vc9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder2.a.S = ue6.M0(2131745519, null);
                    alertDialog$Builder2.n(i8);
                    alertDialog$Builder2.g(ue6.M0(2131752562, "Cancel"), null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(hdVar2);
                    showDialog(hdVar2);
                }
            } else if (i == this.N) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout i11 = jm9.i(context, 1);
                    w69 w69Var3 = new w69(getParentActivity(), null);
                    w69Var3.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                    int i12 = zsb.g7;
                    int w0 = zsb.w0(null, i12, false);
                    int i13 = zsb.E5;
                    w69Var3.a(w0, zsb.w0(null, i13, false));
                    w69Var3.b(ue6.M0(2131748184, null), !sja.r0);
                    int i14 = zsb.i6;
                    rf0 f03 = zsb.f0(zsb.w0(null, i14, false), 2, -1);
                    ttb M3 = xtb.M(i14);
                    w69Var3.setBackground(f03);
                    xtb.j(w69Var3, f03, null, M3, null);
                    i11.addView(w69Var3);
                    w69Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    sja.r0 = false;
                                    sja.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vc9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    g1f.c(2131624123, 2131747029, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new vv9(themeActivity, atomicReference4, (byte) 17));
                                    sja.r0 = true;
                                    sja.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vc9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    w69 w69Var4 = new w69(getParentActivity(), null);
                    w69Var4.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                    w69Var4.a(zsb.w0(null, i12, false), zsb.w0(null, i13, false));
                    String M03 = ue6.M0(2131748181, null);
                    String M04 = ue6.M0(2131748182, null);
                    boolean z8 = sja.r0;
                    w69Var4.a.setText(M03);
                    TextView textView = w69Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    w69Var4.c.a(z8, false);
                    rf0 f04 = zsb.f0(zsb.w0(null, i14, false), 2, -1);
                    ttb M4 = xtb.M(i14);
                    w69Var4.setBackground(f04);
                    xtb.j(w69Var4, f04, null, M4, null);
                    i11.addView(w69Var4);
                    w69Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    sja.r0 = false;
                                    sja.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vc9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    g1f.c(2131624123, 2131747029, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new vv9(themeActivity, atomicReference4, (byte) 17));
                                    sja.r0 = true;
                                    sja.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vc9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.S = ue6.M0(2131748185, null);
                    alertDialog$Builder3.n(i11);
                    alertDialog$Builder3.g(ue6.M0(2131752562, "Cancel"), null);
                    hd hdVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(hdVar3);
                    showDialog(hdVar3);
                }
            } else if (i == this.E) {
                sja.u0 = !sja.u0;
                SharedPreferences.Editor edit8 = fg7.e1().edit();
                edit8.putBoolean("direct_share", sja.u0);
                edit8.apply();
                jpa.n(org.telegram.messenger.a.b);
                nv6.d0(yfc.t0).o();
                if (view instanceof wpb) {
                    ((wpb) view).setChecked(sja.u0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().g5()) {
                    pdb pdbVar = new pdb(this, view, (byte) 11);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.S = ue6.M0(2131751770, null);
                    alertDialog$Builder4.a.U = ue6.M0(2131751771, null);
                    alertDialog$Builder4.j(ue6.M0(2131751774, null), new q1a(this, pdbVar, (byte) 9));
                    alertDialog$Builder4.g(ue6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().S4(false);
                if (view instanceof wpb) {
                    ((wpb) view).setChecked(getMessagesController().g5());
                }
            } else if (i != this.Q) {
                if (i == this.R) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.S = ue6.M0(2131745011, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{ue6.M0(2131751557, "Default"), ue6.M0(2131745007, "SortFirstName"), ue6.M0(2131745006, "SortLastName")}, new wv3(this, i, (byte) 2));
                        alertDialog$Builder5.g(ue6.M0(2131752562, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.t0) {
                    boolean z9 = sja.a;
                    if (!mb6.e(256)) {
                        d = mb6.d(true) | 256;
                    } else {
                        d = mb6.d(true) & (-257);
                    }
                    mb6.i = d;
                    mb6.k();
                    if (view instanceof wpb) {
                        ((wpb) view).setChecked(sja.f());
                    }
                } else if (i == this.nightThemeRow) {
                    if ((ue6.a0 && f <= gl.M(76.0f)) || (!ue6.a0 && f >= view.getMeasuredWidth() - gl.M(76.0f))) {
                        ws7 ws7Var = (ws7) view;
                        if (zsb.o == 0) {
                            zsb.o = 2;
                            ws7Var.setChecked(true);
                        } else {
                            zsb.o = 0;
                            ws7Var.setChecked(false);
                        }
                        zsb.u1();
                        zsb.E(true);
                        if (zsb.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = zsb.A0();
                        } else {
                            M0 = ue6.M0(2131753768, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i15 = zsb.o;
                            if (i15 == 1) {
                                M02 = ue6.M0(2131753772, "AutoNightScheduled");
                            } else if (i15 == 3) {
                                M02 = ue6.M0(2131753771, "AutoNightSystemDefault");
                            } else {
                                M02 = ue6.M0(2131753781, "AutoNightAdaptive");
                            }
                            M0 = rw6.o(M02, " ", M0);
                        }
                        ws7Var.b(ue6.M0(2131753769, "AutoNightTheme"), M0, 2131231850, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((ue6.a0 && f <= gl.M(76.0f)) || (!ue6.a0 && f >= view.getMeasuredWidth() - gl.M(76.0f))) {
                        ws7 ws7Var2 = (ws7) view;
                        fg7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.I5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        ws7Var2.setChecked(getMessagesController().S2());
                        return;
                    }
                    presentFragment(new x2d(null));
                } else if (i == this.S) {
                    if (zsb.o != 0) {
                        zsb.o = 0;
                        E0(true);
                        zsb.E(false);
                    }
                } else if (i == this.T) {
                    if (zsb.o != 1) {
                        zsb.o = 1;
                        if (zsb.p) {
                            F0(null, true);
                        }
                        E0(true);
                        zsb.E(false);
                    }
                } else if (i == this.U) {
                    if (zsb.o != 2) {
                        zsb.o = 2;
                        E0(true);
                        zsb.E(false);
                    }
                } else if (i == this.V) {
                    if (zsb.o != 3) {
                        zsb.o = 3;
                        E0(true);
                        zsb.E(false);
                    }
                } else if (i == this.Y) {
                    boolean z10 = !zsb.p;
                    zsb.p = z10;
                    ((wpb) view).setChecked(z10);
                    E0(true);
                    if (zsb.p) {
                        F0(null, true);
                    }
                    zsb.E(false);
                } else if (i != this.b0 && i != this.c0) {
                    if (i == this.Z) {
                        F0(null, true);
                    } else if (i == this.createNewThemeRow) {
                        u0();
                    } else if (i == this.z0) {
                        v0();
                    } else if (i == this.stickersRow) {
                        presentFragment(new StickersActivity(0, null));
                    } else if (i == this.B0) {
                        presentFragment(new rta());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new ub6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.b0) {
                        i2 = zsb.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = zsb.s;
                        i3 = i2 / 60;
                    }
                    int i16 = i2 - (i3 * 60);
                    final qrb qrbVar = (qrb) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                            int i19 = (i17 * 60) + i18;
                            int i20 = ThemeActivity.this.b0;
                            int i21 = i;
                            qrb qrbVar2 = qrbVar;
                            if (i21 == i20) {
                                zsb.r = i19;
                                qrbVar2.c(ue6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                                return;
                            }
                            zsb.s = i19;
                            qrbVar2.c(ue6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        }
                    }, i3, i16, true));
                }
            }
        }
    }

    public final int z0() {
        return this.sensitiveContentRow;
    }
}
