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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements tw7 {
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
    public final ok6 V0;
    public int W;
    public final ok6 W0;
    public int X;
    public cd9 X0;
    public int Y;
    public boolean Y0;
    public int Z;
    public boolean Z0;
    public f0 a;
    public int a0;
    private int appIconSelectorRow;
    public bi9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public e1c c;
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
    public o0c h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public n0c n;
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
    public kxa s;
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
        public o0c d;
        public n0c e;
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
            accessibilityNodeInfo.setText(wi6.M0(2131751971, "ColorPickerMainColor"));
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
        if (hqa.B0) {
            i2 = 1;
        } else if (hqa.E0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        this.m0 = i2;
        this.V0 = new ok6(this, (byte) 2);
        this.W0 = new ok6(this, (byte) 2);
        this.f = i;
        H0(true);
    }

    public static void J0(final int i, final k0c k0cVar, final cqc cqcVar, final Context context) {
        final pk7 u1 = pk7.u1(i);
        final String str = u1.n4.e3.f;
        String str2 = u1.n4.f3.f;
        final int f = u1.n4.U0.f();
        if (!TextUtils.isEmpty(str) && u1.n4.l.f) {
            ry0 g = nu9.g(1, k0cVar, context, false);
            LinearLayout i2 = nu9.i(context, 1);
            i2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
            g.N = i2;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = bm.M(80.0f);
            int i3 = p0c.xi;
            ShapeDrawable I = p0c.I(M, p0c.u0(i3, k0cVar));
            n1c M2 = r1c.M(i3);
            frameLayout.setBackground(I);
            r1c.j(frameLayout, I, M2, null, k0cVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231189);
            frameLayout.addView(imageView, n6f.e(50, 50, 17));
            i2.addView(frameLayout, n6f.t(80, 80, 1, 0, 20, 0, 8));
            int i4 = p0c.d5;
            TextView b = sef.b(context, 20.0f, i4, true, k0cVar);
            b.setText(wi6.M0(2131754292, null));
            b.setGravity(17);
            i2.addView(b, n6f.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = sef.b(context, 14.0f, i4, false, k0cVar);
            b2.setText(bm.W2(wi6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            i2.addView(b2, n6f.t(-1, -2, 7, 24, 0, 24, 0));
            final l61 l61Var = new l61(k0cVar, context, true);
            l61Var.i(wi6.M0(2131754298, null), false, true);
            l61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final l61 l61Var2 = l61.this;
                    if (l61Var2.R) {
                        return;
                    }
                    l61Var2.setLoading(true);
                    final pk7 pk7Var = u1;
                    final String str3 = str;
                    final int i5 = i;
                    final Context context2 = context;
                    final k0c k0cVar2 = k0cVar;
                    final int i6 = f;
                    final cqc cqcVar2 = cqcVar;
                    final ry0[] ry0VarArr = r9;
                    haf.c(2131624121, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new cqc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final l61 l61Var3 = l61.this;
                            if (!booleanValue) {
                                l61Var3.setLoading(false);
                                return;
                            }
                            final pk7 pk7Var2 = pk7Var;
                            loc c2 = pk7Var2.c2();
                            final int i7 = i5;
                            final Context context3 = context2;
                            final k0c k0cVar3 = k0cVar2;
                            final int i8 = i6;
                            final cqc cqcVar3 = cqcVar2;
                            final ry0[] ry0VarArr2 = ry0VarArr;
                            c2.a(str3, null, new cqc() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    l61 l61Var4 = l61.this;
                                    if (l == null) {
                                        l61Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User Z1 = pk7Var2.Z1(l);
                                    if (Z1 == null) {
                                        l61Var4.setLoading(false);
                                        return;
                                    }
                                    e T = LaunchActivity.T();
                                    if (T == null) {
                                        l61Var4.setLoading(false);
                                        return;
                                    }
                                    sdd b3 = sdd.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, Z1, 0, false, false);
                                    final by0 by0Var = new by0(context3, k0cVar3);
                                    final int i9 = i8;
                                    final cqc cqcVar4 = cqcVar3;
                                    ?? r6 = new zpc() {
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
                                            by0Var.m(false);
                                            cqcVar4.a(Boolean.valueOf(booleanValue2));
                                            e T2 = LaunchActivity.T();
                                            if (booleanValue2 && T2 != null) {
                                                xu2.u(null, 2131754294, j41.b0(T2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    by0Var.M0 = r6;
                                    tx0 tx0Var = by0Var.E;
                                    if (tx0Var != 0) {
                                        tx0Var.setOnVerifiedAge(r6);
                                    }
                                    by0Var.B(true);
                                    by0Var.C0 = false;
                                    by0Var.m0 = T.getParentActivity();
                                    by0Var.x(T, b3);
                                    by0Var.show();
                                    l61Var4.setLoading(false);
                                    ry0VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            i2.addView(l61Var, n6f.t(-1, 48, 7, 2, 29, 2, 14));
            g.show();
            final ry0[] ry0VarArr = {g};
            g.F();
            return;
        }
        cqcVar.a(Boolean.TRUE);
    }

    public static tr5 v0(ThemeActivity themeActivity) {
        return themeActivity.parentLayout;
    }

    public static String y0() {
        int i = p0c.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = p0c.t;
        int i4 = i3 / 60;
        return wi6.a0("AutoNightUpdateLocationInfo", null, 2131753766, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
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
            SharedPreferences e1 = pk7.e1();
            boolean z4 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            hqa.z1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            oe8 oe8Var = new oe8();
            oe8Var.I = this;
            presentFragment(oe8Var);
        } else if (i == this.H) {
            SharedPreferences e12 = pk7.e1();
            boolean z6 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(z7);
            }
        } else if (i == this.F) {
            hqa.m0 = !hqa.m0;
            SharedPreferences.Editor edit3 = pk7.e1().edit();
            edit3.putBoolean("raise_to_speak", hqa.m0);
            edit3.apply();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(hqa.m0);
            }
        } else if (i == this.G) {
            hqa.o0 = !hqa.o0;
            SharedPreferences.Editor edit4 = pk7.e1().edit();
            edit4.putBoolean("next_media_on_tap", hqa.o0);
            edit4.apply();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(hqa.o0);
            }
        } else if (i == this.raiseToListenRow) {
            hqa.n0 = !hqa.n0;
            SharedPreferences.Editor edit5 = pk7.e1().edit();
            edit5.putBoolean("raise_to_listen", hqa.n0);
            edit5.apply();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(hqa.n0);
            }
            if (!hqa.n0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof kxb) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.F) {
                            ((kxb) childAt).setChecked(false);
                        }
                    }
                }
            }
            H0(false);
        } else if (i == this.pauseOnRecordRow) {
            hqa.z0 = !hqa.z0;
            SharedPreferences.Editor edit6 = pk7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", hqa.z0);
            edit6.apply();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(hqa.z0);
            }
        } else if (i == this.pauseOnMediaRow) {
            hqa.A0 = !hqa.A0;
            SharedPreferences.Editor edit7 = pk7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", hqa.A0);
            edit7.apply();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(hqa.A0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.L) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout i5 = nu9.i(context, 1);
                    CharSequence[] charSequenceArr = {wi6.M0(2131751322, "DistanceUnitsAutomatic"), wi6.M0(2131751321, "DistanceUnitsKilometers"), wi6.M0(2131751320, "DistanceUnitsMiles")};
                    final int i6 = 0;
                    while (i6 < 3) {
                        kd9 kd9Var = new kd9(getParentActivity(), null);
                        float f3 = f2;
                        kd9Var.setPadding(bm.M(f2), 0, bm.M(f3), 0);
                        kd9Var.a(p0c.v0(null, p0c.a7, false), p0c.v0(null, p0c.y5, false));
                        CharSequence charSequence = charSequenceArr[i6];
                        if (i6 == hqa.p1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        kd9Var.b(charSequence, z3);
                        int i7 = p0c.c6;
                        tx9 d0 = p0c.d0(p0c.v0(null, i7, false), 2, -1);
                        n1c M = r1c.M(i7);
                        kd9Var.setBackground(d0);
                        r1c.j(kd9Var, d0, null, M, null);
                        i5.addView(kd9Var);
                        kd9Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        hqa.p1 = i8;
                                        SharedPreferences.Editor edit8 = pk7.e1().edit();
                                        edit8.putInt("distanceSystemType", hqa.p1);
                                        edit8.apply();
                                        wi6.g0 = null;
                                        themeActivity.T0 = true;
                                        cj9 N = themeActivity.b.N(themeActivity.L);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        hqa.k0 = i8;
                                        SharedPreferences.Editor edit9 = pk7.e1().edit();
                                        edit9.putInt("searchEngineType", hqa.k0);
                                        edit9.apply();
                                        themeActivity.U0 = true;
                                        cj9 N2 = themeActivity.b.N(themeActivity.M);
                                        if (N2 != null) {
                                            themeActivity.a.t(N2, themeActivity.M);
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
                    alertDialog$Builder.a.S = wi6.M0(2131751319, "DistanceUnitsTitle");
                    alertDialog$Builder.n(i5);
                    alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
                    de deVar = alertDialog$Builder.a;
                    atomicReference.set(deVar);
                    showDialog(deVar);
                }
            } else if (i == this.M) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout i8 = nu9.i(context, 1);
                    ArrayList b = x6a.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i9 = 0; i9 < size; i9++) {
                        charSequenceArr2[i9] = ((x6a) b.get(i9)).a;
                        kd9 kd9Var2 = new kd9(getParentActivity(), null);
                        kd9Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        kd9Var2.a(p0c.v0(null, p0c.a7, false), p0c.v0(null, p0c.y5, false));
                        CharSequence charSequence2 = charSequenceArr2[i9];
                        if (i9 == hqa.k0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        kd9Var2.b(charSequence2, z2);
                        int i10 = p0c.c6;
                        tx9 d02 = p0c.d0(p0c.v0(null, i10, false), 2, -1);
                        n1c M2 = r1c.M(i10);
                        kd9Var2.setBackground(d02);
                        r1c.j(kd9Var2, d02, null, M2, null);
                        i8.addView(kd9Var2);
                        kd9Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        hqa.p1 = i82;
                                        SharedPreferences.Editor edit8 = pk7.e1().edit();
                                        edit8.putInt("distanceSystemType", hqa.p1);
                                        edit8.apply();
                                        wi6.g0 = null;
                                        themeActivity.T0 = true;
                                        cj9 N = themeActivity.b.N(themeActivity.L);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        hqa.k0 = i82;
                                        SharedPreferences.Editor edit9 = pk7.e1().edit();
                                        edit9.putInt("searchEngineType", hqa.k0);
                                        edit9.apply();
                                        themeActivity.U0 = true;
                                        cj9 N2 = themeActivity.b.N(themeActivity.M);
                                        if (N2 != null) {
                                            themeActivity.a.t(N2, themeActivity.M);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                }
                            }
                        });
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder2.a.S = wi6.M0(2131745389, null);
                    alertDialog$Builder2.n(i8);
                    alertDialog$Builder2.g(wi6.M0(2131752564, "Cancel"), null);
                    de deVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(deVar2);
                    showDialog(deVar2);
                }
            } else if (i == this.N) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout i11 = nu9.i(context, 1);
                    kd9 kd9Var3 = new kd9(getParentActivity(), null);
                    kd9Var3.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    int i12 = p0c.a7;
                    int v0 = p0c.v0(null, i12, false);
                    int i13 = p0c.y5;
                    kd9Var3.a(v0, p0c.v0(null, i13, false));
                    kd9Var3.b(wi6.M0(2131748100, null), !hqa.p0);
                    int i14 = p0c.c6;
                    tx9 d03 = p0c.d0(p0c.v0(null, i14, false), 2, -1);
                    n1c M3 = r1c.M(i14);
                    kd9Var3.setBackground(d03);
                    r1c.j(kd9Var3, d03, null, M3, null);
                    i11.addView(kd9Var3);
                    kd9Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    hqa.p0 = false;
                                    hqa.z();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    cj9 N = themeActivity.b.N(themeActivity.N);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    haf.c(2131624125, 2131746903, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new co9(themeActivity, atomicReference4, (byte) 25));
                                    hqa.p0 = true;
                                    hqa.z();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    cj9 N2 = themeActivity.b.N(themeActivity.N);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    kd9 kd9Var4 = new kd9(getParentActivity(), null);
                    kd9Var4.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    kd9Var4.a(p0c.v0(null, i12, false), p0c.v0(null, i13, false));
                    String M03 = wi6.M0(2131748097, null);
                    String M04 = wi6.M0(2131748098, null);
                    boolean z8 = hqa.p0;
                    kd9Var4.a.setText(M03);
                    TextView textView = kd9Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    kd9Var4.c.a(z8, false);
                    tx9 d04 = p0c.d0(p0c.v0(null, i14, false), 2, -1);
                    n1c M4 = r1c.M(i14);
                    kd9Var4.setBackground(d04);
                    r1c.j(kd9Var4, d04, null, M4, null);
                    i11.addView(kd9Var4);
                    kd9Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    hqa.p0 = false;
                                    hqa.z();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    cj9 N = themeActivity.b.N(themeActivity.N);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    haf.c(2131624125, 2131746903, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new co9(themeActivity, atomicReference4, (byte) 25));
                                    hqa.p0 = true;
                                    hqa.z();
                                    themeActivity.S0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    cj9 N2 = themeActivity.b.N(themeActivity.N);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.S = wi6.M0(2131748101, null);
                    alertDialog$Builder3.n(i11);
                    alertDialog$Builder3.g(wi6.M0(2131752564, "Cancel"), null);
                    de deVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(deVar3);
                    showDialog(deVar3);
                }
            } else if (i == this.E) {
                hqa.s0 = !hqa.s0;
                SharedPreferences.Editor edit8 = pk7.e1().edit();
                edit8.putBoolean("direct_share", hqa.s0);
                edit8.apply();
                qva.o(org.telegram.messenger.a.b);
                uz6.e0(znc.t0).p();
                if (view instanceof kxb) {
                    ((kxb) view).setChecked(hqa.s0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().j5()) {
                    ijb ijbVar = new ijb(this, view, (byte) 15);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.S = wi6.M0(2131751769, null);
                    alertDialog$Builder4.a.U = wi6.M0(2131751770, null);
                    alertDialog$Builder4.j(wi6.M0(2131751773, null), new n2a(this, ijbVar, (byte) 11));
                    alertDialog$Builder4.g(wi6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().V4(false);
                if (view instanceof kxb) {
                    ((kxb) view).setChecked(getMessagesController().j5());
                }
            } else if (i != this.Q) {
                if (i == this.R) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.S = wi6.M0(2131744846, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{wi6.M0(2131751556, "Default"), wi6.M0(2131744842, "SortFirstName"), wi6.M0(2131744841, "SortLastName")}, new qx3(this, i, (byte) 2));
                        alertDialog$Builder5.g(wi6.M0(2131752564, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.nightThemeRow) {
                    if ((wi6.a0 && f <= bm.M(76.0f)) || (!wi6.a0 && f >= view.getMeasuredWidth() - bm.M(76.0f))) {
                        iy7 iy7Var = (iy7) view;
                        if (p0c.o == 0) {
                            p0c.o = 2;
                            iy7Var.setChecked(true);
                        } else {
                            p0c.o = 0;
                            iy7Var.setChecked(false);
                        }
                        p0c.u1();
                        p0c.B(true);
                        if (p0c.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = p0c.A0();
                        } else {
                            M0 = wi6.M0(2131753769, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i15 = p0c.o;
                            if (i15 == 1) {
                                M02 = wi6.M0(2131753773, "AutoNightScheduled");
                            } else if (i15 == 3) {
                                M02 = wi6.M0(2131753772, "AutoNightSystemDefault");
                            } else {
                                M02 = wi6.M0(2131753782, "AutoNightAdaptive");
                            }
                            M0 = ho4.x(M02, " ", M0);
                        }
                        iy7Var.b(wi6.M0(2131753770, "AutoNightTheme"), M0, 2131231855, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((wi6.a0 && f <= bm.M(76.0f)) || (!wi6.a0 && f >= view.getMeasuredWidth() - bm.M(76.0f))) {
                        iy7 iy7Var2 = (iy7) view;
                        pk7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.M5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        iy7Var2.setChecked(getMessagesController().T2());
                        return;
                    }
                    presentFragment(new ubd(null));
                } else if (i == this.S) {
                    if (p0c.o != 0) {
                        p0c.o = 0;
                        H0(true);
                        p0c.B(false);
                    }
                } else if (i == this.T) {
                    if (p0c.o != 1) {
                        p0c.o = 1;
                        if (p0c.p) {
                            I0(null, true);
                        }
                        H0(true);
                        p0c.B(false);
                    }
                } else if (i == this.U) {
                    if (p0c.o != 2) {
                        p0c.o = 2;
                        H0(true);
                        p0c.B(false);
                    }
                } else if (i == this.V) {
                    if (p0c.o != 3) {
                        p0c.o = 3;
                        H0(true);
                        p0c.B(false);
                    }
                } else if (i == this.Y) {
                    boolean z9 = !p0c.p;
                    p0c.p = z9;
                    ((kxb) view).setChecked(z9);
                    H0(true);
                    if (p0c.p) {
                        I0(null, true);
                    }
                    p0c.B(false);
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
                        presentFragment(new m0b());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new vf6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.b0) {
                        i2 = p0c.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = p0c.s;
                        i3 = i2 / 60;
                    }
                    int i16 = i2 - (i3 * 60);
                    final fzb fzbVar = (fzb) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                            int i19 = (i17 * 60) + i18;
                            int i20 = ThemeActivity.this.b0;
                            int i21 = i;
                            fzb fzbVar2 = fzbVar;
                            if (i21 == i20) {
                                p0c.r = i19;
                                fzbVar2.c(wi6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                                return;
                            }
                            p0c.s = i19;
                            fzbVar2.c(wi6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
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
        bi9 bi9Var = this.b;
        if (bi9Var != null && bi9Var.H && (f0Var = this.a) != null) {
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
        if (i == hqa.V0) {
            return false;
        }
        hqa.V0 = i;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putInt("bubbleRadius", hqa.V0);
        edit.commit();
        cj9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof k1c) {
                k1c k1cVar = (k1c) view;
                yd2[] cells = k1cVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                k1cVar.invalidate();
            }
        }
        cj9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof a1c) {
                a1c a1cVar = (a1c) view2;
                if (z) {
                    a1cVar.requestLayout();
                } else {
                    a1cVar.invalidate();
                }
            }
        }
        G0();
        return true;
    }

    public final boolean F0(int i) {
        if (i != hqa.T0) {
            hqa.T0 = i;
            hqa.U0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", hqa.T0);
                edit.commit();
                p0c.N();
                cj9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof k1c) {
                        yd2[] cells = ((k1c) view).a.getCells();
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
        j0c j0cVar;
        if (this.s == null) {
            return;
        }
        o0c B0 = p0c.B0();
        n0c i2 = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.S(2);
            this.s.S(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (bm.S1()) {
            i = 18;
        } else {
            i = 16;
        }
        o0c B02 = p0c.B0();
        if (hqa.T0 == i && hqa.V0 == 17 && B02.T && B02.Z == p0c.n && (i2 == null || (j0cVar = i2.y) == null || "d".equals(j0cVar.c))) {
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
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.dd));
        hashSet.add(Integer.valueOf(p0c.xb));
        hashSet.add(Integer.valueOf(p0c.wb));
        hashSet.add(Integer.valueOf(p0c.vb));
        hashSet.add(Integer.valueOf(p0c.ub));
        hashSet.add(Integer.valueOf(p0c.Qc));
        hashSet.add(Integer.valueOf(p0c.na));
        hashSet.add(Integer.valueOf(p0c.nb));
        hashSet.add(Integer.valueOf(p0c.mb));
        hashSet.add(Integer.valueOf(p0c.qb));
        hashSet.add(Integer.valueOf(p0c.pb));
        hashSet.add(Integer.valueOf(p0c.ob));
        hashSet.add(Integer.valueOf(p0c.lb));
        hashSet.add(Integer.valueOf(p0c.Oc));
        hashSet.add(Integer.valueOf(p0c.la));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.Cj));
        hashSet.add(Integer.valueOf(p0c.Ej));
        hashSet.add(Integer.valueOf(p0c.vi));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.Z0 = !p0c.i1();
        this.simpleActionBar.setBackButtonImage(2131231248);
        dxa dxaVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            dxaVar.setTitle(wi6.M0(2131752853, "BrowseThemes"));
            jxa D = this.simpleActionBar.D();
            cd9 cd9Var = new cd9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
            this.X0 = cd9Var;
            if (this.Z0) {
                cd9Var.I(cd9Var.e[0] - 1);
            } else {
                cd9Var.I(0);
            }
            cd9 cd9Var2 = this.X0;
            cd9Var2.h = true;
            D.getClass();
            this.s = D.b(5, 0, null, cd9Var2, bm.M(48.0f), null);
        } else if (b == 0) {
            dxaVar.setTitle(wi6.M0(2131752166, "ChatSettings"));
            kxa a = this.simpleActionBar.D().a(0, 2131231252);
            this.s = a;
            a.setContentDescription(wi6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232377, wi6.M0(2131745010, "ShareTheme"));
            this.s.e(3, 2131232130, wi6.M0(2131751175, "EditThemeColors"));
            this.s.e(1, 2131232284, wi6.M0(2131751665, "CreateNewThemeMenu"));
            this.s.e(4, 2131232355, wi6.M0(2131743625, "ThemeResetToDefaults"));
            if (getMessagesController().g5 == null) {
                getMessagesController().R0(new gr9(this, (byte) 25));
            }
        } else {
            dxaVar.setTitle(wi6.M0(2131753770, null));
        }
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new z0c(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new cc6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((qe3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, n6f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new n2a(this, context, (byte) 12));
        if (b == 0) {
            qe3 qe3Var = new qe3();
            qe3Var.n(350L);
            qe3Var.o(a73.h);
            qe3Var.C = false;
            qe3Var.m = false;
            this.b.setItemAnimator(qe3Var);
        }
        if (this.Y0) {
            H0(false);
            this.Y0 = false;
            this.b.B0(this.a.e.O0 - 1);
            bm.h3(new x0c(this, (byte) 0), 200L);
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
        if (i == xw7.D4) {
            I0(null, true);
        } else if (i != xw7.H4 && i != xw7.q4) {
            if (i == xw7.Z5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == xw7.y4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.v0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == xw7.w4) {
                H0(true);
            } else {
                if (i == xw7.N2) {
                    o0c o0cVar = (o0c) objArr[0];
                    n0c n0cVar = (n0c) objArr[1];
                    if (o0cVar == this.h && n0cVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().P2);
                        sb.append("/addtheme/");
                        if (n0cVar != null) {
                            tL_theme = n0cVar.r;
                        } else {
                            tL_theme = o0cVar.G;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new tpa(getParentActivity(), null, sb2, false, sb2, false, null));
                        de deVar2 = this.r;
                        if (deVar2 != null) {
                            deVar2.dismiss();
                        }
                    }
                } else if (i == xw7.O2) {
                    o0c o0cVar2 = (o0c) objArr[0];
                    n0c n0cVar2 = (n0c) objArr[1];
                    if (o0cVar2 == this.h && n0cVar2 == this.n && (deVar = this.r) == null) {
                        deVar.dismiss();
                    }
                } else if (i == xw7.A4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (o0c) objArr[0];
                        this.n = (n0c) objArr[1];
                        de deVar3 = new de(3, null, getParentActivity());
                        this.r = deVar3;
                        deVar3.j0 = true;
                        showDialog(deVar3, new qk8(this, (byte) 12));
                    }
                } else if (i == xw7.B4) {
                    G0();
                    if (this.f == 3) {
                        boolean i1 = p0c.i1();
                        boolean z = !i1;
                        if (this.Z0 != z) {
                            this.Z0 = z;
                            cd9 cd9Var = this.X0;
                            if (!i1) {
                                i4 = cd9Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            cd9Var.L(i4);
                            this.s.getIconView().d();
                        }
                        if (this.u0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof sf3) {
                                    ((sf3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == xw7.c5) {
                    int i8 = this.u0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == xw7.Z3 || i == xw7.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            bi9 bi9Var = this.b;
            if (bi9Var != null) {
                bi9Var.n1();
            }
            G0();
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 16, new Class[]{fzb.class, kxb.class, jm5.class, i01.class, w3c.class, k1c.class, a1c.class, d1c.class, iy7.class, org.telegram.ui.Cells.f.class, f1c.class, gxb.class, sd8.class, ysb.class, sf3.class, os.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.m8));
        int i = p0c.k6;
        arrayList.add(new t1c(this.b, 0, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.b, 0, new Class[]{gxb.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.G6;
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        int i3 = p0c.H6;
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.b, 0, new Class[]{d1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.a7));
        arrayList.add(new t1c(this.b, 0, new Class[]{d1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b7));
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Pc));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Fd));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Lb));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Hd));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Nb));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Jd));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ob));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ld));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Qb));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Yd));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.dc));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Zd));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Yb));
        int i4 = p0c.B6;
        arrayList.add(new t1c(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (s1c) null, i4));
        int i5 = p0c.C6;
        arrayList.add(new t1c(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (s1c) null, i5));
        arrayList.addAll(rdf.a(new b20(this, (byte) 21), i4, p0c.A6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        xw7.e().b(this, xw7.D4);
        xw7.e().b(this, xw7.H4);
        xw7.e().b(this, xw7.w4);
        xw7.e().b(this, xw7.y4);
        xw7.e().b(this, xw7.q4);
        xw7.e().b(this, xw7.A4);
        xw7.e().b(this, xw7.B4);
        xw7.e().b(this, xw7.c5);
        getNotificationCenter().b(this, xw7.W3);
        getNotificationCenter().b(this, xw7.Z3);
        getNotificationCenter().b(this, xw7.N2);
        getNotificationCenter().b(this, xw7.O2);
        getNotificationCenter().b(this, xw7.Z5);
        if (this.f == 0) {
            p0c.k1(this.currentAccount, true);
            p0c.C(true);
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
        xw7.e().n(this, xw7.D4);
        xw7.e().n(this, xw7.H4);
        xw7.e().n(this, xw7.w4);
        xw7.e().n(this, xw7.y4);
        xw7.e().n(this, xw7.q4);
        xw7.e().n(this, xw7.A4);
        xw7.e().n(this, xw7.B4);
        xw7.e().n(this, xw7.c5);
        getNotificationCenter().n(this, xw7.W3);
        getNotificationCenter().n(this, xw7.Z3);
        getNotificationCenter().n(this, xw7.N2);
        getNotificationCenter().n(this, xw7.O2);
        getNotificationCenter().n(this, xw7.Z5);
        p0c.u1();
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
            bm.Z2(getParentActivity(), this.classGuid);
            bm.k3(getParentActivity(), this.classGuid);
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
        String M0 = wi6.M0(2131747920, "NewTheme");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131751667, "CreateNewThemeAlert");
        alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
        alertDialog$Builder.j(wi6.M0(2131751659, "CreateTheme"), new y0c(this, (byte) 1));
        showDialog(deVar);
    }

    public final void x0() {
        boolean z;
        o0c B0 = p0c.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new k3c(B0, false, 1, z, z2));
    }

    public final void z0(ijb ijbVar) {
        Activity parentActivity = getParentActivity();
        J0(this.currentAccount, getResourceProvider(), new co9(this, ijbVar, (byte) 26), parentActivity);
    }
}
