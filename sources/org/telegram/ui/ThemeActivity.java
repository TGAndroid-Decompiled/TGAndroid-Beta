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
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements kp7 {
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
    public final ff6 S0;
    public int T;
    public final ff6 T0;
    public int U;
    public q49 U0;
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
    public u99 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public rrb c;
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
    public arb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public zqb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public ie r;
    public int r0;
    private int raiseToListenRow;
    public moa s;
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
        public arb d;
        public zqb e;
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
            float L = hm.L(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hm.L(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, L - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, L - (hm.L(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, hm.L(2.0f), paint);
                canvas.drawCircle(measuredWidth - (hm.L(7.0f) * this.c), measuredHeight, hm.L(2.0f), paint);
                canvas.drawCircle((hm.L(7.0f) * this.c) + measuredWidth, measuredHeight, hm.L(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 != 0 && this.c != 1.0f) {
                paint.setColor(i2);
                canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * hm.L(8.0f), paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(nd6.M0(2131751948, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(62.0f), 1073741824));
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
        this.S0 = new ff6(this, (byte) 2);
        this.T0 = new ff6(this, (byte) 2);
        this.f = i;
        F0(true);
    }

    public static void H0(final int i, final wqb wqbVar, final rfc rfcVar, final Context context) {
        final ye7 t1 = ye7.t1(i);
        final String str = t1.m4.X2.f;
        String str2 = t1.m4.Y2.f;
        final int f = t1.m4.N0.f();
        if (!TextUtils.isEmpty(str) && t1.m4.l.f) {
            my0 h = mk9.h(1, wqbVar, context, false);
            LinearLayout j = mk9.j(context, 1);
            j.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
            j.setClipChildren(false);
            j.setClipToPadding(false);
            h.O = j;
            FrameLayout frameLayout = new FrameLayout(context);
            int L = hm.L(80.0f);
            int i2 = brb.Fi;
            ShapeDrawable K = brb.K(L, brb.v0(i2, wqbVar));
            wrb M = asb.M(i2);
            frameLayout.setBackground(K);
            asb.j(frameLayout, K, M, null, wqbVar);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231186);
            frameLayout.addView(imageView, dve.e(50, 50, 17));
            j.addView(frameLayout, dve.t(80, 80, 1, 0, 20, 0, 8));
            int i3 = brb.j5;
            TextView b = k3f.b(context, 20.0f, i3, true, wqbVar);
            b.setText(nd6.M0(2131754300, null));
            b.setGravity(17);
            j.addView(b, dve.t(-1, -2, 7, 24, 8, 24, 8));
            TextView b2 = k3f.b(context, 14.0f, i3, false, wqbVar);
            b2.setText(hm.S2(nd6.N0("AgeVerificationText" + str2)));
            b2.setGravity(17);
            j.addView(b2, dve.t(-1, -2, 7, 24, 0, 24, 0));
            final c61 c61Var = new c61(wqbVar, context, true);
            c61Var.i(nd6.M0(2131754306, null), false, true);
            c61Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    final c61 c61Var2 = c61.this;
                    if (c61Var2.R) {
                        return;
                    }
                    c61Var2.setLoading(true);
                    final ye7 ye7Var = t1;
                    final String str3 = str;
                    final int i4 = i;
                    final Context context2 = context;
                    final wqb wqbVar2 = wqbVar;
                    final int i5 = f;
                    final rfc rfcVar2 = rfcVar;
                    final my0[] my0VarArr = r9;
                    wye.c(2131624117, 2131754303, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new rfc() {
                        @Override
                        public final void a(Object obj) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            final c61 c61Var3 = c61.this;
                            if (!booleanValue) {
                                c61Var3.setLoading(false);
                                return;
                            }
                            final ye7 ye7Var2 = ye7Var;
                            mec b22 = ye7Var2.b2();
                            final int i6 = i4;
                            final Context context3 = context2;
                            final wqb wqbVar3 = wqbVar2;
                            final int i7 = i5;
                            final rfc rfcVar3 = rfcVar2;
                            final my0[] my0VarArr2 = my0VarArr;
                            b22.a(str3, null, new rfc() {
                                @Override
                                public final void a(Object obj2) {
                                    Long l = (Long) obj2;
                                    c61 c61Var4 = c61.this;
                                    if (l == null) {
                                        c61Var4.setLoading(false);
                                        return;
                                    }
                                    TLRPC.User Y1 = ye7Var2.Y1(l);
                                    if (Y1 == null) {
                                        c61Var4.setLoading(false);
                                        return;
                                    }
                                    e S = LaunchActivity.S();
                                    if (S == null) {
                                        c61Var4.setLoading(false);
                                        return;
                                    }
                                    n2d b3 = n2d.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, Y1, 0, false, false);
                                    final wx0 wx0Var = new wx0(context3, wqbVar3);
                                    final int i8 = i7;
                                    final rfc rfcVar4 = rfcVar3;
                                    ?? r6 = new ofc() {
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
                                            wx0Var.m(false);
                                            rfcVar4.a(Boolean.valueOf(booleanValue2));
                                            e S2 = LaunchActivity.S();
                                            if (booleanValue2 && S2 != null) {
                                                ht2.v(null, 2131754302, d41.b0(S2), 2131623990, 36);
                                            }
                                        }
                                    };
                                    wx0Var.M0 = r6;
                                    ox0 ox0Var = wx0Var.E;
                                    if (ox0Var != 0) {
                                        ox0Var.setOnVerifiedAge(r6);
                                    }
                                    wx0Var.B(true);
                                    wx0Var.C0 = false;
                                    wx0Var.m0 = S.getParentActivity();
                                    wx0Var.x(S, b3);
                                    wx0Var.show();
                                    c61Var4.setLoading(false);
                                    my0VarArr2[0].dismiss();
                                }
                            });
                        }
                    });
                }
            });
            j.addView(c61Var, dve.t(-1, 48, 7, 2, 29, 2, 14));
            h.show();
            final my0[] my0VarArr = {h};
            h.J();
            return;
        }
        rfcVar.a(Boolean.TRUE);
    }

    public static String x0() {
        int i = brb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = brb.t;
        int i4 = i3 / 60;
        return nd6.a0("AutoNightUpdateLocationInfo", null, 2131753741, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final int A0() {
        return this.sensitiveContentRow;
    }

    public final void B0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        boolean z;
        u99 u99Var = this.b;
        if (u99Var != null && u99Var.H && (f0Var = this.a) != null) {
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
                F0(true);
            }
        }
    }

    public final boolean C0(int i, boolean z) {
        if (i == rha.U0) {
            return false;
        }
        rha.U0 = i;
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putInt("bubbleRadius", rha.U0);
        edit.commit();
        xa9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof trb) {
                trb trbVar = (trb) view;
                bd2[] cells = trbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                trbVar.invalidate();
            }
        }
        xa9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof nrb) {
                nrb nrbVar = (nrb) view2;
                if (z) {
                    nrbVar.requestLayout();
                } else {
                    nrbVar.invalidate();
                }
            }
        }
        E0();
        return true;
    }

    public final boolean D0(int i) {
        if (i != rha.S0) {
            rha.S0 = i;
            rha.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", rha.S0);
                edit.commit();
                brb.P();
                xa9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof trb) {
                        bd2[] cells = ((trb) view).a.getCells();
                        for (int i2 = 0; i2 < cells.length; i2++) {
                            cells[i2].getMessageObject().S1 = false;
                            cells[i2].requestLayout();
                        }
                    }
                }
                E0();
                return true;
            }
        }
        return false;
    }

    public final void E0() {
        int i;
        vqb vqbVar;
        if (this.s == null) {
            return;
        }
        arb B0 = brb.B0();
        zqb i2 = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList != null && !arrayList.isEmpty() && i2 != null && i2.a >= 100) {
            this.s.S(2);
            this.s.S(3);
        } else {
            this.s.u(2);
            this.s.u(3);
        }
        if (hm.O1()) {
            i = 18;
        } else {
            i = 16;
        }
        arb B02 = brb.B0();
        if (rha.S0 == i && rha.U0 == 17 && B02.T && B02.Z == brb.n && (i2 == null || (vqbVar = i2.y) == null || "d".equals(vqbVar.c))) {
            this.s.u(4);
        } else {
            this.s.S(4);
        }
    }

    public final void F0(boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.F0(boolean):void");
    }

    public final void G0(android.location.Location r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ThemeActivity.G0(android.location.Location, boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.d6));
        hashSet.add(Integer.valueOf(brb.jd));
        hashSet.add(Integer.valueOf(brb.Db));
        hashSet.add(Integer.valueOf(brb.Cb));
        hashSet.add(Integer.valueOf(brb.Bb));
        hashSet.add(Integer.valueOf(brb.Ab));
        hashSet.add(Integer.valueOf(brb.Wc));
        hashSet.add(Integer.valueOf(brb.ta));
        hashSet.add(Integer.valueOf(brb.tb));
        hashSet.add(Integer.valueOf(brb.sb));
        hashSet.add(Integer.valueOf(brb.wb));
        hashSet.add(Integer.valueOf(brb.vb));
        hashSet.add(Integer.valueOf(brb.ub));
        hashSet.add(Integer.valueOf(brb.rb));
        hashSet.add(Integer.valueOf(brb.Uc));
        hashSet.add(Integer.valueOf(brb.ra));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.Kj));
        hashSet.add(Integer.valueOf(brb.Mj));
        hashSet.add(Integer.valueOf(brb.Di));
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !brb.i1();
        this.simpleActionBar.setBackButtonImage(2131231244);
        eoa eoaVar = this.simpleActionBar;
        byte b = this.f;
        if (b == 3) {
            eoaVar.setTitle(nd6.M0(2131752827, "BrowseThemes"));
            loa v = this.simpleActionBar.v();
            q49 q49Var = new q49(2131624234, hm.L(28.0f), hm.L(28.0f), true, null);
            this.U0 = q49Var;
            if (this.W0) {
                q49Var.H(q49Var.e[0] - 1);
            } else {
                q49Var.H(0);
            }
            q49 q49Var2 = this.U0;
            q49Var2.h = true;
            v.getClass();
            this.s = v.b(5, 0, null, q49Var2, hm.L(48.0f), null);
        } else if (b == 0) {
            eoaVar.setTitle(nd6.M0(2131752143, "ChatSettings"));
            moa a = this.simpleActionBar.v().a(0, 2131231248);
            this.s = a;
            a.setContentDescription(nd6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, 2131232369, nd6.M0(2131745122, "ShareTheme"));
            this.s.e(3, 2131232122, nd6.M0(2131751152, "EditThemeColors"));
            this.s.e(1, 2131232276, nd6.M0(2131751642, "CreateNewThemeMenu"));
            this.s.e(4, 2131232347, nd6.M0(2131743769, "ThemeResetToDefaults"));
            if (getMessagesController().d5 == null) {
                getMessagesController().S0(new kk9(this, (byte) 20));
            }
        } else {
            eoaVar.setTitle(nd6.M0(2131753745, null));
        }
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231245);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mrb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new v66(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((hd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        this.b.setOnItemClickListener(new sz9(this, context, (byte) 10));
        if (b == 0) {
            hd3 hd3Var = new hd3();
            hd3Var.n(350L);
            hd3Var.o(r53.h);
            hd3Var.C = false;
            hd3Var.m = false;
            this.b.setItemAnimator(hd3Var);
        }
        if (this.V0) {
            F0(false);
            this.V0 = false;
            this.b.x0(this.a.e.L0 - 1);
            hm.d3(new jrb(this, (byte) 0), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        ie ieVar;
        TLRPC.TL_theme tL_theme;
        int i5;
        int i6;
        if (i == op7.y4) {
            G0(null, true);
        } else if (i != op7.C4 && i != op7.l4) {
            if (i == op7.U5) {
                f0 f0Var = this.a;
                if (f0Var != null && (i6 = this.browserRow) != -1) {
                    f0Var.g(i6);
                }
            } else if (i == op7.t4) {
                f0 f0Var2 = this.a;
                if (f0Var2 != null && (i5 = this.r0) != -1) {
                    f0Var2.h(i5, new Object());
                }
            } else if (i == op7.r4) {
                F0(true);
            } else {
                if (i == op7.L2) {
                    arb arbVar = (arb) objArr[0];
                    zqb zqbVar = (zqb) objArr[1];
                    if (arbVar == this.h && zqbVar == this.n) {
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(getMessagesController().N2);
                        sb.append("/addtheme/");
                        if (zqbVar != null) {
                            tL_theme = zqbVar.r;
                        } else {
                            tL_theme = arbVar.G;
                        }
                        sb.append(tL_theme.slug);
                        String sb2 = sb.toString();
                        showDialog(new dha(getParentActivity(), null, sb2, false, sb2, false, null));
                        ie ieVar2 = this.r;
                        if (ieVar2 != null) {
                            ieVar2.dismiss();
                        }
                    }
                } else if (i == op7.M2) {
                    arb arbVar2 = (arb) objArr[0];
                    zqb zqbVar2 = (zqb) objArr[1];
                    if (arbVar2 == this.h && zqbVar2 == this.n && (ieVar = this.r) == null) {
                        ieVar.dismiss();
                    }
                } else if (i == op7.v4) {
                    if (getParentActivity() != null && !this.isPaused) {
                        this.h = (arb) objArr[0];
                        this.n = (zqb) objArr[1];
                        ie ieVar3 = new ie(3, null, getParentActivity());
                        this.r = ieVar3;
                        ieVar3.j0 = true;
                        showDialog(ieVar3, new pn8(this, (byte) 11));
                    }
                } else if (i == op7.w4) {
                    E0();
                    if (this.f == 3) {
                        boolean i1 = brb.i1();
                        boolean z = !i1;
                        if (this.W0 != z) {
                            this.W0 = z;
                            q49 q49Var = this.U0;
                            if (!i1) {
                                i4 = q49Var.e[0] - 1;
                            } else {
                                i4 = 0;
                            }
                            q49Var.K(i4);
                            this.s.getIconView().d();
                        }
                        if (this.q0 >= 0) {
                            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                                if (this.b.getChildAt(i7) instanceof ie3) {
                                    ((ie3) this.b.getChildAt(i7)).a();
                                }
                            }
                        }
                    }
                } else if (i == op7.X4) {
                    int i8 = this.q0;
                    if (i8 >= 0) {
                        this.a.g(i8);
                    }
                } else if ((i == op7.U3 || i == op7.R3) && (i3 = this.sensitiveContentRow) >= 0) {
                    this.a.g(i3);
                }
            }
        } else {
            u99 u99Var = this.b;
            if (u99Var != null) {
                u99Var.j1();
            }
            E0();
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 16, new Class[]{rpb.class, xnb.class, fh5.class, c01.class, dub.class, trb.class, nrb.class, qrb.class, zq7.class, org.telegram.ui.Cells.f.class, srb.class, tnb.class, s58.class, ljb.class, ie3.class, os.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s8));
        int i = brb.q6;
        arrayList.add(new csb(this.b, 0, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.b, 0, new Class[]{tnb.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, i));
        int i2 = brb.M6;
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        int i3 = brb.N6;
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(this.b, 0, new Class[]{qrb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.g7));
        arrayList.add(new csb(this.b, 0, new Class[]{qrb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.h7));
        arrayList.add(new csb(this.b, 0, new Class[]{zq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.b, 0, new Class[]{zq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Vc));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ld));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Rb));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nd));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Tb));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Pd));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ub));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Rd));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Wb));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.ee));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.jc));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.fe));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.ec));
        int i4 = brb.H6;
        arrayList.add(new csb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (bsb) null, i4));
        int i5 = brb.I6;
        arrayList.add(new csb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (bsb) null, i5));
        arrayList.addAll(j2f.a(new t10(this, (byte) 21), i4, brb.G6, i5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        op7.e().b(this, op7.y4);
        op7.e().b(this, op7.C4);
        op7.e().b(this, op7.r4);
        op7.e().b(this, op7.t4);
        op7.e().b(this, op7.l4);
        op7.e().b(this, op7.v4);
        op7.e().b(this, op7.w4);
        op7.e().b(this, op7.X4);
        getNotificationCenter().b(this, op7.R3);
        getNotificationCenter().b(this, op7.U3);
        getNotificationCenter().b(this, op7.L2);
        getNotificationCenter().b(this, op7.M2);
        getNotificationCenter().b(this, op7.U5);
        if (this.f == 0) {
            brb.k1(this.currentAccount, true);
            brb.F(true);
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
        op7.e().n(this, op7.y4);
        op7.e().n(this, op7.C4);
        op7.e().n(this, op7.r4);
        op7.e().n(this, op7.t4);
        op7.e().n(this, op7.l4);
        op7.e().n(this, op7.v4);
        op7.e().n(this, op7.w4);
        op7.e().n(this, op7.X4);
        getNotificationCenter().n(this, op7.R3);
        getNotificationCenter().n(this, op7.U3);
        getNotificationCenter().n(this, op7.L2);
        getNotificationCenter().n(this, op7.M2);
        getNotificationCenter().n(this, op7.U5);
        brb.u1();
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.a != null) {
            F0(true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            hm.V2(getParentActivity(), this.classGuid);
            hm.g3(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = nd6.M0(2131747980, "NewTheme");
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131751644, "CreateNewThemeAlert");
        alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
        alertDialog$Builder.j(nd6.M0(2131751636, "CreateTheme"), new krb(this, (byte) 1));
        showDialog(ieVar);
    }

    public final void w0() {
        boolean z;
        arb B0 = brb.B0();
        boolean z2 = true;
        if (B0.i(false).a >= 100) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != 1) {
            z2 = false;
        }
        presentFragment(new stb(B0, false, 1, z, z2));
    }

    public final void y0(wbb wbbVar) {
        Activity parentActivity = getParentActivity();
        H0(this.currentAccount, getResourceProvider(), new xt9(this, wbbVar, (byte) 18), parentActivity);
    }

    public final void z0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        boolean z;
        String M0;
        String M02;
        int d;
        boolean z2;
        boolean z3;
        if (i == this.O) {
            SharedPreferences f1 = ye7.f1();
            boolean z4 = f1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = f1.edit();
            boolean z5 = !z4;
            edit.putBoolean("view_animations", z5);
            rha.y1 = Boolean.valueOf(z5);
            edit.commit();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(z5);
            }
        } else if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
        } else if (i == this.changeUserColor) {
            p68 p68Var = new p68();
            p68Var.I = this;
            presentFragment(p68Var);
        } else if (i == this.H) {
            SharedPreferences f12 = ye7.f1();
            boolean z6 = f12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = f12.edit();
            boolean z7 = !z6;
            edit2.putBoolean("send_by_enter", z7);
            edit2.commit();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(z7);
            }
        } else if (i == this.F) {
            rha.o0 = !rha.o0;
            SharedPreferences.Editor edit3 = ye7.f1().edit();
            edit3.putBoolean("raise_to_speak", rha.o0);
            edit3.apply();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(rha.o0);
            }
        } else if (i == this.G) {
            rha.q0 = !rha.q0;
            SharedPreferences.Editor edit4 = ye7.f1().edit();
            edit4.putBoolean("next_media_on_tap", rha.q0);
            edit4.apply();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(rha.q0);
            }
        } else if (i == this.raiseToListenRow) {
            rha.p0 = !rha.p0;
            SharedPreferences.Editor edit5 = ye7.f1().edit();
            edit5.putBoolean("raise_to_listen", rha.p0);
            edit5.apply();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(rha.p0);
            }
            if (!rha.p0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof xnb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((xnb) childAt).setChecked(false);
                        }
                    }
                }
            }
            F0(false);
        } else if (i == this.pauseOnRecordRow) {
            rha.B0 = !rha.B0;
            SharedPreferences.Editor edit6 = ye7.f1().edit();
            edit6.putBoolean("pauseMusicOnRecord", rha.B0);
            edit6.apply();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(rha.B0);
            }
        } else if (i == this.pauseOnMediaRow) {
            rha.C0 = !rha.C0;
            SharedPreferences.Editor edit7 = ye7.f1().edit();
            edit7.putBoolean("pauseMusicOnMedia", rha.C0);
            edit7.apply();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(rha.C0);
            }
        } else {
            float f2 = 4.0f;
            if (i == this.L) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference = new AtomicReference();
                    LinearLayout j = mk9.j(context, 1);
                    CharSequence[] charSequenceArr = {nd6.M0(2131751299, "DistanceUnitsAutomatic"), nd6.M0(2131751298, "DistanceUnitsKilometers"), nd6.M0(2131751297, "DistanceUnitsMiles")};
                    final int i5 = 0;
                    while (i5 < 3) {
                        y49 y49Var = new y49(getParentActivity(), null);
                        float f3 = f2;
                        y49Var.setPadding(hm.L(f2), 0, hm.L(f3), 0);
                        y49Var.a(brb.w0(null, brb.g7, false), brb.w0(null, brb.E5, false));
                        CharSequence charSequence = charSequenceArr[i5];
                        if (i5 == rha.o1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        y49Var.b(charSequence, z3);
                        int i6 = brb.i6;
                        hg0 f0 = brb.f0(brb.w0(null, i6, false), 2, -1);
                        wrb M = asb.M(i6);
                        y49Var.setBackground(f0);
                        asb.j(y49Var, f0, null, M, null);
                        j.addView(y49Var);
                        y49Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        rha.o1 = i7;
                                        SharedPreferences.Editor edit8 = ye7.f1().edit();
                                        edit8.putInt("distanceSystemType", rha.o1);
                                        edit8.apply();
                                        nd6.g0 = null;
                                        themeActivity.Q0 = true;
                                        xa9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference2.get()).dismiss();
                                        return;
                                    default:
                                        rha.m0 = i7;
                                        SharedPreferences.Editor edit9 = ye7.f1().edit();
                                        edit9.putInt("searchEngineType", rha.m0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        xa9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder.a.S = nd6.M0(2131751296, "DistanceUnitsTitle");
                    alertDialog$Builder.n(j);
                    alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
                    ie ieVar = alertDialog$Builder.a;
                    atomicReference.set(ieVar);
                    showDialog(ieVar);
                }
            } else if (i == this.M) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference2 = new AtomicReference();
                    LinearLayout j2 = mk9.j(context, 1);
                    ArrayList b = ty9.b();
                    int size = b.size();
                    CharSequence[] charSequenceArr2 = new CharSequence[size];
                    for (final int i7 = 0; i7 < size; i7++) {
                        charSequenceArr2[i7] = ((ty9) b.get(i7)).a;
                        y49 y49Var2 = new y49(getParentActivity(), null);
                        y49Var2.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                        y49Var2.a(brb.w0(null, brb.g7, false), brb.w0(null, brb.E5, false));
                        CharSequence charSequence2 = charSequenceArr2[i7];
                        if (i7 == rha.m0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        y49Var2.b(charSequence2, z2);
                        int i8 = brb.i6;
                        hg0 f02 = brb.f0(brb.w0(null, i8, false), 2, -1);
                        wrb M2 = asb.M(i8);
                        y49Var2.setBackground(f02);
                        asb.j(y49Var2, f02, null, M2, null);
                        j2.addView(y49Var2);
                        y49Var2.setOnClickListener(new View.OnClickListener(this) {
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
                                        rha.o1 = i72;
                                        SharedPreferences.Editor edit8 = ye7.f1().edit();
                                        edit8.putInt("distanceSystemType", rha.o1);
                                        edit8.apply();
                                        nd6.g0 = null;
                                        themeActivity.Q0 = true;
                                        xa9 L = themeActivity.b.L(themeActivity.L);
                                        if (L != null) {
                                            themeActivity.a.t(L, themeActivity.L);
                                        }
                                        ((Dialog) atomicReference22.get()).dismiss();
                                        return;
                                    default:
                                        rha.m0 = i72;
                                        SharedPreferences.Editor edit9 = ye7.f1().edit();
                                        edit9.putInt("searchEngineType", rha.m0);
                                        edit9.apply();
                                        themeActivity.R0 = true;
                                        xa9 L2 = themeActivity.b.L(themeActivity.M);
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
                    alertDialog$Builder2.a.S = nd6.M0(2131745495, null);
                    alertDialog$Builder2.n(j2);
                    alertDialog$Builder2.g(nd6.M0(2131752538, "Cancel"), null);
                    ie ieVar2 = alertDialog$Builder2.a;
                    atomicReference2.set(ieVar2);
                    showDialog(ieVar2);
                }
            } else if (i == this.N) {
                if (getParentActivity() != null) {
                    final AtomicReference atomicReference3 = new AtomicReference();
                    LinearLayout j3 = mk9.j(context, 1);
                    y49 y49Var3 = new y49(getParentActivity(), null);
                    y49Var3.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                    int i9 = brb.g7;
                    int w0 = brb.w0(null, i9, false);
                    int i10 = brb.E5;
                    y49Var3.a(w0, brb.w0(null, i10, false));
                    y49Var3.b(nd6.M0(2131748160, null), !rha.r0);
                    int i11 = brb.i6;
                    hg0 f03 = brb.f0(brb.w0(null, i11, false), 2, -1);
                    wrb M3 = asb.M(i11);
                    y49Var3.setBackground(f03);
                    asb.j(y49Var3, f03, null, M3, null);
                    j3.addView(y49Var3);
                    y49Var3.setOnClickListener(new View.OnClickListener(this) {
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
                                    rha.r0 = false;
                                    rha.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    xa9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    wye.c(2131624121, 2131747005, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new xt9(themeActivity, atomicReference4, (byte) 17));
                                    rha.r0 = true;
                                    rha.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    xa9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    y49 y49Var4 = new y49(getParentActivity(), null);
                    y49Var4.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                    y49Var4.a(brb.w0(null, i9, false), brb.w0(null, i10, false));
                    String M03 = nd6.M0(2131748157, null);
                    String M04 = nd6.M0(2131748158, null);
                    boolean z8 = rha.r0;
                    y49Var4.a.setText(M03);
                    TextView textView = y49Var4.b;
                    textView.setVisibility(0);
                    textView.setText(M04);
                    y49Var4.c.a(z8, false);
                    hg0 f04 = brb.f0(brb.w0(null, i11, false), 2, -1);
                    wrb M4 = asb.M(i11);
                    y49Var4.setBackground(f04);
                    asb.j(y49Var4, f04, null, M4, null);
                    j3.addView(y49Var4);
                    y49Var4.setOnClickListener(new View.OnClickListener(this) {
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
                                    rha.r0 = false;
                                    rha.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    xa9 L = themeActivity.b.L(themeActivity.N);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.N);
                                        return;
                                    }
                                    return;
                                default:
                                    wye.c(2131624121, 2131747005, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new xt9(themeActivity, atomicReference4, (byte) 17));
                                    rha.r0 = true;
                                    rha.x();
                                    themeActivity.P0 = true;
                                    ((Dialog) atomicReference4.get()).dismiss();
                                    xa9 L2 = themeActivity.b.L(themeActivity.N);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.N);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder3.a.S = nd6.M0(2131748161, null);
                    alertDialog$Builder3.n(j3);
                    alertDialog$Builder3.g(nd6.M0(2131752538, "Cancel"), null);
                    ie ieVar3 = alertDialog$Builder3.a;
                    atomicReference3.set(ieVar3);
                    showDialog(ieVar3);
                }
            } else if (i == this.E) {
                rha.u0 = !rha.u0;
                SharedPreferences.Editor edit8 = ye7.f1().edit();
                edit8.putBoolean("direct_share", rha.u0);
                edit8.apply();
                hna.n(org.telegram.messenger.a.b);
                iu6.d0(aec.t0).o();
                if (view instanceof xnb) {
                    ((xnb) view).setChecked(rha.u0);
                }
            } else if (i == this.sensitiveContentRow) {
                if (!getMessagesController().h5()) {
                    wbb wbbVar = new wbb(this, view, (byte) 8);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
                    alertDialog$Builder4.a.S = nd6.M0(2131751746, null);
                    alertDialog$Builder4.a.U = nd6.M0(2131751747, null);
                    alertDialog$Builder4.j(nd6.M0(2131751750, null), new sz9(this, wbbVar, (byte) 9));
                    alertDialog$Builder4.g(nd6.M0(2131752538, null), null);
                    showDialog(alertDialog$Builder4.a);
                    return;
                }
                getMessagesController().T4(false);
                if (view instanceof xnb) {
                    ((xnb) view).setChecked(getMessagesController().h5());
                }
            } else if (i != this.Q) {
                if (i == this.R) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder5.a.S = nd6.M0(2131744987, "SortBy");
                        alertDialog$Builder5.e(new CharSequence[]{nd6.M0(2131751533, "Default"), nd6.M0(2131744983, "SortFirstName"), nd6.M0(2131744982, "SortLastName")}, new tv3(this, i, (byte) 2));
                        alertDialog$Builder5.g(nd6.M0(2131752538, "Cancel"), null);
                        showDialog(alertDialog$Builder5.a);
                    }
                } else if (i == this.t0) {
                    boolean z9 = rha.a;
                    if (!ga6.e(256)) {
                        d = ga6.d(true) | 256;
                    } else {
                        d = ga6.d(true) & (-257);
                    }
                    ga6.i = d;
                    ga6.k();
                    if (view instanceof xnb) {
                        ((xnb) view).setChecked(rha.f());
                    }
                } else if (i == this.nightThemeRow) {
                    if ((nd6.a0 && f <= hm.L(76.0f)) || (!nd6.a0 && f >= view.getMeasuredWidth() - hm.L(76.0f))) {
                        zq7 zq7Var = (zq7) view;
                        if (brb.o == 0) {
                            brb.o = 2;
                            zq7Var.setChecked(true);
                        } else {
                            brb.o = 0;
                            zq7Var.setChecked(false);
                        }
                        brb.u1();
                        brb.E(true);
                        if (brb.o != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            M0 = brb.A0();
                        } else {
                            M0 = nd6.M0(2131753744, "AutoNightThemeOff");
                        }
                        if (z) {
                            int i12 = brb.o;
                            if (i12 == 1) {
                                M02 = nd6.M0(2131753748, "AutoNightScheduled");
                            } else if (i12 == 3) {
                                M02 = nd6.M0(2131753747, "AutoNightSystemDefault");
                            } else {
                                M02 = nd6.M0(2131753757, "AutoNightAdaptive");
                            }
                            M0 = te4.y(M02, " ", M0);
                        }
                        zq7Var.b(nd6.M0(2131753745, "AutoNightTheme"), M0, 2131231848, z, 0, false, true, false);
                        return;
                    }
                    presentFragment(new ThemeActivity(1));
                } else if (i == this.browserRow) {
                    if ((nd6.a0 && f <= hm.L(76.0f)) || (!nd6.a0 && f >= view.getMeasuredWidth() - hm.L(76.0f))) {
                        zq7 zq7Var2 = (zq7) view;
                        ye7 messagesController = getMessagesController();
                        TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.p5;
                        if (tL_webBrowserSettings != null) {
                            messagesController.J5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                        }
                        zq7Var2.setChecked(getMessagesController().T2());
                        return;
                    }
                    presentFragment(new q0d(null));
                } else if (i == this.S) {
                    if (brb.o != 0) {
                        brb.o = 0;
                        F0(true);
                        brb.E(false);
                    }
                } else if (i == this.T) {
                    if (brb.o != 1) {
                        brb.o = 1;
                        if (brb.p) {
                            G0(null, true);
                        }
                        F0(true);
                        brb.E(false);
                    }
                } else if (i == this.U) {
                    if (brb.o != 2) {
                        brb.o = 2;
                        F0(true);
                        brb.E(false);
                    }
                } else if (i == this.V) {
                    if (brb.o != 3) {
                        brb.o = 3;
                        F0(true);
                        brb.E(false);
                    }
                } else if (i == this.Y) {
                    boolean z10 = !brb.p;
                    brb.p = z10;
                    ((xnb) view).setChecked(z10);
                    F0(true);
                    if (brb.p) {
                        G0(null, true);
                    }
                    brb.E(false);
                } else if (i != this.b0 && i != this.c0) {
                    if (i == this.Z) {
                        G0(null, true);
                    } else if (i == this.createNewThemeRow) {
                        v0();
                    } else if (i == this.z0) {
                        w0();
                    } else if (i == this.stickersRow) {
                        presentFragment(new StickersActivity(0, null));
                    } else if (i == this.B0) {
                        presentFragment(new rra());
                    } else if (i == this.liteModeRow) {
                        presentFragment(new oa6());
                    }
                } else if (getParentActivity() != null) {
                    if (i == this.b0) {
                        i2 = brb.r;
                        i3 = i2 / 60;
                    } else {
                        i2 = brb.s;
                        i3 = i2 / 60;
                    }
                    int i13 = i2 - (i3 * 60);
                    final rpb rpbVar = (rpb) view;
                    showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                            int i16 = (i14 * 60) + i15;
                            int i17 = ThemeActivity.this.b0;
                            int i18 = i;
                            rpb rpbVar2 = rpbVar;
                            if (i18 == i17) {
                                brb.r = i16;
                                rpbVar2.c(nd6.M0(2131753753, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                                return;
                            }
                            brb.s = i16;
                            rpbVar2.c(nd6.M0(2131753743, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        }
                    }, i3, i13, true));
                }
            }
        }
    }
}
