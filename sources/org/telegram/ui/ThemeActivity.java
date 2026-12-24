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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements f38 {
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
    public final qq6 Y0;
    public int Z;
    public final qq6 Z0;
    public f0 a;
    public int a0;
    public vj9 a1;
    private int appIconSelectorRow;
    public uo9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public a9c c;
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
    public k8c h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public j8c n;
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
    public c5b s;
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
        public k8c d;
        public j8c e;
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
            accessibilityNodeInfo.setText(xo6.M0(2131751938, "ColorPickerMainColor"));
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
        this.p0 = yxa.B0 ? 1 : 0;
        this.Y0 = new qq6(this, (byte) 2);
        this.Z0 = new qq6(this, (byte) 2);
        this.f = i;
        O0(true);
    }

    public static hx5 A0(ThemeActivity themeActivity) {
        return themeActivity.parentLayout;
    }

    public static hx5 B0(ThemeActivity themeActivity) {
        return themeActivity.parentLayout;
    }

    public static hx5 C0(ThemeActivity themeActivity) {
        return themeActivity.parentLayout;
    }

    public static String F0() {
        int i = l8c.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = l8c.t;
        int i4 = i3 / 60;
        return xo6.a0("AutoNightUpdateLocationInfo", null, 2131753734, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final h8c h8cVar, final kyc kycVar, final Context context) {
        final pq7 v1 = pq7.v1(i);
        final String str = v1.r4.e3.f;
        String str2 = v1.r4.f3.f;
        final int f = v1.r4.U0.f();
        if (!TextUtils.isEmpty(str) && v1.r4.l.f) {
            i01 h = dg9.h(1, h8cVar, context, false);
            LinearLayout j = dg9.j(context, 1);
            j.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
            j.setClipChildren(false);
            j.setClipToPadding(false);
            h.Q = j;
            FrameLayout frameLayout = new FrameLayout(context);
            int M = cn.M(80.0f);
            int i2 = l8c.xi;
            ShapeDrawable I = l8c.I(M, l8c.u0(i2, h8cVar));
            j9c M2 = n9c.M(i2);
            frameLayout.setBackground(I);
            n9c.j(frameLayout, I, M2, null, h8cVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231190);
            frameLayout.addView(imageView, mgf.e(50, 50, 17));
            j.addView(frameLayout, mgf.t(80, 80, 1, 0, 20, 0, 8));
            int i3 = l8c.d5;
            TextView b = lpf.b(context, 20.0f, i3, true, h8cVar);
            b.setText(xo6.M0(2131754292, null));
            b.setGravity(17);
            j.addView(b, mgf.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = lpf.b(context, 14.0f, i3, false, h8cVar);
            b2.setText(cn.W2(xo6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            j.addView(b2, mgf.t(-1, -2, 7, 24, 0, 24, 0));
            final f81 f81Var = new f81(h8cVar, context, true);
            f81Var.i(xo6.M0(2131754298, null), false, true);
            f81Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final f81 f81Var2 = f81.this;
                    if (f81Var2.U) {
                        return;
                    }
                    f81Var2.setLoading(true);
                    final pq7 pq7Var = v1;
                    final String str3 = str;
                    final int i4 = i;
                    final Context context2 = context;
                    final h8c h8cVar2 = h8cVar;
                    final int i5 = f;
                    final kyc kycVar2 = kycVar;
                    final i01[] i01VarArr = r9;
                    hkf.c(2131624137, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new kyc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final f81 f81Var3 = f81.this;
                            if (!booleanValue) {
                                f81Var3.setLoading(false);
                                return;
                            }
                            final pq7 pq7Var2 = pq7Var;
                            twc d2 = pq7Var2.d2();
                            final int i6 = i4;
                            final Context context3 = context2;
                            final h8c h8cVar3 = h8cVar2;
                            final int i7 = i5;
                            final kyc kycVar3 = kycVar2;
                            final i01[] i01VarArr2 = i01VarArr;
                            d2.a(str3, null, new kyc() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    f81 f81Var4 = f81.this;
                                    if (l == null) {
                                        f81Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User a2 = pq7Var2.a2(l);
                                    if (a2 == null) {
                                        f81Var4.setLoading(false);
                                        return;
                                    }
                                    e T = LaunchActivity.T();
                                    if (T == null) {
                                        f81Var4.setLoading(false);
                                        return;
                                    }
                                    ind b3 = ind.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, a2, 0, false, false);
                                    final sz0 sz0Var = new sz0(context3, h8cVar3);
                                    final int i8 = i7;
                                    final kyc kycVar4 = kycVar3;
                                    ?? r6 = new hyc() {
                                        @Override
                                        public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                            boolean booleanValue2;
                                            Boolean bool = (Boolean) obj3;
                                            Double d = (Double) obj4;
                                            String str4 = (String) obj5;
                                            Double d3 = (Double) obj6;
                                            if (d != null) {
                                                if (d.doubleValue() >= i8) {
                                                    booleanValue2 = true;
                                                } else {
                                                    booleanValue2 = false;
                                                }
                                            } else {
                                                booleanValue2 = bool.booleanValue();
                                            }
                                            sz0Var.m(false);
                                            kycVar4.a(Boolean.valueOf(booleanValue2));
                                            e T2 = LaunchActivity.T();
                                            if (booleanValue2 && T2 != null) {
                                                ax2.v(null, 2131754294, d61.b0(T2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    sz0Var.P0 = r6;
                                    kz0 kz0Var = sz0Var.H;
                                    if (kz0Var != 0) {
                                        kz0Var.setOnVerifiedAge(r6);
                                    }
                                    sz0Var.B(true);
                                    sz0Var.F0 = false;
                                    sz0Var.p0 = T.getParentActivity();
                                    sz0Var.x(T, b3);
                                    sz0Var.show();
                                    f81Var4.setLoading(false);
                                    i01VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            j.addView(f81Var, mgf.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final i01[] i01VarArr = {h};
            h.E();
            return;
        }
        kycVar.a(Boolean.TRUE);
    }

    public final void D0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xo6.M0(2131747889, "NewTheme");
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131751634, "CreateNewThemeAlert");
        alertDialog$Builder.g(xo6.M0(2131752532, "Cancel"), null);
        alertDialog$Builder.j(xo6.M0(2131751626, "CreateTheme"), new u8c(this, (byte) 1));
        showDialog(efVar);
    }

    public final void E0() {
        boolean z;
        k8c B0 = l8c.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new hbc(B0, false, 1, z, z2));
    }

    public final void G0(rpb rpbVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new vh9(this, rpbVar, (byte) 27), parentActivity);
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
            SharedPreferences f1 = pq7.f1();
            boolean z4 = f1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = f1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            yxa.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof g5c) {
                ((g5c) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            dl8 dl8Var = new dl8();
            dl8Var.L = this;
            presentFragment(dl8Var);
        } else if (i == this.K) {
            SharedPreferences f12 = pq7.f1();
            boolean z6 = f12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = f12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof g5c) {
                ((g5c) view).setChecked(z7);
            }
        } else if (i == this.I) {
            yxa.m0 = !yxa.m0;
            SharedPreferences.Editor edit3 = pq7.f1().edit();
            edit3.putBoolean("raise_to_speak", yxa.m0);
            edit3.apply();
            if (view instanceof g5c) {
                ((g5c) view).setChecked(yxa.m0);
            }
        } else if (i == this.J) {
            yxa.o0 = !yxa.o0;
            SharedPreferences.Editor edit4 = pq7.f1().edit();
            edit4.putBoolean("next_media_on_tap", yxa.o0);
            edit4.apply();
            if (view instanceof g5c) {
                ((g5c) view).setChecked(yxa.o0);
            }
        } else if (i == this.raiseToListenRow) {
            yxa.n0 = !yxa.n0;
            SharedPreferences.Editor edit5 = pq7.f1().edit();
            edit5.putBoolean("raise_to_listen", yxa.n0);
            edit5.apply();
            if (view instanceof g5c) {
                ((g5c) view).setChecked(yxa.n0);
            }
            if (!yxa.n0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof g5c) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((g5c) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
        } else if (i == this.pauseOnRecordRow) {
            yxa.z0 = !yxa.z0;
            SharedPreferences.Editor edit6 = pq7.f1().edit();
            edit6.putBoolean("pauseMusicOnRecord", yxa.z0);
            edit6.apply();
            if (view instanceof g5c) {
                ((g5c) view).setChecked(yxa.z0);
            }
        } else if (i == this.pauseOnMediaRow) {
            yxa.A0 = !yxa.A0;
            SharedPreferences.Editor edit7 = pq7.f1().edit();
            edit7.putBoolean("pauseMusicOnMedia", yxa.A0);
            edit7.apply();
            if (view instanceof g5c) {
                ((g5c) view).setChecked(yxa.A0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.O) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout j = dg9.j(context, 1);
                    CharSequence[] charSequenceArr = {xo6.M0(2131751289, "DistanceUnitsAutomatic"), xo6.M0(2131751288, "DistanceUnitsKilometers"), xo6.M0(2131751287, "DistanceUnitsMiles")};
                    final int i5 = 0;
                    while (i5 < 3) {
                        dk9 dk9Var = new dk9(getParentActivity(), null);
                        float f3 = f2;
                        dk9Var.setPadding(cn.M(f2), 0, cn.M(f3), 0);
                        dk9Var.a(l8c.v0(null, l8c.a7, false), l8c.v0(null, l8c.y5, false));
                        CharSequence charSequence = charSequenceArr[i5];
                        if (i5 == yxa.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        dk9Var.b(charSequence, z3);
                        int i6 = l8c.c6;
                        l4a d0 = l8c.d0(l8c.v0(null, i6, false), 2, -1);
                        j9c M = n9c.M(i6);
                        dk9Var.setBackground(d0);
                        n9c.j(dk9Var, d0, null, M, null);
                        j.addView(dk9Var);
                        dk9Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        yxa.o1 = i7;
                                        SharedPreferences.Editor edit8 = pq7.f1().edit();
                                        edit8.putInt("distanceSystemType", yxa.o1);
                                        edit8.apply();
                                        xo6.g0 = null;
                                        themeActivity.W0 = true;
                                        vp9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        yxa.k0 = i7;
                                        SharedPreferences.Editor edit9 = pq7.f1().edit();
                                        edit9.putInt("searchEngineType", yxa.k0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        vp9 N2 = themeActivity.b.N(themeActivity.P);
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
                    alertDialog$Builder.a.V = xo6.M0(2131751286, "DistanceUnitsTitle");
                    alertDialog$Builder.n(j);
                    alertDialog$Builder.g(xo6.M0(2131752532, "Cancel"), null);
                    ef efVar = alertDialog$Builder.a;
                    atomicReference.set(efVar);
                    showDialog(efVar);
                }
            } else if (i == this.P) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout j2 = dg9.j(context, 1);
                    ArrayList b = hea.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i7 = 0; i7 < size; i7++) {
                        charSequenceArr2[i7] = ((hea) b.get(i7)).a;
                        dk9 dk9Var2 = new dk9(getParentActivity(), null);
                        dk9Var2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        dk9Var2.a(l8c.v0(null, l8c.a7, false), l8c.v0(null, l8c.y5, false));
                        CharSequence charSequence2 = charSequenceArr2[i7];
                        if (i7 == yxa.k0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        dk9Var2.b(charSequence2, z2);
                        int i8 = l8c.c6;
                        l4a d02 = l8c.d0(l8c.v0(null, i8, false), 2, -1);
                        j9c M2 = n9c.M(i8);
                        dk9Var2.setBackground(d02);
                        n9c.j(dk9Var2, d02, null, M2, null);
                        j2.addView(dk9Var2);
                        dk9Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        yxa.o1 = i72;
                                        SharedPreferences.Editor edit8 = pq7.f1().edit();
                                        edit8.putInt("distanceSystemType", yxa.o1);
                                        edit8.apply();
                                        xo6.g0 = null;
                                        themeActivity.W0 = true;
                                        vp9 N = themeActivity.b.N(themeActivity.O);
                                        if (N != null) {
                                            themeActivity.a.t(N, themeActivity.O);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        yxa.k0 = i72;
                                        SharedPreferences.Editor edit9 = pq7.f1().edit();
                                        edit9.putInt("searchEngineType", yxa.k0);
                                        edit9.apply();
                                        themeActivity.X0 = true;
                                        vp9 N2 = themeActivity.b.N(themeActivity.P);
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
                    alertDialog$Builder2.a.V = xo6.M0(2131745358, null);
                    alertDialog$Builder2.n(j2);
                    alertDialog$Builder2.g(xo6.M0(2131752532, "Cancel"), null);
                    ef efVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(efVar2);
                    showDialog(efVar2);
                }
            } else if (i == this.Q) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout j3 = dg9.j(context, 1);
                    dk9 dk9Var3 = new dk9(getParentActivity(), null);
                    dk9Var3.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                    int i9 = l8c.a7;
                    int v0 = l8c.v0(null, i9, false);
                    int i10 = l8c.y5;
                    dk9Var3.a(v0, l8c.v0(null, i10, false));
                    dk9Var3.b(xo6.M0(2131748069, null), !yxa.p0);
                    int i11 = l8c.c6;
                    l4a d03 = l8c.d0(l8c.v0(null, i11, false), 2, -1);
                    j9c M3 = n9c.M(i11);
                    dk9Var3.setBackground(d03);
                    n9c.j(dk9Var3, d03, null, M3, null);
                    j3.addView(dk9Var3);
                    dk9Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    yxa.p0 = false;
                                    yxa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vp9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    hkf.c(2131624141, 2131746872, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new vh9(themeActivity, atomicReference4, (byte) 26));
                                    yxa.p0 = true;
                                    yxa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vp9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    dk9 dk9Var4 = new dk9(getParentActivity(), null);
                    dk9Var4.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                    dk9Var4.a(l8c.v0(null, i9, false), l8c.v0(null, i10, false));
                    String M03 = xo6.M0(2131748066, null);
                    String M04 = xo6.M0(2131748067, null);
                    boolean z8 = yxa.p0;
                    dk9Var4.a.setText(M03);
                    TextView textView = dk9Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    dk9Var4.c.a(z8, false);
                    l4a d04 = l8c.d0(l8c.v0(null, i11, false), 2, -1);
                    j9c M4 = n9c.M(i11);
                    dk9Var4.setBackground(d04);
                    n9c.j(dk9Var4, d04, null, M4, null);
                    j3.addView(dk9Var4);
                    dk9Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    yxa.p0 = false;
                                    yxa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vp9 N = themeActivity.b.N(themeActivity.Q);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.Q);
                                        return;
                                    }
                                    return;
                                default:
                                    hkf.c(2131624141, 2131746872, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new vh9(themeActivity, atomicReference4, (byte) 26));
                                    yxa.p0 = true;
                                    yxa.z();
                                    themeActivity.V0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    vp9 N2 = themeActivity.b.N(themeActivity.Q);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.Q);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.V = xo6.M0(2131748070, null);
                    alertDialog$Builder3.n(j3);
                    alertDialog$Builder3.g(xo6.M0(2131752532, "Cancel"), null);
                    ef efVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(efVar3);
                    showDialog(efVar3);
                }
            } else if (i == this.H) {
                yxa.s0 = !yxa.s0;
                SharedPreferences.Editor edit8 = pq7.f1().edit();
                edit8.putBoolean("direct_share", yxa.s0);
                edit8.apply();
                g3b.o(org.telegram.messenger.a.b);
                x57.e0(hwc.w0).p();
                if (view instanceof g5c) {
                    ((g5c) view).setChecked(yxa.s0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().l5()) {
                    rpb rpbVar = new rpb(this, view, (byte) 29);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.V = xo6.M0(2131751736, null);
                    alertDialog$Builder4.a.X = xo6.M0(2131751737, null);
                    alertDialog$Builder4.j(xo6.M0(2131751740, null), new l9a(this, rpbVar, (byte) 12));
                    alertDialog$Builder4.g(xo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().X4(false);
                if (view instanceof g5c) {
                    ((g5c) view).setChecked(getMessagesController().l5());
                }
            } else if (i != this.T) {
                if (i == this.U) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.V = xo6.M0(2131744815, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{xo6.M0(2131751523, "Default"), xo6.M0(2131744811, "SortFirstName"), xo6.M0(2131744810, "SortLastName")}, new j14(this, i, (byte) 2));
                        alertDialog$Builder5.g(xo6.M0(2131752532, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.nightThemeRow) {
                    if ((xo6.a0 && f <= cn.M(76.0f)) || (!xo6.a0 && f >= view.getMeasuredWidth() - cn.M(76.0f))) {
                        u48 u48Var = (u48) view;
                        if (l8c.o == 0) {
                            l8c.o = 2;
                            u48Var.setChecked(true);
                        } else {
                            l8c.o = 0;
                            u48Var.setChecked(false);
                        }
                        l8c.v1();
                        l8c.B(true);
                        if (l8c.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = l8c.A0();
                        } else {
                            M0 = xo6.M0(2131753737, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i12 = l8c.o;
                            if (i12 == 1) {
                                M02 = xo6.M0(2131753741, "AutoNightScheduled");
                            } else if (i12 == 3) {
                                M02 = xo6.M0(2131753740, "AutoNightSystemDefault");
                            } else {
                                M02 = xo6.M0(2131753750, "AutoNightAdaptive");
                            }
                            M0 = yz6.m(M02, " ", M0);
                        }
                        u48Var.b(xo6.M0(2131753738, "AutoNightTheme"), M0, 2131231856, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((xo6.a0 && f <= cn.M(76.0f)) || (!xo6.a0 && f >= view.getMeasuredWidth() - cn.M(76.0f))) {
                        u48 u48Var2 = (u48) view;
                        pq7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.w5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.O5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        u48Var2.setChecked(getMessagesController().V2());
                        return;
                    }
                    presentFragment(new jld(null));
                } else if (i == this.V) {
                    if (l8c.o != 0) {
                        l8c.o = 0;
                        O0(true);
                        l8c.B(false);
                    }
                } else if (i == this.W) {
                    if (l8c.o != 1) {
                        l8c.o = 1;
                        if (l8c.p) {
                            P0(null, true);
                        }
                        O0(true);
                        l8c.B(false);
                    }
                } else if (i == this.X) {
                    if (l8c.o != 2) {
                        l8c.o = 2;
                        O0(true);
                        l8c.B(false);
                    }
                } else if (i == this.Y) {
                    if (l8c.o != 3) {
                        l8c.o = 3;
                        O0(true);
                        l8c.B(false);
                    }
                } else if (i == this.b0) {
                    boolean z9 = !l8c.p;
                    l8c.p = z9;
                    ((g5c) view).setChecked(z9);
                    O0(true);
                    if (l8c.p) {
                        P0(null, true);
                    }
                    l8c.B(false);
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
                        presentFragment(new g8b());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new wl6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.e0) {
                        i2 = l8c.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = l8c.s;
                        i3 = i2 / 60;
                    }
                    int i13 = i2 - (i3 * 60);
                    final b7c b7cVar = (b7c) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                            int i16 = (i14 * 60) + i15;
                            int i17 = ThemeActivity.this.e0;
                            int i18 = i;
                            b7c b7cVar2 = b7cVar;
                            if (i18 == i17) {
                                l8c.r = i16;
                                b7cVar2.c(xo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                                return;
                            }
                            l8c.s = i16;
                            b7cVar2.c(xo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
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
        uo9 uo9Var = this.b;
        if (uo9Var != null && uo9Var.K && (f0Var = this.a) != null) {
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
        if (i == yxa.U0) {
            return false;
        }
        yxa.U0 = i;
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putInt("bubbleRadius", yxa.U0);
        edit.commit();
        vp9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof g9c) {
                g9c g9cVar = (g9c) view;
                eg2[] cells = g9cVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                g9cVar.invalidate();
            }
        }
        vp9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof w8c) {
                w8c w8cVar = (w8c) view2;
                if (z) {
                    w8cVar.requestLayout();
                } else {
                    w8cVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != yxa.S0) {
            yxa.S0 = i;
            yxa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", yxa.S0);
                edit.commit();
                l8c.N();
                vp9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof g9c) {
                        eg2[] cells = ((g9c) view).a.getCells();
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
        g8c g8cVar;
        if (this.s == null) {
            return;
        }
        k8c B0 = l8c.B0();
        j8c i2 = B0.i(false);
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
        k8c B02 = l8c.B0();
        if (yxa.S0 == i && yxa.U0 == 17 && B02.W && B02.c0 == l8c.n && (i2 == null || (g8cVar = i2.y) == null || "d".equals(g8cVar.c))) {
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
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.dd));
        hashSet.add(Integer.valueOf(l8c.xb));
        hashSet.add(Integer.valueOf(l8c.wb));
        hashSet.add(Integer.valueOf(l8c.vb));
        hashSet.add(Integer.valueOf(l8c.ub));
        hashSet.add(Integer.valueOf(l8c.Qc));
        hashSet.add(Integer.valueOf(l8c.na));
        hashSet.add(Integer.valueOf(l8c.nb));
        hashSet.add(Integer.valueOf(l8c.mb));
        hashSet.add(Integer.valueOf(l8c.qb));
        hashSet.add(Integer.valueOf(l8c.pb));
        hashSet.add(Integer.valueOf(l8c.ob));
        hashSet.add(Integer.valueOf(l8c.lb));
        hashSet.add(Integer.valueOf(l8c.Oc));
        hashSet.add(Integer.valueOf(l8c.la));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.Cj));
        hashSet.add(Integer.valueOf(l8c.Ej));
        hashSet.add(Integer.valueOf(l8c.vi));
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !l8c.j1();
        this.simpleActionBar.setBackButtonImage(2131231249);
        v4b v4bVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            v4bVar.setTitle(xo6.M0(2131752821, "BrowseThemes"));
            b5b E = this.simpleActionBar.E();
            vj9 vj9Var = new vj9(2131624251, cn.M(28.0f), cn.M(28.0f), true, null);
            this.a1 = vj9Var;
            if (this.c1) {
                vj9Var.I(vj9Var.e[0] - 1);
            } else {
                vj9Var.I(0);
            }
            vj9 vj9Var2 = this.a1;
            vj9Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, vj9Var2, cn.M(48.0f), null);
        } else if (b == 0) {
            v4bVar.setTitle(xo6.M0(2131752134, "ChatSettings"));
            c5b a = this.simpleActionBar.E().a(0, 2131231253);
            this.s = a;
            a.setContentDescription(xo6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232378, xo6.M0(2131744979, "ShareTheme"));
            this.s.e(3, 2131232131, xo6.M0(2131751142, "EditThemeColors"));
            this.s.e(1, 2131232285, xo6.M0(2131751632, "CreateNewThemeMenu"));
            this.s.e(4, 2131232356, xo6.M0(2131743594, "ThemeResetToDefaults"));
            if (getMessagesController().k5 == null) {
                getMessagesController().S0(new fz9(this, (byte) 24));
            }
        } else {
            v4bVar.setTitle(xo6.M0(2131753738, null));
        }
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v8c(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new di6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((th3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, mgf.c(-1.0f, -1));
        this.b.setOnItemClickListener(new l9a(this, context, (byte) 13));
        if (b == 0) {
            th3 th3Var = new th3();
            th3Var.n(350L);
            th3Var.o(m93.h);
            th3Var.C = false;
            th3Var.m = false;
            this.b.setItemAnimator(th3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            cn.h3(new t8c(this, (byte) 0), 200L);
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
        if (i == j38.E4) {
            P0(null, true);
        } else if (i != j38.I4 && i != j38.r4) {
            if (i == j38.a6) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == j38.z4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.y0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == j38.x4) {
                O0(true);
            } else {
                if (i == j38.N2) {
                    k8c k8cVar = (k8c) objArr[0];
                    j8c j8cVar = (j8c) objArr[1];
                    if (k8cVar == this.h && j8cVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().S2);
                        sb.append("/addtheme/");
                        if (j8cVar != null) {
                            tL_theme = j8cVar.r;
                        } else {
                            tL_theme = k8cVar.J;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new jxa(getParentActivity(), null, sb2, false, sb2, false, null));
                        ef efVar2 = this.r;
                        if (efVar2 != null) {
                            efVar2.dismiss();
                        }
                    }
                } else if (i == j38.O2) {
                    k8c k8cVar2 = (k8c) objArr[0];
                    j8c j8cVar2 = (j8c) objArr[1];
                    if (k8cVar2 == this.h && j8cVar2 == this.n && (efVar = this.r) == null) {
                        efVar.dismiss();
                    }
                } else if (i == j38.B4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (k8c) objArr[0];
                        this.n = (j8c) objArr[1];
                        ef efVar3 = new ef(3, null, getParentActivity());
                        this.r = efVar3;
                        efVar3.m0 = true;
                        showDialog(efVar3, new fr8(this, (byte) 12));
                    }
                } else if (i == j38.C4) {
                    N0();
                    if (this.f == 3) {
                        boolean j1 = l8c.j1();
                        boolean z = !j1;
                        if (this.c1 != z) {
                            this.c1 = z;
                            vj9 vj9Var = this.a1;
                            if (!j1) {
                                i4 = vj9Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            vj9Var.L(i4);
                            this.s.getIconView().d();
                        }
                        if (this.x0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof yi3) {
                                    ((yi3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == j38.d5) {
                    int i8 = this.x0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == j38.Z3 || i == j38.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            uo9 uo9Var = this.b;
            if (uo9Var != null) {
                uo9Var.n1();
            }
            N0();
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.b, 16, new Class[]{b7c.class, g5c.class, xr5.class, b21.class, tbc.class, g9c.class, w8c.class, z8c.class, u48.class, org.telegram.ui.Cells.f.class, b9c.class, c5c.class, hk8.class, v0c.class, yi3.class, qt.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.m8));
        int i = l8c.k6;
        arrayList.add(new p9c(this.b, 0, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.b, 0, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, i));
        int i2 = l8c.G6;
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        int i3 = l8c.H6;
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.b, 0, new Class[]{z8c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.a7));
        arrayList.add(new p9c(this.b, 0, new Class[]{z8c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b7));
        arrayList.add(new p9c(this.b, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.b, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Pc));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Fd));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Lb));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Hd));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Nb));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Jd));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ob));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ld));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Qb));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Yd));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.dc));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Zd));
        arrayList.add(new p9c(this.b, 0, new Class[]{g9c.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Yb));
        int i4 = l8c.B6;
        arrayList.add(new p9c(this.b, 0, new Class[]{qt.class}, (Paint) null, (Drawable[]) null, (o9c) null, i4));
        int i5 = l8c.C6;
        arrayList.add(new p9c(this.b, 0, new Class[]{qt.class}, (Paint) null, (Drawable[]) null, (o9c) null, i5));
        arrayList.addAll(qnf.a(new m30(this, (byte) 21), i4, l8c.A6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        j38.e().b(this, j38.E4);
        j38.e().b(this, j38.I4);
        j38.e().b(this, j38.x4);
        j38.e().b(this, j38.z4);
        j38.e().b(this, j38.r4);
        j38.e().b(this, j38.B4);
        j38.e().b(this, j38.C4);
        j38.e().b(this, j38.d5);
        getNotificationCenter().b(this, j38.W3);
        getNotificationCenter().b(this, j38.Z3);
        getNotificationCenter().b(this, j38.N2);
        getNotificationCenter().b(this, j38.O2);
        getNotificationCenter().b(this, j38.a6);
        if (this.f == 0) {
            l8c.l1(this.currentAccount, true);
            l8c.C(true);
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
        j38.e().n(this, j38.E4);
        j38.e().n(this, j38.I4);
        j38.e().n(this, j38.x4);
        j38.e().n(this, j38.z4);
        j38.e().n(this, j38.r4);
        j38.e().n(this, j38.B4);
        j38.e().n(this, j38.C4);
        j38.e().n(this, j38.d5);
        getNotificationCenter().n(this, j38.W3);
        getNotificationCenter().n(this, j38.Z3);
        getNotificationCenter().n(this, j38.N2);
        getNotificationCenter().n(this, j38.O2);
        getNotificationCenter().n(this, j38.a6);
        l8c.v1();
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
