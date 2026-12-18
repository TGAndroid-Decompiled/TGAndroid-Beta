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
public class wtc extends FrameLayout implements r18, c6c {
    public final f6c H;
    public final ld0 I;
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
    public final gd0 a;
    public final ya2 a0;
    public final t3b b;
    public long b0;
    public final t3b c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final ck2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final pm w;
    public final pm x;
    public ImageView y;

    public wtc(int i, int i2, f6c f6cVar, Context context, boolean z, boolean z2) {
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
        this.T = ztc.w0;
        this.a0 = new ya2(this);
        this.H = f6cVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            nk4.w(textView, j6c.Bi, f6cVar, 1, 14.0f);
            textView.setBackground(b6c.f(j6c.xi, 14.0f));
            textView.setText(on6.M0(2131754479, null));
            textView.setPadding(cm.M(17.0f), 0, cm.M(17.0f), 0);
            boolean z3 = on6.a0;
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
            addView(textView, zdf.d(-2, 28.0f, i20, f13, 15.0f, f14, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + cm.M(48.0f)) / cm.p);
        } else {
            i3 = 0;
        }
        this.U = j6c.u0(j6c.s6, f6cVar);
        this.V = j6c.u0(j6c.Rl, f6cVar);
        this.I = new ld0((f6c) null);
        gd0 gd0Var = new gd0((byte) 10, context, this);
        this.a = gd0Var;
        gd0Var.setRoundRadius(cm.M(24.0f));
        boolean z4 = on6.a0;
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
        addView(gd0Var, zdf.d(46, 46.0f, i21, f, 6.0f, f2, 0.0f));
        setClipChildren(false);
        t3b t3bVar = new t3b(context);
        this.b = t3bVar;
        m7c.W(t3bVar, j6c.A6, f6cVar);
        t3bVar.setTypeface(cm.o());
        t3bVar.setTextSize(16);
        if (on6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        t3bVar.setGravity(i5 | 48);
        boolean z5 = on6.a0;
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
        addView(t3bVar, zdf.d(-1, 20.0f, i22, f15, 10.0f, i8, 0.0f));
        this.w = new pm(cm.M(20.0f), t3bVar);
        this.x = new pm(cm.M(20.0f), t3bVar);
        t3b t3bVar2 = new t3b(context);
        this.c = t3bVar2;
        t3bVar2.setTextSize(15);
        if (on6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        t3bVar2.setGravity(i9 | 48);
        boolean z6 = on6.a0;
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
        addView(t3bVar2, zdf.d(-1, 20.0f, i23, f16, 32.0f, i12, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i24 = j6c.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i24, f6cVar, mode);
        imageView.setVisibility(8);
        boolean z7 = on6.a0;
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
        addView(imageView, zdf.d(-2, -2.0f, i25, f3, 0.0f, f4, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = on6.a0;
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
            addView(checkBoxSquare, zdf.d(18, 18.0f, i26, f11, 0.0f, f12, 0.0f));
        } else if (i2 == 1) {
            ck2 ck2Var = new ck2(21, f6cVar, context);
            this.e = ck2Var;
            ck2Var.setDrawUnchecked(false);
            ck2Var.setDrawBackgroundAsArc(3);
            ck2Var.b(-1, j6c.X5, j6c.e7);
            boolean z9 = on6.a0;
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
            addView(ck2Var, zdf.d(24, 24.0f, i27, f7, 36.0f, f8, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131230862);
            m7c.s(imageView2, j6c.xi, f6cVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = on6.a0;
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
            addView(imageView2, zdf.d(24, 24.0f, i28, f5, 0.0f, f6, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            nkf.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            m7c.X(textView2, j6c.di, f6cVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = on6.a0;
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
            addView(textView2, zdf.d(-2, -2.0f, i29, f9, 10.0f, f10, 0.0f));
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
            i = j6c.mi;
        } else if (z) {
            i = j6c.li;
        } else if (z3 && TextUtils.isEmpty(str)) {
            i = j6c.xi;
        } else {
            i = j6c.Wd;
        }
        f6c f6cVar = this.H;
        int u0 = j6c.u0(i, f6cVar);
        m7c.X(textView, i, f6cVar);
        if (!z && !z2) {
            if (z3 && TextUtils.isEmpty(str)) {
                textView.setText(on6.M0(2131754375, null));
                textView.setPadding(cm.M(6.0f), cm.M(0.66f), cm.M(6.0f), cm.M(1.0f));
                textView.setTranslationX(cm.M(6.0f));
                w2a V = j6c.V(j6c.p1(0.12f, u0), cm.M(32.0f), cm.M(32.0f));
                i7c K = m7c.K(0.12f, i);
                textView.setBackground(V);
                m7c.j(textView, V, null, K, f6cVar);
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
            textView.setPadding(cm.M(6.0f), cm.M(0.66f), cm.M(6.0f), cm.M(1.0f));
            textView.setTranslationX(cm.M(6.0f));
            ShapeDrawable Y = j6c.Y(cm.M(32.0f), j6c.p1(0.12f, u0));
            i7c K2 = m7c.K(0.12f, i);
            textView.setBackground(Y);
            m7c.j(textView, Y, K2, null, f6cVar);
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
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.Rl));
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.e7));
        hashSet.add(Integer.valueOf(j6c.mi));
        hashSet.add(Integer.valueOf(j6c.li));
        hashSet.add(Integer.valueOf(j6c.Wd));
    }

    public final void b(int i, int i2) {
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        gd0 gd0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gd0Var.getLayoutParams();
        float f6 = 0.0f;
        if (on6.a0) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        layoutParams.leftMargin = cm.M(f);
        if (on6.a0) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        layoutParams.rightMargin = cm.M(f2);
        gd0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = on6.a0;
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
        layoutParams2.leftMargin = cm.M(i3);
        if (on6.a0) {
            f3 = i + 64 + i2;
        } else {
            if (checkBoxSquare != null) {
                i5 = 18;
            }
            f3 = i5 + 28;
        }
        layoutParams2.rightMargin = cm.M(f3);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        float f7 = 28.0f;
        if (on6.a0) {
            f4 = 28.0f;
        } else {
            f4 = i + 64 + i2;
        }
        layoutParams3.leftMargin = cm.M(f4);
        if (on6.a0) {
            f7 = i + 64 + i2;
        }
        layoutParams3.rightMargin = cm.M(f7);
        ck2 ck2Var = this.e;
        if (ck2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ck2Var.getLayoutParams();
            if (on6.a0) {
                f5 = 0.0f;
            } else {
                f5 = i + 32 + i2;
            }
            layoutParams4.leftMargin = cm.M(f5);
            if (on6.a0) {
                f6 = i + 32 + i2;
            }
            layoutParams4.rightMargin = cm.M(f6);
        }
    }

    public final void c(boolean z, boolean z2) {
        int i = 0;
        ck2 ck2Var = this.e;
        if (ck2Var != null) {
            if (ck2Var.getVisibility() != 0) {
                ck2Var.setVisibility(0);
            }
            ck2Var.a(z, z2);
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
        t3b t3bVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            t3bVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && t3bVar != null) {
            try {
                charSequence = m14.m(charSequence, t3bVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            this.b.invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            rw3.a(canvas, j6c.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(g48 g48Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = g48Var.e;
        int i = this.T;
        if (z2) {
            if (g48Var.c <= 0) {
                if (g48Var.f) {
                    M0 = on6.M0(2131747646, null);
                } else {
                    M0 = on6.M0(2131747647, null);
                }
            } else {
                M0 = on6.M0(2131747651, null);
            }
        } else {
            boolean z3 = g48Var.b;
            int i2 = g48Var.c;
            int i3 = g48Var.a;
            int i4 = 2131747462;
            if (i2 == 3 && i3 != Integer.MAX_VALUE) {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime <= 0) {
                    if (z3) {
                        M0 = on6.M0(2131747524, null);
                    } else {
                        M0 = on6.M0(2131747462, null);
                    }
                } else if (currentTime < 3600) {
                    M0 = on6.a0("WillUnmuteIn", null, 2131742284, on6.G(currentTime / 60, "Minutes", new Object[0]));
                } else if (currentTime < 86400) {
                    M0 = on6.a0("WillUnmuteIn", null, 2131742284, on6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else if (currentTime < 31536000) {
                    M0 = on6.a0("WillUnmuteIn", null, 2131742284, on6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                } else {
                    M0 = null;
                }
            } else {
                if (i2 == 0 || i2 == 1) {
                    if (z3) {
                        M0 = on6.M0(2131747524, null);
                    }
                } else {
                    i4 = 2131747507;
                }
                M0 = on6.M0(i4, null);
            }
            if (M0 == null) {
                M0 = on6.M0(2131747500, null);
            }
            if (g48Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (gl3.B(g48Var.d)) {
            TLRPC.EncryptedChat a1 = ep7.s1(i).a1(Integer.valueOf((int) (g48Var.d & 4294967295L)));
            if (a1 != null && (X1 = ep7.s1(i).X1(Long.valueOf(a1.user_id))) != null) {
                d(X1, charSequence, M0, false);
            }
        } else if (gl3.D(g48Var.d)) {
            Object X12 = ep7.s1(i).X1(Long.valueOf(g48Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
            }
        } else {
            Object M02 = ep7.s1(i).M0(Long.valueOf(-g48Var.d));
            if (M02 != null) {
                d(M02, charSequence, M0, z);
            }
        }
    }

    public final void g(int i, zqc zqcVar, boolean z) {
        CharSequence M0;
        CharSequence M02;
        long j = zqcVar.y;
        if (j > 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
            String p = muc.p(X1);
            if (X1 != null) {
                if (!TextUtils.isEmpty(p)) {
                    M02 = y40.i("@", p);
                } else if (X1.bot) {
                    M02 = on6.M0(2131753143, null);
                } else if (X1.contact) {
                    M02 = on6.M0(2131750751, null);
                } else {
                    M02 = on6.M0(2131750678, null);
                }
                d(X1, null, M02, z);
                return;
            }
            return;
        }
        TLRPC.Chat M03 = ep7.s1(i).M0(Long.valueOf(-j));
        if (M03 != null) {
            if (M03.participants_count != 0) {
                boolean V = dg2.V(M03);
                int i2 = M03.participants_count;
                if (V) {
                    M0 = on6.H(',', "Subscribers", i2);
                } else {
                    M0 = on6.H(',', "Members", i2);
                }
            } else if (!dg2.t0(M03)) {
                if (dg2.T(M03) && !M03.megagroup) {
                    M0 = on6.M0(2131752293, null);
                } else {
                    M0 = on6.M0(2131748323, null);
                }
            } else if (dg2.T(M03) && !M03.megagroup) {
                M0 = on6.M0(2131752282, null);
            } else {
                M0 = on6.M0(2131748320, null);
            }
            d(M03, null, M0, z);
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
            i += cm.M(6.0f);
        }
        if (on6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (on6.a0) {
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

    public void i(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtc.i(int):void");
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
        v18.e().b(this, v18.n4);
        this.x.a();
        this.w.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override
    public void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(68.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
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
            ck2 ck2Var = this.e;
            if (ck2Var != null && ck2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(ck2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        }
        StringBuilder sb = new StringBuilder();
        t3b t3bVar = this.b;
        if (t3bVar != null) {
            CharSequence text = t3bVar.getText();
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
        t3b t3bVar2 = this.c;
        if (t3bVar2 != null) {
            CharSequence text3 = t3bVar2.getText();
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cm.M(f) + (this.W ? 1 : 0), 1073741824));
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
        t3b t3bVar = this.b;
        t3bVar.setTextSize(15);
        boolean z = on6.a0;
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
        t3bVar.setLayoutParams(zdf.d(-1, 20.0f, i6, f, 10.0f, f2, 0.0f));
        t3b t3bVar2 = this.c;
        t3bVar2.setTextSize(13);
        boolean z2 = on6.a0;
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
        t3bVar2.setLayoutParams(zdf.d(-1, 20.0f, i7, f3, 32.0f, f7, 0.0f));
        int M = cm.M(22.0f);
        gd0 gd0Var = this.a;
        gd0Var.setRoundRadius(M);
        boolean z3 = on6.a0;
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
        gd0Var.setLayoutParams(zdf.d(44, 44.0f, i8, f4, 6.0f, f5, 0.0f));
        ck2 ck2Var = this.e;
        if (ck2Var != null) {
            boolean z4 = on6.a0;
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
            ck2Var.setLayoutParams(zdf.d(24, 24.0f, i9, f6, 32.0f, f8, 0.0f));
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
            nkf.a(this.y);
            this.y.setImageResource(2131231277);
            ImageView imageView3 = this.y;
            int i = j6c.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            f6c f6cVar = this.H;
            m7c.s(imageView3, i, f6cVar, mode);
            ImageView imageView4 = this.y;
            int i2 = j6c.c6;
            int i3 = 5;
            m7c.R(imageView4, j6c.c0(j6c.u0(i2, f6cVar), 5, -1), null, m7c.M(i2), f6cVar);
            ImageView imageView5 = this.y;
            boolean z = on6.a0;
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
            addView(imageView5, zdf.d(30, 30.0f, i4, f, 0.0f, f2, 0.0f));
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
            f6c f6cVar = this.H;
            if (!this.e0) {
                this.U = j6c.u0(j6c.s6, f6cVar);
                this.V = j6c.u0(j6c.Rl, f6cVar);
            }
            t3b t3bVar = this.c;
            if (t3bVar != null) {
                int textColor = t3bVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    t3bVar.setTextColor(this.V);
                } else if (textColor == i) {
                    t3bVar.setTextColor(this.U);
                }
            }
            gd0 gd0Var = this.a;
            if (gd0Var != null) {
                gd0Var.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public wtc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
