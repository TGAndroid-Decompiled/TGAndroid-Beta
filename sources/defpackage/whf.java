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
public class whf extends FrameLayout implements ss7, tue {
    public final wue H;
    public final nd0 I;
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
    public final jd0 a;
    public final k82 a0;
    public final kpa b;
    public long b0;
    public final kpa c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final xg2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final cn w;
    public final cn x;
    public ImageView y;

    public whf(int i, int i2, wue wueVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        float f3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f4;
        float f5;
        int i13;
        float f6;
        float f7;
        int i14;
        float f8;
        float f9;
        float f10;
        float f11;
        int i15;
        float f12;
        float f13;
        int i16;
        int i17;
        float f14;
        float f15;
        this.T = zhf.w0;
        this.a0 = new k82(this, (byte) 3);
        this.H = wueVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            of4.x(textView, ave.Bi, wueVar, 1, 14.0f);
            textView.setBackground(sue.f(ave.xi, 14.0f));
            textView.setText(rf6.M0(2131754479, null));
            textView.setPadding(pm.M(17.0f), 0, pm.M(17.0f), 0);
            boolean z3 = rf6.a0;
            if (z3) {
                i17 = 3;
            } else {
                i17 = 5;
            }
            int i18 = i17 | 48;
            if (z3) {
                f14 = 14.0f;
            } else {
                f14 = 0.0f;
            }
            if (z3) {
                f15 = 0.0f;
            } else {
                f15 = 14.0f;
            }
            addView(textView, g2i.d(-2, 28.0f, i18, f14, 15.0f, f15, 0.0f));
            i3 = (int) Math.ceil((qp8.e(textView, textView.getPaint()) + pm.M(48.0f)) / pm.p);
        } else {
            i3 = 0;
        }
        this.U = ave.u0(ave.s6, wueVar);
        this.V = ave.u0(ave.Rl, wueVar);
        this.I = new nd0((wue) null);
        jd0 jd0Var = new jd0((byte) 11, context, this);
        this.a = jd0Var;
        jd0Var.setRoundRadius(pm.M(24.0f));
        boolean z4 = rf6.a0;
        if (z4) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i19 = i4 | 48;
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
        addView(jd0Var, g2i.d(46, 46.0f, i19, f, 6.0f, f2, 0.0f));
        setClipChildren(false);
        kpa kpaVar = new kpa(context);
        this.b = kpaVar;
        bwe.W(kpaVar, ave.A6, wueVar);
        kpaVar.setTypeface(pm.o());
        kpaVar.setTextSize(16);
        if (rf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        kpaVar.setGravity(i5 | 48);
        boolean z5 = rf6.a0;
        if (z5) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i20 = i6 | 48;
        if (z5) {
            if (i2 == 2) {
                i16 = 18;
            } else {
                i16 = 0;
            }
            i7 = i16 + 28 + i3;
        } else {
            i7 = i + 64;
        }
        float f16 = i7;
        if (z5) {
            f3 = i + 64;
        } else {
            f3 = (i2 != 2 ? 0 : 18) + 28 + i3;
        }
        addView(kpaVar, g2i.d(-1, 20.0f, i20, f16, 10.0f, f3, 0.0f));
        this.w = new cn(pm.M(20.0f), kpaVar);
        this.x = new cn(pm.M(20.0f), kpaVar);
        kpa kpaVar2 = new kpa(context);
        this.c = kpaVar2;
        kpaVar2.setTextSize(15);
        if (rf6.a0) {
            i8 = 5;
        } else {
            i8 = 3;
        }
        kpaVar2.setGravity(i8 | 48);
        boolean z6 = rf6.a0;
        if (z6) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        int i21 = i9 | 48;
        if (z6) {
            i10 = i3 + 28;
        } else {
            i10 = i + 64;
        }
        float f17 = i10;
        if (z6) {
            i11 = i + 64;
        } else {
            i11 = i3 + 28;
        }
        addView(kpaVar2, g2i.d(-1, 20.0f, i21, f17, 32.0f, i11, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i22 = ave.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView, i22, wueVar, mode);
        imageView.setVisibility(8);
        boolean z7 = rf6.a0;
        if (z7) {
            i12 = 5;
        } else {
            i12 = 3;
        }
        int i23 = i12 | 16;
        if (z7) {
            f4 = 0.0f;
        } else {
            f4 = 16.0f;
        }
        if (z7) {
            f5 = 16.0f;
        } else {
            f5 = 0.0f;
        }
        addView(imageView, g2i.d(-2, -2.0f, i23, f4, 0.0f, f5, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = rf6.a0;
            if (z8) {
                i15 = 3;
            } else {
                i15 = 5;
            }
            int i24 = i15 | 16;
            if (z8) {
                f12 = 19.0f;
            } else {
                f12 = 0.0f;
            }
            if (z8) {
                f13 = 0.0f;
            } else {
                f13 = 19.0f;
            }
            addView(checkBoxSquare, g2i.d(18, 18.0f, i24, f12, 0.0f, f13, 0.0f));
        } else if (i2 == 1) {
            xg2 xg2Var = new xg2(21, wueVar, context);
            this.e = xg2Var;
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            xg2Var.b(-1, ave.X5, ave.e7);
            boolean z9 = rf6.a0;
            if (z9) {
                i14 = 5;
            } else {
                i14 = 3;
            }
            int i25 = i14 | 48;
            if (z9) {
                f8 = 0.0f;
            } else {
                f8 = i + 24;
            }
            if (z9) {
                f9 = i + 24;
            } else {
                f9 = 0.0f;
            }
            addView(xg2Var, g2i.d(24, 24.0f, i25, f8, 36.0f, f9, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131230862);
            bwe.s(imageView2, ave.xi, wueVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = rf6.a0;
            if (z10) {
                i13 = 3;
            } else {
                i13 = 5;
            }
            int i26 = i13 | 16;
            if (z10) {
                f6 = i + 10;
            } else {
                f6 = 0.0f;
            }
            if (z10) {
                f7 = 0.0f;
            } else {
                f7 = i + 10;
            }
            addView(imageView2, g2i.d(24, 24.0f, i26, f6, 0.0f, f7, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            u8i.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            bwe.X(textView2, ave.di, wueVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = rf6.a0;
            int i27 = (z11 ? 3 : 5) | 48;
            if (z11) {
                f10 = 23.0f;
            } else {
                f10 = 0.0f;
            }
            if (z11) {
                f11 = 0.0f;
            } else {
                f11 = 23.0f;
            }
            addView(textView2, g2i.d(-2, -2.0f, i27, f10, 10.0f, f11, 0.0f));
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
            i = ave.mi;
        } else if (z) {
            i = ave.li;
        } else if (z3 && TextUtils.isEmpty(str)) {
            i = ave.xi;
        } else {
            i = ave.Wd;
        }
        wue wueVar = this.H;
        int u0 = ave.u0(i, wueVar);
        bwe.X(textView, i, wueVar);
        if (!z && !z2) {
            if (z3 && TextUtils.isEmpty(str)) {
                textView.setText(rf6.M0(2131754375, null));
                textView.setPadding(pm.M(6.0f), pm.M(0.66f), pm.M(6.0f), pm.M(1.0f));
                textView.setTranslationX(pm.M(6.0f));
                rq9 W = ave.W(ave.q1(0.12f, u0), pm.M(32.0f), pm.M(32.0f));
                xve K = bwe.K(0.12f, i);
                textView.setBackground(W);
                bwe.j(textView, W, null, K, wueVar);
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
            textView.setPadding(pm.M(6.0f), pm.M(0.66f), pm.M(6.0f), pm.M(1.0f));
            textView.setTranslationX(pm.M(6.0f));
            ShapeDrawable Z = ave.Z(pm.M(32.0f), ave.q1(0.12f, u0));
            xve K2 = bwe.K(0.12f, i);
            textView.setBackground(Z);
            bwe.j(textView, Z, K2, null, wueVar);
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
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.Rl));
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.e7));
        hashSet.add(Integer.valueOf(ave.mi));
        hashSet.add(Integer.valueOf(ave.li));
        hashSet.add(Integer.valueOf(ave.Wd));
    }

    public final void b(int i, int i2) {
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        jd0 jd0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jd0Var.getLayoutParams();
        float f6 = 0.0f;
        if (rf6.a0) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        layoutParams.leftMargin = pm.M(f);
        if (rf6.a0) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        layoutParams.rightMargin = pm.M(f2);
        jd0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = rf6.a0;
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
        layoutParams2.leftMargin = pm.M(i3);
        if (rf6.a0) {
            f3 = i + 64 + i2;
        } else {
            if (checkBoxSquare != null) {
                i5 = 18;
            }
            f3 = i5 + 28;
        }
        layoutParams2.rightMargin = pm.M(f3);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        float f7 = 28.0f;
        if (rf6.a0) {
            f4 = 28.0f;
        } else {
            f4 = i + 64 + i2;
        }
        layoutParams3.leftMargin = pm.M(f4);
        if (rf6.a0) {
            f7 = i + 64 + i2;
        }
        layoutParams3.rightMargin = pm.M(f7);
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) xg2Var.getLayoutParams();
            if (rf6.a0) {
                f5 = 0.0f;
            } else {
                f5 = i + 32 + i2;
            }
            layoutParams4.leftMargin = pm.M(f5);
            if (rf6.a0) {
                f6 = i + 32 + i2;
            }
            layoutParams4.rightMargin = pm.M(f6);
        }
    }

    public final void c(boolean z, boolean z2) {
        int i = 0;
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            if (xg2Var.getVisibility() != 0) {
                xg2Var.setVisibility(0);
            }
            xg2Var.a(z, z2);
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

    public final void d(s8d s8dVar, boolean z) {
        e(s8dVar, null, null, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            this.b.invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            ct3.a(canvas, ave.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Object obj, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        kpa kpaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            kpaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && kpaVar != null) {
            try {
                charSequence = wx3.m(charSequence, kpaVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    public final void f(iv7 iv7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object b2;
        boolean z2 = iv7Var.e;
        int i = this.T;
        if (z2) {
            if (iv7Var.c <= 0) {
                if (iv7Var.f) {
                    M0 = rf6.M0(2131747572, null);
                } else {
                    M0 = rf6.M0(2131747573, null);
                }
            } else {
                M0 = rf6.M0(2131747577, null);
            }
        } else {
            boolean z3 = iv7Var.b;
            int i2 = iv7Var.c;
            int i3 = iv7Var.a;
            int i4 = 2131747388;
            if (i2 == 3 && i3 != Integer.MAX_VALUE) {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime <= 0) {
                    if (z3) {
                        M0 = rf6.M0(2131747450, null);
                    } else {
                        M0 = rf6.M0(2131747388, null);
                    }
                } else if (currentTime < 3600) {
                    M0 = rf6.a0("WillUnmuteIn", null, 2131742174, rf6.G(currentTime / 60, "Minutes", new Object[0]));
                } else if (currentTime < 86400) {
                    M0 = rf6.a0("WillUnmuteIn", null, 2131742174, rf6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else if (currentTime < 31536000) {
                    M0 = rf6.a0("WillUnmuteIn", null, 2131742174, rf6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                } else {
                    M0 = null;
                }
            } else {
                if (i2 == 0 || i2 == 1) {
                    if (z3) {
                        M0 = rf6.M0(2131747450, null);
                    }
                } else {
                    i4 = 2131747433;
                }
                M0 = rf6.M0(i4, null);
            }
            if (M0 == null) {
                M0 = rf6.M0(2131747426, null);
            }
            if (iv7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (nth.B(iv7Var.d)) {
            TLRPC.EncryptedChat c1 = gg7.w1(i).c1(Integer.valueOf((int) (iv7Var.d & 4294967295L)));
            if (c1 != null && (b2 = gg7.w1(i).b2(Long.valueOf(c1.user_id))) != null) {
                e(b2, charSequence, M0, false);
            }
        } else if (nth.D(iv7Var.d)) {
            Object b22 = gg7.w1(i).b2(Long.valueOf(iv7Var.d));
            if (b22 != null) {
                e(b22, charSequence, M0, z);
            }
        } else {
            Object O0 = gg7.w1(i).O0(Long.valueOf(-iv7Var.d));
            if (O0 != null) {
                e(O0, charSequence, M0, z);
            }
        }
    }

    public final void g(int i, aff affVar, boolean z) {
        CharSequence M0;
        CharSequence M02;
        long j = affVar.y;
        if (j > 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            String p = iif.p(b2);
            if (b2 != null) {
                if (!TextUtils.isEmpty(p)) {
                    M02 = c50.i("@", p);
                } else if (b2.bot) {
                    M02 = rf6.M0(2131753111, null);
                } else if (b2.contact) {
                    M02 = rf6.M0(2131750715, null);
                } else {
                    M02 = rf6.M0(2131750642, null);
                }
                e(b2, null, M02, z);
                return;
            }
            return;
        }
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            if (O0.participants_count != 0) {
                boolean V = gd2.V(O0);
                int i2 = O0.participants_count;
                if (V) {
                    M0 = rf6.H(',', "Subscribers", i2);
                } else {
                    M0 = rf6.H(',', "Members", i2);
                }
            } else if (!gd2.t0(O0)) {
                if (gd2.T(O0) && !O0.megagroup) {
                    M0 = rf6.M0(2131752258, null);
                } else {
                    M0 = rf6.M0(2131748247, null);
                }
            } else if (gd2.T(O0) && !O0.megagroup) {
                M0 = rf6.M0(2131752247, null);
            } else {
                M0 = rf6.M0(2131748244, null);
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
            i += pm.M(6.0f);
        }
        if (rf6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (rf6.a0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.whf.i(int):void");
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
        ws7.e().b(this, ws7.r4);
        this.x.a();
        this.w.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override
    public void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(68.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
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
            xg2 xg2Var = this.e;
            if (xg2Var != null && xg2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(xg2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        }
        StringBuilder sb = new StringBuilder();
        kpa kpaVar = this.b;
        if (kpaVar != null) {
            CharSequence text = kpaVar.getText();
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
        kpa kpaVar2 = this.c;
        if (kpaVar2 != null) {
            CharSequence text3 = kpaVar2.getText();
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M(f) + (this.W ? 1 : 0), 1073741824));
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
        kpa kpaVar = this.b;
        kpaVar.setTextSize(15);
        boolean z = rf6.a0;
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
        kpaVar.setLayoutParams(g2i.d(-1, 20.0f, i6, f, 10.0f, f2, 0.0f));
        kpa kpaVar2 = this.c;
        kpaVar2.setTextSize(13);
        boolean z2 = rf6.a0;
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
        kpaVar2.setLayoutParams(g2i.d(-1, 20.0f, i7, f3, 32.0f, f7, 0.0f));
        int M = pm.M(22.0f);
        jd0 jd0Var = this.a;
        jd0Var.setRoundRadius(M);
        boolean z3 = rf6.a0;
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
        jd0Var.setLayoutParams(g2i.d(44, 44.0f, i8, f4, 6.0f, f5, 0.0f));
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            boolean z4 = rf6.a0;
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
            xg2Var.setLayoutParams(g2i.d(24, 24.0f, i9, f6, 32.0f, f8, 0.0f));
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
            u8i.a(this.y);
            this.y.setImageResource(2131231278);
            ImageView imageView3 = this.y;
            int i = ave.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            wue wueVar = this.H;
            bwe.s(imageView3, i, wueVar, mode);
            ImageView imageView4 = this.y;
            int i2 = ave.c6;
            int i3 = 5;
            bwe.R(imageView4, ave.d0(ave.u0(i2, wueVar), 5, -1), null, bwe.M(i2), wueVar);
            ImageView imageView5 = this.y;
            boolean z = rf6.a0;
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
            addView(imageView5, g2i.d(30, 30.0f, i4, f, 0.0f, f2, 0.0f));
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
            wue wueVar = this.H;
            if (!this.e0) {
                this.U = ave.u0(ave.s6, wueVar);
                this.V = ave.u0(ave.Rl, wueVar);
            }
            kpa kpaVar = this.c;
            if (kpaVar != null) {
                int textColor = kpaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    kpaVar.setTextColor(this.V);
                } else if (textColor == i) {
                    kpaVar.setTextColor(this.U);
                }
            }
            jd0 jd0Var = this.a;
            if (jd0Var != null) {
                jd0Var.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public whf(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
