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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tlgen.TLMethod_messages_getWebPage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class o extends up5 implements tw7 {
    public static Paint A1;
    public static Paint B1;
    public static Paint D1;
    public static TextPaint i1;
    public static TextPaint j1;
    public static TextPaint k1;
    public static TextPaint l1;
    public static TextPaint m1;
    public static TextPaint n1;
    public static TextPaint o1;
    public static TextPaint p1;
    public static Paint q1;
    public static Paint r1;
    public static Paint s1;
    public static Paint t1;
    public static Paint u1;
    public static Paint v1;
    public static Paint w1;
    public static Paint x1;
    public static Paint y1;
    public static Paint z1;
    public boolean A0;
    public final Paint B0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout C0;
    public TextView D0;
    public Rect E0;
    public tcd F0;
    public tcd G0;
    public int H0;
    public int I0;
    public int J0;
    public final boolean K;
    public int K0;
    public final px L;
    public boolean L0;
    public Activity M;
    public xw M0;
    public org.telegram.ui.ActionBar.e N;
    public xw N0;
    public final ArrayList O;
    public su O0;
    public View P;
    public int P0;
    public FrameLayout Q;
    public qyb Q0;
    public TextureView R;
    public qyb R0;
    public gy S;
    public qo8 S0;
    public WebChromeClient.CustomViewCallback T;
    public final qo T0;
    public WindowInsets U;
    public final kd[] U0;
    public boolean V;
    public boolean V0;
    public boolean W;
    public i96 W0;
    public boolean X;
    public um7 X0;
    public int Y;
    public int Y0;
    public int Z;
    public ValueAnimator Z0;
    public byte a0;
    public float a1;
    public Runnable b0;
    public final fm b1;
    public long c0;
    public final fm c1;
    public final DecelerateInterpolator d0;
    public final ArrayList e0;
    public WindowManager.LayoutParams f0;
    public ArticleViewer$WindowView g0;
    public a h0;
    public tu i0;
    public ib j0;
    public xt k0;
    public ry0 l0;
    public Paint m0;
    public Drawable n0;
    public Paint o0;
    public boolean p0;
    public float q0;
    public b6 r0;
    public ImageView s0;
    public ImageView t0;
    public jo u0;
    public m[] v0;
    public AnimatorSet w0;
    public final Paint x0;
    public final Paint y0;
    public final Paint z0;
    public static final HashSet d1 = new HashSet();
    public static volatile o e1 = null;
    public static final b f1 = new so("innerTranslationX", (byte) 0);
    public static final TextPaint g1 = new TextPaint(1);
    public static final kx h1 = new kx();
    public static final WeakHashMap C1 = new WeakHashMap();

    public o(org.telegram.ui.ActionBar.e eVar) {
        this.O = new ArrayList();
        this.Z = 1;
        this.d0 = new DecelerateInterpolator(1.5f);
        this.e0 = new ArrayList();
        this.x0 = new Paint();
        this.y0 = new Paint();
        this.z0 = new Paint();
        this.B0 = new Paint();
        this.L0 = false;
        this.M0 = null;
        this.N0 = null;
        this.T0 = new qo(new int[]{xw7.r, xw7.s});
        this.U0 = new kd[2];
        this.Y0 = -1;
        xt xtVar = new xt(this, (byte) 1);
        a73 a73Var = a73.h;
        this.b1 = new fm(xtVar, 320L, a73Var);
        this.c1 = new fm(new xt(this, (byte) 4), 320L, a73Var);
        this.K = true;
        this.L = new px(this, eVar);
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

    public static android.text.TextPaint B(defpackage.up5 r21, org.telegram.tgnet.tl.TL_iv.RichText r22, org.telegram.tgnet.tl.TL_iv.RichText r23, org.telegram.tgnet.tl.TL_iv.PageBlock r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.B(up5, org.telegram.tgnet.tl.TL_iv$RichText, org.telegram.tgnet.tl.TL_iv$RichText, org.telegram.tgnet.tl.TL_iv$PageBlock):android.text.TextPaint");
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
        if (e1 != null) {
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
        if (!(pageBlock instanceof sx) && !(pageBlock instanceof ux)) {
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

    public static boolean M(qx qxVar) {
        boolean z;
        TL_iv.PageBlock w = w(qxVar.a);
        if (w instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                return true;
            }
        } else if (w instanceof qx) {
            qx qxVar2 = (qx) w;
            TL_iv.PageBlock w2 = w(qxVar2.b);
            if (w2 instanceof TL_iv.pageBlockDetails) {
                TL_iv.pageBlockDetails pageblockdetails2 = (TL_iv.pageBlockDetails) w2;
                if (!pageblockdetails2.open) {
                    pageblockdetails2.open = true;
                    z = true;
                    if (!M(qxVar2) || z) {
                        return true;
                    }
                }
            }
            z = false;
            if (!M(qxVar2)) {
            }
            return true;
        }
        return false;
    }

    public static void R(up5 up5Var) {
        if (up5Var.b != null || up5Var.f != null) {
            View view = up5Var.f;
            up5Var.c.e(true);
            up5Var.b = null;
            up5Var.d = null;
            up5Var.f = null;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public static void c(String str, int i, FrameLayout frameLayout, px pxVar, k0c k0cVar) {
        String r = vw0.r(str);
        long e = znc.h(i).e();
        pia.B(i).q0(nia.a(e, r));
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
        tL_message.peer_id = tL_peerUser;
        tL_peerUser.user_id = e;
        TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
        tL_message.from_id = tL_peerUser2;
        tL_peerUser2.user_id = e;
        tL_message.message = r;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
        tL_message.media = tL_messageMediaWebPage;
        tL_messageMediaWebPage.webpage = new TLRPC.TL_webPage();
        TLRPC.WebPage webPage = tL_message.media.webpage;
        webPage.url = r;
        webPage.display_url = r;
        xw7.f(i).k(xw7.J1, new fc7(i, tL_message, false, false));
        new j41(frameLayout, k0cVar).Q(2131624189, 36, bm.R2(wi6.M0(2131742314, null), -1, 0, new hu(pxVar, e, (byte) 0), null)).k(true);
    }

    public static void e0(up5 up5Var) {
        TextPaint textPaint = o1;
        if (textPaint != null) {
            textPaint.setColor(p0c.v0(null, p0c.A6, false));
        }
        TextPaint textPaint2 = p1;
        if (textPaint2 != null) {
            textPaint2.setColor(p0c.v0(null, p0c.A6, false));
        }
        TextPaint textPaint3 = i1;
        if (textPaint3 != null) {
            textPaint3.setColor(p0c.v0(null, p0c.A6, false));
        }
        TextPaint textPaint4 = k1;
        if (textPaint4 != null) {
            textPaint4.setColor(p0c.v0(null, p0c.A6, false));
        }
        TextPaint textPaint5 = l1;
        if (textPaint5 != null) {
            textPaint5.setColor(-1);
        }
        TextPaint textPaint6 = m1;
        if (textPaint6 != null) {
            textPaint6.setColor(p0c.v0(null, p0c.A6, false));
        }
        TextPaint textPaint7 = n1;
        if (textPaint7 != null) {
            textPaint7.setColor(p0c.v0(null, p0c.s6, false));
        }
        TextPaint textPaint8 = j1;
        if (textPaint8 != null) {
            textPaint8.setColor(p0c.v0(null, p0c.s6, false));
        }
        o(up5Var, true);
        kx kxVar = h1;
        kx.a(up5Var, kxVar.d);
        kx.a(up5Var, kxVar.e);
        kx.a(up5Var, kxVar.g);
        kx.a(up5Var, kxVar.f);
        kx.a(up5Var, kxVar.h);
        kx.a(up5Var, kxVar.i);
        kx.a(up5Var, kxVar.j);
        kx.a(up5Var, kxVar.k);
        kx.a(up5Var, kxVar.l);
        kx.a(up5Var, kxVar.m);
        kx.a(up5Var, kxVar.n);
        kx.a(up5Var, kxVar.t);
        kx.a(up5Var, kxVar.s);
        kx.a(up5Var, kxVar.q);
        kx.a(up5Var, kxVar.r);
        kx.a(up5Var, kxVar.u);
        kx.a(up5Var, kxVar.w);
        kx.a(up5Var, kxVar.x);
        kx.a(up5Var, kxVar.b);
        kx.a(up5Var, kxVar.c);
        kx.a(up5Var, kxVar.o);
        kx.a(up5Var, kxVar.p);
        kx.a(up5Var, kxVar.v);
        kx.a(up5Var, kxVar.y);
        kx.a(up5Var, kxVar.z);
        kx.a(up5Var, kxVar.A);
    }

    public static SpannableStringBuilder f(int i, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) wi6.M0(i, null));
        return spannableStringBuilder;
    }

    public static CharSequence g(up5 up5Var, ay ayVar, yw ywVar) {
        StaticLayout staticLayout;
        if (ywVar != null && (staticLayout = ywVar.d) != null) {
            SpannableStringBuilder spannableStringBuilder = ywVar.E;
            if (spannableStringBuilder != null) {
                return spannableStringBuilder;
            }
            CharSequence text = staticLayout.getText();
            if (!(text instanceof Spannable)) {
                return text;
            }
            Spannable spannable = (Spannable) text;
            dyb[] dybVarArr = (dyb[]) spannable.getSpans(0, spannable.length(), dyb.class);
            SpannableStringBuilder spannableStringBuilder2 = text;
            if (dybVarArr != null) {
                spannableStringBuilder2 = text;
                if (dybVarArr.length != 0) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannable);
                    for (dyb dybVar : dybVarArr) {
                        int spanStart = spannableStringBuilder3.getSpanStart(dybVar);
                        int spanEnd = spannableStringBuilder3.getSpanEnd(dybVar);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            spannableStringBuilder3.setSpan(new ol(up5Var, ayVar, dybVar, (byte) 1), spanStart, spanEnd, 33);
                        }
                    }
                    ywVar.E = spannableStringBuilder3;
                    spannableStringBuilder2 = spannableStringBuilder3;
                }
            }
            return spannableStringBuilder2;
        }
        return null;
    }

    public static TL_iv.PageBlock h0(TL_iv.PageBlock pageBlock, qx qxVar) {
        if (pageBlock instanceof sx) {
            sx sxVar = (sx) pageBlock;
            sx sxVar2 = new sx();
            sxVar2.a = sxVar.a;
            sxVar2.b = sxVar.b;
            sxVar2.c = sxVar.c;
            sxVar2.d = h0(sxVar.d, qxVar);
            return sxVar2;
        } else if (pageBlock instanceof ux) {
            ux uxVar = (ux) pageBlock;
            ux uxVar2 = new ux();
            uxVar2.a = uxVar.a;
            uxVar2.b = uxVar.b;
            uxVar2.c = uxVar.c;
            uxVar2.d = h0(uxVar.d, qxVar);
            return uxVar2;
        } else {
            return qxVar;
        }
    }

    public static boolean i(defpackage.up5 r25, defpackage.ay r26, android.view.MotionEvent r27, android.view.View r28, defpackage.yw r29, int r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.i(up5, ay, android.view.MotionEvent, android.view.View, yw, int, int):boolean");
    }

    public static yw m(up5 up5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, ay ayVar) {
        return n(up5Var, view, charSequence, richText, i, i2, pageBlock, Layout.Alignment.ALIGN_NORMAL, 0, ayVar);
    }

    public static defpackage.yw n(defpackage.up5 r19, android.view.View r20, java.lang.CharSequence r21, org.telegram.tgnet.tl.TL_iv.RichText r22, int r23, int r24, org.telegram.tgnet.tl.TL_iv.PageBlock r25, android.text.Layout.Alignment r26, int r27, defpackage.ay r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.n(up5, android.view.View, java.lang.CharSequence, org.telegram.tgnet.tl.TL_iv$RichText, int, int, org.telegram.tgnet.tl.TL_iv$PageBlock, android.text.Layout$Alignment, int, ay):yw");
    }

    public static void o(up5 up5Var, boolean z) {
        int i;
        if (s1 == null) {
            s1 = new Paint();
            r1 = new Paint();
            Paint paint = new Paint(1);
            u1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            u1.setStrokeWidth(bm.M(1.0f));
            Paint paint2 = new Paint();
            v1 = paint2;
            paint2.setStyle(style);
            v1.setStrokeWidth(bm.M(1.0f) / 2.0f);
            w1 = new Paint();
            x1 = new Paint();
            y1 = new Paint();
            z1 = new Paint(1);
            A1 = new Paint(1);
            q1 = new Paint();
            t1 = new Paint();
            B1 = new Paint(1);
        } else if (!z) {
            return;
        }
        int v0 = p0c.v0(null, p0c.X5, false);
        float green = Color.green(v0) * 0.7152f;
        float A = o40.A(Color.blue(v0), 0.0722f, green + (Color.red(v0) * 0.2126f), 255.0f);
        Paint paint3 = A1;
        if (A <= 0.705f) {
            i = -3041234;
        } else {
            i = -6551;
        }
        paint3.setColor(i);
        Paint paint4 = z1;
        int i2 = p0c.E6;
        paint4.setColor(p0c.v0(null, i2, false) & 872415231);
        z1.setPathEffect(kd6.c());
        y1.setColor(p0c.v0(null, i2, false) & 872415231);
        y1.setPathEffect(kd6.c());
        Paint paint5 = v1;
        int i3 = p0c.e6;
        paint5.setColor(p0c.v0(null, i3, false));
        u1.setColor(p0c.v0(null, i3, false));
        q1.setColor(251658240);
        t1.setColor(p0c.v0(null, p0c.X6, false));
        B1.setColor(p0c.v0(null, i2, false) & 872415231);
        B1.setPathEffect(kd6.c());
        int v02 = p0c.v0(null, p0c.G6, false);
        int red = Color.red(v02);
        int green2 = Color.green(v02);
        int blue = Color.blue(v02);
        x1.setColor(Color.argb(20, red, green2, blue));
        w1.setColor(Color.argb(34, red, green2, blue));
        int v03 = p0c.v0(null, i2, false);
        r1.setColor(Color.argb(20, Color.red(v03), Color.green(v03), Color.blue(v03)));
        s1.setColor(p0c.v0(null, p0c.Fd, false));
    }

    public static void r(Canvas canvas, up5 up5Var, TL_iv.PageBlock pageBlock, int i) {
        int i2;
        int M;
        int M2;
        if (pageBlock != null && up5Var != null && s1 != null) {
            int i3 = 0;
            if (pageBlock.bottom) {
                i2 = bm.M(6.0f);
            } else {
                i2 = 0;
            }
            int i4 = i - i2;
            int i5 = pageBlock.quoteLevels;
            if (i5 == 0) {
                if (pageBlock.level > 0) {
                    canvas.drawRect(bm.M(18.0f), 0.0f, bm.M(2.0f) + M2, i4, s1);
                    return;
                }
                return;
            }
            while (i5 != 0) {
                if ((i5 & 1) != 0) {
                    canvas.drawRect(bm.M((i3 * 14) + 18), 0.0f, bm.M(2.0f) + M, i4, s1);
                }
                i5 >>>= 1;
                i3++;
            }
        }
    }

    public static void s(defpackage.up5 r2, android.graphics.Canvas r3, defpackage.pyb r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.s(up5, android.graphics.Canvas, pyb, int):void");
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

    public static o u() {
        o oVar;
        o oVar2 = e1;
        if (oVar2 == null) {
            synchronized (o.class) {
                oVar = e1;
                if (oVar == null) {
                    oVar = new o();
                    e1 = oVar;
                }
            }
            return oVar;
        }
        return oVar2;
    }

    public static View v(View view) {
        lh9 lh9Var;
        if (view instanceof uv) {
            lh9 lh9Var2 = ((uv) view).d;
            if (lh9Var2 != null) {
                return v(lh9Var2.a);
            }
            return view;
        } else if ((view instanceof xv) && (lh9Var = ((xv) view).d) != null) {
            return v(lh9Var.a);
        } else {
            return view;
        }
    }

    public static TL_iv.PageBlock w(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof sx) {
            TL_iv.PageBlock pageBlock2 = ((sx) pageBlock).d;
            if (pageBlock2 != null) {
                return w(pageBlock2);
            }
            return pageBlock2;
        } else if (pageBlock instanceof ux) {
            TL_iv.PageBlock pageBlock3 = ((ux) pageBlock).d;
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

    public static CharSequence z(up5 up5Var, TLRPC.WebPage webPage, View view, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock, int i) {
        boolean z;
        int i2;
        dyb dybVar;
        dyb dybVar2;
        TextPaint textPaint = null;
        if (richText2 == null) {
            return null;
        }
        if (richText2 instanceof TL_iv.textFixed) {
            return z(up5Var, webPage, view, richText, ((TL_iv.textFixed) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textItalic) {
            return z(up5Var, webPage, view, richText, ((TL_iv.textItalic) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textBold) {
            return z(up5Var, webPage, view, richText, ((TL_iv.textBold) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textUnderline) {
            return z(up5Var, webPage, view, richText, ((TL_iv.textUnderline) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textStrike) {
            return z(up5Var, webPage, view, richText, ((TL_iv.textStrike) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textEmail) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z(up5Var, webPage, view, richText, ((TL_iv.textEmail) richText2).text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
            if (spannableStringBuilder.length() != 0) {
                if (metricAffectingSpanArr == null || metricAffectingSpanArr.length == 0) {
                    textPaint = B(up5Var, richText, richText2, pageBlock);
                }
                spannableStringBuilder.setSpan(new dyb(textPaint, "mailto:" + C(richText2)), 0, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = 0;
        if (richText2 instanceof TL_iv.textUrl) {
            TL_iv.textUrl texturl = (TL_iv.textUrl) richText2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z(up5Var, webPage, view, richText, texturl.text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr2 = (MetricAffectingSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), MetricAffectingSpan.class);
            if (metricAffectingSpanArr2 == null || metricAffectingSpanArr2.length == 0) {
                textPaint = B(up5Var, richText, richText2, pageBlock);
            }
            if (texturl.webpage_id != 0) {
                dybVar2 = new dyb(textPaint, C(richText2));
            } else {
                dybVar2 = new dyb(textPaint, C(richText2));
            }
            if (spannableStringBuilder2.length() != 0) {
                spannableStringBuilder2.setSpan(dybVar2, 0, spannableStringBuilder2.length(), 33);
            }
            return spannableStringBuilder2;
        } else if (richText2 instanceof TL_iv.textPlain) {
            return ((TL_iv.textPlain) richText2).text;
        } else {
            if (richText2 instanceof TL_iv.textAnchor) {
                TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText2;
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(z(up5Var, webPage, view, richText, textanchor.text, pageBlock, i));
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
                        CharSequence z2 = z(up5Var, webPage, view, richText, richText3, pageBlock, i);
                        int A = A(x);
                        int length = spannableStringBuilder4.length();
                        spannableStringBuilder4.append(z2);
                        if (A != 0 && !(z2 instanceof SpannableStringBuilder)) {
                            if ((A & 8) == 0 && (A & 512) == 0) {
                                if (length != spannableStringBuilder4.length()) {
                                    TextPaint B = B(up5Var, richText, x, pageBlock);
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
                                    dybVar = new dyb(B(up5Var, richText, x, pageBlock), C);
                                } else {
                                    dybVar = new dyb(B(up5Var, richText, x, pageBlock), C);
                                }
                                if (length != spannableStringBuilder4.length()) {
                                    spannableStringBuilder4.setSpan(dybVar, length, spannableStringBuilder4.length(), 33);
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
                    return z(up5Var, webPage, view, richText, ((TL_iv.textSubscript) richText2).text, pageBlock, i);
                } else {
                    if (richText2 instanceof TL_iv.textSuperscript) {
                        return z(up5Var, webPage, view, richText, ((TL_iv.textSuperscript) richText2).text, pageBlock, i);
                    }
                    if (richText2 instanceof TL_iv.textMarked) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(z(up5Var, webPage, view, richText, ((TL_iv.textMarked) richText2).text, pageBlock, i));
                        MetricAffectingSpan[] metricAffectingSpanArr3 = (MetricAffectingSpan[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), MetricAffectingSpan.class);
                        if (spannableStringBuilder5.length() != 0) {
                            if (metricAffectingSpanArr3 == null || metricAffectingSpanArr3.length == 0) {
                                textPaint = B(up5Var, richText, richText2, pageBlock);
                            }
                            ?? metricAffectingSpan3 = new MetricAffectingSpan();
                            metricAffectingSpan3.a = textPaint;
                            spannableStringBuilder5.setSpan(metricAffectingSpan3, 0, spannableStringBuilder5.length(), 33);
                        }
                        return spannableStringBuilder5;
                    } else if (richText2 instanceof TL_iv.textSpoiler) {
                        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(z(up5Var, webPage, view, richText, ((TL_iv.textSpoiler) richText2).text, pageBlock, i));
                        if (spannableStringBuilder6.length() != 0) {
                            ?? obj = new Object();
                            obj.a |= 256;
                            spannableStringBuilder6.setSpan(new hzb(obj, 0), 0, spannableStringBuilder6.length(), 33);
                        }
                        return spannableStringBuilder6;
                    } else if (richText2 instanceof TL_iv.textPhone) {
                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(z(up5Var, webPage, view, richText, ((TL_iv.textPhone) richText2).text, pageBlock, i));
                        MetricAffectingSpan[] metricAffectingSpanArr4 = (MetricAffectingSpan[]) spannableStringBuilder7.getSpans(0, spannableStringBuilder7.length(), MetricAffectingSpan.class);
                        if (spannableStringBuilder7.length() != 0) {
                            if (metricAffectingSpanArr4 == null || metricAffectingSpanArr4.length == 0) {
                                textPaint = B(up5Var, richText, richText2, pageBlock);
                            }
                            spannableStringBuilder7.setSpan(new dyb(textPaint, "tel:" + C(richText2)), 0, spannableStringBuilder7.length(), 33);
                        }
                        return spannableStringBuilder7;
                    } else if (richText2 instanceof TL_iv.textImage) {
                        TL_iv.textImage textimage = (TL_iv.textImage) richText2;
                        TLRPC.Document a = zx.a(webPage, textimage.document_id);
                        TLRPC.Photo e = zx.e(webPage, textimage.photo_id);
                        if (a != null) {
                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("*");
                            int M = bm.M(textimage.w);
                            int M2 = bm.M(textimage.h);
                            int abs = Math.abs(i);
                            if (M > abs) {
                                M2 = (int) (M2 * (abs / M));
                                M = abs;
                            }
                            if (view != null) {
                                int i7 = p0c.X5;
                                ((o) up5Var).getClass();
                                if (bm.B(p0c.v0(null, i7, false)) <= 0.705f) {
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
                                imageReceiver.K0 = true;
                                if (z3) {
                                    imageReceiver.h1 = new cub((byte) 19);
                                }
                                imageReceiver.X(gu5.b(a), str2, gu5.c(uf4.y(a.thumbs, 90, false, null, false), a), str2, null, -1L, null, webPage, 1);
                                spannableStringBuilder8.setSpan(replacementSpan, 0, spannableStringBuilder8.length(), 33);
                            }
                            return spannableStringBuilder8;
                        } else if (e instanceof ccd) {
                            ccd ccdVar = (ccd) e;
                            SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder("*");
                            int M3 = bm.M(textimage.w);
                            int M4 = bm.M(textimage.h);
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
                                imageReceiver2.K0 = true;
                                dcd.g(ccdVar, imageReceiver2, new vc((byte) 10));
                                spannableStringBuilder9.setSpan(replacementSpan2, 0, spannableStringBuilder9.length(), 33);
                            }
                            return spannableStringBuilder9;
                        }
                    } else if (richText2 instanceof TL_iv.textMath) {
                        TL_iv.textMath textmath = (TL_iv.textMath) richText2;
                        if (textmath.bitmap == null && !textmath.tried) {
                            textmath.tried = true;
                            s66 a2 = s66.a(textmath.source, bm.M(20.0f), true);
                            if (a2 != null) {
                                textmath.w = a2.b;
                                textmath.h = a2.c;
                                textmath.depth = a2.d;
                                textmath.bitmap = a2.a;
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
                            int i10 = p0c.A6;
                            ((o) up5Var).getClass();
                            spannableStringBuilder10.setSpan(new ayb(view, bitmap, i8, i9, p0c.v0(null, i10, false), textmath.depth), 0, spannableStringBuilder10.length(), 33);
                            String str4 = textmath.source;
                            if (str4 != null && !str4.isEmpty()) {
                                spannableStringBuilder10.setSpan(new vyb(textmath.source), 0, spannableStringBuilder10.length(), 33);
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
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.g0;
        px pxVar = this.L;
        boolean z2 = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            a aVar = this.h0;
            if (pxVar != null) {
                x = pxVar.J * pxVar.c.getWidth();
            } else {
                x = aVar.getX();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = aVar.getMeasuredWidth() - x;
            if (pxVar != null) {
                animatorSet.playTogether(pxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.h0, View.TRANSLATION_X, aVar.getMeasuredWidth()), ObjectAnimator.ofFloat(this.g0, f1, aVar.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / aVar.getMeasuredWidth()) * measuredWidth), 250));
            animatorSet.setInterpolator(a73.h);
            animatorSet.addListener(new d(this));
            animatorSet.start();
            this.V0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        articleViewer$WindowView.e = true;
        articleViewer$WindowView.h = this.K0;
        this.v0[1].setVisibility(0);
        this.v0[1].setAlpha(1.0f);
        this.v0[1].setTranslationX(0.0f);
        m mVar = this.v0[0];
        if (pxVar == null) {
            color = 0;
        } else {
            color = this.m0.getColor();
        }
        mVar.setBackgroundColor(color);
        c0(-1, arrayList.get(arrayList.size() - 2), true);
        m mVar2 = this.v0[0];
        mVar2.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar2.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.v0[0], View.TRANSLATION_X, mVar2.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(a73.h);
        animatorSet2.addListener(new e(this));
        animatorSet2.start();
        tu tuVar = this.i0;
        m mVar3 = this.v0[0];
        if (mVar3 != null && hqa.q0) {
            v0 = mVar3.getBackgroundColor();
        } else {
            v0 = p0c.v0(null, p0c.yl, false);
        }
        tuVar.setMenuColors(v0);
        tu tuVar2 = this.i0;
        m mVar4 = this.v0[0];
        if (mVar4 != null && hqa.q0) {
            v02 = mVar4.getActionBarColor();
        } else {
            v02 = p0c.v0(null, p0c.yl, false);
        }
        tuVar2.d(v02, true);
        tu tuVar3 = this.i0;
        m mVar5 = this.v0[0];
        if (mVar5 != null && mVar5.d()) {
            z = true;
        } else {
            z = false;
        }
        tuVar3.setIsTonsite(z);
        tu tuVar4 = this.i0;
        m mVar6 = this.v0[0];
        if (mVar6 != null && mVar6.c()) {
            z2 = true;
        }
        tuVar4.setIsLocal(z2);
        this.V0 = true;
    }

    public final void E(int i) {
        int color;
        int v0;
        int v02;
        boolean z;
        float x;
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.g0;
        px pxVar = this.L;
        boolean z2 = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            a aVar = this.h0;
            if (pxVar != null) {
                x = pxVar.J * pxVar.c.getWidth();
            } else {
                x = aVar.getX();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = aVar.getMeasuredWidth() - x;
            if (pxVar != null) {
                animatorSet.playTogether(pxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.h0, View.TRANSLATION_X, aVar.getMeasuredWidth()), ObjectAnimator.ofFloat(this.g0, f1, aVar.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / aVar.getMeasuredWidth()) * measuredWidth), 250));
            animatorSet.setInterpolator(a73.h);
            animatorSet.addListener(new f(this));
            animatorSet.start();
            this.V0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        this.v0[1].setVisibility(0);
        this.v0[1].setAlpha(1.0f);
        this.v0[1].setTranslationX(0.0f);
        m mVar = this.v0[0];
        if (pxVar == null) {
            color = 0;
        } else {
            color = this.m0.getColor();
        }
        mVar.setBackgroundColor(color);
        c0(-1, arrayList.get(i), true);
        m mVar2 = this.v0[0];
        mVar2.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar2.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.v0[0], View.TRANSLATION_X, mVar2.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(a73.h);
        animatorSet2.addListener(new g(this, i));
        animatorSet2.start();
        tu tuVar = this.i0;
        m mVar3 = this.v0[0];
        if (mVar3 != null && hqa.q0) {
            v0 = mVar3.getBackgroundColor();
        } else {
            v0 = p0c.v0(null, p0c.yl, false);
        }
        tuVar.setMenuColors(v0);
        tu tuVar2 = this.i0;
        m mVar4 = this.v0[0];
        if (mVar4 != null && hqa.q0) {
            v02 = mVar4.getActionBarColor();
        } else {
            v02 = p0c.v0(null, p0c.yl, false);
        }
        tuVar2.d(v02, true);
        tu tuVar3 = this.i0;
        m mVar5 = this.v0[0];
        if (mVar5 != null && mVar5.d()) {
            z = true;
        } else {
            z = false;
        }
        tuVar3.setIsTonsite(z);
        tu tuVar4 = this.i0;
        m mVar6 = this.v0[0];
        if (mVar6 != null && mVar6.c()) {
            z2 = true;
        }
        tuVar4.setIsLocal(z2);
        this.V0 = true;
    }

    public final boolean G() {
        ArrayList arrayList = this.e0;
        if (arrayList.size() <= 0 || !(arrayList.get(0) instanceof TLRPC.WebPage)) {
            return false;
        }
        return true;
    }

    public final void K() {
        this.W = false;
        int i = 0;
        while (true) {
            m[] mVarArr = this.v0;
            if (i < mVarArr.length) {
                mVarArr[i].a();
                i++;
            } else {
                try {
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
        this.M.getWindow().clearFlags(128);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.O;
            if (i2 < arrayList.size()) {
                ((j) arrayList.get(i2)).a(false);
                i2++;
            } else {
                this.h0.post(new xt(this, (byte) 11));
                xw7.f(this.Y).k(xw7.f1, new Object[0]);
                return;
            }
        }
    }

    public final boolean L(fc7 fc7Var, TLRPC.TL_webPage tL_webPage, String str, String str2) {
        TLRPC.TL_webPage tL_webPage2;
        boolean z;
        int lastIndexOf;
        String substring;
        boolean z2;
        ?? r5;
        String str3;
        int i;
        String lowerCase;
        TL_iv.Page page;
        if (this.M == null) {
            return false;
        }
        px pxVar = this.L;
        if (pxVar == null && this.W) {
            return false;
        }
        org.telegram.ui.ActionBar.e eVar = this.N;
        if (eVar != null && (eVar.getParentLayout() instanceof ActionBarLayout)) {
            bm.x1((ActionBarLayout) this.N.getParentLayout());
        }
        if (fc7Var != null) {
            if (tL_webPage == null) {
                tL_webPage2 = fc7Var.k.media.webpage;
            } else {
                tL_webPage2 = tL_webPage;
            }
            if (tL_webPage2 != null && (page = tL_webPage2.cached_page) != null && page.local != null) {
                z = true;
            } else {
                z = false;
            }
            for (int i2 = 0; i2 < fc7Var.k.entities.size(); i2++) {
                TLRPC.MessageEntity messageEntity = fc7Var.k.entities.get(i2);
                if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                    try {
                        String str4 = fc7Var.k.message;
                        int i3 = messageEntity.offset;
                        String lowerCase2 = str4.substring(i3, messageEntity.length + i3).toLowerCase();
                        if (!TextUtils.isEmpty(tL_webPage2.cached_page.url)) {
                            lowerCase = tL_webPage2.cached_page.url.toLowerCase();
                        } else {
                            lowerCase = tL_webPage2.url.toLowerCase();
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
                        zf4.g(e, true);
                    }
                }
            }
            substring = null;
        } else if (str != null && (lastIndexOf = str.lastIndexOf(35)) != -1) {
            substring = str.substring(lastIndexOf + 1);
            tL_webPage2 = tL_webPage;
            z = false;
        } else {
            tL_webPage2 = tL_webPage;
            z = false;
            substring = null;
        }
        ArrayList arrayList = this.e0;
        if (pxVar != null && !arrayList.isEmpty()) {
            z2 = z;
            r5 = 1;
        } else {
            z2 = z;
            r5 = 0;
        }
        if (r5 == 0) {
            arrayList.clear();
            this.h0.setTranslationX(0.0f);
            if (pxVar != null) {
                pxVar.J = 0.0f;
                pxVar.c.invalidate();
                pxVar.u();
                pxVar.r();
            }
            this.h0.setTranslationY(0.0f);
            this.v0[0].setTranslationY(0.0f);
            this.v0[0].setTranslationX(0.0f);
            this.v0[1].setTranslationX(0.0f);
            this.v0[0].setAlpha(1.0f);
            this.g0.setInnerTranslationX(0.0f);
            this.v0[0].f();
            V(bm.M(56.0f));
        }
        if (pxVar != null && vw0.R0) {
            pxVar.a.d();
        }
        if (tL_webPage2 != null) {
            boolean e2 = e(tL_webPage2, substring, r5);
            if (!z2) {
                if (!e2 && substring != null) {
                    str3 = substring;
                } else {
                    str3 = null;
                }
                TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
                tLMethod_messages_getWebPage.url = tL_webPage2.url;
                TL_iv.Page page2 = tL_webPage2.cached_page;
                if (!(page2 instanceof TL_iv.TL_pagePart_layer82) && !page2.part) {
                    tLMethod_messages_getWebPage.hash = tL_webPage2.hash;
                } else {
                    tLMethod_messages_getWebPage.hash = 0;
                }
                if (fc7Var != null) {
                    i = fc7Var.K1;
                } else {
                    i = znc.t0;
                }
                int i4 = i;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod_messages_getWebPage, new lu((o) this, i4, tL_webPage2, fc7Var, (boolean) r5, str3));
            }
        } else {
            d(r5, str2);
        }
        tu tuVar = this.i0;
        if (tuVar != null && r5 == 0) {
            tuVar.setIsLocal(this.v0[0].c());
        }
        this.U = null;
        if (pxVar != null) {
            if (r5 == 0) {
                bm.F2(this.g0);
                pxVar.d = this.g0;
                pxVar.A();
                pxVar.c.addView(this.g0, n6f.c(-1.0f, -1));
            }
        } else if (!this.W) {
            WindowManager windowManager = (WindowManager) this.M.getSystemService("window");
            if (this.X) {
                try {
                    windowManager.removeView(this.g0);
                } catch (Exception unused) {
                }
            }
            try {
                WindowManager.LayoutParams layoutParams = this.f0;
                layoutParams.flags = -2013200384;
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                this.g0.setFocusable(false);
                this.h0.setFocusable(false);
                windowManager.addView(this.g0, this.f0);
            } catch (Exception e3) {
                zf4.g(e3, true);
                return false;
            }
        } else {
            this.f0.flags &= -17;
            ((WindowManager) this.M.getSystemService("window")).updateViewLayout(this.g0, this.f0);
        }
        this.W = true;
        this.a0 = (byte) 1;
        if (r5 == 0) {
            if (pxVar != null) {
                if (r5 != 0) {
                    pxVar.a.e();
                } else if (!pxVar.h) {
                    pxVar.q(pxVar.b);
                    pxVar.o();
                }
            } else {
                this.g0.setAlpha(0.0f);
                this.h0.setAlpha(0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                ArticleViewer$WindowView articleViewer$WindowView = this.g0;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.h0, property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.g0, View.TRANSLATION_X, bm.M(56.0f), 0.0f));
                this.b0 = new xt(this, (byte) 9);
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(this.d0);
                animatorSet.addListener(new xu(this));
                this.c0 = System.currentTimeMillis();
                bm.g3(new ch2(this, animatorSet, (byte) 27));
            }
        }
        this.h0.setLayerType(2, null);
        return true;
    }

    public final void N(long j, TLRPC.User user) {
        if (user != null && (this.M instanceof LaunchActivity)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            bundle.putString("botUser", "webpage" + j);
            ((LaunchActivity) this.M).v0(new zv1(bundle), false, true);
            l(false, true);
        }
    }

    public final void O(String str, String str2, su suVar) {
        Activity activity = this.M;
        if (activity != null && !activity.isFinishing()) {
            m mVar = this.v0[0];
            if (mVar != null && mVar.c()) {
                String M0 = wi6.M0(2131747375, null);
                int indexOf = M0.indexOf("%");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(M0, str));
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(new URLSpan(str), indexOf, str.length() + indexOf, 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, this.M);
                String M02 = wi6.M0(2131747372, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                deVar.U = spannableStringBuilder;
                deVar.i0 = false;
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.j(wi6.M0(2131747410, null), new mu(this, str, str2, suVar, (byte) 0));
                alertDialog$Builder.o();
                return;
            }
            P(str, str2, suVar);
        }
    }

    public final void P(String str, String str2, su suVar) {
        px pxVar;
        su suVar2 = this.O0;
        if (suVar2 != null) {
            suVar2.a(false);
        }
        this.O0 = suVar;
        if (this.H0 != 0) {
            ConnectionsManager.getInstance(this.Y).cancelRequest(this.H0, false);
            this.H0 = 0;
        }
        boolean[] zArr = new boolean[1];
        if (s11.n(this.M, str, false)) {
            if (this.e0.isEmpty() && (pxVar = this.L) != null) {
                pxVar.a(false);
                return;
            }
            return;
        }
        nu nuVar = new nu(this, str, zArr, suVar);
        int i = this.J0 + 1;
        this.J0 = i;
        Z(true);
        TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
        tLMethod_messages_getWebPage.url = str;
        tLMethod_messages_getWebPage.hash = 0;
        this.H0 = ConnectionsManager.getInstance(this.Y).sendRequest(tLMethod_messages_getWebPage, new ou(this, i, suVar, str2, nuVar, tLMethod_messages_getWebPage));
        if (suVar != null) {
            suVar.b = new um7(this, i, suVar, (byte) 5);
            suVar.d();
        }
    }

    public final void Q() {
        int v0;
        int v02;
        TextView textView = this.D0;
        if (textView != null) {
            int i = p0c.c6;
            tx9 d0 = p0c.d0(p0c.v0(null, i, false), 2, -1);
            n1c M = r1c.M(i);
            textView.setBackground(d0);
            r1c.j(textView, d0, null, M, null);
            r1c.X(this.D0, p0c.y8, null);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.C0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            r1c.h(p0c.A8, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
        ImageView imageView = this.s0;
        if (imageView != null) {
            r1c.s(imageView, p0c.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.s0;
            int i2 = p0c.t8;
            r1c.R(imageView2, p0c.d0(p0c.v0(null, i2, false), 1, -1), null, r1c.M(i2), null);
        }
        ImageView imageView3 = this.t0;
        if (imageView3 != null) {
            r1c.s(imageView3, p0c.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView4 = this.t0;
            int i3 = p0c.t8;
            r1c.R(imageView4, p0c.d0(p0c.v0(null, i3, false), 1, -1), null, r1c.M(i3), null);
        }
        jo joVar = this.u0;
        if (joVar != null) {
            r1c.U(joVar, p0c.A6, null);
        }
        tu tuVar = this.i0;
        if (tuVar != null) {
            m mVar = this.v0[0];
            if (mVar != null && hqa.q0) {
                v0 = mVar.getBackgroundColor();
            } else {
                v0 = p0c.v0(null, p0c.yl, false);
            }
            tuVar.setMenuColors(v0);
            tu tuVar2 = this.i0;
            m mVar2 = this.v0[0];
            if (mVar2 != null && hqa.q0) {
                v02 = mVar2.getActionBarColor();
            } else {
                v02 = p0c.v0(null, p0c.yl, false);
            }
            tuVar2.d(v02, true);
        }
        this.m0.setColor(p0c.v0(null, p0c.yl, false));
    }

    public final void S() {
        int K0;
        int i;
        boolean z = false;
        m mVar = this.v0[0];
        if (mVar.c.F != null && (K0 = mVar.d.K0()) != -1) {
            View m = this.v0[0].d.m(K0);
            if (m != null) {
                i = m.getTop();
            } else {
                i = 0;
            }
            String str = "article" + this.v0[0].c.F.id;
            SharedPreferences.Editor putInt = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).edit().putInt(str, K0).putInt(str.concat("o"), i);
            String concat = str.concat("r");
            Point point = bm.q;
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
            Integer num2 = (Integer) this.v0[0].c.h.get(lowerCase2);
            if (num2 != null) {
                TL_iv.textAnchor textanchor = (TL_iv.textAnchor) this.v0[0].c.r.get(lowerCase2);
                if (textanchor != null) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    boolean isEmpty = TextUtils.isEmpty(this.v0[0].c.F.cached_page.url);
                    m[] mVarArr = this.v0;
                    if (!isEmpty) {
                        lowerCase = mVarArr[0].c.F.cached_page.url.toLowerCase();
                    } else {
                        lowerCase = mVarArr[0].c.F.url.toLowerCase();
                    }
                    pageblockparagraph.text = dcd.d(textanchor.text, lowerCase, lowerCase2);
                    this.v0[0].c.getClass();
                    int I = ay.I(pageblockparagraph);
                    cj9 x = this.v0[0].c.x(null, I);
                    View view = x.a;
                    this.v0[0].c.H(I, x, pageblockparagraph, 0, 0, false);
                    ry0 j = vu8.j(this.M, false, 1, null);
                    j.t0 = false;
                    j.u0 = false;
                    LinearLayout linearLayout = new LinearLayout(this.M);
                    linearLayout.setOrientation(1);
                    qyb qybVar = new qyb();
                    this.R0 = qybVar;
                    qybVar.Q(linearLayout);
                    this.R0.D = new vu(this, (byte) 1);
                    ac acVar = new ac(this.M, (byte) 11);
                    acVar.setTextSize(1, 16.0f);
                    acVar.setTypeface(bm.o());
                    acVar.setText(wi6.M0(2131748864, null));
                    if (this.v0[0].c.H) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    acVar.setGravity(i | 16);
                    acVar.setTextColor(p0c.v0(null, p0c.A6, false));
                    acVar.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                    linearLayout.addView(acVar, new LinearLayout.LayoutParams(-1, bm.M(48.0f) + 1));
                    view.setTag("bottomSheet");
                    linearLayout.addView(view, n6f.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                    bzb m = this.R0.m(this.M);
                    k9a k9aVar = new k9a(this, this.M, linearLayout, (byte) 1);
                    j.x0 = new qu(this, (byte) 0);
                    k9aVar.addView(linearLayout, -1, -2);
                    k9aVar.addView(m, -1, -2);
                    j.N = k9aVar;
                    if (this.Q0.w()) {
                        this.Q0.e(false);
                    }
                    this.J = j;
                    Y(j);
                    return true;
                } else if (num2.intValue() >= 0 && num2.intValue() < this.v0[0].c.e.size()) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) this.v0[0].c.e.get(num2.intValue());
                    TL_iv.PageBlock w = w(pageBlock);
                    if ((w instanceof qx) && M((qx) w)) {
                        this.v0[0].c.M();
                        this.v0[0].c.f();
                    }
                    int indexOf = this.v0[0].c.d.indexOf(pageBlock);
                    if (indexOf != -1) {
                        num2 = Integer.valueOf(indexOf);
                    }
                    Integer num3 = (Integer) this.v0[0].c.n.get(lowerCase2);
                    if (num3 != null) {
                        if (num3.intValue() == -1) {
                            this.v0[0].c.getClass();
                            int I2 = ay.I(pageBlock);
                            cj9 x2 = this.v0[0].c.x(null, I2);
                            this.v0[0].c.H(I2, x2, pageBlock, 0, 0, false);
                            x2.a.measure(View.MeasureSpec.makeMeasureSpec(this.v0[0].b.getMeasuredWidth(), 1073741824), 0);
                            Integer num4 = (Integer) this.v0[0].c.n.get(lowerCase2);
                            if (num4.intValue() != -1) {
                                num = num4;
                            }
                        } else {
                            num = num3;
                        }
                    }
                    if (this.v0[0].c.J) {
                        num2 = Integer.valueOf(num2.intValue() + 1);
                    }
                    if (z) {
                        iza izaVar = new iza(this.v0[0].getContext());
                        izaVar.a = num2.intValue();
                        izaVar.s = (-bm.M(56.0f)) - num.intValue();
                        this.v0[0].d.v0(izaVar);
                        return true;
                    }
                    this.v0[0].d.g1(num2.intValue(), (-bm.M(56.0f)) - num.intValue());
                    return true;
                }
            }
        }
        return false;
    }

    public final void U(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.U(int):void");
    }

    public final void V(int i) {
        tu tuVar = this.i0;
        if (tuVar != null && !tuVar.U && !tuVar.a0) {
            int j = Utilities.j(i, bm.M(56.0f), bm.M(24.0f));
            this.K0 = j;
            this.i0.setHeight(j);
            this.Q0.x = this.K0;
            int i2 = 0;
            while (true) {
                m[] mVarArr = this.v0;
                if (i2 < mVarArr.length) {
                    mVarArr[i2].b.setTopGlowOffset(this.K0);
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
        px pxVar;
        i96 i96Var = this.W0;
        if (i96Var != null) {
            i96Var.a();
            this.W0 = null;
        }
        this.W0 = LaunchActivity.d0();
        this.N = eVar;
        if (!(eVar instanceof r54)) {
            i = eVar.getCurrentAccount();
        } else {
            i = znc.t0;
        }
        this.Y = i;
        xw7.f(i).b(this, xw7.g2);
        xw7.f(this.Y).b(this, xw7.h2);
        xw7.f(this.Y).b(this, xw7.i2);
        xw7.f(this.Y).b(this, xw7.j2);
        xw7.f(this.Y).b(this, xw7.q4);
        Activity activity2 = this.M;
        if (activity2 != activity && (activity2 == null || !this.K || (pxVar = this.L) == null || pxVar.e == null)) {
            this.M = activity;
            this.a = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).getInt("font_type", 0);
            o(this, false);
            this.m0 = new Paint();
            this.n0 = activity.getResources().getDrawable(2131231628);
            this.o0 = new Paint();
            ArticleViewer$WindowView articleViewer$WindowView = new ArticleViewer$WindowView(this, activity);
            this.g0 = articleViewer$WindowView;
            articleViewer$WindowView.setWillNotDraw(false);
            this.g0.setClipChildren(true);
            this.g0.setFocusable(false);
            a aVar = new a(this, activity);
            this.h0 = aVar;
            this.g0.addView(aVar, n6f.e(-1, -1, 51));
            if (this.L == null) {
                this.g0.setFitsSystemWindows(true);
                this.h0.setOnApplyWindowInsetsListener(new tt((byte) 0));
            }
            FrameLayout frameLayout = new FrameLayout(activity);
            this.Q = frameLayout;
            frameLayout.setBackgroundColor(-16777216);
            this.Q.setVisibility(4);
            this.g0.addView(this.Q, n6f.c(-1.0f, -1));
            gy gyVar = new gy(activity);
            this.S = gyVar;
            gyVar.setVisibility(0);
            this.S.setBackgroundColor(-16777216);
            this.Q.addView(this.S, n6f.e(-1, -1, 17));
            this.R = new TextureView(activity);
            this.v0 = new m[2];
            int i4 = 0;
            while (true) {
                m[] mVarArr = this.v0;
                if (i4 >= mVarArr.length) {
                    break;
                }
                m mVar = new m(this, activity);
                mVarArr[i4] = mVar;
                if (i4 == 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                mVar.setVisibility(i3);
                this.h0.addView(mVar, n6f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
                mVar.b.setOnItemLongClickListener(new wt(this));
                mVar.b.setOnItemClickListener(new defpackage.o(this, mVar, (byte) 14));
                i4++;
            }
            this.h0.addView(new FrameLayout(activity), n6f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
            this.x0.setColor(-16777216);
            this.y0.setColor(-16777216);
            this.B0.setColor(-14408666);
            this.z0.setColor(-16777216);
            tu tuVar = new tu(this, activity);
            this.i0 = tuVar;
            if (this.L != null) {
                z = true;
            } else {
                z = false;
            }
            tuVar.f0 = z;
            this.h0.addView(tuVar, n6f.e(-1, -2, 48));
            this.i0.setOnClickListener(new defpackage.t(this, activity, (byte) 17));
            this.i0.c0.addTextChangedListener(new d7(this, (byte) 1));
            ib ibVar = new ib(activity);
            this.j0 = ibVar;
            ibVar.setOpenProgress(0.0f);
            this.j0.x.l(new defpackage.y(this, (byte) 3));
            this.h0.addView(this.j0, n6f.c(-1.0f, -1));
            this.k0 = new xt(this, (byte) 0);
            this.i0.M.setOnClickListener(new vt(this, (byte) 2));
            this.i0.M.setOnLongClickListener(new yt(this, (byte) 0));
            this.i0.setMenuListener(new y0(this, activity, (byte) 2));
            this.i0.P.setOnClickListener(new vt(this, (byte) 3));
            b6 b6Var = new b6(this.M, (byte) 1);
            this.r0 = b6Var;
            b6Var.setOnTouchListener(new s8((byte) 14));
            this.r0.setWillNotDraw(false);
            this.r0.setTranslationY(bm.M(51.0f));
            this.r0.setVisibility(4);
            this.r0.setFocusable(true);
            this.r0.setFocusableInTouchMode(true);
            this.r0.setClickable(true);
            this.r0.setPadding(0, bm.M(3.0f), 0, 0);
            this.h0.addView(this.r0, n6f.e(-1, 51, 80));
            new r46(this.g0, false, new ut(this, (byte) 0));
            ImageView imageView = new ImageView(this.M);
            this.s0 = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            this.s0.setImageResource(2131232188);
            ImageView imageView2 = this.s0;
            int i5 = p0c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            r1c.s(imageView2, i5, null, mode);
            ImageView imageView3 = this.s0;
            int i6 = p0c.t8;
            r1c.R(imageView3, p0c.d0(p0c.v0(null, i6, false), 1, -1), null, r1c.M(i6), null);
            this.r0.addView(this.s0, n6f.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
            this.s0.setOnClickListener(new vt(this, (byte) 0));
            this.s0.setContentDescription(wi6.M0(2131754774, null));
            ImageView imageView4 = new ImageView(this.M);
            this.t0 = imageView4;
            imageView4.setScaleType(scaleType);
            this.t0.setImageResource(2131232187);
            r1c.s(this.t0, i5, null, mode);
            r1c.R(this.t0, p0c.d0(p0c.v0(null, i6, false), 1, -1), null, r1c.M(i6), null);
            this.r0.addView(this.t0, n6f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            this.t0.setOnClickListener(new vt(this, (byte) 1));
            this.t0.setContentDescription(wi6.M0(2131754773, null));
            jo joVar = new jo(this.M, true, true, true);
            this.u0 = joVar;
            joVar.setScaleProperty(0.6f);
            this.u0.b(0.4f, 350L, a73.h);
            r1c.U(this.u0, i5, null);
            this.u0.setTextSize(bm.M(15.0f));
            this.u0.setTypeface(bm.o());
            this.u0.setGravity(3);
            this.u0.getDrawable().N = bm.q.x;
            this.r0.addView(this.u0, n6f.d(-2, -2.0f, 19, 18.0f, 0.0f, 108.0f, 0.0f));
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f0 = layoutParams;
            layoutParams.height = -1;
            layoutParams.format = -3;
            layoutParams.width = -1;
            layoutParams.gravity = 51;
            layoutParams.type = 98;
            layoutParams.softInputMode = 48;
            layoutParams.flags = 131072;
            if (this.L == null) {
                v0 = p0c.v0(null, p0c.U6, true);
            } else {
                v0 = p0c.v0(null, p0c.U6, false);
            }
            if (bm.B(v0) >= 0.721f && Build.VERSION.SDK_INT >= 26) {
                i2 = 1808;
            } else {
                i2 = 1792;
            }
            this.z0.setColor(v0);
            this.A0 = true;
            WindowManager.LayoutParams layoutParams2 = this.f0;
            layoutParams2.systemUiVisibility = i2;
            layoutParams2.flags |= -2147417856;
            if (Build.VERSION.SDK_INT >= 28) {
                layoutParams2.layoutInDisplayCutoutMode = 1;
            }
            qyb qybVar = new qyb();
            this.Q0 = qybVar;
            qybVar.Q(this.v0[0].b);
            if (pk7.u1(this.Y).l4.s()) {
                this.Q0.k0 = new wt(this);
            }
            qyb qybVar2 = this.Q0;
            qybVar2.z0 = this.v0[0].d;
            qybVar2.D = new vu(this, (byte) 0);
            this.h0.addView(qybVar2.m(activity));
            a aVar2 = this.h0;
            qo8 qo8Var = new qo8(aVar2, aVar2);
            this.S0 = qo8Var;
            qo8Var.F = new wt(this);
            qo8Var.E = new mnd(this, (byte) 6);
            this.m0.setColor(p0c.v0(null, p0c.yl, false));
            e0(this);
            return;
        }
        e0(this);
        Q();
    }

    public final void X(String str) {
        String str2;
        if (this.M == null) {
            return;
        }
        ry0 ry0Var = this.J;
        if (ry0Var != null) {
            ry0Var.dismiss();
            this.J = null;
        }
        ry0 j = vu8.j(this.M, false, 1, null);
        try {
            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e) {
            zf4.g(e, true);
            str2 = str;
        }
        j.O = str2;
        j.P = false;
        j.Q = true;
        CharSequence[] charSequenceArr = {wi6.M0(2131747410, null), wi6.M0(2131751723, null)};
        ii iiVar = new ii(this, str, (byte) 1);
        j.L = charSequenceArr;
        j.K = iiVar;
        j.G0 = new iu(this, (byte) 1);
        Y(j);
    }

    public final void Y(ry0 ry0Var) {
        if (this.M != null) {
            try {
                ry0 ry0Var2 = this.l0;
                if (ry0Var2 != null) {
                    ry0Var2.dismiss();
                    this.l0 = null;
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            try {
                this.l0 = ry0Var;
                ry0Var.setCanceledOnTouchOutside(true);
                this.l0.setOnDismissListener(new iu(this, (byte) 0));
                ry0Var.show();
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
    }

    public final void Z(boolean z) {
        bm.r(this.k0);
        tu tuVar = this.i0;
        if (z) {
            tuVar.e0.a(false, 0.0f);
            this.i0.e0.a(true, 0.3f);
            bm.h3(this.k0, 100L);
            return;
        }
        tuVar.e0.a(true, 1.0f);
    }

    @Override
    public final void a(ay ayVar, dyb dybVar) {
        String str;
        String str2;
        vd6 vd6Var;
        String lowerCase;
        if (dybVar != null && (str = dybVar.b) != null) {
            ry0 ry0Var = this.J;
            su suVar = null;
            if (ry0Var != null) {
                ry0Var.dismiss();
                this.J = null;
            }
            int lastIndexOf = str.lastIndexOf(35);
            boolean z = false;
            if (lastIndexOf != -1) {
                boolean isEmpty = TextUtils.isEmpty(ayVar.F.cached_page.url);
                TLRPC.WebPage webPage = ayVar.F;
                if (!isEmpty) {
                    lowerCase = webPage.cached_page.url.toLowerCase();
                } else {
                    lowerCase = webPage.url.toLowerCase();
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
                yw ywVar = this.d;
                if (ywVar != null && (vd6Var = this.b) != null) {
                    suVar = new su(this, ywVar, vd6Var);
                }
                O(str, str2, suVar);
            }
        }
    }

    public final void a0() {
        LaunchActivity launchActivity;
        FrameLayout frameLayout;
        if (this.X && (launchActivity = LaunchActivity.L1) != null && !launchActivity.isFinishing()) {
            boolean e = this.v0[0].e();
            m[] mVarArr = this.v0;
            if (e) {
                if (mVarArr[0].getWebView() != null) {
                    frameLayout = this.v0[0].f;
                } else {
                    return;
                }
            } else {
                m mVar = mVarArr[0];
                TLRPC.WebPage webPage = mVar.c.F;
                frameLayout = mVar;
                if (webPage == null) {
                    return;
                }
            }
            new j41(frameLayout, null).G(2131623982, 4, bm.R2(wi6.M0(2131752849, null), -1, 0, new xt(this, (byte) 8), null)).k(true);
        }
    }

    @Override
    public final boolean b(ay ayVar, TL_iv.PageBlock pageBlock) {
        int indexOf;
        List list;
        org.telegram.ui.ActionBar.e eVar = this.N;
        if (eVar != null && eVar.getParentActivity() != null) {
            if ((pageBlock instanceof TL_iv.pageBlockVideo) && !zx.g(ayVar.F, pageBlock)) {
                list = Collections.singletonList(pageBlock);
                indexOf = 0;
            } else {
                ArrayList arrayList = new ArrayList(ayVar.f);
                indexOf = ayVar.f.indexOf(pageBlock);
                list = arrayList;
            }
            PhotoViewer s0 = PhotoViewer.s0();
            s0.U1(null, this.N, null);
            if (s0.n1(null, null, null, null, null, null, null, indexOf, new bx(this, list), null, 0L, 0L, 0L, true, new ix(this, ayVar.F, list), null)) {
                k();
                return true;
            }
        }
        return false;
    }

    public final void b0(boolean z) {
        float f;
        this.r0.setVisibility(0);
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.a1;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.Z0 = ofFloat;
        ofFloat.addUpdateListener(new fu(this, (byte) 1));
        this.Z0.addListener(new a8((byte) 2, this, z));
        this.Z0.setDuration(320L);
        this.Z0.setInterpolator(a73.h);
        this.Z0.start();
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
            if (((obj instanceof TLRPC.WebPage) && ((TLRPC.WebPage) obj).cached_page != null) || (obj instanceof ww)) {
                int i5 = 1;
                if (!z && i != 0) {
                    m[] mVarArr = this.v0;
                    m mVar = mVarArr[1];
                    mVarArr[1] = mVarArr[0];
                    mVarArr[0] = mVar;
                    this.i0.i();
                    this.b1.a(this.v0[0].getBackgroundColor(), true);
                    this.c1.a(this.v0[1].getBackgroundColor(), true);
                    px pxVar = this.L;
                    if (pxVar != null) {
                        pxVar.z();
                    }
                    int indexOfChild = this.h0.indexOfChild(this.v0[0]);
                    int indexOfChild2 = this.h0.indexOfChild(this.v0[1]);
                    if (i == 1) {
                        if (indexOfChild < indexOfChild2) {
                            this.h0.removeView(this.v0[0]);
                            this.h0.addView(this.v0[0], indexOfChild2);
                        }
                    } else if (indexOfChild2 < indexOfChild) {
                        this.h0.removeView(this.v0[0]);
                        this.h0.addView(this.v0[0], indexOfChild);
                    }
                    this.w0 = new AnimatorSet();
                    this.v0[0].setVisibility(0);
                    if (i == 1) {
                        i4 = 0;
                    } else {
                        i4 = 1;
                    }
                    m mVar2 = this.v0[i4];
                    if (this.L == null) {
                        color = 0;
                    } else {
                        color = this.m0.getColor();
                    }
                    mVar2.setBackgroundColor(color);
                    this.v0[i4].setLayerType(2, null);
                    if (i == 1) {
                        m mVar3 = this.v0[0];
                        Point point = bm.q;
                        mVar3.setTranslationX(point.x);
                        this.w0.playTogether(ObjectAnimator.ofFloat(this.v0[0], View.TRANSLATION_X, point.x, 0.0f));
                    } else if (i == -1) {
                        this.v0[0].setTranslationX(0.0f);
                        this.w0.playTogether(ObjectAnimator.ofFloat(this.v0[1], View.TRANSLATION_X, 0.0f, bm.q.x));
                    }
                    this.w0.setDuration(320L);
                    this.w0.setInterpolator(a73.h);
                    this.w0.addListener(new c(this, i4));
                    this.g0.f = true;
                    tu tuVar = this.i0;
                    m mVar4 = this.v0[0];
                    if (mVar4 != null && hqa.q0) {
                        v0 = mVar4.getBackgroundColor();
                    } else {
                        v0 = p0c.v0(null, p0c.yl, false);
                    }
                    tuVar.setMenuColors(v0);
                    tu tuVar2 = this.i0;
                    m mVar5 = this.v0[0];
                    if (mVar5 != null && hqa.q0) {
                        v02 = mVar5.getActionBarColor();
                    } else {
                        v02 = p0c.v0(null, p0c.yl, false);
                    }
                    tuVar2.d(v02, true);
                    tu tuVar3 = this.i0;
                    m mVar6 = this.v0[0];
                    if (mVar6 != null && mVar6.d()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tuVar3.setIsTonsite(z2);
                    tu tuVar4 = this.i0;
                    m mVar7 = this.v0[0];
                    if (mVar7 != null && mVar7.c()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    tuVar4.setIsLocal(z3);
                    AnimatorSet animatorSet = this.w0;
                    Objects.requireNonNull(animatorSet);
                    bm.g3(new zt(animatorSet, (byte) 0));
                }
                if (!z) {
                    this.Q0.e(true);
                }
                ay ayVar = this.v0[z ? 1 : 0].c;
                if (z) {
                    obj = o40.h(2, this.e0);
                }
                this.v0[z ? 1 : 0].a();
                if (obj instanceof TLRPC.WebPage) {
                    TLRPC.WebPage webPage = (TLRPC.WebPage) obj;
                    this.v0[z ? 1 : 0].setWeb(null);
                    this.v0[z ? 1 : 0].setType(0);
                    TL_iv.Page page = webPage.cached_page;
                    ayVar.H = page.rtl;
                    ayVar.F = webPage;
                    int size = page.blocks.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        TL_iv.PageBlock pageBlock = webPage.cached_page.blocks.get(i6);
                        if (i6 == 0) {
                            pageBlock.first = true;
                            if (pageBlock instanceof TL_iv.pageBlockCover) {
                                TL_iv.pageBlockCover pageblockcover = (TL_iv.pageBlockCover) pageBlock;
                                TL_iv.RichText t = t(0, pageblockcover);
                                TL_iv.RichText t2 = t(1, pageblockcover);
                                if (((t != null && !(t instanceof TL_iv.textEmpty)) || (t2 != null && !(t2 instanceof TL_iv.textEmpty))) && size > 1) {
                                    TL_iv.PageBlock pageBlock2 = webPage.cached_page.blocks.get(1);
                                    if (pageBlock2 instanceof TL_iv.pageBlockChannel) {
                                        ayVar.G = (TL_iv.pageBlockChannel) pageBlock2;
                                    }
                                }
                            }
                        } else if (i6 == 1 && ayVar.G != null) {
                        }
                        if (i6 == size - 1) {
                            i3 = i6;
                        } else {
                            i3 = 0;
                        }
                        ayVar.F(ayVar, pageBlock, 0, 0, i3);
                    }
                    ayVar.f();
                    if (this.e0.size() != 1 && i != -1) {
                        cc6 cc6Var = this.v0[z ? 1 : 0].d;
                        px pxVar2 = this.L;
                        if (pxVar2 == null) {
                            i5 = 0;
                        }
                        if (pxVar2 != null) {
                            i2 = bm.M(32.0f);
                        } else {
                            i2 = 0;
                        }
                        cc6Var.g1(i5, i2);
                    } else {
                        SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("articles", 0);
                        String str = "article" + webPage.id;
                        int i7 = sharedPreferences.getInt(str, -1);
                        boolean z4 = sharedPreferences.getBoolean(str.concat("r"), true);
                        Point point2 = bm.q;
                        if (point2.x <= point2.y) {
                            i5 = 0;
                        }
                        if (z4 == i5) {
                            M = sharedPreferences.getInt(str.concat("o"), 0) - this.v0[z ? 1 : 0].b.getPaddingTop();
                        } else {
                            M = bm.M(10.0f);
                        }
                        if (i7 != -1) {
                            this.v0[z ? 1 : 0].d.g1(i7, M);
                        }
                    }
                } else if (obj instanceof ww) {
                    this.v0[z ? 1 : 0].setType(1);
                    this.v0[z ? 1 : 0].f();
                    this.v0[z ? 1 : 0].setWeb((ww) obj);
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
        cz0 cz0Var = new cz0();
        cz0Var.x = str;
        this.e0.add(cz0Var);
        this.i0.h(false);
        c0(i, cz0Var, false);
    }

    public final void d0() {
        m[] mVarArr;
        m mVar;
        float translationX;
        boolean z;
        boolean z2;
        m mVar2;
        float f;
        boolean z3;
        boolean z4;
        if (this.i0 != null && (mVar = (mVarArr = this.v0)[0]) != null && mVarArr[1] != null) {
            int visibility = mVar.getVisibility();
            float f2 = 0.0f;
            if (visibility != 0) {
                translationX = 0.0f;
            } else {
                translationX = 1.0f - (this.v0[0].getTranslationX() / this.v0[0].getWidth());
            }
            float f3 = 1.0f - translationX;
            tu tuVar = this.i0;
            tuVar.d[0] = this.v0[0].getProgress();
            tuVar.invalidate();
            tu tuVar2 = this.i0;
            tuVar2.d[1] = this.v0[1].getProgress();
            tuVar2.invalidate();
            this.i0.setTransitionProgress(f3);
            tu tuVar3 = this.i0;
            if (!tuVar3.a0 && !tuVar3.U) {
                ArticleViewer$WindowView articleViewer$WindowView = this.g0;
                if (articleViewer$WindowView.e || articleViewer$WindowView.f) {
                    boolean G = G();
                    ArrayList arrayList = this.e0;
                    if (!G && arrayList.size() <= 1) {
                        this.i0.Q.a();
                        this.i0.setBackButtonCached(false);
                    } else {
                        if (!this.v0[0].s && arrayList.size() <= 1) {
                            f = 0.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (this.v0[1].s || arrayList.size() > 2) {
                            f2 = 1.0f;
                        }
                        float V1 = bm.V1(f, f2, f3);
                        this.i0.N.c(false, 1.0f - V1);
                        this.i0.Q.a();
                        tu tuVar4 = this.i0;
                        if (V1 > 0.5f) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        tuVar4.setBackButtonCached(z3);
                    }
                    this.i0.setHasForward(this.v0[0].w);
                    this.i0.setIsLocal(this.v0[0].c());
                    tu tuVar5 = this.i0;
                    if (this.v0[0].getWebView() != null && this.v0[0].getWebView().b) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    tuVar5.setIsLoaded(z4);
                }
            }
            tu tuVar6 = this.i0;
            int actionBarColor = this.v0[0].getActionBarColor();
            ArticleViewer$WindowView articleViewer$WindowView2 = this.g0;
            if (!articleViewer$WindowView2.e && !articleViewer$WindowView2.f) {
                z = false;
            } else {
                z = true;
            }
            tuVar6.b(0, this.b1.a(actionBarColor, z));
            tu tuVar7 = this.i0;
            int actionBarColor2 = this.v0[1].getActionBarColor();
            ArticleViewer$WindowView articleViewer$WindowView3 = this.g0;
            if (!articleViewer$WindowView3.e && !articleViewer$WindowView3.f) {
                z2 = false;
            } else {
                z2 = true;
            }
            tuVar7.b(1, this.c1.a(actionBarColor2, z2));
            this.i0.d(fp2.f(f3, this.v0[0].getActionBarColor(), this.v0[1].getActionBarColor()), false);
            tu tuVar8 = this.i0;
            int i = (translationX > 0.5f ? 1 : (translationX == 0.5f ? 0 : -1));
            m[] mVarArr2 = this.v0;
            if (i > 0) {
                mVar2 = mVarArr2[0];
            } else {
                mVar2 = mVarArr2[1];
            }
            tuVar8.setMenuType(mVar2.a);
            px pxVar = this.L;
            if (pxVar != null) {
                pxVar.c.invalidate();
                return;
            }
            ArticleViewer$WindowView articleViewer$WindowView4 = this.g0;
            if (articleViewer$WindowView4 != null) {
                articleViewer$WindowView4.invalidate();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yu yuVar;
        fc7 messageObject;
        if (i == xw7.j2) {
            fc7 fc7Var = (fc7) objArr[0];
            if (this.v0 != null) {
                int i3 = 0;
                while (true) {
                    m[] mVarArr = this.v0;
                    if (i3 < mVarArr.length) {
                        int childCount = mVarArr[i3].b.getChildCount();
                        for (int i4 = 0; i4 < childCount; i4++) {
                            View childAt = this.v0[i3].b.getChildAt(i4);
                            if (childAt instanceof yu) {
                                ((yu) childAt).a(true);
                            }
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            }
        } else if (i != xw7.h2 && i != xw7.i2) {
            if (i == xw7.g2) {
                Integer num = (Integer) objArr[0];
                if (this.v0 != null) {
                    int i5 = 0;
                    while (true) {
                        m[] mVarArr2 = this.v0;
                        if (i5 < mVarArr2.length) {
                            int childCount2 = mVarArr2[i5].b.getChildCount();
                            int i6 = 0;
                            while (true) {
                                if (i6 < childCount2) {
                                    View childAt2 = this.v0[i5].b.getChildAt(i6);
                                    if ((childAt2 instanceof yu) && (messageObject = (yuVar = (yu) childAt2).getMessageObject()) != null && messageObject.i1() == num.intValue()) {
                                        fc7 fc7Var2 = MediaController.y().v0;
                                        if (fc7Var2 != null) {
                                            messageObject.b0 = fc7Var2.b0;
                                            messageObject.i0 = fc7Var2.i0;
                                            messageObject.j0 = fc7Var2.j0;
                                            yuVar.b();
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
            } else if (i == xw7.q4 && this.v0 != null) {
                int i7 = 0;
                while (true) {
                    m[] mVarArr3 = this.v0;
                    if (i7 < mVarArr3.length) {
                        int childCount3 = mVarArr3[i7].b.getChildCount();
                        for (int i8 = 0; i8 < childCount3; i8++) {
                            View childAt3 = this.v0[i7].b.getChildAt(i8);
                            if (childAt3 instanceof rw) {
                                ((rw) childAt3).e.invalidate();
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
        } else if (this.v0 != null) {
            int i9 = 0;
            while (true) {
                m[] mVarArr4 = this.v0;
                if (i9 < mVarArr4.length) {
                    int childCount4 = mVarArr4[i9].b.getChildCount();
                    for (int i10 = 0; i10 < childCount4; i10++) {
                        View childAt4 = this.v0[i9].b.getChildAt(i10);
                        if (childAt4 instanceof yu) {
                            yu yuVar2 = (yu) childAt4;
                            if (yuVar2.getMessageObject() != null) {
                                yuVar2.a(true);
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

    public final boolean e(TLRPC.WebPage webPage, String str, int i) {
        S();
        this.e0.add(webPage);
        this.i0.h(false);
        c0(i, webPage, false);
        return T(str, false);
    }

    public final void f0() {
        int i;
        int size;
        boolean z;
        boolean z2;
        float f;
        if (this.v0[0].e()) {
            if (this.v0[0].getWebView() == null) {
                i = 0;
            } else {
                i = this.v0[0].getWebView().getSearchIndex();
            }
            if (this.v0[0].getWebView() == null) {
                size = 0;
            } else {
                size = this.v0[0].getWebView().getSearchCount();
            }
        } else {
            i = this.H;
            size = this.F.size();
        }
        ImageView imageView = this.s0;
        if (size > 0 && i != 0) {
            z = true;
        } else {
            z = false;
        }
        imageView.setEnabled(z);
        ImageView imageView2 = this.t0;
        if (size > 0 && i != size - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        imageView2.setEnabled(z2);
        ImageView imageView3 = this.s0;
        float f2 = 0.5f;
        if (imageView3.isEnabled()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        imageView3.setAlpha(f);
        ImageView imageView4 = this.t0;
        if (imageView4.isEnabled()) {
            f2 = 1.0f;
        }
        imageView4.setAlpha(f2);
        this.u0.a();
        if (size < 0) {
            this.u0.setText("");
            return;
        }
        jo joVar = this.u0;
        if (size == 0) {
            joVar.setText(wi6.M0(2131747764, null));
        } else if (size == 1) {
            joVar.setText(wi6.M0(2131747420, null));
        } else {
            joVar.setText(String.format(wi6.J0(size, "CountOfResults"), Integer.valueOf(i + 1), Integer.valueOf(size)));
        }
    }

    public final void g0(boolean z) {
        boolean z2;
        boolean z3 = false;
        this.i0.g(0, this.v0[0].getTitle(), z);
        this.i0.f(0, this.v0[0].getSubtitle());
        tu tuVar = this.i0;
        if (this.v0[0].e() && this.v0[0].getWebView() != null && this.v0[0].getWebView().F) {
            z2 = true;
        } else {
            z2 = false;
        }
        tuVar.e(0, z2);
        this.i0.g(1, this.v0[1].getTitle(), z);
        this.i0.f(1, this.v0[1].getSubtitle());
        tu tuVar2 = this.i0;
        if (this.v0[1].e() && this.v0[1].getWebView() != null && this.v0[1].getWebView().F) {
            z3 = true;
        }
        tuVar2.e(1, z3);
    }

    public final void h() {
        this.L0 = false;
        xw xwVar = this.M0;
        if (xwVar != null) {
            this.g0.removeCallbacks(xwVar);
            this.M0 = null;
        }
        xw xwVar2 = this.N0;
        if (xwVar2 != null) {
            this.g0.removeCallbacks(xwVar2);
            this.N0 = null;
        }
    }

    public final void j(cu cuVar) {
        if (this.K0 == bm.M(56.0f)) {
            if (cuVar != null) {
                cuVar.run();
                return;
            }
            return;
        }
        ValueAnimator duration = ValueAnimator.ofObject(new IntEvaluator(), Integer.valueOf(this.K0), Integer.valueOf(bm.M(56.0f))).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new fu(this, (byte) 0));
        duration.addListener(new h0(cuVar, (byte) 11));
        if (cuVar != null) {
            duration.setDuration(duration.getDuration() / 2);
        }
        duration.start();
    }

    public final void k() {
        long j;
        uw uwVar;
        ex exVar = this.v0[0].b;
        if (exVar != null && this.X) {
            float measuredHeight = exVar.getMeasuredHeight() / 2.0f;
            Uri uri = null;
            float f = 0.0f;
            uw uwVar2 = null;
            for (int i = 0; i < exVar.getChildCount(); i++) {
                View childAt = exVar.getChildAt(i);
                if (childAt instanceof uw) {
                    float measuredHeight2 = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop();
                    if (uwVar2 == null || Math.abs(measuredHeight - measuredHeight2) < Math.abs(measuredHeight - f)) {
                        uwVar2 = (uw) childAt;
                        f = measuredHeight2;
                    }
                }
            }
            boolean z = PhotoViewer.s0().f;
            if (z || ((uwVar = this.y) != null && uwVar != uwVar2 && this.x != null)) {
                VideoPlayerHolderBase videoPlayerHolderBase = this.x;
                if (videoPlayerHolderBase != null) {
                    uw uwVar3 = this.y;
                    long j2 = uwVar3.M.video_id;
                    vw a = vw.a(videoPlayerHolderBase, uwVar3);
                    uwVar3.c(a);
                    this.E.k(j2, a);
                    uw uwVar4 = this.y;
                    vw vwVar = uwVar4.N;
                    if (vwVar != null) {
                        Bitmap bitmap = vwVar.b;
                        if (bitmap != null) {
                            uwVar4.e.d0(bitmap);
                        }
                        this.y.e(false);
                    }
                    this.x.release(null);
                }
                this.x = null;
                this.y = null;
            }
            if (!z && uwVar2 != null) {
                int i2 = uw.W;
                up5 up5Var = uwVar2.a;
                if (uwVar2.P != null && up5Var.x == null) {
                    up5Var.x = new tw(uwVar2).with(uwVar2.n);
                    TLRPC.Document document = uwVar2.P;
                    for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                        if (document.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i3);
                            uwVar2.h.a(tL_documentAttributeVideo.w / tL_documentAttributeVideo.h, 0);
                        }
                    }
                    TLRPC.WebPage webPage = uwVar2.b.F;
                    if (webPage != null) {
                        uri = fh4.k(((o) up5Var).Y, webPage, document);
                    }
                    if (uri != null) {
                        VideoPlayerHolderBase videoPlayerHolderBase2 = up5Var.x;
                        vw vwVar2 = uwVar2.N;
                        if (vwVar2 == null) {
                            j = 0;
                        } else {
                            j = vwVar2.a;
                        }
                        videoPlayerHolderBase2.seekTo(j);
                        up5Var.x.preparePlayer(uri, true, 1.0f);
                        up5Var.x.play();
                    }
                }
                this.y = uwVar2;
            }
        }
    }

    public final void l(boolean z, boolean z2) {
        if (this.M != null && !this.V0 && this.W) {
            int i = 0;
            if (this.a0 != 0 && Math.abs(this.c0 - System.currentTimeMillis()) >= 500) {
                Runnable runnable = this.b0;
                if (runnable != null) {
                    runnable.run();
                    this.b0 = null;
                }
                this.a0 = (byte) 0;
            }
            if (this.a0 == 0) {
                px pxVar = this.L;
                if (pxVar != null) {
                    pxVar.a(false);
                    return;
                }
                if (this.Q.getVisibility() == 0) {
                    if (this.P != null) {
                        this.Q.setVisibility(4);
                        this.T.onCustomViewHidden();
                        this.Q.removeView(this.P);
                        this.P = null;
                    } else {
                        tcd tcdVar = this.G0;
                        if (tcdVar != null && tcdVar.U) {
                            tcdVar.U = false;
                            tcdVar.m();
                            tcdVar.l(false);
                        }
                    }
                    if (!z2) {
                        return;
                    }
                }
                if (this.Q0.w()) {
                    this.Q0.e(false);
                    return;
                }
                tu tuVar = this.i0;
                if (tuVar.U) {
                    tuVar.h(false);
                } else if (tuVar.a0) {
                    tuVar.k(false);
                } else {
                    if (this.H0 != 0) {
                        ConnectionsManager.getInstance(this.Y).cancelRequest(this.H0, true);
                        this.H0 = 0;
                        Z(false);
                    }
                    if (this.I0 != 0) {
                        ConnectionsManager.getInstance(this.Y).cancelRequest(this.I0, true);
                        this.I0 = 0;
                        Z(false);
                    }
                    S();
                    if (z && !z2) {
                        ArrayList arrayList = this.e0;
                        if (arrayList.size() >= 2) {
                            Object l = ho4.l(1, arrayList);
                            if (l instanceof ww) {
                                ((ww) l).a();
                            }
                            if (l instanceof TLRPC.WebPage) {
                                dcd.o((TLRPC.WebPage) l);
                            }
                            c0(-1, arrayList.get(arrayList.size() - 1), false);
                            return;
                        }
                    }
                    xw7.f(this.Y).n(this, xw7.g2);
                    xw7.f(this.Y).n(this, xw7.h2);
                    xw7.f(this.Y).n(this, xw7.i2);
                    xw7.f(this.Y).n(this, xw7.j2);
                    xw7.f(this.Y).n(this, xw7.q4);
                    i96 i96Var = this.W0;
                    if (i96Var != null) {
                        i96Var.a();
                        this.W0 = null;
                    }
                    this.N = null;
                    try {
                        ry0 ry0Var = this.l0;
                        if (ry0Var != null) {
                            ry0Var.dismiss();
                            this.l0 = null;
                        }
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArticleViewer$WindowView articleViewer$WindowView = this.g0;
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, property, 0.0f), ObjectAnimator.ofFloat(this.h0, property, 0.0f), ObjectAnimator.ofFloat(this.g0, View.TRANSLATION_X, 0.0f, bm.M(56.0f)));
                    this.a0 = (byte) 2;
                    this.b0 = new xt(this, (byte) 6);
                    animatorSet.setDuration(150L);
                    animatorSet.setInterpolator(this.d0);
                    animatorSet.addListener(new h0(this, (byte) 12));
                    this.c0 = System.currentTimeMillis();
                    this.h0.setLayerType(2, null);
                    animatorSet.start();
                    while (true) {
                        kp6 kp6Var = this.E;
                        if (i < kp6Var.m()) {
                            vw vwVar = (vw) kp6Var.n(i);
                            Bitmap bitmap = vwVar.b;
                            if (bitmap != null) {
                                bitmap.recycle();
                                vwVar.b = null;
                            }
                            i++;
                        } else {
                            kp6Var.b();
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
            ArrayList arrayList = this.e0;
            if (i < arrayList.size()) {
                Object obj = arrayList.get(i);
                if (obj instanceof ww) {
                    m mVar = this.v0[0];
                    if (mVar != null && mVar.L == obj) {
                        ((ww) obj).c(mVar);
                    }
                    m mVar2 = this.v0[1];
                    if (mVar2 != null && mVar2.L == obj) {
                        ((ww) obj).c(mVar2);
                    }
                    ((ww) obj).a();
                } else if (obj instanceof TLRPC.WebPage) {
                    dcd.o((TLRPC.WebPage) obj);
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
        if (this.M != null && (articleViewer$WindowView = this.g0) != null) {
            if (this.L == null) {
                try {
                    if (articleViewer$WindowView.getParent() != null) {
                        ((WindowManager) this.M.getSystemService("window")).removeViewImmediate(this.g0);
                    }
                    this.g0 = null;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            int i = 0;
            while (true) {
                int size = this.O.size();
                arrayList = this.O;
                if (i >= size) {
                    break;
                }
                ((j) arrayList.get(i)).a(true);
                i++;
            }
            arrayList.clear();
            try {
                this.M.getWindow().clearFlags(128);
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
            this.M = null;
            this.N = null;
            e1 = null;
        }
    }

    public o() {
        this.O = new ArrayList();
        this.Z = 1;
        this.d0 = new DecelerateInterpolator(1.5f);
        this.e0 = new ArrayList();
        this.x0 = new Paint();
        this.y0 = new Paint();
        this.z0 = new Paint();
        this.B0 = new Paint();
        this.L0 = false;
        this.M0 = null;
        this.N0 = null;
        this.T0 = new qo(new int[]{xw7.r, xw7.s});
        this.U0 = new kd[2];
        this.Y0 = -1;
        xt xtVar = new xt(this, (byte) 1);
        a73 a73Var = a73.h;
        this.b1 = new fm(xtVar, 320L, a73Var);
        this.c1 = new fm(new xt(this, (byte) 4), 320L, a73Var);
        this.K = false;
        this.L = null;
    }
}
