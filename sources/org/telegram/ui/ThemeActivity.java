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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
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
    public int M0;
    public int N;
    public int N0;
    public int O;
    public int O0;
    public int P;
    public int P0;
    public int Q;
    public int Q0;
    public int R;
    public int R0;
    public int S;
    public boolean S0;
    public int T;
    public int T0;
    public int U;
    public boolean U0;
    public int V;
    public boolean V0;
    public int W;
    public boolean W0;
    public int X;
    public boolean X0;
    public int Y;
    public final gh6 Y0;
    public int Z;
    public final gh6 Z0;
    public c0 a;
    public int a0;
    public a79 a1;
    private int appIconSelectorRow;
    public rb9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public ove c;
    public int c0;
    public boolean c1;
    private int changeUserColor;
    private int createNewThemeRow;
    public final ArrayList d;
    public int d0;
    public final ArrayList e;
    public int e0;
    public final byte f;
    public int f0;
    public int g0;
    public zue h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public yue n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public bf r;
    public int r0;
    private int raiseToListenRow;
    public woa s;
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
        public zue d;
        public yue e;
        public boolean f;

        public InnerAccentView(Context context) {
            super(context);
            this.a = new Paint(1);
        }

        public final void a(boolean z) {
            boolean z2;
            if (this.d.c0 == this.e.a) {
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
            float M = pm.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pm.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (pm.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, pm.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (pm.M(7.0f) * this.c), measuredHeight, pm.M(2.0f), paint);
                canvas.drawCircle((pm.M(7.0f) * this.c) + measuredWidth, measuredHeight, pm.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 != 0 && this.c != 1.0f) {
                paint.setColor(i2);
                canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * pm.M(8.0f), paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(rf6.M0(2131751938, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(62.0f), 1073741824));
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
        this.p0 = oia.B0 ? 1 : 0;
        this.Y0 = new gh6(this, (byte) 2);
        this.Z0 = new gh6(this, (byte) 2);
        this.f = i;
        O0(true);
    }

    public static fo5 A0(ThemeActivity themeActivity) {
        return themeActivity.parentLayout;
    }

    public static fo5 B0(ThemeActivity themeActivity) {
        return themeActivity.parentLayout;
    }

    public static String E0() {
        int i = ave.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = ave.t;
        int i4 = i3 / 60;
        return rf6.a0("AutoNightUpdateLocationInfo", null, 2131753734, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final wue wueVar, final yjf yjfVar, final Context context) {
        final gg7 w1 = gg7.w1(i);
        final String str = (String) w1.r4.h3.g;
        String str2 = (String) w1.r4.i3.g;
        final int f = w1.r4.X0.f();
        if (!TextUtils.isEmpty(str) && w1.r4.l.f) {
            sy0 g = dd8.g(1, wueVar, context, false);
            LinearLayout j = dd8.j(context, 1);
            j.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
            j.setClipChildren(false);
            j.setClipToPadding(false);
            g.Q = j;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = pm.M(80.0f);
            int i2 = ave.xi;
            ShapeDrawable I = ave.I(M, ave.u0(i2, wueVar));
            xve M2 = bwe.M(i2);
            frameLayout.setBackground(I);
            bwe.j(frameLayout, I, M2, null, wueVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231190);
            frameLayout.addView(imageView, g2i.e(50, 50, 17));
            j.addView(frameLayout, g2i.t(80, 80, 1, 0, 20, 0, 8));
            int i3 = ave.d5;
            TextView b = nci.b(context, 20.0f, i3, true, wueVar);
            b.setText(rf6.M0(2131754292, null));
            b.setGravity(17);
            j.addView(b, g2i.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = nci.b(context, 14.0f, i3, false, wueVar);
            b2.setText(pm.X2(rf6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            j.addView(b2, g2i.t(-1, -2, 7, 24, 0, 24, 0));
            final k61 k61Var = new k61(wueVar, context, true);
            k61Var.i(rf6.M0(2131754298, null), false, true);
            k61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final k61 k61Var2 = k61.this;
                    if (k61Var2.U) {
                        return;
                    }
                    k61Var2.setLoading(true);
                    final gg7 gg7Var = w1;
                    final String str3 = str;
                    final int i4 = i;
                    final Context context2 = context;
                    final wue wueVar2 = wueVar;
                    final int i5 = f;
                    final yjf yjfVar2 = yjfVar;
                    final sy0[] sy0VarArr = r9;
                    l6i.c(2131624137, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new yjf() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final k61 k61Var3 = k61.this;
                            if (!booleanValue) {
                                k61Var3.setLoading(false);
                                return;
                            }
                            final gg7 gg7Var2 = gg7Var;
                            yq e2 = gg7Var2.e2();
                            final int i6 = i4;
                            final Context context3 = context2;
                            final wue wueVar3 = wueVar2;
                            final int i7 = i5;
                            final yjf yjfVar3 = yjfVar2;
                            final sy0[] sy0VarArr2 = sy0VarArr;
                            e2.A(str3, null, new yjf() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    k61 k61Var4 = k61.this;
                                    if (l == null) {
                                        k61Var4.setLoading(false);
                                        return;
                                    }
                                    s8d b22 = gg7Var2.b2(l);
                                    if (b22 == null) {
                                        k61Var4.setLoading(false);
                                        return;
                                    }
                                    e T = LaunchActivity.T();
                                    if (T == null) {
                                        k61Var4.setLoading(false);
                                        return;
                                    }
                                    m8g b3 = m8g.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, b22, 0, false, false);
                                    final cy0 cy0Var = new cy0(context3, wueVar3);
                                    final int i8 = i7;
                                    final yjf yjfVar4 = yjfVar3;
                                    ?? r6 = new vjf() {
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
                                            cy0Var.m(false);
                                            yjfVar4.a(Boolean.valueOf(booleanValue2));
                                            e T2 = LaunchActivity.T();
                                            if (booleanValue2 && T2 != null) {
                                                os2.v(null, 2131754294, j41.b0(T2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    cy0Var.P0 = r6;
                                    ux0 ux0Var = cy0Var.H;
                                    if (ux0Var != 0) {
                                        ux0Var.setOnVerifiedAge(r6);
                                    }
                                    cy0Var.B(true);
                                    cy0Var.F0 = false;
                                    cy0Var.p0 = T.getParentActivity();
                                    cy0Var.x(T, b3);
                                    cy0Var.show();
                                    k61Var4.setLoading(false);
                                    sy0VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            j.addView(k61Var, g2i.t(-1, 48, 7, 2, 29, 2, 14));
            g.show();
            final sy0[] sy0VarArr = {g};
            g.D();
            return;
        }
        yjfVar.a(Boolean.TRUE);
    }

    public static fo5 z0(ThemeActivity themeActivity) {
        return themeActivity.parentLayout;
    }

    public final void C0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131747859, "NewTheme");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131751634, "CreateNewThemeAlert");
        alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
        alertDialog$Builder.j(rf6.M0(2131751626, "CreateTheme"), new jve(this, (byte) 1));
        showDialog(bfVar);
    }

    public final void D0() {
        boolean z;
        zue B0 = ave.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new kxe(B0, false, 1, z, z2));
    }

    public final void F0(q8b q8bVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new li9(this, q8bVar, (byte) 25), parentActivity);
    }

    public final void H0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        boolean z;
        String M0;
        String M02;
        boolean z2;
        boolean z3;
        if (i == this.R) {
            SharedPreferences g1 = gg7.g1();
            boolean z4 = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            oia.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof vre) {
                ((vre) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            w98 w98Var = new w98();
            w98Var.L = this;
            presentFragment(w98Var);
        } else if (i == this.K) {
            SharedPreferences g12 = gg7.g1();
            boolean z6 = g12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = g12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof vre) {
                ((vre) view).setChecked(z7);
            }
        } else if (i == this.I) {
            oia.m0 = !oia.m0;
            SharedPreferences.Editor edit3 = gg7.g1().edit();
            edit3.putBoolean("raise_to_speak", oia.m0);
            edit3.apply();
            if (view instanceof vre) {
                ((vre) view).setChecked(oia.m0);
            }
        } else if (i == this.J) {
            oia.o0 = !oia.o0;
            SharedPreferences.Editor edit4 = gg7.g1().edit();
            edit4.putBoolean("next_media_on_tap", oia.o0);
            edit4.apply();
            if (view instanceof vre) {
                ((vre) view).setChecked(oia.o0);
            }
        } else if (i == this.raiseToListenRow) {
            oia.n0 = !oia.n0;
            SharedPreferences.Editor edit5 = gg7.g1().edit();
            edit5.putBoolean("raise_to_listen", oia.n0);
            edit5.apply();
            if (view instanceof vre) {
                ((vre) view).setChecked(oia.n0);
            }
            if (!oia.n0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof vre) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((vre) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
        } else if (i == this.pauseOnRecordRow) {
            oia.z0 = !oia.z0;
            SharedPreferences.Editor edit6 = gg7.g1().edit();
            edit6.putBoolean("pauseMusicOnRecord", oia.z0);
            edit6.apply();
            if (view instanceof vre) {
                ((vre) view).setChecked(oia.z0);
            }
        } else if (i == this.pauseOnMediaRow) {
            oia.A0 = !oia.A0;
            SharedPreferences.Editor edit7 = gg7.g1().edit();
            edit7.putBoolean("pauseMusicOnMedia", oia.A0);
            edit7.apply();
            if (view instanceof vre) {
                ((vre) view).setChecked(oia.A0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.O) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout j = dd8.j(context, 1);
                    CharSequence[] charSequenceArr = {rf6.M0(2131751289, "DistanceUnitsAutomatic"), rf6.M0(2131751288, "DistanceUnitsKilometers"), rf6.M0(2131751287, "DistanceUnitsMiles")};
                    final int i5 = 0;
                    while (i5 < 3) {
                        i79 i79Var = new i79(getParentActivity(), null);
                        float f3 = f2;
                        i79Var.setPadding(pm.M(f2), 0, pm.M(f3), 0);
                        i79Var.a(ave.v0(null, ave.a7, false), ave.v0(null, ave.y5, false));
                        CharSequence charSequence = charSequenceArr[i5];
                        if (i5 == oia.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        i79Var.b(charSequence, z3);
                        int i6 = ave.c6;
                        rq9 d0 = ave.d0(ave.v0(null, i6, false), 2, -1);
                        xve M = bwe.M(i6);
                        i79Var.setBackground(d0);
                        bwe.j(i79Var, d0, null, M, null);
                        j.addView(i79Var);
                        i79Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        oia.o1 = i7;
                                        SharedPreferences.Editor edit8 = gg7.g1().edit();
                                        edit8.putInt("distanceSystemType", oia.o1);
                                        edit8.apply();
                                        rf6.g0 = null;
                                        themeActivity.W0 = true;
                                        rc9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        oia.k0 = i7;
                                        SharedPreferences.Editor edit9 = gg7.g1().edit();
                                        edit9.putInt("searchEngineType", oia.k0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        rc9 N2 = themeActivity.b.N(themeActivity.P);
                                        if (N2 != null) {
                                            themeActivity.a.t(N2, themeActivity.P);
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
                    alertDialog$Builder.a.V = rf6.M0(2131751286, "DistanceUnitsTitle");
                    alertDialog$Builder.n(j);
                    alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                    bf bfVar = alertDialog$Builder.a;
                    atomicReference.set(bfVar);
                    showDialog(bfVar);
                }
            } else if (i == this.P) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout j2 = dd8.j(context, 1);
                    ArrayList b = c0a.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i7 = 0; i7 < size; i7++) {
                        charSequenceArr2[i7] = ((c0a) b.get(i7)).a;
                        i79 i79Var2 = new i79(getParentActivity(), null);
                        i79Var2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                        i79Var2.a(ave.v0(null, ave.a7, false), ave.v0(null, ave.y5, false));
                        CharSequence charSequence2 = charSequenceArr2[i7];
                        if (i7 == oia.k0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        i79Var2.b(charSequence2, z2);
                        int i8 = ave.c6;
                        rq9 d02 = ave.d0(ave.v0(null, i8, false), 2, -1);
                        xve M2 = bwe.M(i8);
                        i79Var2.setBackground(d02);
                        bwe.j(i79Var2, d02, null, M2, null);
                        j2.addView(i79Var2);
                        i79Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        oia.o1 = i72;
                                        SharedPreferences.Editor edit8 = gg7.g1().edit();
                                        edit8.putInt("distanceSystemType", oia.o1);
                                        edit8.apply();
                                        rf6.g0 = null;
                                        themeActivity.W0 = true;
                                        rc9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        oia.k0 = i72;
                                        SharedPreferences.Editor edit9 = gg7.g1().edit();
                                        edit9.putInt("searchEngineType", oia.k0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        rc9 N2 = themeActivity.b.N(themeActivity.P);
                                        if (N2 != null) {
                                            themeActivity.a.t(N2, themeActivity.P);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                }
                            }
                        });
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder2.a.V = rf6.M0(2131745328, null);
                    alertDialog$Builder2.n(j2);
                    alertDialog$Builder2.g(rf6.M0(2131752532, "Cancel"), null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(bfVar2);
                    showDialog(bfVar2);
                }
            } else if (i == this.Q) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout j3 = dd8.j(context, 1);
                    i79 i79Var3 = new i79(getParentActivity(), null);
                    i79Var3.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                    int i9 = ave.a7;
                    int v0 = ave.v0(null, i9, false);
                    int i10 = ave.y5;
                    i79Var3.a(v0, ave.v0(null, i10, false));
                    i79Var3.b(rf6.M0(2131748039, null), !oia.p0);
                    int i11 = ave.c6;
                    rq9 d03 = ave.d0(ave.v0(null, i11, false), 2, -1);
                    xve M3 = bwe.M(i11);
                    i79Var3.setBackground(d03);
                    bwe.j(i79Var3, d03, null, M3, null);
                    j3.addView(i79Var3);
                    i79Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    oia.p0 = false;
                                    oia.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    rc9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    l6i.c(2131624141, 2131746842, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new li9(themeActivity, atomicReference4, (byte) 24));
                                    oia.p0 = true;
                                    oia.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    rc9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    i79 i79Var4 = new i79(getParentActivity(), null);
                    i79Var4.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                    i79Var4.a(ave.v0(null, i9, false), ave.v0(null, i10, false));
                    String M03 = rf6.M0(2131748036, null);
                    String M04 = rf6.M0(2131748037, null);
                    boolean z8 = oia.p0;
                    i79Var4.a.setText(M03);
                    TextView textView = i79Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    i79Var4.c.a(z8, false);
                    rq9 d04 = ave.d0(ave.v0(null, i11, false), 2, -1);
                    xve M4 = bwe.M(i11);
                    i79Var4.setBackground(d04);
                    bwe.j(i79Var4, d04, null, M4, null);
                    j3.addView(i79Var4);
                    i79Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    oia.p0 = false;
                                    oia.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    rc9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    l6i.c(2131624141, 2131746842, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new li9(themeActivity, atomicReference4, (byte) 24));
                                    oia.p0 = true;
                                    oia.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    rc9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.V = rf6.M0(2131748040, null);
                    alertDialog$Builder3.n(j3);
                    alertDialog$Builder3.g(rf6.M0(2131752532, "Cancel"), null);
                    bf bfVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(bfVar3);
                    showDialog(bfVar3);
                }
            } else if (i == this.H) {
                oia.s0 = !oia.s0;
                SharedPreferences.Editor edit8 = gg7.g1().edit();
                edit8.putBoolean("direct_share", oia.s0);
                edit8.apply();
                bna.o(org.telegram.messenger.a.b);
                cw6.e0(zhf.w0).p();
                if (view instanceof vre) {
                    ((vre) view).setChecked(oia.s0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().l5()) {
                    q8b q8bVar = new q8b(this, view, (byte) 29);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.V = rf6.M0(2131751736, null);
                    alertDialog$Builder4.a.X = rf6.M0(2131751737, null);
                    alertDialog$Builder4.j(rf6.M0(2131751740, null), new zs9(this, q8bVar, (byte) 13));
                    alertDialog$Builder4.g(rf6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().X4(false);
                if (view instanceof vre) {
                    ((vre) view).setChecked(getMessagesController().l5());
                }
            } else if (i != this.T) {
                if (i == this.U) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.V = rf6.M0(2131744783, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{rf6.M0(2131751523, "Default"), rf6.M0(2131744779, "SortFirstName"), rf6.M0(2131744778, "SortLastName")}, new mw3(this, i, (byte) 2));
                        alertDialog$Builder5.g(rf6.M0(2131752532, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.nightThemeRow) {
                    if ((rf6.a0 && f <= pm.M(76.0f)) || (!rf6.a0 && f >= view.getMeasuredWidth() - pm.M(76.0f))) {
                        iu7 iu7Var = (iu7) view;
                        if (ave.o == 0) {
                            ave.o = 2;
                            iu7Var.setChecked(true);
                        } else {
                            ave.o = 0;
                            iu7Var.setChecked(false);
                        }
                        ave.v1();
                        ave.B(true);
                        if (ave.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = ave.A0();
                        } else {
                            M0 = rf6.M0(2131753737, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i12 = ave.o;
                            if (i12 == 1) {
                                M02 = rf6.M0(2131753741, "AutoNightScheduled");
                            } else if (i12 == 3) {
                                M02 = rf6.M0(2131753740, "AutoNightSystemDefault");
                            } else {
                                M02 = rf6.M0(2131753750, "AutoNightAdaptive");
                            }
                            M0 = zo6.o(M02, " ", M0);
                        }
                        iu7Var.b(rf6.M0(2131753738, "AutoNightTheme"), M0, 2131231856, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((rf6.a0 && f <= pm.M(76.0f)) || (!rf6.a0 && f >= view.getMeasuredWidth() - pm.M(76.0f))) {
                        iu7 iu7Var2 = (iu7) view;
                        gg7 messagesController = getMessagesController();
                        rfd rfdVar = messagesController.w5;
                        if (rfdVar != null) {
                            messagesController.O5(!rfdVar.open_external_browser, rfdVar.display_close_button);
                        }
                        iu7Var2.setChecked(getMessagesController().U2());
                        return;
                    }
                    presentFragment(new n6g(null));
                } else if (i == this.V) {
                    if (ave.o != 0) {
                        ave.o = 0;
                        O0(true);
                        ave.B(false);
                    }
                } else if (i == this.W) {
                    if (ave.o != 1) {
                        ave.o = 1;
                        if (ave.p) {
                            P0(null, true);
                        }
                        O0(true);
                        ave.B(false);
                    }
                } else if (i == this.X) {
                    if (ave.o != 2) {
                        ave.o = 2;
                        O0(true);
                        ave.B(false);
                    }
                } else if (i == this.Y) {
                    if (ave.o != 3) {
                        ave.o = 3;
                        O0(true);
                        ave.B(false);
                    }
                } else if (i == this.b0) {
                    boolean z9 = !ave.p;
                    ave.p = z9;
                    ((vre) view).setChecked(z9);
                    O0(true);
                    if (ave.p) {
                        P0(null, true);
                    }
                    ave.B(false);
                } else if (i != this.e0 && i != this.f0) {
                    if (i == this.c0) {
                        P0(null, true);
                    } else if (i == this.createNewThemeRow) {
                        C0();
                    } else if (i == this.F0) {
                        D0();
                    } else if (i == this.stickersRow) {
                        presentFragment(new StickersActivity(0, null));
                    } else if (i == this.H0) {
                        presentFragment(new asa());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new ac6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.e0) {
                        i2 = ave.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = ave.s;
                        i3 = i2 / 60;
                    }
                    int i13 = i2 - (i3 * 60);
                    final pte pteVar = (pte) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                            int i16 = (i14 * 60) + i15;
                            int i17 = ThemeActivity.this.e0;
                            int i18 = i;
                            pte pteVar2 = pteVar;
                            if (i18 == i17) {
                                ave.r = i16;
                                pteVar2.c(rf6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                                return;
                            }
                            ave.s = i16;
                            pteVar2.c(rf6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        }
                    }, i3, i13, true));
                }
            }
        }
    }

    public final int I0() {
        return this.sensitiveContentRow;
    }

    public final void J0(bed bedVar) {
        c0 c0Var;
        boolean z;
        rb9 rb9Var = this.b;
        if (rb9Var != null && rb9Var.K && (c0Var = this.a) != null) {
            int i = this.sensitiveContentRow;
            boolean z2 = false;
            if (i >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (bedVar != null && bedVar.sensitive_can_change) {
                z2 = true;
            }
            if (z == z2) {
                c0Var.g(i);
            } else {
                O0(true);
            }
        }
    }

    public final void K0(float r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.K0(float, int):void");
    }

    public final boolean L0(int i, boolean z) {
        if (i == oia.U0) {
            return false;
        }
        oia.U0 = i;
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putInt("bubbleRadius", oia.U0);
        edit.commit();
        rc9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof uve) {
                uve uveVar = (uve) view;
                hc2[] cells = uveVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                uveVar.invalidate();
            }
        }
        rc9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof kve) {
                kve kveVar = (kve) view2;
                if (z) {
                    kveVar.requestLayout();
                } else {
                    kveVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != oia.S0) {
            oia.S0 = i;
            oia.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", oia.S0);
                edit.commit();
                ave.N();
                rc9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof uve) {
                        hc2[] cells = ((uve) view).a.getCells();
                        for (int i2 = 0; i2 < cells.length; i2++) {
                            cells[i2].getMessageObject().S1 = false;
                            cells[i2].requestLayout();
                        }
                    }
                }
                N0();
                return true;
            }
        }
        return false;
    }

    public final void N0() {
        int i;
        vue vueVar;
        if (this.s == null) {
            return;
        }
        zue B0 = ave.B0();
        yue i2 = B0.i(false);
        ArrayList arrayList = B0.f0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.T(2);
            this.s.T(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (pm.S1()) {
            i = 18;
        } else {
            i = 16;
        }
        zue B02 = ave.B0();
        if (oia.S0 == i && oia.U0 == 17 && B02.W && B02.c0 == ave.n && (i2 == null || (vueVar = i2.y) == null || "d".equals(vueVar.c))) {
            this.s.u(4);
        } else {
            this.s.T(4);
        }
    }

    public final void O0(boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.O0(boolean):void");
    }

    public final void P0(android.location.Location r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.P0(android.location.Location, boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.dd));
        hashSet.add(Integer.valueOf(ave.xb));
        hashSet.add(Integer.valueOf(ave.wb));
        hashSet.add(Integer.valueOf(ave.vb));
        hashSet.add(Integer.valueOf(ave.ub));
        hashSet.add(Integer.valueOf(ave.Qc));
        hashSet.add(Integer.valueOf(ave.na));
        hashSet.add(Integer.valueOf(ave.nb));
        hashSet.add(Integer.valueOf(ave.mb));
        hashSet.add(Integer.valueOf(ave.qb));
        hashSet.add(Integer.valueOf(ave.pb));
        hashSet.add(Integer.valueOf(ave.ob));
        hashSet.add(Integer.valueOf(ave.lb));
        hashSet.add(Integer.valueOf(ave.Oc));
        hashSet.add(Integer.valueOf(ave.la));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.Cj));
        hashSet.add(Integer.valueOf(ave.Ej));
        hashSet.add(Integer.valueOf(ave.vi));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !ave.j1();
        this.simpleActionBar.setBackButtonImage(2131231249);
        poa poaVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            poaVar.setTitle(rf6.M0(2131752821, "BrowseThemes"));
            voa E = this.simpleActionBar.E();
            a79 a79Var = new a79(2131624251, pm.M(28.0f), pm.M(28.0f), true, null);
            this.a1 = a79Var;
            if (this.c1) {
                a79Var.I(a79Var.e[0] - 1);
            } else {
                a79Var.I(0);
            }
            a79 a79Var2 = this.a1;
            a79Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, a79Var2, pm.M(48.0f), null);
        } else if (b == 0) {
            poaVar.setTitle(rf6.M0(2131752134, "ChatSettings"));
            woa a = this.simpleActionBar.E().a(0, 2131231253);
            this.s = a;
            a.setContentDescription(rf6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232378, rf6.M0(2131744949, "ShareTheme"));
            this.s.e(3, 2131232131, rf6.M0(2131751142, "EditThemeColors"));
            this.s.e(1, 2131232285, rf6.M0(2131751632, "CreateNewThemeMenu"));
            this.s.e(4, 2131232356, rf6.M0(2131743561, "ThemeResetToDefaults"));
            if (getMessagesController().k5 == null) {
                getMessagesController().T0(new pk9(this, (byte) 24));
            }
        } else {
            poaVar.setTitle(rf6.M0(2131753738, null));
        }
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 25));
        this.a = new c0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new l86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ad3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new zs9(this, context, (byte) 14));
        if (b == 0) {
            ad3 ad3Var = new ad3();
            ad3Var.n(350L);
            ad3Var.o(t43.h);
            ad3Var.C = false;
            ad3Var.m = false;
            this.b.setItemAnimator(ad3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            pm.i3(new ive(this, (byte) 0), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        bf bfVar;
        c1d c1dVar;
        int i5;
        int i6;
        if (i == ws7.E4) {
            P0(null, true);
        } else if (i != ws7.I4 && i != ws7.r4) {
            if (i == ws7.a6) {
                c0 c0Var = this.a;
                if (c0Var != null && (i6 = this.browserRow) != -1) {
                    c0Var.g(i6);
                }
            } else if (i == ws7.z4) {
                c0 c0Var2 = this.a;
                if (c0Var2 != null && (i5 = this.y0) != -1) {
                    c0Var2.h(i5, new Object());
                }
            } else if (i == ws7.x4) {
                O0(true);
            } else {
                if (i == ws7.N2) {
                    zue zueVar = (zue) objArr[0];
                    yue yueVar = (yue) objArr[1];
                    if (zueVar == this.h && yueVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().S2);
                        sb.append("/addtheme/");
                        if (yueVar != null) {
                            c1dVar = yueVar.r;
                        } else {
                            c1dVar = zueVar.J;
                        }
                        sb.append(c1dVar.slug);
                        String sb2 = sb.toString();
                        showDialog(new bia(getParentActivity(), null, sb2, false, sb2, false, null));
                        bf bfVar2 = this.r;
                        if (bfVar2 != null) {
                            bfVar2.dismiss();
                        }
                    }
                } else if (i == ws7.O2) {
                    zue zueVar2 = (zue) objArr[0];
                    yue yueVar2 = (yue) objArr[1];
                    if (zueVar2 == this.h && yueVar2 == this.n && (bfVar = this.r) == null) {
                        bfVar.dismiss();
                    }
                } else if (i == ws7.B4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (zue) objArr[0];
                        this.n = (yue) objArr[1];
                        bf bfVar3 = new bf(3, null, getParentActivity());
                        this.r = bfVar3;
                        bfVar3.m0 = true;
                        showDialog(bfVar3, new of8(this, (byte) 12));
                    }
                } else if (i == ws7.C4) {
                    N0();
                    if (this.f == 3) {
                        boolean j1 = ave.j1();
                        boolean z = !j1;
                        if (this.c1 != z) {
                            this.c1 = z;
                            a79 a79Var = this.a1;
                            if (!j1) {
                                i4 = a79Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            a79Var.L(i4);
                            this.s.getIconView().d();
                        }
                        if (this.x0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof ee3) {
                                    ((ee3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == ws7.d5) {
                    int i8 = this.x0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == ws7.Z3 || i == ws7.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            rb9 rb9Var = this.b;
            if (rb9Var != null) {
                rb9Var.n1();
            }
            N0();
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 16, new Class[]{pte.class, vre.class, xi5.class, j01.class, wxe.class, uve.class, kve.class, nve.class, iu7.class, org.telegram.ui.Cells.f.class, pve.class, rre.class, b98.class, njb.class, ee3.class, ct.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        int i = ave.k6;
        arrayList.add(new dwe(this.b, 0, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.b, 0, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.G6;
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        int i3 = ave.H6;
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.b, 0, new Class[]{nve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.a7));
        arrayList.add(new dwe(this.b, 0, new Class[]{nve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.b7));
        arrayList.add(new dwe(this.b, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.b, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Pc));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Fd));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Lb));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hd));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Nb));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Jd));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ob));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ld));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qb));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Yd));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.dc));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Zd));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Yb));
        int i4 = ave.B6;
        arrayList.add(new dwe(this.b, 0, new Class[]{ct.class}, (Paint) null, (Drawable[]) null, (cwe) null, i4));
        int i5 = ave.C6;
        arrayList.add(new dwe(this.b, 0, new Class[]{ct.class}, (Paint) null, (Drawable[]) null, (cwe) null, i5));
        arrayList.addAll(eai.a(new q20(this, (byte) 21), i4, ave.A6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.e().b(this, ws7.E4);
        ws7.e().b(this, ws7.I4);
        ws7.e().b(this, ws7.x4);
        ws7.e().b(this, ws7.z4);
        ws7.e().b(this, ws7.r4);
        ws7.e().b(this, ws7.B4);
        ws7.e().b(this, ws7.C4);
        ws7.e().b(this, ws7.d5);
        getNotificationCenter().b(this, ws7.W3);
        getNotificationCenter().b(this, ws7.Z3);
        getNotificationCenter().b(this, ws7.N2);
        getNotificationCenter().b(this, ws7.O2);
        getNotificationCenter().b(this, ws7.a6);
        if (this.f == 0) {
            ave.l1(this.currentAccount, true);
            ave.C(true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.S0 = false;
        LocationManager locationManager = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
        locationManager.removeUpdates(this.Y0);
        locationManager.removeUpdates(this.Z0);
        ws7.e().n(this, ws7.E4);
        ws7.e().n(this, ws7.I4);
        ws7.e().n(this, ws7.x4);
        ws7.e().n(this, ws7.z4);
        ws7.e().n(this, ws7.r4);
        ws7.e().n(this, ws7.B4);
        ws7.e().n(this, ws7.C4);
        ws7.e().n(this, ws7.d5);
        getNotificationCenter().n(this, ws7.W3);
        getNotificationCenter().n(this, ws7.Z3);
        getNotificationCenter().n(this, ws7.N2);
        getNotificationCenter().n(this, ws7.O2);
        getNotificationCenter().n(this, ws7.a6);
        ave.v1();
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.a != null) {
            O0(true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            pm.a3(getParentActivity(), this.classGuid);
            pm.l3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
