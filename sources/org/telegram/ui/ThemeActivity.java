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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements nv7 {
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
    public final zj6 V0;
    public int W;
    public final zj6 W0;
    public int X;
    public db9 X0;
    public int Y;
    public boolean Y0;
    public int Z;
    public boolean Z0;
    public f0 a;
    public int a0;
    private int appIconSelectorRow;
    public dg9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public ryb c;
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
    public byb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public ayb n;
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
    public iva s;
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
        public byb d;
        public ayb e;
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
            accessibilityNodeInfo.setText(hi6.M0(2131751974, "ColorPickerMainColor"));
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
        if (goa.C0) {
            i2 = 1;
        } else if (goa.D0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        this.m0 = i2;
        this.V0 = new zj6(this, (byte) 2);
        this.W0 = new zj6(this, (byte) 2);
        this.f = i;
        H0(true);
    }

    public static void J0(final int i, final yxb yxbVar, final xmc xmcVar, final Context context) {
        final lj7 s1 = lj7.s1(i);
        final String str = s1.n4.Y2.f;
        String str2 = s1.n4.Z2.f;
        final int f = s1.n4.O0.f();
        if (!TextUtils.isEmpty(str) && s1.n4.l.f) {
            vy0 g = ps9.g(1, yxbVar, context, false);
            LinearLayout i2 = ps9.i(context, 1);
            i2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
            g.N = i2;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = bm.M(80.0f);
            int i3 = cyb.xi;
            ShapeDrawable H = cyb.H(M, cyb.u0(i3, yxbVar));
            azb M2 = ezb.M(i3);
            frameLayout.setBackground(H);
            ezb.j(frameLayout, H, M2, null, yxbVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231188);
            frameLayout.addView(imageView, h3f.e(50, 50, 17));
            i2.addView(frameLayout, h3f.t(80, 80, 1, 0, 20, 0, 8));
            int i4 = cyb.d5;
            TextView b = kbf.b(context, 20.0f, i4, true, yxbVar);
            b.setText(hi6.M0(2131754292, null));
            b.setGravity(17);
            i2.addView(b, h3f.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = kbf.b(context, 14.0f, i4, false, yxbVar);
            b2.setText(bm.V2(hi6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            i2.addView(b2, h3f.t(-1, -2, 7, 24, 0, 24, 0));
            final o61 o61Var = new o61(yxbVar, context, true);
            o61Var.i(hi6.M0(2131754298, null), false, true);
            o61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final o61 o61Var2 = o61.this;
                    if (o61Var2.R) {
                        return;
                    }
                    o61Var2.setLoading(true);
                    final lj7 lj7Var = s1;
                    final String str3 = str;
                    final int i5 = i;
                    final Context context2 = context;
                    final yxb yxbVar2 = yxbVar;
                    final int i6 = f;
                    final xmc xmcVar2 = xmcVar;
                    final vy0[] vy0VarArr = r9;
                    x6f.c(2131624120, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new xmc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final o61 o61Var3 = o61.this;
                            if (!booleanValue) {
                                o61Var3.setLoading(false);
                                return;
                            }
                            final lj7 lj7Var2 = lj7Var;
                            qlc a2 = lj7Var2.a2();
                            final int i7 = i5;
                            final Context context3 = context2;
                            final yxb yxbVar3 = yxbVar2;
                            final int i8 = i6;
                            final xmc xmcVar3 = xmcVar2;
                            final vy0[] vy0VarArr2 = vy0VarArr;
                            a2.a(str3, null, new xmc() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    o61 o61Var4 = o61.this;
                                    if (l == null) {
                                        o61Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User X1 = lj7Var2.X1(l);
                                    if (X1 == null) {
                                        o61Var4.setLoading(false);
                                        return;
                                    }
                                    e S = LaunchActivity.S();
                                    if (S == null) {
                                        o61Var4.setLoading(false);
                                        return;
                                    }
                                    iad b3 = iad.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                    final fy0 fy0Var = new fy0(context3, yxbVar3);
                                    final int i9 = i8;
                                    final xmc xmcVar4 = xmcVar3;
                                    ?? r6 = new umc() {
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
                                            xmcVar4.a(Boolean.valueOf(booleanValue2));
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
            i2.addView(o61Var, h3f.t(-1, 48, 7, 2, 29, 2, 14));
            g.show();
            final vy0[] vy0VarArr = {g};
            g.G();
            return;
        }
        xmcVar.a(Boolean.TRUE);
    }

    public static int d0(ThemeActivity themeActivity) {
        return themeActivity.bubbleRadiusRow;
    }

    public static int n0(ThemeActivity themeActivity) {
        return themeActivity.textSizeRow;
    }

    public static String y0() {
        int i = cyb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = cyb.t;
        int i4 = i3 / 60;
        return hi6.a0("AutoNightUpdateLocationInfo", null, 2131753766, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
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
            SharedPreferences e1 = lj7.e1();
            boolean z4 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            goa.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof avb) {
                ((avb) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            xc8 xc8Var = new xc8();
            xc8Var.I = this;
            presentFragment(xc8Var);
        } else if (i == this.H) {
            SharedPreferences e12 = lj7.e1();
            boolean z6 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof avb) {
                ((avb) view).setChecked(z7);
            }
        } else if (i == this.F) {
            goa.n0 = !goa.n0;
            SharedPreferences.Editor edit3 = lj7.e1().edit();
            edit3.putBoolean("raise_to_speak", goa.n0);
            edit3.apply();
            if (view instanceof avb) {
                ((avb) view).setChecked(goa.n0);
            }
        } else if (i == this.G) {
            goa.p0 = !goa.p0;
            SharedPreferences.Editor edit4 = lj7.e1().edit();
            edit4.putBoolean("next_media_on_tap", goa.p0);
            edit4.apply();
            if (view instanceof avb) {
                ((avb) view).setChecked(goa.p0);
            }
        } else if (i == this.raiseToListenRow) {
            goa.o0 = !goa.o0;
            SharedPreferences.Editor edit5 = lj7.e1().edit();
            edit5.putBoolean("raise_to_listen", goa.o0);
            edit5.apply();
            if (view instanceof avb) {
                ((avb) view).setChecked(goa.o0);
            }
            if (!goa.o0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof avb) {
                        this.b.getClass();
                        if (RecyclerView.T(childAt) == this.F) {
                            ((avb) childAt).setChecked(false);
                        }
                    }
                }
            }
            H0(false);
        } else if (i == this.pauseOnRecordRow) {
            goa.A0 = !goa.A0;
            SharedPreferences.Editor edit6 = lj7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", goa.A0);
            edit6.apply();
            if (view instanceof avb) {
                ((avb) view).setChecked(goa.A0);
            }
        } else if (i == this.pauseOnMediaRow) {
            goa.B0 = !goa.B0;
            SharedPreferences.Editor edit7 = lj7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", goa.B0);
            edit7.apply();
            if (view instanceof avb) {
                ((avb) view).setChecked(goa.B0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.L) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout i5 = ps9.i(context, 1);
                    CharSequence[] charSequenceArr = {hi6.M0(2131751325, "DistanceUnitsAutomatic"), hi6.M0(2131751324, "DistanceUnitsKilometers"), hi6.M0(2131751323, "DistanceUnitsMiles")};
                    final int i6 = 0;
                    while (i6 < 3) {
                        lb9 lb9Var = new lb9(getParentActivity(), null);
                        float f3 = f2;
                        lb9Var.setPadding(bm.M(f2), 0, bm.M(f3), 0);
                        lb9Var.a(cyb.v0(null, cyb.a7, false), cyb.v0(null, cyb.y5, false));
                        CharSequence charSequence = charSequenceArr[i6];
                        if (i6 == goa.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        lb9Var.b(charSequence, z3);
                        int i7 = cyb.c6;
                        wv9 c0 = cyb.c0(cyb.v0(null, i7, false), 2, -1);
                        azb M = ezb.M(i7);
                        lb9Var.setBackground(c0);
                        ezb.j(lb9Var, c0, null, M, null);
                        i5.addView(lb9Var);
                        lb9Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        goa.o1 = i8;
                                        SharedPreferences.Editor edit8 = lj7.e1().edit();
                                        edit8.putInt("distanceSystemType", goa.o1);
                                        edit8.apply();
                                        hi6.g0 = null;
                                        themeActivity.T0 = true;
                                        eh9 M2 = themeActivity.b.M(themeActivity.L);
                                        if (M2 != null) {
                                            themeActivity.a.t(M2, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        goa.l0 = i8;
                                        SharedPreferences.Editor edit9 = lj7.e1().edit();
                                        edit9.putInt("searchEngineType", goa.l0);
                                        edit9.apply();
                                        themeActivity.U0 = true;
                                        eh9 M3 = themeActivity.b.M(themeActivity.M);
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
                    alertDialog$Builder.a.S = hi6.M0(2131751322, "DistanceUnitsTitle");
                    alertDialog$Builder.n(i5);
                    alertDialog$Builder.g(hi6.M0(2131752564, "Cancel"), null);
                    de deVar = alertDialog$Builder.a;
                    atomicReference.set(deVar);
                    showDialog(deVar);
                }
            } else if (i == this.M) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout i8 = ps9.i(context, 1);
                    ArrayList b = y4a.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i9 = 0; i9 < size; i9++) {
                        charSequenceArr2[i9] = ((y4a) b.get(i9)).a;
                        lb9 lb9Var2 = new lb9(getParentActivity(), null);
                        lb9Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        lb9Var2.a(cyb.v0(null, cyb.a7, false), cyb.v0(null, cyb.y5, false));
                        CharSequence charSequence2 = charSequenceArr2[i9];
                        if (i9 == goa.l0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        lb9Var2.b(charSequence2, z2);
                        int i10 = cyb.c6;
                        wv9 c02 = cyb.c0(cyb.v0(null, i10, false), 2, -1);
                        azb M2 = ezb.M(i10);
                        lb9Var2.setBackground(c02);
                        ezb.j(lb9Var2, c02, null, M2, null);
                        i8.addView(lb9Var2);
                        lb9Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        goa.o1 = i82;
                                        SharedPreferences.Editor edit8 = lj7.e1().edit();
                                        edit8.putInt("distanceSystemType", goa.o1);
                                        edit8.apply();
                                        hi6.g0 = null;
                                        themeActivity.T0 = true;
                                        eh9 M22 = themeActivity.b.M(themeActivity.L);
                                        if (M22 != null) {
                                            themeActivity.a.t(M22, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        goa.l0 = i82;
                                        SharedPreferences.Editor edit9 = lj7.e1().edit();
                                        edit9.putInt("searchEngineType", goa.l0);
                                        edit9.apply();
                                        themeActivity.U0 = true;
                                        eh9 M3 = themeActivity.b.M(themeActivity.M);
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
                    alertDialog$Builder2.a.S = hi6.M0(2131745439, null);
                    alertDialog$Builder2.n(i8);
                    alertDialog$Builder2.g(hi6.M0(2131752564, "Cancel"), null);
                    de deVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(deVar2);
                    showDialog(deVar2);
                }
            } else if (i == this.N) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout i11 = ps9.i(context, 1);
                    lb9 lb9Var3 = new lb9(getParentActivity(), null);
                    lb9Var3.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    int i12 = cyb.a7;
                    int v0 = cyb.v0(null, i12, false);
                    int i13 = cyb.y5;
                    lb9Var3.a(v0, cyb.v0(null, i13, false));
                    lb9Var3.b(hi6.M0(2131748149, null), !goa.q0);
                    int i14 = cyb.c6;
                    wv9 c03 = cyb.c0(cyb.v0(null, i14, false), 2, -1);
                    azb M3 = ezb.M(i14);
                    lb9Var3.setBackground(c03);
                    ezb.j(lb9Var3, c03, null, M3, null);
                    i11.addView(lb9Var3);
                    lb9Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    goa.q0 = false;
                                    goa.x();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    eh9 M4 = themeActivity.b.M(themeActivity.N);
                                    if (M4 != null) {
                                        themeActivity.a.t(M4, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    x6f.c(2131624124, 2131746952, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new to9(themeActivity, atomicReference4, (byte) 20));
                                    goa.q0 = true;
                                    goa.x();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    eh9 M5 = themeActivity.b.M(themeActivity.N);
                                    if (M5 != null) {
                                        themeActivity.a.t(M5, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    lb9 lb9Var4 = new lb9(getParentActivity(), null);
                    lb9Var4.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    lb9Var4.a(cyb.v0(null, i12, false), cyb.v0(null, i13, false));
                    String M03 = hi6.M0(2131748146, null);
                    String M04 = hi6.M0(2131748147, null);
                    boolean z8 = goa.q0;
                    lb9Var4.a.setText(M03);
                    TextView textView = lb9Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    lb9Var4.c.a(z8, false);
                    wv9 c04 = cyb.c0(cyb.v0(null, i14, false), 2, -1);
                    azb M4 = ezb.M(i14);
                    lb9Var4.setBackground(c04);
                    ezb.j(lb9Var4, c04, null, M4, null);
                    i11.addView(lb9Var4);
                    lb9Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    goa.q0 = false;
                                    goa.x();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    eh9 M42 = themeActivity.b.M(themeActivity.N);
                                    if (M42 != null) {
                                        themeActivity.a.t(M42, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    x6f.c(2131624124, 2131746952, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new to9(themeActivity, atomicReference4, (byte) 20));
                                    goa.q0 = true;
                                    goa.x();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    eh9 M5 = themeActivity.b.M(themeActivity.N);
                                    if (M5 != null) {
                                        themeActivity.a.t(M5, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.S = hi6.M0(2131748150, null);
                    alertDialog$Builder3.n(i11);
                    alertDialog$Builder3.g(hi6.M0(2131752564, "Cancel"), null);
                    de deVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(deVar3);
                    showDialog(deVar3);
                }
            } else if (i == this.E) {
                goa.t0 = !goa.t0;
                SharedPreferences.Editor edit8 = lj7.e1().edit();
                edit8.putBoolean("direct_share", goa.t0);
                edit8.apply();
                wta.o(org.telegram.messenger.a.b);
                py6.d0(dlc.t0).o();
                if (view instanceof avb) {
                    ((avb) view).setChecked(goa.t0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().h5()) {
                    gsb gsbVar = new gsb(this, view, (byte) 3);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.S = hi6.M0(2131751772, null);
                    alertDialog$Builder4.a.U = hi6.M0(2131751773, null);
                    alertDialog$Builder4.j(hi6.M0(2131751776, null), new x0a(this, gsbVar, (byte) 11));
                    alertDialog$Builder4.g(hi6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().T4(false);
                if (view instanceof avb) {
                    ((avb) view).setChecked(getMessagesController().h5());
                }
            } else if (i != this.Q) {
                if (i == this.R) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.S = hi6.M0(2131744925, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{hi6.M0(2131751559, "Default"), hi6.M0(2131744921, "SortFirstName"), hi6.M0(2131744920, "SortLastName")}, new ox3(this, i, (byte) 2));
                        alertDialog$Builder5.g(hi6.M0(2131752564, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.nightThemeRow) {
                    if ((hi6.a0 && f <= bm.M(76.0f)) || (!hi6.a0 && f >= view.getMeasuredWidth() - bm.M(76.0f))) {
                        cx7 cx7Var = (cx7) view;
                        if (cyb.o == 0) {
                            cyb.o = 2;
                            cx7Var.setChecked(true);
                        } else {
                            cyb.o = 0;
                            cx7Var.setChecked(false);
                        }
                        cyb.u1();
                        cyb.B(true);
                        if (cyb.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = cyb.z0();
                        } else {
                            M0 = hi6.M0(2131753769, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i15 = cyb.o;
                            if (i15 == 1) {
                                M02 = hi6.M0(2131753773, "AutoNightScheduled");
                            } else if (i15 == 3) {
                                M02 = hi6.M0(2131753772, "AutoNightSystemDefault");
                            } else {
                                M02 = hi6.M0(2131753782, "AutoNightAdaptive");
                            }
                            M0 = io4.x(M02, " ", M0);
                        }
                        cx7Var.b(hi6.M0(2131753770, "AutoNightTheme"), M0, 2131231851, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((hi6.a0 && f <= bm.M(76.0f)) || (!hi6.a0 && f >= view.getMeasuredWidth() - bm.M(76.0f))) {
                        cx7 cx7Var2 = (cx7) view;
                        lj7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.K5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        cx7Var2.setChecked(getMessagesController().S2());
                        return;
                    }
                    presentFragment(new j8d(null));
                } else if (i == this.S) {
                    if (cyb.o != 0) {
                        cyb.o = 0;
                        H0(true);
                        cyb.B(false);
                    }
                } else if (i == this.T) {
                    if (cyb.o != 1) {
                        cyb.o = 1;
                        if (cyb.p) {
                            I0(null, true);
                        }
                        H0(true);
                        cyb.B(false);
                    }
                } else if (i == this.U) {
                    if (cyb.o != 2) {
                        cyb.o = 2;
                        H0(true);
                        cyb.B(false);
                    }
                } else if (i == this.V) {
                    if (cyb.o != 3) {
                        cyb.o = 3;
                        H0(true);
                        cyb.B(false);
                    }
                } else if (i == this.Y) {
                    boolean z9 = !cyb.p;
                    cyb.p = z9;
                    ((avb) view).setChecked(z9);
                    H0(true);
                    if (cyb.p) {
                        I0(null, true);
                    }
                    cyb.B(false);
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
                        presentFragment(new lya());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new gf6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.b0) {
                        i2 = cyb.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = cyb.s;
                        i3 = i2 / 60;
                    }
                    int i16 = i2 - (i3 * 60);
                    final uwb uwbVar = (uwb) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                            int i19 = (i17 * 60) + i18;
                            int i20 = ThemeActivity.this.b0;
                            int i21 = i;
                            uwb uwbVar2 = uwbVar;
                            if (i21 == i20) {
                                cyb.r = i19;
                                uwbVar2.c(hi6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                                return;
                            }
                            cyb.s = i19;
                            uwbVar2.c(hi6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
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
        dg9 dg9Var = this.b;
        if (dg9Var != null && dg9Var.H && (f0Var = this.a) != null) {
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
        if (i == goa.U0) {
            return false;
        }
        goa.U0 = i;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putInt("bubbleRadius", goa.U0);
        edit.commit();
        eh9 M = this.b.M(this.textSizeRow);
        if (M != null) {
            View view = M.a;
            if (view instanceof xyb) {
                xyb xybVar = (xyb) view;
                yd2[] cells = xybVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                xybVar.invalidate();
            }
        }
        eh9 M2 = this.b.M(this.bubbleRadiusRow);
        if (M2 != null) {
            View view2 = M2.a;
            if (view2 instanceof nyb) {
                nyb nybVar = (nyb) view2;
                if (z) {
                    nybVar.requestLayout();
                } else {
                    nybVar.invalidate();
                }
            }
        }
        G0();
        return true;
    }

    public final boolean F0(int i) {
        if (i != goa.S0) {
            goa.S0 = i;
            goa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", goa.S0);
                edit.commit();
                cyb.M();
                eh9 M = this.b.M(this.textSizeRow);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof xyb) {
                        yd2[] cells = ((xyb) view).a.getCells();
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
        xxb xxbVar;
        if (this.s == null) {
            return;
        }
        byb A0 = cyb.A0();
        ayb i2 = A0.i(false);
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
        byb A02 = cyb.A0();
        if (goa.S0 == i && goa.U0 == 17 && A02.T && A02.Z == cyb.n && (i2 == null || (xxbVar = i2.y) == null || "d".equals(xxbVar.c))) {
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
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.X5));
        hashSet.add(Integer.valueOf(cyb.dd));
        hashSet.add(Integer.valueOf(cyb.xb));
        hashSet.add(Integer.valueOf(cyb.wb));
        hashSet.add(Integer.valueOf(cyb.vb));
        hashSet.add(Integer.valueOf(cyb.ub));
        hashSet.add(Integer.valueOf(cyb.Qc));
        hashSet.add(Integer.valueOf(cyb.na));
        hashSet.add(Integer.valueOf(cyb.nb));
        hashSet.add(Integer.valueOf(cyb.mb));
        hashSet.add(Integer.valueOf(cyb.qb));
        hashSet.add(Integer.valueOf(cyb.pb));
        hashSet.add(Integer.valueOf(cyb.ob));
        hashSet.add(Integer.valueOf(cyb.lb));
        hashSet.add(Integer.valueOf(cyb.Oc));
        hashSet.add(Integer.valueOf(cyb.la));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.Cj));
        hashSet.add(Integer.valueOf(cyb.Ej));
        hashSet.add(Integer.valueOf(cyb.vi));
        hashSet.add(Integer.valueOf(cyb.g6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.C6));
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.Z0 = !cyb.i1();
        this.simpleActionBar.setBackButtonImage(2131231246);
        bva bvaVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            bvaVar.setTitle(hi6.M0(2131752853, "BrowseThemes"));
            hva D = this.simpleActionBar.D();
            db9 db9Var = new db9(2131624237, bm.M(28.0f), bm.M(28.0f), true, null);
            this.X0 = db9Var;
            if (this.Z0) {
                db9Var.I(db9Var.e[0] - 1);
            } else {
                db9Var.I(0);
            }
            db9 db9Var2 = this.X0;
            db9Var2.h = true;
            D.getClass();
            this.s = D.b(5, 0, null, db9Var2, bm.M(48.0f), null);
        } else if (b == 0) {
            bvaVar.setTitle(hi6.M0(2131752169, "ChatSettings"));
            iva a = this.simpleActionBar.D().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(hi6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232373, hi6.M0(2131745060, "ShareTheme"));
            this.s.e(3, 2131232126, hi6.M0(2131751178, "EditThemeColors"));
            this.s.e(1, 2131232280, hi6.M0(2131751668, "CreateNewThemeMenu"));
            this.s.e(4, 2131232351, hi6.M0(2131743704, "ThemeResetToDefaults"));
            if (getMessagesController().g5 == null) {
                getMessagesController().R0(new hp9(this, (byte) 22));
            }
        } else {
            bvaVar.setTitle(hi6.M0(2131753770, null));
        }
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new myb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new nb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ve3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, h3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new x0a(this, context, (byte) 12));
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
            bm.g3(new kyb(this, (byte) 0), 200L);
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
        if (i == rv7.A4) {
            I0(null, true);
        } else if (i != rv7.E4 && i != rv7.n4) {
            if (i == rv7.W5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == rv7.v4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.v0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == rv7.t4) {
                H0(true);
            } else {
                if (i == rv7.N2) {
                    byb bybVar = (byb) objArr[0];
                    ayb aybVar = (ayb) objArr[1];
                    if (bybVar == this.h && aybVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().P2);
                        sb.append("/addtheme/");
                        if (aybVar != null) {
                            tL_theme = aybVar.r;
                        } else {
                            tL_theme = bybVar.G;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new tna(getParentActivity(), null, sb2, false, sb2, false, null));
                        de deVar2 = this.r;
                        if (deVar2 != null) {
                            deVar2.dismiss();
                        }
                    }
                } else if (i == rv7.O2) {
                    byb bybVar2 = (byb) objArr[0];
                    ayb aybVar2 = (ayb) objArr[1];
                    if (bybVar2 == this.h && aybVar2 == this.n && (deVar = this.r) == null) {
                        deVar.dismiss();
                    }
                } else if (i == rv7.x4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (byb) objArr[0];
                        this.n = (ayb) objArr[1];
                        de deVar3 = new de(3, null, getParentActivity());
                        this.r = deVar3;
                        deVar3.j0 = true;
                        showDialog(deVar3, new yi8(this, (byte) 12));
                    }
                } else if (i == rv7.y4) {
                    G0();
                    if (this.f == 3) {
                        boolean i1 = cyb.i1();
                        boolean z = !i1;
                        if (this.Z0 != z) {
                            this.Z0 = z;
                            db9 db9Var = this.X0;
                            if (!i1) {
                                i4 = db9Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            db9Var.L(i4);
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
                } else if (i == rv7.Z4) {
                    int i8 = this.u0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == rv7.W3 || i == rv7.T3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            dg9 dg9Var = this.b;
            if (dg9Var != null) {
                dg9Var.m1();
            }
            G0();
        }
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.b, 16, new Class[]{uwb.class, avb.class, vl5.class, l01.class, i1c.class, xyb.class, nyb.class, qyb.class, cx7.class, org.telegram.ui.Cells.f.class, syb.class, wub.class, ac8.class, mqb.class, vf3.class, os.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        arrayList.add(new gzb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.m8));
        int i = cyb.k6;
        arrayList.add(new gzb(this.b, 0, new Class[]{wub.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(this.b, 0, new Class[]{wub.class}, new String[]{"imageView"}, (Drawable[]) null, (fzb) null, i));
        int i2 = cyb.G6;
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i2));
        int i3 = cyb.H6;
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i3));
        arrayList.add(new gzb(this.b, 0, new Class[]{qyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.a7));
        arrayList.add(new gzb(this.b, 0, new Class[]{qyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.b7));
        arrayList.add(new gzb(this.b, 0, new Class[]{cx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(this.b, 0, new Class[]{cx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i3));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Pc));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Fd));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Lb));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Hd));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Nb));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Jd));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ob));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ld));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Qb));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Yd));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.dc));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Zd));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Yb));
        int i4 = cyb.B6;
        arrayList.add(new gzb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (fzb) null, i4));
        int i5 = cyb.C6;
        arrayList.add(new gzb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (fzb) null, i5));
        arrayList.addAll(jaf.a(new b20(this, (byte) 21), i4, cyb.A6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        rv7.e().b(this, rv7.A4);
        rv7.e().b(this, rv7.E4);
        rv7.e().b(this, rv7.t4);
        rv7.e().b(this, rv7.v4);
        rv7.e().b(this, rv7.n4);
        rv7.e().b(this, rv7.x4);
        rv7.e().b(this, rv7.y4);
        rv7.e().b(this, rv7.Z4);
        getNotificationCenter().b(this, rv7.T3);
        getNotificationCenter().b(this, rv7.W3);
        getNotificationCenter().b(this, rv7.N2);
        getNotificationCenter().b(this, rv7.O2);
        getNotificationCenter().b(this, rv7.W5);
        if (this.f == 0) {
            cyb.k1(this.currentAccount, true);
            cyb.C(true);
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
        rv7.e().n(this, rv7.A4);
        rv7.e().n(this, rv7.E4);
        rv7.e().n(this, rv7.t4);
        rv7.e().n(this, rv7.v4);
        rv7.e().n(this, rv7.n4);
        rv7.e().n(this, rv7.x4);
        rv7.e().n(this, rv7.y4);
        rv7.e().n(this, rv7.Z4);
        getNotificationCenter().n(this, rv7.T3);
        getNotificationCenter().n(this, rv7.W3);
        getNotificationCenter().n(this, rv7.N2);
        getNotificationCenter().n(this, rv7.O2);
        getNotificationCenter().n(this, rv7.W5);
        cyb.u1();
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
        String M0 = hi6.M0(2131747969, "NewTheme");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131751670, "CreateNewThemeAlert");
        alertDialog$Builder.g(hi6.M0(2131752564, "Cancel"), null);
        alertDialog$Builder.j(hi6.M0(2131751662, "CreateTheme"), new lyb(this, (byte) 1));
        showDialog(deVar);
    }

    public final void x0() {
        boolean z;
        byb A0 = cyb.A0();
        boolean z2 = true;
        if (A0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new w0c(A0, false, 1, z, z2));
    }

    public final void z0(gsb gsbVar) {
        Activity parentActivity = getParentActivity();
        J0(this.currentAccount, getResourceProvider(), new to9(this, gsbVar, (byte) 21), parentActivity);
    }
}
