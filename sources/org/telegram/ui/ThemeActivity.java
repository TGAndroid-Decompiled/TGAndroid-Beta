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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements uv7 {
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
    public final ck6 Y0;
    public int Z;
    public final ck6 Z0;
    public c0 a;
    public int a0;
    public pa9 a1;
    private int appIconSelectorRow;
    public kf9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public pje c;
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
    public zie h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public yie n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public ze r;
    public int r0;
    private int raiseToListenRow;
    public tta s;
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
        public zie d;
        public yie e;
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
            float M = nm.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(nm.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (nm.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, nm.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (nm.M(7.0f) * this.c), measuredHeight, nm.M(2.0f), paint);
                canvas.drawCircle((nm.M(7.0f) * this.c) + measuredWidth, measuredHeight, nm.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 != 0 && this.c != 1.0f) {
                paint.setColor(i2);
                canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * nm.M(8.0f), paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(ki6.M0(2131751938, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(62.0f), 1073741824));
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
        this.p0 = fna.B0 ? 1 : 0;
        this.Y0 = new ck6(this, (byte) 2);
        this.Z0 = new ck6(this, (byte) 2);
        this.f = i;
        O0(true);
    }

    public static jr5 A0(ThemeActivity themeActivity) {
        return themeActivity.parentLayout;
    }

    public static jr5 B0(ThemeActivity themeActivity) {
        return themeActivity.parentLayout;
    }

    public static jr5 C0(ThemeActivity themeActivity) {
        return themeActivity.parentLayout;
    }

    public static String F0() {
        int i = aje.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = aje.t;
        int i4 = i3 / 60;
        return ki6.a0("AutoNightUpdateLocationInfo", null, 2131753734, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final wie wieVar, final d8f d8fVar, final Context context) {
        final gj7 w1 = gj7.w1(i);
        final String str = (String) w1.r4.f3.g;
        String str2 = (String) w1.r4.g3.g;
        final int f = w1.r4.V0.f();
        if (!TextUtils.isEmpty(str) && w1.r4.l.f) {
            dz0 h = g59.h(1, wieVar, context, false);
            LinearLayout j = g59.j(context, 1);
            j.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
            j.setClipChildren(false);
            j.setClipToPadding(false);
            h.Q = j;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = nm.M(80.0f);
            int i2 = aje.xi;
            ShapeDrawable I = aje.I(M, aje.u0(i2, wieVar));
            yje M2 = cke.M(i2);
            frameLayout.setBackground(I);
            cke.j(frameLayout, I, M2, null, wieVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231190);
            frameLayout.addView(imageView, nqh.e(50, 50, 17));
            j.addView(frameLayout, nqh.t(80, 80, 1, 0, 20, 0, 8));
            int i3 = aje.d5;
            TextView b = c0i.b(context, 20.0f, i3, true, wieVar);
            b.setText(ki6.M0(2131754292, null));
            b.setGravity(17);
            j.addView(b, nqh.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = c0i.b(context, 14.0f, i3, false, wieVar);
            b2.setText(nm.X2(ki6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            j.addView(b2, nqh.t(-1, -2, 7, 24, 0, 24, 0));
            final v61 v61Var = new v61(wieVar, context, true);
            v61Var.i(ki6.M0(2131754298, null), false, true);
            v61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final v61 v61Var2 = v61.this;
                    if (v61Var2.U) {
                        return;
                    }
                    v61Var2.setLoading(true);
                    final gj7 gj7Var = w1;
                    final String str3 = str;
                    final int i4 = i;
                    final Context context2 = context;
                    final wie wieVar2 = wieVar;
                    final int i5 = f;
                    final d8f d8fVar2 = d8fVar;
                    final dz0[] dz0VarArr = r9;
                    nuh.c(2131624137, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new d8f() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final v61 v61Var3 = v61.this;
                            if (!booleanValue) {
                                v61Var3.setLoading(false);
                                return;
                            }
                            final gj7 gj7Var2 = gj7Var;
                            m6f e2 = gj7Var2.e2();
                            final int i6 = i4;
                            final Context context3 = context2;
                            final wie wieVar3 = wieVar2;
                            final int i7 = i5;
                            final d8f d8fVar3 = d8fVar2;
                            final dz0[] dz0VarArr2 = dz0VarArr;
                            e2.a(str3, null, new d8f() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    v61 v61Var4 = v61.this;
                                    if (l == null) {
                                        v61Var4.setLoading(false);
                                        return;
                                    }
                                    qzc b22 = gj7Var2.b2(l);
                                    if (b22 == null) {
                                        v61Var4.setLoading(false);
                                        return;
                                    }
                                    e T = LaunchActivity.T();
                                    if (T == null) {
                                        v61Var4.setLoading(false);
                                        return;
                                    }
                                    zwf b3 = zwf.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, b22, 0, false, false);
                                    final ny0 ny0Var = new ny0(context3, wieVar3);
                                    final int i8 = i7;
                                    final d8f d8fVar4 = d8fVar3;
                                    ?? r6 = new a8f() {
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
                                            ny0Var.m(false);
                                            d8fVar4.a(Boolean.valueOf(booleanValue2));
                                            e T2 = LaunchActivity.T();
                                            if (booleanValue2 && T2 != null) {
                                                du2.v(null, 2131754294, u41.b0(T2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    ny0Var.P0 = r6;
                                    fy0 fy0Var = ny0Var.H;
                                    if (fy0Var != 0) {
                                        fy0Var.setOnVerifiedAge(r6);
                                    }
                                    ny0Var.B(true);
                                    ny0Var.F0 = false;
                                    ny0Var.p0 = T.getParentActivity();
                                    ny0Var.x(T, b3);
                                    ny0Var.show();
                                    v61Var4.setLoading(false);
                                    dz0VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            j.addView(v61Var, nqh.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final dz0[] dz0VarArr = {h};
            h.D();
            return;
        }
        d8fVar.a(Boolean.TRUE);
    }

    public final void D0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131747892, "NewTheme");
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131751634, "CreateNewThemeAlert");
        alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
        alertDialog$Builder.j(ki6.M0(2131751626, "CreateTheme"), new jje(this, (byte) 1));
        showDialog(zeVar);
    }

    public final void E0() {
        boolean z;
        zie B0 = aje.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new ple(B0, false, 1, z, z2));
    }

    public final void G0(oeb oebVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new jl9(this, oebVar, (byte) 26), parentActivity);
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
            SharedPreferences g1 = gj7.g1();
            boolean z4 = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            fna.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof xfe) {
                ((xfe) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            uc8 uc8Var = new uc8();
            uc8Var.L = this;
            presentFragment(uc8Var);
        } else if (i == this.K) {
            SharedPreferences g12 = gj7.g1();
            boolean z6 = g12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = g12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof xfe) {
                ((xfe) view).setChecked(z7);
            }
        } else if (i == this.I) {
            fna.m0 = !fna.m0;
            SharedPreferences.Editor edit3 = gj7.g1().edit();
            edit3.putBoolean("raise_to_speak", fna.m0);
            edit3.apply();
            if (view instanceof xfe) {
                ((xfe) view).setChecked(fna.m0);
            }
        } else if (i == this.J) {
            fna.o0 = !fna.o0;
            SharedPreferences.Editor edit4 = gj7.g1().edit();
            edit4.putBoolean("next_media_on_tap", fna.o0);
            edit4.apply();
            if (view instanceof xfe) {
                ((xfe) view).setChecked(fna.o0);
            }
        } else if (i == this.raiseToListenRow) {
            fna.n0 = !fna.n0;
            SharedPreferences.Editor edit5 = gj7.g1().edit();
            edit5.putBoolean("raise_to_listen", fna.n0);
            edit5.apply();
            if (view instanceof xfe) {
                ((xfe) view).setChecked(fna.n0);
            }
            if (!fna.n0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof xfe) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((xfe) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
        } else if (i == this.pauseOnRecordRow) {
            fna.z0 = !fna.z0;
            SharedPreferences.Editor edit6 = gj7.g1().edit();
            edit6.putBoolean("pauseMusicOnRecord", fna.z0);
            edit6.apply();
            if (view instanceof xfe) {
                ((xfe) view).setChecked(fna.z0);
            }
        } else if (i == this.pauseOnMediaRow) {
            fna.A0 = !fna.A0;
            SharedPreferences.Editor edit7 = gj7.g1().edit();
            edit7.putBoolean("pauseMusicOnMedia", fna.A0);
            edit7.apply();
            if (view instanceof xfe) {
                ((xfe) view).setChecked(fna.A0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.O) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout j = g59.j(context, 1);
                    CharSequence[] charSequenceArr = {ki6.M0(2131751289, "DistanceUnitsAutomatic"), ki6.M0(2131751288, "DistanceUnitsKilometers"), ki6.M0(2131751287, "DistanceUnitsMiles")};
                    final int i5 = 0;
                    while (i5 < 3) {
                        xa9 xa9Var = new xa9(getParentActivity(), null);
                        float f3 = f2;
                        xa9Var.setPadding(nm.M(f2), 0, nm.M(f3), 0);
                        xa9Var.a(aje.v0(null, aje.a7, false), aje.v0(null, aje.y5, false));
                        CharSequence charSequence = charSequenceArr[i5];
                        if (i5 == fna.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        xa9Var.b(charSequence, z3);
                        int i6 = aje.c6;
                        wu9 d0 = aje.d0(aje.v0(null, i6, false), 2, -1);
                        yje M = cke.M(i6);
                        xa9Var.setBackground(d0);
                        cke.j(xa9Var, d0, null, M, null);
                        j.addView(xa9Var);
                        xa9Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        fna.o1 = i7;
                                        SharedPreferences.Editor edit8 = gj7.g1().edit();
                                        edit8.putInt("distanceSystemType", fna.o1);
                                        edit8.apply();
                                        ki6.g0 = null;
                                        themeActivity.W0 = true;
                                        kg9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        fna.k0 = i7;
                                        SharedPreferences.Editor edit9 = gj7.g1().edit();
                                        edit9.putInt("searchEngineType", fna.k0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        kg9 N2 = themeActivity.b.N(themeActivity.P);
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
                    alertDialog$Builder.a.V = ki6.M0(2131751286, "DistanceUnitsTitle");
                    alertDialog$Builder.n(j);
                    alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
                    ze zeVar = alertDialog$Builder.a;
                    atomicReference.set(zeVar);
                    showDialog(zeVar);
                }
            } else if (i == this.P) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout j2 = g59.j(context, 1);
                    ArrayList b = f4a.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i7 = 0; i7 < size; i7++) {
                        charSequenceArr2[i7] = ((f4a) b.get(i7)).a;
                        xa9 xa9Var2 = new xa9(getParentActivity(), null);
                        xa9Var2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        xa9Var2.a(aje.v0(null, aje.a7, false), aje.v0(null, aje.y5, false));
                        CharSequence charSequence2 = charSequenceArr2[i7];
                        if (i7 == fna.k0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        xa9Var2.b(charSequence2, z2);
                        int i8 = aje.c6;
                        wu9 d02 = aje.d0(aje.v0(null, i8, false), 2, -1);
                        yje M2 = cke.M(i8);
                        xa9Var2.setBackground(d02);
                        cke.j(xa9Var2, d02, null, M2, null);
                        j2.addView(xa9Var2);
                        xa9Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        fna.o1 = i72;
                                        SharedPreferences.Editor edit8 = gj7.g1().edit();
                                        edit8.putInt("distanceSystemType", fna.o1);
                                        edit8.apply();
                                        ki6.g0 = null;
                                        themeActivity.W0 = true;
                                        kg9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        fna.k0 = i72;
                                        SharedPreferences.Editor edit9 = gj7.g1().edit();
                                        edit9.putInt("searchEngineType", fna.k0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        kg9 N2 = themeActivity.b.N(themeActivity.P);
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
                    alertDialog$Builder2.a.V = ki6.M0(2131745361, null);
                    alertDialog$Builder2.n(j2);
                    alertDialog$Builder2.g(ki6.M0(2131752532, "Cancel"), null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(zeVar2);
                    showDialog(zeVar2);
                }
            } else if (i == this.Q) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout j3 = g59.j(context, 1);
                    xa9 xa9Var3 = new xa9(getParentActivity(), null);
                    xa9Var3.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                    int i9 = aje.a7;
                    int v0 = aje.v0(null, i9, false);
                    int i10 = aje.y5;
                    xa9Var3.a(v0, aje.v0(null, i10, false));
                    xa9Var3.b(ki6.M0(2131748072, null), !fna.p0);
                    int i11 = aje.c6;
                    wu9 d03 = aje.d0(aje.v0(null, i11, false), 2, -1);
                    yje M3 = cke.M(i11);
                    xa9Var3.setBackground(d03);
                    cke.j(xa9Var3, d03, null, M3, null);
                    j3.addView(xa9Var3);
                    xa9Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    fna.p0 = false;
                                    fna.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    kg9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    nuh.c(2131624141, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new jl9(themeActivity, atomicReference4, (byte) 25));
                                    fna.p0 = true;
                                    fna.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    kg9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    xa9 xa9Var4 = new xa9(getParentActivity(), null);
                    xa9Var4.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                    xa9Var4.a(aje.v0(null, i9, false), aje.v0(null, i10, false));
                    String M03 = ki6.M0(2131748069, null);
                    String M04 = ki6.M0(2131748070, null);
                    boolean z8 = fna.p0;
                    xa9Var4.a.setText(M03);
                    TextView textView = xa9Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    xa9Var4.c.a(z8, false);
                    wu9 d04 = aje.d0(aje.v0(null, i11, false), 2, -1);
                    yje M4 = cke.M(i11);
                    xa9Var4.setBackground(d04);
                    cke.j(xa9Var4, d04, null, M4, null);
                    j3.addView(xa9Var4);
                    xa9Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    fna.p0 = false;
                                    fna.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    kg9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    nuh.c(2131624141, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new jl9(themeActivity, atomicReference4, (byte) 25));
                                    fna.p0 = true;
                                    fna.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    kg9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.V = ki6.M0(2131748073, null);
                    alertDialog$Builder3.n(j3);
                    alertDialog$Builder3.g(ki6.M0(2131752532, "Cancel"), null);
                    ze zeVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(zeVar3);
                    showDialog(zeVar3);
                }
            } else if (i == this.H) {
                fna.s0 = !fna.s0;
                SharedPreferences.Editor edit8 = gj7.g1().edit();
                edit8.putBoolean("direct_share", fna.s0);
                edit8.apply();
                asa.o(org.telegram.messenger.a.b);
                sy6.e0(b6f.w0).p();
                if (view instanceof xfe) {
                    ((xfe) view).setChecked(fna.s0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().n5()) {
                    oeb oebVar = new oeb(this, view, (byte) 24);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.V = ki6.M0(2131751736, null);
                    alertDialog$Builder4.a.X = ki6.M0(2131751737, null);
                    alertDialog$Builder4.j(ki6.M0(2131751740, null), new dx9(this, oebVar, (byte) 13));
                    alertDialog$Builder4.g(ki6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().Z4(false);
                if (view instanceof xfe) {
                    ((xfe) view).setChecked(getMessagesController().n5());
                }
            } else if (i != this.T) {
                if (i == this.U) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.V = ki6.M0(2131744818, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{ki6.M0(2131751523, "Default"), ki6.M0(2131744814, "SortFirstName"), ki6.M0(2131744813, "SortLastName")}, new cy3(this, i, (byte) 2));
                        alertDialog$Builder5.g(ki6.M0(2131752532, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.nightThemeRow) {
                    if ((ki6.a0 && f <= nm.M(76.0f)) || (!ki6.a0 && f >= view.getMeasuredWidth() - nm.M(76.0f))) {
                        kx7 kx7Var = (kx7) view;
                        if (aje.o == 0) {
                            aje.o = 2;
                            kx7Var.setChecked(true);
                        } else {
                            aje.o = 0;
                            kx7Var.setChecked(false);
                        }
                        aje.v1();
                        aje.B(true);
                        if (aje.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = aje.A0();
                        } else {
                            M0 = ki6.M0(2131753737, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i12 = aje.o;
                            if (i12 == 1) {
                                M02 = ki6.M0(2131753741, "AutoNightScheduled");
                            } else if (i12 == 3) {
                                M02 = ki6.M0(2131753740, "AutoNightSystemDefault");
                            } else {
                                M02 = ki6.M0(2131753750, "AutoNightAdaptive");
                            }
                            M0 = ss6.o(M02, " ", M0);
                        }
                        kx7Var.b(ki6.M0(2131753738, "AutoNightTheme"), M0, 2131231856, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((ki6.a0 && f <= nm.M(76.0f)) || (!ki6.a0 && f >= view.getMeasuredWidth() - nm.M(76.0f))) {
                        kx7 kx7Var2 = (kx7) view;
                        gj7 messagesController = getMessagesController();
                        v4d v4dVar = messagesController.w5;
                        if (v4dVar != null) {
                            messagesController.Q5(!v4dVar.open_external_browser, v4dVar.display_close_button);
                        }
                        kx7Var2.setChecked(getMessagesController().W2());
                        return;
                    }
                    presentFragment(new yuf(null));
                } else if (i == this.V) {
                    if (aje.o != 0) {
                        aje.o = 0;
                        O0(true);
                        aje.B(false);
                    }
                } else if (i == this.W) {
                    if (aje.o != 1) {
                        aje.o = 1;
                        if (aje.p) {
                            P0(null, true);
                        }
                        O0(true);
                        aje.B(false);
                    }
                } else if (i == this.X) {
                    if (aje.o != 2) {
                        aje.o = 2;
                        O0(true);
                        aje.B(false);
                    }
                } else if (i == this.Y) {
                    if (aje.o != 3) {
                        aje.o = 3;
                        O0(true);
                        aje.B(false);
                    }
                } else if (i == this.b0) {
                    boolean z9 = !aje.p;
                    aje.p = z9;
                    ((xfe) view).setChecked(z9);
                    O0(true);
                    if (aje.p) {
                        P0(null, true);
                    }
                    aje.B(false);
                } else if (i != this.e0 && i != this.f0) {
                    if (i == this.c0) {
                        P0(null, true);
                    } else if (i == this.createNewThemeRow) {
                        D0();
                    } else if (i == this.F0) {
                        E0();
                    } else if (i == this.stickersRow) {
                        presentFragment(new StickersActivity(0, null));
                    } else if (i == this.H0) {
                        presentFragment(new xwa());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new kf6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.e0) {
                        i2 = aje.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = aje.s;
                        i3 = i2 / 60;
                    }
                    int i13 = i2 - (i3 * 60);
                    final rhe rheVar = (rhe) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                            int i16 = (i14 * 60) + i15;
                            int i17 = ThemeActivity.this.e0;
                            int i18 = i;
                            rhe rheVar2 = rheVar;
                            if (i18 == i17) {
                                aje.r = i16;
                                rheVar2.c(ki6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                                return;
                            }
                            aje.s = i16;
                            rheVar2.c(ki6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        }
                    }, i3, i13, true));
                }
            }
        }
    }

    public final int I0() {
        return this.sensitiveContentRow;
    }

    public final void J0(f3d f3dVar) {
        c0 c0Var;
        boolean z;
        kf9 kf9Var = this.b;
        if (kf9Var != null && kf9Var.K && (c0Var = this.a) != null) {
            int i = this.sensitiveContentRow;
            boolean z2 = false;
            if (i >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (f3dVar != null && f3dVar.sensitive_can_change) {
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
        if (i == fna.U0) {
            return false;
        }
        fna.U0 = i;
        SharedPreferences.Editor edit = gj7.g1().edit();
        edit.putInt("bubbleRadius", fna.U0);
        edit.commit();
        kg9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof vje) {
                vje vjeVar = (vje) view;
                od2[] cells = vjeVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                vjeVar.invalidate();
            }
        }
        kg9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof lje) {
                lje ljeVar = (lje) view2;
                if (z) {
                    ljeVar.requestLayout();
                } else {
                    ljeVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != fna.S0) {
            fna.S0 = i;
            fna.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", fna.S0);
                edit.commit();
                aje.N();
                kg9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof vje) {
                        od2[] cells = ((vje) view).a.getCells();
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
        vie vieVar;
        if (this.s == null) {
            return;
        }
        zie B0 = aje.B0();
        yie i2 = B0.i(false);
        ArrayList arrayList = B0.f0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.S(2);
            this.s.S(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (nm.S1()) {
            i = 18;
        } else {
            i = 16;
        }
        zie B02 = aje.B0();
        if (fna.S0 == i && fna.U0 == 17 && B02.W && B02.c0 == aje.n && (i2 == null || (vieVar = i2.y) == null || "d".equals(vieVar.c))) {
            this.s.u(4);
        } else {
            this.s.S(4);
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
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.dd));
        hashSet.add(Integer.valueOf(aje.xb));
        hashSet.add(Integer.valueOf(aje.wb));
        hashSet.add(Integer.valueOf(aje.vb));
        hashSet.add(Integer.valueOf(aje.ub));
        hashSet.add(Integer.valueOf(aje.Qc));
        hashSet.add(Integer.valueOf(aje.na));
        hashSet.add(Integer.valueOf(aje.nb));
        hashSet.add(Integer.valueOf(aje.mb));
        hashSet.add(Integer.valueOf(aje.qb));
        hashSet.add(Integer.valueOf(aje.pb));
        hashSet.add(Integer.valueOf(aje.ob));
        hashSet.add(Integer.valueOf(aje.lb));
        hashSet.add(Integer.valueOf(aje.Oc));
        hashSet.add(Integer.valueOf(aje.la));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.Cj));
        hashSet.add(Integer.valueOf(aje.Ej));
        hashSet.add(Integer.valueOf(aje.vi));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !aje.j1();
        this.simpleActionBar.setBackButtonImage(2131231249);
        mta mtaVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            mtaVar.setTitle(ki6.M0(2131752821, "BrowseThemes"));
            sta E = this.simpleActionBar.E();
            pa9 pa9Var = new pa9(2131624251, nm.M(28.0f), nm.M(28.0f), true, null);
            this.a1 = pa9Var;
            if (this.c1) {
                pa9Var.I(pa9Var.e[0] - 1);
            } else {
                pa9Var.I(0);
            }
            pa9 pa9Var2 = this.a1;
            pa9Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, pa9Var2, nm.M(48.0f), null);
        } else if (b == 0) {
            mtaVar.setTitle(ki6.M0(2131752134, "ChatSettings"));
            tta a = this.simpleActionBar.E().a(0, 2131231253);
            this.s = a;
            a.setContentDescription(ki6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232378, ki6.M0(2131744982, "ShareTheme"));
            this.s.e(3, 2131232131, ki6.M0(2131751142, "EditThemeColors"));
            this.s.e(1, 2131232285, ki6.M0(2131751632, "CreateNewThemeMenu"));
            this.s.e(4, 2131232356, ki6.M0(2131743597, "ThemeResetToDefaults"));
            if (getMessagesController().k5 == null) {
                getMessagesController().T0(new mo9(this, (byte) 24));
            }
        } else {
            mtaVar.setTitle(ki6.M0(2131753738, null));
        }
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new kje(this));
        this.a = new c0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new tb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((qe3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new dx9(this, context, (byte) 14));
        if (b == 0) {
            qe3 qe3Var = new qe3();
            qe3Var.n(350L);
            qe3Var.o(h63.h);
            qe3Var.C = false;
            qe3Var.m = false;
            this.b.setItemAnimator(qe3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            nm.i3(new ije(this, (byte) 0), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        ze zeVar;
        TLRPC.TL_theme tL_theme;
        int i5;
        int i6;
        if (i == yv7.E4) {
            P0(null, true);
        } else if (i != yv7.I4 && i != yv7.r4) {
            if (i == yv7.a6) {
                c0 c0Var = this.a;
                if (c0Var != null && (i6 = this.browserRow) != -1) {
                    c0Var.g(i6);
                }
            } else if (i == yv7.z4) {
                c0 c0Var2 = this.a;
                if (c0Var2 != null && (i5 = this.y0) != -1) {
                    c0Var2.h(i5, new Object());
                }
            } else if (i == yv7.x4) {
                O0(true);
            } else {
                if (i == yv7.N2) {
                    zie zieVar = (zie) objArr[0];
                    yie yieVar = (yie) objArr[1];
                    if (zieVar == this.h && yieVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().S2);
                        sb.append("/addtheme/");
                        if (yieVar != null) {
                            tL_theme = yieVar.r;
                        } else {
                            tL_theme = zieVar.J;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new rma(getParentActivity(), null, sb2, false, sb2, false, null));
                        ze zeVar2 = this.r;
                        if (zeVar2 != null) {
                            zeVar2.dismiss();
                        }
                    }
                } else if (i == yv7.O2) {
                    zie zieVar2 = (zie) objArr[0];
                    yie yieVar2 = (yie) objArr[1];
                    if (zieVar2 == this.h && yieVar2 == this.n && (zeVar = this.r) == null) {
                        zeVar.dismiss();
                    }
                } else if (i == yv7.B4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (zie) objArr[0];
                        this.n = (yie) objArr[1];
                        ze zeVar3 = new ze(3, null, getParentActivity());
                        this.r = zeVar3;
                        zeVar3.m0 = true;
                        showDialog(zeVar3, new ri8(this, (byte) 12));
                    }
                } else if (i == yv7.C4) {
                    N0();
                    if (this.f == 3) {
                        boolean j1 = aje.j1();
                        boolean z = !j1;
                        if (this.c1 != z) {
                            this.c1 = z;
                            pa9 pa9Var = this.a1;
                            if (!j1) {
                                i4 = pa9Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            pa9Var.L(i4);
                            this.s.getIconView().d();
                        }
                        if (this.x0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof uf3) {
                                    ((uf3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == yv7.d5) {
                    int i8 = this.x0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == yv7.Z3 || i == yv7.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            kf9 kf9Var = this.b;
            if (kf9Var != null) {
                kf9Var.n1();
            }
            N0();
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 16, new Class[]{rhe.class, xfe.class, zl5.class, t01.class, cme.class, vje.class, lje.class, oje.class, kx7.class, org.telegram.ui.Cells.f.class, qje.class, tfe.class, wb8.class, qob.class, uf3.class, at.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        int i = aje.k6;
        arrayList.add(new eke(this.b, 0, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.b, 0, new Class[]{tfe.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, i));
        int i2 = aje.G6;
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        int i3 = aje.H6;
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.b, 0, new Class[]{oje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.a7));
        arrayList.add(new eke(this.b, 0, new Class[]{oje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.b7));
        arrayList.add(new eke(this.b, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.b, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Pc));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Fd));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Lb));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Hd));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Nb));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Jd));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Ob));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Ld));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Qb));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Yd));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.dc));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Zd));
        arrayList.add(new eke(this.b, 0, new Class[]{vje.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Yb));
        int i4 = aje.B6;
        arrayList.add(new eke(this.b, 0, new Class[]{at.class}, (Paint) null, (Drawable[]) null, (dke) null, i4));
        int i5 = aje.C6;
        arrayList.add(new eke(this.b, 0, new Class[]{at.class}, (Paint) null, (Drawable[]) null, (dke) null, i5));
        arrayList.addAll(sxh.a(new v20(this, (byte) 21), i4, aje.A6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        yv7.e().b(this, yv7.E4);
        yv7.e().b(this, yv7.I4);
        yv7.e().b(this, yv7.x4);
        yv7.e().b(this, yv7.z4);
        yv7.e().b(this, yv7.r4);
        yv7.e().b(this, yv7.B4);
        yv7.e().b(this, yv7.C4);
        yv7.e().b(this, yv7.d5);
        getNotificationCenter().b(this, yv7.W3);
        getNotificationCenter().b(this, yv7.Z3);
        getNotificationCenter().b(this, yv7.N2);
        getNotificationCenter().b(this, yv7.O2);
        getNotificationCenter().b(this, yv7.a6);
        if (this.f == 0) {
            aje.l1(this.currentAccount, true);
            aje.C(true);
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
        yv7.e().n(this, yv7.E4);
        yv7.e().n(this, yv7.I4);
        yv7.e().n(this, yv7.x4);
        yv7.e().n(this, yv7.z4);
        yv7.e().n(this, yv7.r4);
        yv7.e().n(this, yv7.B4);
        yv7.e().n(this, yv7.C4);
        yv7.e().n(this, yv7.d5);
        getNotificationCenter().n(this, yv7.W3);
        getNotificationCenter().n(this, yv7.Z3);
        getNotificationCenter().n(this, yv7.N2);
        getNotificationCenter().n(this, yv7.O2);
        getNotificationCenter().n(this, yv7.a6);
        aje.v1();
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
            nm.a3(getParentActivity(), this.classGuid);
            nm.l3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
