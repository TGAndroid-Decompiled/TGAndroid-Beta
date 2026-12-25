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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements r28 {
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
    public final nq6 Y0;
    public int Z;
    public final nq6 Z0;
    public f0 a;
    public int a0;
    public vi9 a1;
    private int appIconSelectorRow;
    public un9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public s7c c;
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
    public c7c h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public b7c n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public ef r;
    public int r0;
    private int raiseToListenRow;
    public c4b s;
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
        public c7c d;
        public b7c e;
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
            float M = cn.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cn.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (cn.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, cn.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (cn.M(7.0f) * this.c), measuredHeight, cn.M(2.0f), paint);
                canvas.drawCircle((cn.M(7.0f) * this.c) + measuredWidth, measuredHeight, cn.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 != 0 && this.c != 1.0f) {
                paint.setColor(i2);
                canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * cn.M(8.0f), paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(uo6.M0(2131751938, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(62.0f), 1073741824));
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
        this.p0 = xwa.B0 ? 1 : 0;
        this.Y0 = new nq6(this, (byte) 2);
        this.Z0 = new nq6(this, (byte) 2);
        this.f = i;
        O0(true);
    }

    public static String F0() {
        int i = d7c.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = d7c.t;
        int i4 = i3 / 60;
        return uo6.a0("AutoNightUpdateLocationInfo", null, 2131753734, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final z6c z6cVar, final cxc cxcVar, final Context context) {
        final cq7 w1 = cq7.w1(i);
        final String str = w1.r4.e3.f;
        String str2 = w1.r4.f3.f;
        final int f = w1.r4.U0.f();
        if (!TextUtils.isEmpty(str) && w1.r4.l.f) {
            h01 h = hd9.h(1, z6cVar, context, false);
            LinearLayout j = hd9.j(context, 1);
            j.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
            j.setClipChildren(false);
            j.setClipToPadding(false);
            h.Q = j;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = cn.M(80.0f);
            int i2 = d7c.xi;
            ShapeDrawable I = d7c.I(M, d7c.u0(i2, z6cVar));
            b8c M2 = f8c.M(i2);
            frameLayout.setBackground(I);
            f8c.j(frameLayout, I, M2, null, z6cVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231190);
            frameLayout.addView(imageView, eff.e(50, 50, 17));
            j.addView(frameLayout, eff.t(80, 80, 1, 0, 20, 0, 8));
            int i3 = d7c.d5;
            TextView b = eof.b(context, 20.0f, i3, true, z6cVar);
            b.setText(uo6.M0(2131754292, null));
            b.setGravity(17);
            j.addView(b, eff.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = eof.b(context, 14.0f, i3, false, z6cVar);
            b2.setText(cn.W2(uo6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            j.addView(b2, eff.t(-1, -2, 7, 24, 0, 24, 0));
            final d81 d81Var = new d81(z6cVar, context, true);
            d81Var.i(uo6.M0(2131754298, null), false, true);
            d81Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final d81 d81Var2 = d81.this;
                    if (d81Var2.U) {
                        return;
                    }
                    d81Var2.setLoading(true);
                    final cq7 cq7Var = w1;
                    final String str3 = str;
                    final int i4 = i;
                    final Context context2 = context;
                    final z6c z6cVar2 = z6cVar;
                    final int i5 = f;
                    final cxc cxcVar2 = cxcVar;
                    final h01[] h01VarArr = r9;
                    zif.c(2131624137, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new cxc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final d81 d81Var3 = d81.this;
                            if (!booleanValue) {
                                d81Var3.setLoading(false);
                                return;
                            }
                            final cq7 cq7Var2 = cq7Var;
                            kvc e2 = cq7Var2.e2();
                            final int i6 = i4;
                            final Context context3 = context2;
                            final z6c z6cVar3 = z6cVar2;
                            final int i7 = i5;
                            final cxc cxcVar3 = cxcVar2;
                            final h01[] h01VarArr2 = h01VarArr;
                            e2.a(str3, null, new cxc() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    d81 d81Var4 = d81.this;
                                    if (l == null) {
                                        d81Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User b22 = cq7Var2.b2(l);
                                    if (b22 == null) {
                                        d81Var4.setLoading(false);
                                        return;
                                    }
                                    e T = LaunchActivity.T();
                                    if (T == null) {
                                        d81Var4.setLoading(false);
                                        return;
                                    }
                                    amd b3 = amd.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, b22, 0, false, false);
                                    final rz0 rz0Var = new rz0(context3, z6cVar3);
                                    final int i8 = i7;
                                    final cxc cxcVar4 = cxcVar3;
                                    ?? r6 = new zwc() {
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
                                            rz0Var.m(false);
                                            cxcVar4.a(Boolean.valueOf(booleanValue2));
                                            e T2 = LaunchActivity.T();
                                            if (booleanValue2 && T2 != null) {
                                                yw2.v(null, 2131754294, b61.b0(T2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    rz0Var.P0 = r6;
                                    jz0 jz0Var = rz0Var.H;
                                    if (jz0Var != 0) {
                                        jz0Var.setOnVerifiedAge(r6);
                                    }
                                    rz0Var.B(true);
                                    rz0Var.F0 = false;
                                    rz0Var.p0 = T.getParentActivity();
                                    rz0Var.x(T, b3);
                                    rz0Var.show();
                                    d81Var4.setLoading(false);
                                    h01VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            j.addView(d81Var, eff.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final h01[] h01VarArr = {h};
            h.E();
            return;
        }
        cxcVar.a(Boolean.TRUE);
    }

    public final void D0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131747892, "NewTheme");
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131751634, "CreateNewThemeAlert");
        alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
        alertDialog$Builder.j(uo6.M0(2131751626, "CreateTheme"), new m7c(this, (byte) 1));
        showDialog(efVar);
    }

    public final void E0() {
        boolean z;
        c7c B0 = d7c.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new y9c(B0, false, 1, z, z2));
    }

    public final void G0(epb epbVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new ut9(this, epbVar, (byte) 26), parentActivity);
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
            SharedPreferences g1 = cq7.g1();
            boolean z4 = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            xwa.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            ck8 ck8Var = new ck8();
            ck8Var.L = this;
            presentFragment(ck8Var);
        } else if (i == this.K) {
            SharedPreferences g12 = cq7.g1();
            boolean z6 = g12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = g12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(z7);
            }
        } else if (i == this.I) {
            xwa.m0 = !xwa.m0;
            SharedPreferences.Editor edit3 = cq7.g1().edit();
            edit3.putBoolean("raise_to_speak", xwa.m0);
            edit3.apply();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(xwa.m0);
            }
        } else if (i == this.J) {
            xwa.o0 = !xwa.o0;
            SharedPreferences.Editor edit4 = cq7.g1().edit();
            edit4.putBoolean("next_media_on_tap", xwa.o0);
            edit4.apply();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(xwa.o0);
            }
        } else if (i == this.raiseToListenRow) {
            xwa.n0 = !xwa.n0;
            SharedPreferences.Editor edit5 = cq7.g1().edit();
            edit5.putBoolean("raise_to_listen", xwa.n0);
            edit5.apply();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(xwa.n0);
            }
            if (!xwa.n0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof a4c) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((a4c) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
        } else if (i == this.pauseOnRecordRow) {
            xwa.z0 = !xwa.z0;
            SharedPreferences.Editor edit6 = cq7.g1().edit();
            edit6.putBoolean("pauseMusicOnRecord", xwa.z0);
            edit6.apply();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(xwa.z0);
            }
        } else if (i == this.pauseOnMediaRow) {
            xwa.A0 = !xwa.A0;
            SharedPreferences.Editor edit7 = cq7.g1().edit();
            edit7.putBoolean("pauseMusicOnMedia", xwa.A0);
            edit7.apply();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(xwa.A0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.O) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout j = hd9.j(context, 1);
                    CharSequence[] charSequenceArr = {uo6.M0(2131751289, "DistanceUnitsAutomatic"), uo6.M0(2131751288, "DistanceUnitsKilometers"), uo6.M0(2131751287, "DistanceUnitsMiles")};
                    final int i5 = 0;
                    while (i5 < 3) {
                        dj9 dj9Var = new dj9(getParentActivity(), null);
                        float f3 = f2;
                        dj9Var.setPadding(cn.M(f2), 0, cn.M(f3), 0);
                        dj9Var.a(d7c.v0(null, d7c.a7, false), d7c.v0(null, d7c.y5, false));
                        CharSequence charSequence = charSequenceArr[i5];
                        if (i5 == xwa.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        dj9Var.b(charSequence, z3);
                        int i6 = d7c.c6;
                        k3a d0 = d7c.d0(d7c.v0(null, i6, false), 2, -1);
                        b8c M = f8c.M(i6);
                        dj9Var.setBackground(d0);
                        f8c.j(dj9Var, d0, null, M, null);
                        j.addView(dj9Var);
                        dj9Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        xwa.o1 = i7;
                                        SharedPreferences.Editor edit8 = cq7.g1().edit();
                                        edit8.putInt("distanceSystemType", xwa.o1);
                                        edit8.apply();
                                        uo6.g0 = null;
                                        themeActivity.W0 = true;
                                        vo9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        xwa.k0 = i7;
                                        SharedPreferences.Editor edit9 = cq7.g1().edit();
                                        edit9.putInt("searchEngineType", xwa.k0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        vo9 N2 = themeActivity.b.N(themeActivity.P);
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
                    alertDialog$Builder.a.V = uo6.M0(2131751286, "DistanceUnitsTitle");
                    alertDialog$Builder.n(j);
                    alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                    ef efVar = alertDialog$Builder.a;
                    atomicReference.set(efVar);
                    showDialog(efVar);
                }
            } else if (i == this.P) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout j2 = hd9.j(context, 1);
                    ArrayList b = hda.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i7 = 0; i7 < size; i7++) {
                        charSequenceArr2[i7] = ((hda) b.get(i7)).a;
                        dj9 dj9Var2 = new dj9(getParentActivity(), null);
                        dj9Var2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        dj9Var2.a(d7c.v0(null, d7c.a7, false), d7c.v0(null, d7c.y5, false));
                        CharSequence charSequence2 = charSequenceArr2[i7];
                        if (i7 == xwa.k0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        dj9Var2.b(charSequence2, z2);
                        int i8 = d7c.c6;
                        k3a d02 = d7c.d0(d7c.v0(null, i8, false), 2, -1);
                        b8c M2 = f8c.M(i8);
                        dj9Var2.setBackground(d02);
                        f8c.j(dj9Var2, d02, null, M2, null);
                        j2.addView(dj9Var2);
                        dj9Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        xwa.o1 = i72;
                                        SharedPreferences.Editor edit8 = cq7.g1().edit();
                                        edit8.putInt("distanceSystemType", xwa.o1);
                                        edit8.apply();
                                        uo6.g0 = null;
                                        themeActivity.W0 = true;
                                        vo9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        xwa.k0 = i72;
                                        SharedPreferences.Editor edit9 = cq7.g1().edit();
                                        edit9.putInt("searchEngineType", xwa.k0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        vo9 N2 = themeActivity.b.N(themeActivity.P);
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
                    alertDialog$Builder2.a.V = uo6.M0(2131745361, null);
                    alertDialog$Builder2.n(j2);
                    alertDialog$Builder2.g(uo6.M0(2131752532, "Cancel"), null);
                    ef efVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(efVar2);
                    showDialog(efVar2);
                }
            } else if (i == this.Q) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout j3 = hd9.j(context, 1);
                    dj9 dj9Var3 = new dj9(getParentActivity(), null);
                    dj9Var3.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                    int i9 = d7c.a7;
                    int v0 = d7c.v0(null, i9, false);
                    int i10 = d7c.y5;
                    dj9Var3.a(v0, d7c.v0(null, i10, false));
                    dj9Var3.b(uo6.M0(2131748072, null), !xwa.p0);
                    int i11 = d7c.c6;
                    k3a d03 = d7c.d0(d7c.v0(null, i11, false), 2, -1);
                    b8c M3 = f8c.M(i11);
                    dj9Var3.setBackground(d03);
                    f8c.j(dj9Var3, d03, null, M3, null);
                    j3.addView(dj9Var3);
                    dj9Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    xwa.p0 = false;
                                    xwa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vo9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    zif.c(2131624141, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new ut9(themeActivity, atomicReference4, (byte) 25));
                                    xwa.p0 = true;
                                    xwa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vo9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    dj9 dj9Var4 = new dj9(getParentActivity(), null);
                    dj9Var4.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                    dj9Var4.a(d7c.v0(null, i9, false), d7c.v0(null, i10, false));
                    String M03 = uo6.M0(2131748069, null);
                    String M04 = uo6.M0(2131748070, null);
                    boolean z8 = xwa.p0;
                    dj9Var4.a.setText(M03);
                    TextView textView = dj9Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    dj9Var4.c.a(z8, false);
                    k3a d04 = d7c.d0(d7c.v0(null, i11, false), 2, -1);
                    b8c M4 = f8c.M(i11);
                    dj9Var4.setBackground(d04);
                    f8c.j(dj9Var4, d04, null, M4, null);
                    j3.addView(dj9Var4);
                    dj9Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    xwa.p0 = false;
                                    xwa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vo9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    zif.c(2131624141, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new ut9(themeActivity, atomicReference4, (byte) 25));
                                    xwa.p0 = true;
                                    xwa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vo9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.V = uo6.M0(2131748073, null);
                    alertDialog$Builder3.n(j3);
                    alertDialog$Builder3.g(uo6.M0(2131752532, "Cancel"), null);
                    ef efVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(efVar3);
                    showDialog(efVar3);
                }
            } else if (i == this.H) {
                xwa.s0 = !xwa.s0;
                SharedPreferences.Editor edit8 = cq7.g1().edit();
                edit8.putBoolean("direct_share", xwa.s0);
                edit8.apply();
                g2b.o(org.telegram.messenger.a.b);
                i57.e0(yuc.w0).p();
                if (view instanceof a4c) {
                    ((a4c) view).setChecked(xwa.s0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().m5()) {
                    epb epbVar = new epb(this, view, (byte) 25);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.V = uo6.M0(2131751736, null);
                    alertDialog$Builder4.a.X = uo6.M0(2131751737, null);
                    alertDialog$Builder4.j(uo6.M0(2131751740, null), new l8a(this, epbVar, (byte) 12));
                    alertDialog$Builder4.g(uo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().Y4(false);
                if (view instanceof a4c) {
                    ((a4c) view).setChecked(getMessagesController().m5());
                }
            } else if (i != this.T) {
                if (i == this.U) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.V = uo6.M0(2131744818, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{uo6.M0(2131751523, "Default"), uo6.M0(2131744814, "SortFirstName"), uo6.M0(2131744813, "SortLastName")}, new h14(this, i, (byte) 2));
                        alertDialog$Builder5.g(uo6.M0(2131752532, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.nightThemeRow) {
                    if ((uo6.a0 && f <= cn.M(76.0f)) || (!uo6.a0 && f >= view.getMeasuredWidth() - cn.M(76.0f))) {
                        g48 g48Var = (g48) view;
                        if (d7c.o == 0) {
                            d7c.o = 2;
                            g48Var.setChecked(true);
                        } else {
                            d7c.o = 0;
                            g48Var.setChecked(false);
                        }
                        d7c.v1();
                        d7c.B(true);
                        if (d7c.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = d7c.A0();
                        } else {
                            M0 = uo6.M0(2131753737, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i12 = d7c.o;
                            if (i12 == 1) {
                                M02 = uo6.M0(2131753741, "AutoNightScheduled");
                            } else if (i12 == 3) {
                                M02 = uo6.M0(2131753740, "AutoNightSystemDefault");
                            } else {
                                M02 = uo6.M0(2131753750, "AutoNightAdaptive");
                            }
                            M0 = jz6.n(M02, " ", M0);
                        }
                        g48Var.b(uo6.M0(2131753738, "AutoNightTheme"), M0, 2131231856, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((uo6.a0 && f <= cn.M(76.0f)) || (!uo6.a0 && f >= view.getMeasuredWidth() - cn.M(76.0f))) {
                        g48 g48Var2 = (g48) view;
                        cq7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.w5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.P5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        g48Var2.setChecked(getMessagesController().W2());
                        return;
                    }
                    presentFragment(new akd(null));
                } else if (i == this.V) {
                    if (d7c.o != 0) {
                        d7c.o = 0;
                        O0(true);
                        d7c.B(false);
                    }
                } else if (i == this.W) {
                    if (d7c.o != 1) {
                        d7c.o = 1;
                        if (d7c.p) {
                            P0(null, true);
                        }
                        O0(true);
                        d7c.B(false);
                    }
                } else if (i == this.X) {
                    if (d7c.o != 2) {
                        d7c.o = 2;
                        O0(true);
                        d7c.B(false);
                    }
                } else if (i == this.Y) {
                    if (d7c.o != 3) {
                        d7c.o = 3;
                        O0(true);
                        d7c.B(false);
                    }
                } else if (i == this.b0) {
                    boolean z9 = !d7c.p;
                    d7c.p = z9;
                    ((a4c) view).setChecked(z9);
                    O0(true);
                    if (d7c.p) {
                        P0(null, true);
                    }
                    d7c.B(false);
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
                        presentFragment(new h7b());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new ul6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.e0) {
                        i2 = d7c.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = d7c.s;
                        i3 = i2 / 60;
                    }
                    int i13 = i2 - (i3 * 60);
                    final u5c u5cVar = (u5c) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                            int i16 = (i14 * 60) + i15;
                            int i17 = ThemeActivity.this.e0;
                            int i18 = i;
                            u5c u5cVar2 = u5cVar;
                            if (i18 == i17) {
                                d7c.r = i16;
                                u5cVar2.c(uo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                                return;
                            }
                            d7c.s = i16;
                            u5cVar2.c(uo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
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
        un9 un9Var = this.b;
        if (un9Var != null && un9Var.K && (f0Var = this.a) != null) {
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
        if (i == xwa.U0) {
            return false;
        }
        xwa.U0 = i;
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putInt("bubbleRadius", xwa.U0);
        edit.commit();
        vo9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof y7c) {
                y7c y7cVar = (y7c) view;
                dg2[] cells = y7cVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                y7cVar.invalidate();
            }
        }
        vo9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof o7c) {
                o7c o7cVar = (o7c) view2;
                if (z) {
                    o7cVar.requestLayout();
                } else {
                    o7cVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != xwa.S0) {
            xwa.S0 = i;
            xwa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", xwa.S0);
                edit.commit();
                d7c.N();
                vo9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof y7c) {
                        dg2[] cells = ((y7c) view).a.getCells();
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
        y6c y6cVar;
        if (this.s == null) {
            return;
        }
        c7c B0 = d7c.B0();
        b7c i2 = B0.i(false);
        ArrayList arrayList = B0.f0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.S(2);
            this.s.S(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (cn.S1()) {
            i = 18;
        } else {
            i = 16;
        }
        c7c B02 = d7c.B0();
        if (xwa.S0 == i && xwa.U0 == 17 && B02.W && B02.c0 == d7c.n && (i2 == null || (y6cVar = i2.y) == null || "d".equals(y6cVar.c))) {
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
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.X5));
        hashSet.add(Integer.valueOf(d7c.dd));
        hashSet.add(Integer.valueOf(d7c.xb));
        hashSet.add(Integer.valueOf(d7c.wb));
        hashSet.add(Integer.valueOf(d7c.vb));
        hashSet.add(Integer.valueOf(d7c.ub));
        hashSet.add(Integer.valueOf(d7c.Qc));
        hashSet.add(Integer.valueOf(d7c.na));
        hashSet.add(Integer.valueOf(d7c.nb));
        hashSet.add(Integer.valueOf(d7c.mb));
        hashSet.add(Integer.valueOf(d7c.qb));
        hashSet.add(Integer.valueOf(d7c.pb));
        hashSet.add(Integer.valueOf(d7c.ob));
        hashSet.add(Integer.valueOf(d7c.lb));
        hashSet.add(Integer.valueOf(d7c.Oc));
        hashSet.add(Integer.valueOf(d7c.la));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.Cj));
        hashSet.add(Integer.valueOf(d7c.Ej));
        hashSet.add(Integer.valueOf(d7c.vi));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !d7c.j1();
        this.simpleActionBar.setBackButtonImage(2131231249);
        v3b v3bVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            v3bVar.setTitle(uo6.M0(2131752821, "BrowseThemes"));
            b4b F = this.simpleActionBar.F();
            vi9 vi9Var = new vi9(2131624251, cn.M(28.0f), cn.M(28.0f), true, null);
            this.a1 = vi9Var;
            if (this.c1) {
                vi9Var.I(vi9Var.e[0] - 1);
            } else {
                vi9Var.I(0);
            }
            vi9 vi9Var2 = this.a1;
            vi9Var2.h = true;
            F.getClass();
            this.s = F.b(5, 0, null, vi9Var2, cn.M(48.0f), null);
        } else if (b == 0) {
            v3bVar.setTitle(uo6.M0(2131752134, "ChatSettings"));
            c4b a = this.simpleActionBar.F().a(0, 2131231253);
            this.s = a;
            a.setContentDescription(uo6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232378, uo6.M0(2131744982, "ShareTheme"));
            this.s.e(3, 2131232131, uo6.M0(2131751142, "EditThemeColors"));
            this.s.e(1, 2131232285, uo6.M0(2131751632, "CreateNewThemeMenu"));
            this.s.e(4, 2131232356, uo6.M0(2131743597, "ThemeResetToDefaults"));
            if (getMessagesController().k5 == null) {
                getMessagesController().T0(new yw9(this, (byte) 24));
            }
        } else {
            v3bVar.setTitle(uo6.M0(2131753738, null));
        }
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new n7c(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new bi6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((rh3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        this.b.setOnItemClickListener(new l8a(this, context, (byte) 13));
        if (b == 0) {
            rh3 rh3Var = new rh3();
            rh3Var.n(350L);
            rh3Var.o(k93.h);
            rh3Var.C = false;
            rh3Var.m = false;
            this.b.setItemAnimator(rh3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            cn.h3(new l7c(this, (byte) 0), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        ef efVar;
        TLRPC.TL_theme tL_theme;
        int i5;
        int i6;
        if (i == v28.E4) {
            P0(null, true);
        } else if (i != v28.I4 && i != v28.r4) {
            if (i == v28.a6) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == v28.z4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.y0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == v28.x4) {
                O0(true);
            } else {
                if (i == v28.N2) {
                    c7c c7cVar = (c7c) objArr[0];
                    b7c b7cVar = (b7c) objArr[1];
                    if (c7cVar == this.h && b7cVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().S2);
                        sb.append("/addtheme/");
                        if (b7cVar != null) {
                            tL_theme = b7cVar.r;
                        } else {
                            tL_theme = c7cVar.J;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new jwa(getParentActivity(), null, sb2, false, sb2, false, null));
                        ef efVar2 = this.r;
                        if (efVar2 != null) {
                            efVar2.dismiss();
                        }
                    }
                } else if (i == v28.O2) {
                    c7c c7cVar2 = (c7c) objArr[0];
                    b7c b7cVar2 = (b7c) objArr[1];
                    if (c7cVar2 == this.h && b7cVar2 == this.n && (efVar = this.r) == null) {
                        efVar.dismiss();
                    }
                } else if (i == v28.B4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (c7c) objArr[0];
                        this.n = (b7c) objArr[1];
                        ef efVar3 = new ef(3, null, getParentActivity());
                        this.r = efVar3;
                        efVar3.m0 = true;
                        showDialog(efVar3, new fq8(this, (byte) 12));
                    }
                } else if (i == v28.C4) {
                    N0();
                    if (this.f == 3) {
                        boolean j1 = d7c.j1();
                        boolean z = !j1;
                        if (this.c1 != z) {
                            this.c1 = z;
                            vi9 vi9Var = this.a1;
                            if (!j1) {
                                i4 = vi9Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            vi9Var.L(i4);
                            this.s.getIconView().d();
                        }
                        if (this.x0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof wi3) {
                                    ((wi3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == v28.d5) {
                    int i8 = this.x0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == v28.Z3 || i == v28.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            un9 un9Var = this.b;
            if (un9Var != null) {
                un9Var.n1();
            }
            N0();
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 16, new Class[]{u5c.class, a4c.class, tr5.class, z11.class, kac.class, y7c.class, o7c.class, r7c.class, g48.class, org.telegram.ui.Cells.f.class, t7c.class, w3c.class, fj8.class, ozb.class, wi3.class, qt.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
        int i = d7c.k6;
        arrayList.add(new h8c(this.b, 0, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.b, 0, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.G6;
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        int i3 = d7c.H6;
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.b, 0, new Class[]{r7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.a7));
        arrayList.add(new h8c(this.b, 0, new Class[]{r7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b7));
        arrayList.add(new h8c(this.b, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.b, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Pc));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Fd));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Lb));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Hd));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Nb));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Jd));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ob));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ld));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Qb));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Yd));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.dc));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Zd));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Yb));
        int i4 = d7c.B6;
        arrayList.add(new h8c(this.b, 0, new Class[]{qt.class}, (Paint) null, (Drawable[]) null, (g8c) null, i4));
        int i5 = d7c.C6;
        arrayList.add(new h8c(this.b, 0, new Class[]{qt.class}, (Paint) null, (Drawable[]) null, (g8c) null, i5));
        arrayList.addAll(jmf.a(new m30(this, (byte) 21), i4, d7c.A6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        v28.e().b(this, v28.E4);
        v28.e().b(this, v28.I4);
        v28.e().b(this, v28.x4);
        v28.e().b(this, v28.z4);
        v28.e().b(this, v28.r4);
        v28.e().b(this, v28.B4);
        v28.e().b(this, v28.C4);
        v28.e().b(this, v28.d5);
        getNotificationCenter().b(this, v28.W3);
        getNotificationCenter().b(this, v28.Z3);
        getNotificationCenter().b(this, v28.N2);
        getNotificationCenter().b(this, v28.O2);
        getNotificationCenter().b(this, v28.a6);
        if (this.f == 0) {
            d7c.l1(this.currentAccount, true);
            d7c.C(true);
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
        v28.e().n(this, v28.E4);
        v28.e().n(this, v28.I4);
        v28.e().n(this, v28.x4);
        v28.e().n(this, v28.z4);
        v28.e().n(this, v28.r4);
        v28.e().n(this, v28.B4);
        v28.e().n(this, v28.C4);
        v28.e().n(this, v28.d5);
        getNotificationCenter().n(this, v28.W3);
        getNotificationCenter().n(this, v28.Z3);
        getNotificationCenter().n(this, v28.N2);
        getNotificationCenter().n(this, v28.O2);
        getNotificationCenter().n(this, v28.a6);
        d7c.v1();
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
            cn.Z2(getParentActivity(), this.classGuid);
            cn.k3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
