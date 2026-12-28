package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.IntEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import android.text.style.URLSpan;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class l extends kp5 implements uv7 {
    public static Paint A1;
    public static Paint B1;
    public static Paint C1;
    public static Paint D1;
    public static Paint E1;
    public static Paint G1;
    public static TextPaint l1;
    public static TextPaint m1;
    public static TextPaint n1;
    public static TextPaint o1;
    public static TextPaint p1;
    public static TextPaint q1;
    public static TextPaint r1;
    public static TextPaint s1;
    public static Paint t1;
    public static Paint u1;
    public static Paint v1;
    public static Paint w1;
    public static Paint x1;
    public static Paint y1;
    public static Paint z1;
    public final Paint A0;
    public final Paint B0;
    public final Paint C0;
    public boolean D0;
    public final Paint E0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout F0;
    public TextView G0;
    public Rect H0;
    public awf I0;
    public awf J0;
    public int K0;
    public int L0;
    public int M0;
    public final boolean N;
    public int N0;
    public final ay O;
    public boolean O0;
    public Activity P;
    public jx P0;
    public org.telegram.ui.ActionBar.e Q;
    public jx Q0;
    public final ArrayList R;
    public ev R0;
    public View S;
    public int S0;
    public FrameLayout T;
    public che T0;
    public TextureView U;
    public che U0;
    public ry V;
    public om8 V0;
    public WebChromeClient.CustomViewCallback W;
    public final cp W0;
    public WindowInsets X;
    public final ie[] X0;
    public boolean Y;
    public boolean Y0;
    public boolean Z;
    public z86 Z0;
    public boolean a0;
    public ll7 a1;
    public int b0;
    public int b1;
    public int c0;
    public ValueAnimator c1;
    public byte d0;
    public float d1;
    public Runnable e0;
    public final rm e1;
    public long f0;
    public final rm f1;
    public final DecelerateInterpolator g0;
    public final ArrayList h0;
    public WindowManager.LayoutParams i0;
    public ArticleViewer$WindowView j0;
    public a k0;
    public fv l0;
    public gb m0;
    public ju n0;
    public dz0 o0;
    public Paint p0;
    public Drawable q0;
    public Paint r0;
    public boolean s0;
    public float t0;
    public a6 u0;
    public ImageView v0;
    public ImageView w0;
    public vo x0;
    public k[] y0;
    public AnimatorSet z0;
    public static final HashSet g1 = new HashSet();
    public static volatile l h1 = null;
    public static final b i1 = new ep("innerTranslationX", (byte) 0);
    public static final TextPaint j1 = new TextPaint(1);
    public static final vx k1 = new vx();
    public static final WeakHashMap F1 = new WeakHashMap();

    public l(org.telegram.ui.ActionBar.e eVar) {
        this.R = new ArrayList();
        this.c0 = 1;
        this.g0 = new DecelerateInterpolator(1.5f);
        this.h0 = new ArrayList();
        this.A0 = new Paint();
        this.B0 = new Paint();
        this.C0 = new Paint();
        this.E0 = new Paint();
        this.O0 = false;
        this.P0 = null;
        this.Q0 = null;
        this.W0 = new cp(new int[]{yv7.r, yv7.s});
        this.X0 = new ie[2];
        this.b1 = -1;
        ju juVar = new ju(this, (byte) 1);
        h63 h63Var = h63.h;
        this.e1 = new rm(juVar, 320L, h63Var);
        this.f1 = new rm(new ju(this, (byte) 4), 320L, h63Var);
        this.N = true;
        this.O = new ay(this, eVar);
        W(eVar.getParentActivity(), eVar);
    }

    public static int A(TL_iv.RichText richText) {
        if (richText instanceof TL_iv.textFixed) {
            return A(richText.parentRichText) | 4;
        }
        if (richText instanceof TL_iv.textItalic) {
            return A(richText.parentRichText) | 2;
        }
        if (richText instanceof TL_iv.textBold) {
            return A(richText.parentRichText) | 1;
        }
        if (richText instanceof TL_iv.textUnderline) {
            return A(richText.parentRichText) | 16;
        }
        if (richText instanceof TL_iv.textStrike) {
            return A(richText.parentRichText) | 32;
        }
        if (richText instanceof TL_iv.textEmail) {
            return A(richText.parentRichText) | 8;
        }
        if (richText instanceof TL_iv.textPhone) {
            return A(richText.parentRichText) | 8;
        }
        if (richText instanceof TL_iv.textUrl) {
            int i = (((TL_iv.textUrl) richText).webpage_id > 0L ? 1 : (((TL_iv.textUrl) richText).webpage_id == 0L ? 0 : -1));
            TL_iv.RichText richText2 = richText.parentRichText;
            if (i != 0) {
                return A(richText2) | 512;
            }
            return A(richText2) | 8;
        } else if (richText instanceof TL_iv.textSubscript) {
            return A(richText.parentRichText) | 128;
        } else {
            if (richText instanceof TL_iv.textSuperscript) {
                return A(richText.parentRichText) | 256;
            }
            if (richText instanceof TL_iv.textMarked) {
                return A(richText.parentRichText) | 64;
            }
            if (richText != null) {
                return A(richText.parentRichText);
            }
            return 0;
        }
    }

    public static android.text.TextPaint B(defpackage.kp5 r21, org.telegram.tgnet.tl.TL_iv.RichText r22, org.telegram.tgnet.tl.TL_iv.RichText r23, org.telegram.tgnet.tl.TL_iv.PageBlock r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.l.B(kp5, org.telegram.tgnet.tl.TL_iv$RichText, org.telegram.tgnet.tl.TL_iv$RichText, org.telegram.tgnet.tl.TL_iv$PageBlock):android.text.TextPaint");
    }

    public static String C(TL_iv.RichText richText) {
        if (richText instanceof TL_iv.textFixed) {
            return C(((TL_iv.textFixed) richText).text);
        }
        if (richText instanceof TL_iv.textItalic) {
            return C(((TL_iv.textItalic) richText).text);
        }
        if (richText instanceof TL_iv.textBold) {
            return C(((TL_iv.textBold) richText).text);
        }
        if (richText instanceof TL_iv.textUnderline) {
            return C(((TL_iv.textUnderline) richText).text);
        }
        if (richText instanceof TL_iv.textStrike) {
            return C(((TL_iv.textStrike) richText).text);
        }
        if (richText instanceof TL_iv.textEmail) {
            return ((TL_iv.textEmail) richText).email;
        }
        if (richText instanceof TL_iv.textUrl) {
            return ((TL_iv.textUrl) richText).url;
        }
        if (richText instanceof TL_iv.textPhone) {
            return ((TL_iv.textPhone) richText).phone;
        }
        return null;
    }

    public static boolean F() {
        if (h1 != null) {
            return true;
        }
        return false;
    }

    public static boolean H(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6)) {
            return false;
        }
        return true;
    }

    public static boolean I(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof ey) && !(pageBlock instanceof gy)) {
            return false;
        }
        return true;
    }

    public static WindowInsets J(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            return WindowInsets.CONSUMED;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public static boolean M(cy cyVar) {
        boolean z;
        TL_iv.PageBlock w = w(cyVar.a);
        if (w instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                return true;
            }
        } else if (w instanceof cy) {
            cy cyVar2 = (cy) w;
            TL_iv.PageBlock w2 = w(cyVar2.b);
            if (w2 instanceof TL_iv.pageBlockDetails) {
                TL_iv.pageBlockDetails pageblockdetails2 = (TL_iv.pageBlockDetails) w2;
                if (!pageblockdetails2.open) {
                    pageblockdetails2.open = true;
                    z = true;
                    if (!M(cyVar2) || z) {
                        return true;
                    }
                }
            }
            z = false;
            if (!M(cyVar2)) {
            }
            return true;
        }
        return false;
    }

    public static void R(kp5 kp5Var) {
        if (kp5Var.b != null || kp5Var.f != null) {
            View view = kp5Var.f;
            kp5Var.c.e(true);
            kp5Var.b = null;
            kp5Var.d = null;
            kp5Var.f = null;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public static void c(String str, int i, FrameLayout frameLayout, ay ayVar, wie wieVar) {
        String r = hx0.r(str);
        long e = b6f.h(i).e();
        vfa.B(i).q0(tfa.a(e, r));
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        ?? tLObject = new TLObject();
        tL_message.peer_id = tLObject;
        tLObject.user_id = e;
        ?? tLObject2 = new TLObject();
        tL_message.from_id = tLObject2;
        tLObject2.user_id = e;
        tL_message.message = r;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
        tL_message.media = tL_messageMediaWebPage;
        tL_messageMediaWebPage.webpage = new j2d();
        j2d j2dVar = tL_message.media.webpage;
        j2dVar.url = r;
        j2dVar.display_url = r;
        yv7.f(i).k(yv7.J1, new xa7(i, tL_message, false, false));
        new u41(frameLayout, wieVar).Q(2131624202, 36, nm.S2(ki6.M0(2131742286, null), -1, 0, new tu(ayVar, e, (byte) 0), null)).k(true);
    }

    public static void e0(kp5 kp5Var) {
        TextPaint textPaint = r1;
        if (textPaint != null) {
            textPaint.setColor(aje.v0(null, aje.A6, false));
        }
        TextPaint textPaint2 = s1;
        if (textPaint2 != null) {
            textPaint2.setColor(aje.v0(null, aje.A6, false));
        }
        TextPaint textPaint3 = l1;
        if (textPaint3 != null) {
            textPaint3.setColor(aje.v0(null, aje.A6, false));
        }
        TextPaint textPaint4 = n1;
        if (textPaint4 != null) {
            textPaint4.setColor(aje.v0(null, aje.A6, false));
        }
        TextPaint textPaint5 = o1;
        if (textPaint5 != null) {
            textPaint5.setColor(-1);
        }
        TextPaint textPaint6 = p1;
        if (textPaint6 != null) {
            textPaint6.setColor(aje.v0(null, aje.A6, false));
        }
        TextPaint textPaint7 = q1;
        if (textPaint7 != null) {
            textPaint7.setColor(aje.v0(null, aje.s6, false));
        }
        TextPaint textPaint8 = m1;
        if (textPaint8 != null) {
            textPaint8.setColor(aje.v0(null, aje.s6, false));
        }
        o(kp5Var, true);
        vx vxVar = k1;
        vx.a(kp5Var, vxVar.d);
        vx.a(kp5Var, vxVar.e);
        vx.a(kp5Var, vxVar.g);
        vx.a(kp5Var, vxVar.f);
        vx.a(kp5Var, vxVar.h);
        vx.a(kp5Var, vxVar.i);
        vx.a(kp5Var, vxVar.j);
        vx.a(kp5Var, vxVar.k);
        vx.a(kp5Var, vxVar.l);
        vx.a(kp5Var, vxVar.m);
        vx.a(kp5Var, vxVar.n);
        vx.a(kp5Var, vxVar.t);
        vx.a(kp5Var, vxVar.s);
        vx.a(kp5Var, vxVar.q);
        vx.a(kp5Var, vxVar.r);
        vx.a(kp5Var, vxVar.u);
        vx.a(kp5Var, vxVar.w);
        vx.a(kp5Var, vxVar.x);
        vx.a(kp5Var, vxVar.b);
        vx.a(kp5Var, vxVar.c);
        vx.a(kp5Var, vxVar.o);
        vx.a(kp5Var, vxVar.p);
        vx.a(kp5Var, vxVar.v);
        vx.a(kp5Var, vxVar.y);
        vx.a(kp5Var, vxVar.z);
        vx.a(kp5Var, vxVar.A);
    }

    public static SpannableStringBuilder f(int i, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) ki6.M0(i, null));
        return spannableStringBuilder;
    }

    public static CharSequence g(kp5 kp5Var, my myVar, kx kxVar) {
        StaticLayout staticLayout;
        if (kxVar != null && (staticLayout = kxVar.d) != null) {
            SpannableStringBuilder spannableStringBuilder = kxVar.H;
            if (spannableStringBuilder != null) {
                return spannableStringBuilder;
            }
            CharSequence text = staticLayout.getText();
            if (!(text instanceof Spannable)) {
                return text;
            }
            Spannable spannable = (Spannable) text;
            qge[] qgeVarArr = (qge[]) spannable.getSpans(0, spannable.length(), qge.class);
            SpannableStringBuilder spannableStringBuilder2 = text;
            if (qgeVarArr != null) {
                spannableStringBuilder2 = text;
                if (qgeVarArr.length != 0) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannable);
                    for (qge qgeVar : qgeVarArr) {
                        int spanStart = spannableStringBuilder3.getSpanStart(qgeVar);
                        int spanEnd = spannableStringBuilder3.getSpanEnd(qgeVar);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            spannableStringBuilder3.setSpan(new am(kp5Var, myVar, qgeVar, (byte) 1), spanStart, spanEnd, 33);
                        }
                    }
                    kxVar.H = spannableStringBuilder3;
                    spannableStringBuilder2 = spannableStringBuilder3;
                }
            }
            return spannableStringBuilder2;
        }
        return null;
    }

    public static TL_iv.PageBlock h0(TL_iv.PageBlock pageBlock, cy cyVar) {
        if (pageBlock instanceof ey) {
            ey eyVar = (ey) pageBlock;
            ey eyVar2 = new ey();
            eyVar2.a = eyVar.a;
            eyVar2.b = eyVar.b;
            eyVar2.c = eyVar.c;
            eyVar2.d = h0(eyVar.d, cyVar);
            return eyVar2;
        } else if (pageBlock instanceof gy) {
            gy gyVar = (gy) pageBlock;
            gy gyVar2 = new gy();
            gyVar2.a = gyVar.a;
            gyVar2.b = gyVar.b;
            gyVar2.c = gyVar.c;
            gyVar2.d = h0(gyVar.d, cyVar);
            return gyVar2;
        } else {
            return cyVar;
        }
    }

    public static boolean i(defpackage.kp5 r25, defpackage.my r26, android.view.MotionEvent r27, android.view.View r28, defpackage.kx r29, int r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.l.i(kp5, my, android.view.MotionEvent, android.view.View, kx, int, int):boolean");
    }

    public static kx m(kp5 kp5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, my myVar) {
        return n(kp5Var, view, charSequence, richText, i, i2, pageBlock, Layout.Alignment.ALIGN_NORMAL, 0, myVar);
    }

    public static defpackage.kx n(defpackage.kp5 r19, android.view.View r20, java.lang.CharSequence r21, org.telegram.tgnet.tl.TL_iv.RichText r22, int r23, int r24, org.telegram.tgnet.tl.TL_iv.PageBlock r25, android.text.Layout.Alignment r26, int r27, defpackage.my r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.l.n(kp5, android.view.View, java.lang.CharSequence, org.telegram.tgnet.tl.TL_iv$RichText, int, int, org.telegram.tgnet.tl.TL_iv$PageBlock, android.text.Layout$Alignment, int, my):kx");
    }

    public static void o(kp5 kp5Var, boolean z) {
        int i;
        if (v1 == null) {
            v1 = new Paint();
            u1 = new Paint();
            Paint paint = new Paint(1);
            x1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            x1.setStrokeWidth(nm.M(1.0f));
            Paint paint2 = new Paint();
            y1 = paint2;
            paint2.setStyle(style);
            y1.setStrokeWidth(nm.M(1.0f) / 2.0f);
            z1 = new Paint();
            A1 = new Paint();
            B1 = new Paint();
            C1 = new Paint(1);
            D1 = new Paint(1);
            t1 = new Paint();
            w1 = new Paint();
            E1 = new Paint(1);
        } else if (!z) {
            return;
        }
        int v0 = aje.v0(null, aje.X5, false);
        float green = Color.green(v0) * 0.7152f;
        float A = h50.A(Color.blue(v0), 0.0722f, green + (Color.red(v0) * 0.2126f), 255.0f);
        Paint paint3 = D1;
        if (A <= 0.705f) {
            i = -3041234;
        } else {
            i = -6551;
        }
        paint3.setColor(i);
        Paint paint4 = C1;
        int i2 = aje.E6;
        paint4.setColor(aje.v0(null, i2, false) & 872415231);
        C1.setPathEffect(ad6.c());
        B1.setColor(aje.v0(null, i2, false) & 872415231);
        B1.setPathEffect(ad6.c());
        Paint paint5 = y1;
        int i3 = aje.e6;
        paint5.setColor(aje.v0(null, i3, false));
        x1.setColor(aje.v0(null, i3, false));
        t1.setColor(251658240);
        w1.setColor(aje.v0(null, aje.X6, false));
        E1.setColor(aje.v0(null, i2, false) & 872415231);
        E1.setPathEffect(ad6.c());
        int v02 = aje.v0(null, aje.G6, false);
        int red = Color.red(v02);
        int green2 = Color.green(v02);
        int blue = Color.blue(v02);
        A1.setColor(Color.argb(20, red, green2, blue));
        z1.setColor(Color.argb(34, red, green2, blue));
        int v03 = aje.v0(null, i2, false);
        u1.setColor(Color.argb(20, Color.red(v03), Color.green(v03), Color.blue(v03)));
        v1.setColor(aje.v0(null, aje.Fd, false));
    }

    public static void r(Canvas canvas, kp5 kp5Var, TL_iv.PageBlock pageBlock, int i) {
        int i2;
        int M;
        int M2;
        if (pageBlock != null && kp5Var != null && v1 != null) {
            int i3 = 0;
            if (pageBlock.bottom) {
                i2 = nm.M(6.0f);
            } else {
                i2 = 0;
            }
            int i4 = i - i2;
            int i5 = pageBlock.quoteLevels;
            if (i5 == 0) {
                if (pageBlock.level > 0) {
                    canvas.drawRect(nm.M(18.0f), 0.0f, nm.M(2.0f) + M2, i4, v1);
                    return;
                }
                return;
            }
            while (i5 != 0) {
                if ((i5 & 1) != 0) {
                    canvas.drawRect(nm.M((i3 * 14) + 18), 0.0f, nm.M(2.0f) + M, i4, v1);
                }
                i5 >>>= 1;
                i3++;
            }
        }
    }

    public static void s(defpackage.kp5 r2, android.graphics.Canvas r3, defpackage.bhe r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.l.s(kp5, android.graphics.Canvas, bhe, int):void");
    }

    public static TL_iv.RichText t(int i, TL_iv.PageBlock pageBlock) {
        if (i == 2) {
            TL_iv.RichText t = t(0, pageBlock);
            if (t instanceof TL_iv.textEmpty) {
                t = null;
            }
            TL_iv.RichText t2 = t(1, pageBlock);
            if (t2 instanceof TL_iv.textEmpty) {
                t2 = null;
            }
            if (t != null) {
                if (t2 == null) {
                    return t;
                }
                TL_iv.textPlain textplain = new TL_iv.textPlain();
                textplain.text = " ";
                TL_iv.textConcat textconcat = new TL_iv.textConcat();
                textconcat.texts.add(t);
                textconcat.texts.add(textplain);
                textconcat.texts.add(t2);
                return textconcat;
            } else if (t2 != null) {
                return t2;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockEmbedPost) {
            TL_iv.pageBlockEmbedPost pageblockembedpost = (TL_iv.pageBlockEmbedPost) pageBlock;
            if (i == 0) {
                return pageblockembedpost.caption.text;
            }
            if (i == 1) {
                return pageblockembedpost.caption.credit;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
            if (i == 0) {
                return pageblockslideshow.caption.text;
            }
            if (i == 1) {
                return pageblockslideshow.caption.credit;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
            if (i == 0) {
                return pageblockphoto.caption.text;
            }
            if (i == 1) {
                return pageblockphoto.caption.credit;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
            TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
            if (i == 0) {
                return pageblockcollage.caption.text;
            }
            if (i == 1) {
                return pageblockcollage.caption.credit;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockEmbed) {
            TL_iv.pageBlockEmbed pageblockembed = (TL_iv.pageBlockEmbed) pageBlock;
            if (i == 0) {
                return pageblockembed.caption.text;
            }
            if (i == 1) {
                return pageblockembed.caption.credit;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return ((TL_iv.pageBlockBlockquote) pageBlock).caption;
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                if (i == 0) {
                    return pageblockvideo.caption.text;
                }
                if (i == 1) {
                    return pageblockvideo.caption.credit;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return ((TL_iv.pageBlockPullquote) pageBlock).caption;
            } else {
                if (pageBlock instanceof TL_iv.pageBlockAudio) {
                    TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                    if (i == 0) {
                        return pageblockaudio.caption.text;
                    }
                    if (i == 1) {
                        return pageblockaudio.caption.credit;
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockCover) {
                    return t(i, ((TL_iv.pageBlockCover) pageBlock).cover);
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockMap) {
                        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                        if (i == 0) {
                            return pageblockmap.caption.text;
                        }
                        if (i == 1) {
                            return pageblockmap.caption.credit;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static l u() {
        l lVar;
        l lVar2 = h1;
        if (lVar2 == null) {
            synchronized (l.class) {
                lVar = h1;
                if (lVar == null) {
                    lVar = new l();
                    h1 = lVar;
                }
            }
            return lVar;
        }
        return lVar2;
    }

    public static View v(View view) {
        ue9 ue9Var;
        if (view instanceof gw) {
            ue9 ue9Var2 = ((gw) view).d;
            if (ue9Var2 != null) {
                return v(ue9Var2.a);
            }
            return view;
        } else if ((view instanceof jw) && (ue9Var = ((jw) view).d) != null) {
            return v(ue9Var.a);
        } else {
            return view;
        }
    }

    public static TL_iv.PageBlock w(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof ey) {
            TL_iv.PageBlock pageBlock2 = ((ey) pageBlock).d;
            if (pageBlock2 != null) {
                return w(pageBlock2);
            }
            return pageBlock2;
        } else if (pageBlock instanceof gy) {
            TL_iv.PageBlock pageBlock3 = ((gy) pageBlock).d;
            if (pageBlock3 != null) {
                return w(pageBlock3);
            }
            return pageBlock3;
        } else {
            return pageBlock;
        }
    }

    public static TL_iv.RichText x(TL_iv.RichText richText) {
        if (richText == null) {
            return null;
        }
        if (richText instanceof TL_iv.textFixed) {
            return x(((TL_iv.textFixed) richText).text);
        }
        if (richText instanceof TL_iv.textItalic) {
            return x(((TL_iv.textItalic) richText).text);
        }
        if (richText instanceof TL_iv.textBold) {
            return x(((TL_iv.textBold) richText).text);
        }
        if (richText instanceof TL_iv.textUnderline) {
            return x(((TL_iv.textUnderline) richText).text);
        }
        if (richText instanceof TL_iv.textStrike) {
            return x(((TL_iv.textStrike) richText).text);
        }
        if (richText instanceof TL_iv.textEmail) {
            return x(((TL_iv.textEmail) richText).text);
        }
        if (richText instanceof TL_iv.textUrl) {
            return x(((TL_iv.textUrl) richText).text);
        }
        if (richText instanceof TL_iv.textAnchor) {
            x(((TL_iv.textAnchor) richText).text);
            return richText;
        } else if (richText instanceof TL_iv.textSubscript) {
            return x(((TL_iv.textSubscript) richText).text);
        } else {
            if (richText instanceof TL_iv.textSuperscript) {
                return x(((TL_iv.textSuperscript) richText).text);
            }
            if (richText instanceof TL_iv.textMarked) {
                return x(((TL_iv.textMarked) richText).text);
            }
            if (richText instanceof TL_iv.textPhone) {
                return x(((TL_iv.textPhone) richText).text);
            }
            if (richText instanceof TL_iv.textSpoiler) {
                return x(((TL_iv.textSpoiler) richText).text);
            }
            return richText;
        }
    }

    public static CharSequence y(TL_iv.RichText richText) {
        if (richText == null) {
            return "";
        }
        if (richText instanceof TL_iv.textFixed) {
            return y(((TL_iv.textFixed) richText).text);
        }
        if (richText instanceof TL_iv.textItalic) {
            return y(((TL_iv.textItalic) richText).text);
        }
        if (richText instanceof TL_iv.textBold) {
            return y(((TL_iv.textBold) richText).text);
        }
        if (richText instanceof TL_iv.textUnderline) {
            return y(((TL_iv.textUnderline) richText).text);
        }
        if (richText instanceof TL_iv.textStrike) {
            return y(((TL_iv.textStrike) richText).text);
        }
        if (richText instanceof TL_iv.textEmail) {
            return y(((TL_iv.textEmail) richText).text);
        }
        if (richText instanceof TL_iv.textUrl) {
            return y(((TL_iv.textUrl) richText).text);
        }
        if (richText instanceof TL_iv.textPlain) {
            return ((TL_iv.textPlain) richText).text;
        }
        if (richText instanceof TL_iv.textAnchor) {
            return y(((TL_iv.textAnchor) richText).text);
        }
        if (richText instanceof TL_iv.textEmpty) {
            return "";
        }
        if (richText instanceof TL_iv.textConcat) {
            StringBuilder sb = new StringBuilder();
            int size = richText.texts.size();
            for (int i = 0; i < size; i++) {
                sb.append(y(richText.texts.get(i)));
            }
            return sb;
        } else if (richText instanceof TL_iv.textSubscript) {
            return y(((TL_iv.textSubscript) richText).text);
        } else {
            if (richText instanceof TL_iv.textSuperscript) {
                return y(((TL_iv.textSuperscript) richText).text);
            }
            if (richText instanceof TL_iv.textMarked) {
                return y(((TL_iv.textMarked) richText).text);
            }
            if (!(richText instanceof TL_iv.textPhone)) {
                return "";
            }
            return y(((TL_iv.textPhone) richText).text);
        }
    }

    public static CharSequence z(kp5 kp5Var, j2d j2dVar, View view, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock, int i) {
        boolean z;
        int i2;
        qge qgeVar;
        qge qgeVar2;
        TextPaint textPaint = null;
        if (richText2 == null) {
            return null;
        }
        if (richText2 instanceof TL_iv.textFixed) {
            return z(kp5Var, j2dVar, view, richText, ((TL_iv.textFixed) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textItalic) {
            return z(kp5Var, j2dVar, view, richText, ((TL_iv.textItalic) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textBold) {
            return z(kp5Var, j2dVar, view, richText, ((TL_iv.textBold) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textUnderline) {
            return z(kp5Var, j2dVar, view, richText, ((TL_iv.textUnderline) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textStrike) {
            return z(kp5Var, j2dVar, view, richText, ((TL_iv.textStrike) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textEmail) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z(kp5Var, j2dVar, view, richText, ((TL_iv.textEmail) richText2).text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
            if (spannableStringBuilder.length() != 0) {
                if (metricAffectingSpanArr == null || metricAffectingSpanArr.length == 0) {
                    textPaint = B(kp5Var, richText, richText2, pageBlock);
                }
                spannableStringBuilder.setSpan(new qge(textPaint, "mailto:" + C(richText2)), 0, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = 0;
        if (richText2 instanceof TL_iv.textUrl) {
            TL_iv.textUrl texturl = (TL_iv.textUrl) richText2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z(kp5Var, j2dVar, view, richText, texturl.text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr2 = (MetricAffectingSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), MetricAffectingSpan.class);
            if (metricAffectingSpanArr2 == null || metricAffectingSpanArr2.length == 0) {
                textPaint = B(kp5Var, richText, richText2, pageBlock);
            }
            if (texturl.webpage_id != 0) {
                qgeVar2 = new qge(textPaint, C(richText2));
            } else {
                qgeVar2 = new qge(textPaint, C(richText2));
            }
            if (spannableStringBuilder2.length() != 0) {
                spannableStringBuilder2.setSpan(qgeVar2, 0, spannableStringBuilder2.length(), 33);
            }
            return spannableStringBuilder2;
        } else if (richText2 instanceof TL_iv.textPlain) {
            return ((TL_iv.textPlain) richText2).text;
        } else {
            if (richText2 instanceof TL_iv.textAnchor) {
                TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText2;
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(z(kp5Var, j2dVar, view, richText, textanchor.text, pageBlock, i));
                String str = textanchor.name;
                ?? metricAffectingSpan = new MetricAffectingSpan();
                metricAffectingSpan.a = str.toLowerCase();
                spannableStringBuilder3.setSpan(metricAffectingSpan, 0, spannableStringBuilder3.length(), 17);
                return spannableStringBuilder3;
            }
            if (!(richText2 instanceof TL_iv.textEmpty)) {
                char c = '\n';
                int i3 = 1;
                if (richText2 instanceof TL_iv.textConcat) {
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    int size = richText2.texts.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_iv.RichText richText3 = richText2.texts.get(i4);
                        TL_iv.RichText x = x(richText3);
                        if (i >= 0 && (richText3 instanceof TL_iv.textUrl) && ((TL_iv.textUrl) richText3).webpage_id != j) {
                            i2 = i3;
                        } else {
                            i2 = 0;
                        }
                        if (i2 != 0 && spannableStringBuilder4.length() != 0 && spannableStringBuilder4.charAt(spannableStringBuilder4.length() - i3) != c) {
                            spannableStringBuilder4.append((CharSequence) " ");
                            spannableStringBuilder4.setSpan(new Object(), spannableStringBuilder4.length() - i3, spannableStringBuilder4.length(), 33);
                        }
                        int i5 = i4;
                        int i6 = i3;
                        CharSequence z2 = z(kp5Var, j2dVar, view, richText, richText3, pageBlock, i);
                        int A = A(x);
                        int length = spannableStringBuilder4.length();
                        spannableStringBuilder4.append(z2);
                        if (A != 0 && !(z2 instanceof SpannableStringBuilder)) {
                            if ((A & 8) == 0 && (A & 512) == 0) {
                                if (length != spannableStringBuilder4.length()) {
                                    TextPaint B = B(kp5Var, richText, x, pageBlock);
                                    ?? metricAffectingSpan2 = new MetricAffectingSpan();
                                    metricAffectingSpan2.a = B;
                                    spannableStringBuilder4.setSpan(metricAffectingSpan2, length, spannableStringBuilder4.length(), 33);
                                }
                            } else {
                                String C = C(richText3);
                                if (C == null) {
                                    C = C(richText);
                                }
                                if ((A & 512) != 0) {
                                    qgeVar = new qge(B(kp5Var, richText, x, pageBlock), C);
                                } else {
                                    qgeVar = new qge(B(kp5Var, richText, x, pageBlock), C);
                                }
                                if (length != spannableStringBuilder4.length()) {
                                    spannableStringBuilder4.setSpan(qgeVar, length, spannableStringBuilder4.length(), 33);
                                }
                            }
                        }
                        if (i2 != 0 && i5 != size - 1) {
                            spannableStringBuilder4.append((CharSequence) " ");
                            spannableStringBuilder4.setSpan(new Object(), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                        }
                        i4 = i5 + 1;
                        i3 = i6;
                        c = '\n';
                        j = 0;
                    }
                    return spannableStringBuilder4;
                } else if (richText2 instanceof TL_iv.textSubscript) {
                    return z(kp5Var, j2dVar, view, richText, ((TL_iv.textSubscript) richText2).text, pageBlock, i);
                } else {
                    if (richText2 instanceof TL_iv.textSuperscript) {
                        return z(kp5Var, j2dVar, view, richText, ((TL_iv.textSuperscript) richText2).text, pageBlock, i);
                    }
                    if (richText2 instanceof TL_iv.textMarked) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(z(kp5Var, j2dVar, view, richText, ((TL_iv.textMarked) richText2).text, pageBlock, i));
                        MetricAffectingSpan[] metricAffectingSpanArr3 = (MetricAffectingSpan[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), MetricAffectingSpan.class);
                        if (spannableStringBuilder5.length() != 0) {
                            if (metricAffectingSpanArr3 == null || metricAffectingSpanArr3.length == 0) {
                                textPaint = B(kp5Var, richText, richText2, pageBlock);
                            }
                            ?? metricAffectingSpan3 = new MetricAffectingSpan();
                            metricAffectingSpan3.a = textPaint;
                            spannableStringBuilder5.setSpan(metricAffectingSpan3, 0, spannableStringBuilder5.length(), 33);
                        }
                        return spannableStringBuilder5;
                    } else if (richText2 instanceof TL_iv.textSpoiler) {
                        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(z(kp5Var, j2dVar, view, richText, ((TL_iv.textSpoiler) richText2).text, pageBlock, i));
                        if (spannableStringBuilder6.length() != 0) {
                            ?? obj = new Object();
                            obj.a |= 256;
                            spannableStringBuilder6.setSpan(new the(obj, 0), 0, spannableStringBuilder6.length(), 33);
                        }
                        return spannableStringBuilder6;
                    } else if (richText2 instanceof TL_iv.textPhone) {
                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(z(kp5Var, j2dVar, view, richText, ((TL_iv.textPhone) richText2).text, pageBlock, i));
                        MetricAffectingSpan[] metricAffectingSpanArr4 = (MetricAffectingSpan[]) spannableStringBuilder7.getSpans(0, spannableStringBuilder7.length(), MetricAffectingSpan.class);
                        if (spannableStringBuilder7.length() != 0) {
                            if (metricAffectingSpanArr4 == null || metricAffectingSpanArr4.length == 0) {
                                textPaint = B(kp5Var, richText, richText2, pageBlock);
                            }
                            spannableStringBuilder7.setSpan(new qge(textPaint, "tel:" + C(richText2)), 0, spannableStringBuilder7.length(), 33);
                        }
                        return spannableStringBuilder7;
                    } else if (richText2 instanceof TL_iv.textImage) {
                        TL_iv.textImage textimage = (TL_iv.textImage) richText2;
                        TLRPC.Document b = ly.b(j2dVar, textimage.document_id);
                        TLRPC.Photo f = ly.f(j2dVar, textimage.photo_id);
                        if (b != null) {
                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("*");
                            int M = nm.M(textimage.w);
                            int M2 = nm.M(textimage.h);
                            int abs = Math.abs(i);
                            if (M > abs) {
                                M2 = (int) (M2 * (abs / M));
                                M = abs;
                            }
                            if (view != null) {
                                int i7 = aje.X5;
                                ((l) kp5Var).getClass();
                                if (nm.B(aje.v0(null, i7, false)) <= 0.705f) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ?? replacementSpan = new ReplacementSpan();
                                Locale locale = Locale.US;
                                String str2 = M + "_" + M2 + "_i";
                                replacementSpan.b = M;
                                replacementSpan.c = M2;
                                boolean z3 = z;
                                ImageReceiver imageReceiver = new ImageReceiver(view);
                                replacementSpan.a = imageReceiver;
                                imageReceiver.N0 = true;
                                if (z3) {
                                    imageReceiver.k1 = new vce((byte) 25);
                                }
                                imageReceiver.X(yt5.b(b), str2, yt5.c(og4.y(b.thumbs, 90, false, null, false), b), str2, null, -1L, null, j2dVar, 1);
                                spannableStringBuilder8.setSpan(replacementSpan, 0, spannableStringBuilder8.length(), 33);
                            }
                            return spannableStringBuilder8;
                        } else if (f instanceof ivf) {
                            ivf ivfVar = (ivf) f;
                            SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder("*");
                            int M3 = nm.M(textimage.w);
                            int M4 = nm.M(textimage.h);
                            int abs2 = Math.abs(i);
                            if (M3 > abs2) {
                                M4 = (int) (M4 * (abs2 / M3));
                                M3 = abs2;
                            }
                            if (view != null) {
                                ?? replacementSpan2 = new ReplacementSpan();
                                replacementSpan2.b = M3;
                                replacementSpan2.c = M4;
                                ImageReceiver imageReceiver2 = new ImageReceiver(view);
                                replacementSpan2.a = imageReceiver2;
                                imageReceiver2.N0 = true;
                                jvf.g(ivfVar, imageReceiver2, new sd((byte) 10));
                                spannableStringBuilder9.setSpan(replacementSpan2, 0, spannableStringBuilder9.length(), 33);
                            }
                            return spannableStringBuilder9;
                        }
                    } else if (richText2 instanceof TL_iv.textMath) {
                        TL_iv.textMath textmath = (TL_iv.textMath) richText2;
                        if (textmath.bitmap == null && !textmath.tried) {
                            textmath.tried = true;
                            o66 a = o66.a(textmath.source, nm.M(20.0f), true);
                            if (a != null) {
                                textmath.w = a.b;
                                textmath.h = a.c;
                                textmath.depth = a.d;
                                textmath.bitmap = a.a;
                            }
                        }
                        if (textmath.bitmap == null) {
                            String str3 = textmath.source;
                            if (str3 != null) {
                                return str3;
                            }
                        } else {
                            SpannableStringBuilder spannableStringBuilder10 = new SpannableStringBuilder("￼");
                            Bitmap bitmap = textmath.bitmap;
                            int i8 = textmath.w;
                            int i9 = textmath.h;
                            int i10 = aje.A6;
                            ((l) kp5Var).getClass();
                            spannableStringBuilder10.setSpan(new nge(view, bitmap, i8, i9, aje.v0(null, i10, false), textmath.depth), 0, spannableStringBuilder10.length(), 33);
                            String str4 = textmath.source;
                            if (str4 != null && !str4.isEmpty()) {
                                spannableStringBuilder10.setSpan(new hhe(textmath.source), 0, spannableStringBuilder10.length(), 33);
                            }
                            return spannableStringBuilder10;
                        }
                    } else {
                        return "not supported " + richText2;
                    }
                }
            }
            return "";
        }
    }

    public final void D() {
        int color;
        int v0;
        int v02;
        boolean z;
        float x;
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        ay ayVar = this.O;
        boolean z2 = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            a aVar = this.k0;
            if (ayVar != null) {
                x = ayVar.M * ayVar.c.getWidth();
            } else {
                x = aVar.getX();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = aVar.getMeasuredWidth() - x;
            if (ayVar != null) {
                animatorSet.playTogether(ayVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, View.TRANSLATION_X, aVar.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, aVar.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / aVar.getMeasuredWidth()) * measuredWidth), 250));
            animatorSet.setInterpolator(h63.h);
            animatorSet.addListener(new d(this, (byte) 0));
            animatorSet.start();
            this.Y0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        articleViewer$WindowView.e = true;
        articleViewer$WindowView.h = this.N0;
        this.y0[1].setVisibility(0);
        this.y0[1].setAlpha(1.0f);
        this.y0[1].setTranslationX(0.0f);
        k kVar = this.y0[0];
        if (ayVar == null) {
            color = 0;
        } else {
            color = this.p0.getColor();
        }
        kVar.setBackgroundColor(color);
        c0(-1, arrayList.get(arrayList.size() - 2), true);
        k kVar2 = this.y0[0];
        kVar2.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        kVar2.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], View.TRANSLATION_X, kVar2.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(h63.h);
        animatorSet2.addListener(new d(this, (byte) 1));
        animatorSet2.start();
        fv fvVar = this.l0;
        k kVar3 = this.y0[0];
        if (kVar3 != null && fna.q0) {
            v0 = kVar3.getBackgroundColor();
        } else {
            v0 = aje.v0(null, aje.yl, false);
        }
        fvVar.setMenuColors(v0);
        fv fvVar2 = this.l0;
        k kVar4 = this.y0[0];
        if (kVar4 != null && fna.q0) {
            v02 = kVar4.getActionBarColor();
        } else {
            v02 = aje.v0(null, aje.yl, false);
        }
        fvVar2.d(v02, true);
        fv fvVar3 = this.l0;
        k kVar5 = this.y0[0];
        if (kVar5 != null && kVar5.d()) {
            z = true;
        } else {
            z = false;
        }
        fvVar3.setIsTonsite(z);
        fv fvVar4 = this.l0;
        k kVar6 = this.y0[0];
        if (kVar6 != null && kVar6.c()) {
            z2 = true;
        }
        fvVar4.setIsLocal(z2);
        this.Y0 = true;
    }

    public final void E(int i) {
        int color;
        int v0;
        int v02;
        boolean z;
        float x;
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        ay ayVar = this.O;
        boolean z2 = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            a aVar = this.k0;
            if (ayVar != null) {
                x = ayVar.M * ayVar.c.getWidth();
            } else {
                x = aVar.getX();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = aVar.getMeasuredWidth() - x;
            if (ayVar != null) {
                animatorSet.playTogether(ayVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, View.TRANSLATION_X, aVar.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, aVar.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / aVar.getMeasuredWidth()) * measuredWidth), 250));
            animatorSet.setInterpolator(h63.h);
            animatorSet.addListener(new d(this, (byte) 2));
            animatorSet.start();
            this.Y0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        this.y0[1].setVisibility(0);
        this.y0[1].setAlpha(1.0f);
        this.y0[1].setTranslationX(0.0f);
        k kVar = this.y0[0];
        if (ayVar == null) {
            color = 0;
        } else {
            color = this.p0.getColor();
        }
        kVar.setBackgroundColor(color);
        c0(-1, arrayList.get(i), true);
        k kVar2 = this.y0[0];
        kVar2.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        kVar2.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], View.TRANSLATION_X, kVar2.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(h63.h);
        animatorSet2.addListener(new e(this, i));
        animatorSet2.start();
        fv fvVar = this.l0;
        k kVar3 = this.y0[0];
        if (kVar3 != null && fna.q0) {
            v0 = kVar3.getBackgroundColor();
        } else {
            v0 = aje.v0(null, aje.yl, false);
        }
        fvVar.setMenuColors(v0);
        fv fvVar2 = this.l0;
        k kVar4 = this.y0[0];
        if (kVar4 != null && fna.q0) {
            v02 = kVar4.getActionBarColor();
        } else {
            v02 = aje.v0(null, aje.yl, false);
        }
        fvVar2.d(v02, true);
        fv fvVar3 = this.l0;
        k kVar5 = this.y0[0];
        if (kVar5 != null && kVar5.d()) {
            z = true;
        } else {
            z = false;
        }
        fvVar3.setIsTonsite(z);
        fv fvVar4 = this.l0;
        k kVar6 = this.y0[0];
        if (kVar6 != null && kVar6.c()) {
            z2 = true;
        }
        fvVar4.setIsLocal(z2);
        this.Y0 = true;
    }

    public final boolean G() {
        ArrayList arrayList = this.h0;
        if (arrayList.size() <= 0 || !(arrayList.get(0) instanceof j2d)) {
            return false;
        }
        return true;
    }

    public final void K() {
        this.Z = false;
        int i = 0;
        while (true) {
            k[] kVarArr = this.y0;
            if (i < kVarArr.length) {
                kVarArr[i].a();
                i++;
            } else {
                try {
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
        this.P.getWindow().clearFlags(128);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.R;
            if (i2 < arrayList.size()) {
                ((h) arrayList.get(i2)).a(false);
                i2++;
            } else {
                this.k0.post(new ju(this, (byte) 11));
                yv7.f(this.b0).k(yv7.f1, new Object[0]);
                return;
            }
        }
    }

    public final boolean L(xa7 xa7Var, k2d k2dVar, String str, String str2) {
        k2d k2dVar2;
        boolean z;
        int lastIndexOf;
        String substring;
        boolean z2;
        ?? r5;
        String str3;
        int i;
        String lowerCase;
        fhc fhcVar;
        if (this.P == null) {
            return false;
        }
        ay ayVar = this.O;
        if (ayVar == null && this.Z) {
            return false;
        }
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && (eVar.getParentLayout() instanceof ActionBarLayout)) {
            nm.x1((ActionBarLayout) this.Q.getParentLayout());
        }
        if (xa7Var != null) {
            if (k2dVar == null) {
                k2dVar2 = xa7Var.k.media.webpage;
            } else {
                k2dVar2 = k2dVar;
            }
            if (k2dVar2 != null && (fhcVar = k2dVar2.cached_page) != null && fhcVar.local != null) {
                z = true;
            } else {
                z = false;
            }
            for (int i2 = 0; i2 < xa7Var.k.entities.size(); i2++) {
                TLRPC.MessageEntity messageEntity = xa7Var.k.entities.get(i2);
                if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                    try {
                        String str4 = xa7Var.k.message;
                        int i3 = messageEntity.offset;
                        String lowerCase2 = str4.substring(i3, messageEntity.length + i3).toLowerCase();
                        if (!TextUtils.isEmpty(k2dVar2.cached_page.url)) {
                            lowerCase = k2dVar2.cached_page.url.toLowerCase();
                        } else {
                            lowerCase = k2dVar2.url.toLowerCase();
                        }
                        if (lowerCase2.contains(lowerCase) || lowerCase.contains(lowerCase2)) {
                            int lastIndexOf2 = lowerCase2.lastIndexOf(35);
                            if (lastIndexOf2 == -1) {
                                break;
                            }
                            substring = lowerCase2.substring(lastIndexOf2 + 1);
                            break;
                        }
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
            }
            substring = null;
        } else if (str != null && (lastIndexOf = str.lastIndexOf(35)) != -1) {
            substring = str.substring(lastIndexOf + 1);
            k2dVar2 = k2dVar;
            z = false;
        } else {
            k2dVar2 = k2dVar;
            z = false;
            substring = null;
        }
        ArrayList arrayList = this.h0;
        if (ayVar != null && !arrayList.isEmpty()) {
            z2 = z;
            r5 = 1;
        } else {
            z2 = z;
            r5 = 0;
        }
        if (r5 == 0) {
            arrayList.clear();
            this.k0.setTranslationX(0.0f);
            if (ayVar != null) {
                ayVar.M = 0.0f;
                ayVar.c.invalidate();
                ayVar.u();
                ayVar.r();
            }
            this.k0.setTranslationY(0.0f);
            this.y0[0].setTranslationY(0.0f);
            this.y0[0].setTranslationX(0.0f);
            this.y0[1].setTranslationX(0.0f);
            this.y0[0].setAlpha(1.0f);
            this.j0.setInnerTranslationX(0.0f);
            this.y0[0].f();
            V(nm.M(56.0f));
        }
        if (ayVar != null && hx0.U0) {
            ayVar.a.d();
        }
        if (k2dVar2 != null) {
            boolean e2 = e(k2dVar2, substring, r5);
            if (!z2) {
                if (!e2 && substring != null) {
                    str3 = substring;
                } else {
                    str3 = null;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.url = k2dVar2.url;
                fhc fhcVar2 = k2dVar2.cached_page;
                if (!(fhcVar2 instanceof TL_iv.TL_pagePart_layer82) && !fhcVar2.part) {
                    tLMethod.hash = k2dVar2.hash;
                } else {
                    tLMethod.hash = 0;
                }
                if (xa7Var != null) {
                    i = xa7Var.K1;
                } else {
                    i = b6f.w0;
                }
                int i4 = i;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new xu((l) this, i4, k2dVar2, xa7Var, (boolean) r5, str3));
            }
        } else {
            d(r5, str2);
        }
        fv fvVar = this.l0;
        if (fvVar != null && r5 == 0) {
            fvVar.setIsLocal(this.y0[0].c());
        }
        this.X = null;
        if (ayVar != null) {
            if (r5 == 0) {
                nm.F2(this.j0);
                ayVar.d = this.j0;
                ayVar.A();
                ayVar.c.addView(this.j0, nqh.c(-1.0f, -1));
            }
        } else if (!this.Z) {
            WindowManager windowManager = (WindowManager) this.P.getSystemService("window");
            if (this.a0) {
                try {
                    windowManager.removeView(this.j0);
                } catch (Exception unused) {
                }
            }
            try {
                WindowManager.LayoutParams layoutParams = this.i0;
                layoutParams.flags = -2013200384;
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                this.j0.setFocusable(false);
                this.k0.setFocusable(false);
                windowManager.addView(this.j0, this.i0);
            } catch (Exception e3) {
                tg4.g(e3, true);
                return false;
            }
        } else {
            this.i0.flags &= -17;
            ((WindowManager) this.P.getSystemService("window")).updateViewLayout(this.j0, this.i0);
        }
        this.Z = true;
        this.d0 = (byte) 1;
        if (r5 == 0) {
            if (ayVar != null) {
                if (r5 != 0) {
                    ayVar.a.e();
                } else if (!ayVar.h) {
                    ayVar.q(ayVar.b);
                    ayVar.o();
                }
            } else {
                this.j0.setAlpha(0.0f);
                this.k0.setAlpha(0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.k0, property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.j0, View.TRANSLATION_X, nm.M(56.0f), 0.0f));
                this.e0 = new ju(this, (byte) 9);
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(this.g0);
                animatorSet.addListener(new jv(this, (byte) 0));
                this.f0 = System.currentTimeMillis();
                nm.h3(new og2(this, animatorSet, (byte) 28));
            }
        }
        this.k0.setLayerType(2, null);
        return true;
    }

    public final void N(long j, qzc qzcVar) {
        if (qzcVar != null && (this.P instanceof LaunchActivity)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", qzcVar.id);
            bundle.putString("botUser", "webpage" + j);
            ((LaunchActivity) this.P).v0(new yv1(bundle), false, true);
            l(false, true);
        }
    }

    public final void O(String str, String str2, ev evVar) {
        Activity activity = this.P;
        if (activity != null && !activity.isFinishing()) {
            k kVar = this.y0[0];
            if (kVar != null && kVar.c()) {
                String M0 = ki6.M0(2131747347, null);
                int indexOf = M0.indexOf("%");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(M0, str));
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(new URLSpan(str), indexOf, str.length() + indexOf, 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, this.P);
                String M02 = ki6.M0(2131747344, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M02;
                zeVar.X = spannableStringBuilder;
                zeVar.l0 = false;
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131747382, null), new yu(this, str, str2, evVar, (byte) 0));
                alertDialog$Builder.o();
                return;
            }
            P(str, str2, evVar);
        }
    }

    public final void P(String str, String str2, ev evVar) {
        ay ayVar;
        ev evVar2 = this.R0;
        if (evVar2 != null) {
            evVar2.a(false);
        }
        this.R0 = evVar;
        if (this.K0 != 0) {
            ConnectionsManager.getInstance(this.b0).cancelRequest(this.K0, false);
            this.K0 = 0;
        }
        boolean[] zArr = new boolean[1];
        if (e21.n(this.P, str, false)) {
            if (this.h0.isEmpty() && (ayVar = this.O) != null) {
                ayVar.a(false);
                return;
            }
            return;
        }
        zu zuVar = new zu(this, str, zArr, evVar);
        int i = this.M0 + 1;
        this.M0 = i;
        Z(true);
        ?? tLMethod = new TLMethod();
        tLMethod.url = str;
        tLMethod.hash = 0;
        this.K0 = ConnectionsManager.getInstance(this.b0).sendRequest(tLMethod, new av(this, i, evVar, str2, zuVar, (q0e) tLMethod));
        if (evVar != null) {
            evVar.b = new ll7(this, i, evVar, (byte) 5);
            evVar.d();
        }
    }

    public final void Q() {
        int v0;
        int v02;
        TextView textView = this.G0;
        if (textView != null) {
            int i = aje.c6;
            wu9 d0 = aje.d0(aje.v0(null, i, false), 2, -1);
            yje M = cke.M(i);
            textView.setBackground(d0);
            cke.j(textView, d0, null, M, null);
            cke.X(this.G0, aje.y8, null);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.F0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            cke.h(aje.A8, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
        ImageView imageView = this.v0;
        if (imageView != null) {
            cke.s(imageView, aje.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.v0;
            int i2 = aje.t8;
            cke.R(imageView2, aje.d0(aje.v0(null, i2, false), 1, -1), null, cke.M(i2), null);
        }
        ImageView imageView3 = this.w0;
        if (imageView3 != null) {
            cke.s(imageView3, aje.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView4 = this.w0;
            int i3 = aje.t8;
            cke.R(imageView4, aje.d0(aje.v0(null, i3, false), 1, -1), null, cke.M(i3), null);
        }
        vo voVar = this.x0;
        if (voVar != null) {
            cke.U(voVar, aje.A6, null);
        }
        fv fvVar = this.l0;
        if (fvVar != null) {
            k kVar = this.y0[0];
            if (kVar != null && fna.q0) {
                v0 = kVar.getBackgroundColor();
            } else {
                v0 = aje.v0(null, aje.yl, false);
            }
            fvVar.setMenuColors(v0);
            fv fvVar2 = this.l0;
            k kVar2 = this.y0[0];
            if (kVar2 != null && fna.q0) {
                v02 = kVar2.getActionBarColor();
            } else {
                v02 = aje.v0(null, aje.yl, false);
            }
            fvVar2.d(v02, true);
        }
        this.p0.setColor(aje.v0(null, aje.yl, false));
    }

    public final void S() {
        int K0;
        int i;
        boolean z = false;
        k kVar = this.y0[0];
        if (kVar.c.I != null && (K0 = kVar.d.K0()) != -1) {
            View m = this.y0[0].d.m(K0);
            if (m != null) {
                i = m.getTop();
            } else {
                i = 0;
            }
            String str = "article" + this.y0[0].c.I.id;
            SharedPreferences.Editor putInt = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).edit().putInt(str, K0).putInt(str.concat("o"), i);
            String concat = str.concat("r");
            Point point = nm.q;
            if (point.x > point.y) {
                z = true;
            }
            putInt.putBoolean(concat, z).commit();
        }
    }

    public final boolean T(String str, boolean z) {
        String lowerCase;
        int i;
        Integer num = 0;
        if (!TextUtils.isEmpty(str)) {
            String lowerCase2 = str.toLowerCase();
            Integer num2 = (Integer) this.y0[0].c.h.get(lowerCase2);
            if (num2 != null) {
                TL_iv.textAnchor textanchor = (TL_iv.textAnchor) this.y0[0].c.r.get(lowerCase2);
                if (textanchor != null) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    boolean isEmpty = TextUtils.isEmpty(this.y0[0].c.I.cached_page.url);
                    k[] kVarArr = this.y0;
                    if (!isEmpty) {
                        lowerCase = kVarArr[0].c.I.cached_page.url.toLowerCase();
                    } else {
                        lowerCase = kVarArr[0].c.I.url.toLowerCase();
                    }
                    pageblockparagraph.text = jvf.d(textanchor.text, lowerCase, lowerCase2);
                    this.y0[0].c.getClass();
                    int I = my.I(pageblockparagraph);
                    kg9 x = this.y0[0].c.x(null, I);
                    View view = x.a;
                    this.y0[0].c.H(I, x, pageblockparagraph, 0, 0, false);
                    dz0 j = vs8.j(this.P, false, 1, null);
                    j.w0 = false;
                    j.x0 = false;
                    LinearLayout linearLayout = new LinearLayout(this.P);
                    linearLayout.setOrientation(1);
                    che cheVar = new che();
                    this.U0 = cheVar;
                    cheVar.Q(linearLayout);
                    this.U0.D = new hv(this, (byte) 1);
                    yb ybVar = new yb(this.P, (byte) 15);
                    ybVar.setTextSize(1, 16.0f);
                    ybVar.setTypeface(nm.o());
                    ybVar.setText(ki6.M0(2131748834, null));
                    if (this.y0[0].c.K) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    ybVar.setGravity(i | 16);
                    ybVar.setTextColor(aje.v0(null, aje.A6, false));
                    ybVar.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                    linearLayout.addView(ybVar, new LinearLayout.LayoutParams(-1, nm.M(48.0f) + 1));
                    view.setTag("bottomSheet");
                    linearLayout.addView(view, nqh.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                    nhe m = this.U0.m(this.P);
                    u6a u6aVar = new u6a(this, this.P, linearLayout, (byte) 1);
                    j.A0 = new cv(this, (byte) 0);
                    u6aVar.addView(linearLayout, -1, -2);
                    u6aVar.addView(m, -1, -2);
                    j.Q = u6aVar;
                    if (this.T0.w()) {
                        this.T0.e(false);
                    }
                    this.M = j;
                    Y(j);
                    return true;
                } else if (num2.intValue() >= 0 && num2.intValue() < this.y0[0].c.e.size()) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) this.y0[0].c.e.get(num2.intValue());
                    TL_iv.PageBlock w = w(pageBlock);
                    if ((w instanceof cy) && M((cy) w)) {
                        this.y0[0].c.M();
                        this.y0[0].c.f();
                    }
                    int indexOf = this.y0[0].c.d.indexOf(pageBlock);
                    if (indexOf != -1) {
                        num2 = Integer.valueOf(indexOf);
                    }
                    Integer num3 = (Integer) this.y0[0].c.n.get(lowerCase2);
                    if (num3 != null) {
                        if (num3.intValue() == -1) {
                            this.y0[0].c.getClass();
                            int I2 = my.I(pageBlock);
                            kg9 x2 = this.y0[0].c.x(null, I2);
                            this.y0[0].c.H(I2, x2, pageBlock, 0, 0, false);
                            x2.a.measure(View.MeasureSpec.makeMeasureSpec(this.y0[0].b.getMeasuredWidth(), 1073741824), 0);
                            Integer num4 = (Integer) this.y0[0].c.n.get(lowerCase2);
                            if (num4.intValue() != -1) {
                                num = num4;
                            }
                        } else {
                            num = num3;
                        }
                    }
                    if (this.y0[0].c.M) {
                        num2 = Integer.valueOf(num2.intValue() + 1);
                    }
                    if (z) {
                        tva tvaVar = new tva(this.y0[0].getContext());
                        tvaVar.a = num2.intValue();
                        tvaVar.s = (-nm.M(56.0f)) - num.intValue();
                        this.y0[0].d.v0(tvaVar);
                        return true;
                    }
                    this.y0[0].d.g1(num2.intValue(), (-nm.M(56.0f)) - num.intValue());
                    return true;
                }
            }
        }
        return false;
    }

    public final void U(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.l.U(int):void");
    }

    public final void V(int i) {
        fv fvVar = this.l0;
        if (fvVar != null && !fvVar.a0 && !fvVar.d0) {
            int j = Utilities.j(i, nm.M(56.0f), nm.M(24.0f));
            this.N0 = j;
            this.l0.setHeight(j);
            this.T0.x = this.N0;
            int i2 = 0;
            while (true) {
                k[] kVarArr = this.y0;
                if (i2 < kVarArr.length) {
                    kVarArr[i2].b.setTopGlowOffset(this.N0);
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public final void W(Activity activity, org.telegram.ui.ActionBar.e eVar) {
        int i;
        boolean z;
        int v0;
        int i2;
        int i3;
        ay ayVar;
        z86 z86Var = this.Z0;
        if (z86Var != null) {
            z86Var.a();
            this.Z0 = null;
        }
        this.Z0 = LaunchActivity.d0();
        this.Q = eVar;
        if (!(eVar instanceof x54)) {
            i = eVar.getCurrentAccount();
        } else {
            i = b6f.w0;
        }
        this.b0 = i;
        yv7.f(i).b(this, yv7.g2);
        yv7.f(this.b0).b(this, yv7.h2);
        yv7.f(this.b0).b(this, yv7.i2);
        yv7.f(this.b0).b(this, yv7.j2);
        yv7.f(this.b0).b(this, yv7.r4);
        Activity activity2 = this.P;
        if (activity2 != activity && (activity2 == null || !this.N || (ayVar = this.O) == null || ayVar.e == null)) {
            this.P = activity;
            this.a = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).getInt("font_type", 0);
            o(this, false);
            this.p0 = new Paint();
            this.q0 = activity.getResources().getDrawable(2131231629);
            this.r0 = new Paint();
            ArticleViewer$WindowView articleViewer$WindowView = new ArticleViewer$WindowView(this, activity);
            this.j0 = articleViewer$WindowView;
            articleViewer$WindowView.setWillNotDraw(false);
            this.j0.setClipChildren(true);
            this.j0.setFocusable(false);
            a aVar = new a(this, activity);
            this.k0 = aVar;
            this.j0.addView(aVar, nqh.e(-1, -1, 51));
            if (this.O == null) {
                this.j0.setFitsSystemWindows(true);
                this.k0.setOnApplyWindowInsetsListener(new fu((byte) 0));
            }
            FrameLayout frameLayout = new FrameLayout(activity);
            this.T = frameLayout;
            frameLayout.setBackgroundColor(-16777216);
            this.T.setVisibility(4);
            this.j0.addView(this.T, nqh.c(-1.0f, -1));
            ry ryVar = new ry(activity);
            this.V = ryVar;
            ryVar.setVisibility(0);
            this.V.setBackgroundColor(-16777216);
            this.T.addView(this.V, nqh.e(-1, -1, 17));
            this.U = new TextureView(activity);
            this.y0 = new k[2];
            int i4 = 0;
            while (true) {
                k[] kVarArr = this.y0;
                if (i4 >= kVarArr.length) {
                    break;
                }
                k kVar = new k(this, activity);
                kVarArr[i4] = kVar;
                if (i4 == 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                kVar.setVisibility(i3);
                this.k0.addView(kVar, nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
                kVar.b.setOnItemLongClickListener(new iu(this));
                kVar.b.setOnItemClickListener(new defpackage.n(this, kVar, (byte) 14));
                i4++;
            }
            this.k0.addView(new FrameLayout(activity), nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
            this.A0.setColor(-16777216);
            this.B0.setColor(-16777216);
            this.E0.setColor(-14408666);
            this.C0.setColor(-16777216);
            fv fvVar = new fv(this, activity);
            this.l0 = fvVar;
            if (this.O != null) {
                z = true;
            } else {
                z = false;
            }
            fvVar.i0 = z;
            this.k0.addView(fvVar, nqh.e(-1, -2, 48));
            this.l0.setOnClickListener(new defpackage.s(this, activity, (byte) 17));
            this.l0.f0.addTextChangedListener(new defpackage.u(this, (byte) 4));
            gb gbVar = new gb(activity);
            this.m0 = gbVar;
            gbVar.setOpenProgress(0.0f);
            this.m0.x.l(new defpackage.x(this, (byte) 4));
            this.k0.addView(this.m0, nqh.c(-1.0f, -1));
            this.n0 = new ju(this, (byte) 0);
            this.l0.P.setOnClickListener(new hu(this, (byte) 2));
            this.l0.P.setOnLongClickListener(new ku(this, (byte) 0));
            this.l0.setMenuListener(new x0(this, activity, (byte) 3));
            this.l0.S.setOnClickListener(new hu(this, (byte) 3));
            a6 a6Var = new a6(this.P, (byte) 1);
            this.u0 = a6Var;
            a6Var.setOnTouchListener(new q8((byte) 14));
            this.u0.setWillNotDraw(false);
            this.u0.setTranslationY(nm.M(51.0f));
            this.u0.setVisibility(4);
            this.u0.setFocusable(true);
            this.u0.setFocusableInTouchMode(true);
            this.u0.setClickable(true);
            this.u0.setPadding(0, nm.M(3.0f), 0, 0);
            this.k0.addView(this.u0, nqh.e(-1, 51, 80));
            new n46(this.j0, false, new gu(this, (byte) 0));
            ImageView imageView = new ImageView(this.P);
            this.v0 = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            this.v0.setImageResource(2131232189);
            ImageView imageView2 = this.v0;
            int i5 = aje.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cke.s(imageView2, i5, null, mode);
            ImageView imageView3 = this.v0;
            int i6 = aje.t8;
            cke.R(imageView3, aje.d0(aje.v0(null, i6, false), 1, -1), null, cke.M(i6), null);
            this.u0.addView(this.v0, nqh.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
            this.v0.setOnClickListener(new hu(this, (byte) 0));
            this.v0.setContentDescription(ki6.M0(2131754774, null));
            ImageView imageView4 = new ImageView(this.P);
            this.w0 = imageView4;
            imageView4.setScaleType(scaleType);
            this.w0.setImageResource(2131232188);
            cke.s(this.w0, i5, null, mode);
            cke.R(this.w0, aje.d0(aje.v0(null, i6, false), 1, -1), null, cke.M(i6), null);
            this.u0.addView(this.w0, nqh.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            this.w0.setOnClickListener(new hu(this, (byte) 1));
            this.w0.setContentDescription(ki6.M0(2131754773, null));
            vo voVar = new vo(this.P, true, true, true);
            this.x0 = voVar;
            voVar.setScaleProperty(0.6f);
            this.x0.b(0.4f, 350L, h63.h);
            cke.U(this.x0, i5, null);
            this.x0.setTextSize(nm.M(15.0f));
            this.x0.setTypeface(nm.o());
            this.x0.setGravity(3);
            this.x0.getDrawable().N = nm.q.x;
            this.u0.addView(this.x0, nqh.d(-2, -2.0f, 19, 18.0f, 0.0f, 108.0f, 0.0f));
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.i0 = layoutParams;
            layoutParams.height = -1;
            layoutParams.format = -3;
            layoutParams.width = -1;
            layoutParams.gravity = 51;
            layoutParams.type = 98;
            layoutParams.softInputMode = 48;
            layoutParams.flags = 131072;
            if (this.O == null) {
                v0 = aje.v0(null, aje.U6, true);
            } else {
                v0 = aje.v0(null, aje.U6, false);
            }
            if (nm.B(v0) >= 0.721f && Build.VERSION.SDK_INT >= 26) {
                i2 = 1808;
            } else {
                i2 = 1792;
            }
            this.C0.setColor(v0);
            this.D0 = true;
            WindowManager.LayoutParams layoutParams2 = this.i0;
            layoutParams2.systemUiVisibility = i2;
            layoutParams2.flags |= -2147417856;
            if (Build.VERSION.SDK_INT >= 28) {
                layoutParams2.layoutInDisplayCutoutMode = 1;
            }
            che cheVar = new che();
            this.T0 = cheVar;
            cheVar.Q(this.y0[0].b);
            if (gj7.w1(this.b0).o4.t()) {
                this.T0.k0 = new iu(this);
            }
            che cheVar2 = this.T0;
            cheVar2.z0 = this.y0[0].d;
            cheVar2.D = new hv(this, (byte) 0);
            this.k0.addView(cheVar2.m(activity));
            a aVar2 = this.k0;
            om8 om8Var = new om8(aVar2, aVar2);
            this.V0 = om8Var;
            om8Var.F = new iu(this);
            om8Var.E = new u6g(this);
            this.p0.setColor(aje.v0(null, aje.yl, false));
            e0(this);
            return;
        }
        e0(this);
        Q();
    }

    public final void X(String str) {
        String str2;
        if (this.P == null) {
            return;
        }
        dz0 dz0Var = this.M;
        if (dz0Var != null) {
            dz0Var.dismiss();
            this.M = null;
        }
        dz0 j = vs8.j(this.P, false, 1, null);
        try {
            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e) {
            tg4.g(e, true);
            str2 = str;
        }
        j.R = str2;
        j.S = false;
        j.T = true;
        CharSequence[] charSequenceArr = {ki6.M0(2131747382, null), ki6.M0(2131751690, null)};
        zi ziVar = new zi(this, str, (byte) 1);
        j.O = charSequenceArr;
        j.N = ziVar;
        j.J0 = new uu(this, (byte) 1);
        Y(j);
    }

    public final void Y(dz0 dz0Var) {
        if (this.P != null) {
            try {
                dz0 dz0Var2 = this.o0;
                if (dz0Var2 != null) {
                    dz0Var2.dismiss();
                    this.o0 = null;
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            try {
                this.o0 = dz0Var;
                dz0Var.setCanceledOnTouchOutside(true);
                this.o0.setOnDismissListener(new uu(this, (byte) 0));
                dz0Var.show();
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
    }

    public final void Z(boolean z) {
        nm.r(this.n0);
        fv fvVar = this.l0;
        if (z) {
            fvVar.h0.a(false, 0.0f);
            this.l0.h0.a(true, 0.3f);
            nm.i3(this.n0, 100L);
            return;
        }
        fvVar.h0.a(true, 1.0f);
    }

    @Override
    public final void a(my myVar, qge qgeVar) {
        String str;
        String str2;
        ld6 ld6Var;
        String lowerCase;
        if (qgeVar != null && (str = qgeVar.b) != null) {
            dz0 dz0Var = this.M;
            ev evVar = null;
            if (dz0Var != null) {
                dz0Var.dismiss();
                this.M = null;
            }
            int lastIndexOf = str.lastIndexOf(35);
            boolean z = false;
            if (lastIndexOf != -1) {
                boolean isEmpty = TextUtils.isEmpty(myVar.I.cached_page.url);
                j2d j2dVar = myVar.I;
                if (!isEmpty) {
                    lowerCase = j2dVar.cached_page.url.toLowerCase();
                } else {
                    lowerCase = j2dVar.url.toLowerCase();
                }
                try {
                    str2 = URLDecoder.decode(str.substring(lastIndexOf + 1), "UTF-8");
                } catch (Exception unused) {
                    str2 = "";
                }
                if (lastIndexOf == 0 || str.toLowerCase().contains(lowerCase)) {
                    z = true;
                    T(str2, true);
                }
            } else {
                str2 = null;
            }
            if (!z) {
                kx kxVar = this.d;
                if (kxVar != null && (ld6Var = this.b) != null) {
                    evVar = new ev(this, kxVar, ld6Var);
                }
                O(str, str2, evVar);
            }
        }
    }

    public final void a0() {
        LaunchActivity launchActivity;
        FrameLayout frameLayout;
        if (this.a0 && (launchActivity = LaunchActivity.N1) != null && !launchActivity.isFinishing()) {
            boolean e = this.y0[0].e();
            k[] kVarArr = this.y0;
            if (e) {
                if (kVarArr[0].getWebView() != null) {
                    frameLayout = this.y0[0].f;
                } else {
                    return;
                }
            } else {
                k kVar = kVarArr[0];
                j2d j2dVar = kVar.c.I;
                frameLayout = kVar;
                if (j2dVar == null) {
                    return;
                }
            }
            new u41(frameLayout, null).G(2131623982, 4, nm.S2(ki6.M0(2131752817, null), -1, 0, new ju(this, (byte) 8), null)).k(true);
        }
    }

    @Override
    public final boolean b(my myVar, TL_iv.PageBlock pageBlock) {
        int indexOf;
        List list;
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && eVar.getParentActivity() != null) {
            if ((pageBlock instanceof TL_iv.pageBlockVideo) && !ly.g(myVar.I, pageBlock)) {
                list = Collections.singletonList(pageBlock);
                indexOf = 0;
            } else {
                ArrayList arrayList = new ArrayList(myVar.f);
                indexOf = myVar.f.indexOf(pageBlock);
                list = arrayList;
            }
            PhotoViewer s0 = PhotoViewer.s0();
            s0.U1(null, this.Q, null);
            if (s0.n1(null, null, null, null, null, null, null, indexOf, new nx(this, list), null, 0L, 0L, 0L, true, new tx(this, myVar.I, list), null)) {
                k();
                return true;
            }
        }
        return false;
    }

    public final void b0(boolean z) {
        float f;
        this.u0.setVisibility(0);
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.d1;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.c1 = ofFloat;
        ofFloat.addUpdateListener(new qu(this, (byte) 1));
        this.c1.addListener(new y7(this, z, (byte) 2));
        this.c1.setDuration(320L);
        this.c1.setInterpolator(h63.h);
        this.c1.start();
    }

    public final void c0(int i, Object obj, boolean z) {
        int M;
        int i2;
        int i3;
        int i4;
        int color;
        int v0;
        int v02;
        boolean z2;
        boolean z3;
        if (obj != null) {
            if (((obj instanceof j2d) && ((j2d) obj).cached_page != null) || (obj instanceof ix)) {
                int i5 = 1;
                if (!z && i != 0) {
                    k[] kVarArr = this.y0;
                    k kVar = kVarArr[1];
                    kVarArr[1] = kVarArr[0];
                    kVarArr[0] = kVar;
                    this.l0.i();
                    this.e1.a(this.y0[0].getBackgroundColor(), true);
                    this.f1.a(this.y0[1].getBackgroundColor(), true);
                    ay ayVar = this.O;
                    if (ayVar != null) {
                        ayVar.z();
                    }
                    int indexOfChild = this.k0.indexOfChild(this.y0[0]);
                    int indexOfChild2 = this.k0.indexOfChild(this.y0[1]);
                    if (i == 1) {
                        if (indexOfChild < indexOfChild2) {
                            this.k0.removeView(this.y0[0]);
                            this.k0.addView(this.y0[0], indexOfChild2);
                        }
                    } else if (indexOfChild2 < indexOfChild) {
                        this.k0.removeView(this.y0[0]);
                        this.k0.addView(this.y0[0], indexOfChild);
                    }
                    this.z0 = new AnimatorSet();
                    this.y0[0].setVisibility(0);
                    if (i == 1) {
                        i4 = 0;
                    } else {
                        i4 = 1;
                    }
                    k kVar2 = this.y0[i4];
                    if (this.O == null) {
                        color = 0;
                    } else {
                        color = this.p0.getColor();
                    }
                    kVar2.setBackgroundColor(color);
                    this.y0[i4].setLayerType(2, null);
                    if (i == 1) {
                        k kVar3 = this.y0[0];
                        Point point = nm.q;
                        kVar3.setTranslationX(point.x);
                        this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[0], View.TRANSLATION_X, point.x, 0.0f));
                    } else if (i == -1) {
                        this.y0[0].setTranslationX(0.0f);
                        this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[1], View.TRANSLATION_X, 0.0f, nm.q.x));
                    }
                    this.z0.setDuration(320L);
                    this.z0.setInterpolator(h63.h);
                    this.z0.addListener(new c(this, i4));
                    this.j0.f = true;
                    fv fvVar = this.l0;
                    k kVar4 = this.y0[0];
                    if (kVar4 != null && fna.q0) {
                        v0 = kVar4.getBackgroundColor();
                    } else {
                        v0 = aje.v0(null, aje.yl, false);
                    }
                    fvVar.setMenuColors(v0);
                    fv fvVar2 = this.l0;
                    k kVar5 = this.y0[0];
                    if (kVar5 != null && fna.q0) {
                        v02 = kVar5.getActionBarColor();
                    } else {
                        v02 = aje.v0(null, aje.yl, false);
                    }
                    fvVar2.d(v02, true);
                    fv fvVar3 = this.l0;
                    k kVar6 = this.y0[0];
                    if (kVar6 != null && kVar6.d()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fvVar3.setIsTonsite(z2);
                    fv fvVar4 = this.l0;
                    k kVar7 = this.y0[0];
                    if (kVar7 != null && kVar7.c()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    fvVar4.setIsLocal(z3);
                    AnimatorSet animatorSet = this.z0;
                    Objects.requireNonNull(animatorSet);
                    nm.h3(new lu(animatorSet, (byte) 0));
                }
                if (!z) {
                    this.T0.e(true);
                }
                my myVar = this.y0[z ? 1 : 0].c;
                if (z) {
                    obj = h50.g(2, this.h0);
                }
                this.y0[z ? 1 : 0].a();
                if (obj instanceof j2d) {
                    j2d j2dVar = (j2d) obj;
                    this.y0[z ? 1 : 0].setWeb(null);
                    this.y0[z ? 1 : 0].setType(0);
                    fhc fhcVar = j2dVar.cached_page;
                    myVar.K = fhcVar.rtl;
                    myVar.I = j2dVar;
                    int size = fhcVar.blocks.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        TL_iv.PageBlock pageBlock = j2dVar.cached_page.blocks.get(i6);
                        if (i6 == 0) {
                            pageBlock.first = true;
                            if (pageBlock instanceof TL_iv.pageBlockCover) {
                                TL_iv.pageBlockCover pageblockcover = (TL_iv.pageBlockCover) pageBlock;
                                TL_iv.RichText t = t(0, pageblockcover);
                                TL_iv.RichText t2 = t(1, pageblockcover);
                                if (((t != null && !(t instanceof TL_iv.textEmpty)) || (t2 != null && !(t2 instanceof TL_iv.textEmpty))) && size > 1) {
                                    TL_iv.PageBlock pageBlock2 = j2dVar.cached_page.blocks.get(1);
                                    if (pageBlock2 instanceof TL_iv.pageBlockChannel) {
                                        myVar.J = (TL_iv.pageBlockChannel) pageBlock2;
                                    }
                                }
                            }
                        } else if (i6 == 1 && myVar.J != null) {
                        }
                        if (i6 == size - 1) {
                            i3 = i6;
                        } else {
                            i3 = 0;
                        }
                        myVar.F(myVar, pageBlock, 0, 0, i3);
                    }
                    myVar.f();
                    if (this.h0.size() != 1 && i != -1) {
                        tb6 tb6Var = this.y0[z ? 1 : 0].d;
                        ay ayVar2 = this.O;
                        if (ayVar2 == null) {
                            i5 = 0;
                        }
                        if (ayVar2 != null) {
                            i2 = nm.M(32.0f);
                        } else {
                            i2 = 0;
                        }
                        tb6Var.g1(i5, i2);
                    } else {
                        SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("articles", 0);
                        String str = "article" + j2dVar.id;
                        int i7 = sharedPreferences.getInt(str, -1);
                        boolean z4 = sharedPreferences.getBoolean(str.concat("r"), true);
                        Point point2 = nm.q;
                        if (point2.x <= point2.y) {
                            i5 = 0;
                        }
                        if (z4 == i5) {
                            M = sharedPreferences.getInt(str.concat("o"), 0) - this.y0[z ? 1 : 0].b.getPaddingTop();
                        } else {
                            M = nm.M(10.0f);
                        }
                        if (i7 != -1) {
                            this.y0[z ? 1 : 0].d.g1(i7, M);
                        }
                    }
                } else if (obj instanceof ix) {
                    this.y0[z ? 1 : 0].setType(1);
                    this.y0[z ? 1 : 0].f();
                    this.y0[z ? 1 : 0].setWeb((ix) obj);
                }
                if (!z) {
                    j(null);
                }
                g0(false);
                d0();
            }
        }
    }

    public final void d(int i, String str) {
        S();
        nz0 nz0Var = new nz0();
        nz0Var.x = str;
        this.h0.add(nz0Var);
        this.l0.h(false);
        c0(i, nz0Var, false);
    }

    public final void d0() {
        k[] kVarArr;
        k kVar;
        float translationX;
        boolean z;
        boolean z2;
        k kVar2;
        float f;
        boolean z3;
        boolean z4;
        if (this.l0 != null && (kVar = (kVarArr = this.y0)[0]) != null && kVarArr[1] != null) {
            int visibility = kVar.getVisibility();
            float f2 = 0.0f;
            if (visibility != 0) {
                translationX = 0.0f;
            } else {
                translationX = 1.0f - (this.y0[0].getTranslationX() / this.y0[0].getWidth());
            }
            float f3 = 1.0f - translationX;
            fv fvVar = this.l0;
            fvVar.d[0] = this.y0[0].getProgress();
            fvVar.invalidate();
            fv fvVar2 = this.l0;
            fvVar2.d[1] = this.y0[1].getProgress();
            fvVar2.invalidate();
            this.l0.setTransitionProgress(f3);
            fv fvVar3 = this.l0;
            if (!fvVar3.d0 && !fvVar3.a0) {
                ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                if (articleViewer$WindowView.e || articleViewer$WindowView.f) {
                    boolean G = G();
                    ArrayList arrayList = this.h0;
                    if (!G && arrayList.size() <= 1) {
                        this.l0.T.a();
                        this.l0.setBackButtonCached(false);
                    } else {
                        if (!this.y0[0].s && arrayList.size() <= 1) {
                            f = 0.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (this.y0[1].s || arrayList.size() > 2) {
                            f2 = 1.0f;
                        }
                        float V1 = nm.V1(f, f2, f3);
                        this.l0.Q.c(false, 1.0f - V1);
                        this.l0.T.a();
                        fv fvVar4 = this.l0;
                        if (V1 > 0.5f) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        fvVar4.setBackButtonCached(z3);
                    }
                    this.l0.setHasForward(this.y0[0].w);
                    this.l0.setIsLocal(this.y0[0].c());
                    fv fvVar5 = this.l0;
                    if (this.y0[0].getWebView() != null && this.y0[0].getWebView().b) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    fvVar5.setIsLoaded(z4);
                }
            }
            fv fvVar6 = this.l0;
            int actionBarColor = this.y0[0].getActionBarColor();
            ArticleViewer$WindowView articleViewer$WindowView2 = this.j0;
            if (!articleViewer$WindowView2.e && !articleViewer$WindowView2.f) {
                z = false;
            } else {
                z = true;
            }
            fvVar6.b(0, this.e1.a(actionBarColor, z));
            fv fvVar7 = this.l0;
            int actionBarColor2 = this.y0[1].getActionBarColor();
            ArticleViewer$WindowView articleViewer$WindowView3 = this.j0;
            if (!articleViewer$WindowView3.e && !articleViewer$WindowView3.f) {
                z2 = false;
            } else {
                z2 = true;
            }
            fvVar7.b(1, this.f1.a(actionBarColor2, z2));
            this.l0.d(ro2.f(f3, this.y0[0].getActionBarColor(), this.y0[1].getActionBarColor()), false);
            fv fvVar8 = this.l0;
            int i = (translationX > 0.5f ? 1 : (translationX == 0.5f ? 0 : -1));
            k[] kVarArr2 = this.y0;
            if (i > 0) {
                kVar2 = kVarArr2[0];
            } else {
                kVar2 = kVarArr2[1];
            }
            fvVar8.setMenuType(kVar2.a);
            ay ayVar = this.O;
            if (ayVar != null) {
                ayVar.c.invalidate();
                return;
            }
            ArticleViewer$WindowView articleViewer$WindowView4 = this.j0;
            if (articleViewer$WindowView4 != null) {
                articleViewer$WindowView4.invalidate();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kv kvVar;
        xa7 messageObject;
        if (i == yv7.j2) {
            xa7 xa7Var = (xa7) objArr[0];
            if (this.y0 != null) {
                int i3 = 0;
                while (true) {
                    k[] kVarArr = this.y0;
                    if (i3 < kVarArr.length) {
                        int childCount = kVarArr[i3].b.getChildCount();
                        for (int i4 = 0; i4 < childCount; i4++) {
                            View childAt = this.y0[i3].b.getChildAt(i4);
                            if (childAt instanceof kv) {
                                ((kv) childAt).a(true);
                            }
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            }
        } else if (i != yv7.h2 && i != yv7.i2) {
            if (i == yv7.g2) {
                Integer num = (Integer) objArr[0];
                if (this.y0 != null) {
                    int i5 = 0;
                    while (true) {
                        k[] kVarArr2 = this.y0;
                        if (i5 < kVarArr2.length) {
                            int childCount2 = kVarArr2[i5].b.getChildCount();
                            int i6 = 0;
                            while (true) {
                                if (i6 < childCount2) {
                                    View childAt2 = this.y0[i5].b.getChildAt(i6);
                                    if ((childAt2 instanceof kv) && (messageObject = (kvVar = (kv) childAt2).getMessageObject()) != null && messageObject.j1() == num.intValue()) {
                                        xa7 xa7Var2 = MediaController.x().y0;
                                        if (xa7Var2 != null) {
                                            messageObject.b0 = xa7Var2.b0;
                                            messageObject.i0 = xa7Var2.i0;
                                            messageObject.j0 = xa7Var2.j0;
                                            kvVar.b();
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            i5++;
                        } else {
                            return;
                        }
                    }
                }
            } else if (i == yv7.r4 && this.y0 != null) {
                int i7 = 0;
                while (true) {
                    k[] kVarArr3 = this.y0;
                    if (i7 < kVarArr3.length) {
                        int childCount3 = kVarArr3[i7].b.getChildCount();
                        for (int i8 = 0; i8 < childCount3; i8++) {
                            View childAt3 = this.y0[i7].b.getChildAt(i8);
                            if (childAt3 instanceof dx) {
                                ((dx) childAt3).e.invalidate();
                            } else {
                                childAt3.invalidate();
                            }
                        }
                        i7++;
                    } else {
                        return;
                    }
                }
            }
        } else if (this.y0 != null) {
            int i9 = 0;
            while (true) {
                k[] kVarArr4 = this.y0;
                if (i9 < kVarArr4.length) {
                    int childCount4 = kVarArr4[i9].b.getChildCount();
                    for (int i10 = 0; i10 < childCount4; i10++) {
                        View childAt4 = this.y0[i9].b.getChildAt(i10);
                        if (childAt4 instanceof kv) {
                            kv kvVar2 = (kv) childAt4;
                            if (kvVar2.getMessageObject() != null) {
                                kvVar2.a(true);
                            }
                        }
                    }
                    i9++;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean e(j2d j2dVar, String str, int i) {
        S();
        this.h0.add(j2dVar);
        this.l0.h(false);
        c0(i, j2dVar, false);
        return T(str, false);
    }

    public final void f0() {
        int i;
        int size;
        boolean z;
        boolean z2;
        float f;
        if (this.y0[0].e()) {
            if (this.y0[0].getWebView() == null) {
                i = 0;
            } else {
                i = this.y0[0].getWebView().getSearchIndex();
            }
            if (this.y0[0].getWebView() == null) {
                size = 0;
            } else {
                size = this.y0[0].getWebView().getSearchCount();
            }
        } else {
            i = this.K;
            size = this.I.size();
        }
        ImageView imageView = this.v0;
        if (size > 0 && i != 0) {
            z = true;
        } else {
            z = false;
        }
        imageView.setEnabled(z);
        ImageView imageView2 = this.w0;
        if (size > 0 && i != size - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        imageView2.setEnabled(z2);
        ImageView imageView3 = this.v0;
        float f2 = 0.5f;
        if (imageView3.isEnabled()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        imageView3.setAlpha(f);
        ImageView imageView4 = this.w0;
        if (imageView4.isEnabled()) {
            f2 = 1.0f;
        }
        imageView4.setAlpha(f2);
        this.x0.a();
        if (size < 0) {
            this.x0.setText("");
            return;
        }
        vo voVar = this.x0;
        if (size == 0) {
            voVar.setText(ki6.M0(2131747736, null));
        } else if (size == 1) {
            voVar.setText(ki6.M0(2131747392, null));
        } else {
            voVar.setText(String.format(ki6.J0(size, "CountOfResults"), Integer.valueOf(i + 1), Integer.valueOf(size)));
        }
    }

    public final void g0(boolean z) {
        boolean z2;
        boolean z3 = false;
        this.l0.g(0, this.y0[0].getTitle(), z);
        this.l0.f(0, this.y0[0].getSubtitle());
        fv fvVar = this.l0;
        if (this.y0[0].e() && this.y0[0].getWebView() != null && this.y0[0].getWebView().I) {
            z2 = true;
        } else {
            z2 = false;
        }
        fvVar.e(0, z2);
        this.l0.g(1, this.y0[1].getTitle(), z);
        this.l0.f(1, this.y0[1].getSubtitle());
        fv fvVar2 = this.l0;
        if (this.y0[1].e() && this.y0[1].getWebView() != null && this.y0[1].getWebView().I) {
            z3 = true;
        }
        fvVar2.e(1, z3);
    }

    public final void h() {
        this.O0 = false;
        jx jxVar = this.P0;
        if (jxVar != null) {
            this.j0.removeCallbacks(jxVar);
            this.P0 = null;
        }
        jx jxVar2 = this.Q0;
        if (jxVar2 != null) {
            this.j0.removeCallbacks(jxVar2);
            this.Q0 = null;
        }
    }

    public final void j(ou ouVar) {
        if (this.N0 == nm.M(56.0f)) {
            if (ouVar != null) {
                ouVar.run();
                return;
            }
            return;
        }
        ValueAnimator duration = ValueAnimator.ofObject(new IntEvaluator(), Integer.valueOf(this.N0), Integer.valueOf(nm.M(56.0f))).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new qu(this, (byte) 0));
        duration.addListener(new g0(ouVar, (byte) 13));
        if (ouVar != null) {
            duration.setDuration(duration.getDuration() / 2);
        }
        duration.start();
    }

    public final void k() {
        long j;
        gx gxVar;
        qx qxVar = this.y0[0].b;
        if (qxVar != null && this.a0) {
            float measuredHeight = qxVar.getMeasuredHeight() / 2.0f;
            Uri uri = null;
            float f = 0.0f;
            gx gxVar2 = null;
            for (int i = 0; i < qxVar.getChildCount(); i++) {
                View childAt = qxVar.getChildAt(i);
                if (childAt instanceof gx) {
                    float measuredHeight2 = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop();
                    if (gxVar2 == null || Math.abs(measuredHeight - measuredHeight2) < Math.abs(measuredHeight - f)) {
                        gxVar2 = (gx) childAt;
                        f = measuredHeight2;
                    }
                }
            }
            boolean z = PhotoViewer.s0().f;
            if (z || ((gxVar = this.y) != null && gxVar != gxVar2 && this.x != null)) {
                VideoPlayerHolderBase videoPlayerHolderBase = this.x;
                if (videoPlayerHolderBase != null) {
                    gx gxVar3 = this.y;
                    long j2 = gxVar3.P.video_id;
                    hx a = hx.a(videoPlayerHolderBase, gxVar3);
                    gxVar3.c(a);
                    this.H.k(j2, a);
                    gx gxVar4 = this.y;
                    hx hxVar = gxVar4.Q;
                    if (hxVar != null) {
                        Bitmap bitmap = hxVar.b;
                        if (bitmap != null) {
                            gxVar4.e.d0(bitmap);
                        }
                        this.y.e(false);
                    }
                    this.x.release(null);
                }
                this.x = null;
                this.y = null;
            }
            if (!z && gxVar2 != null) {
                int i2 = gx.c0;
                kp5 kp5Var = gxVar2.a;
                if (gxVar2.S != null && kp5Var.x == null) {
                    kp5Var.x = new fx(gxVar2).with(gxVar2.n);
                    TLRPC.Document document = gxVar2.S;
                    for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                        if (document.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i3);
                            gxVar2.h.a(tL_documentAttributeVideo.w / tL_documentAttributeVideo.h, 0);
                        }
                    }
                    j2d j2dVar = gxVar2.b.I;
                    if (j2dVar != null) {
                        uri = bi4.d(((l) kp5Var).b0, j2dVar, document);
                    }
                    if (uri != null) {
                        VideoPlayerHolderBase videoPlayerHolderBase2 = kp5Var.x;
                        hx hxVar2 = gxVar2.Q;
                        if (hxVar2 == null) {
                            j = 0;
                        } else {
                            j = hxVar2.a;
                        }
                        videoPlayerHolderBase2.seekTo(j);
                        kp5Var.x.preparePlayer(uri, true, 1.0f);
                        kp5Var.x.play();
                    }
                }
                this.y = gxVar2;
            }
        }
    }

    public final void l(boolean z, boolean z2) {
        if (this.P != null && !this.Y0 && this.Z) {
            int i = 0;
            if (this.d0 != 0 && Math.abs(this.f0 - System.currentTimeMillis()) >= 500) {
                Runnable runnable = this.e0;
                if (runnable != null) {
                    runnable.run();
                    this.e0 = null;
                }
                this.d0 = (byte) 0;
            }
            if (this.d0 == 0) {
                ay ayVar = this.O;
                if (ayVar != null) {
                    ayVar.a(false);
                    return;
                }
                if (this.T.getVisibility() == 0) {
                    if (this.S != null) {
                        this.T.setVisibility(4);
                        this.W.onCustomViewHidden();
                        this.T.removeView(this.S);
                        this.S = null;
                    } else {
                        awf awfVar = this.J0;
                        if (awfVar != null && awfVar.a0) {
                            awfVar.a0 = false;
                            awfVar.m();
                            awfVar.l(false);
                        }
                    }
                    if (!z2) {
                        return;
                    }
                }
                if (this.T0.w()) {
                    this.T0.e(false);
                    return;
                }
                fv fvVar = this.l0;
                if (fvVar.a0) {
                    fvVar.h(false);
                } else if (fvVar.d0) {
                    fvVar.k(false);
                } else {
                    if (this.K0 != 0) {
                        ConnectionsManager.getInstance(this.b0).cancelRequest(this.K0, true);
                        this.K0 = 0;
                        Z(false);
                    }
                    if (this.L0 != 0) {
                        ConnectionsManager.getInstance(this.b0).cancelRequest(this.L0, true);
                        this.L0 = 0;
                        Z(false);
                    }
                    S();
                    if (z && !z2) {
                        ArrayList arrayList = this.h0;
                        if (arrayList.size() >= 2) {
                            Object n = rh4.n(1, arrayList);
                            if (n instanceof ix) {
                                ((ix) n).a();
                            }
                            if (n instanceof j2d) {
                                jvf.o((j2d) n);
                            }
                            c0(-1, arrayList.get(arrayList.size() - 1), false);
                            return;
                        }
                    }
                    yv7.f(this.b0).n(this, yv7.g2);
                    yv7.f(this.b0).n(this, yv7.h2);
                    yv7.f(this.b0).n(this, yv7.i2);
                    yv7.f(this.b0).n(this, yv7.j2);
                    yv7.f(this.b0).n(this, yv7.r4);
                    z86 z86Var = this.Z0;
                    if (z86Var != null) {
                        z86Var.a();
                        this.Z0 = null;
                    }
                    this.Q = null;
                    try {
                        dz0 dz0Var = this.o0;
                        if (dz0Var != null) {
                            dz0Var.dismiss();
                            this.o0 = null;
                        }
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, property, 0.0f), ObjectAnimator.ofFloat(this.k0, property, 0.0f), ObjectAnimator.ofFloat(this.j0, View.TRANSLATION_X, 0.0f, nm.M(56.0f)));
                    this.d0 = (byte) 2;
                    this.e0 = new ju(this, (byte) 6);
                    animatorSet.setDuration(150L);
                    animatorSet.setInterpolator(this.g0);
                    animatorSet.addListener(new jv(this, (byte) 1));
                    this.f0 = System.currentTimeMillis();
                    this.k0.setLayerType(2, null);
                    animatorSet.start();
                    while (true) {
                        xo6 xo6Var = this.H;
                        if (i < xo6Var.m()) {
                            hx hxVar = (hx) xo6Var.n(i);
                            Bitmap bitmap = hxVar.b;
                            if (bitmap != null) {
                                bitmap.recycle();
                                hxVar.b = null;
                            }
                            i++;
                        } else {
                            xo6Var.b();
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void p() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h0;
            if (i < arrayList.size()) {
                Object obj = arrayList.get(i);
                if (obj instanceof ix) {
                    k kVar = this.y0[0];
                    if (kVar != null && kVar.O == obj) {
                        ((ix) obj).c(kVar);
                    }
                    k kVar2 = this.y0[1];
                    if (kVar2 != null && kVar2.O == obj) {
                        ((ix) obj).c(kVar2);
                    }
                    ((ix) obj).a();
                } else if (obj instanceof j2d) {
                    jvf.o((j2d) obj);
                }
                i++;
            } else {
                arrayList.clear();
                q();
                return;
            }
        }
    }

    public final void q() {
        ArticleViewer$WindowView articleViewer$WindowView;
        ArrayList arrayList;
        if (this.P != null && (articleViewer$WindowView = this.j0) != null) {
            if (this.O == null) {
                try {
                    if (articleViewer$WindowView.getParent() != null) {
                        ((WindowManager) this.P.getSystemService("window")).removeViewImmediate(this.j0);
                    }
                    this.j0 = null;
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
            int i = 0;
            while (true) {
                int size = this.R.size();
                arrayList = this.R;
                if (i >= size) {
                    break;
                }
                ((h) arrayList.get(i)).a(true);
                i++;
            }
            arrayList.clear();
            try {
                this.P.getWindow().clearFlags(128);
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
            this.P = null;
            this.Q = null;
            h1 = null;
        }
    }

    public l() {
        this.R = new ArrayList();
        this.c0 = 1;
        this.g0 = new DecelerateInterpolator(1.5f);
        this.h0 = new ArrayList();
        this.A0 = new Paint();
        this.B0 = new Paint();
        this.C0 = new Paint();
        this.E0 = new Paint();
        this.O0 = false;
        this.P0 = null;
        this.Q0 = null;
        this.W0 = new cp(new int[]{yv7.r, yv7.s});
        this.X0 = new ie[2];
        this.b1 = -1;
        ju juVar = new ju(this, (byte) 1);
        h63 h63Var = h63.h;
        this.e1 = new rm(juVar, 320L, h63Var);
        this.f1 = new rm(new ju(this, (byte) 4), 320L, h63Var);
        this.N = false;
        this.O = null;
    }
}
