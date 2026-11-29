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
public class xdc extends FrameLayout implements kp7, tqb {
    public final wqb E;
    public final rc0 F;
    public boolean G;
    public Object H;
    public CharSequence I;
    public CharSequence J;
    public int K;
    public boolean L;
    public String M;
    public String N;
    public int O;
    public TLRPC.FileLocation P;
    public final int Q;
    public int R;
    public int S;
    public boolean T;
    public final d92 U;
    public long V;
    public boolean W;
    public final mc0 a;
    public boolean a0;
    public final yoa b;
    public boolean b0;
    public final yoa c;
    public final ImageView d;
    public final vh2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final um w;
    public final um x;
    public ImageView y;

    public xdc(int i, int i2, wqb wqbVar, Context context, boolean z, boolean z2) {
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
        int i16;
        float f9;
        float f10;
        int i17;
        float f11;
        float f12;
        int i18;
        int i19;
        float f13;
        float f14;
        this.Q = aec.t0;
        this.U = new d92(this);
        this.E = wqbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            te4.w(textView, brb.Ji, wqbVar, 1, 14.0f);
            textView.setBackground(sqb.f(brb.Fi, 14.0f));
            textView.setText(nd6.M0(2131754479, null));
            textView.setPadding(hm.L(17.0f), 0, hm.L(17.0f), 0);
            boolean z3 = nd6.a0;
            if (z3) {
                i19 = 3;
            } else {
                i19 = 5;
            }
            int i20 = i19 | 48;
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
            addView(textView, dve.d(-2, 28.0f, i20, f13, 15.0f, f14, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + hm.L(48.0f)) / hm.p);
        } else {
            i3 = 0;
        }
        this.R = brb.v0(brb.y6, wqbVar);
        this.S = brb.v0(brb.Zl, wqbVar);
        this.F = new rc0((wqb) null);
        mc0 mc0Var = new mc0((byte) 10, context, this);
        this.a = mc0Var;
        mc0Var.setRoundRadius(hm.L(24.0f));
        boolean z4 = nd6.a0;
        if (z4) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i21 = i4 | 48;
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
        addView(mc0Var, dve.d(46, 46.0f, i21, f, 6.0f, f2, 0.0f));
        setClipChildren(false);
        yoa yoaVar = new yoa(context);
        this.b = yoaVar;
        asb.W(yoaVar, brb.G6, wqbVar);
        yoaVar.setTypeface(hm.o());
        yoaVar.setTextSize(16);
        if (nd6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        yoaVar.setGravity(i5 | 48);
        boolean z5 = nd6.a0;
        if (z5) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i22 = i6 | 48;
        if (z5) {
            if (i2 == 2) {
                i18 = 18;
            } else {
                i18 = 0;
            }
            i7 = i18 + 28 + i3;
        } else {
            i7 = i + 64;
        }
        float f15 = i7;
        if (z5) {
            i8 = i + 64;
        } else {
            i8 = (i2 != 2 ? 0 : 18) + 28 + i3;
        }
        addView(yoaVar, dve.d(-1, 20.0f, i22, f15, 10.0f, i8, 0.0f));
        this.w = new um(hm.L(20.0f), yoaVar);
        this.x = new um(hm.L(20.0f), yoaVar);
        yoa yoaVar2 = new yoa(context);
        this.c = yoaVar2;
        yoaVar2.setTextSize(15);
        if (nd6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        yoaVar2.setGravity(i9 | 48);
        boolean z6 = nd6.a0;
        if (z6) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        int i23 = i10 | 48;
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
        addView(yoaVar2, dve.d(-1, 20.0f, i23, f16, 32.0f, i12, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i24 = brb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView, i24, wqbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = nd6.a0;
        if (z7) {
            i13 = 5;
        } else {
            i13 = 3;
        }
        int i25 = i13 | 16;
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
        addView(imageView, dve.d(-2, -2.0f, i25, f3, 0.0f, f4, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = nd6.a0;
            if (z8) {
                i17 = 3;
            } else {
                i17 = 5;
            }
            int i26 = i17 | 16;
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
            addView(checkBoxSquare, dve.d(18, 18.0f, i26, f11, 0.0f, f12, 0.0f));
        } else if (i2 == 1) {
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.e = vh2Var;
            vh2Var.setDrawUnchecked(false);
            vh2Var.setDrawBackgroundAsArc(3);
            vh2Var.b(-1, brb.d6, brb.k7);
            boolean z9 = nd6.a0;
            if (z9) {
                i15 = 5;
            } else {
                i15 = 3;
            }
            int i27 = i15 | 48;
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
            addView(vh2Var, dve.d(24, 24.0f, i27, f7, 36.0f, f8, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131230862);
            asb.s(imageView2, brb.Fi, wqbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = nd6.a0;
            if (z10) {
                i14 = 3;
            } else {
                i14 = 5;
            }
            int i28 = i14 | 16;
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
            addView(imageView2, dve.d(24, 24.0f, i28, f5, 0.0f, f6, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            s1f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            asb.X(textView2, brb.li, wqbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = nd6.a0;
            if (z11) {
                i16 = 3;
            } else {
                i16 = 5;
            }
            int i29 = i16 | 48;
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
            addView(textView2, dve.d(-2, -2.0f, i29, f9, 10.0f, f10, 0.0f));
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
            i = brb.ui;
        } else if (z) {
            i = brb.ti;
        } else if (z3 && TextUtils.isEmpty(str)) {
            i = brb.Fi;
        } else {
            i = brb.ce;
        }
        wqb wqbVar = this.E;
        int v0 = brb.v0(i, wqbVar);
        asb.X(textView, i, wqbVar);
        if (!z && !z2) {
            if (z3 && TextUtils.isEmpty(str)) {
                textView.setText(nd6.M0(2131754375, null));
                textView.setPadding(hm.L(6.0f), hm.L(0.66f), hm.L(6.0f), hm.L(1.0f));
                textView.setTranslationX(hm.L(6.0f));
                hg0 Y = brb.Y(brb.p1(0.12f, v0), hm.L(32.0f), hm.L(32.0f));
                wrb K = asb.K(0.12f, i);
                textView.setBackground(Y);
                asb.j(textView, Y, null, K, wqbVar);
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
            textView.setPadding(hm.L(6.0f), hm.L(0.66f), hm.L(6.0f), hm.L(1.0f));
            textView.setTranslationX(hm.L(6.0f));
            ShapeDrawable b0 = brb.b0(hm.L(32.0f), brb.p1(0.12f, v0));
            wrb K2 = asb.K(0.12f, i);
            textView.setBackground(b0);
            asb.j(textView, b0, K2, null, wqbVar);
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
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.Zl));
        hashSet.add(Integer.valueOf(brb.d6));
        hashSet.add(Integer.valueOf(brb.k7));
        hashSet.add(Integer.valueOf(brb.ui));
        hashSet.add(Integer.valueOf(brb.ti));
        hashSet.add(Integer.valueOf(brb.ce));
    }

    public final void b(int i, int i2) {
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        mc0 mc0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mc0Var.getLayoutParams();
        float f6 = 0.0f;
        if (nd6.a0) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        layoutParams.leftMargin = hm.L(f);
        if (nd6.a0) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        layoutParams.rightMargin = hm.L(f2);
        mc0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = nd6.a0;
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
        layoutParams2.leftMargin = hm.L(i3);
        if (nd6.a0) {
            f3 = i + 64 + i2;
        } else {
            if (checkBoxSquare != null) {
                i5 = 18;
            }
            f3 = i5 + 28;
        }
        layoutParams2.rightMargin = hm.L(f3);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        float f7 = 28.0f;
        if (nd6.a0) {
            f4 = 28.0f;
        } else {
            f4 = i + 64 + i2;
        }
        layoutParams3.leftMargin = hm.L(f4);
        if (nd6.a0) {
            f7 = i + 64 + i2;
        }
        layoutParams3.rightMargin = hm.L(f7);
        vh2 vh2Var = this.e;
        if (vh2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) vh2Var.getLayoutParams();
            if (nd6.a0) {
                f5 = 0.0f;
            } else {
                f5 = i + 32 + i2;
            }
            layoutParams4.leftMargin = hm.L(f5);
            if (nd6.a0) {
                f6 = i + 32 + i2;
            }
            layoutParams4.rightMargin = hm.L(f6);
        }
    }

    public final void c(boolean z, boolean z2) {
        int i = 0;
        vh2 vh2Var = this.e;
        if (vh2Var != null) {
            if (vh2Var.getVisibility() != 0) {
                vh2Var.setVisibility(0);
            }
            vh2Var.a(z, z2);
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

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        yoa yoaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            yoaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && yoaVar != null) {
            try {
                charSequence = uw3.m(charSequence, yoaVar.getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
        }
        this.I = charSequence;
        this.G = !(obj instanceof String);
        this.H = obj;
        this.T = z;
        setWillNotDraw(!z);
        i(0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            this.b.invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            is3.a(canvas, brb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(bs7 bs7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object Y1;
        boolean z2 = bs7Var.e;
        int i = this.Q;
        if (z2) {
            if (bs7Var.c <= 0) {
                if (bs7Var.f) {
                    M0 = nd6.M0(2131747735, null);
                } else {
                    M0 = nd6.M0(2131747736, null);
                }
            } else {
                M0 = nd6.M0(2131747740, null);
            }
        } else {
            boolean z3 = bs7Var.b;
            int i2 = bs7Var.c;
            int i3 = bs7Var.a;
            int i4 = 2131747551;
            if (i2 == 3 && i3 != Integer.MAX_VALUE) {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime <= 0) {
                    if (z3) {
                        M0 = nd6.M0(2131747613, null);
                    } else {
                        M0 = nd6.M0(2131747551, null);
                    }
                } else if (currentTime < 3600) {
                    M0 = nd6.a0("WillUnmuteIn", null, 2131742464, nd6.G(currentTime / 60, "Minutes", new Object[0]));
                } else if (currentTime < 86400) {
                    M0 = nd6.a0("WillUnmuteIn", null, 2131742464, nd6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else if (currentTime < 31536000) {
                    M0 = nd6.a0("WillUnmuteIn", null, 2131742464, nd6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                } else {
                    M0 = null;
                }
            } else {
                if (i2 == 0 || i2 == 1) {
                    if (z3) {
                        M0 = nd6.M0(2131747613, null);
                    }
                } else {
                    i4 = 2131747596;
                }
                M0 = nd6.M0(i4, null);
            }
            if (M0 == null) {
                M0 = nd6.M0(2131747589, null);
            }
            if (bs7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (fh3.B(bs7Var.d)) {
            TLRPC.EncryptedChat b1 = ye7.t1(i).b1(Integer.valueOf((int) (bs7Var.d & 4294967295L)));
            if (b1 != null && (Y1 = ye7.t1(i).Y1(Long.valueOf(b1.user_id))) != null) {
                d(Y1, charSequence, M0, false);
            }
        } else if (fh3.D(bs7Var.d)) {
            Object Y12 = ye7.t1(i).Y1(Long.valueOf(bs7Var.d));
            if (Y12 != null) {
                d(Y12, charSequence, M0, z);
            }
        } else {
            Object N0 = ye7.t1(i).N0(Long.valueOf(-bs7Var.d));
            if (N0 != null) {
                d(N0, charSequence, M0, z);
            }
        }
    }

    public final void g(int i, ebc ebcVar, boolean z) {
        CharSequence M0;
        CharSequence M02;
        long j = ebcVar.y;
        if (j > 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            String p = nec.p(Y1);
            if (Y1 != null) {
                if (!TextUtils.isEmpty(p)) {
                    M02 = b10.i("@", p);
                } else if (Y1.bot) {
                    M02 = nd6.M0(2131753117, null);
                } else if (Y1.contact) {
                    M02 = nd6.M0(2131750725, null);
                } else {
                    M02 = nd6.M0(2131750652, null);
                }
                d(Y1, null, M02, z);
                return;
            }
            return;
        }
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
        if (N0 != null) {
            if (N0.participants_count != 0) {
                boolean V = de2.V(N0);
                int i2 = N0.participants_count;
                if (V) {
                    M0 = nd6.H(',', "Subscribers", i2);
                } else {
                    M0 = nd6.H(',', "Members", i2);
                }
            } else if (!de2.t0(N0)) {
                if (de2.T(N0) && !N0.megagroup) {
                    M0 = nd6.M0(2131752267, null);
                } else {
                    M0 = nd6.M0(2131748363, null);
                }
            } else if (de2.T(N0) && !N0.megagroup) {
                M0 = nd6.M0(2131752256, null);
            } else {
                M0 = nd6.M0(2131748360, null);
            }
            d(N0, null, M0, z);
        }
    }

    public Object getCurrentObject() {
        return this.H;
    }

    public long getDialogId() {
        return this.V;
    }

    public CharSequence getName() {
        return this.b.getText();
    }

    public final void h(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i > 0) {
            i += hm.L(6.0f);
        }
        if (nd6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (nd6.a0) {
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

    public final void i(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xdc.i(int):void");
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
        op7.e().b(this, op7.l4);
        this.x.a();
        this.w.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override
    public void onDraw(Canvas canvas) {
        float L;
        int i;
        if (this.T) {
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(68.0f);
            }
            float f = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(68.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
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
            vh2 vh2Var = this.e;
            if (vh2Var != null && vh2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(vh2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        }
        StringBuilder sb = new StringBuilder();
        yoa yoaVar = this.b;
        if (yoaVar != null) {
            CharSequence text = yoaVar.getText();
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
        yoa yoaVar2 = this.c;
        if (yoaVar2 != null) {
            CharSequence text3 = yoaVar2.getText();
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
        if (this.a0) {
            f = 56.0f;
        } else {
            f = 58.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L(f) + (this.T ? 1 : 0), 1073741824));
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
        this.a0 = true;
        yoa yoaVar = this.b;
        yoaVar.setTextSize(15);
        boolean z = nd6.a0;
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
        yoaVar.setLayoutParams(dve.d(-1, 20.0f, i6, f, 10.0f, f2, 0.0f));
        yoa yoaVar2 = this.c;
        yoaVar2.setTextSize(13);
        boolean z2 = nd6.a0;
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
        yoaVar2.setLayoutParams(dve.d(-1, 20.0f, i7, f3, 32.0f, f7, 0.0f));
        int L = hm.L(22.0f);
        mc0 mc0Var = this.a;
        mc0Var.setRoundRadius(L);
        boolean z3 = nd6.a0;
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
        mc0Var.setLayoutParams(dve.d(44, 44.0f, i8, f4, 6.0f, f5, 0.0f));
        vh2 vh2Var = this.e;
        if (vh2Var != null) {
            boolean z4 = nd6.a0;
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
            vh2Var.setLayoutParams(dve.d(24, 24.0f, i9, f6, 32.0f, f8, 0.0f));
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
            s1f.a(this.y);
            this.y.setImageResource(2131231273);
            ImageView imageView3 = this.y;
            int i = brb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            wqb wqbVar = this.E;
            asb.s(imageView3, i, wqbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = brb.i6;
            int i3 = 5;
            asb.R(imageView4, brb.f0(brb.v0(i2, wqbVar), 5, -1), null, asb.M(i2), wqbVar);
            ImageView imageView5 = this.y;
            boolean z = nd6.a0;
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
            addView(imageView5, dve.d(30, 30.0f, i4, f, 0.0f, f2, 0.0f));
        }
        this.y.setOnClickListener(onClickListener);
    }

    public void setCurrentId(int i) {
        this.K = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.b.setTypeface(typeface);
    }

    public void setQuery(String str) {
        this.M = str;
        i(0);
    }

    public void setSelfAsSavedMessages(boolean z) {
        this.L = z;
    }

    @Override
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            wqb wqbVar = this.E;
            if (!this.b0) {
                this.R = brb.v0(brb.y6, wqbVar);
                this.S = brb.v0(brb.Zl, wqbVar);
            }
            yoa yoaVar = this.c;
            if (yoaVar != null) {
                int textColor = yoaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    yoaVar.setTextColor(this.S);
                } else if (textColor == i) {
                    yoaVar.setTextColor(this.R);
                }
            }
            mc0 mc0Var = this.a;
            if (mc0Var != null) {
                mc0Var.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public xdc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
