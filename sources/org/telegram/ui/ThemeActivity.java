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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements qv7 {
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
    public int M0;
    public int N;
    public int N0;
    public int O;
    public int O0;
    public int P;
    public boolean P0;
    public int Q;
    public int Q0;
    public int R;
    public boolean R0;
    public int S;
    public boolean S0;
    public int T;
    public boolean T0;
    public int U;
    public boolean U0;
    public int V;
    public final ck6 V0;
    public int W;
    public final ck6 W0;
    public int X;
    public gb9 X0;
    public int Y;
    public boolean Y0;
    public int Z;
    public boolean Z0;
    public f0 a;
    public int a0;
    private int appIconSelectorRow;
    public gg9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public vyb c;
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
    public fyb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public eyb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public de r;
    public int r0;
    private int raiseToListenRow;
    public lva s;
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
        public fyb d;
        public eyb e;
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
            float M = bm.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (bm.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, bm.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (bm.M(7.0f) * this.c), measuredHeight, bm.M(2.0f), paint);
                canvas.drawCircle((bm.M(7.0f) * this.c) + measuredWidth, measuredHeight, bm.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 != 0 && this.c != 1.0f) {
                paint.setColor(i2);
                canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * bm.M(8.0f), paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(ki6.M0(2131751974, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(62.0f), 1073741824));
        }

        public void setCheckedState(float f) {
            this.c = f;
            invalidate();
        }
    }

    public ThemeActivity(int i) {
        super(null);
        int i2;
        this.d = new ArrayList();
        this.e = new ArrayList();
        if (joa.C0) {
            i2 = 1;
        } else if (joa.D0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        this.m0 = i2;
        this.V0 = new ck6(this, (byte) 2);
        this.W0 = new ck6(this, (byte) 2);
        this.f = i;
        H0(true);
    }

    public static void J0(final int i, final cyb cybVar, final cnc cncVar, final Context context) {
        final oj7 s1 = oj7.s1(i);
        final String str = s1.n4.Y2.f;
        String str2 = s1.n4.Z2.f;
        final int f = s1.n4.O0.f();
        if (!TextUtils.isEmpty(str) && s1.n4.l.f) {
            vy0 g = ss9.g(1, cybVar, context, false);
            LinearLayout i2 = ss9.i(context, 1);
            i2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
            g.N = i2;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = bm.M(80.0f);
            int i3 = gyb.xi;
            ShapeDrawable H = gyb.H(M, gyb.u0(i3, cybVar));
            ezb M2 = izb.M(i3);
            frameLayout.setBackground(H);
            izb.j(frameLayout, H, M2, null, cybVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231188);
            frameLayout.addView(imageView, l3f.e(50, 50, 17));
            i2.addView(frameLayout, l3f.t(80, 80, 1, 0, 20, 0, 8));
            int i4 = gyb.d5;
            TextView b = obf.b(context, 20.0f, i4, true, cybVar);
            b.setText(ki6.M0(2131754292, null));
            b.setGravity(17);
            i2.addView(b, l3f.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = obf.b(context, 14.0f, i4, false, cybVar);
            b2.setText(bm.V2(ki6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            i2.addView(b2, l3f.t(-1, -2, 7, 24, 0, 24, 0));
            final o61 o61Var = new o61(cybVar, context, true);
            o61Var.i(ki6.M0(2131754298, null), false, true);
            o61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final o61 o61Var2 = o61.this;
                    if (o61Var2.R) {
                        return;
                    }
                    o61Var2.setLoading(true);
                    final oj7 oj7Var = s1;
                    final String str3 = str;
                    final int i5 = i;
                    final Context context2 = context;
                    final cyb cybVar2 = cybVar;
                    final int i6 = f;
                    final cnc cncVar2 = cncVar;
                    final vy0[] vy0VarArr = r9;
                    b7f.c(2131624120, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new cnc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final o61 o61Var3 = o61.this;
                            if (!booleanValue) {
                                o61Var3.setLoading(false);
                                return;
                            }
                            final oj7 oj7Var2 = oj7Var;
                            vlc a2 = oj7Var2.a2();
                            final int i7 = i5;
                            final Context context3 = context2;
                            final cyb cybVar3 = cybVar2;
                            final int i8 = i6;
                            final cnc cncVar3 = cncVar2;
                            final vy0[] vy0VarArr2 = vy0VarArr;
                            a2.a(str3, null, new cnc() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    o61 o61Var4 = o61.this;
                                    if (l == null) {
                                        o61Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User X1 = oj7Var2.X1(l);
                                    if (X1 == null) {
                                        o61Var4.setLoading(false);
                                        return;
                                    }
                                    e S = LaunchActivity.S();
                                    if (S == null) {
                                        o61Var4.setLoading(false);
                                        return;
                                    }
                                    mad b3 = mad.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                    final fy0 fy0Var = new fy0(context3, cybVar3);
                                    final int i9 = i8;
                                    final cnc cncVar4 = cncVar3;
                                    ?? r6 = new zmc() {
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
                                            fy0Var.m(false);
                                            cncVar4.a(Boolean.valueOf(booleanValue2));
                                            e S2 = LaunchActivity.S();
                                            if (booleanValue2 && S2 != null) {
                                                zu2.u(null, 2131754294, m41.b0(S2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    fy0Var.M0 = r6;
                                    xx0 xx0Var = fy0Var.E;
                                    if (xx0Var != 0) {
                                        xx0Var.setOnVerifiedAge(r6);
                                    }
                                    fy0Var.B(true);
                                    fy0Var.C0 = false;
                                    fy0Var.m0 = S.getParentActivity();
                                    fy0Var.x(S, b3);
                                    fy0Var.show();
                                    o61Var4.setLoading(false);
                                    vy0VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            i2.addView(o61Var, l3f.t(-1, 48, 7, 2, 29, 2, 14));
            g.show();
            final vy0[] vy0VarArr = {g};
            g.G();
            return;
        }
        cncVar.a(Boolean.TRUE);
    }

    public static int d0(ThemeActivity themeActivity) {
        return themeActivity.bubbleRadiusRow;
    }

    public static int n0(ThemeActivity themeActivity) {
        return themeActivity.textSizeRow;
    }

    public static String y0() {
        int i = gyb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = gyb.t;
        int i4 = i3 / 60;
        return ki6.a0("AutoNightUpdateLocationInfo", null, 2131753766, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final void A0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        boolean z;
        String M0;
        String M02;
        boolean z2;
        boolean z3;
        if (i == this.O) {
            SharedPreferences e1 = oj7.e1();
            boolean z4 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            joa.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof evb) {
                ((evb) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            ad8 ad8Var = new ad8();
            ad8Var.I = this;
            presentFragment(ad8Var);
        } else if (i == this.H) {
            SharedPreferences e12 = oj7.e1();
            boolean z6 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof evb) {
                ((evb) view).setChecked(z7);
            }
        } else if (i == this.F) {
            joa.n0 = !joa.n0;
            SharedPreferences.Editor edit3 = oj7.e1().edit();
            edit3.putBoolean("raise_to_speak", joa.n0);
            edit3.apply();
            if (view instanceof evb) {
                ((evb) view).setChecked(joa.n0);
            }
        } else if (i == this.G) {
            joa.p0 = !joa.p0;
            SharedPreferences.Editor edit4 = oj7.e1().edit();
            edit4.putBoolean("next_media_on_tap", joa.p0);
            edit4.apply();
            if (view instanceof evb) {
                ((evb) view).setChecked(joa.p0);
            }
        } else if (i == this.raiseToListenRow) {
            joa.o0 = !joa.o0;
            SharedPreferences.Editor edit5 = oj7.e1().edit();
            edit5.putBoolean("raise_to_listen", joa.o0);
            edit5.apply();
            if (view instanceof evb) {
                ((evb) view).setChecked(joa.o0);
            }
            if (!joa.o0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof evb) {
                        this.b.getClass();
                        if (RecyclerView.T(childAt) == this.F) {
                            ((evb) childAt).setChecked(false);
                        }
                    }
                }
            }
            H0(false);
        } else if (i == this.pauseOnRecordRow) {
            joa.A0 = !joa.A0;
            SharedPreferences.Editor edit6 = oj7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", joa.A0);
            edit6.apply();
            if (view instanceof evb) {
                ((evb) view).setChecked(joa.A0);
            }
        } else if (i == this.pauseOnMediaRow) {
            joa.B0 = !joa.B0;
            SharedPreferences.Editor edit7 = oj7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", joa.B0);
            edit7.apply();
            if (view instanceof evb) {
                ((evb) view).setChecked(joa.B0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.L) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout i5 = ss9.i(context, 1);
                    CharSequence[] charSequenceArr = {ki6.M0(2131751325, "DistanceUnitsAutomatic"), ki6.M0(2131751324, "DistanceUnitsKilometers"), ki6.M0(2131751323, "DistanceUnitsMiles")};
                    final int i6 = 0;
                    while (i6 < 3) {
                        ob9 ob9Var = new ob9(getParentActivity(), null);
                        float f3 = f2;
                        ob9Var.setPadding(bm.M(f2), 0, bm.M(f3), 0);
                        ob9Var.a(gyb.v0(null, gyb.a7, false), gyb.v0(null, gyb.y5, false));
                        CharSequence charSequence = charSequenceArr[i6];
                        if (i6 == joa.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ob9Var.b(charSequence, z3);
                        int i7 = gyb.c6;
                        zv9 c0 = gyb.c0(gyb.v0(null, i7, false), 2, -1);
                        ezb M = izb.M(i7);
                        ob9Var.setBackground(c0);
                        izb.j(ob9Var, c0, null, M, null);
                        i5.addView(ob9Var);
                        ob9Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        joa.o1 = i8;
                                        SharedPreferences.Editor edit8 = oj7.e1().edit();
                                        edit8.putInt("distanceSystemType", joa.o1);
                                        edit8.apply();
                                        ki6.g0 = null;
                                        themeActivity.T0 = true;
                                        hh9 M2 = themeActivity.b.M(themeActivity.L);
                                        if (M2 != null) {
                                            themeActivity.a.t(M2, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        joa.l0 = i8;
                                        SharedPreferences.Editor edit9 = oj7.e1().edit();
                                        edit9.putInt("searchEngineType", joa.l0);
                                        edit9.apply();
                                        themeActivity.U0 = true;
                                        hh9 M3 = themeActivity.b.M(themeActivity.M);
                                        if (M3 != null) {
                                            themeActivity.a.t(M3, themeActivity.M);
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
                    alertDialog$Builder.a.S = ki6.M0(2131751322, "DistanceUnitsTitle");
                    alertDialog$Builder.n(i5);
                    alertDialog$Builder.g(ki6.M0(2131752564, "Cancel"), null);
                    de deVar = alertDialog$Builder.a;
                    atomicReference.set(deVar);
                    showDialog(deVar);
                }
            } else if (i == this.M) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout i8 = ss9.i(context, 1);
                    ArrayList b = b5a.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i9 = 0; i9 < size; i9++) {
                        charSequenceArr2[i9] = ((b5a) b.get(i9)).a;
                        ob9 ob9Var2 = new ob9(getParentActivity(), null);
                        ob9Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        ob9Var2.a(gyb.v0(null, gyb.a7, false), gyb.v0(null, gyb.y5, false));
                        CharSequence charSequence2 = charSequenceArr2[i9];
                        if (i9 == joa.l0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ob9Var2.b(charSequence2, z2);
                        int i10 = gyb.c6;
                        zv9 c02 = gyb.c0(gyb.v0(null, i10, false), 2, -1);
                        ezb M2 = izb.M(i10);
                        ob9Var2.setBackground(c02);
                        izb.j(ob9Var2, c02, null, M2, null);
                        i8.addView(ob9Var2);
                        ob9Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        joa.o1 = i82;
                                        SharedPreferences.Editor edit8 = oj7.e1().edit();
                                        edit8.putInt("distanceSystemType", joa.o1);
                                        edit8.apply();
                                        ki6.g0 = null;
                                        themeActivity.T0 = true;
                                        hh9 M22 = themeActivity.b.M(themeActivity.L);
                                        if (M22 != null) {
                                            themeActivity.a.t(M22, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        joa.l0 = i82;
                                        SharedPreferences.Editor edit9 = oj7.e1().edit();
                                        edit9.putInt("searchEngineType", joa.l0);
                                        edit9.apply();
                                        themeActivity.U0 = true;
                                        hh9 M3 = themeActivity.b.M(themeActivity.M);
                                        if (M3 != null) {
                                            themeActivity.a.t(M3, themeActivity.M);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                }
                            }
                        });
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder2.a.S = ki6.M0(2131745439, null);
                    alertDialog$Builder2.n(i8);
                    alertDialog$Builder2.g(ki6.M0(2131752564, "Cancel"), null);
                    de deVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(deVar2);
                    showDialog(deVar2);
                }
            } else if (i == this.N) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout i11 = ss9.i(context, 1);
                    ob9 ob9Var3 = new ob9(getParentActivity(), null);
                    ob9Var3.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    int i12 = gyb.a7;
                    int v0 = gyb.v0(null, i12, false);
                    int i13 = gyb.y5;
                    ob9Var3.a(v0, gyb.v0(null, i13, false));
                    ob9Var3.b(ki6.M0(2131748149, null), !joa.q0);
                    int i14 = gyb.c6;
                    zv9 c03 = gyb.c0(gyb.v0(null, i14, false), 2, -1);
                    ezb M3 = izb.M(i14);
                    ob9Var3.setBackground(c03);
                    izb.j(ob9Var3, c03, null, M3, null);
                    i11.addView(ob9Var3);
                    ob9Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    joa.q0 = false;
                                    joa.x();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    hh9 M4 = themeActivity.b.M(themeActivity.N);
                                    if (M4 != null) {
                                        themeActivity.a.t(M4, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    b7f.c(2131624124, 2131746952, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new wo9(themeActivity, atomicReference4, (byte) 20));
                                    joa.q0 = true;
                                    joa.x();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    hh9 M5 = themeActivity.b.M(themeActivity.N);
                                    if (M5 != null) {
                                        themeActivity.a.t(M5, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ob9 ob9Var4 = new ob9(getParentActivity(), null);
                    ob9Var4.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    ob9Var4.a(gyb.v0(null, i12, false), gyb.v0(null, i13, false));
                    String M03 = ki6.M0(2131748146, null);
                    String M04 = ki6.M0(2131748147, null);
                    boolean z8 = joa.q0;
                    ob9Var4.a.setText(M03);
                    TextView textView = ob9Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    ob9Var4.c.a(z8, false);
                    zv9 c04 = gyb.c0(gyb.v0(null, i14, false), 2, -1);
                    ezb M4 = izb.M(i14);
                    ob9Var4.setBackground(c04);
                    izb.j(ob9Var4, c04, null, M4, null);
                    i11.addView(ob9Var4);
                    ob9Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    joa.q0 = false;
                                    joa.x();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    hh9 M42 = themeActivity.b.M(themeActivity.N);
                                    if (M42 != null) {
                                        themeActivity.a.t(M42, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    b7f.c(2131624124, 2131746952, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new wo9(themeActivity, atomicReference4, (byte) 20));
                                    joa.q0 = true;
                                    joa.x();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    hh9 M5 = themeActivity.b.M(themeActivity.N);
                                    if (M5 != null) {
                                        themeActivity.a.t(M5, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.S = ki6.M0(2131748150, null);
                    alertDialog$Builder3.n(i11);
                    alertDialog$Builder3.g(ki6.M0(2131752564, "Cancel"), null);
                    de deVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(deVar3);
                    showDialog(deVar3);
                }
            } else if (i == this.E) {
                joa.t0 = !joa.t0;
                SharedPreferences.Editor edit8 = oj7.e1().edit();
                edit8.putBoolean("direct_share", joa.t0);
                edit8.apply();
                zta.o(org.telegram.messenger.a.b);
                sy6.d0(ilc.t0).o();
                if (view instanceof evb) {
                    ((evb) view).setChecked(joa.t0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().h5()) {
                    cpb cpbVar = new cpb(this, view, (byte) 4);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.S = ki6.M0(2131751772, null);
                    alertDialog$Builder4.a.U = ki6.M0(2131751773, null);
                    alertDialog$Builder4.j(ki6.M0(2131751776, null), new a1a(this, cpbVar, (byte) 11));
                    alertDialog$Builder4.g(ki6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().T4(false);
                if (view instanceof evb) {
                    ((evb) view).setChecked(getMessagesController().h5());
                }
            } else if (i != this.Q) {
                if (i == this.R) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.S = ki6.M0(2131744925, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{ki6.M0(2131751559, "Default"), ki6.M0(2131744921, "SortFirstName"), ki6.M0(2131744920, "SortLastName")}, new px3(this, i, (byte) 2));
                        alertDialog$Builder5.g(ki6.M0(2131752564, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.nightThemeRow) {
                    if ((ki6.a0 && f <= bm.M(76.0f)) || (!ki6.a0 && f >= view.getMeasuredWidth() - bm.M(76.0f))) {
                        fx7 fx7Var = (fx7) view;
                        if (gyb.o == 0) {
                            gyb.o = 2;
                            fx7Var.setChecked(true);
                        } else {
                            gyb.o = 0;
                            fx7Var.setChecked(false);
                        }
                        gyb.u1();
                        gyb.B(true);
                        if (gyb.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = gyb.z0();
                        } else {
                            M0 = ki6.M0(2131753769, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i15 = gyb.o;
                            if (i15 == 1) {
                                M02 = ki6.M0(2131753773, "AutoNightScheduled");
                            } else if (i15 == 3) {
                                M02 = ki6.M0(2131753772, "AutoNightSystemDefault");
                            } else {
                                M02 = ki6.M0(2131753782, "AutoNightAdaptive");
                            }
                            M0 = jo4.x(M02, " ", M0);
                        }
                        fx7Var.b(ki6.M0(2131753770, "AutoNightTheme"), M0, 2131231851, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((ki6.a0 && f <= bm.M(76.0f)) || (!ki6.a0 && f >= view.getMeasuredWidth() - bm.M(76.0f))) {
                        fx7 fx7Var2 = (fx7) view;
                        oj7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.K5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        fx7Var2.setChecked(getMessagesController().S2());
                        return;
                    }
                    presentFragment(new o8d(null));
                } else if (i == this.S) {
                    if (gyb.o != 0) {
                        gyb.o = 0;
                        H0(true);
                        gyb.B(false);
                    }
                } else if (i == this.T) {
                    if (gyb.o != 1) {
                        gyb.o = 1;
                        if (gyb.p) {
                            I0(null, true);
                        }
                        H0(true);
                        gyb.B(false);
                    }
                } else if (i == this.U) {
                    if (gyb.o != 2) {
                        gyb.o = 2;
                        H0(true);
                        gyb.B(false);
                    }
                } else if (i == this.V) {
                    if (gyb.o != 3) {
                        gyb.o = 3;
                        H0(true);
                        gyb.B(false);
                    }
                } else if (i == this.Y) {
                    boolean z9 = !gyb.p;
                    gyb.p = z9;
                    ((evb) view).setChecked(z9);
                    H0(true);
                    if (gyb.p) {
                        I0(null, true);
                    }
                    gyb.B(false);
                } else if (i != this.b0 && i != this.c0) {
                    if (i == this.Z) {
                        I0(null, true);
                    } else if (i == this.createNewThemeRow) {
                        w0();
                    } else if (i == this.C0) {
                        x0();
                    } else if (i == this.stickersRow) {
                        presentFragment(new StickersActivity(0, null));
                    } else if (i == this.E0) {
                        presentFragment(new oya());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new jf6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.b0) {
                        i2 = gyb.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = gyb.s;
                        i3 = i2 / 60;
                    }
                    int i16 = i2 - (i3 * 60);
                    final ywb ywbVar = (ywb) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                            int i19 = (i17 * 60) + i18;
                            int i20 = ThemeActivity.this.b0;
                            int i21 = i;
                            ywb ywbVar2 = ywbVar;
                            if (i21 == i20) {
                                gyb.r = i19;
                                ywbVar2.c(ki6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                                return;
                            }
                            gyb.s = i19;
                            ywbVar2.c(ki6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        }
                    }, i3, i16, true));
                }
            }
        }
    }

    public final int B0() {
        return this.sensitiveContentRow;
    }

    public final void C0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        boolean z;
        gg9 gg9Var = this.b;
        if (gg9Var != null && gg9Var.H && (f0Var = this.a) != null) {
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
                H0(true);
            }
        }
    }

    public final void D0(float r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.D0(float, int):void");
    }

    public final boolean E0(int i, boolean z) {
        if (i == joa.U0) {
            return false;
        }
        joa.U0 = i;
        SharedPreferences.Editor edit = oj7.e1().edit();
        edit.putInt("bubbleRadius", joa.U0);
        edit.commit();
        hh9 M = this.b.M(this.textSizeRow);
        if (M != null) {
            View view = M.a;
            if (view instanceof bzb) {
                bzb bzbVar = (bzb) view;
                yd2[] cells = bzbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                bzbVar.invalidate();
            }
        }
        hh9 M2 = this.b.M(this.bubbleRadiusRow);
        if (M2 != null) {
            View view2 = M2.a;
            if (view2 instanceof ryb) {
                ryb rybVar = (ryb) view2;
                if (z) {
                    rybVar.requestLayout();
                } else {
                    rybVar.invalidate();
                }
            }
        }
        G0();
        return true;
    }

    public final boolean F0(int i) {
        if (i != joa.S0) {
            joa.S0 = i;
            joa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", joa.S0);
                edit.commit();
                gyb.M();
                hh9 M = this.b.M(this.textSizeRow);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof bzb) {
                        yd2[] cells = ((bzb) view).a.getCells();
                        for (int i2 = 0; i2 < cells.length; i2++) {
                            cells[i2].getMessageObject().S1 = false;
                            cells[i2].requestLayout();
                        }
                    }
                }
                G0();
                return true;
            }
        }
        return false;
    }

    public final void G0() {
        int i;
        byb bybVar;
        if (this.s == null) {
            return;
        }
        fyb A0 = gyb.A0();
        eyb i2 = A0.i(false);
        ArrayList arrayList = A0.c0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.S(2);
            this.s.S(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (bm.R1()) {
            i = 18;
        } else {
            i = 16;
        }
        fyb A02 = gyb.A0();
        if (joa.S0 == i && joa.U0 == 17 && A02.T && A02.Z == gyb.n && (i2 == null || (bybVar = i2.y) == null || "d".equals(bybVar.c))) {
            this.s.u(4);
        } else {
            this.s.S(4);
        }
    }

    public final void H0(boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.H0(boolean):void");
    }

    public final void I0(android.location.Location r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.I0(android.location.Location, boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.X5));
        hashSet.add(Integer.valueOf(gyb.dd));
        hashSet.add(Integer.valueOf(gyb.xb));
        hashSet.add(Integer.valueOf(gyb.wb));
        hashSet.add(Integer.valueOf(gyb.vb));
        hashSet.add(Integer.valueOf(gyb.ub));
        hashSet.add(Integer.valueOf(gyb.Qc));
        hashSet.add(Integer.valueOf(gyb.na));
        hashSet.add(Integer.valueOf(gyb.nb));
        hashSet.add(Integer.valueOf(gyb.mb));
        hashSet.add(Integer.valueOf(gyb.qb));
        hashSet.add(Integer.valueOf(gyb.pb));
        hashSet.add(Integer.valueOf(gyb.ob));
        hashSet.add(Integer.valueOf(gyb.lb));
        hashSet.add(Integer.valueOf(gyb.Oc));
        hashSet.add(Integer.valueOf(gyb.la));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.Cj));
        hashSet.add(Integer.valueOf(gyb.Ej));
        hashSet.add(Integer.valueOf(gyb.vi));
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.C6));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.Z0 = !gyb.i1();
        this.simpleActionBar.setBackButtonImage(2131231246);
        eva evaVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            evaVar.setTitle(ki6.M0(2131752853, "BrowseThemes"));
            kva D = this.simpleActionBar.D();
            gb9 gb9Var = new gb9(2131624237, bm.M(28.0f), bm.M(28.0f), true, null);
            this.X0 = gb9Var;
            if (this.Z0) {
                gb9Var.I(gb9Var.e[0] - 1);
            } else {
                gb9Var.I(0);
            }
            gb9 gb9Var2 = this.X0;
            gb9Var2.h = true;
            D.getClass();
            this.s = D.b(5, 0, null, gb9Var2, bm.M(48.0f), null);
        } else if (b == 0) {
            evaVar.setTitle(ki6.M0(2131752169, "ChatSettings"));
            lva a = this.simpleActionBar.D().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(ki6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232373, ki6.M0(2131745060, "ShareTheme"));
            this.s.e(3, 2131232126, ki6.M0(2131751178, "EditThemeColors"));
            this.s.e(1, 2131232280, ki6.M0(2131751668, "CreateNewThemeMenu"));
            this.s.e(4, 2131232351, ki6.M0(2131743704, "ThemeResetToDefaults"));
            if (getMessagesController().g5 == null) {
                getMessagesController().R0(new kp9(this, (byte) 22));
            }
        } else {
            evaVar.setTitle(ki6.M0(2131753770, null));
        }
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qyb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        gg9 gg9Var = new gg9(context, null);
        this.b = gg9Var;
        gg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new qb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ve3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, l3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new a1a(this, context, (byte) 12));
        if (b == 0) {
            ve3 ve3Var = new ve3();
            ve3Var.n(350L);
            ve3Var.o(f73.h);
            ve3Var.C = false;
            ve3Var.m = false;
            this.b.setItemAnimator(ve3Var);
        }
        if (this.Y0) {
            H0(false);
            this.Y0 = false;
            this.b.A0(this.a.e.O0 - 1);
            bm.g3(new oyb(this, (byte) 0), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        de deVar;
        TLRPC.TL_theme tL_theme;
        int i5;
        int i6;
        if (i == uv7.A4) {
            I0(null, true);
        } else if (i != uv7.E4 && i != uv7.n4) {
            if (i == uv7.W5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == uv7.v4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.v0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == uv7.t4) {
                H0(true);
            } else {
                if (i == uv7.N2) {
                    fyb fybVar = (fyb) objArr[0];
                    eyb eybVar = (eyb) objArr[1];
                    if (fybVar == this.h && eybVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().P2);
                        sb.append("/addtheme/");
                        if (eybVar != null) {
                            tL_theme = eybVar.r;
                        } else {
                            tL_theme = fybVar.G;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new wna(getParentActivity(), null, sb2, false, sb2, false, null));
                        de deVar2 = this.r;
                        if (deVar2 != null) {
                            deVar2.dismiss();
                        }
                    }
                } else if (i == uv7.O2) {
                    fyb fybVar2 = (fyb) objArr[0];
                    eyb eybVar2 = (eyb) objArr[1];
                    if (fybVar2 == this.h && eybVar2 == this.n && (deVar = this.r) == null) {
                        deVar.dismiss();
                    }
                } else if (i == uv7.x4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (fyb) objArr[0];
                        this.n = (eyb) objArr[1];
                        de deVar3 = new de(3, null, getParentActivity());
                        this.r = deVar3;
                        deVar3.j0 = true;
                        showDialog(deVar3, new bj8(this, (byte) 12));
                    }
                } else if (i == uv7.y4) {
                    G0();
                    if (this.f == 3) {
                        boolean i1 = gyb.i1();
                        boolean z = !i1;
                        if (this.Z0 != z) {
                            this.Z0 = z;
                            gb9 gb9Var = this.X0;
                            if (!i1) {
                                i4 = gb9Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            gb9Var.L(i4);
                            this.s.getIconView().d();
                        }
                        if (this.u0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof vf3) {
                                    ((vf3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == uv7.Z4) {
                    int i8 = this.u0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == uv7.W3 || i == uv7.T3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            gg9 gg9Var = this.b;
            if (gg9Var != null) {
                gg9Var.m1();
            }
            G0();
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.b, 16, new Class[]{ywb.class, evb.class, yl5.class, l01.class, m1c.class, bzb.class, ryb.class, uyb.class, fx7.class, org.telegram.ui.Cells.f.class, wyb.class, avb.class, dc8.class, sqb.class, vf3.class, os.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        arrayList.add(new kzb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.m8));
        int i = gyb.k6;
        arrayList.add(new kzb(this.b, 0, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.b, 0, new Class[]{avb.class}, new String[]{"imageView"}, (Drawable[]) null, (jzb) null, i));
        int i2 = gyb.G6;
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i2));
        int i3 = gyb.H6;
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i3));
        arrayList.add(new kzb(this.b, 0, new Class[]{uyb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.a7));
        arrayList.add(new kzb(this.b, 0, new Class[]{uyb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b7));
        arrayList.add(new kzb(this.b, 0, new Class[]{fx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.b, 0, new Class[]{fx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i3));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Pc));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Fd));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Lb));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Hd));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Nb));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Jd));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Ob));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Ld));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Qb));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Yd));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.dc));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Zd));
        arrayList.add(new kzb(this.b, 0, new Class[]{bzb.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Yb));
        int i4 = gyb.B6;
        arrayList.add(new kzb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (jzb) null, i4));
        int i5 = gyb.C6;
        arrayList.add(new kzb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (jzb) null, i5));
        arrayList.addAll(naf.a(new b20(this, (byte) 21), i4, gyb.A6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        uv7.e().b(this, uv7.A4);
        uv7.e().b(this, uv7.E4);
        uv7.e().b(this, uv7.t4);
        uv7.e().b(this, uv7.v4);
        uv7.e().b(this, uv7.n4);
        uv7.e().b(this, uv7.x4);
        uv7.e().b(this, uv7.y4);
        uv7.e().b(this, uv7.Z4);
        getNotificationCenter().b(this, uv7.T3);
        getNotificationCenter().b(this, uv7.W3);
        getNotificationCenter().b(this, uv7.N2);
        getNotificationCenter().b(this, uv7.O2);
        getNotificationCenter().b(this, uv7.W5);
        if (this.f == 0) {
            gyb.k1(this.currentAccount, true);
            gyb.C(true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.P0 = false;
        LocationManager locationManager = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
        locationManager.removeUpdates(this.V0);
        locationManager.removeUpdates(this.W0);
        uv7.e().n(this, uv7.A4);
        uv7.e().n(this, uv7.E4);
        uv7.e().n(this, uv7.t4);
        uv7.e().n(this, uv7.v4);
        uv7.e().n(this, uv7.n4);
        uv7.e().n(this, uv7.x4);
        uv7.e().n(this, uv7.y4);
        uv7.e().n(this, uv7.Z4);
        getNotificationCenter().n(this, uv7.T3);
        getNotificationCenter().n(this, uv7.W3);
        getNotificationCenter().n(this, uv7.N2);
        getNotificationCenter().n(this, uv7.O2);
        getNotificationCenter().n(this, uv7.W5);
        gyb.u1();
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.a != null) {
            H0(true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            bm.Y2(getParentActivity(), this.classGuid);
            bm.j3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131747969, "NewTheme");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131751670, "CreateNewThemeAlert");
        alertDialog$Builder.g(ki6.M0(2131752564, "Cancel"), null);
        alertDialog$Builder.j(ki6.M0(2131751662, "CreateTheme"), new pyb(this, (byte) 1));
        showDialog(deVar);
    }

    public final void x0() {
        boolean z;
        fyb A0 = gyb.A0();
        boolean z2 = true;
        if (A0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new a1c(A0, false, 1, z, z2));
    }

    public final void z0(cpb cpbVar) {
        Activity parentActivity = getParentActivity();
        J0(this.currentAccount, getResourceProvider(), new wo9(this, cpbVar, (byte) 21), parentActivity);
    }
}
