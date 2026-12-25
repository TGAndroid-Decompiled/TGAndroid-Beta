package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class zwa extends FrameLayout implements w6c, ex3 {
    public final int H;
    public qh7 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final vi9 O;
    public final z6c P;
    public nt4 Q;
    public long R;
    public boolean S;
    public float T;
    public boolean U;
    public float V;
    public final ImageView a;
    public final ge0 b;
    public final TextView c;
    public final TextView d;
    public final bo e;
    public final yi9 f;
    public final rh6 h;
    public final dl2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    public zwa(int i, z6c z6cVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        int i4;
        float f5;
        float f6;
        int i5;
        float f7;
        int i6;
        float f8;
        float f9;
        int i7;
        float f10;
        float f11;
        int i8;
        int i9;
        float f12;
        float f13;
        int i10;
        float f14;
        float f15;
        int i11;
        int i12;
        float f16;
        float f17;
        int i13;
        float f18;
        float f19;
        int i14;
        float f20;
        float f21;
        int i15;
        float f22;
        float f23;
        int i16;
        float f24;
        float f25;
        int i17;
        float f26;
        float f27;
        int i18;
        float f28;
        float f29;
        int i19;
        float f30;
        float f31;
        int i20;
        float f32;
        float f33;
        int i21;
        float f34;
        float f35;
        this.w = true;
        int i22 = yuc.w0;
        this.y = i22;
        this.V = 1.0f;
        this.P = z6cVar;
        this.L = i;
        this.H = gx3.q(i22).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = uo6.a0;
        if (i == 1) {
            if (z) {
                i21 = 5;
            } else {
                i21 = 3;
            }
            int i23 = i21 | 48;
            if (z) {
                f34 = 0.0f;
            } else {
                f34 = 15.0f;
            }
            if (z) {
                f35 = 15.0f;
            } else {
                f35 = 0.0f;
            }
            addView(imageView, eff.d(42, 42.0f, i23, f34, 12.0f, f35, 0.0f));
        } else {
            if (z) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            int i24 = i2 | 48;
            if (z) {
                f = 0.0f;
            } else {
                f = 12.0f;
            }
            if (z) {
                f2 = 12.0f;
            } else {
                f2 = 0.0f;
            }
            addView(imageView, eff.d(40, 40.0f, i24, f, 8.0f, f2, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        pl4.w(textView, d7c.kj, z6cVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = uo6.a0;
        if (i == 1) {
            if (z2) {
                i20 = 5;
            } else {
                i20 = 3;
            }
            int i25 = i20 | 48;
            if (z2) {
                f32 = 0.0f;
            } else {
                f32 = 20.0f;
            }
            if (z2) {
                f33 = 20.0f;
            } else {
                f33 = 0.0f;
            }
            addView(textView, eff.d(32, -2.0f, i25, f32, 28.0f, f33, 0.0f));
        } else {
            if (z2) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            int i26 = i3 | 48;
            if (z2) {
                f3 = 0.0f;
            } else {
                f3 = 16.0f;
            }
            if (z2) {
                f4 = 16.0f;
            } else {
                f4 = 0.0f;
            }
            addView(textView, eff.d(32, -2.0f, i26, f3, 22.0f, f4, 0.0f));
        }
        ge0 ge0Var = new ge0((byte) 9, context, this);
        this.b = ge0Var;
        ge0Var.setRoundRadius(cn.M(4.0f));
        boolean z3 = uo6.a0;
        if (i == 1) {
            if (z3) {
                i19 = 5;
            } else {
                i19 = 3;
            }
            int i27 = i19 | 48;
            if (z3) {
                f30 = 0.0f;
            } else {
                f30 = 16.0f;
            }
            if (z3) {
                f31 = 16.0f;
            } else {
                f31 = 0.0f;
            }
            addView(ge0Var, eff.d(42, 42.0f, i27, f30, 12.0f, f31, 0.0f));
        } else {
            if (z3) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i28 = i4 | 48;
            if (z3) {
                f5 = 0.0f;
            } else {
                f5 = 12.0f;
            }
            if (z3) {
                f6 = 12.0f;
            } else {
                f6 = 0.0f;
            }
            addView(ge0Var, eff.d(40, 40.0f, i28, f5, 8.0f, f6, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i29 = d7c.A6;
        pl4.w(textView2, i29, z6cVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        if (uo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView2.setGravity(i5 | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = uo6.a0;
            if (z4) {
                i18 = 5;
            } else {
                i18 = 3;
            }
            int i30 = i18 | 48;
            if (z4) {
                f28 = 8.0f;
            } else {
                f28 = 72.0f;
            }
            if (z4) {
                f29 = 72.0f;
            } else {
                f29 = 8.0f;
            }
            addView(textView2, eff.d(-1, -2.0f, i30, f28, 9.0f, f29, 0.0f));
            f7 = 14.0f;
        } else if (i == 2) {
            LinearLayout j = hd9.j(context, 0);
            boolean z5 = uo6.a0;
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i31 = i7 | 48;
            if (z5) {
                f10 = 16.0f;
            } else {
                f10 = 72.0f;
            }
            if (z5) {
                f11 = 72.0f;
            } else {
                f11 = 16.0f;
            }
            addView(j, eff.d(-1, -2.0f, i31, f10, 5.0f, f11, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            f8c.X(textView3, d7c.u6, z6cVar);
            textView3.setTextSize(1, 14.0f);
            f7 = 14.0f;
            if (!uo6.a0) {
                j.addView(textView2, eff.l(1.0f, -2, -2));
                j.addView(textView3, eff.m(0.0f, -2, -2, 4, 0, 0));
            } else {
                j.addView(textView3, eff.l(0.0f, -2, -2));
                j.addView(textView2, eff.m(1.0f, -2, -2, 0, 4, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            f8c.X(textView4, i29, z6cVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            if (uo6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            textView4.setGravity(i8 | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = uo6.a0;
            if (z6) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i32 = i9 | 48;
            if (z6) {
                f12 = 8.0f;
            } else {
                f12 = 72.0f;
            }
            if (z6) {
                f13 = 72.0f;
            } else {
                f13 = 8.0f;
            }
            addView(textView4, eff.d(-1, -2.0f, i32, f12, 30.0f, f13, 0.0f));
            textView4.setVisibility(8);
        } else {
            f7 = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = uo6.a0;
            if (z7) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            int i33 = i6 | 48;
            if (z7) {
                f8 = 8.0f;
            } else {
                f8 = 72.0f;
            }
            if (z7) {
                f9 = 72.0f;
            } else {
                f9 = 8.0f;
            }
            addView(textView2, eff.d(-1, -2.0f, i33, f8, 5.0f, f9, 0.0f));
        }
        vi9 vi9Var = new vi9(2131624003, cn.M(f7), cn.M(f7), true, null);
        this.O = vi9Var;
        ?? imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setAnimation(vi9Var);
        imageView2.setVisibility(4);
        int i34 = d7c.ri;
        f8c.s(imageView2, i34, z6cVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = uo6.a0;
        if (i == 1) {
            if (z8) {
                i17 = 5;
            } else {
                i17 = 3;
            }
            int i35 = i17 | 48;
            if (z8) {
                f26 = 8.0f;
            } else {
                f26 = 70.0f;
            }
            if (z8) {
                f27 = 72.0f;
            } else {
                f27 = 8.0f;
            }
            addView((View) imageView2, eff.d(14, 14.0f, i35, f26, 37.0f, f27, 0.0f));
        } else {
            if (z8) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            int i36 = i10 | 48;
            if (z8) {
                f14 = 8.0f;
            } else {
                f14 = 70.0f;
            }
            if (z8) {
                f15 = 72.0f;
            } else {
                f15 = 8.0f;
            }
            addView((View) imageView2, eff.d(14, 14.0f, i36, f14, 33.0f, f15, 0.0f));
        }
        bo boVar = new bo(context);
        this.e = boVar;
        f8c.X(boVar, d7c.u6, z6cVar);
        boVar.setLines(1);
        boVar.setMaxLines(1);
        boVar.setSingleLine(true);
        boVar.setEllipsize(truncateAt);
        if (uo6.a0) {
            i11 = 5;
        } else {
            i11 = 3;
        }
        boVar.setGravity(i11 | 16);
        v28.i(boVar);
        if (i == 1) {
            boVar.setTextSize(1, 13.0f);
            boolean z9 = uo6.a0;
            if (z9) {
                i16 = 5;
            } else {
                i16 = 3;
            }
            int i37 = i16 | 48;
            if (z9) {
                f24 = 8.0f;
            } else {
                f24 = 72.0f;
            }
            if (z9) {
                f25 = 72.0f;
            } else {
                f25 = 8.0f;
            }
            addView(boVar, eff.d(-1, -2.0f, i37, f24, 34.0f, f25, 0.0f));
        } else {
            boVar.setTextSize(1, 13.0f);
            boolean z10 = uo6.a0;
            if (z10) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            int i38 = i12 | 48;
            if (z10) {
                f16 = 8.0f;
            } else {
                f16 = 72.0f;
            }
            if (z10) {
                f17 = 72.0f;
            } else {
                f17 = 8.0f;
            }
            addView(boVar, eff.d(-1, -2.0f, i38, f16, 30.0f, f17, 0.0f));
        }
        rh6 rh6Var = new rh6(context);
        this.h = rh6Var;
        rh6Var.setProgressColor(d7c.u0(i34, z6cVar));
        boolean z11 = uo6.a0;
        if (z11) {
            i13 = 5;
        } else {
            i13 = 3;
        }
        int i39 = i13 | 48;
        if (z11) {
            f18 = 0.0f;
        } else {
            f18 = 72.0f;
        }
        if (z11) {
            f19 = 72.0f;
        } else {
            f19 = 0.0f;
        }
        addView(rh6Var, eff.d(-1, 2.0f, i39, f18, 54.0f, f19, 0.0f));
        dl2 dl2Var = new dl2(21, z6cVar, context);
        this.n = dl2Var;
        dl2Var.setVisibility(4);
        dl2Var.b(-1, d7c.X5, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(2);
        boolean z12 = uo6.a0;
        if (i == 1) {
            if (z12) {
                i15 = 5;
            } else {
                i15 = 3;
            }
            int i40 = i15 | 48;
            if (z12) {
                f22 = 0.0f;
            } else {
                f22 = 38.0f;
            }
            if (z12) {
                f23 = 38.0f;
            } else {
                f23 = 0.0f;
            }
            addView(dl2Var, eff.d(24, 24.0f, i40, f22, 36.0f, f23, 0.0f));
        } else {
            if (z12) {
                i14 = 5;
            } else {
                i14 = 3;
            }
            int i41 = i14 | 48;
            if (z12) {
                f20 = 0.0f;
            } else {
                f20 = 33.0f;
            }
            if (z12) {
                f21 = 33.0f;
            } else {
                f21 = 0.0f;
            }
            addView(dl2Var, eff.d(24, 24.0f, i41, f20, 28.0f, f21, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new iw3(), 0, 1, 0);
        }
    }

    @Override
    public final void G(boolean z) {
        f(true);
        this.R = 0L;
        e();
    }

    @Override
    public final void S(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.R = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(cn.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, d7c.V0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        dl2 dl2Var = this.n;
        if (dl2Var.getVisibility() != 0) {
            dl2Var.setVisibility(0);
        }
        dl2Var.a(z, z2);
    }

    public final void c(qh7 qh7Var, boolean z) {
        boolean z2;
        String str;
        String str2;
        String str3;
        int i;
        boolean z3;
        boolean z4;
        String str4;
        String str5;
        String str6;
        qh7 qh7Var2 = this.I;
        if (qh7Var2 != null && qh7Var != null && qh7Var2.i1() != qh7Var.i1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = z;
        this.I = qh7Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        TLRPC.Document I0 = qh7Var.I0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        String str7 = "";
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        ge0 ge0Var = this.b;
        if (I0 != null) {
            if (qh7Var.U3()) {
                str = null;
                for (int i2 = 0; i2 < I0.attributes.size(); i2++) {
                    TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str5 = documentAttribute.performer) != null && str5.length() != 0) || ((str6 = documentAttribute.title) != null && str6.length() != 0))) {
                        str = qh7Var.A1(true) + " - " + qh7Var.C1(true);
                    }
                }
            } else {
                str = null;
            }
            if (!qh7.X4(qh7Var.k) && !(qh7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) && !qh7.E3(I0, false)) {
                str2 = mk4.D(I0);
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2) && (str4 = I0.mime_type) != null) {
                if (str4.startsWith("video")) {
                    if (qh7.E3(I0, false)) {
                        str2 = uo6.M0(2131753924, null);
                    } else {
                        str2 = uo6.M0(2131753886, null);
                    }
                } else if (I0.mime_type.startsWith("image")) {
                    if (qh7.E3(I0, false)) {
                        str2 = uo6.M0(2131753924, null);
                    } else {
                        str2 = uo6.M0(2131753901, null);
                    }
                } else if (I0.mime_type.startsWith("audio")) {
                    str2 = uo6.M0(2131753935, null);
                } else {
                    str2 = uo6.M0(2131753928, null);
                }
            }
            if (str == null) {
                str3 = str2;
            } else {
                str3 = str;
            }
            ArrayList arrayList = qh7Var.b2;
            z6c z6cVar = this.P;
            CharSequence z1 = cn.z1(str3, arrayList, z6cVar);
            if (z1 != null) {
                textView.setText(z1);
            } else {
                textView.setText(str3);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(cn.p1(str2, false));
            int lastIndexOf = str2.lastIndexOf(46);
            if (lastIndexOf != -1) {
                str7 = str2.substring(lastIndexOf + 1).toLowerCase();
            }
            textView3.setText(str7);
            TLRPC.PhotoSize y = mk4.y(I0.thumbs, 320, false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(I0.thumbs, 40, false, null, false);
            if (y2 == y) {
                y = null;
            }
            if (!(y2 instanceof TLRPC.TL_photoSizeEmpty) && y2 != null) {
                ImageReceiver imageReceiver = ge0Var.getImageReceiver();
                if (y == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                imageReceiver.J0 = z3;
                ImageReceiver imageReceiver2 = ge0Var.getImageReceiver();
                if (y == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                imageReceiver2.K0 = z4;
                ge0Var.setVisibility(0);
                if (qh7Var.I1 != null) {
                    ge0Var.l(tz5.c(y, I0), "40_40", null, null, qh7Var.I1, null, 1, qh7Var);
                } else {
                    ge0Var.h(1, 0L, tz5.c(y, I0), tz5.c(y2, I0), qh7Var, "40_40", "40_40_b", null);
                }
            } else {
                ge0Var.setVisibility(4);
                ge0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            }
            e();
            if (qh7Var.A2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence z12 = cn.z1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.b2, z6cVar);
                this.N = z12;
                if (textView2 != null) {
                    if (z12 == null) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    textView2.setVisibility(i);
                }
            } else if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            textView.setText("");
            textView3.setText("");
            this.e.setText("");
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            textView3.setAlpha(1.0f);
            imageView.setAlpha(1.0f);
            ge0Var.setVisibility(4);
            ge0Var.setImageBitmap(null);
            this.N = null;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        setWillNotDraw(!this.x);
        this.h.a(false, 0.0f);
        f(z2);
    }

    public final void d(String str, String str2, String str3, String str4, int i, boolean z) {
        int i2;
        int i3;
        this.c.setText(str);
        this.e.setText(str2);
        TextView textView = this.d;
        if (str3 != null) {
            textView.setVisibility(0);
            textView.setText(str3.toLowerCase());
        } else {
            textView.setVisibility(4);
        }
        this.x = z;
        ImageView imageView = this.a;
        if (i == 0) {
            imageView.setImageResource(cn.p1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.L;
        ge0 ge0Var = this.b;
        if (str4 == null) {
            if (i != 0) {
                qr2 K = d7c.K(cn.M(42.0f), i);
                if (i == 2131231080) {
                    i2 = d7c.ha;
                    i3 = d7c.ca;
                } else if (i == 2131231077) {
                    i2 = d7c.fa;
                    i3 = d7c.ca;
                } else if (i == 2131231079) {
                    i2 = d7c.ea;
                    i3 = d7c.ca;
                } else if (i == 2131231078) {
                    i2 = d7c.da;
                    i3 = d7c.ca;
                } else {
                    i2 = d7c.jj;
                    i3 = d7c.ij;
                }
                z6c z6cVar = this.P;
                d7c.A1(K, d7c.u0(i2, z6cVar), false);
                d7c.A1(K, d7c.u0(i3, z6cVar), true);
                ge0Var.setImageDrawable(K);
            } else {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    ge0Var.setImageBitmap(null);
                    ge0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
        } else if (b != 3) {
            ge0Var.p(str4, "42_42", null);
        }
        ge0Var.setVisibility(0);
        setWillNotDraw(!this.x);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.V != 1.0f && this.Q != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.V) * 255.0f), 31);
            this.Q.setViewType(3);
            this.Q.updateColors();
            this.Q.f();
            this.Q.draw(canvas);
            canvas.restore();
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.V * 255.0f), 31);
            super.dispatchDraw(canvas);
            a(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
            a(canvas);
        }
        boolean z = this.S;
        float f = this.T;
        if (!z) {
            if (f != 0.0f) {
                if (f != 0.0f) {
                    this.T = f - 0.10666667f;
                    invalidate();
                }
            } else {
                return;
            }
        } else if (f != 1.0f) {
            this.T = f + 0.10666667f;
            invalidate();
        }
        this.T = Utilities.i(this.T, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - cn.M(12.0f)) - d7c.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - d7c.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (d7c.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (d7c.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = d7c.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, d7c.W0.getIntrinsicHeight() + measuredHeight);
        d7c.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String n;
        qh7 qh7Var = this.I;
        if (qh7Var != null && qh7Var.I0() != null) {
            qh7 qh7Var2 = this.I;
            long j = qh7Var2.k.date * 1000;
            long j2 = this.R;
            if (j2 == 0) {
                n = cn.j0(qh7Var2.I0().size, false, false);
            } else {
                Locale locale = Locale.ENGLISH;
                n = jz6.n(cn.j0(j2, false, false), " / ", cn.j0(this.I.I0().size, false, false));
            }
            byte b = this.L;
            bo boVar = this.e;
            if (b == 2) {
                boVar.setText(new SpannableStringBuilder().append((CharSequence) n).append(' ').append((CharSequence) this.M).append(' ').append(vp4.c(this.I, true, 2, boVar.getPaint())));
                this.r.setText(uo6.e1(this.I.k.date));
                return;
            }
            String a0 = uo6.a0("formatDateAtTime", null, 2131742129, uo6.D0().B0().format(new Date(j)), uo6.D0().o0().format(new Date(j)));
            boVar.setText(n + ", " + a0);
        }
    }

    public final void f(boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) k93.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        qh7 qh7Var = this.I;
        float f4 = 72.0f;
        int i2 = this.y;
        rh6 rh6Var = this.h;
        yi9 yi9Var = this.f;
        float f5 = 8.0f;
        bo boVar = this.e;
        if (qh7Var != null && qh7Var.k.media != null) {
            this.K = false;
            if (!qh7Var.y0 && !qh7Var.z0 && this.w) {
                String t = mk4.t(null, qh7Var.I0());
                gx3.q(i2).a(t, this.I, this);
                this.J = mk4.I(i2).V(t);
                yi9Var.setVisibility(0);
                int i3 = 15;
                if (this.J) {
                    i = 15;
                } else {
                    i = 0;
                }
                vi9 vi9Var = this.O;
                vi9Var.L(i);
                vi9Var.h = true;
                if (z) {
                    yi9Var.d();
                } else {
                    if (!this.J) {
                        i3 = 0;
                    }
                    vi9Var.I(i3);
                    yi9Var.invalidate();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) boVar.getLayoutParams();
                if (layoutParams != null) {
                    if (uo6.a0) {
                        f3 = 8.0f;
                    } else {
                        f3 = 86.0f;
                    }
                    layoutParams.leftMargin = cn.M(f3);
                    if (uo6.a0) {
                        f5 = 86.0f;
                    }
                    layoutParams.rightMargin = cn.M(f5);
                    boVar.requestLayout();
                }
                if (this.J) {
                    rh6Var.setVisibility(0);
                    Float s = sz5.z().s(t);
                    if (s == null) {
                        s = Float.valueOf(0.0f);
                    }
                    rh6Var.a(false, s.floatValue());
                    return;
                }
                rh6Var.setVisibility(4);
                return;
            }
            yi9Var.setVisibility(4);
            rh6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) boVar.getLayoutParams();
            if (layoutParams2 != null) {
                if (uo6.a0) {
                    f2 = 8.0f;
                } else {
                    f2 = 72.0f;
                }
                layoutParams2.leftMargin = cn.M(f2);
                if (!uo6.a0) {
                    f4 = 8.0f;
                }
                layoutParams2.rightMargin = cn.M(f4);
                boVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            gx3.q(i2).v(this);
            return;
        }
        this.J = false;
        this.K = true;
        rh6Var.setVisibility(4);
        rh6Var.a(false, 0.0f);
        yi9Var.setVisibility(4);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) boVar.getLayoutParams();
        if (layoutParams3 != null) {
            if (uo6.a0) {
                f = 8.0f;
            } else {
                f = 72.0f;
            }
            layoutParams3.leftMargin = cn.M(f);
            if (!uo6.a0) {
                f4 = 8.0f;
            }
            layoutParams3.rightMargin = cn.M(f4);
            boVar.requestLayout();
        }
        gx3.q(i2).v(this);
    }

    public yg0 getImageView() {
        return this.b;
    }

    public qh7 getMessage() {
        return this.I;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public final void i(long j, long j2) {
        rh6 rh6Var = this.h;
        if (rh6Var.getVisibility() != 0) {
            f(true);
        }
        this.R = j;
        e();
        rh6Var.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h.getVisibility() == 0) {
            f(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx3.q(this.y).v(this);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        dl2 dl2Var = this.n;
        if (dl2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(dl2Var.a.q);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.L != 1) {
            TextView textView = this.c;
            int lineCount = textView.getLineCount();
            TextView textView2 = this.s;
            if (lineCount > 1 || (textView2 != null && textView2.getVisibility() == 0)) {
                int measuredHeight = textView.getMeasuredHeight() - cn.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = hd9.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                bo boVar = this.e;
                boVar.layout(boVar.getLeft(), boVar.getTop() + measuredHeight, boVar.getRight(), boVar.getBottom() + measuredHeight);
                yi9 yi9Var = this.f;
                yi9Var.layout(yi9Var.getLeft(), yi9Var.getTop() + measuredHeight, yi9Var.getRight(), yi9Var.getBottom() + measuredHeight);
                rh6 rh6Var = this.h;
                rh6Var.layout(rh6Var.getLeft(), (getMeasuredHeight() - rh6Var.getMeasuredHeight()) - (this.x ? 1 : 0), rh6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.L;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + (this.x ? 1 : 0), 1073741824));
        } else if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
            int measuredHeight = this.c.getMeasuredHeight() + cn.M(34.0f) + (this.x ? 1 : 0);
            if (this.N != null && (textView = this.s) != null && this.I.A2()) {
                this.U = true;
                textView.setText(cn.R(this.N, (String) this.I.b2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
                this.U = false;
                measuredHeight = hd9.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawDownloadIcon(boolean z) {
        this.w = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.V != f) {
            this.V = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(nt4 nt4Var) {
        this.Q = nt4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        ge0 ge0Var = this.b;
        if (endsWith) {
            ge0Var.p("vthumb://0:".concat(str), null, null);
            ge0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            ge0Var.setVisibility(8);
        } else {
            ge0Var.p("thumb://0:".concat(str), null, null);
            ge0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(l17 l17Var) {
        String str;
        String str2 = l17Var.c;
        int i = l17Var.C;
        ge0 ge0Var = this.b;
        if (str2 != null) {
            ge0Var.p(str2, null, d7c.L4);
            str = l17Var.c;
        } else if (l17Var.I != null) {
            if (l17Var.b) {
                ge0Var.r();
                ge0Var.p("vthumb://" + i + ":" + l17Var.I, null, d7c.L4);
            } else {
                ge0Var.s(l17Var.J, l17Var.K, true);
                ge0Var.p("thumb://" + i + ":" + l17Var.I, null, d7c.L4);
            }
            str = l17Var.I;
        } else {
            ge0Var.setImageDrawable(d7c.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        mk4.F(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (l17Var.F != 0 && l17Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            int i2 = l17Var.F;
            int i3 = l17Var.G;
            sb.append(i2 + "x" + i3);
        }
        if (l17Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(cn.h0(l17Var.E, false, false));
        }
        if (l17Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(cn.j0(l17Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(uo6.D0().y0().format(l17Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setProgressColor(d7c.u0(d7c.ri, this.P));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
