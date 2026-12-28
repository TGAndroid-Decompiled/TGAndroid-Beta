package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxSquare;
public class y5f extends FrameLayout implements uv7, tie {
    public final wie H;
    public final sd0 I;
    public boolean J;
    public Object K;
    public CharSequence L;
    public CharSequence M;
    public int N;
    public boolean O;
    public String P;
    public String Q;
    public int R;
    public TLRPC.FileLocation S;
    public final int T;
    public int U;
    public int V;
    public boolean W;
    public final od0 a;
    public final q92 a0;
    public final hua b;
    public long b0;
    public final hua c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final ji2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final an w;
    public final an x;
    public ImageView y;

    public y5f(int i, int i2, wie wieVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f3;
        float f4;
        int i14;
        float f5;
        float f6;
        int i15;
        float f7;
        float f8;
        float f9;
        float f10;
        int i16;
        float f11;
        float f12;
        int i17;
        int i18;
        float f13;
        float f14;
        this.T = b6f.w0;
        this.a0 = new q92(this, (byte) 3);
        this.H = wieVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            rh4.w(textView, aje.Bi, wieVar, 1, 14.0f);
            textView.setBackground(sie.f(aje.xi, 14.0f));
            textView.setText(ki6.M0(2131754479, null));
            textView.setPadding(nm.M(17.0f), 0, nm.M(17.0f), 0);
            boolean z3 = ki6.a0;
            if (z3) {
                i18 = 3;
            } else {
                i18 = 5;
            }
            int i19 = i18 | 48;
            if (z3) {
                f13 = 14.0f;
            } else {
                f13 = 0.0f;
            }
            if (z3) {
                f14 = 0.0f;
            } else {
                f14 = 14.0f;
            }
            addView(textView, nqh.d(-2, 28.0f, i19, f13, 15.0f, f14, 0.0f));
            i3 = (int) Math.ceil((vs8.e(textView, textView.getPaint()) + nm.M(48.0f)) / nm.p);
        } else {
            i3 = 0;
        }
        this.U = aje.u0(aje.s6, wieVar);
        this.V = aje.u0(aje.Rl, wieVar);
        this.I = new sd0((wie) null);
        od0 od0Var = new od0((byte) 10, context, this);
        this.a = od0Var;
        od0Var.setRoundRadius(nm.M(24.0f));
        boolean z4 = ki6.a0;
        if (z4) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i20 = i4 | 48;
        if (z4) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        if (z4) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        addView(od0Var, nqh.d(46, 46.0f, i20, f, 6.0f, f2, 0.0f));
        setClipChildren(false);
        hua huaVar = new hua(context);
        this.b = huaVar;
        cke.W(huaVar, aje.A6, wieVar);
        huaVar.setTypeface(nm.o());
        huaVar.setTextSize(16);
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        huaVar.setGravity(i5 | 48);
        boolean z5 = ki6.a0;
        if (z5) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i21 = i6 | 48;
        if (z5) {
            if (i2 == 2) {
                i17 = 18;
            } else {
                i17 = 0;
            }
            i7 = i17 + 28 + i3;
        } else {
            i7 = i + 64;
        }
        float f15 = i7;
        if (z5) {
            i8 = i + 64;
        } else {
            i8 = (i2 != 2 ? 0 : 18) + 28 + i3;
        }
        addView(huaVar, nqh.d(-1, 20.0f, i21, f15, 10.0f, i8, 0.0f));
        this.w = new an(nm.M(20.0f), huaVar);
        this.x = new an(nm.M(20.0f), huaVar);
        hua huaVar2 = new hua(context);
        this.c = huaVar2;
        huaVar2.setTextSize(15);
        if (ki6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        huaVar2.setGravity(i9 | 48);
        boolean z6 = ki6.a0;
        if (z6) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        int i22 = i10 | 48;
        if (z6) {
            i11 = i3 + 28;
        } else {
            i11 = i + 64;
        }
        float f16 = i11;
        if (z6) {
            i12 = i + 64;
        } else {
            i12 = i3 + 28;
        }
        addView(huaVar2, nqh.d(-1, 20.0f, i22, f16, 32.0f, i12, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i23 = aje.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView, i23, wieVar, mode);
        imageView.setVisibility(8);
        boolean z7 = ki6.a0;
        if (z7) {
            i13 = 5;
        } else {
            i13 = 3;
        }
        int i24 = i13 | 16;
        if (z7) {
            f3 = 0.0f;
        } else {
            f3 = 16.0f;
        }
        if (z7) {
            f4 = 16.0f;
        } else {
            f4 = 0.0f;
        }
        addView(imageView, nqh.d(-2, -2.0f, i24, f3, 0.0f, f4, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = ki6.a0;
            if (z8) {
                i16 = 3;
            } else {
                i16 = 5;
            }
            int i25 = i16 | 16;
            if (z8) {
                f11 = 19.0f;
            } else {
                f11 = 0.0f;
            }
            if (z8) {
                f12 = 0.0f;
            } else {
                f12 = 19.0f;
            }
            addView(checkBoxSquare, nqh.d(18, 18.0f, i25, f11, 0.0f, f12, 0.0f));
        } else if (i2 == 1) {
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.e = ji2Var;
            ji2Var.setDrawUnchecked(false);
            ji2Var.setDrawBackgroundAsArc(3);
            ji2Var.b(-1, aje.X5, aje.e7);
            boolean z9 = ki6.a0;
            if (z9) {
                i15 = 5;
            } else {
                i15 = 3;
            }
            int i26 = i15 | 48;
            if (z9) {
                f7 = 0.0f;
            } else {
                f7 = i + 24;
            }
            if (z9) {
                f8 = i + 24;
            } else {
                f8 = 0.0f;
            }
            addView(ji2Var, nqh.d(24, 24.0f, i26, f7, 36.0f, f8, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131230862);
            cke.s(imageView2, aje.xi, wieVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = ki6.a0;
            if (z10) {
                i14 = 3;
            } else {
                i14 = 5;
            }
            int i27 = i14 | 16;
            if (z10) {
                f5 = i + 10;
            } else {
                f5 = 0.0f;
            }
            if (z10) {
                f6 = 0.0f;
            } else {
                f6 = i + 10;
            }
            addView(imageView2, nqh.d(24, 24.0f, i27, f5, 0.0f, f6, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            cxh.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            cke.X(textView2, aje.di, wieVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = ki6.a0;
            int i28 = (z11 ? 3 : 5) | 48;
            if (z11) {
                f9 = 23.0f;
            } else {
                f9 = 0.0f;
            }
            if (z11) {
                f10 = 0.0f;
            } else {
                f10 = 23.0f;
            }
            addView(textView2, nqh.d(-2, -2.0f, i28, f9, 10.0f, f10, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        int i;
        int i2;
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        if (z2) {
            i = aje.mi;
        } else if (z) {
            i = aje.li;
        } else if (z3 && TextUtils.isEmpty(str)) {
            i = aje.xi;
        } else {
            i = aje.Wd;
        }
        wie wieVar = this.H;
        int u0 = aje.u0(i, wieVar);
        cke.X(textView, i, wieVar);
        if (!z && !z2) {
            if (z3 && TextUtils.isEmpty(str)) {
                textView.setText(ki6.M0(2131754375, null));
                textView.setPadding(nm.M(6.0f), nm.M(0.66f), nm.M(6.0f), nm.M(1.0f));
                textView.setTranslationX(nm.M(6.0f));
                wu9 W = aje.W(aje.q1(0.12f, u0), nm.M(32.0f), nm.M(32.0f));
                yje K = cke.K(0.12f, i);
                textView.setBackground(W);
                cke.j(textView, W, null, K, wieVar);
                textView.setOnClickListener(onClickListener);
            } else {
                textView.setText(str);
                textView.setPadding(0, 0, 0, 0);
                textView.setTranslationX(0.0f);
                textView.setBackground(null);
                textView.setOnClickListener(onClickListener);
            }
        } else {
            textView.setText(str);
            textView.setPadding(nm.M(6.0f), nm.M(0.66f), nm.M(6.0f), nm.M(1.0f));
            textView.setTranslationX(nm.M(6.0f));
            ShapeDrawable Z = aje.Z(nm.M(32.0f), aje.q1(0.12f, u0));
            yje K2 = cke.K(0.12f, i);
            textView.setBackground(Z);
            cke.j(textView, Z, K2, null, wieVar);
            textView.setOnClickListener(onClickListener);
        }
        if (str == null && !z3) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        if (str == null && !z3) {
            h(0, false);
            return;
        }
        CharSequence text = textView.getText();
        h((int) Math.ceil(textView.getPaint().measureText(text, 0, text.length())), false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.Rl));
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.e7));
        hashSet.add(Integer.valueOf(aje.mi));
        hashSet.add(Integer.valueOf(aje.li));
        hashSet.add(Integer.valueOf(aje.Wd));
    }

    public final void b(int i, int i2) {
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        od0 od0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) od0Var.getLayoutParams();
        float f6 = 0.0f;
        if (ki6.a0) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        layoutParams.leftMargin = nm.M(f);
        if (ki6.a0) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        layoutParams.rightMargin = nm.M(f2);
        od0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = ki6.a0;
        int i5 = 0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            if (checkBoxSquare != null) {
                i4 = 18;
            } else {
                i4 = 0;
            }
            i3 = i4 + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = nm.M(i3);
        if (ki6.a0) {
            f3 = i + 64 + i2;
        } else {
            if (checkBoxSquare != null) {
                i5 = 18;
            }
            f3 = i5 + 28;
        }
        layoutParams2.rightMargin = nm.M(f3);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        float f7 = 28.0f;
        if (ki6.a0) {
            f4 = 28.0f;
        } else {
            f4 = i + 64 + i2;
        }
        layoutParams3.leftMargin = nm.M(f4);
        if (ki6.a0) {
            f7 = i + 64 + i2;
        }
        layoutParams3.rightMargin = nm.M(f7);
        ji2 ji2Var = this.e;
        if (ji2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ji2Var.getLayoutParams();
            if (ki6.a0) {
                f5 = 0.0f;
            } else {
                f5 = i + 32 + i2;
            }
            layoutParams4.leftMargin = nm.M(f5);
            if (ki6.a0) {
                f6 = i + 32 + i2;
            }
            layoutParams4.rightMargin = nm.M(f6);
        }
    }

    public final void c(boolean z, boolean z2) {
        int i = 0;
        ji2 ji2Var = this.e;
        if (ji2Var != null) {
            if (ji2Var.getVisibility() != 0) {
                ji2Var.setVisibility(0);
            }
            ji2Var.a(z, z2);
            return;
        }
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            if (checkBoxSquare.getVisibility() != 0) {
                checkBoxSquare.setVisibility(0);
            }
            checkBoxSquare.a(z, z2);
            return;
        }
        ImageView imageView = this.h;
        if (imageView != null) {
            if (!z) {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public final void d(qzc qzcVar, boolean z) {
        e(qzcVar, null, null, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            this.b.invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            ru3.a(canvas, aje.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Object obj, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        hua huaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            huaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && huaVar != null) {
            try {
                charSequence = nz3.m(charSequence, huaVar.getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
        }
        this.L = charSequence;
        this.J = !(obj instanceof String);
        this.K = obj;
        this.W = z;
        setWillNotDraw(!z);
        i(0);
    }

    public final void f(ky7 ky7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object b2;
        boolean z2 = ky7Var.e;
        int i = this.T;
        if (z2) {
            if (ky7Var.c <= 0) {
                if (ky7Var.f) {
                    M0 = ki6.M0(2131747605, null);
                } else {
                    M0 = ki6.M0(2131747606, null);
                }
            } else {
                M0 = ki6.M0(2131747610, null);
            }
        } else {
            boolean z3 = ky7Var.b;
            int i2 = ky7Var.c;
            int i3 = ky7Var.a;
            int i4 = 2131747421;
            if (i2 == 3 && i3 != Integer.MAX_VALUE) {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime <= 0) {
                    if (z3) {
                        M0 = ki6.M0(2131747483, null);
                    } else {
                        M0 = ki6.M0(2131747421, null);
                    }
                } else if (currentTime < 3600) {
                    M0 = ki6.a0("WillUnmuteIn", null, 2131742211, ki6.G(currentTime / 60, "Minutes", new Object[0]));
                } else if (currentTime < 86400) {
                    M0 = ki6.a0("WillUnmuteIn", null, 2131742211, ki6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else if (currentTime < 31536000) {
                    M0 = ki6.a0("WillUnmuteIn", null, 2131742211, ki6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                } else {
                    M0 = null;
                }
            } else {
                if (i2 == 0 || i2 == 1) {
                    if (z3) {
                        M0 = ki6.M0(2131747483, null);
                    }
                } else {
                    i4 = 2131747466;
                }
                M0 = ki6.M0(i4, null);
            }
            if (M0 == null) {
                M0 = ki6.M0(2131747459, null);
            }
            if (ky7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (fj3.B(ky7Var.d)) {
            TLRPC.EncryptedChat c1 = gj7.w1(i).c1(Integer.valueOf((int) (ky7Var.d & 4294967295L)));
            if (c1 != null && (b2 = gj7.w1(i).b2(Long.valueOf(c1.user_id))) != null) {
                e(b2, charSequence, M0, false);
            }
        } else if (fj3.D(ky7Var.d)) {
            Object b22 = gj7.w1(i).b2(Long.valueOf(ky7Var.d));
            if (b22 != null) {
                e(b22, charSequence, M0, z);
            }
        } else {
            Object O0 = gj7.w1(i).O0(Long.valueOf(-ky7Var.d));
            if (O0 != null) {
                e(O0, charSequence, M0, z);
            }
        }
    }

    public final void g(int i, d3f d3fVar, boolean z) {
        CharSequence M0;
        CharSequence M02;
        long j = d3fVar.y;
        if (j > 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            String p = n6f.p(b2);
            if (b2 != null) {
                if (!TextUtils.isEmpty(p)) {
                    M02 = h50.i("@", p);
                } else if (b2.bot) {
                    M02 = ki6.M0(2131753111, null);
                } else if (b2.contact) {
                    M02 = ki6.M0(2131750715, null);
                } else {
                    M02 = ki6.M0(2131750642, null);
                }
                e(b2, null, M02, z);
                return;
            }
            return;
        }
        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            if (O0.participants_count != 0) {
                boolean V = pe2.V(O0);
                int i2 = O0.participants_count;
                if (V) {
                    M0 = ki6.H(',', "Subscribers", i2);
                } else {
                    M0 = ki6.H(',', "Members", i2);
                }
            } else if (!pe2.t0(O0)) {
                if (pe2.T(O0) && !O0.megagroup) {
                    M0 = ki6.M0(2131752258, null);
                } else {
                    M0 = ki6.M0(2131748280, null);
                }
            } else if (pe2.T(O0) && !O0.megagroup) {
                M0 = ki6.M0(2131752247, null);
            } else {
                M0 = ki6.M0(2131748277, null);
            }
            e(O0, null, M0, z);
        }
    }

    public Object getCurrentObject() {
        return this.K;
    }

    public long getDialogId() {
        return this.b0;
    }

    public CharSequence getName() {
        return this.b.getText();
    }

    public final void h(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i > 0) {
            i += nm.M(6.0f);
        }
        if (ki6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (ki6.a0) {
                i4 = i;
                i = 0;
            } else {
                i4 = 0;
            }
            this.c.setPadding(i4, 0, i, 0);
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void i(int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5f.i(int):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            checkBoxSquare.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.r4);
        this.x.a();
        this.w.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.r4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override
    public void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = nm.M(68.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, aje.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null && checkBoxSquare.getVisibility() == 0) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        } else {
            ji2 ji2Var = this.e;
            if (ji2Var != null && ji2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(ji2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        }
        StringBuilder sb = new StringBuilder();
        hua huaVar = this.b;
        if (huaVar != null) {
            CharSequence text = huaVar.getText();
            if (!TextUtils.isEmpty(text)) {
                sb.append(text);
            }
        }
        TextView textView = this.n;
        if (textView != null && textView.getVisibility() == 0) {
            CharSequence text2 = textView.getText();
            if (!TextUtils.isEmpty(text2)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(text2);
            }
        }
        hua huaVar2 = this.c;
        if (huaVar2 != null) {
            CharSequence text3 = huaVar2.getText();
            if (!TextUtils.isEmpty(text3)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(text3);
            }
        }
        if (sb.length() > 0) {
            accessibilityNodeInfo.setContentDescription(sb);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.d0) {
            f = 56.0f;
        } else {
            f = 58.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(nm.M(f) + (this.W ? 1 : 0), 1073741824));
    }

    public void setAddButtonVisible(boolean z) {
        int i;
        TextView textView = this.r;
        if (textView == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void setAvatarPadding(int i) {
        b(i, 0);
    }

    public void setCallCellStyle(int i) {
        int i2;
        float f;
        float f2;
        int i3;
        float f3;
        int i4;
        float f4;
        float f5;
        float f6;
        this.d0 = true;
        hua huaVar = this.b;
        huaVar.setTextSize(15);
        boolean z = ki6.a0;
        int i5 = 3;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i6 = i2 | 48;
        float f7 = 30.0f;
        if (z) {
            f = 30.0f;
        } else {
            f = i + 66;
        }
        if (z) {
            f2 = i + 66;
        } else {
            f2 = 30.0f;
        }
        huaVar.setLayoutParams(nqh.d(-1, 20.0f, i6, f, 10.0f, f2, 0.0f));
        hua huaVar2 = this.c;
        huaVar2.setTextSize(13);
        boolean z2 = ki6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i7 = i3 | 48;
        if (z2) {
            f3 = 30.0f;
        } else {
            f3 = i + 66;
        }
        if (z2) {
            f7 = i + 66;
        }
        huaVar2.setLayoutParams(nqh.d(-1, 20.0f, i7, f3, 32.0f, f7, 0.0f));
        int M = nm.M(22.0f);
        od0 od0Var = this.a;
        od0Var.setRoundRadius(M);
        boolean z3 = ki6.a0;
        if (z3) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i8 = i4 | 48;
        float f8 = 0.0f;
        if (z3) {
            f4 = 0.0f;
        } else {
            f4 = i + 8;
        }
        if (z3) {
            f5 = i + 8;
        } else {
            f5 = 0.0f;
        }
        od0Var.setLayoutParams(nqh.d(44, 44.0f, i8, f4, 6.0f, f5, 0.0f));
        ji2 ji2Var = this.e;
        if (ji2Var != null) {
            boolean z4 = ki6.a0;
            if (z4) {
                i5 = 5;
            }
            int i9 = i5 | 48;
            if (z4) {
                f6 = 0.0f;
            } else {
                f6 = i + 37;
            }
            if (z4) {
                f8 = i + 37;
            }
            ji2Var.setLayoutParams(nqh.d(24, 24.0f, i9, f6, 32.0f, f8, 0.0f));
        }
    }

    public void setCheckDisabled(boolean z) {
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            checkBoxSquare.setDisabled(z);
        }
    }

    public void setCloseIcon(View.OnClickListener onClickListener) {
        float f;
        float f2;
        ImageView imageView = this.y;
        if (onClickListener == null) {
            if (imageView != null) {
                removeView(imageView);
                this.y = null;
                return;
            }
            return;
        }
        if (imageView == null) {
            ImageView imageView2 = new ImageView(getContext());
            this.y = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER);
            cxh.a(this.y);
            this.y.setImageResource(2131231278);
            ImageView imageView3 = this.y;
            int i = aje.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            wie wieVar = this.H;
            cke.s(imageView3, i, wieVar, mode);
            ImageView imageView4 = this.y;
            int i2 = aje.c6;
            int i3 = 5;
            cke.R(imageView4, aje.d0(aje.u0(i2, wieVar), 5, -1), null, cke.M(i2), wieVar);
            ImageView imageView5 = this.y;
            boolean z = ki6.a0;
            if (z) {
                i3 = 3;
            }
            int i4 = i3 | 16;
            if (z) {
                f = 14.0f;
            } else {
                f = 0.0f;
            }
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 14.0f;
            }
            addView(imageView5, nqh.d(30, 30.0f, i4, f, 0.0f, f2, 0.0f));
        }
        this.y.setOnClickListener(onClickListener);
    }

    public void setCurrentId(int i) {
        this.N = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.b.setTypeface(typeface);
    }

    public void setQuery(String str) {
        this.P = str;
        i(0);
    }

    public void setSelfAsSavedMessages(boolean z) {
        this.O = z;
    }

    @Override
    public final void updateColors() {
        try {
            int i = this.U;
            int i2 = this.V;
            wie wieVar = this.H;
            if (!this.e0) {
                this.U = aje.u0(aje.s6, wieVar);
                this.V = aje.u0(aje.Rl, wieVar);
            }
            hua huaVar = this.c;
            if (huaVar != null) {
                int textColor = huaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    huaVar.setTextColor(this.V);
                } else if (textColor == i) {
                    huaVar.setTextColor(this.U);
                }
            }
            od0 od0Var = this.a;
            if (od0Var != null) {
                od0Var.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public y5f(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
