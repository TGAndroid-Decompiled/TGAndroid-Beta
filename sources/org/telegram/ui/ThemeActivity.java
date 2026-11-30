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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements hq7 {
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
    public final pf6 S0;
    public int T;
    public final pf6 T0;
    public int U;
    public p59 U0;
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
    public ra9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public msb c;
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
    public wrb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public vrb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public id r;
    public int r0;
    private int raiseToListenRow;
    public kpa s;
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
        public wrb d;
        public vrb e;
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
            float M = hl.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hl.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (hl.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, hl.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (hl.M(7.0f) * this.c), measuredHeight, hl.M(2.0f), paint);
                canvas.drawCircle((hl.M(7.0f) * this.c) + measuredWidth, measuredHeight, hl.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 != 0 && this.c != 1.0f) {
                paint.setColor(i2);
                canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * hl.M(8.0f), paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(xd6.M0(2131751972, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(62.0f), 1073741824));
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
        this.S0 = new pf6(this, (byte) 2);
        this.T0 = new pf6(this, (byte) 2);
        this.f = i;
        E0(true);
    }

    public static void G0(final int i, final trb trbVar, final ngc ngcVar, final Context context) {
        final ef7 s1 = ef7.s1(i);
        final String str = s1.l4.Y2.f;
        String str2 = s1.l4.Z2.f;
        final int f = s1.l4.O0.f();
        if (!TextUtils.isEmpty(str) && s1.l4.l.f) {
            nx0 h = jl9.h(1, trbVar, context, false);
            LinearLayout i2 = jl9.i(context, 1);
            i2.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
            h.O = i2;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = hl.M(80.0f);
            int i3 = xrb.Fi;
            ShapeDrawable K = xrb.K(M, xrb.v0(i3, trbVar));
            rsb M2 = vsb.M(i3);
            frameLayout.setBackground(K);
            vsb.j(frameLayout, K, M2, null, trbVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231188);
            frameLayout.addView(imageView, rwe.e(50, 50, 17));
            i2.addView(frameLayout, rwe.t(80, 80, 1, 0, 20, 0, 8));
            int i4 = xrb.j5;
            TextView b = r4f.b(context, 20.0f, i4, true, trbVar);
            b.setText(xd6.M0(2131754292, null));
            b.setGravity(17);
            i2.addView(b, rwe.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = r4f.b(context, 14.0f, i4, false, trbVar);
            b2.setText(hl.T2(xd6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            i2.addView(b2, rwe.t(-1, -2, 7, 24, 0, 24, 0));
            final d51 d51Var = new d51(trbVar, context, true);
            d51Var.i(xd6.M0(2131754298, null), false, true);
            d51Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final d51 d51Var2 = d51.this;
                    if (d51Var2.R) {
                        return;
                    }
                    d51Var2.setLoading(true);
                    final ef7 ef7Var = s1;
                    final String str3 = str;
                    final int i5 = i;
                    final Context context2 = context;
                    final trb trbVar2 = trbVar;
                    final int i6 = f;
                    final ngc ngcVar2 = ngcVar;
                    final nx0[] nx0VarArr = r9;
                    e0f.c(2131624119, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new ngc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final d51 d51Var3 = d51.this;
                            if (!booleanValue) {
                                d51Var3.setLoading(false);
                                return;
                            }
                            final ef7 ef7Var2 = ef7Var;
                            ifc a2 = ef7Var2.a2();
                            final int i7 = i5;
                            final Context context3 = context2;
                            final trb trbVar3 = trbVar2;
                            final int i8 = i6;
                            final ngc ngcVar3 = ngcVar2;
                            final nx0[] nx0VarArr2 = nx0VarArr;
                            a2.a(str3, null, new ngc() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    d51 d51Var4 = d51.this;
                                    if (l == null) {
                                        d51Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User X1 = ef7Var2.X1(l);
                                    if (X1 == null) {
                                        d51Var4.setLoading(false);
                                        return;
                                    }
                                    e S = LaunchActivity.S();
                                    if (S == null) {
                                        d51Var4.setLoading(false);
                                        return;
                                    }
                                    u3d b3 = u3d.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                    final xw0 xw0Var = new xw0(context3, trbVar3);
                                    final int i9 = i8;
                                    final ngc ngcVar4 = ngcVar3;
                                    ?? r6 = new kgc() {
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
                                            xw0Var.m(false);
                                            ngcVar4.a(Boolean.valueOf(booleanValue2));
                                            e S2 = LaunchActivity.S();
                                            if (booleanValue2 && S2 != null) {
                                                ls2.u(null, 2131754294, e31.b0(S2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    xw0Var.M0 = r6;
                                    pw0 pw0Var = xw0Var.E;
                                    if (pw0Var != 0) {
                                        pw0Var.setOnVerifiedAge(r6);
                                    }
                                    xw0Var.B(true);
                                    xw0Var.C0 = false;
                                    xw0Var.m0 = S.getParentActivity();
                                    xw0Var.x(S, b3);
                                    xw0Var.show();
                                    d51Var4.setLoading(false);
                                    nx0VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            i2.addView(d51Var, rwe.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final nx0[] nx0VarArr = {h};
            h.J();
            return;
        }
        ngcVar.a(Boolean.TRUE);
    }

    public static int b0(ThemeActivity themeActivity) {
        return themeActivity.bubbleRadiusRow;
    }

    public static int l0(ThemeActivity themeActivity) {
        return themeActivity.textSizeRow;
    }

    public static String w0() {
        int i = xrb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = xrb.t;
        int i4 = i3 / 60;
        return xd6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final void A0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        boolean z;
        ra9 ra9Var = this.b;
        if (ra9Var != null && ra9Var.H && (f0Var = this.a) != null) {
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
        if (i == qia.U0) {
            return false;
        }
        qia.U0 = i;
        SharedPreferences.Editor edit = ef7.e1().edit();
        edit.putInt("bubbleRadius", qia.U0);
        edit.commit();
        ub9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof osb) {
                osb osbVar = (osb) view;
                fc2[] cells = osbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                osbVar.invalidate();
            }
        }
        ub9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof isb) {
                isb isbVar = (isb) view2;
                if (z) {
                    isbVar.requestLayout();
                } else {
                    isbVar.invalidate();
                }
            }
        }
        D0();
        return true;
    }

    public final boolean C0(int i) {
        if (i != qia.S0) {
            qia.S0 = i;
            qia.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", qia.S0);
                edit.commit();
                xrb.P();
                ub9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof osb) {
                        fc2[] cells = ((osb) view).a.getCells();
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
        srb srbVar;
        if (this.s == null) {
            return;
        }
        wrb B0 = xrb.B0();
        vrb i2 = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.S(2);
            this.s.S(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (hl.P1()) {
            i = 18;
        } else {
            i = 16;
        }
        wrb B02 = xrb.B0();
        if (qia.S0 == i && qia.U0 == 17 && B02.T && B02.Z == xrb.n && (i2 == null || (srbVar = i2.y) == null || "d".equals(srbVar.c))) {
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
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.d6));
        hashSet.add(Integer.valueOf(xrb.jd));
        hashSet.add(Integer.valueOf(xrb.Db));
        hashSet.add(Integer.valueOf(xrb.Cb));
        hashSet.add(Integer.valueOf(xrb.Bb));
        hashSet.add(Integer.valueOf(xrb.Ab));
        hashSet.add(Integer.valueOf(xrb.Wc));
        hashSet.add(Integer.valueOf(xrb.ta));
        hashSet.add(Integer.valueOf(xrb.tb));
        hashSet.add(Integer.valueOf(xrb.sb));
        hashSet.add(Integer.valueOf(xrb.wb));
        hashSet.add(Integer.valueOf(xrb.vb));
        hashSet.add(Integer.valueOf(xrb.ub));
        hashSet.add(Integer.valueOf(xrb.rb));
        hashSet.add(Integer.valueOf(xrb.Uc));
        hashSet.add(Integer.valueOf(xrb.ra));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.Kj));
        hashSet.add(Integer.valueOf(xrb.Mj));
        hashSet.add(Integer.valueOf(xrb.Di));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !xrb.i1();
        this.simpleActionBar.setBackButtonImage(2131231246);
        cpa cpaVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            cpaVar.setTitle(xd6.M0(2131752851, "BrowseThemes"));
            jpa u = this.simpleActionBar.u();
            p59 p59Var = new p59(2131624236, hl.M(28.0f), hl.M(28.0f), true, null);
            this.U0 = p59Var;
            if (this.W0) {
                p59Var.H(p59Var.e[0] - 1);
            } else {
                p59Var.H(0);
            }
            p59 p59Var2 = this.U0;
            p59Var2.h = true;
            u.getClass();
            this.s = u.b(5, 0, null, p59Var2, hl.M(48.0f), null);
        } else if (b == 0) {
            cpaVar.setTitle(xd6.M0(2131752167, "ChatSettings"));
            kpa a = this.simpleActionBar.u().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(xd6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232371, xd6.M0(2131745146, "ShareTheme"));
            this.s.e(3, 2131232124, xd6.M0(2131751176, "EditThemeColors"));
            this.s.e(1, 2131232278, xd6.M0(2131751666, "CreateNewThemeMenu"));
            this.s.e(4, 2131232349, xd6.M0(2131743793, "ThemeResetToDefaults"));
            if (getMessagesController().c5 == null) {
                getMessagesController().R0(new hl9(this, (byte) 20));
            }
        } else {
            cpaVar.setTitle(xd6.M0(2131753769, null));
        }
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new hsb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new e76(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((lc3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new r0a(this, context, (byte) 10));
        if (b == 0) {
            lc3 lc3Var = new lc3();
            lc3Var.n(350L);
            lc3Var.o(v43.h);
            lc3Var.C = false;
            lc3Var.m = false;
            this.b.setItemAnimator(lc3Var);
        }
        if (this.V0) {
            E0(false);
            this.V0 = false;
            this.b.y0(this.a.e.L0 - 1);
            hl.e3(new fsb(this, (byte) 0), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        id idVar;
        TLRPC.TL_theme tL_theme;
        int i5;
        int i6;
        if (i == lq7.y4) {
            F0(null, true);
        } else if (i != lq7.C4 && i != lq7.l4) {
            if (i == lq7.U5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == lq7.t4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.r0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == lq7.r4) {
                E0(true);
            } else {
                if (i == lq7.L2) {
                    wrb wrbVar = (wrb) objArr[0];
                    vrb vrbVar = (vrb) objArr[1];
                    if (wrbVar == this.h && vrbVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().N2);
                        sb.append("/addtheme/");
                        if (vrbVar != null) {
                            tL_theme = vrbVar.r;
                        } else {
                            tL_theme = wrbVar.G;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new dia(getParentActivity(), null, sb2, false, sb2, false, null));
                        id idVar2 = this.r;
                        if (idVar2 != null) {
                            idVar2.dismiss();
                        }
                    }
                } else if (i == lq7.M2) {
                    wrb wrbVar2 = (wrb) objArr[0];
                    vrb vrbVar2 = (vrb) objArr[1];
                    if (wrbVar2 == this.h && vrbVar2 == this.n && (idVar = this.r) == null) {
                        idVar.dismiss();
                    }
                } else if (i == lq7.v4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (wrb) objArr[0];
                        this.n = (vrb) objArr[1];
                        id idVar3 = new id(3, null, getParentActivity());
                        this.r = idVar3;
                        idVar3.j0 = true;
                        showDialog(idVar3, new oo8(this, (byte) 11));
                    }
                } else if (i == lq7.w4) {
                    D0();
                    if (this.f == 3) {
                        boolean i1 = xrb.i1();
                        boolean z = !i1;
                        if (this.W0 != z) {
                            this.W0 = z;
                            p59 p59Var = this.U0;
                            if (!i1) {
                                i4 = p59Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            p59Var.K(i4);
                            this.s.getIconView().d();
                        }
                        if (this.q0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof md3) {
                                    ((md3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == lq7.X4) {
                    int i8 = this.q0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == lq7.U3 || i == lq7.R3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            ra9 ra9Var = this.b;
            if (ra9Var != null) {
                ra9Var.k1();
            }
            D0();
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.b, 16, new Class[]{oqb.class, tob.class, oh5.class, dz0.class, yub.class, osb.class, isb.class, lsb.class, wr7.class, org.telegram.ui.Cells.f.class, nsb.class, pob.class, q68.class, ikb.class, md3.class, or.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.s8));
        int i = xrb.q6;
        arrayList.add(new xsb(this.b, 0, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.b, 0, new Class[]{pob.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, i));
        int i2 = xrb.M6;
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        int i3 = xrb.N6;
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(this.b, 0, new Class[]{lsb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.g7));
        arrayList.add(new xsb(this.b, 0, new Class[]{lsb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h7));
        arrayList.add(new xsb(this.b, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.b, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Vc));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ld));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Rb));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Nd));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Tb));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Pd));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ub));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Rd));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Wb));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ee));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.jc));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.fe));
        arrayList.add(new xsb(this.b, 0, new Class[]{osb.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ec));
        int i4 = xrb.H6;
        arrayList.add(new xsb(this.b, 0, new Class[]{or.class}, (Paint) null, (Drawable[]) null, (wsb) null, i4));
        int i5 = xrb.I6;
        arrayList.add(new xsb(this.b, 0, new Class[]{or.class}, (Paint) null, (Drawable[]) null, (wsb) null, i5));
        arrayList.addAll(s3f.a(new t00(this, (byte) 21), i4, xrb.G6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        lq7.e().b(this, lq7.y4);
        lq7.e().b(this, lq7.C4);
        lq7.e().b(this, lq7.r4);
        lq7.e().b(this, lq7.t4);
        lq7.e().b(this, lq7.l4);
        lq7.e().b(this, lq7.v4);
        lq7.e().b(this, lq7.w4);
        lq7.e().b(this, lq7.X4);
        getNotificationCenter().b(this, lq7.R3);
        getNotificationCenter().b(this, lq7.U3);
        getNotificationCenter().b(this, lq7.L2);
        getNotificationCenter().b(this, lq7.M2);
        getNotificationCenter().b(this, lq7.U5);
        if (this.f == 0) {
            xrb.k1(this.currentAccount, true);
            xrb.F(true);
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
        lq7.e().n(this, lq7.y4);
        lq7.e().n(this, lq7.C4);
        lq7.e().n(this, lq7.r4);
        lq7.e().n(this, lq7.t4);
        lq7.e().n(this, lq7.l4);
        lq7.e().n(this, lq7.v4);
        lq7.e().n(this, lq7.w4);
        lq7.e().n(this, lq7.X4);
        getNotificationCenter().n(this, lq7.R3);
        getNotificationCenter().n(this, lq7.U3);
        getNotificationCenter().n(this, lq7.L2);
        getNotificationCenter().n(this, lq7.M2);
        getNotificationCenter().n(this, lq7.U5);
        xrb.u1();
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
            hl.W2(getParentActivity(), this.classGuid);
            hl.h3(getParentActivity(), this.classGuid);
        }
    }

    public final void u0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xd6.M0(2131748004, "NewTheme");
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131751668, "CreateNewThemeAlert");
        alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), null);
        alertDialog$Builder.j(xd6.M0(2131751660, "CreateTheme"), new gsb(this, (byte) 1));
        showDialog(idVar);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        boolean z;
        wrb B0 = xrb.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new nub(B0, false, 1, z, z2));
    }

    public final void x0(pcb pcbVar) {
        Activity parentActivity = getParentActivity();
        G0(this.currentAccount, getResourceProvider(), new wu9(this, pcbVar, (byte) 18), parentActivity);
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
            SharedPreferences e1 = ef7.e1();
            boolean z4 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            qia.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof tob) {
                ((tob) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            n78 n78Var = new n78();
            n78Var.I = this;
            presentFragment(n78Var);
        } else if (i == this.H) {
            SharedPreferences e12 = ef7.e1();
            boolean z6 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof tob) {
                ((tob) view).setChecked(z7);
            }
        } else if (i == this.F) {
            qia.o0 = !qia.o0;
            SharedPreferences.Editor edit3 = ef7.e1().edit();
            edit3.putBoolean("raise_to_speak", qia.o0);
            edit3.apply();
            if (view instanceof tob) {
                ((tob) view).setChecked(qia.o0);
            }
        } else if (i == this.G) {
            qia.q0 = !qia.q0;
            SharedPreferences.Editor edit4 = ef7.e1().edit();
            edit4.putBoolean("next_media_on_tap", qia.q0);
            edit4.apply();
            if (view instanceof tob) {
                ((tob) view).setChecked(qia.q0);
            }
        } else if (i == this.raiseToListenRow) {
            qia.p0 = !qia.p0;
            SharedPreferences.Editor edit5 = ef7.e1().edit();
            edit5.putBoolean("raise_to_listen", qia.p0);
            edit5.apply();
            if (view instanceof tob) {
                ((tob) view).setChecked(qia.p0);
            }
            if (!qia.p0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof tob) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((tob) childAt).setChecked(false);
                        }
                    }
                }
            }
            E0(false);
        } else if (i == this.pauseOnRecordRow) {
            qia.B0 = !qia.B0;
            SharedPreferences.Editor edit6 = ef7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", qia.B0);
            edit6.apply();
            if (view instanceof tob) {
                ((tob) view).setChecked(qia.B0);
            }
        } else if (i == this.pauseOnMediaRow) {
            qia.C0 = !qia.C0;
            SharedPreferences.Editor edit7 = ef7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", qia.C0);
            edit7.apply();
            if (view instanceof tob) {
                ((tob) view).setChecked(qia.C0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.L) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout i5 = jl9.i(context, 1);
                    CharSequence[] charSequenceArr = {xd6.M0(2131751323, "DistanceUnitsAutomatic"), xd6.M0(2131751322, "DistanceUnitsKilometers"), xd6.M0(2131751321, "DistanceUnitsMiles")};
                    final int i6 = 0;
                    while (i6 < 3) {
                        x59 x59Var = new x59(getParentActivity(), null);
                        float f3 = f2;
                        x59Var.setPadding(hl.M(f2), 0, hl.M(f3), 0);
                        x59Var.a(xrb.w0(null, xrb.g7, false), xrb.w0(null, xrb.E5, false));
                        CharSequence charSequence = charSequenceArr[i6];
                        if (i6 == qia.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x59Var.b(charSequence, z3);
                        int i7 = xrb.i6;
                        hf0 f0 = xrb.f0(xrb.w0(null, i7, false), 2, -1);
                        rsb M = vsb.M(i7);
                        x59Var.setBackground(f0);
                        vsb.j(x59Var, f0, null, M, null);
                        i5.addView(x59Var);
                        x59Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        qia.o1 = i8;
                                        SharedPreferences.Editor edit8 = ef7.e1().edit();
                                        edit8.putInt("distanceSystemType", qia.o1);
                                        edit8.apply();
                                        xd6.g0 = null;
                                        themeActivity.Q0 = true;
                                        ub9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        qia.m0 = i8;
                                        SharedPreferences.Editor edit9 = ef7.e1().edit();
                                        edit9.putInt("searchEngineType", qia.m0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        ub9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder.a.S = xd6.M0(2131751320, "DistanceUnitsTitle");
                    alertDialog$Builder.n(i5);
                    alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), null);
                    id idVar = alertDialog$Builder.a;
                    atomicReference.set(idVar);
                    showDialog(idVar);
                }
            } else if (i == this.M) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout i8 = jl9.i(context, 1);
                    ArrayList b = sz9.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i9 = 0; i9 < size; i9++) {
                        charSequenceArr2[i9] = ((sz9) b.get(i9)).a;
                        x59 x59Var2 = new x59(getParentActivity(), null);
                        x59Var2.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
                        x59Var2.a(xrb.w0(null, xrb.g7, false), xrb.w0(null, xrb.E5, false));
                        CharSequence charSequence2 = charSequenceArr2[i9];
                        if (i9 == qia.m0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        x59Var2.b(charSequence2, z2);
                        int i10 = xrb.i6;
                        hf0 f02 = xrb.f0(xrb.w0(null, i10, false), 2, -1);
                        rsb M2 = vsb.M(i10);
                        x59Var2.setBackground(f02);
                        vsb.j(x59Var2, f02, null, M2, null);
                        i8.addView(x59Var2);
                        x59Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        qia.o1 = i82;
                                        SharedPreferences.Editor edit8 = ef7.e1().edit();
                                        edit8.putInt("distanceSystemType", qia.o1);
                                        edit8.apply();
                                        xd6.g0 = null;
                                        themeActivity.Q0 = true;
                                        ub9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        qia.m0 = i82;
                                        SharedPreferences.Editor edit9 = ef7.e1().edit();
                                        edit9.putInt("searchEngineType", qia.m0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        ub9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder2.a.S = xd6.M0(2131745519, null);
                    alertDialog$Builder2.n(i8);
                    alertDialog$Builder2.g(xd6.M0(2131752562, "Cancel"), null);
                    id idVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(idVar2);
                    showDialog(idVar2);
                }
            } else if (i == this.N) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout i11 = jl9.i(context, 1);
                    x59 x59Var3 = new x59(getParentActivity(), null);
                    x59Var3.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
                    int i12 = xrb.g7;
                    int w0 = xrb.w0(null, i12, false);
                    int i13 = xrb.E5;
                    x59Var3.a(w0, xrb.w0(null, i13, false));
                    x59Var3.b(xd6.M0(2131748184, null), !qia.r0);
                    int i14 = xrb.i6;
                    hf0 f03 = xrb.f0(xrb.w0(null, i14, false), 2, -1);
                    rsb M3 = vsb.M(i14);
                    x59Var3.setBackground(f03);
                    vsb.j(x59Var3, f03, null, M3, null);
                    i11.addView(x59Var3);
                    x59Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    qia.r0 = false;
                                    qia.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    ub9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    e0f.c(2131624123, 2131747029, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new wu9(themeActivity, atomicReference4, (byte) 17));
                                    qia.r0 = true;
                                    qia.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    ub9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    x59 x59Var4 = new x59(getParentActivity(), null);
                    x59Var4.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
                    x59Var4.a(xrb.w0(null, i12, false), xrb.w0(null, i13, false));
                    String M03 = xd6.M0(2131748181, null);
                    String M04 = xd6.M0(2131748182, null);
                    boolean z8 = qia.r0;
                    x59Var4.a.setText(M03);
                    TextView textView = x59Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    x59Var4.c.a(z8, false);
                    hf0 f04 = xrb.f0(xrb.w0(null, i14, false), 2, -1);
                    rsb M4 = vsb.M(i14);
                    x59Var4.setBackground(f04);
                    vsb.j(x59Var4, f04, null, M4, null);
                    i11.addView(x59Var4);
                    x59Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    qia.r0 = false;
                                    qia.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    ub9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    e0f.c(2131624123, 2131747029, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new wu9(themeActivity, atomicReference4, (byte) 17));
                                    qia.r0 = true;
                                    qia.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    ub9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.S = xd6.M0(2131748185, null);
                    alertDialog$Builder3.n(i11);
                    alertDialog$Builder3.g(xd6.M0(2131752562, "Cancel"), null);
                    id idVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(idVar3);
                    showDialog(idVar3);
                }
            } else if (i == this.E) {
                qia.u0 = !qia.u0;
                SharedPreferences.Editor edit8 = ef7.e1().edit();
                edit8.putBoolean("direct_share", qia.u0);
                edit8.apply();
                foa.n(org.telegram.messenger.a.b);
                qu6.d0(wec.t0).o();
                if (view instanceof tob) {
                    ((tob) view).setChecked(qia.u0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().g5()) {
                    pcb pcbVar = new pcb(this, view, (byte) 11);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.S = xd6.M0(2131751770, null);
                    alertDialog$Builder4.a.U = xd6.M0(2131751771, null);
                    alertDialog$Builder4.j(xd6.M0(2131751774, null), new r0a(this, pcbVar, (byte) 9));
                    alertDialog$Builder4.g(xd6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().S4(false);
                if (view instanceof tob) {
                    ((tob) view).setChecked(getMessagesController().g5());
                }
            } else if (i != this.Q) {
                if (i == this.R) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.S = xd6.M0(2131745011, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{xd6.M0(2131751557, "Default"), xd6.M0(2131745007, "SortFirstName"), xd6.M0(2131745006, "SortLastName")}, new zu3(this, i, (byte) 2));
                        alertDialog$Builder5.g(xd6.M0(2131752562, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.t0) {
                    boolean z9 = qia.a;
                    if (!oa6.e(256)) {
                        d = oa6.d(true) | 256;
                    } else {
                        d = oa6.d(true) & (-257);
                    }
                    oa6.i = d;
                    oa6.k();
                    if (view instanceof tob) {
                        ((tob) view).setChecked(qia.f());
                    }
                } else if (i == this.nightThemeRow) {
                    if ((xd6.a0 && f <= hl.M(76.0f)) || (!xd6.a0 && f >= view.getMeasuredWidth() - hl.M(76.0f))) {
                        wr7 wr7Var = (wr7) view;
                        if (xrb.o == 0) {
                            xrb.o = 2;
                            wr7Var.setChecked(true);
                        } else {
                            xrb.o = 0;
                            wr7Var.setChecked(false);
                        }
                        xrb.u1();
                        xrb.E(true);
                        if (xrb.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = xrb.A0();
                        } else {
                            M0 = xd6.M0(2131753768, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i15 = xrb.o;
                            if (i15 == 1) {
                                M02 = xd6.M0(2131753772, "AutoNightScheduled");
                            } else if (i15 == 3) {
                                M02 = xd6.M0(2131753771, "AutoNightSystemDefault");
                            } else {
                                M02 = xd6.M0(2131753781, "AutoNightAdaptive");
                            }
                            M0 = uv6.o(M02, " ", M0);
                        }
                        wr7Var.b(xd6.M0(2131753769, "AutoNightTheme"), M0, 2131231850, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((xd6.a0 && f <= hl.M(76.0f)) || (!xd6.a0 && f >= view.getMeasuredWidth() - hl.M(76.0f))) {
                        wr7 wr7Var2 = (wr7) view;
                        ef7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.I5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        wr7Var2.setChecked(getMessagesController().S2());
                        return;
                    }
                    presentFragment(new x1d(null));
                } else if (i == this.S) {
                    if (xrb.o != 0) {
                        xrb.o = 0;
                        E0(true);
                        xrb.E(false);
                    }
                } else if (i == this.T) {
                    if (xrb.o != 1) {
                        xrb.o = 1;
                        if (xrb.p) {
                            F0(null, true);
                        }
                        E0(true);
                        xrb.E(false);
                    }
                } else if (i == this.U) {
                    if (xrb.o != 2) {
                        xrb.o = 2;
                        E0(true);
                        xrb.E(false);
                    }
                } else if (i == this.V) {
                    if (xrb.o != 3) {
                        xrb.o = 3;
                        E0(true);
                        xrb.E(false);
                    }
                } else if (i == this.Y) {
                    boolean z10 = !xrb.p;
                    xrb.p = z10;
                    ((tob) view).setChecked(z10);
                    E0(true);
                    if (xrb.p) {
                        F0(null, true);
                    }
                    xrb.E(false);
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
                        presentFragment(new qsa());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new wa6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.b0) {
                        i2 = xrb.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = xrb.s;
                        i3 = i2 / 60;
                    }
                    int i16 = i2 - (i3 * 60);
                    final oqb oqbVar = (oqb) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                            int i19 = (i17 * 60) + i18;
                            int i20 = ThemeActivity.this.b0;
                            int i21 = i;
                            oqb oqbVar2 = oqbVar;
                            if (i21 == i20) {
                                xrb.r = i19;
                                oqbVar2.c(xd6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                                return;
                            }
                            xrb.s = i19;
                            oqbVar2.c(xd6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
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
