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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements r18 {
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
    public final hp6 Y0;
    public int Z;
    public final hp6 Z0;
    public f0 a;
    public int a0;
    public bi9 a1;
    private int appIconSelectorRow;
    public bn9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public z6c c;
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
    public i6c h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public h6c n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public ee r;
    public int r0;
    private int raiseToListenRow;
    public g3b s;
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
        public i6c d;
        public h6c e;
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
            float M = cm.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cm.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (cm.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, cm.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (cm.M(7.0f) * this.c), measuredHeight, cm.M(2.0f), paint);
                canvas.drawCircle((cm.M(7.0f) * this.c) + measuredWidth, measuredHeight, cm.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 != 0 && this.c != 1.0f) {
                paint.setColor(i2);
                canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * cm.M(8.0f), paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(on6.M0(2131751974, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(62.0f), 1073741824));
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
        if (hwa.C0) {
            i2 = 1;
        } else if (hwa.D0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        this.p0 = i2;
        this.Y0 = new hp6(this, (byte) 2);
        this.Z0 = new hp6(this, (byte) 2);
        this.f = i;
        O0(true);
    }

    public static aw5 C0(ThemeActivity themeActivity) {
        return themeActivity.parentLayout;
    }

    public static String F0() {
        int i = j6c.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = j6c.t;
        int i4 = i3 / 60;
        return on6.a0("AutoNightUpdateLocationInfo", null, 2131753766, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final f6c f6cVar, final yvc yvcVar, final Context context) {
        final ep7 s1 = ep7.s1(i);
        final String str = s1.q4.Z2.f;
        String str2 = s1.q4.a3.f;
        final int f = s1.q4.P0.f();
        if (!TextUtils.isEmpty(str) && s1.q4.l.f) {
            jz0 i2 = le9.i(1, f6cVar, context, false);
            LinearLayout k = le9.k(context, 1);
            k.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
            k.setClipChildren(false);
            k.setClipToPadding(false);
            i2.Q = k;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = cm.M(80.0f);
            int i3 = j6c.xi;
            ShapeDrawable H = j6c.H(M, j6c.u0(i3, f6cVar));
            i7c M2 = m7c.M(i3);
            frameLayout.setBackground(H);
            m7c.j(frameLayout, H, M2, null, f6cVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231189);
            frameLayout.addView(imageView, zdf.e(50, 50, 17));
            k.addView(frameLayout, zdf.t(80, 80, 1, 0, 20, 0, 8));
            int i4 = j6c.d5;
            TextView b = ymf.b(context, 20.0f, i4, true, f6cVar);
            b.setText(on6.M0(2131754292, null));
            b.setGravity(17);
            k.addView(b, zdf.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = ymf.b(context, 14.0f, i4, false, f6cVar);
            b2.setText(cm.V2(on6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            k.addView(b2, zdf.t(-1, -2, 7, 24, 0, 24, 0));
            final f71 f71Var = new f71(f6cVar, context, true);
            f71Var.i(on6.M0(2131754298, null), false, true);
            f71Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final f71 f71Var2 = f71.this;
                    if (f71Var2.U) {
                        return;
                    }
                    f71Var2.setLoading(true);
                    final ep7 ep7Var = s1;
                    final String str3 = str;
                    final int i5 = i;
                    final Context context2 = context;
                    final f6c f6cVar2 = f6cVar;
                    final int i6 = f;
                    final yvc yvcVar2 = yvcVar;
                    final jz0[] jz0VarArr = r9;
                    uhf.c(2131624136, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new yvc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final f71 f71Var3 = f71.this;
                            if (!booleanValue) {
                                f71Var3.setLoading(false);
                                return;
                            }
                            final ep7 ep7Var2 = ep7Var;
                            luc a2 = ep7Var2.a2();
                            final int i7 = i5;
                            final Context context3 = context2;
                            final f6c f6cVar3 = f6cVar2;
                            final int i8 = i6;
                            final yvc yvcVar3 = yvcVar2;
                            final jz0[] jz0VarArr2 = jz0VarArr;
                            a2.a(str3, null, new yvc() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    f71 f71Var4 = f71.this;
                                    if (l == null) {
                                        f71Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User X1 = ep7Var2.X1(l);
                                    if (X1 == null) {
                                        f71Var4.setLoading(false);
                                        return;
                                    }
                                    e S = LaunchActivity.S();
                                    if (S == null) {
                                        f71Var4.setLoading(false);
                                        return;
                                    }
                                    tkd b3 = tkd.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                    final ty0 ty0Var = new ty0(context3, f6cVar3);
                                    final int i9 = i8;
                                    final yvc yvcVar4 = yvcVar3;
                                    ?? r6 = new vvc() {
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
                                            ty0Var.m(false);
                                            yvcVar4.a(Boolean.valueOf(booleanValue2));
                                            e S2 = LaunchActivity.S();
                                            if (booleanValue2 && S2 != null) {
                                                xv2.v(null, 2131754294, d51.b0(S2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    ty0Var.P0 = r6;
                                    ly0 ly0Var = ty0Var.H;
                                    if (ly0Var != 0) {
                                        ly0Var.setOnVerifiedAge(r6);
                                    }
                                    ty0Var.B(true);
                                    ty0Var.F0 = false;
                                    ty0Var.p0 = S.getParentActivity();
                                    ty0Var.x(S, b3);
                                    ty0Var.show();
                                    f71Var4.setLoading(false);
                                    jz0VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            k.addView(f71Var, zdf.t(-1, 48, 7, 2, 29, 2, 14));
            i2.show();
            final jz0[] jz0VarArr = {i2};
            i2.D();
            return;
        }
        yvcVar.a(Boolean.TRUE);
    }

    public final void D0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131747933, "NewTheme");
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131751670, "CreateNewThemeAlert");
        alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
        alertDialog$Builder.j(on6.M0(2131751662, "CreateTheme"), new s6c(this, (byte) 1));
        showDialog(eeVar);
    }

    public final void E0() {
        boolean z;
        i6c A0 = j6c.A0();
        boolean z2 = true;
        if (A0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new f9c(A0, false, 1, z, z2));
    }

    public final void G0(hob hobVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new tv9(this, hobVar, (byte) 21), parentActivity);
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
            SharedPreferences e1 = ep7.e1();
            boolean z4 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            hwa.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            qj8 qj8Var = new qj8();
            qj8Var.L = this;
            presentFragment(qj8Var);
        } else if (i == this.K) {
            SharedPreferences e12 = ep7.e1();
            boolean z6 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(z7);
            }
        } else if (i == this.I) {
            hwa.n0 = !hwa.n0;
            SharedPreferences.Editor edit3 = ep7.e1().edit();
            edit3.putBoolean("raise_to_speak", hwa.n0);
            edit3.apply();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(hwa.n0);
            }
        } else if (i == this.J) {
            hwa.p0 = !hwa.p0;
            SharedPreferences.Editor edit4 = ep7.e1().edit();
            edit4.putBoolean("next_media_on_tap", hwa.p0);
            edit4.apply();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(hwa.p0);
            }
        } else if (i == this.raiseToListenRow) {
            hwa.o0 = !hwa.o0;
            SharedPreferences.Editor edit5 = ep7.e1().edit();
            edit5.putBoolean("raise_to_listen", hwa.o0);
            edit5.apply();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(hwa.o0);
            }
            if (!hwa.o0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof f3c) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((f3c) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
        } else if (i == this.pauseOnRecordRow) {
            hwa.A0 = !hwa.A0;
            SharedPreferences.Editor edit6 = ep7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", hwa.A0);
            edit6.apply();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(hwa.A0);
            }
        } else if (i == this.pauseOnMediaRow) {
            hwa.B0 = !hwa.B0;
            SharedPreferences.Editor edit7 = ep7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", hwa.B0);
            edit7.apply();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(hwa.B0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.O) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout k = le9.k(context, 1);
                    CharSequence[] charSequenceArr = {on6.M0(2131751325, "DistanceUnitsAutomatic"), on6.M0(2131751324, "DistanceUnitsKilometers"), on6.M0(2131751323, "DistanceUnitsMiles")};
                    final int i5 = 0;
                    while (i5 < 3) {
                        ji9 ji9Var = new ji9(getParentActivity(), null);
                        float f3 = f2;
                        ji9Var.setPadding(cm.M(f2), 0, cm.M(f3), 0);
                        ji9Var.a(j6c.v0(null, j6c.a7, false), j6c.v0(null, j6c.y5, false));
                        CharSequence charSequence = charSequenceArr[i5];
                        if (i5 == hwa.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ji9Var.b(charSequence, z3);
                        int i6 = j6c.c6;
                        w2a c0 = j6c.c0(j6c.v0(null, i6, false), 2, -1);
                        i7c M = m7c.M(i6);
                        ji9Var.setBackground(c0);
                        m7c.j(ji9Var, c0, null, M, null);
                        k.addView(ji9Var);
                        ji9Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        hwa.o1 = i7;
                                        SharedPreferences.Editor edit8 = ep7.e1().edit();
                                        edit8.putInt("distanceSystemType", hwa.o1);
                                        edit8.apply();
                                        on6.g0 = null;
                                        themeActivity.W0 = true;
                                        co9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        hwa.l0 = i7;
                                        SharedPreferences.Editor edit9 = ep7.e1().edit();
                                        edit9.putInt("searchEngineType", hwa.l0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        co9 N2 = themeActivity.b.N(themeActivity.P);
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
                    alertDialog$Builder.a.V = on6.M0(2131751322, "DistanceUnitsTitle");
                    alertDialog$Builder.n(k);
                    alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                    ee eeVar = alertDialog$Builder.a;
                    atomicReference.set(eeVar);
                    showDialog(eeVar);
                }
            } else if (i == this.P) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout k2 = le9.k(context, 1);
                    ArrayList b = sca.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i7 = 0; i7 < size; i7++) {
                        charSequenceArr2[i7] = ((sca) b.get(i7)).a;
                        ji9 ji9Var2 = new ji9(getParentActivity(), null);
                        ji9Var2.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                        ji9Var2.a(j6c.v0(null, j6c.a7, false), j6c.v0(null, j6c.y5, false));
                        CharSequence charSequence2 = charSequenceArr2[i7];
                        if (i7 == hwa.l0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ji9Var2.b(charSequence2, z2);
                        int i8 = j6c.c6;
                        w2a c02 = j6c.c0(j6c.v0(null, i8, false), 2, -1);
                        i7c M2 = m7c.M(i8);
                        ji9Var2.setBackground(c02);
                        m7c.j(ji9Var2, c02, null, M2, null);
                        k2.addView(ji9Var2);
                        ji9Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        hwa.o1 = i72;
                                        SharedPreferences.Editor edit8 = ep7.e1().edit();
                                        edit8.putInt("distanceSystemType", hwa.o1);
                                        edit8.apply();
                                        on6.g0 = null;
                                        themeActivity.W0 = true;
                                        co9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        hwa.l0 = i72;
                                        SharedPreferences.Editor edit9 = ep7.e1().edit();
                                        edit9.putInt("searchEngineType", hwa.l0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        co9 N2 = themeActivity.b.N(themeActivity.P);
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
                    alertDialog$Builder2.a.V = on6.M0(2131745403, null);
                    alertDialog$Builder2.n(k2);
                    alertDialog$Builder2.g(on6.M0(2131752564, "Cancel"), null);
                    ee eeVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(eeVar2);
                    showDialog(eeVar2);
                }
            } else if (i == this.Q) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout k3 = le9.k(context, 1);
                    ji9 ji9Var3 = new ji9(getParentActivity(), null);
                    ji9Var3.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                    int i9 = j6c.a7;
                    int v0 = j6c.v0(null, i9, false);
                    int i10 = j6c.y5;
                    ji9Var3.a(v0, j6c.v0(null, i10, false));
                    ji9Var3.b(on6.M0(2131748113, null), !hwa.q0);
                    int i11 = j6c.c6;
                    w2a c03 = j6c.c0(j6c.v0(null, i11, false), 2, -1);
                    i7c M3 = m7c.M(i11);
                    ji9Var3.setBackground(c03);
                    m7c.j(ji9Var3, c03, null, M3, null);
                    k3.addView(ji9Var3);
                    ji9Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    hwa.q0 = false;
                                    hwa.x();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    co9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    uhf.c(2131624140, 2131746916, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new tv9(themeActivity, atomicReference4, (byte) 20));
                                    hwa.q0 = true;
                                    hwa.x();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    co9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ji9 ji9Var4 = new ji9(getParentActivity(), null);
                    ji9Var4.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                    ji9Var4.a(j6c.v0(null, i9, false), j6c.v0(null, i10, false));
                    String M03 = on6.M0(2131748110, null);
                    String M04 = on6.M0(2131748111, null);
                    boolean z8 = hwa.q0;
                    ji9Var4.a.setText(M03);
                    TextView textView = ji9Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    ji9Var4.c.a(z8, false);
                    w2a c04 = j6c.c0(j6c.v0(null, i11, false), 2, -1);
                    i7c M4 = m7c.M(i11);
                    ji9Var4.setBackground(c04);
                    m7c.j(ji9Var4, c04, null, M4, null);
                    k3.addView(ji9Var4);
                    ji9Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    hwa.q0 = false;
                                    hwa.x();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    co9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    uhf.c(2131624140, 2131746916, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new tv9(themeActivity, atomicReference4, (byte) 20));
                                    hwa.q0 = true;
                                    hwa.x();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    co9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.V = on6.M0(2131748114, null);
                    alertDialog$Builder3.n(k3);
                    alertDialog$Builder3.g(on6.M0(2131752564, "Cancel"), null);
                    ee eeVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(eeVar3);
                    showDialog(eeVar3);
                }
            } else if (i == this.H) {
                hwa.t0 = !hwa.t0;
                SharedPreferences.Editor edit8 = ep7.e1().edit();
                edit8.putBoolean("direct_share", hwa.t0);
                edit8.apply();
                s1b.o(org.telegram.messenger.a.b);
                l47.d0(ztc.w0).o();
                if (view instanceof f3c) {
                    ((f3c) view).setChecked(hwa.t0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().h5()) {
                    hob hobVar = new hob(this, view, (byte) 19);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.V = on6.M0(2131751772, null);
                    alertDialog$Builder4.a.X = on6.M0(2131751773, null);
                    alertDialog$Builder4.j(on6.M0(2131751776, null), new g8a(this, hobVar, (byte) 12));
                    alertDialog$Builder4.g(on6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().T4(false);
                if (view instanceof f3c) {
                    ((f3c) view).setChecked(getMessagesController().h5());
                }
            } else if (i != this.T) {
                if (i == this.U) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.V = on6.M0(2131744889, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{on6.M0(2131751559, "Default"), on6.M0(2131744885, "SortFirstName"), on6.M0(2131744884, "SortLastName")}, new c04(this, i, (byte) 2));
                        alertDialog$Builder5.g(on6.M0(2131752564, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.nightThemeRow) {
                    if ((on6.a0 && f <= cm.M(76.0f)) || (!on6.a0 && f >= view.getMeasuredWidth() - cm.M(76.0f))) {
                        g38 g38Var = (g38) view;
                        if (j6c.o == 0) {
                            j6c.o = 2;
                            g38Var.setChecked(true);
                        } else {
                            j6c.o = 0;
                            g38Var.setChecked(false);
                        }
                        j6c.u1();
                        j6c.B(true);
                        if (j6c.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = j6c.z0();
                        } else {
                            M0 = on6.M0(2131753769, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i12 = j6c.o;
                            if (i12 == 1) {
                                M02 = on6.M0(2131753773, "AutoNightScheduled");
                            } else if (i12 == 3) {
                                M02 = on6.M0(2131753772, "AutoNightSystemDefault");
                            } else {
                                M02 = on6.M0(2131753782, "AutoNightAdaptive");
                            }
                            M0 = ny6.m(M02, " ", M0);
                        }
                        g38Var.b(on6.M0(2131753770, "AutoNightTheme"), M0, 2131231855, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((on6.a0 && f <= cm.M(76.0f)) || (!on6.a0 && f >= view.getMeasuredWidth() - cm.M(76.0f))) {
                        g38 g38Var2 = (g38) view;
                        ep7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.v5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.K5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        g38Var2.setChecked(getMessagesController().S2());
                        return;
                    }
                    presentFragment(new uid(null));
                } else if (i == this.V) {
                    if (j6c.o != 0) {
                        j6c.o = 0;
                        O0(true);
                        j6c.B(false);
                    }
                } else if (i == this.W) {
                    if (j6c.o != 1) {
                        j6c.o = 1;
                        if (j6c.p) {
                            P0(null, true);
                        }
                        O0(true);
                        j6c.B(false);
                    }
                } else if (i == this.X) {
                    if (j6c.o != 2) {
                        j6c.o = 2;
                        O0(true);
                        j6c.B(false);
                    }
                } else if (i == this.Y) {
                    if (j6c.o != 3) {
                        j6c.o = 3;
                        O0(true);
                        j6c.B(false);
                    }
                } else if (i == this.b0) {
                    boolean z9 = !j6c.p;
                    j6c.p = z9;
                    ((f3c) view).setChecked(z9);
                    O0(true);
                    if (j6c.p) {
                        P0(null, true);
                    }
                    j6c.B(false);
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
                        presentFragment(new k6b());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new nk6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.e0) {
                        i2 = j6c.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = j6c.s;
                        i3 = i2 / 60;
                    }
                    int i13 = i2 - (i3 * 60);
                    final z4c z4cVar = (z4c) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                            int i16 = (i14 * 60) + i15;
                            int i17 = ThemeActivity.this.e0;
                            int i18 = i;
                            z4c z4cVar2 = z4cVar;
                            if (i18 == i17) {
                                j6c.r = i16;
                                z4cVar2.c(on6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                                return;
                            }
                            j6c.s = i16;
                            z4cVar2.c(on6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        }
                    }, i3, i13, true));
                }
            }
        }
    }

    public final int I0() {
        return this.sensitiveContentRow;
    }

    public final void J0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        boolean z;
        bn9 bn9Var = this.b;
        if (bn9Var != null && bn9Var.K && (f0Var = this.a) != null) {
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
                O0(true);
            }
        }
    }

    public final void K0(float r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.K0(float, int):void");
    }

    public final boolean L0(int i, boolean z) {
        if (i == hwa.U0) {
            return false;
        }
        hwa.U0 = i;
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putInt("bubbleRadius", hwa.U0);
        edit.commit();
        co9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof f7c) {
                f7c f7cVar = (f7c) view;
                bf2[] cells = f7cVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                f7cVar.invalidate();
            }
        }
        co9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof v6c) {
                v6c v6cVar = (v6c) view2;
                if (z) {
                    v6cVar.requestLayout();
                } else {
                    v6cVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != hwa.S0) {
            hwa.S0 = i;
            hwa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", hwa.S0);
                edit.commit();
                j6c.M();
                co9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof f7c) {
                        bf2[] cells = ((f7c) view).a.getCells();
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
        e6c e6cVar;
        if (this.s == null) {
            return;
        }
        i6c A0 = j6c.A0();
        h6c i2 = A0.i(false);
        ArrayList arrayList = A0.f0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.S(2);
            this.s.S(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (cm.R1()) {
            i = 18;
        } else {
            i = 16;
        }
        i6c A02 = j6c.A0();
        if (hwa.S0 == i && hwa.U0 == 17 && A02.W && A02.c0 == j6c.n && (i2 == null || (e6cVar = i2.y) == null || "d".equals(e6cVar.c))) {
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
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.dd));
        hashSet.add(Integer.valueOf(j6c.xb));
        hashSet.add(Integer.valueOf(j6c.wb));
        hashSet.add(Integer.valueOf(j6c.vb));
        hashSet.add(Integer.valueOf(j6c.ub));
        hashSet.add(Integer.valueOf(j6c.Qc));
        hashSet.add(Integer.valueOf(j6c.na));
        hashSet.add(Integer.valueOf(j6c.nb));
        hashSet.add(Integer.valueOf(j6c.mb));
        hashSet.add(Integer.valueOf(j6c.qb));
        hashSet.add(Integer.valueOf(j6c.pb));
        hashSet.add(Integer.valueOf(j6c.ob));
        hashSet.add(Integer.valueOf(j6c.lb));
        hashSet.add(Integer.valueOf(j6c.Oc));
        hashSet.add(Integer.valueOf(j6c.la));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.Cj));
        hashSet.add(Integer.valueOf(j6c.Ej));
        hashSet.add(Integer.valueOf(j6c.vi));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !j6c.i1();
        this.simpleActionBar.setBackButtonImage(2131231248);
        z2b z2bVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            z2bVar.setTitle(on6.M0(2131752853, "BrowseThemes"));
            f3b C = this.simpleActionBar.C();
            bi9 bi9Var = new bi9(2131624250, cm.M(28.0f), cm.M(28.0f), true, null);
            this.a1 = bi9Var;
            if (this.c1) {
                bi9Var.I(bi9Var.e[0] - 1);
            } else {
                bi9Var.I(0);
            }
            bi9 bi9Var2 = this.a1;
            bi9Var2.h = true;
            C.getClass();
            this.s = C.b(5, 0, null, bi9Var2, cm.M(48.0f), null);
        } else if (b == 0) {
            z2bVar.setTitle(on6.M0(2131752169, "ChatSettings"));
            g3b a = this.simpleActionBar.C().a(0, 2131231252);
            this.s = a;
            a.setContentDescription(on6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232377, on6.M0(2131745024, "ShareTheme"));
            this.s.e(3, 2131232130, on6.M0(2131751178, "EditThemeColors"));
            this.s.e(1, 2131232284, on6.M0(2131751668, "CreateNewThemeMenu"));
            this.s.e(4, 2131232355, on6.M0(2131743668, "ThemeResetToDefaults"));
            if (getMessagesController().j5 == null) {
                getMessagesController().R0(new nx9(this, (byte) 21));
            }
        } else {
            z2bVar.setTitle(on6.M0(2131753770, null));
        }
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u6c(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new ug6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((pg3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        this.b.setOnItemClickListener(new g8a(this, context, (byte) 13));
        if (b == 0) {
            pg3 pg3Var = new pg3();
            pg3Var.n(350L);
            pg3Var.o(i83.h);
            pg3Var.C = false;
            pg3Var.m = false;
            this.b.setItemAnimator(pg3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            cm.g3(new r6c(this, (byte) 0), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        ee eeVar;
        TLRPC.TL_theme tL_theme;
        int i5;
        int i6;
        if (i == v18.A4) {
            P0(null, true);
        } else if (i != v18.E4 && i != v18.n4) {
            if (i == v18.W5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == v18.v4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.y0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == v18.t4) {
                O0(true);
            } else {
                if (i == v18.N2) {
                    i6c i6cVar = (i6c) objArr[0];
                    h6c h6cVar = (h6c) objArr[1];
                    if (i6cVar == this.h && h6cVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().S2);
                        sb.append("/addtheme/");
                        if (h6cVar != null) {
                            tL_theme = h6cVar.r;
                        } else {
                            tL_theme = i6cVar.J;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new tva(getParentActivity(), null, sb2, false, sb2, false, null));
                        ee eeVar2 = this.r;
                        if (eeVar2 != null) {
                            eeVar2.dismiss();
                        }
                    }
                } else if (i == v18.O2) {
                    i6c i6cVar2 = (i6c) objArr[0];
                    h6c h6cVar2 = (h6c) objArr[1];
                    if (i6cVar2 == this.h && h6cVar2 == this.n && (eeVar = this.r) == null) {
                        eeVar.dismiss();
                    }
                } else if (i == v18.x4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (i6c) objArr[0];
                        this.n = (h6c) objArr[1];
                        ee eeVar3 = new ee(3, null, getParentActivity());
                        this.r = eeVar3;
                        eeVar3.m0 = true;
                        showDialog(eeVar3, new rp8(this, (byte) 12));
                    }
                } else if (i == v18.y4) {
                    N0();
                    if (this.f == 3) {
                        boolean i1 = j6c.i1();
                        boolean z = !i1;
                        if (this.c1 != z) {
                            this.c1 = z;
                            bi9 bi9Var = this.a1;
                            if (!i1) {
                                i4 = bi9Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            bi9Var.L(i4);
                            this.s.getIconView().d();
                        }
                        if (this.x0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof th3) {
                                    ((th3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == v18.Z4) {
                    int i8 = this.x0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == v18.W3 || i == v18.T3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            bn9 bn9Var = this.b;
            if (bn9Var != null) {
                bn9Var.m1();
            }
            N0();
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 16, new Class[]{z4c.class, f3c.class, qq5.class, b11.class, r9c.class, f7c.class, v6c.class, y6c.class, g38.class, org.telegram.ui.Cells.f.class, a7c.class, b3c.class, ui8.class, tyb.class, th3.class, ps.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
        int i = j6c.k6;
        arrayList.add(new o7c(this.b, 0, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.b, 0, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.G6;
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        int i3 = j6c.H6;
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.b, 0, new Class[]{y6c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.a7));
        arrayList.add(new o7c(this.b, 0, new Class[]{y6c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b7));
        arrayList.add(new o7c(this.b, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.b, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Pc));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Fd));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Lb));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Hd));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Nb));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Jd));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ob));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ld));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Qb));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Yd));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.dc));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Zd));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Yb));
        int i4 = j6c.B6;
        arrayList.add(new o7c(this.b, 0, new Class[]{ps.class}, (Paint) null, (Drawable[]) null, (n7c) null, i4));
        int i5 = j6c.C6;
        arrayList.add(new o7c(this.b, 0, new Class[]{ps.class}, (Paint) null, (Drawable[]) null, (n7c) null, i5));
        arrayList.addAll(dlf.a(new l20(this, (byte) 21), i4, j6c.A6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        v18.e().b(this, v18.A4);
        v18.e().b(this, v18.E4);
        v18.e().b(this, v18.t4);
        v18.e().b(this, v18.v4);
        v18.e().b(this, v18.n4);
        v18.e().b(this, v18.x4);
        v18.e().b(this, v18.y4);
        v18.e().b(this, v18.Z4);
        getNotificationCenter().b(this, v18.T3);
        getNotificationCenter().b(this, v18.W3);
        getNotificationCenter().b(this, v18.N2);
        getNotificationCenter().b(this, v18.O2);
        getNotificationCenter().b(this, v18.W5);
        if (this.f == 0) {
            j6c.k1(this.currentAccount, true);
            j6c.C(true);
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
        v18.e().n(this, v18.A4);
        v18.e().n(this, v18.E4);
        v18.e().n(this, v18.t4);
        v18.e().n(this, v18.v4);
        v18.e().n(this, v18.n4);
        v18.e().n(this, v18.x4);
        v18.e().n(this, v18.y4);
        v18.e().n(this, v18.Z4);
        getNotificationCenter().n(this, v18.T3);
        getNotificationCenter().n(this, v18.W3);
        getNotificationCenter().n(this, v18.N2);
        getNotificationCenter().n(this, v18.O2);
        getNotificationCenter().n(this, v18.W5);
        j6c.u1();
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
            cm.Y2(getParentActivity(), this.classGuid);
            cm.j3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
