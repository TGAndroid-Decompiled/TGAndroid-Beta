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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements ap7 {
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
    public final ke6 S0;
    public int T;
    public final ke6 T0;
    public int U;
    public j49 U0;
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
    public l99 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public erb c;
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
    public oqb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public nqb n;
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
    public doa s;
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
        public oqb d;
        public nqb e;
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
            accessibilityNodeInfo.setText(sc6.M0(2131751972, "ColorPickerMainColor"));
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
        this.S0 = new ke6(this, (byte) 2);
        this.T0 = new ke6(this, (byte) 2);
        this.f = i;
        E0(true);
    }

    public static void G0(final int i, final kqb kqbVar, final gfc gfcVar, final Context context) {
        final ce7 s1 = ce7.s1(i);
        final String str = s1.l4.X2.f;
        String str2 = s1.l4.Y2.f;
        final int f = s1.l4.N0.f();
        if (!TextUtils.isEmpty(str) && s1.l4.l.f) {
            nx0 h = ck9.h(1, kqbVar, context, false);
            LinearLayout j = ck9.j(context, 1);
            j.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
            j.setClipChildren(false);
            j.setClipToPadding(false);
            h.O = j;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = gl.M(80.0f);
            int i2 = pqb.Fi;
            ShapeDrawable K = pqb.K(M, pqb.v0(i2, kqbVar));
            jrb M2 = nrb.M(i2);
            frameLayout.setBackground(K);
            nrb.j(frameLayout, K, M2, null, kqbVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231188);
            frameLayout.addView(imageView, que.e(50, 50, 17));
            j.addView(frameLayout, que.t(80, 80, 1, 0, 20, 0, 8));
            int i3 = pqb.j5;
            TextView b = y2f.b(context, 20.0f, i3, true, kqbVar);
            b.setText(sc6.M0(2131754292, null));
            b.setGravity(17);
            j.addView(b, que.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = y2f.b(context, 14.0f, i3, false, kqbVar);
            b2.setText(gl.T2(sc6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            j.addView(b2, que.t(-1, -2, 7, 24, 0, 24, 0));
            final d51 d51Var = new d51(kqbVar, context, true);
            d51Var.i(sc6.M0(2131754298, null), false, true);
            d51Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final d51 d51Var2 = d51.this;
                    if (d51Var2.R) {
                        return;
                    }
                    d51Var2.setLoading(true);
                    final ce7 ce7Var = s1;
                    final String str3 = str;
                    final int i4 = i;
                    final Context context2 = context;
                    final kqb kqbVar2 = kqbVar;
                    final int i5 = f;
                    final gfc gfcVar2 = gfcVar;
                    final nx0[] nx0VarArr = r9;
                    kye.c(2131624119, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new gfc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final d51 d51Var3 = d51.this;
                            if (!booleanValue) {
                                d51Var3.setLoading(false);
                                return;
                            }
                            final ce7 ce7Var2 = ce7Var;
                            bec a2 = ce7Var2.a2();
                            final int i6 = i4;
                            final Context context3 = context2;
                            final kqb kqbVar3 = kqbVar2;
                            final int i7 = i5;
                            final gfc gfcVar3 = gfcVar2;
                            final nx0[] nx0VarArr2 = nx0VarArr;
                            a2.a(str3, null, new gfc() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    d51 d51Var4 = d51.this;
                                    if (l == null) {
                                        d51Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User X1 = ce7Var2.X1(l);
                                    if (X1 == null) {
                                        d51Var4.setLoading(false);
                                        return;
                                    }
                                    e S = LaunchActivity.S();
                                    if (S == null) {
                                        d51Var4.setLoading(false);
                                        return;
                                    }
                                    d2d b3 = d2d.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                    final xw0 xw0Var = new xw0(context3, kqbVar3);
                                    final int i8 = i7;
                                    final gfc gfcVar4 = gfcVar3;
                                    ?? r6 = new dfc() {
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
                                            xw0Var.m(false);
                                            gfcVar4.a(Boolean.valueOf(booleanValue2));
                                            e S2 = LaunchActivity.S();
                                            if (booleanValue2 && S2 != null) {
                                                ks2.v(null, 2131754294, e31.b0(S2), 2131623990, 36);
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
            j.addView(d51Var, que.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final nx0[] nx0VarArr = {h};
            h.J();
            return;
        }
        gfcVar.a(Boolean.TRUE);
    }

    public static int a0(ThemeActivity themeActivity) {
        return themeActivity.bubbleRadiusRow;
    }

    public static int k0(ThemeActivity themeActivity) {
        return themeActivity.textSizeRow;
    }

    public static String w0() {
        int i = pqb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = pqb.t;
        int i4 = i3 / 60;
        return sc6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final void A0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        boolean z;
        l99 l99Var = this.b;
        if (l99Var != null && l99Var.H && (f0Var = this.a) != null) {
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
        if (i == kha.U0) {
            return false;
        }
        kha.U0 = i;
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putInt("bubbleRadius", kha.U0);
        edit.commit();
        na9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof grb) {
                grb grbVar = (grb) view;
                ec2[] cells = grbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                grbVar.invalidate();
            }
        }
        na9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof arb) {
                arb arbVar = (arb) view2;
                if (z) {
                    arbVar.requestLayout();
                } else {
                    arbVar.invalidate();
                }
            }
        }
        D0();
        return true;
    }

    public final boolean C0(int i) {
        if (i != kha.S0) {
            kha.S0 = i;
            kha.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", kha.S0);
                edit.commit();
                pqb.P();
                na9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof grb) {
                        ec2[] cells = ((grb) view).a.getCells();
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
        jqb jqbVar;
        if (this.s == null) {
            return;
        }
        oqb B0 = pqb.B0();
        nqb i2 = B0.i(false);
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
        oqb B02 = pqb.B0();
        if (kha.S0 == i && kha.U0 == 17 && B02.T && B02.Z == pqb.n && (i2 == null || (jqbVar = i2.y) == null || "d".equals(jqbVar.c))) {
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
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.d6));
        hashSet.add(Integer.valueOf(pqb.jd));
        hashSet.add(Integer.valueOf(pqb.Db));
        hashSet.add(Integer.valueOf(pqb.Cb));
        hashSet.add(Integer.valueOf(pqb.Bb));
        hashSet.add(Integer.valueOf(pqb.Ab));
        hashSet.add(Integer.valueOf(pqb.Wc));
        hashSet.add(Integer.valueOf(pqb.ta));
        hashSet.add(Integer.valueOf(pqb.tb));
        hashSet.add(Integer.valueOf(pqb.sb));
        hashSet.add(Integer.valueOf(pqb.wb));
        hashSet.add(Integer.valueOf(pqb.vb));
        hashSet.add(Integer.valueOf(pqb.ub));
        hashSet.add(Integer.valueOf(pqb.rb));
        hashSet.add(Integer.valueOf(pqb.Uc));
        hashSet.add(Integer.valueOf(pqb.ra));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.Kj));
        hashSet.add(Integer.valueOf(pqb.Mj));
        hashSet.add(Integer.valueOf(pqb.Di));
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !pqb.i1();
        this.simpleActionBar.setBackButtonImage(2131231246);
        vna vnaVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            vnaVar.setTitle(sc6.M0(2131752851, "BrowseThemes"));
            coa v = this.simpleActionBar.v();
            j49 j49Var = new j49(2131624236, gl.M(28.0f), gl.M(28.0f), true, null);
            this.U0 = j49Var;
            if (this.W0) {
                j49Var.H(j49Var.e[0] - 1);
            } else {
                j49Var.H(0);
            }
            j49 j49Var2 = this.U0;
            j49Var2.h = true;
            v.getClass();
            this.s = v.b(5, 0, null, j49Var2, gl.M(48.0f), null);
        } else if (b == 0) {
            vnaVar.setTitle(sc6.M0(2131752167, "ChatSettings"));
            doa a = this.simpleActionBar.v().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(sc6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232371, sc6.M0(2131745146, "ShareTheme"));
            this.s.e(3, 2131232124, sc6.M0(2131751176, "EditThemeColors"));
            this.s.e(1, 2131232278, sc6.M0(2131751666, "CreateNewThemeMenu"));
            this.s.e(4, 2131232349, sc6.M0(2131743793, "ThemeResetToDefaults"));
            if (getMessagesController().c5 == null) {
                getMessagesController().R0(new ak9(this, (byte) 20));
            }
        } else {
            vnaVar.setTitle(sc6.M0(2131753769, null));
        }
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new zqb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new a66(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ic3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        this.b.setOnItemClickListener(new kz9(this, context, (byte) 10));
        if (b == 0) {
            ic3 ic3Var = new ic3();
            ic3Var.n(350L);
            ic3Var.o(t43.h);
            ic3Var.C = false;
            ic3Var.m = false;
            this.b.setItemAnimator(ic3Var);
        }
        if (this.V0) {
            E0(false);
            this.V0 = false;
            this.b.y0(this.a.e.L0 - 1);
            gl.e3(new xqb(this, (byte) 0), 200L);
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
        if (i == ep7.y4) {
            F0(null, true);
        } else if (i != ep7.C4 && i != ep7.l4) {
            if (i == ep7.U5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == ep7.t4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.r0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == ep7.r4) {
                E0(true);
            } else {
                if (i == ep7.M2) {
                    oqb oqbVar = (oqb) objArr[0];
                    nqb nqbVar = (nqb) objArr[1];
                    if (oqbVar == this.h && nqbVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().N2);
                        sb.append("/addtheme/");
                        if (nqbVar != null) {
                            tL_theme = nqbVar.r;
                        } else {
                            tL_theme = oqbVar.G;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new xga(getParentActivity(), null, sb2, false, sb2, false, null));
                        hd hdVar2 = this.r;
                        if (hdVar2 != null) {
                            hdVar2.dismiss();
                        }
                    }
                } else if (i == ep7.N2) {
                    oqb oqbVar2 = (oqb) objArr[0];
                    nqb nqbVar2 = (nqb) objArr[1];
                    if (oqbVar2 == this.h && nqbVar2 == this.n && (hdVar = this.r) == null) {
                        hdVar.dismiss();
                    }
                } else if (i == ep7.v4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (oqb) objArr[0];
                        this.n = (nqb) objArr[1];
                        hd hdVar3 = new hd(3, null, getParentActivity());
                        this.r = hdVar3;
                        hdVar3.j0 = true;
                        showDialog(hdVar3, new gn8(this, (byte) 11));
                    }
                } else if (i == ep7.w4) {
                    D0();
                    if (this.f == 3) {
                        boolean i1 = pqb.i1();
                        boolean z = !i1;
                        if (this.W0 != z) {
                            this.W0 = z;
                            j49 j49Var = this.U0;
                            if (!i1) {
                                i4 = j49Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            j49Var.K(i4);
                            this.s.getIconView().d();
                        }
                        if (this.q0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof jd3) {
                                    ((jd3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == ep7.X4) {
                    int i8 = this.q0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == ep7.V3 || i == ep7.S3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            l99 l99Var = this.b;
            if (l99Var != null) {
                l99Var.k1();
            }
            D0();
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.b, 16, new Class[]{gpb.class, lnb.class, kg5.class, dz0.class, qtb.class, grb.class, arb.class, drb.class, pq7.class, org.telegram.ui.Cells.f.class, frb.class, hnb.class, j58.class, bjb.class, jd3.class, or.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.s8));
        int i = pqb.q6;
        arrayList.add(new prb(this.b, 0, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.b, 0, new Class[]{hnb.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, i));
        int i2 = pqb.M6;
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        int i3 = pqb.N6;
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(this.b, 0, new Class[]{drb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.g7));
        arrayList.add(new prb(this.b, 0, new Class[]{drb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.h7));
        arrayList.add(new prb(this.b, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.b, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Vc));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ld));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Rb));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Nd));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Tb));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Pd));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ub));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Rd));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Wb));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.ee));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.jc));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.fe));
        arrayList.add(new prb(this.b, 0, new Class[]{grb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.ec));
        int i4 = pqb.H6;
        arrayList.add(new prb(this.b, 0, new Class[]{or.class}, (Paint) null, (Drawable[]) null, (orb) null, i4));
        int i5 = pqb.I6;
        arrayList.add(new prb(this.b, 0, new Class[]{or.class}, (Paint) null, (Drawable[]) null, (orb) null, i5));
        arrayList.addAll(x1f.a(new t00(this, (byte) 21), i4, pqb.G6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7.e().b(this, ep7.y4);
        ep7.e().b(this, ep7.C4);
        ep7.e().b(this, ep7.r4);
        ep7.e().b(this, ep7.t4);
        ep7.e().b(this, ep7.l4);
        ep7.e().b(this, ep7.v4);
        ep7.e().b(this, ep7.w4);
        ep7.e().b(this, ep7.X4);
        getNotificationCenter().b(this, ep7.S3);
        getNotificationCenter().b(this, ep7.V3);
        getNotificationCenter().b(this, ep7.M2);
        getNotificationCenter().b(this, ep7.N2);
        getNotificationCenter().b(this, ep7.U5);
        if (this.f == 0) {
            pqb.k1(this.currentAccount, true);
            pqb.F(true);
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
        ep7.e().n(this, ep7.y4);
        ep7.e().n(this, ep7.C4);
        ep7.e().n(this, ep7.r4);
        ep7.e().n(this, ep7.t4);
        ep7.e().n(this, ep7.l4);
        ep7.e().n(this, ep7.v4);
        ep7.e().n(this, ep7.w4);
        ep7.e().n(this, ep7.X4);
        getNotificationCenter().n(this, ep7.S3);
        getNotificationCenter().n(this, ep7.V3);
        getNotificationCenter().n(this, ep7.M2);
        getNotificationCenter().n(this, ep7.N2);
        getNotificationCenter().n(this, ep7.U5);
        pqb.u1();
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

    public final void t0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(2131748004, "NewTheme");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131751668, "CreateNewThemeAlert");
        alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), null);
        alertDialog$Builder.j(sc6.M0(2131751660, "CreateTheme"), new yqb(this, (byte) 1));
        showDialog(hdVar);
    }

    public final void u0() {
        boolean z;
        oqb B0 = pqb.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new ftb(B0, false, 1, z, z2));
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0(pbb pbbVar) {
        Activity parentActivity = getParentActivity();
        G0(this.currentAccount, getResourceProvider(), new tw9(this, pbbVar, (byte) 17), parentActivity);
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
            SharedPreferences e1 = ce7.e1();
            boolean z4 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            kha.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof lnb) {
                ((lnb) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            g68 g68Var = new g68();
            g68Var.I = this;
            presentFragment(g68Var);
        } else if (i == this.H) {
            SharedPreferences e12 = ce7.e1();
            boolean z6 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof lnb) {
                ((lnb) view).setChecked(z7);
            }
        } else if (i == this.F) {
            kha.o0 = !kha.o0;
            SharedPreferences.Editor edit3 = ce7.e1().edit();
            edit3.putBoolean("raise_to_speak", kha.o0);
            edit3.apply();
            if (view instanceof lnb) {
                ((lnb) view).setChecked(kha.o0);
            }
        } else if (i == this.G) {
            kha.q0 = !kha.q0;
            SharedPreferences.Editor edit4 = ce7.e1().edit();
            edit4.putBoolean("next_media_on_tap", kha.q0);
            edit4.apply();
            if (view instanceof lnb) {
                ((lnb) view).setChecked(kha.q0);
            }
        } else if (i == this.raiseToListenRow) {
            kha.p0 = !kha.p0;
            SharedPreferences.Editor edit5 = ce7.e1().edit();
            edit5.putBoolean("raise_to_listen", kha.p0);
            edit5.apply();
            if (view instanceof lnb) {
                ((lnb) view).setChecked(kha.p0);
            }
            if (!kha.p0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof lnb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((lnb) childAt).setChecked(false);
                        }
                    }
                }
            }
            E0(false);
        } else if (i == this.pauseOnRecordRow) {
            kha.B0 = !kha.B0;
            SharedPreferences.Editor edit6 = ce7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", kha.B0);
            edit6.apply();
            if (view instanceof lnb) {
                ((lnb) view).setChecked(kha.B0);
            }
        } else if (i == this.pauseOnMediaRow) {
            kha.C0 = !kha.C0;
            SharedPreferences.Editor edit7 = ce7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", kha.C0);
            edit7.apply();
            if (view instanceof lnb) {
                ((lnb) view).setChecked(kha.C0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.L) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout j = ck9.j(context, 1);
                    CharSequence[] charSequenceArr = {sc6.M0(2131751323, "DistanceUnitsAutomatic"), sc6.M0(2131751322, "DistanceUnitsKilometers"), sc6.M0(2131751321, "DistanceUnitsMiles")};
                    final int i5 = 0;
                    while (i5 < 3) {
                        r49 r49Var = new r49(getParentActivity(), null);
                        float f3 = f2;
                        r49Var.setPadding(gl.M(f2), 0, gl.M(f3), 0);
                        r49Var.a(pqb.w0(null, pqb.g7, false), pqb.w0(null, pqb.E5, false));
                        CharSequence charSequence = charSequenceArr[i5];
                        if (i5 == kha.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        r49Var.b(charSequence, z3);
                        int i6 = pqb.i6;
                        hf0 f0 = pqb.f0(pqb.w0(null, i6, false), 2, -1);
                        jrb M = nrb.M(i6);
                        r49Var.setBackground(f0);
                        nrb.j(r49Var, f0, null, M, null);
                        j.addView(r49Var);
                        r49Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        kha.o1 = i7;
                                        SharedPreferences.Editor edit8 = ce7.e1().edit();
                                        edit8.putInt("distanceSystemType", kha.o1);
                                        edit8.apply();
                                        sc6.g0 = null;
                                        themeActivity.Q0 = true;
                                        na9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        kha.m0 = i7;
                                        SharedPreferences.Editor edit9 = ce7.e1().edit();
                                        edit9.putInt("searchEngineType", kha.m0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        na9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder.a.S = sc6.M0(2131751320, "DistanceUnitsTitle");
                    alertDialog$Builder.n(j);
                    alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), null);
                    hd hdVar = alertDialog$Builder.a;
                    atomicReference.set(hdVar);
                    showDialog(hdVar);
                }
            } else if (i == this.M) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout j2 = ck9.j(context, 1);
                    ArrayList b = ly9.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i7 = 0; i7 < size; i7++) {
                        charSequenceArr2[i7] = ((ly9) b.get(i7)).a;
                        r49 r49Var2 = new r49(getParentActivity(), null);
                        r49Var2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        r49Var2.a(pqb.w0(null, pqb.g7, false), pqb.w0(null, pqb.E5, false));
                        CharSequence charSequence2 = charSequenceArr2[i7];
                        if (i7 == kha.m0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r49Var2.b(charSequence2, z2);
                        int i8 = pqb.i6;
                        hf0 f02 = pqb.f0(pqb.w0(null, i8, false), 2, -1);
                        jrb M2 = nrb.M(i8);
                        r49Var2.setBackground(f02);
                        nrb.j(r49Var2, f02, null, M2, null);
                        j2.addView(r49Var2);
                        r49Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        kha.o1 = i72;
                                        SharedPreferences.Editor edit8 = ce7.e1().edit();
                                        edit8.putInt("distanceSystemType", kha.o1);
                                        edit8.apply();
                                        sc6.g0 = null;
                                        themeActivity.Q0 = true;
                                        na9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        kha.m0 = i72;
                                        SharedPreferences.Editor edit9 = ce7.e1().edit();
                                        edit9.putInt("searchEngineType", kha.m0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        na9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder2.a.S = sc6.M0(2131745519, null);
                    alertDialog$Builder2.n(j2);
                    alertDialog$Builder2.g(sc6.M0(2131752562, "Cancel"), null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(hdVar2);
                    showDialog(hdVar2);
                }
            } else if (i == this.N) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout j3 = ck9.j(context, 1);
                    r49 r49Var3 = new r49(getParentActivity(), null);
                    r49Var3.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                    int i9 = pqb.g7;
                    int w0 = pqb.w0(null, i9, false);
                    int i10 = pqb.E5;
                    r49Var3.a(w0, pqb.w0(null, i10, false));
                    r49Var3.b(sc6.M0(2131748184, null), !kha.r0);
                    int i11 = pqb.i6;
                    hf0 f03 = pqb.f0(pqb.w0(null, i11, false), 2, -1);
                    jrb M3 = nrb.M(i11);
                    r49Var3.setBackground(f03);
                    nrb.j(r49Var3, f03, null, M3, null);
                    j3.addView(r49Var3);
                    r49Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    kha.r0 = false;
                                    kha.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    na9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    kye.c(2131624123, 2131747029, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new tw9(themeActivity, atomicReference4, (byte) 16));
                                    kha.r0 = true;
                                    kha.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    na9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    r49 r49Var4 = new r49(getParentActivity(), null);
                    r49Var4.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                    r49Var4.a(pqb.w0(null, i9, false), pqb.w0(null, i10, false));
                    String M03 = sc6.M0(2131748181, null);
                    String M04 = sc6.M0(2131748182, null);
                    boolean z8 = kha.r0;
                    r49Var4.a.setText(M03);
                    TextView textView = r49Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    r49Var4.c.a(z8, false);
                    hf0 f04 = pqb.f0(pqb.w0(null, i11, false), 2, -1);
                    jrb M4 = nrb.M(i11);
                    r49Var4.setBackground(f04);
                    nrb.j(r49Var4, f04, null, M4, null);
                    j3.addView(r49Var4);
                    r49Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    kha.r0 = false;
                                    kha.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    na9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    kye.c(2131624123, 2131747029, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new tw9(themeActivity, atomicReference4, (byte) 16));
                                    kha.r0 = true;
                                    kha.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    na9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.S = sc6.M0(2131748185, null);
                    alertDialog$Builder3.n(j3);
                    alertDialog$Builder3.g(sc6.M0(2131752562, "Cancel"), null);
                    hd hdVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(hdVar3);
                    showDialog(hdVar3);
                }
            } else if (i == this.E) {
                kha.u0 = !kha.u0;
                SharedPreferences.Editor edit8 = ce7.e1().edit();
                edit8.putBoolean("direct_share", kha.u0);
                edit8.apply();
                yma.n(org.telegram.messenger.a.b);
                ot6.d0(pdc.t0).o();
                if (view instanceof lnb) {
                    ((lnb) view).setChecked(kha.u0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().g5()) {
                    pbb pbbVar = new pbb(this, view, (byte) 10);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.S = sc6.M0(2131751770, null);
                    alertDialog$Builder4.a.U = sc6.M0(2131751771, null);
                    alertDialog$Builder4.j(sc6.M0(2131751774, null), new kz9(this, pbbVar, (byte) 9));
                    alertDialog$Builder4.g(sc6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().S4(false);
                if (view instanceof lnb) {
                    ((lnb) view).setChecked(getMessagesController().g5());
                }
            } else if (i != this.Q) {
                if (i == this.R) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.S = sc6.M0(2131745011, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{sc6.M0(2131751557, "Default"), sc6.M0(2131745007, "SortFirstName"), sc6.M0(2131745006, "SortLastName")}, new vu3(this, i, (byte) 2));
                        alertDialog$Builder5.g(sc6.M0(2131752562, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.t0) {
                    boolean z9 = kha.a;
                    if (!l96.e(256)) {
                        d = l96.d(true) | 256;
                    } else {
                        d = l96.d(true) & (-257);
                    }
                    l96.i = d;
                    l96.k();
                    if (view instanceof lnb) {
                        ((lnb) view).setChecked(kha.f());
                    }
                } else if (i == this.nightThemeRow) {
                    if ((sc6.a0 && f <= gl.M(76.0f)) || (!sc6.a0 && f >= view.getMeasuredWidth() - gl.M(76.0f))) {
                        pq7 pq7Var = (pq7) view;
                        if (pqb.o == 0) {
                            pqb.o = 2;
                            pq7Var.setChecked(true);
                        } else {
                            pqb.o = 0;
                            pq7Var.setChecked(false);
                        }
                        pqb.u1();
                        pqb.E(true);
                        if (pqb.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = pqb.A0();
                        } else {
                            M0 = sc6.M0(2131753768, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i12 = pqb.o;
                            if (i12 == 1) {
                                M02 = sc6.M0(2131753772, "AutoNightScheduled");
                            } else if (i12 == 3) {
                                M02 = sc6.M0(2131753771, "AutoNightSystemDefault");
                            } else {
                                M02 = sc6.M0(2131753781, "AutoNightAdaptive");
                            }
                            M0 = me4.y(M02, " ", M0);
                        }
                        pq7Var.b(sc6.M0(2131753769, "AutoNightTheme"), M0, 2131231850, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((sc6.a0 && f <= gl.M(76.0f)) || (!sc6.a0 && f >= view.getMeasuredWidth() - gl.M(76.0f))) {
                        pq7 pq7Var2 = (pq7) view;
                        ce7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.I5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        pq7Var2.setChecked(getMessagesController().S2());
                        return;
                    }
                    presentFragment(new f0d(null));
                } else if (i == this.S) {
                    if (pqb.o != 0) {
                        pqb.o = 0;
                        E0(true);
                        pqb.E(false);
                    }
                } else if (i == this.T) {
                    if (pqb.o != 1) {
                        pqb.o = 1;
                        if (pqb.p) {
                            F0(null, true);
                        }
                        E0(true);
                        pqb.E(false);
                    }
                } else if (i == this.U) {
                    if (pqb.o != 2) {
                        pqb.o = 2;
                        E0(true);
                        pqb.E(false);
                    }
                } else if (i == this.V) {
                    if (pqb.o != 3) {
                        pqb.o = 3;
                        E0(true);
                        pqb.E(false);
                    }
                } else if (i == this.Y) {
                    boolean z10 = !pqb.p;
                    pqb.p = z10;
                    ((lnb) view).setChecked(z10);
                    E0(true);
                    if (pqb.p) {
                        F0(null, true);
                    }
                    pqb.E(false);
                } else if (i != this.b0 && i != this.c0) {
                    if (i == this.Z) {
                        F0(null, true);
                    } else if (i == this.createNewThemeRow) {
                        t0();
                    } else if (i == this.z0) {
                        u0();
                    } else if (i == this.stickersRow) {
                        presentFragment(new StickersActivity(0, null));
                    } else if (i == this.B0) {
                        presentFragment(new ira());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new t96());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.b0) {
                        i2 = pqb.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = pqb.s;
                        i3 = i2 / 60;
                    }
                    int i13 = i2 - (i3 * 60);
                    final gpb gpbVar = (gpb) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                            int i16 = (i14 * 60) + i15;
                            int i17 = ThemeActivity.this.b0;
                            int i18 = i;
                            gpb gpbVar2 = gpbVar;
                            if (i18 == i17) {
                                pqb.r = i16;
                                gpbVar2.c(sc6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                                return;
                            }
                            pqb.s = i16;
                            gpbVar2.c(sc6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        }
                    }, i3, i13, true));
                }
            }
        }
    }

    public final int z0() {
        return this.sensitiveContentRow;
    }
}
