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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements nt7 {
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
    public final sh6 S0;
    public int T;
    public final sh6 T0;
    public int U;
    public u89 U0;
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
    public td9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public awb c;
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
    public kvb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public jvb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public qd r;
    public int r0;
    private int raiseToListenRow;
    public usa s;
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
        public kvb d;
        public jvb e;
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
            float M = pl.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pl.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (pl.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, pl.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (pl.M(7.0f) * this.c), measuredHeight, pl.M(2.0f), paint);
                canvas.drawCircle((pl.M(7.0f) * this.c) + measuredWidth, measuredHeight, pl.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 != 0 && this.c != 1.0f) {
                paint.setColor(i2);
                canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * pl.M(8.0f), paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(ag6.M0(2131751972, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(62.0f), 1073741824));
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
        this.S0 = new sh6(this, (byte) 2);
        this.T0 = new sh6(this, (byte) 2);
        this.f = i;
        F0(true);
    }

    public static void H0(final int i, final hvb hvbVar, final fkc fkcVar, final Context context) {
        final kh7 s1 = kh7.s1(i);
        final String str = s1.n4.a3.f;
        String str2 = s1.n4.b3.f;
        final int f = s1.n4.Q0.f();
        if (!TextUtils.isEmpty(str) && s1.n4.l.f) {
            ly0 h = io9.h(1, hvbVar, context, false);
            LinearLayout i2 = io9.i(context, 1);
            i2.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
            h.N = i2;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = pl.M(80.0f);
            int i3 = lvb.Fi;
            ShapeDrawable K = lvb.K(M, lvb.v0(i3, hvbVar));
            fwb M2 = jwb.M(i3);
            frameLayout.setBackground(K);
            jwb.j(frameLayout, K, M2, null, hvbVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231188);
            frameLayout.addView(imageView, j0f.e(50, 50, 17));
            i2.addView(frameLayout, j0f.t(80, 80, 1, 0, 20, 0, 8));
            int i4 = lvb.j5;
            TextView b = n8f.b(context, 20.0f, i4, true, hvbVar);
            b.setText(ag6.M0(2131754292, null));
            b.setGravity(17);
            i2.addView(b, j0f.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = n8f.b(context, 14.0f, i4, false, hvbVar);
            b2.setText(pl.U2(ag6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            i2.addView(b2, j0f.t(-1, -2, 7, 24, 0, 24, 0));
            final b61 b61Var = new b61(hvbVar, context, true);
            b61Var.i(ag6.M0(2131754298, null), false, true);
            b61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final b61 b61Var2 = b61.this;
                    if (b61Var2.R) {
                        return;
                    }
                    b61Var2.setLoading(true);
                    final kh7 kh7Var = s1;
                    final String str3 = str;
                    final int i5 = i;
                    final Context context2 = context;
                    final hvb hvbVar2 = hvbVar;
                    final int i6 = f;
                    final fkc fkcVar2 = fkcVar;
                    final ly0[] ly0VarArr = r9;
                    d4f.c(2131624119, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new fkc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final b61 b61Var3 = b61.this;
                            if (!booleanValue) {
                                b61Var3.setLoading(false);
                                return;
                            }
                            final kh7 kh7Var2 = kh7Var;
                            ajc a2 = kh7Var2.a2();
                            final int i7 = i5;
                            final Context context3 = context2;
                            final hvb hvbVar3 = hvbVar2;
                            final int i8 = i6;
                            final fkc fkcVar3 = fkcVar2;
                            final ly0[] ly0VarArr2 = ly0VarArr;
                            a2.a(str3, null, new fkc() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    b61 b61Var4 = b61.this;
                                    if (l == null) {
                                        b61Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User X1 = kh7Var2.X1(l);
                                    if (X1 == null) {
                                        b61Var4.setLoading(false);
                                        return;
                                    }
                                    e S = LaunchActivity.S();
                                    if (S == null) {
                                        b61Var4.setLoading(false);
                                        return;
                                    }
                                    m7d b3 = m7d.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                    final vx0 vx0Var = new vx0(context3, hvbVar3);
                                    final int i9 = i8;
                                    final fkc fkcVar4 = fkcVar3;
                                    ?? r6 = new ckc() {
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
                                            vx0Var.m(false);
                                            fkcVar4.a(Boolean.valueOf(booleanValue2));
                                            e S2 = LaunchActivity.S();
                                            if (booleanValue2 && S2 != null) {
                                                zt2.u(null, 2131754294, c41.b0(S2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    vx0Var.M0 = r6;
                                    nx0 nx0Var = vx0Var.E;
                                    if (nx0Var != 0) {
                                        nx0Var.setOnVerifiedAge(r6);
                                    }
                                    vx0Var.B(true);
                                    vx0Var.C0 = false;
                                    vx0Var.m0 = S.getParentActivity();
                                    vx0Var.x(S, b3);
                                    vx0Var.show();
                                    b61Var4.setLoading(false);
                                    ly0VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            i2.addView(b61Var, j0f.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final ly0[] ly0VarArr = {h};
            h.F();
            return;
        }
        fkcVar.a(Boolean.TRUE);
    }

    public static int c0(ThemeActivity themeActivity) {
        return themeActivity.bubbleRadiusRow;
    }

    public static int m0(ThemeActivity themeActivity) {
        return themeActivity.textSizeRow;
    }

    public static String x0() {
        int i = lvb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = lvb.t;
        int i4 = i3 / 60;
        return ag6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final int A0() {
        return this.sensitiveContentRow;
    }

    public final void B0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        boolean z;
        td9 td9Var = this.b;
        if (td9Var != null && td9Var.H && (f0Var = this.a) != null) {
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
        if (i == tla.T0) {
            return false;
        }
        tla.T0 = i;
        SharedPreferences.Editor edit = kh7.e1().edit();
        edit.putInt("bubbleRadius", tla.T0);
        edit.commit();
        ue9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof cwb) {
                cwb cwbVar = (cwb) view;
                ld2[] cells = cwbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                cwbVar.invalidate();
            }
        }
        ue9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof wvb) {
                wvb wvbVar = (wvb) view2;
                if (z) {
                    wvbVar.requestLayout();
                } else {
                    wvbVar.invalidate();
                }
            }
        }
        E0();
        return true;
    }

    public final boolean D0(int i) {
        if (i != tla.R0) {
            tla.R0 = i;
            tla.S0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", tla.R0);
                edit.commit();
                lvb.P();
                ue9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof cwb) {
                        ld2[] cells = ((cwb) view).a.getCells();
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
        gvb gvbVar;
        if (this.s == null) {
            return;
        }
        kvb B0 = lvb.B0();
        jvb i2 = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.S(2);
            this.s.S(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (pl.Q1()) {
            i = 18;
        } else {
            i = 16;
        }
        kvb B02 = lvb.B0();
        if (tla.R0 == i && tla.T0 == 17 && B02.T && B02.Z == lvb.n && (i2 == null || (gvbVar = i2.y) == null || "d".equals(gvbVar.c))) {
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
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.d6));
        hashSet.add(Integer.valueOf(lvb.jd));
        hashSet.add(Integer.valueOf(lvb.Db));
        hashSet.add(Integer.valueOf(lvb.Cb));
        hashSet.add(Integer.valueOf(lvb.Bb));
        hashSet.add(Integer.valueOf(lvb.Ab));
        hashSet.add(Integer.valueOf(lvb.Wc));
        hashSet.add(Integer.valueOf(lvb.ta));
        hashSet.add(Integer.valueOf(lvb.tb));
        hashSet.add(Integer.valueOf(lvb.sb));
        hashSet.add(Integer.valueOf(lvb.wb));
        hashSet.add(Integer.valueOf(lvb.vb));
        hashSet.add(Integer.valueOf(lvb.ub));
        hashSet.add(Integer.valueOf(lvb.rb));
        hashSet.add(Integer.valueOf(lvb.Uc));
        hashSet.add(Integer.valueOf(lvb.ra));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.Kj));
        hashSet.add(Integer.valueOf(lvb.Mj));
        hashSet.add(Integer.valueOf(lvb.Di));
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !lvb.i1();
        this.simpleActionBar.setBackButtonImage(2131231246);
        nsa nsaVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            nsaVar.setTitle(ag6.M0(2131752851, "BrowseThemes"));
            tsa D = this.simpleActionBar.D();
            u89 u89Var = new u89(2131624236, pl.M(28.0f), pl.M(28.0f), true, null);
            this.U0 = u89Var;
            if (this.W0) {
                u89Var.I(u89Var.e[0] - 1);
            } else {
                u89Var.I(0);
            }
            u89 u89Var2 = this.U0;
            u89Var2.h = true;
            D.getClass();
            this.s = D.b(5, 0, null, u89Var2, pl.M(48.0f), null);
        } else if (b == 0) {
            nsaVar.setTitle(ag6.M0(2131752167, "ChatSettings"));
            usa a = this.simpleActionBar.D().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(ag6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232371, ag6.M0(2131745098, "ShareTheme"));
            this.s.e(3, 2131232124, ag6.M0(2131751176, "EditThemeColors"));
            this.s.e(1, 2131232278, ag6.M0(2131751666, "CreateNewThemeMenu"));
            this.s.e(4, 2131232349, ag6.M0(2131743742, "ThemeResetToDefaults"));
            if (getMessagesController().e5 == null) {
                getMessagesController().R0(new pw9(this, (byte) 19));
            }
        } else {
            nsaVar.setTitle(ag6.M0(2131753769, null));
        }
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new vvb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        td9 td9Var = new td9(context, null);
        this.b = td9Var;
        td9Var.x1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new g96(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((yd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, j0f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new q3a(this, context, (byte) 10));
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
            pl.f3(new tvb(this, (byte) 0), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        qd qdVar;
        TLRPC.TL_theme tL_theme;
        int i5;
        int i6;
        if (i == rt7.A4) {
            G0(null, true);
        } else if (i != rt7.E4 && i != rt7.n4) {
            if (i == rt7.W5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == rt7.v4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.r0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == rt7.t4) {
                F0(true);
            } else {
                if (i == rt7.N2) {
                    kvb kvbVar = (kvb) objArr[0];
                    jvb jvbVar = (jvb) objArr[1];
                    if (kvbVar == this.h && jvbVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().P2);
                        sb.append("/addtheme/");
                        if (jvbVar != null) {
                            tL_theme = jvbVar.r;
                        } else {
                            tL_theme = kvbVar.G;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new fla(getParentActivity(), null, sb2, false, sb2, false, null));
                        qd qdVar2 = this.r;
                        if (qdVar2 != null) {
                            qdVar2.dismiss();
                        }
                    }
                } else if (i == rt7.O2) {
                    kvb kvbVar2 = (kvb) objArr[0];
                    jvb jvbVar2 = (jvb) objArr[1];
                    if (kvbVar2 == this.h && jvbVar2 == this.n && (qdVar = this.r) == null) {
                        qdVar.dismiss();
                    }
                } else if (i == rt7.x4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (kvb) objArr[0];
                        this.n = (jvb) objArr[1];
                        qd qdVar3 = new qd(3, null, getParentActivity());
                        this.r = qdVar3;
                        qdVar3.j0 = true;
                        showDialog(qdVar3, new rg8(this, (byte) 12));
                    }
                } else if (i == rt7.y4) {
                    E0();
                    if (this.f == 3) {
                        boolean i1 = lvb.i1();
                        boolean z = !i1;
                        if (this.W0 != z) {
                            this.W0 = z;
                            u89 u89Var = this.U0;
                            if (!i1) {
                                i4 = u89Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            u89Var.L(i4);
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
                } else if (i == rt7.Z4) {
                    int i8 = this.q0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == rt7.W3 || i == rt7.T3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            td9 td9Var = this.b;
            if (td9Var != null) {
                td9Var.l1();
            }
            E0();
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.b, 16, new Class[]{bub.class, hsb.class, pj5.class, b01.class, oyb.class, cwb.class, wvb.class, zvb.class, cv7.class, org.telegram.ui.Cells.f.class, bwb.class, dsb.class, s98.class, unb.class, ze3.class, bs.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        arrayList.add(new lwb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.s8));
        int i = lvb.q6;
        arrayList.add(new lwb(this.b, 0, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.b, 0, new Class[]{dsb.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, i));
        int i2 = lvb.M6;
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        int i3 = lvb.N6;
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i3));
        arrayList.add(new lwb(this.b, 0, new Class[]{zvb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.g7));
        arrayList.add(new lwb(this.b, 0, new Class[]{zvb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h7));
        arrayList.add(new lwb(this.b, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.b, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i3));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Vc));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ld));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Rb));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Nd));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Tb));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Pd));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ub));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Rd));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Wb));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.ee));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.jc));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.fe));
        arrayList.add(new lwb(this.b, 0, new Class[]{cwb.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.ec));
        int i4 = lvb.H6;
        arrayList.add(new lwb(this.b, 0, new Class[]{bs.class}, (Paint) null, (Drawable[]) null, (kwb) null, i4));
        int i5 = lvb.I6;
        arrayList.add(new lwb(this.b, 0, new Class[]{bs.class}, (Paint) null, (Drawable[]) null, (kwb) null, i5));
        arrayList.addAll(m7f.a(new s10(this, (byte) 21), i4, lvb.G6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        rt7.e().b(this, rt7.A4);
        rt7.e().b(this, rt7.E4);
        rt7.e().b(this, rt7.t4);
        rt7.e().b(this, rt7.v4);
        rt7.e().b(this, rt7.n4);
        rt7.e().b(this, rt7.x4);
        rt7.e().b(this, rt7.y4);
        rt7.e().b(this, rt7.Z4);
        getNotificationCenter().b(this, rt7.T3);
        getNotificationCenter().b(this, rt7.W3);
        getNotificationCenter().b(this, rt7.N2);
        getNotificationCenter().b(this, rt7.O2);
        getNotificationCenter().b(this, rt7.W5);
        if (this.f == 0) {
            lvb.k1(this.currentAccount, true);
            lvb.F(true);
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
        rt7.e().n(this, rt7.A4);
        rt7.e().n(this, rt7.E4);
        rt7.e().n(this, rt7.t4);
        rt7.e().n(this, rt7.v4);
        rt7.e().n(this, rt7.n4);
        rt7.e().n(this, rt7.x4);
        rt7.e().n(this, rt7.y4);
        rt7.e().n(this, rt7.Z4);
        getNotificationCenter().n(this, rt7.T3);
        getNotificationCenter().n(this, rt7.W3);
        getNotificationCenter().n(this, rt7.N2);
        getNotificationCenter().n(this, rt7.O2);
        getNotificationCenter().n(this, rt7.W5);
        lvb.u1();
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
            pl.X2(getParentActivity(), this.classGuid);
            pl.i3(getParentActivity(), this.classGuid);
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
        String M0 = ag6.M0(2131748001, "NewTheme");
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131751668, "CreateNewThemeAlert");
        alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), null);
        alertDialog$Builder.j(ag6.M0(2131751660, "CreateTheme"), new uvb(this, (byte) 1));
        showDialog(qdVar);
    }

    public final void w0() {
        boolean z;
        kvb B0 = lvb.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new cyb(B0, false, 1, z, z2));
    }

    public final void y0(xdb xdbVar) {
        Activity parentActivity = getParentActivity();
        H0(this.currentAccount, getResourceProvider(), new xx9(this, xdbVar, (byte) 18), parentActivity);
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
            SharedPreferences e1 = kh7.e1();
            boolean z4 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            tla.x1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof hsb) {
                ((hsb) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            pa8 pa8Var = new pa8();
            pa8Var.I = this;
            presentFragment(pa8Var);
        } else if (i == this.H) {
            SharedPreferences e12 = kh7.e1();
            boolean z6 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof hsb) {
                ((hsb) view).setChecked(z7);
            }
        } else if (i == this.F) {
            tla.n0 = !tla.n0;
            SharedPreferences.Editor edit3 = kh7.e1().edit();
            edit3.putBoolean("raise_to_speak", tla.n0);
            edit3.apply();
            if (view instanceof hsb) {
                ((hsb) view).setChecked(tla.n0);
            }
        } else if (i == this.G) {
            tla.p0 = !tla.p0;
            SharedPreferences.Editor edit4 = kh7.e1().edit();
            edit4.putBoolean("next_media_on_tap", tla.p0);
            edit4.apply();
            if (view instanceof hsb) {
                ((hsb) view).setChecked(tla.p0);
            }
        } else if (i == this.raiseToListenRow) {
            tla.o0 = !tla.o0;
            SharedPreferences.Editor edit5 = kh7.e1().edit();
            edit5.putBoolean("raise_to_listen", tla.o0);
            edit5.apply();
            if (view instanceof hsb) {
                ((hsb) view).setChecked(tla.o0);
            }
            if (!tla.o0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof hsb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((hsb) childAt).setChecked(false);
                        }
                    }
                }
            }
            F0(false);
        } else if (i == this.pauseOnRecordRow) {
            tla.A0 = !tla.A0;
            SharedPreferences.Editor edit6 = kh7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", tla.A0);
            edit6.apply();
            if (view instanceof hsb) {
                ((hsb) view).setChecked(tla.A0);
            }
        } else if (i == this.pauseOnMediaRow) {
            tla.B0 = !tla.B0;
            SharedPreferences.Editor edit7 = kh7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", tla.B0);
            edit7.apply();
            if (view instanceof hsb) {
                ((hsb) view).setChecked(tla.B0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.L) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout i5 = io9.i(context, 1);
                    CharSequence[] charSequenceArr = {ag6.M0(2131751323, "DistanceUnitsAutomatic"), ag6.M0(2131751322, "DistanceUnitsKilometers"), ag6.M0(2131751321, "DistanceUnitsMiles")};
                    final int i6 = 0;
                    while (i6 < 3) {
                        c99 c99Var = new c99(getParentActivity(), null);
                        float f3 = f2;
                        c99Var.setPadding(pl.M(f2), 0, pl.M(f3), 0);
                        c99Var.a(lvb.w0(null, lvb.g7, false), lvb.w0(null, lvb.E5, false));
                        CharSequence charSequence = charSequenceArr[i6];
                        if (i6 == tla.n1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        c99Var.b(charSequence, z3);
                        int i7 = lvb.i6;
                        fg0 f0 = lvb.f0(lvb.w0(null, i7, false), 2, -1);
                        fwb M = jwb.M(i7);
                        c99Var.setBackground(f0);
                        jwb.j(c99Var, f0, null, M, null);
                        i5.addView(c99Var);
                        c99Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        tla.n1 = i8;
                                        SharedPreferences.Editor edit8 = kh7.e1().edit();
                                        edit8.putInt("distanceSystemType", tla.n1);
                                        edit8.apply();
                                        ag6.g0 = null;
                                        themeActivity.Q0 = true;
                                        ue9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        tla.l0 = i8;
                                        SharedPreferences.Editor edit9 = kh7.e1().edit();
                                        edit9.putInt("searchEngineType", tla.l0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        ue9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder.a.S = ag6.M0(2131751320, "DistanceUnitsTitle");
                    alertDialog$Builder.n(i5);
                    alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), null);
                    qd qdVar = alertDialog$Builder.a;
                    atomicReference.set(qdVar);
                    showDialog(qdVar);
                }
            } else if (i == this.M) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout i8 = io9.i(context, 1);
                    ArrayList b = s2a.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i9 = 0; i9 < size; i9++) {
                        charSequenceArr2[i9] = ((s2a) b.get(i9)).a;
                        c99 c99Var2 = new c99(getParentActivity(), null);
                        c99Var2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                        c99Var2.a(lvb.w0(null, lvb.g7, false), lvb.w0(null, lvb.E5, false));
                        CharSequence charSequence2 = charSequenceArr2[i9];
                        if (i9 == tla.l0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c99Var2.b(charSequence2, z2);
                        int i10 = lvb.i6;
                        fg0 f02 = lvb.f0(lvb.w0(null, i10, false), 2, -1);
                        fwb M2 = jwb.M(i10);
                        c99Var2.setBackground(f02);
                        jwb.j(c99Var2, f02, null, M2, null);
                        i8.addView(c99Var2);
                        c99Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        tla.n1 = i82;
                                        SharedPreferences.Editor edit8 = kh7.e1().edit();
                                        edit8.putInt("distanceSystemType", tla.n1);
                                        edit8.apply();
                                        ag6.g0 = null;
                                        themeActivity.Q0 = true;
                                        ue9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        tla.l0 = i82;
                                        SharedPreferences.Editor edit9 = kh7.e1().edit();
                                        edit9.putInt("searchEngineType", tla.l0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        ue9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder2.a.S = ag6.M0(2131745471, null);
                    alertDialog$Builder2.n(i8);
                    alertDialog$Builder2.g(ag6.M0(2131752562, "Cancel"), null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(qdVar2);
                    showDialog(qdVar2);
                }
            } else if (i == this.N) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout i11 = io9.i(context, 1);
                    c99 c99Var3 = new c99(getParentActivity(), null);
                    c99Var3.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                    int i12 = lvb.g7;
                    int w0 = lvb.w0(null, i12, false);
                    int i13 = lvb.E5;
                    c99Var3.a(w0, lvb.w0(null, i13, false));
                    c99Var3.b(ag6.M0(2131748181, null), !tla.q0);
                    int i14 = lvb.i6;
                    fg0 f03 = lvb.f0(lvb.w0(null, i14, false), 2, -1);
                    fwb M3 = jwb.M(i14);
                    c99Var3.setBackground(f03);
                    jwb.j(c99Var3, f03, null, M3, null);
                    i11.addView(c99Var3);
                    c99Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    tla.q0 = false;
                                    tla.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    ue9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    d4f.c(2131624123, 2131746984, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new xx9(themeActivity, atomicReference4, (byte) 17));
                                    tla.q0 = true;
                                    tla.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    ue9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    c99 c99Var4 = new c99(getParentActivity(), null);
                    c99Var4.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                    c99Var4.a(lvb.w0(null, i12, false), lvb.w0(null, i13, false));
                    String M03 = ag6.M0(2131748178, null);
                    String M04 = ag6.M0(2131748179, null);
                    boolean z8 = tla.q0;
                    c99Var4.a.setText(M03);
                    TextView textView = c99Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    c99Var4.c.a(z8, false);
                    fg0 f04 = lvb.f0(lvb.w0(null, i14, false), 2, -1);
                    fwb M4 = jwb.M(i14);
                    c99Var4.setBackground(f04);
                    jwb.j(c99Var4, f04, null, M4, null);
                    i11.addView(c99Var4);
                    c99Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    tla.q0 = false;
                                    tla.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    ue9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    d4f.c(2131624123, 2131746984, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new xx9(themeActivity, atomicReference4, (byte) 17));
                                    tla.q0 = true;
                                    tla.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    ue9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.S = ag6.M0(2131748182, null);
                    alertDialog$Builder3.n(i11);
                    alertDialog$Builder3.g(ag6.M0(2131752562, "Cancel"), null);
                    qd qdVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(qdVar3);
                    showDialog(qdVar3);
                }
            } else if (i == this.E) {
                tla.t0 = !tla.t0;
                SharedPreferences.Editor edit8 = kh7.e1().edit();
                edit8.putBoolean("direct_share", tla.t0);
                edit8.apply();
                jra.n(org.telegram.messenger.a.b);
                sw6.d0(nic.t0).o();
                if (view instanceof hsb) {
                    ((hsb) view).setChecked(tla.t0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().h5()) {
                    xdb xdbVar = new xdb(this, view, (byte) 23);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.S = ag6.M0(2131751770, null);
                    alertDialog$Builder4.a.U = ag6.M0(2131751771, null);
                    alertDialog$Builder4.j(ag6.M0(2131751774, null), new q3a(this, xdbVar, (byte) 9));
                    alertDialog$Builder4.g(ag6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().T4(false);
                if (view instanceof hsb) {
                    ((hsb) view).setChecked(getMessagesController().h5());
                }
            } else if (i != this.Q) {
                if (i == this.R) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.S = ag6.M0(2131744963, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{ag6.M0(2131751557, "Default"), ag6.M0(2131744959, "SortFirstName"), ag6.M0(2131744958, "SortLastName")}, new sw3(this, i, (byte) 2));
                        alertDialog$Builder5.g(ag6.M0(2131752562, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.t0) {
                    boolean z9 = tla.a;
                    if (!rc6.e(256)) {
                        d = rc6.d(true) | 256;
                    } else {
                        d = rc6.d(true) & (-257);
                    }
                    rc6.i = d;
                    rc6.k();
                    if (view instanceof hsb) {
                        ((hsb) view).setChecked(tla.f());
                    }
                } else if (i == this.nightThemeRow) {
                    if ((ag6.a0 && f <= pl.M(76.0f)) || (!ag6.a0 && f >= view.getMeasuredWidth() - pl.M(76.0f))) {
                        cv7 cv7Var = (cv7) view;
                        if (lvb.o == 0) {
                            lvb.o = 2;
                            cv7Var.setChecked(true);
                        } else {
                            lvb.o = 0;
                            cv7Var.setChecked(false);
                        }
                        lvb.u1();
                        lvb.E(true);
                        if (lvb.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = lvb.A0();
                        } else {
                            M0 = ag6.M0(2131753768, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i15 = lvb.o;
                            if (i15 == 1) {
                                M02 = ag6.M0(2131753772, "AutoNightScheduled");
                            } else if (i15 == 3) {
                                M02 = ag6.M0(2131753771, "AutoNightSystemDefault");
                            } else {
                                M02 = ag6.M0(2131753781, "AutoNightAdaptive");
                            }
                            M0 = wx6.o(M02, " ", M0);
                        }
                        cv7Var.b(ag6.M0(2131753769, "AutoNightTheme"), M0, 2131231850, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((ag6.a0 && f <= pl.M(76.0f)) || (!ag6.a0 && f >= view.getMeasuredWidth() - pl.M(76.0f))) {
                        cv7 cv7Var2 = (cv7) view;
                        kh7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.q5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.K5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        cv7Var2.setChecked(getMessagesController().S2());
                        return;
                    }
                    presentFragment(new p5d(null));
                } else if (i == this.S) {
                    if (lvb.o != 0) {
                        lvb.o = 0;
                        F0(true);
                        lvb.E(false);
                    }
                } else if (i == this.T) {
                    if (lvb.o != 1) {
                        lvb.o = 1;
                        if (lvb.p) {
                            G0(null, true);
                        }
                        F0(true);
                        lvb.E(false);
                    }
                } else if (i == this.U) {
                    if (lvb.o != 2) {
                        lvb.o = 2;
                        F0(true);
                        lvb.E(false);
                    }
                } else if (i == this.V) {
                    if (lvb.o != 3) {
                        lvb.o = 3;
                        F0(true);
                        lvb.E(false);
                    }
                } else if (i == this.Y) {
                    boolean z10 = !lvb.p;
                    lvb.p = z10;
                    ((hsb) view).setChecked(z10);
                    F0(true);
                    if (lvb.p) {
                        G0(null, true);
                    }
                    lvb.E(false);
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
                        presentFragment(new bwa());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new zc6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.b0) {
                        i2 = lvb.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = lvb.s;
                        i3 = i2 / 60;
                    }
                    int i16 = i2 - (i3 * 60);
                    final bub bubVar = (bub) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                            int i19 = (i17 * 60) + i18;
                            int i20 = ThemeActivity.this.b0;
                            int i21 = i;
                            bub bubVar2 = bubVar;
                            if (i21 == i20) {
                                lvb.r = i19;
                                bubVar2.c(ag6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                                return;
                            }
                            lvb.s = i19;
                            bubVar2.c(ag6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        }
                    }, i3, i16, true));
                }
            }
        }
    }
}
