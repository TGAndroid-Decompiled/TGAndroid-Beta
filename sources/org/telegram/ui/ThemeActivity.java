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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements a38 {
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
    public final jq6 Y0;
    public int Z;
    public final jq6 Z0;
    public f0 a;
    public int a0;
    public qj9 a1;
    private int appIconSelectorRow;
    public oo9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public dsd c;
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
    public nrd h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public mrd n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public df r;
    public int r0;
    private int raiseToListenRow;
    public u4b s;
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
        public nrd d;
        public mrd e;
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
            float M = an.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(an.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (an.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, an.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (an.M(7.0f) * this.c), measuredHeight, an.M(2.0f), paint);
                canvas.drawCircle((an.M(7.0f) * this.c) + measuredWidth, measuredHeight, an.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 != 0 && this.c != 1.0f) {
                paint.setColor(i2);
                canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * an.M(8.0f), paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(qo6.M0(2131751938, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(62.0f), 1073741824));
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
        this.p0 = pxa.B0 ? 1 : 0;
        this.Y0 = new jq6(this, (byte) 2);
        this.Z0 = new jq6(this, (byte) 2);
        this.f = i;
        O0(true);
    }

    public static String F0() {
        int i = ord.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = ord.t;
        int i4 = i3 / 60;
        return qo6.a0("AutoNightUpdateLocationInfo", null, 2131753734, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final krd krdVar, final qhe qheVar, final Context context) {
        final kq7 w1 = kq7.w1(i);
        final String str = w1.r4.g3.f;
        String str2 = w1.r4.h3.f;
        final int f = w1.r4.W0.f();
        if (!TextUtils.isEmpty(str) && w1.r4.l.f) {
            d01 h = de9.h(1, krdVar, context, false);
            LinearLayout j = de9.j(context, 1);
            j.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
            j.setClipChildren(false);
            j.setClipToPadding(false);
            h.Q = j;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = an.M(80.0f);
            int i2 = ord.xi;
            ShapeDrawable I = ord.I(M, ord.u0(i2, krdVar));
            msd M2 = qsd.M(i2);
            frameLayout.setBackground(I);
            qsd.j(frameLayout, I, M2, null, krdVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231190);
            frameLayout.addView(imageView, tzg.e(50, 50, 17));
            j.addView(frameLayout, tzg.t(80, 80, 1, 0, 20, 0, 8));
            int i3 = ord.d5;
            TextView b = c9h.b(context, 20.0f, i3, true, krdVar);
            b.setText(qo6.M0(2131754292, null));
            b.setGravity(17);
            j.addView(b, tzg.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = c9h.b(context, 14.0f, i3, false, krdVar);
            b2.setText(an.X2(qo6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            j.addView(b2, tzg.t(-1, -2, 7, 24, 0, 24, 0));
            final z71 z71Var = new z71(krdVar, context, true);
            z71Var.i(qo6.M0(2131754298, null), false, true);
            z71Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final z71 z71Var2 = z71.this;
                    if (z71Var2.U) {
                        return;
                    }
                    z71Var2.setLoading(true);
                    final kq7 kq7Var = w1;
                    final String str3 = str;
                    final int i4 = i;
                    final Context context2 = context;
                    final krd krdVar2 = krdVar;
                    final int i5 = f;
                    final qhe qheVar2 = qheVar;
                    final d01[] d01VarArr = r9;
                    o3h.c(2131624137, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new qhe() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final z71 z71Var3 = z71.this;
                            if (!booleanValue) {
                                z71Var3.setLoading(false);
                                return;
                            }
                            final kq7 kq7Var2 = kq7Var;
                            yfe e2 = kq7Var2.e2();
                            final int i6 = i4;
                            final Context context3 = context2;
                            final krd krdVar3 = krdVar2;
                            final int i7 = i5;
                            final qhe qheVar3 = qheVar2;
                            final d01[] d01VarArr2 = d01VarArr;
                            e2.a(str3, null, new qhe() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    z71 z71Var4 = z71.this;
                                    if (l == null) {
                                        z71Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User b22 = kq7Var2.b2(l);
                                    if (b22 == null) {
                                        z71Var4.setLoading(false);
                                        return;
                                    }
                                    e T = LaunchActivity.T();
                                    if (T == null) {
                                        z71Var4.setLoading(false);
                                        return;
                                    }
                                    o6f b3 = o6f.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, b22, 0, false, false);
                                    final nz0 nz0Var = new nz0(context3, krdVar3);
                                    final int i8 = i7;
                                    final qhe qheVar4 = qheVar3;
                                    ?? r6 = new nhe() {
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
                                            nz0Var.m(false);
                                            qheVar4.a(Boolean.valueOf(booleanValue2));
                                            e T2 = LaunchActivity.T();
                                            if (booleanValue2 && T2 != null) {
                                                sw2.v(null, 2131754294, x51.b0(T2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    nz0Var.P0 = r6;
                                    fz0 fz0Var = nz0Var.H;
                                    if (fz0Var != 0) {
                                        fz0Var.setOnVerifiedAge(r6);
                                    }
                                    nz0Var.B(true);
                                    nz0Var.F0 = false;
                                    nz0Var.p0 = T.getParentActivity();
                                    nz0Var.x(T, b3);
                                    nz0Var.show();
                                    z71Var4.setLoading(false);
                                    d01VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            j.addView(z71Var, tzg.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final d01[] d01VarArr = {h};
            h.D();
            return;
        }
        qheVar.a(Boolean.TRUE);
    }

    public final void D0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131747892, "NewTheme");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131751634, "CreateNewThemeAlert");
        alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
        alertDialog$Builder.j(qo6.M0(2131751626, "CreateTheme"), new xrd(this, (byte) 1));
        showDialog(dfVar);
    }

    public final void E0() {
        boolean z;
        nrd B0 = ord.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new jud(B0, false, 1, z, z2));
    }

    public final void G0(lpb lpbVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new pu9(this, lpbVar, (byte) 26), parentActivity);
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
            SharedPreferences g1 = kq7.g1();
            boolean z4 = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            pxa.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof lod) {
                ((lod) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            yk8 yk8Var = new yk8();
            yk8Var.L = this;
            presentFragment(yk8Var);
        } else if (i == this.K) {
            SharedPreferences g12 = kq7.g1();
            boolean z6 = g12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = g12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof lod) {
                ((lod) view).setChecked(z7);
            }
        } else if (i == this.I) {
            pxa.m0 = !pxa.m0;
            SharedPreferences.Editor edit3 = kq7.g1().edit();
            edit3.putBoolean("raise_to_speak", pxa.m0);
            edit3.apply();
            if (view instanceof lod) {
                ((lod) view).setChecked(pxa.m0);
            }
        } else if (i == this.J) {
            pxa.o0 = !pxa.o0;
            SharedPreferences.Editor edit4 = kq7.g1().edit();
            edit4.putBoolean("next_media_on_tap", pxa.o0);
            edit4.apply();
            if (view instanceof lod) {
                ((lod) view).setChecked(pxa.o0);
            }
        } else if (i == this.raiseToListenRow) {
            pxa.n0 = !pxa.n0;
            SharedPreferences.Editor edit5 = kq7.g1().edit();
            edit5.putBoolean("raise_to_listen", pxa.n0);
            edit5.apply();
            if (view instanceof lod) {
                ((lod) view).setChecked(pxa.n0);
            }
            if (!pxa.n0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof lod) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((lod) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
        } else if (i == this.pauseOnRecordRow) {
            pxa.z0 = !pxa.z0;
            SharedPreferences.Editor edit6 = kq7.g1().edit();
            edit6.putBoolean("pauseMusicOnRecord", pxa.z0);
            edit6.apply();
            if (view instanceof lod) {
                ((lod) view).setChecked(pxa.z0);
            }
        } else if (i == this.pauseOnMediaRow) {
            pxa.A0 = !pxa.A0;
            SharedPreferences.Editor edit7 = kq7.g1().edit();
            edit7.putBoolean("pauseMusicOnMedia", pxa.A0);
            edit7.apply();
            if (view instanceof lod) {
                ((lod) view).setChecked(pxa.A0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.O) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout j = de9.j(context, 1);
                    CharSequence[] charSequenceArr = {qo6.M0(2131751289, "DistanceUnitsAutomatic"), qo6.M0(2131751288, "DistanceUnitsKilometers"), qo6.M0(2131751287, "DistanceUnitsMiles")};
                    final int i5 = 0;
                    while (i5 < 3) {
                        yj9 yj9Var = new yj9(getParentActivity(), null);
                        float f3 = f2;
                        yj9Var.setPadding(an.M(f2), 0, an.M(f3), 0);
                        yj9Var.a(ord.v0(null, ord.a7, false), ord.v0(null, ord.y5, false));
                        CharSequence charSequence = charSequenceArr[i5];
                        if (i5 == pxa.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        yj9Var.b(charSequence, z3);
                        int i6 = ord.c6;
                        e4a d0 = ord.d0(ord.v0(null, i6, false), 2, -1);
                        msd M = qsd.M(i6);
                        yj9Var.setBackground(d0);
                        qsd.j(yj9Var, d0, null, M, null);
                        j.addView(yj9Var);
                        yj9Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        pxa.o1 = i7;
                                        SharedPreferences.Editor edit8 = kq7.g1().edit();
                                        edit8.putInt("distanceSystemType", pxa.o1);
                                        edit8.apply();
                                        qo6.g0 = null;
                                        themeActivity.W0 = true;
                                        pp9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        pxa.k0 = i7;
                                        SharedPreferences.Editor edit9 = kq7.g1().edit();
                                        edit9.putInt("searchEngineType", pxa.k0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        pp9 N2 = themeActivity.b.N(themeActivity.P);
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
                    alertDialog$Builder.a.V = qo6.M0(2131751286, "DistanceUnitsTitle");
                    alertDialog$Builder.n(j);
                    alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
                    df dfVar = alertDialog$Builder.a;
                    atomicReference.set(dfVar);
                    showDialog(dfVar);
                }
            } else if (i == this.P) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout j2 = de9.j(context, 1);
                    ArrayList b = zda.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i7 = 0; i7 < size; i7++) {
                        charSequenceArr2[i7] = ((zda) b.get(i7)).a;
                        yj9 yj9Var2 = new yj9(getParentActivity(), null);
                        yj9Var2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                        yj9Var2.a(ord.v0(null, ord.a7, false), ord.v0(null, ord.y5, false));
                        CharSequence charSequence2 = charSequenceArr2[i7];
                        if (i7 == pxa.k0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        yj9Var2.b(charSequence2, z2);
                        int i8 = ord.c6;
                        e4a d02 = ord.d0(ord.v0(null, i8, false), 2, -1);
                        msd M2 = qsd.M(i8);
                        yj9Var2.setBackground(d02);
                        qsd.j(yj9Var2, d02, null, M2, null);
                        j2.addView(yj9Var2);
                        yj9Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        pxa.o1 = i72;
                                        SharedPreferences.Editor edit8 = kq7.g1().edit();
                                        edit8.putInt("distanceSystemType", pxa.o1);
                                        edit8.apply();
                                        qo6.g0 = null;
                                        themeActivity.W0 = true;
                                        pp9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        pxa.k0 = i72;
                                        SharedPreferences.Editor edit9 = kq7.g1().edit();
                                        edit9.putInt("searchEngineType", pxa.k0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        pp9 N2 = themeActivity.b.N(themeActivity.P);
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
                    alertDialog$Builder2.a.V = qo6.M0(2131745361, null);
                    alertDialog$Builder2.n(j2);
                    alertDialog$Builder2.g(qo6.M0(2131752532, "Cancel"), null);
                    df dfVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(dfVar2);
                    showDialog(dfVar2);
                }
            } else if (i == this.Q) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout j3 = de9.j(context, 1);
                    yj9 yj9Var3 = new yj9(getParentActivity(), null);
                    yj9Var3.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                    int i9 = ord.a7;
                    int v0 = ord.v0(null, i9, false);
                    int i10 = ord.y5;
                    yj9Var3.a(v0, ord.v0(null, i10, false));
                    yj9Var3.b(qo6.M0(2131748072, null), !pxa.p0);
                    int i11 = ord.c6;
                    e4a d03 = ord.d0(ord.v0(null, i11, false), 2, -1);
                    msd M3 = qsd.M(i11);
                    yj9Var3.setBackground(d03);
                    qsd.j(yj9Var3, d03, null, M3, null);
                    j3.addView(yj9Var3);
                    yj9Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    pxa.p0 = false;
                                    pxa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    pp9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    o3h.c(2131624141, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new pu9(themeActivity, atomicReference4, (byte) 25));
                                    pxa.p0 = true;
                                    pxa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    pp9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    yj9 yj9Var4 = new yj9(getParentActivity(), null);
                    yj9Var4.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                    yj9Var4.a(ord.v0(null, i9, false), ord.v0(null, i10, false));
                    String M03 = qo6.M0(2131748069, null);
                    String M04 = qo6.M0(2131748070, null);
                    boolean z8 = pxa.p0;
                    yj9Var4.a.setText(M03);
                    TextView textView = yj9Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    yj9Var4.c.a(z8, false);
                    e4a d04 = ord.d0(ord.v0(null, i11, false), 2, -1);
                    msd M4 = qsd.M(i11);
                    yj9Var4.setBackground(d04);
                    qsd.j(yj9Var4, d04, null, M4, null);
                    j3.addView(yj9Var4);
                    yj9Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    pxa.p0 = false;
                                    pxa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    pp9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    o3h.c(2131624141, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new pu9(themeActivity, atomicReference4, (byte) 25));
                                    pxa.p0 = true;
                                    pxa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    pp9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.V = qo6.M0(2131748073, null);
                    alertDialog$Builder3.n(j3);
                    alertDialog$Builder3.g(qo6.M0(2131752532, "Cancel"), null);
                    df dfVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(dfVar3);
                    showDialog(dfVar3);
                }
            } else if (i == this.H) {
                pxa.s0 = !pxa.s0;
                SharedPreferences.Editor edit8 = kq7.g1().edit();
                edit8.putBoolean("direct_share", pxa.s0);
                edit8.apply();
                y2b.o(org.telegram.messenger.a.b);
                q57.e0(mfe.w0).p();
                if (view instanceof lod) {
                    ((lod) view).setChecked(pxa.s0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().n5()) {
                    lpb lpbVar = new lpb(this, view, (byte) 27);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.V = qo6.M0(2131751736, null);
                    alertDialog$Builder4.a.X = qo6.M0(2131751737, null);
                    alertDialog$Builder4.j(qo6.M0(2131751740, null), new m6a(this, lpbVar, (byte) 13));
                    alertDialog$Builder4.g(qo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().Z4(false);
                if (view instanceof lod) {
                    ((lod) view).setChecked(getMessagesController().n5());
                }
            } else if (i != this.T) {
                if (i == this.U) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.V = qo6.M0(2131744818, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{qo6.M0(2131751523, "Default"), qo6.M0(2131744814, "SortFirstName"), qo6.M0(2131744813, "SortLastName")}, new e14(this, i, (byte) 2));
                        alertDialog$Builder5.g(qo6.M0(2131752532, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.nightThemeRow) {
                    if ((qo6.a0 && f <= an.M(76.0f)) || (!qo6.a0 && f >= view.getMeasuredWidth() - an.M(76.0f))) {
                        p48 p48Var = (p48) view;
                        if (ord.o == 0) {
                            ord.o = 2;
                            p48Var.setChecked(true);
                        } else {
                            ord.o = 0;
                            p48Var.setChecked(false);
                        }
                        ord.v1();
                        ord.B(true);
                        if (ord.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = ord.A0();
                        } else {
                            M0 = qo6.M0(2131753737, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i12 = ord.o;
                            if (i12 == 1) {
                                M02 = qo6.M0(2131753741, "AutoNightScheduled");
                            } else if (i12 == 3) {
                                M02 = qo6.M0(2131753740, "AutoNightSystemDefault");
                            } else {
                                M02 = qo6.M0(2131753750, "AutoNightAdaptive");
                            }
                            M0 = qz6.n(M02, " ", M0);
                        }
                        p48Var.b(qo6.M0(2131753738, "AutoNightTheme"), M0, 2131231856, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((qo6.a0 && f <= an.M(76.0f)) || (!qo6.a0 && f >= view.getMeasuredWidth() - an.M(76.0f))) {
                        p48 p48Var2 = (p48) view;
                        kq7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.w5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.Q5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        p48Var2.setChecked(getMessagesController().W2());
                        return;
                    }
                    presentFragment(new q4f(null));
                } else if (i == this.V) {
                    if (ord.o != 0) {
                        ord.o = 0;
                        O0(true);
                        ord.B(false);
                    }
                } else if (i == this.W) {
                    if (ord.o != 1) {
                        ord.o = 1;
                        if (ord.p) {
                            P0(null, true);
                        }
                        O0(true);
                        ord.B(false);
                    }
                } else if (i == this.X) {
                    if (ord.o != 2) {
                        ord.o = 2;
                        O0(true);
                        ord.B(false);
                    }
                } else if (i == this.Y) {
                    if (ord.o != 3) {
                        ord.o = 3;
                        O0(true);
                        ord.B(false);
                    }
                } else if (i == this.b0) {
                    boolean z9 = !ord.p;
                    ord.p = z9;
                    ((lod) view).setChecked(z9);
                    O0(true);
                    if (ord.p) {
                        P0(null, true);
                    }
                    ord.B(false);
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
                        presentFragment(new z7b());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new ql6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.e0) {
                        i2 = ord.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = ord.s;
                        i3 = i2 / 60;
                    }
                    int i13 = i2 - (i3 * 60);
                    final fqd fqdVar = (fqd) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                            int i16 = (i14 * 60) + i15;
                            int i17 = ThemeActivity.this.e0;
                            int i18 = i;
                            fqd fqdVar2 = fqdVar;
                            if (i18 == i17) {
                                ord.r = i16;
                                fqdVar2.c(qo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                                return;
                            }
                            ord.s = i16;
                            fqdVar2.c(qo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        }
                    }, i3, i13, true));
                }
            }
        }
    }

    public final int I0() {
        return this.sensitiveContentRow;
    }

    public final void J0(ahc ahcVar) {
        f0 f0Var;
        boolean z;
        oo9 oo9Var = this.b;
        if (oo9Var != null && oo9Var.K && (f0Var = this.a) != null) {
            int i = this.sensitiveContentRow;
            boolean z2 = false;
            if (i >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (ahcVar != null && ahcVar.sensitive_can_change) {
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
        if (i == pxa.U0) {
            return false;
        }
        pxa.U0 = i;
        SharedPreferences.Editor edit = kq7.g1().edit();
        edit.putInt("bubbleRadius", pxa.U0);
        edit.commit();
        pp9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof jsd) {
                jsd jsdVar = (jsd) view;
                wf2[] cells = jsdVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                jsdVar.invalidate();
            }
        }
        pp9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof zrd) {
                zrd zrdVar = (zrd) view2;
                if (z) {
                    zrdVar.requestLayout();
                } else {
                    zrdVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != pxa.S0) {
            pxa.S0 = i;
            pxa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", pxa.S0);
                edit.commit();
                ord.N();
                pp9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof jsd) {
                        wf2[] cells = ((jsd) view).a.getCells();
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
        jrd jrdVar;
        if (this.s == null) {
            return;
        }
        nrd B0 = ord.B0();
        mrd i2 = B0.i(false);
        ArrayList arrayList = B0.f0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.S(2);
            this.s.S(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (an.S1()) {
            i = 18;
        } else {
            i = 16;
        }
        nrd B02 = ord.B0();
        if (pxa.S0 == i && pxa.U0 == 17 && B02.W && B02.c0 == ord.n && (i2 == null || (jrdVar = i2.y) == null || "d".equals(jrdVar.c))) {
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
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.dd));
        hashSet.add(Integer.valueOf(ord.xb));
        hashSet.add(Integer.valueOf(ord.wb));
        hashSet.add(Integer.valueOf(ord.vb));
        hashSet.add(Integer.valueOf(ord.ub));
        hashSet.add(Integer.valueOf(ord.Qc));
        hashSet.add(Integer.valueOf(ord.na));
        hashSet.add(Integer.valueOf(ord.nb));
        hashSet.add(Integer.valueOf(ord.mb));
        hashSet.add(Integer.valueOf(ord.qb));
        hashSet.add(Integer.valueOf(ord.pb));
        hashSet.add(Integer.valueOf(ord.ob));
        hashSet.add(Integer.valueOf(ord.lb));
        hashSet.add(Integer.valueOf(ord.Oc));
        hashSet.add(Integer.valueOf(ord.la));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.Cj));
        hashSet.add(Integer.valueOf(ord.Ej));
        hashSet.add(Integer.valueOf(ord.vi));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !ord.j1();
        this.simpleActionBar.setBackButtonImage(2131231249);
        n4b n4bVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            n4bVar.setTitle(qo6.M0(2131752821, "BrowseThemes"));
            t4b E = this.simpleActionBar.E();
            qj9 qj9Var = new qj9(2131624251, an.M(28.0f), an.M(28.0f), true, null);
            this.a1 = qj9Var;
            if (this.c1) {
                qj9Var.I(qj9Var.e[0] - 1);
            } else {
                qj9Var.I(0);
            }
            qj9 qj9Var2 = this.a1;
            qj9Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, qj9Var2, an.M(48.0f), null);
        } else if (b == 0) {
            n4bVar.setTitle(qo6.M0(2131752134, "ChatSettings"));
            u4b a = this.simpleActionBar.E().a(0, 2131231253);
            this.s = a;
            a.setContentDescription(qo6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232378, qo6.M0(2131744982, "ShareTheme"));
            this.s.e(3, 2131232131, qo6.M0(2131751142, "EditThemeColors"));
            this.s.e(1, 2131232285, qo6.M0(2131751632, "CreateNewThemeMenu"));
            this.s.e(4, 2131232356, qo6.M0(2131743597, "ThemeResetToDefaults"));
            if (getMessagesController().k5 == null) {
                getMessagesController().T0(new rx9(this, (byte) 24));
            }
        } else {
            n4bVar.setTitle(qo6.M0(2131753738, null));
        }
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yrd(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new xh6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((lh3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new m6a(this, context, (byte) 14));
        if (b == 0) {
            lh3 lh3Var = new lh3();
            lh3Var.n(350L);
            lh3Var.o(d93.h);
            lh3Var.C = false;
            lh3Var.m = false;
            this.b.setItemAnimator(lh3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            an.i3(new wrd(this, (byte) 0), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        df dfVar;
        TLRPC.TL_theme tL_theme;
        int i5;
        int i6;
        if (i == e38.E4) {
            P0(null, true);
        } else if (i != e38.I4 && i != e38.r4) {
            if (i == e38.a6) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == e38.z4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.y0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == e38.x4) {
                O0(true);
            } else {
                if (i == e38.N2) {
                    nrd nrdVar = (nrd) objArr[0];
                    mrd mrdVar = (mrd) objArr[1];
                    if (nrdVar == this.h && mrdVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().S2);
                        sb.append("/addtheme/");
                        if (mrdVar != null) {
                            tL_theme = mrdVar.r;
                        } else {
                            tL_theme = nrdVar.J;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new bxa(getParentActivity(), null, sb2, false, sb2, false, null));
                        df dfVar2 = this.r;
                        if (dfVar2 != null) {
                            dfVar2.dismiss();
                        }
                    }
                } else if (i == e38.O2) {
                    nrd nrdVar2 = (nrd) objArr[0];
                    mrd mrdVar2 = (mrd) objArr[1];
                    if (nrdVar2 == this.h && mrdVar2 == this.n && (dfVar = this.r) == null) {
                        dfVar.dismiss();
                    }
                } else if (i == e38.B4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (nrd) objArr[0];
                        this.n = (mrd) objArr[1];
                        df dfVar3 = new df(3, null, getParentActivity());
                        this.r = dfVar3;
                        dfVar3.m0 = true;
                        showDialog(dfVar3, new ar8(this, (byte) 12));
                    }
                } else if (i == e38.C4) {
                    N0();
                    if (this.f == 3) {
                        boolean j1 = ord.j1();
                        boolean z = !j1;
                        if (this.c1 != z) {
                            this.c1 = z;
                            qj9 qj9Var = this.a1;
                            if (!j1) {
                                i4 = qj9Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            qj9Var.L(i4);
                            this.s.getIconView().d();
                        }
                        if (this.x0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof pi3) {
                                    ((pi3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == e38.d5) {
                    int i8 = this.x0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == e38.Z3 || i == e38.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            oo9 oo9Var = this.b;
            if (oo9Var != null) {
                oo9Var.n1();
            }
            N0();
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 16, new Class[]{fqd.class, lod.class, or5.class, v11.class, xud.class, jsd.class, zrd.class, csd.class, p48.class, org.telegram.ui.Cells.f.class, esd.class, hod.class, ck8.class, o0c.class, pi3.class, ot.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        int i = ord.k6;
        arrayList.add(new ssd(this.b, 0, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.b, 0, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, i));
        int i2 = ord.G6;
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        int i3 = ord.H6;
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.b, 0, new Class[]{csd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.a7));
        arrayList.add(new ssd(this.b, 0, new Class[]{csd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.b7));
        arrayList.add(new ssd(this.b, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.b, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Pc));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Fd));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Lb));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Hd));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Nb));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Jd));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ob));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ld));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Qb));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Yd));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.dc));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Zd));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Yb));
        int i4 = ord.B6;
        arrayList.add(new ssd(this.b, 0, new Class[]{ot.class}, (Paint) null, (Drawable[]) null, (rsd) null, i4));
        int i5 = ord.C6;
        arrayList.add(new ssd(this.b, 0, new Class[]{ot.class}, (Paint) null, (Drawable[]) null, (rsd) null, i5));
        arrayList.addAll(c7h.a(new k30(this, (byte) 21), i4, ord.A6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        e38.e().b(this, e38.E4);
        e38.e().b(this, e38.I4);
        e38.e().b(this, e38.x4);
        e38.e().b(this, e38.z4);
        e38.e().b(this, e38.r4);
        e38.e().b(this, e38.B4);
        e38.e().b(this, e38.C4);
        e38.e().b(this, e38.d5);
        getNotificationCenter().b(this, e38.W3);
        getNotificationCenter().b(this, e38.Z3);
        getNotificationCenter().b(this, e38.N2);
        getNotificationCenter().b(this, e38.O2);
        getNotificationCenter().b(this, e38.a6);
        if (this.f == 0) {
            ord.l1(this.currentAccount, true);
            ord.C(true);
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
        e38.e().n(this, e38.E4);
        e38.e().n(this, e38.I4);
        e38.e().n(this, e38.x4);
        e38.e().n(this, e38.z4);
        e38.e().n(this, e38.r4);
        e38.e().n(this, e38.B4);
        e38.e().n(this, e38.C4);
        e38.e().n(this, e38.d5);
        getNotificationCenter().n(this, e38.W3);
        getNotificationCenter().n(this, e38.Z3);
        getNotificationCenter().n(this, e38.N2);
        getNotificationCenter().n(this, e38.O2);
        getNotificationCenter().n(this, e38.a6);
        ord.v1();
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
            an.a3(getParentActivity(), this.classGuid);
            an.l3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
