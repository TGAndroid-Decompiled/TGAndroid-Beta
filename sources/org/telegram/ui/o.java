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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class o extends bu5 implements r18 {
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
    public vjd I0;
    public vjd J0;
    public int K0;
    public int L0;
    public int M0;
    public final boolean N;
    public int N0;
    public final rx O;
    public boolean O0;
    public Activity P;
    public zw P0;
    public org.telegram.ui.ActionBar.e Q;
    public zw Q0;
    public final ArrayList R;
    public uu R0;
    public View S;
    public int S0;
    public FrameLayout T;
    public k4c T0;
    public TextureView U;
    public k4c U0;
    public iy V;
    public qt8 V0;
    public WebChromeClient.CustomViewCallback W;
    public final ro W0;
    public WindowInsets X;
    public final ld[] X0;
    public boolean Y;
    public boolean Y0;
    public boolean Z;
    public ae6 Z0;
    public boolean a0;
    public ir7 a1;
    public int b0;
    public int b1;
    public int c0;
    public ValueAnimator c1;
    public byte d0;
    public float d1;
    public Runnable e0;
    public final gm e1;
    public long f0;
    public final gm f1;
    public final DecelerateInterpolator g0;
    public final ArrayList h0;
    public WindowManager.LayoutParams i0;
    public ArticleViewer$WindowView j0;
    public a k0;
    public vu l0;
    public ib m0;
    public zt n0;
    public jz0 o0;
    public Paint p0;
    public Drawable q0;
    public Paint r0;
    public boolean s0;
    public float t0;
    public b6 u0;
    public ImageView v0;
    public ImageView w0;
    public ko x0;
    public m[] y0;
    public AnimatorSet z0;
    public static final HashSet g1 = new HashSet();
    public static volatile o h1 = null;
    public static final b i1 = new to("innerTranslationX", (byte) 0);
    public static final TextPaint j1 = new TextPaint(1);
    public static final mx k1 = new mx();
    public static final WeakHashMap F1 = new WeakHashMap();

    public o(org.telegram.ui.ActionBar.e eVar) {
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
        this.W0 = new ro(new int[]{v18.r, v18.s});
        this.X0 = new ld[2];
        this.b1 = -1;
        zt ztVar = new zt(this, (byte) 1);
        i83 i83Var = i83.h;
        this.e1 = new gm(ztVar, 320L, i83Var);
        this.f1 = new gm(new zt(this, (byte) 4), 320L, i83Var);
        this.N = true;
        this.O = new rx(this, eVar);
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

    public static android.text.TextPaint B(defpackage.bu5 r21, org.telegram.tgnet.tl.TL_iv.RichText r22, org.telegram.tgnet.tl.TL_iv.RichText r23, org.telegram.tgnet.tl.TL_iv.PageBlock r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.B(bu5, org.telegram.tgnet.tl.TL_iv$RichText, org.telegram.tgnet.tl.TL_iv$RichText, org.telegram.tgnet.tl.TL_iv$PageBlock):android.text.TextPaint");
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
        if (!(pageBlock instanceof ux) && !(pageBlock instanceof wx)) {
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

    public static boolean M(sx sxVar) {
        boolean z;
        TL_iv.PageBlock w = w(sxVar.a);
        if (w instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                return true;
            }
        } else if (w instanceof sx) {
            sx sxVar2 = (sx) w;
            TL_iv.PageBlock w2 = w(sxVar2.b);
            if (w2 instanceof TL_iv.pageBlockDetails) {
                TL_iv.pageBlockDetails pageblockdetails2 = (TL_iv.pageBlockDetails) w2;
                if (!pageblockdetails2.open) {
                    pageblockdetails2.open = true;
                    z = true;
                    if (!M(sxVar2) || z) {
                        return true;
                    }
                }
            }
            z = false;
            if (!M(sxVar2)) {
            }
            return true;
        }
        return false;
    }

    public static void R(bu5 bu5Var) {
        if (bu5Var.b != null || bu5Var.f != null) {
            View view = bu5Var.f;
            bu5Var.c.e(true);
            bu5Var.b = null;
            bu5Var.d = null;
            bu5Var.f = null;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public static void c(String str, int i, FrameLayout frameLayout, rx rxVar, f6c f6cVar) {
        String r = nx0.r(str);
        long e = ztc.h(i).e();
        noa.B(i).q0(loa.a(e, r));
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
        v18.f(i).k(v18.J1, new ug7(i, tL_message, false, false));
        new d51(frameLayout, f6cVar).Q(2131624201, 36, cm.Q2(on6.M0(2131742359, null), -1, 0, new ju(rxVar, e, (byte) 0), null)).k(true);
    }

    public static void e0(bu5 bu5Var) {
        TextPaint textPaint = r1;
        if (textPaint != null) {
            textPaint.setColor(j6c.v0(null, j6c.A6, false));
        }
        TextPaint textPaint2 = s1;
        if (textPaint2 != null) {
            textPaint2.setColor(j6c.v0(null, j6c.A6, false));
        }
        TextPaint textPaint3 = l1;
        if (textPaint3 != null) {
            textPaint3.setColor(j6c.v0(null, j6c.A6, false));
        }
        TextPaint textPaint4 = n1;
        if (textPaint4 != null) {
            textPaint4.setColor(j6c.v0(null, j6c.A6, false));
        }
        TextPaint textPaint5 = o1;
        if (textPaint5 != null) {
            textPaint5.setColor(-1);
        }
        TextPaint textPaint6 = p1;
        if (textPaint6 != null) {
            textPaint6.setColor(j6c.v0(null, j6c.A6, false));
        }
        TextPaint textPaint7 = q1;
        if (textPaint7 != null) {
            textPaint7.setColor(j6c.v0(null, j6c.s6, false));
        }
        TextPaint textPaint8 = m1;
        if (textPaint8 != null) {
            textPaint8.setColor(j6c.v0(null, j6c.s6, false));
        }
        o(bu5Var, true);
        mx mxVar = k1;
        mx.a(bu5Var, mxVar.d);
        mx.a(bu5Var, mxVar.e);
        mx.a(bu5Var, mxVar.g);
        mx.a(bu5Var, mxVar.f);
        mx.a(bu5Var, mxVar.h);
        mx.a(bu5Var, mxVar.i);
        mx.a(bu5Var, mxVar.j);
        mx.a(bu5Var, mxVar.k);
        mx.a(bu5Var, mxVar.l);
        mx.a(bu5Var, mxVar.m);
        mx.a(bu5Var, mxVar.n);
        mx.a(bu5Var, mxVar.t);
        mx.a(bu5Var, mxVar.s);
        mx.a(bu5Var, mxVar.q);
        mx.a(bu5Var, mxVar.r);
        mx.a(bu5Var, mxVar.u);
        mx.a(bu5Var, mxVar.w);
        mx.a(bu5Var, mxVar.x);
        mx.a(bu5Var, mxVar.b);
        mx.a(bu5Var, mxVar.c);
        mx.a(bu5Var, mxVar.o);
        mx.a(bu5Var, mxVar.p);
        mx.a(bu5Var, mxVar.v);
        mx.a(bu5Var, mxVar.y);
        mx.a(bu5Var, mxVar.z);
        mx.a(bu5Var, mxVar.A);
    }

    public static SpannableStringBuilder f(int i, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) on6.M0(i, null));
        return spannableStringBuilder;
    }

    public static CharSequence g(bu5 bu5Var, dy dyVar, ax axVar) {
        StaticLayout staticLayout;
        if (axVar != null && (staticLayout = axVar.d) != null) {
            SpannableStringBuilder spannableStringBuilder = axVar.H;
            if (spannableStringBuilder != null) {
                return spannableStringBuilder;
            }
            CharSequence text = staticLayout.getText();
            if (!(text instanceof Spannable)) {
                return text;
            }
            Spannable spannable = (Spannable) text;
            y3c[] y3cVarArr = (y3c[]) spannable.getSpans(0, spannable.length(), y3c.class);
            SpannableStringBuilder spannableStringBuilder2 = text;
            if (y3cVarArr != null) {
                spannableStringBuilder2 = text;
                if (y3cVarArr.length != 0) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannable);
                    for (y3c y3cVar : y3cVarArr) {
                        int spanStart = spannableStringBuilder3.getSpanStart(y3cVar);
                        int spanEnd = spannableStringBuilder3.getSpanEnd(y3cVar);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            spannableStringBuilder3.setSpan(new pl(bu5Var, dyVar, y3cVar, (byte) 1), spanStart, spanEnd, 33);
                        }
                    }
                    axVar.H = spannableStringBuilder3;
                    spannableStringBuilder2 = spannableStringBuilder3;
                }
            }
            return spannableStringBuilder2;
        }
        return null;
    }

    public static TL_iv.PageBlock h0(TL_iv.PageBlock pageBlock, sx sxVar) {
        if (pageBlock instanceof ux) {
            ux uxVar = (ux) pageBlock;
            ux uxVar2 = new ux();
            uxVar2.a = uxVar.a;
            uxVar2.b = uxVar.b;
            uxVar2.c = uxVar.c;
            uxVar2.d = h0(uxVar.d, sxVar);
            return uxVar2;
        } else if (pageBlock instanceof wx) {
            wx wxVar = (wx) pageBlock;
            wx wxVar2 = new wx();
            wxVar2.a = wxVar.a;
            wxVar2.b = wxVar.b;
            wxVar2.c = wxVar.c;
            wxVar2.d = h0(wxVar.d, sxVar);
            return wxVar2;
        } else {
            return sxVar;
        }
    }

    public static boolean i(defpackage.bu5 r25, defpackage.dy r26, android.view.MotionEvent r27, android.view.View r28, defpackage.ax r29, int r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.i(bu5, dy, android.view.MotionEvent, android.view.View, ax, int, int):boolean");
    }

    public static ax m(bu5 bu5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, dy dyVar) {
        return n(bu5Var, view, charSequence, richText, i, i2, pageBlock, Layout.Alignment.ALIGN_NORMAL, 0, dyVar);
    }

    public static defpackage.ax n(defpackage.bu5 r19, android.view.View r20, java.lang.CharSequence r21, org.telegram.tgnet.tl.TL_iv.RichText r22, int r23, int r24, org.telegram.tgnet.tl.TL_iv.PageBlock r25, android.text.Layout.Alignment r26, int r27, defpackage.dy r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.n(bu5, android.view.View, java.lang.CharSequence, org.telegram.tgnet.tl.TL_iv$RichText, int, int, org.telegram.tgnet.tl.TL_iv$PageBlock, android.text.Layout$Alignment, int, dy):ax");
    }

    public static void o(bu5 bu5Var, boolean z) {
        int i;
        if (v1 == null) {
            v1 = new Paint();
            u1 = new Paint();
            Paint paint = new Paint(1);
            x1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            x1.setStrokeWidth(cm.M(1.0f));
            Paint paint2 = new Paint();
            y1 = paint2;
            paint2.setStyle(style);
            y1.setStrokeWidth(cm.M(1.0f) / 2.0f);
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
        int v0 = j6c.v0(null, j6c.X5, false);
        float green = Color.green(v0) * 0.7152f;
        float A = y40.A(Color.blue(v0), 0.0722f, green + (Color.red(v0) * 0.2126f), 255.0f);
        Paint paint3 = D1;
        if (A <= 0.705f) {
            i = -3041234;
        } else {
            i = -6551;
        }
        paint3.setColor(i);
        Paint paint4 = C1;
        int i2 = j6c.E6;
        paint4.setColor(j6c.v0(null, i2, false) & 872415231);
        C1.setPathEffect(ci6.c());
        B1.setColor(j6c.v0(null, i2, false) & 872415231);
        B1.setPathEffect(ci6.c());
        Paint paint5 = y1;
        int i3 = j6c.e6;
        paint5.setColor(j6c.v0(null, i3, false));
        x1.setColor(j6c.v0(null, i3, false));
        t1.setColor(251658240);
        w1.setColor(j6c.v0(null, j6c.X6, false));
        E1.setColor(j6c.v0(null, i2, false) & 872415231);
        E1.setPathEffect(ci6.c());
        int v02 = j6c.v0(null, j6c.G6, false);
        int red = Color.red(v02);
        int green2 = Color.green(v02);
        int blue = Color.blue(v02);
        A1.setColor(Color.argb(20, red, green2, blue));
        z1.setColor(Color.argb(34, red, green2, blue));
        int v03 = j6c.v0(null, i2, false);
        u1.setColor(Color.argb(20, Color.red(v03), Color.green(v03), Color.blue(v03)));
        v1.setColor(j6c.v0(null, j6c.Fd, false));
    }

    public static void r(Canvas canvas, bu5 bu5Var, TL_iv.PageBlock pageBlock, int i) {
        int i2;
        int M;
        int M2;
        if (pageBlock != null && bu5Var != null && v1 != null) {
            int i3 = 0;
            if (pageBlock.bottom) {
                i2 = cm.M(6.0f);
            } else {
                i2 = 0;
            }
            int i4 = i - i2;
            int i5 = pageBlock.quoteLevels;
            if (i5 == 0) {
                if (pageBlock.level > 0) {
                    canvas.drawRect(cm.M(18.0f), 0.0f, cm.M(2.0f) + M2, i4, v1);
                    return;
                }
                return;
            }
            while (i5 != 0) {
                if ((i5 & 1) != 0) {
                    canvas.drawRect(cm.M((i3 * 14) + 18), 0.0f, cm.M(2.0f) + M, i4, v1);
                }
                i5 >>>= 1;
                i3++;
            }
        }
    }

    public static void s(defpackage.bu5 r2, android.graphics.Canvas r3, defpackage.j4c r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.s(bu5, android.graphics.Canvas, j4c, int):void");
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
        o oVar2 = h1;
        if (oVar2 == null) {
            synchronized (o.class) {
                oVar = h1;
                if (oVar == null) {
                    oVar = new o();
                    h1 = oVar;
                }
            }
            return oVar;
        }
        return oVar2;
    }

    public static View v(View view) {
        lm9 lm9Var;
        if (view instanceof wv) {
            lm9 lm9Var2 = ((wv) view).d;
            if (lm9Var2 != null) {
                return v(lm9Var2.a);
            }
            return view;
        } else if ((view instanceof zv) && (lm9Var = ((zv) view).d) != null) {
            return v(lm9Var.a);
        } else {
            return view;
        }
    }

    public static TL_iv.PageBlock w(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof ux) {
            TL_iv.PageBlock pageBlock2 = ((ux) pageBlock).d;
            if (pageBlock2 != null) {
                return w(pageBlock2);
            }
            return pageBlock2;
        } else if (pageBlock instanceof wx) {
            TL_iv.PageBlock pageBlock3 = ((wx) pageBlock).d;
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

    public static CharSequence z(bu5 bu5Var, TLRPC.WebPage webPage, View view, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock, int i) {
        y3c y3cVar;
        y3c y3cVar2;
        TextPaint textPaint = null;
        if (richText2 == null) {
            return null;
        }
        if (richText2 instanceof TL_iv.textFixed) {
            return z(bu5Var, webPage, view, richText, ((TL_iv.textFixed) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textItalic) {
            return z(bu5Var, webPage, view, richText, ((TL_iv.textItalic) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textBold) {
            return z(bu5Var, webPage, view, richText, ((TL_iv.textBold) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textUnderline) {
            return z(bu5Var, webPage, view, richText, ((TL_iv.textUnderline) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textStrike) {
            return z(bu5Var, webPage, view, richText, ((TL_iv.textStrike) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textEmail) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, ((TL_iv.textEmail) richText2).text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
            if (spannableStringBuilder.length() != 0) {
                if (metricAffectingSpanArr == null || metricAffectingSpanArr.length == 0) {
                    textPaint = B(bu5Var, richText, richText2, pageBlock);
                }
                spannableStringBuilder.setSpan(new y3c(textPaint, "mailto:" + C(richText2)), 0, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = 0;
        if (richText2 instanceof TL_iv.textUrl) {
            TL_iv.textUrl texturl = (TL_iv.textUrl) richText2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, texturl.text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr2 = (MetricAffectingSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), MetricAffectingSpan.class);
            if (metricAffectingSpanArr2 == null || metricAffectingSpanArr2.length == 0) {
                textPaint = B(bu5Var, richText, richText2, pageBlock);
            }
            if (texturl.webpage_id != 0) {
                y3cVar2 = new y3c(textPaint, C(richText2));
            } else {
                y3cVar2 = new y3c(textPaint, C(richText2));
            }
            if (spannableStringBuilder2.length() != 0) {
                spannableStringBuilder2.setSpan(y3cVar2, 0, spannableStringBuilder2.length(), 33);
            }
            return spannableStringBuilder2;
        } else if (richText2 instanceof TL_iv.textPlain) {
            return ((TL_iv.textPlain) richText2).text;
        } else {
            if (richText2 instanceof TL_iv.textAnchor) {
                TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText2;
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, textanchor.text, pageBlock, i));
                String str = textanchor.name;
                ?? metricAffectingSpan = new MetricAffectingSpan();
                metricAffectingSpan.a = str.toLowerCase();
                spannableStringBuilder3.setSpan(metricAffectingSpan, 0, spannableStringBuilder3.length(), 17);
                return spannableStringBuilder3;
            }
            if (!(richText2 instanceof TL_iv.textEmpty)) {
                char c = '\n';
                int i2 = 1;
                if (richText2 instanceof TL_iv.textConcat) {
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    int size = richText2.texts.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TL_iv.RichText richText3 = richText2.texts.get(i3);
                        TL_iv.RichText x = x(richText3);
                        int i4 = (i < 0 || !(richText3 instanceof TL_iv.textUrl) || ((TL_iv.textUrl) richText3).webpage_id == j) ? 0 : i2;
                        if (i4 != 0 && spannableStringBuilder4.length() != 0 && spannableStringBuilder4.charAt(spannableStringBuilder4.length() - i2) != c) {
                            spannableStringBuilder4.append((CharSequence) " ");
                            spannableStringBuilder4.setSpan(new Object(), spannableStringBuilder4.length() - i2, spannableStringBuilder4.length(), 33);
                        }
                        int i5 = i3;
                        int i6 = i2;
                        CharSequence z = z(bu5Var, webPage, view, richText, richText3, pageBlock, i);
                        int A = A(x);
                        int length = spannableStringBuilder4.length();
                        spannableStringBuilder4.append(z);
                        if (A != 0 && !(z instanceof SpannableStringBuilder)) {
                            if ((A & 8) == 0 && (A & 512) == 0) {
                                if (length != spannableStringBuilder4.length()) {
                                    TextPaint B = B(bu5Var, richText, x, pageBlock);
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
                                    y3cVar = new y3c(B(bu5Var, richText, x, pageBlock), C);
                                } else {
                                    y3cVar = new y3c(B(bu5Var, richText, x, pageBlock), C);
                                }
                                if (length != spannableStringBuilder4.length()) {
                                    spannableStringBuilder4.setSpan(y3cVar, length, spannableStringBuilder4.length(), 33);
                                }
                            }
                        }
                        if (i4 != 0 && i5 != size - 1) {
                            spannableStringBuilder4.append((CharSequence) " ");
                            spannableStringBuilder4.setSpan(new Object(), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                        }
                        i3 = i5 + 1;
                        i2 = i6;
                        c = '\n';
                        j = 0;
                    }
                    return spannableStringBuilder4;
                } else if (richText2 instanceof TL_iv.textSubscript) {
                    return z(bu5Var, webPage, view, richText, ((TL_iv.textSubscript) richText2).text, pageBlock, i);
                } else {
                    if (richText2 instanceof TL_iv.textSuperscript) {
                        return z(bu5Var, webPage, view, richText, ((TL_iv.textSuperscript) richText2).text, pageBlock, i);
                    }
                    if (richText2 instanceof TL_iv.textMarked) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, ((TL_iv.textMarked) richText2).text, pageBlock, i));
                        MetricAffectingSpan[] metricAffectingSpanArr3 = (MetricAffectingSpan[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), MetricAffectingSpan.class);
                        if (spannableStringBuilder5.length() != 0) {
                            if (metricAffectingSpanArr3 == null || metricAffectingSpanArr3.length == 0) {
                                textPaint = B(bu5Var, richText, richText2, pageBlock);
                            }
                            ?? metricAffectingSpan3 = new MetricAffectingSpan();
                            metricAffectingSpan3.a = textPaint;
                            spannableStringBuilder5.setSpan(metricAffectingSpan3, 0, spannableStringBuilder5.length(), 33);
                        }
                        return spannableStringBuilder5;
                    } else if (richText2 instanceof TL_iv.textSpoiler) {
                        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, ((TL_iv.textSpoiler) richText2).text, pageBlock, i));
                        if (spannableStringBuilder6.length() != 0) {
                            ?? obj = new Object();
                            obj.a |= 256;
                            spannableStringBuilder6.setSpan(new b5c(obj, 0), 0, spannableStringBuilder6.length(), 33);
                        }
                        return spannableStringBuilder6;
                    } else if (richText2 instanceof TL_iv.textPhone) {
                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(z(bu5Var, webPage, view, richText, ((TL_iv.textPhone) richText2).text, pageBlock, i));
                        MetricAffectingSpan[] metricAffectingSpanArr4 = (MetricAffectingSpan[]) spannableStringBuilder7.getSpans(0, spannableStringBuilder7.length(), MetricAffectingSpan.class);
                        if (spannableStringBuilder7.length() != 0) {
                            if (metricAffectingSpanArr4 == null || metricAffectingSpanArr4.length == 0) {
                                textPaint = B(bu5Var, richText, richText2, pageBlock);
                            }
                            spannableStringBuilder7.setSpan(new y3c(textPaint, "tel:" + C(richText2)), 0, spannableStringBuilder7.length(), 33);
                        }
                        return spannableStringBuilder7;
                    } else if (richText2 instanceof TL_iv.textImage) {
                        TL_iv.textImage textimage = (TL_iv.textImage) richText2;
                        TLRPC.Document a = cy.a(webPage, textimage.document_id);
                        TLRPC.Photo e = cy.e(webPage, textimage.photo_id);
                        if (a != null) {
                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("*");
                            int M = cm.M(textimage.w);
                            int M2 = cm.M(textimage.h);
                            int abs = Math.abs(i);
                            if (M > abs) {
                                M2 = (int) (M2 * (abs / M));
                                M = abs;
                            }
                            if (view != null) {
                                int i7 = j6c.X5;
                                ((o) bu5Var).getClass();
                                boolean z2 = cm.B(j6c.v0(null, i7, false)) <= 0.705f;
                                ?? replacementSpan = new ReplacementSpan();
                                Locale locale = Locale.US;
                                String str2 = M + "_" + M2 + "_i";
                                replacementSpan.b = M;
                                replacementSpan.c = M2;
                                boolean z3 = z2;
                                ImageReceiver imageReceiver = new ImageReceiver(view);
                                replacementSpan.a = imageReceiver;
                                imageReceiver.N0 = true;
                                if (z3) {
                                    imageReceiver.k1 = new wzb((byte) 25);
                                }
                                imageReceiver.Y(qy5.b(a), str2, qy5.c(kj4.x(a.thumbs, 90, false, null, false), a), str2, null, -1L, null, webPage, 1);
                                spannableStringBuilder8.setSpan(replacementSpan, 0, spannableStringBuilder8.length(), 33);
                            }
                            return spannableStringBuilder8;
                        } else if (e instanceof ejd) {
                            ejd ejdVar = (ejd) e;
                            SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder("*");
                            int M3 = cm.M(textimage.w);
                            int M4 = cm.M(textimage.h);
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
                                fjd.g(ejdVar, imageReceiver2, new vc((byte) 10));
                                spannableStringBuilder9.setSpan(replacementSpan2, 0, spannableStringBuilder9.length(), 33);
                            }
                            return spannableStringBuilder9;
                        }
                    } else if (richText2 instanceof TL_iv.textMath) {
                        TL_iv.textMath textmath = (TL_iv.textMath) richText2;
                        if (textmath.bitmap == null && !textmath.tried) {
                            textmath.tried = true;
                            lb6 a2 = lb6.a(textmath.source, cm.M(20.0f), true);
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
                            int i10 = j6c.A6;
                            ((o) bu5Var).getClass();
                            spannableStringBuilder10.setSpan(new v3c(view, bitmap, i8, i9, j6c.v0(null, i10, false), textmath.depth), 0, spannableStringBuilder10.length(), 33);
                            String str4 = textmath.source;
                            if (str4 != null && !str4.isEmpty()) {
                                spannableStringBuilder10.setSpan(new p4c(textmath.source), 0, spannableStringBuilder10.length(), 33);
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
        rx rxVar = this.O;
        boolean z2 = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            a aVar = this.k0;
            if (rxVar != null) {
                x = rxVar.M * rxVar.c.getWidth();
            } else {
                x = aVar.getX();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = aVar.getMeasuredWidth() - x;
            if (rxVar != null) {
                animatorSet.playTogether(rxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, View.TRANSLATION_X, aVar.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, aVar.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / aVar.getMeasuredWidth()) * measuredWidth), 250));
            animatorSet.setInterpolator(i83.h);
            animatorSet.addListener(new d(this));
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
        m mVar = this.y0[0];
        if (rxVar == null) {
            color = 0;
        } else {
            color = this.p0.getColor();
        }
        mVar.setBackgroundColor(color);
        c0(-1, arrayList.get(arrayList.size() - 2), true);
        m mVar2 = this.y0[0];
        mVar2.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar2.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], View.TRANSLATION_X, mVar2.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(i83.h);
        animatorSet2.addListener(new e(this));
        animatorSet2.start();
        vu vuVar = this.l0;
        m mVar3 = this.y0[0];
        if (mVar3 != null && hwa.r0) {
            v0 = mVar3.getBackgroundColor();
        } else {
            v0 = j6c.v0(null, j6c.yl, false);
        }
        vuVar.setMenuColors(v0);
        vu vuVar2 = this.l0;
        m mVar4 = this.y0[0];
        if (mVar4 != null && hwa.r0) {
            v02 = mVar4.getActionBarColor();
        } else {
            v02 = j6c.v0(null, j6c.yl, false);
        }
        vuVar2.d(v02, true);
        vu vuVar3 = this.l0;
        m mVar5 = this.y0[0];
        if (mVar5 != null && mVar5.d()) {
            z = true;
        } else {
            z = false;
        }
        vuVar3.setIsTonsite(z);
        vu vuVar4 = this.l0;
        m mVar6 = this.y0[0];
        if (mVar6 != null && mVar6.c()) {
            z2 = true;
        }
        vuVar4.setIsLocal(z2);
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
        rx rxVar = this.O;
        boolean z2 = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            a aVar = this.k0;
            if (rxVar != null) {
                x = rxVar.M * rxVar.c.getWidth();
            } else {
                x = aVar.getX();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = aVar.getMeasuredWidth() - x;
            if (rxVar != null) {
                animatorSet.playTogether(rxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, View.TRANSLATION_X, aVar.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, aVar.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / aVar.getMeasuredWidth()) * measuredWidth), 250));
            animatorSet.setInterpolator(i83.h);
            animatorSet.addListener(new f(this));
            animatorSet.start();
            this.Y0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        this.y0[1].setVisibility(0);
        this.y0[1].setAlpha(1.0f);
        this.y0[1].setTranslationX(0.0f);
        m mVar = this.y0[0];
        if (rxVar == null) {
            color = 0;
        } else {
            color = this.p0.getColor();
        }
        mVar.setBackgroundColor(color);
        c0(-1, arrayList.get(i), true);
        m mVar2 = this.y0[0];
        mVar2.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        mVar2.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], View.TRANSLATION_X, mVar2.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(i83.h);
        animatorSet2.addListener(new g(this, i));
        animatorSet2.start();
        vu vuVar = this.l0;
        m mVar3 = this.y0[0];
        if (mVar3 != null && hwa.r0) {
            v0 = mVar3.getBackgroundColor();
        } else {
            v0 = j6c.v0(null, j6c.yl, false);
        }
        vuVar.setMenuColors(v0);
        vu vuVar2 = this.l0;
        m mVar4 = this.y0[0];
        if (mVar4 != null && hwa.r0) {
            v02 = mVar4.getActionBarColor();
        } else {
            v02 = j6c.v0(null, j6c.yl, false);
        }
        vuVar2.d(v02, true);
        vu vuVar3 = this.l0;
        m mVar5 = this.y0[0];
        if (mVar5 != null && mVar5.d()) {
            z = true;
        } else {
            z = false;
        }
        vuVar3.setIsTonsite(z);
        vu vuVar4 = this.l0;
        m mVar6 = this.y0[0];
        if (mVar6 != null && mVar6.c()) {
            z2 = true;
        }
        vuVar4.setIsLocal(z2);
        this.Y0 = true;
    }

    public final boolean G() {
        ArrayList arrayList = this.h0;
        if (arrayList.size() <= 0 || !(arrayList.get(0) instanceof TLRPC.WebPage)) {
            return false;
        }
        return true;
    }

    public final void K() {
        this.Z = false;
        int i = 0;
        while (true) {
            m[] mVarArr = this.y0;
            if (i < mVarArr.length) {
                mVarArr[i].a();
                i++;
            } else {
                try {
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
        this.P.getWindow().clearFlags(128);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.R;
            if (i2 < arrayList.size()) {
                ((j) arrayList.get(i2)).a(false);
                i2++;
            } else {
                this.k0.post(new zt(this, (byte) 11));
                v18.f(this.b0).k(v18.f1, new Object[0]);
                return;
            }
        }
    }

    public final boolean L(ug7 ug7Var, TLRPC.TL_webPage tL_webPage, String str, String str2) {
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
        if (this.P == null) {
            return false;
        }
        rx rxVar = this.O;
        if (rxVar == null && this.Z) {
            return false;
        }
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && (eVar.getParentLayout() instanceof ActionBarLayout)) {
            cm.w1((ActionBarLayout) this.Q.getParentLayout());
        }
        if (ug7Var != null) {
            if (tL_webPage == null) {
                tL_webPage2 = ug7Var.k.media.webpage;
            } else {
                tL_webPage2 = tL_webPage;
            }
            if (tL_webPage2 != null && (page = tL_webPage2.cached_page) != null && page.local != null) {
                z = true;
            } else {
                z = false;
            }
            for (int i2 = 0; i2 < ug7Var.k.entities.size(); i2++) {
                TLRPC.MessageEntity messageEntity = ug7Var.k.entities.get(i2);
                if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                    try {
                        String str4 = ug7Var.k.message;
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
                        pj4.g(e, true);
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
        ArrayList arrayList = this.h0;
        if (rxVar != null && !arrayList.isEmpty()) {
            z2 = z;
            r5 = 1;
        } else {
            z2 = z;
            r5 = 0;
        }
        if (r5 == 0) {
            arrayList.clear();
            this.k0.setTranslationX(0.0f);
            if (rxVar != null) {
                rxVar.M = 0.0f;
                rxVar.c.invalidate();
                rxVar.u();
                rxVar.r();
            }
            this.k0.setTranslationY(0.0f);
            this.y0[0].setTranslationY(0.0f);
            this.y0[0].setTranslationX(0.0f);
            this.y0[1].setTranslationX(0.0f);
            this.y0[0].setAlpha(1.0f);
            this.j0.setInnerTranslationX(0.0f);
            this.y0[0].f();
            V(cm.M(56.0f));
        }
        if (rxVar != null && nx0.U0) {
            rxVar.a.d();
        }
        if (tL_webPage2 != null) {
            boolean e2 = e(tL_webPage2, substring, r5);
            if (!z2) {
                if (!e2 && substring != null) {
                    str3 = substring;
                } else {
                    str3 = null;
                }
                TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                tL_messages_getWebPage.url = tL_webPage2.url;
                TL_iv.Page page2 = tL_webPage2.cached_page;
                if (!(page2 instanceof TL_iv.TL_pagePart_layer82) && !page2.part) {
                    tL_messages_getWebPage.hash = tL_webPage2.hash;
                } else {
                    tL_messages_getWebPage.hash = 0;
                }
                if (ug7Var != null) {
                    i = ug7Var.K1;
                } else {
                    i = ztc.w0;
                }
                int i4 = i;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_getWebPage, new nu((o) this, i4, tL_webPage2, ug7Var, (boolean) r5, str3));
            }
        } else {
            d(r5, str2);
        }
        vu vuVar = this.l0;
        if (vuVar != null && r5 == 0) {
            vuVar.setIsLocal(this.y0[0].c());
        }
        this.X = null;
        if (rxVar != null) {
            if (r5 == 0) {
                cm.E2(this.j0);
                rxVar.d = this.j0;
                rxVar.A();
                rxVar.c.addView(this.j0, zdf.c(-1.0f, -1));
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
                pj4.g(e3, true);
                return false;
            }
        } else {
            this.i0.flags &= -17;
            ((WindowManager) this.P.getSystemService("window")).updateViewLayout(this.j0, this.i0);
        }
        this.Z = true;
        this.d0 = (byte) 1;
        if (r5 == 0) {
            if (rxVar != null) {
                if (r5 != 0) {
                    rxVar.a.e();
                } else if (!rxVar.h) {
                    rxVar.q(rxVar.b);
                    rxVar.o();
                }
            } else {
                this.j0.setAlpha(0.0f);
                this.k0.setAlpha(0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.k0, property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.j0, View.TRANSLATION_X, cm.M(56.0f), 0.0f));
                this.e0 = new zt(this, (byte) 9);
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(this.g0);
                animatorSet.addListener(new zu(this));
                this.f0 = System.currentTimeMillis();
                cm.f3(new fi2(this, animatorSet, (byte) 27));
            }
        }
        this.k0.setLayerType(2, null);
        return true;
    }

    public final void N(long j, TLRPC.User user) {
        if (user != null && (this.P instanceof LaunchActivity)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            bundle.putString("botUser", "webpage" + j);
            ((LaunchActivity) this.P).u0(new zw1(bundle), false, true);
            l(false, true);
        }
    }

    public final void O(String str, String str2, uu uuVar) {
        Activity activity = this.P;
        if (activity != null && !activity.isFinishing()) {
            m mVar = this.y0[0];
            if (mVar != null && mVar.c()) {
                String M0 = on6.M0(2131747388, null);
                int indexOf = M0.indexOf("%");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(M0, str));
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(new URLSpan(str), indexOf, str.length() + indexOf, 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, this.P);
                String M02 = on6.M0(2131747385, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M02;
                eeVar.X = spannableStringBuilder;
                eeVar.l0 = false;
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.j(on6.M0(2131747423, null), new ou(this, str, str2, uuVar, (byte) 0));
                alertDialog$Builder.o();
                return;
            }
            P(str, str2, uuVar);
        }
    }

    public final void P(String str, String str2, uu uuVar) {
        rx rxVar;
        uu uuVar2 = this.R0;
        if (uuVar2 != null) {
            uuVar2.a(false);
        }
        this.R0 = uuVar;
        if (this.K0 != 0) {
            ConnectionsManager.getInstance(this.b0).cancelRequest(this.K0, false);
            this.K0 = 0;
        }
        boolean[] zArr = new boolean[1];
        if (l21.n(this.P, str, false)) {
            if (this.h0.isEmpty() && (rxVar = this.O) != null) {
                rxVar.a(false);
                return;
            }
            return;
        }
        pu puVar = new pu(this, str, zArr, uuVar);
        int i = this.M0 + 1;
        this.M0 = i;
        Z(true);
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = str;
        tL_messages_getWebPage.hash = 0;
        this.K0 = ConnectionsManager.getInstance(this.b0).sendRequest(tL_messages_getWebPage, new qu(this, i, uuVar, str2, puVar, tL_messages_getWebPage));
        if (uuVar != null) {
            uuVar.b = new ir7(this, i, uuVar, (byte) 5);
            uuVar.d();
        }
    }

    public final void Q() {
        int v0;
        int v02;
        TextView textView = this.G0;
        if (textView != null) {
            int i = j6c.c6;
            w2a c0 = j6c.c0(j6c.v0(null, i, false), 2, -1);
            i7c M = m7c.M(i);
            textView.setBackground(c0);
            m7c.j(textView, c0, null, M, null);
            m7c.X(this.G0, j6c.y8, null);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.F0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            m7c.h(j6c.A8, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
        ImageView imageView = this.v0;
        if (imageView != null) {
            m7c.s(imageView, j6c.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.v0;
            int i2 = j6c.t8;
            m7c.R(imageView2, j6c.c0(j6c.v0(null, i2, false), 1, -1), null, m7c.M(i2), null);
        }
        ImageView imageView3 = this.w0;
        if (imageView3 != null) {
            m7c.s(imageView3, j6c.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView4 = this.w0;
            int i3 = j6c.t8;
            m7c.R(imageView4, j6c.c0(j6c.v0(null, i3, false), 1, -1), null, m7c.M(i3), null);
        }
        ko koVar = this.x0;
        if (koVar != null) {
            m7c.U(koVar, j6c.A6, null);
        }
        vu vuVar = this.l0;
        if (vuVar != null) {
            m mVar = this.y0[0];
            if (mVar != null && hwa.r0) {
                v0 = mVar.getBackgroundColor();
            } else {
                v0 = j6c.v0(null, j6c.yl, false);
            }
            vuVar.setMenuColors(v0);
            vu vuVar2 = this.l0;
            m mVar2 = this.y0[0];
            if (mVar2 != null && hwa.r0) {
                v02 = mVar2.getActionBarColor();
            } else {
                v02 = j6c.v0(null, j6c.yl, false);
            }
            vuVar2.d(v02, true);
        }
        this.p0.setColor(j6c.v0(null, j6c.yl, false));
    }

    public final void S() {
        int K0;
        int i;
        boolean z = false;
        m mVar = this.y0[0];
        if (mVar.c.I != null && (K0 = mVar.d.K0()) != -1) {
            View m = this.y0[0].d.m(K0);
            if (m != null) {
                i = m.getTop();
            } else {
                i = 0;
            }
            String str = "article" + this.y0[0].c.I.id;
            SharedPreferences.Editor putInt = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).edit().putInt(str, K0).putInt(str.concat("o"), i);
            String concat = str.concat("r");
            Point point = cm.q;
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
                    m[] mVarArr = this.y0;
                    if (!isEmpty) {
                        lowerCase = mVarArr[0].c.I.cached_page.url.toLowerCase();
                    } else {
                        lowerCase = mVarArr[0].c.I.url.toLowerCase();
                    }
                    pageblockparagraph.text = fjd.d(textanchor.text, lowerCase, lowerCase2);
                    this.y0[0].c.getClass();
                    int I = dy.I(pageblockparagraph);
                    co9 x = this.y0[0].c.x(null, I);
                    View view = x.a;
                    this.y0[0].c.H(I, x, pageblockparagraph, 0, 0, false);
                    jz0 i2 = wz8.i(this.P, false, 1, null);
                    i2.w0 = false;
                    i2.x0 = false;
                    LinearLayout linearLayout = new LinearLayout(this.P);
                    linearLayout.setOrientation(1);
                    k4c k4cVar = new k4c();
                    this.U0 = k4cVar;
                    k4cVar.Q(linearLayout);
                    this.U0.D = new xu(this, (byte) 1);
                    ac acVar = new ac(this.P, (byte) 11);
                    acVar.setTextSize(1, 16.0f);
                    acVar.setTypeface(cm.o());
                    acVar.setText(on6.M0(2131748877, null));
                    if (this.y0[0].c.K) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    acVar.setGravity(i | 16);
                    acVar.setTextColor(j6c.v0(null, j6c.A6, false));
                    acVar.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
                    linearLayout.addView(acVar, new LinearLayout.LayoutParams(-1, cm.M(48.0f) + 1));
                    view.setTag("bottomSheet");
                    linearLayout.addView(view, zdf.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                    v4c m = this.U0.m(this.P);
                    gfa gfaVar = new gfa(this, this.P, linearLayout, (byte) 1);
                    i2.A0 = new su(this, (byte) 0);
                    gfaVar.addView(linearLayout, -1, -2);
                    gfaVar.addView(m, -1, -2);
                    i2.Q = gfaVar;
                    if (this.T0.w()) {
                        this.T0.e(false);
                    }
                    this.M = i2;
                    Y(i2);
                    return true;
                } else if (num2.intValue() >= 0 && num2.intValue() < this.y0[0].c.e.size()) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) this.y0[0].c.e.get(num2.intValue());
                    TL_iv.PageBlock w = w(pageBlock);
                    if ((w instanceof sx) && M((sx) w)) {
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
                            int I2 = dy.I(pageBlock);
                            co9 x2 = this.y0[0].c.x(null, I2);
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
                        g5b g5bVar = new g5b(this.y0[0].getContext());
                        g5bVar.a = num2.intValue();
                        g5bVar.s = (-cm.M(56.0f)) - num.intValue();
                        this.y0[0].d.v0(g5bVar);
                        return true;
                    }
                    this.y0[0].d.g1(num2.intValue(), (-cm.M(56.0f)) - num.intValue());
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
        vu vuVar = this.l0;
        if (vuVar != null && !vuVar.a0 && !vuVar.d0) {
            int j = Utilities.j(i, cm.M(56.0f), cm.M(24.0f));
            this.N0 = j;
            this.l0.setHeight(j);
            this.T0.x = this.N0;
            int i2 = 0;
            while (true) {
                m[] mVarArr = this.y0;
                if (i2 < mVarArr.length) {
                    mVarArr[i2].b.setTopGlowOffset(this.N0);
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
        rx rxVar;
        ae6 ae6Var = this.Z0;
        if (ae6Var != null) {
            ae6Var.a();
            this.Z0 = null;
        }
        this.Z0 = LaunchActivity.c0();
        this.Q = eVar;
        if (!(eVar instanceof m84)) {
            i = eVar.getCurrentAccount();
        } else {
            i = ztc.w0;
        }
        this.b0 = i;
        v18.f(i).b(this, v18.g2);
        v18.f(this.b0).b(this, v18.h2);
        v18.f(this.b0).b(this, v18.i2);
        v18.f(this.b0).b(this, v18.j2);
        v18.f(this.b0).b(this, v18.n4);
        Activity activity2 = this.P;
        if (activity2 != activity && (activity2 == null || !this.N || (rxVar = this.O) == null || rxVar.e == null)) {
            this.P = activity;
            this.a = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).getInt("font_type", 0);
            o(this, false);
            this.p0 = new Paint();
            this.q0 = activity.getResources().getDrawable(2131231628);
            this.r0 = new Paint();
            ArticleViewer$WindowView articleViewer$WindowView = new ArticleViewer$WindowView(this, activity);
            this.j0 = articleViewer$WindowView;
            articleViewer$WindowView.setWillNotDraw(false);
            this.j0.setClipChildren(true);
            this.j0.setFocusable(false);
            a aVar = new a(this, activity);
            this.k0 = aVar;
            this.j0.addView(aVar, zdf.e(-1, -1, 51));
            if (this.O == null) {
                this.j0.setFitsSystemWindows(true);
                this.k0.setOnApplyWindowInsetsListener(new vt((byte) 0));
            }
            FrameLayout frameLayout = new FrameLayout(activity);
            this.T = frameLayout;
            frameLayout.setBackgroundColor(-16777216);
            this.T.setVisibility(4);
            this.j0.addView(this.T, zdf.c(-1.0f, -1));
            iy iyVar = new iy(activity);
            this.V = iyVar;
            iyVar.setVisibility(0);
            this.V.setBackgroundColor(-16777216);
            this.T.addView(this.V, zdf.e(-1, -1, 17));
            this.U = new TextureView(activity);
            this.y0 = new m[2];
            int i4 = 0;
            while (true) {
                m[] mVarArr = this.y0;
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
                this.k0.addView(mVar, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
                mVar.b.setOnItemLongClickListener(new yt(this));
                mVar.b.setOnItemClickListener(new defpackage.n(this, mVar, (byte) 14));
                i4++;
            }
            this.k0.addView(new FrameLayout(activity), zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
            this.A0.setColor(-16777216);
            this.B0.setColor(-16777216);
            this.E0.setColor(-14408666);
            this.C0.setColor(-16777216);
            vu vuVar = new vu(this, activity);
            this.l0 = vuVar;
            if (this.O != null) {
                z = true;
            } else {
                z = false;
            }
            vuVar.i0 = z;
            this.k0.addView(vuVar, zdf.e(-1, -2, 48));
            this.l0.setOnClickListener(new defpackage.s(this, activity, (byte) 17));
            this.l0.f0.addTextChangedListener(new d7(this, (byte) 1));
            ib ibVar = new ib(activity);
            this.m0 = ibVar;
            ibVar.setOpenProgress(0.0f);
            this.m0.x.l(new defpackage.x(this, (byte) 3));
            this.k0.addView(this.m0, zdf.c(-1.0f, -1));
            this.n0 = new zt(this, (byte) 0);
            this.l0.P.setOnClickListener(new xt(this, (byte) 2));
            this.l0.P.setOnLongClickListener(new au(this, (byte) 0));
            this.l0.setMenuListener(new x0(this, activity, (byte) 2));
            this.l0.S.setOnClickListener(new xt(this, (byte) 3));
            b6 b6Var = new b6(this.P, (byte) 1);
            this.u0 = b6Var;
            b6Var.setOnTouchListener(new s8((byte) 14));
            this.u0.setWillNotDraw(false);
            this.u0.setTranslationY(cm.M(51.0f));
            this.u0.setVisibility(4);
            this.u0.setFocusable(true);
            this.u0.setFocusableInTouchMode(true);
            this.u0.setClickable(true);
            this.u0.setPadding(0, cm.M(3.0f), 0, 0);
            this.k0.addView(this.u0, zdf.e(-1, 51, 80));
            new k96(this.j0, false, new wt(this, (byte) 0));
            ImageView imageView = new ImageView(this.P);
            this.v0 = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            this.v0.setImageResource(2131232188);
            ImageView imageView2 = this.v0;
            int i5 = j6c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.s(imageView2, i5, null, mode);
            ImageView imageView3 = this.v0;
            int i6 = j6c.t8;
            m7c.R(imageView3, j6c.c0(j6c.v0(null, i6, false), 1, -1), null, m7c.M(i6), null);
            this.u0.addView(this.v0, zdf.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
            this.v0.setOnClickListener(new xt(this, (byte) 0));
            this.v0.setContentDescription(on6.M0(2131754774, null));
            ImageView imageView4 = new ImageView(this.P);
            this.w0 = imageView4;
            imageView4.setScaleType(scaleType);
            this.w0.setImageResource(2131232187);
            m7c.s(this.w0, i5, null, mode);
            m7c.R(this.w0, j6c.c0(j6c.v0(null, i6, false), 1, -1), null, m7c.M(i6), null);
            this.u0.addView(this.w0, zdf.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            this.w0.setOnClickListener(new xt(this, (byte) 1));
            this.w0.setContentDescription(on6.M0(2131754773, null));
            ko koVar = new ko(this.P, true, true, true);
            this.x0 = koVar;
            koVar.setScaleProperty(0.6f);
            this.x0.b(0.4f, 350L, i83.h);
            m7c.U(this.x0, i5, null);
            this.x0.setTextSize(cm.M(15.0f));
            this.x0.setTypeface(cm.o());
            this.x0.setGravity(3);
            this.x0.getDrawable().N = cm.q.x;
            this.u0.addView(this.x0, zdf.d(-2, -2.0f, 19, 18.0f, 0.0f, 108.0f, 0.0f));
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
                v0 = j6c.v0(null, j6c.U6, true);
            } else {
                v0 = j6c.v0(null, j6c.U6, false);
            }
            if (cm.B(v0) >= 0.721f && Build.VERSION.SDK_INT >= 26) {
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
            k4c k4cVar = new k4c();
            this.T0 = k4cVar;
            k4cVar.Q(this.y0[0].b);
            if (ep7.s1(this.b0).o4.s()) {
                this.T0.k0 = new yt(this);
            }
            k4c k4cVar2 = this.T0;
            k4cVar2.z0 = this.y0[0].d;
            k4cVar2.D = new xu(this, (byte) 0);
            this.k0.addView(k4cVar2.m(activity));
            a aVar2 = this.k0;
            qt8 qt8Var = new qt8(aVar2, aVar2);
            this.V0 = qt8Var;
            qt8Var.F = new yt(this);
            qt8Var.E = new sud(this, (byte) 6);
            this.p0.setColor(j6c.v0(null, j6c.yl, false));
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
        jz0 jz0Var = this.M;
        if (jz0Var != null) {
            jz0Var.dismiss();
            this.M = null;
        }
        jz0 i = wz8.i(this.P, false, 1, null);
        try {
            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e) {
            pj4.g(e, true);
            str2 = str;
        }
        i.R = str2;
        i.S = false;
        i.T = true;
        CharSequence[] charSequenceArr = {on6.M0(2131747423, null), on6.M0(2131751726, null)};
        ji jiVar = new ji(this, str, (byte) 1);
        i.O = charSequenceArr;
        i.N = jiVar;
        i.J0 = new ku(this, (byte) 1);
        Y(i);
    }

    public final void Y(jz0 jz0Var) {
        if (this.P != null) {
            try {
                jz0 jz0Var2 = this.o0;
                if (jz0Var2 != null) {
                    jz0Var2.dismiss();
                    this.o0 = null;
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            try {
                this.o0 = jz0Var;
                jz0Var.setCanceledOnTouchOutside(true);
                this.o0.setOnDismissListener(new ku(this, (byte) 0));
                jz0Var.show();
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
    }

    public final void Z(boolean z) {
        cm.r(this.n0);
        vu vuVar = this.l0;
        if (z) {
            vuVar.h0.a(false, 0.0f);
            this.l0.h0.a(true, 0.3f);
            cm.g3(this.n0, 100L);
            return;
        }
        vuVar.h0.a(true, 1.0f);
    }

    @Override
    public final void a(dy dyVar, y3c y3cVar) {
        String str;
        String str2;
        ni6 ni6Var;
        String lowerCase;
        if (y3cVar != null && (str = y3cVar.b) != null) {
            jz0 jz0Var = this.M;
            uu uuVar = null;
            if (jz0Var != null) {
                jz0Var.dismiss();
                this.M = null;
            }
            int lastIndexOf = str.lastIndexOf(35);
            boolean z = false;
            if (lastIndexOf != -1) {
                boolean isEmpty = TextUtils.isEmpty(dyVar.I.cached_page.url);
                TLRPC.WebPage webPage = dyVar.I;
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
                ax axVar = this.d;
                if (axVar != null && (ni6Var = this.b) != null) {
                    uuVar = new uu(this, axVar, ni6Var);
                }
                O(str, str2, uuVar);
            }
        }
    }

    public final void a0() {
        LaunchActivity launchActivity;
        FrameLayout frameLayout;
        if (this.a0 && (launchActivity = LaunchActivity.L1) != null && !launchActivity.isFinishing()) {
            boolean e = this.y0[0].e();
            m[] mVarArr = this.y0;
            if (e) {
                if (mVarArr[0].getWebView() != null) {
                    frameLayout = this.y0[0].f;
                } else {
                    return;
                }
            } else {
                m mVar = mVarArr[0];
                TLRPC.WebPage webPage = mVar.c.I;
                frameLayout = mVar;
                if (webPage == null) {
                    return;
                }
            }
            new d51(frameLayout, null).G(2131623982, 4, cm.Q2(on6.M0(2131752849, null), -1, 0, new zt(this, (byte) 8), null)).k(true);
        }
    }

    @Override
    public final boolean b(dy dyVar, TL_iv.PageBlock pageBlock) {
        int indexOf;
        List list;
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && eVar.getParentActivity() != null) {
            if ((pageBlock instanceof TL_iv.pageBlockVideo) && !cy.g(dyVar.I, pageBlock)) {
                list = Collections.singletonList(pageBlock);
                indexOf = 0;
            } else {
                ArrayList arrayList = new ArrayList(dyVar.f);
                indexOf = dyVar.f.indexOf(pageBlock);
                list = arrayList;
            }
            PhotoViewer q0 = PhotoViewer.q0();
            q0.T1(null, this.Q, null);
            if (q0.m1(null, null, null, null, null, null, null, indexOf, new dx(this, list), null, 0L, 0L, 0L, true, new kx(this, dyVar.I, list), null)) {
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
        ofFloat.addUpdateListener(new hu(this, (byte) 1));
        this.c1.addListener(new a8((byte) 2, this, z));
        this.c1.setDuration(320L);
        this.c1.setInterpolator(i83.h);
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
            if (((obj instanceof TLRPC.WebPage) && ((TLRPC.WebPage) obj).cached_page != null) || (obj instanceof yw)) {
                int i5 = 1;
                if (!z && i != 0) {
                    m[] mVarArr = this.y0;
                    m mVar = mVarArr[1];
                    mVarArr[1] = mVarArr[0];
                    mVarArr[0] = mVar;
                    this.l0.i();
                    this.e1.a(this.y0[0].getBackgroundColor(), true);
                    this.f1.a(this.y0[1].getBackgroundColor(), true);
                    rx rxVar = this.O;
                    if (rxVar != null) {
                        rxVar.z();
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
                    m mVar2 = this.y0[i4];
                    if (this.O == null) {
                        color = 0;
                    } else {
                        color = this.p0.getColor();
                    }
                    mVar2.setBackgroundColor(color);
                    this.y0[i4].setLayerType(2, null);
                    if (i == 1) {
                        m mVar3 = this.y0[0];
                        Point point = cm.q;
                        mVar3.setTranslationX(point.x);
                        this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[0], View.TRANSLATION_X, point.x, 0.0f));
                    } else if (i == -1) {
                        this.y0[0].setTranslationX(0.0f);
                        this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[1], View.TRANSLATION_X, 0.0f, cm.q.x));
                    }
                    this.z0.setDuration(320L);
                    this.z0.setInterpolator(i83.h);
                    this.z0.addListener(new c(this, i4));
                    this.j0.f = true;
                    vu vuVar = this.l0;
                    m mVar4 = this.y0[0];
                    if (mVar4 != null && hwa.r0) {
                        v0 = mVar4.getBackgroundColor();
                    } else {
                        v0 = j6c.v0(null, j6c.yl, false);
                    }
                    vuVar.setMenuColors(v0);
                    vu vuVar2 = this.l0;
                    m mVar5 = this.y0[0];
                    if (mVar5 != null && hwa.r0) {
                        v02 = mVar5.getActionBarColor();
                    } else {
                        v02 = j6c.v0(null, j6c.yl, false);
                    }
                    vuVar2.d(v02, true);
                    vu vuVar3 = this.l0;
                    m mVar6 = this.y0[0];
                    if (mVar6 != null && mVar6.d()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vuVar3.setIsTonsite(z2);
                    vu vuVar4 = this.l0;
                    m mVar7 = this.y0[0];
                    if (mVar7 != null && mVar7.c()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    vuVar4.setIsLocal(z3);
                    AnimatorSet animatorSet = this.z0;
                    Objects.requireNonNull(animatorSet);
                    cm.f3(new bu(animatorSet, (byte) 0));
                }
                if (!z) {
                    this.T0.e(true);
                }
                dy dyVar = this.y0[z ? 1 : 0].c;
                if (z) {
                    obj = y40.g(2, this.h0);
                }
                this.y0[z ? 1 : 0].a();
                if (obj instanceof TLRPC.WebPage) {
                    TLRPC.WebPage webPage = (TLRPC.WebPage) obj;
                    this.y0[z ? 1 : 0].setWeb(null);
                    this.y0[z ? 1 : 0].setType(0);
                    TL_iv.Page page = webPage.cached_page;
                    dyVar.K = page.rtl;
                    dyVar.I = webPage;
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
                                        dyVar.J = (TL_iv.pageBlockChannel) pageBlock2;
                                    }
                                }
                            }
                        } else if (i6 == 1 && dyVar.J != null) {
                        }
                        if (i6 == size - 1) {
                            i3 = i6;
                        } else {
                            i3 = 0;
                        }
                        dyVar.F(dyVar, pageBlock, 0, 0, i3);
                    }
                    dyVar.f();
                    if (this.h0.size() != 1 && i != -1) {
                        ug6 ug6Var = this.y0[z ? 1 : 0].d;
                        rx rxVar2 = this.O;
                        if (rxVar2 == null) {
                            i5 = 0;
                        }
                        if (rxVar2 != null) {
                            i2 = cm.M(32.0f);
                        } else {
                            i2 = 0;
                        }
                        ug6Var.g1(i5, i2);
                    } else {
                        SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("articles", 0);
                        String str = "article" + webPage.id;
                        int i7 = sharedPreferences.getInt(str, -1);
                        boolean z4 = sharedPreferences.getBoolean(str.concat("r"), true);
                        Point point2 = cm.q;
                        if (point2.x <= point2.y) {
                            i5 = 0;
                        }
                        if (z4 == i5) {
                            M = sharedPreferences.getInt(str.concat("o"), 0) - this.y0[z ? 1 : 0].b.getPaddingTop();
                        } else {
                            M = cm.M(10.0f);
                        }
                        if (i7 != -1) {
                            this.y0[z ? 1 : 0].d.g1(i7, M);
                        }
                    }
                } else if (obj instanceof yw) {
                    this.y0[z ? 1 : 0].setType(1);
                    this.y0[z ? 1 : 0].f();
                    this.y0[z ? 1 : 0].setWeb((yw) obj);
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
        uz0 uz0Var = new uz0();
        uz0Var.x = str;
        this.h0.add(uz0Var);
        this.l0.h(false);
        c0(i, uz0Var, false);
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
        if (this.l0 != null && (mVar = (mVarArr = this.y0)[0]) != null && mVarArr[1] != null) {
            int visibility = mVar.getVisibility();
            float f2 = 0.0f;
            if (visibility != 0) {
                translationX = 0.0f;
            } else {
                translationX = 1.0f - (this.y0[0].getTranslationX() / this.y0[0].getWidth());
            }
            float f3 = 1.0f - translationX;
            vu vuVar = this.l0;
            vuVar.d[0] = this.y0[0].getProgress();
            vuVar.invalidate();
            vu vuVar2 = this.l0;
            vuVar2.d[1] = this.y0[1].getProgress();
            vuVar2.invalidate();
            this.l0.setTransitionProgress(f3);
            vu vuVar3 = this.l0;
            if (!vuVar3.d0 && !vuVar3.a0) {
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
                        float U1 = cm.U1(f, f2, f3);
                        this.l0.Q.c(false, 1.0f - U1);
                        this.l0.T.a();
                        vu vuVar4 = this.l0;
                        if (U1 > 0.5f) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        vuVar4.setBackButtonCached(z3);
                    }
                    this.l0.setHasForward(this.y0[0].w);
                    this.l0.setIsLocal(this.y0[0].c());
                    vu vuVar5 = this.l0;
                    if (this.y0[0].getWebView() != null && this.y0[0].getWebView().b) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    vuVar5.setIsLoaded(z4);
                }
            }
            vu vuVar6 = this.l0;
            int actionBarColor = this.y0[0].getActionBarColor();
            ArticleViewer$WindowView articleViewer$WindowView2 = this.j0;
            if (!articleViewer$WindowView2.e && !articleViewer$WindowView2.f) {
                z = false;
            } else {
                z = true;
            }
            vuVar6.b(0, this.e1.a(actionBarColor, z));
            vu vuVar7 = this.l0;
            int actionBarColor2 = this.y0[1].getActionBarColor();
            ArticleViewer$WindowView articleViewer$WindowView3 = this.j0;
            if (!articleViewer$WindowView3.e && !articleViewer$WindowView3.f) {
                z2 = false;
            } else {
                z2 = true;
            }
            vuVar7.b(1, this.f1.a(actionBarColor2, z2));
            this.l0.d(lq2.f(f3, this.y0[0].getActionBarColor(), this.y0[1].getActionBarColor()), false);
            vu vuVar8 = this.l0;
            int i = (translationX > 0.5f ? 1 : (translationX == 0.5f ? 0 : -1));
            m[] mVarArr2 = this.y0;
            if (i > 0) {
                mVar2 = mVarArr2[0];
            } else {
                mVar2 = mVarArr2[1];
            }
            vuVar8.setMenuType(mVar2.a);
            rx rxVar = this.O;
            if (rxVar != null) {
                rxVar.c.invalidate();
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
        av avVar;
        ug7 messageObject;
        if (i == v18.j2) {
            ug7 ug7Var = (ug7) objArr[0];
            if (this.y0 != null) {
                int i3 = 0;
                while (true) {
                    m[] mVarArr = this.y0;
                    if (i3 < mVarArr.length) {
                        int childCount = mVarArr[i3].b.getChildCount();
                        for (int i4 = 0; i4 < childCount; i4++) {
                            View childAt = this.y0[i3].b.getChildAt(i4);
                            if (childAt instanceof av) {
                                ((av) childAt).a(true);
                            }
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            }
        } else if (i != v18.h2 && i != v18.i2) {
            if (i == v18.g2) {
                Integer num = (Integer) objArr[0];
                if (this.y0 != null) {
                    int i5 = 0;
                    while (true) {
                        m[] mVarArr2 = this.y0;
                        if (i5 < mVarArr2.length) {
                            int childCount2 = mVarArr2[i5].b.getChildCount();
                            int i6 = 0;
                            while (true) {
                                if (i6 < childCount2) {
                                    View childAt2 = this.y0[i5].b.getChildAt(i6);
                                    if ((childAt2 instanceof av) && (messageObject = (avVar = (av) childAt2).getMessageObject()) != null && messageObject.f1() == num.intValue()) {
                                        ug7 ug7Var2 = MediaController.x().y0;
                                        if (ug7Var2 != null) {
                                            messageObject.b0 = ug7Var2.b0;
                                            messageObject.i0 = ug7Var2.i0;
                                            messageObject.j0 = ug7Var2.j0;
                                            avVar.b();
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
            } else if (i == v18.n4 && this.y0 != null) {
                int i7 = 0;
                while (true) {
                    m[] mVarArr3 = this.y0;
                    if (i7 < mVarArr3.length) {
                        int childCount3 = mVarArr3[i7].b.getChildCount();
                        for (int i8 = 0; i8 < childCount3; i8++) {
                            View childAt3 = this.y0[i7].b.getChildAt(i8);
                            if (childAt3 instanceof tw) {
                                ((tw) childAt3).e.invalidate();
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
                m[] mVarArr4 = this.y0;
                if (i9 < mVarArr4.length) {
                    int childCount4 = mVarArr4[i9].b.getChildCount();
                    for (int i10 = 0; i10 < childCount4; i10++) {
                        View childAt4 = this.y0[i9].b.getChildAt(i10);
                        if (childAt4 instanceof av) {
                            av avVar2 = (av) childAt4;
                            if (avVar2.getMessageObject() != null) {
                                avVar2.a(true);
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
        this.h0.add(webPage);
        this.l0.h(false);
        c0(i, webPage, false);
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
        ko koVar = this.x0;
        if (size == 0) {
            koVar.setText(on6.M0(2131747777, null));
        } else if (size == 1) {
            koVar.setText(on6.M0(2131747433, null));
        } else {
            koVar.setText(String.format(on6.J0(size, "CountOfResults"), Integer.valueOf(i + 1), Integer.valueOf(size)));
        }
    }

    public final void g0(boolean z) {
        boolean z2;
        boolean z3 = false;
        this.l0.g(0, this.y0[0].getTitle(), z);
        this.l0.f(0, this.y0[0].getSubtitle());
        vu vuVar = this.l0;
        if (this.y0[0].e() && this.y0[0].getWebView() != null && this.y0[0].getWebView().I) {
            z2 = true;
        } else {
            z2 = false;
        }
        vuVar.e(0, z2);
        this.l0.g(1, this.y0[1].getTitle(), z);
        this.l0.f(1, this.y0[1].getSubtitle());
        vu vuVar2 = this.l0;
        if (this.y0[1].e() && this.y0[1].getWebView() != null && this.y0[1].getWebView().I) {
            z3 = true;
        }
        vuVar2.e(1, z3);
    }

    public final void h() {
        this.O0 = false;
        zw zwVar = this.P0;
        if (zwVar != null) {
            this.j0.removeCallbacks(zwVar);
            this.P0 = null;
        }
        zw zwVar2 = this.Q0;
        if (zwVar2 != null) {
            this.j0.removeCallbacks(zwVar2);
            this.Q0 = null;
        }
    }

    public final void j(eu euVar) {
        if (this.N0 == cm.M(56.0f)) {
            if (euVar != null) {
                euVar.run();
                return;
            }
            return;
        }
        ValueAnimator duration = ValueAnimator.ofObject(new IntEvaluator(), Integer.valueOf(this.N0), Integer.valueOf(cm.M(56.0f))).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new hu(this, (byte) 0));
        duration.addListener(new defpackage.g0(euVar, (byte) 11));
        if (euVar != null) {
            duration.setDuration(duration.getDuration() / 2);
        }
        duration.start();
    }

    public final void k() {
        long j;
        ww wwVar;
        gx gxVar = this.y0[0].b;
        if (gxVar != null && this.a0) {
            float measuredHeight = gxVar.getMeasuredHeight() / 2.0f;
            Uri uri = null;
            float f = 0.0f;
            ww wwVar2 = null;
            for (int i = 0; i < gxVar.getChildCount(); i++) {
                View childAt = gxVar.getChildAt(i);
                if (childAt instanceof ww) {
                    float measuredHeight2 = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop();
                    if (wwVar2 == null || Math.abs(measuredHeight - measuredHeight2) < Math.abs(measuredHeight - f)) {
                        wwVar2 = (ww) childAt;
                        f = measuredHeight2;
                    }
                }
            }
            boolean z = PhotoViewer.q0().f;
            if (z || ((wwVar = this.y) != null && wwVar != wwVar2 && this.x != null)) {
                VideoPlayerHolderBase videoPlayerHolderBase = this.x;
                if (videoPlayerHolderBase != null) {
                    ww wwVar3 = this.y;
                    long j2 = wwVar3.P.video_id;
                    xw a = xw.a(videoPlayerHolderBase, wwVar3);
                    wwVar3.c(a);
                    this.H.k(j2, a);
                    ww wwVar4 = this.y;
                    xw xwVar = wwVar4.Q;
                    if (xwVar != null) {
                        Bitmap bitmap = xwVar.b;
                        if (bitmap != null) {
                            wwVar4.e.e0(bitmap);
                        }
                        this.y.e(false);
                    }
                    this.x.release(null);
                }
                this.x = null;
                this.y = null;
            }
            if (!z && wwVar2 != null) {
                int i2 = ww.c0;
                bu5 bu5Var = wwVar2.a;
                if (wwVar2.S != null && bu5Var.x == null) {
                    bu5Var.x = new vw(wwVar2).with(wwVar2.n);
                    TLRPC.Document document = wwVar2.S;
                    for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                        if (document.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i3);
                            wwVar2.h.a(tL_documentAttributeVideo.w / tL_documentAttributeVideo.h, 0);
                        }
                    }
                    TLRPC.WebPage webPage = wwVar2.b.I;
                    if (webPage != null) {
                        uri = xk4.d(((o) bu5Var).b0, webPage, document);
                    }
                    if (uri != null) {
                        VideoPlayerHolderBase videoPlayerHolderBase2 = bu5Var.x;
                        xw xwVar2 = wwVar2.Q;
                        if (xwVar2 == null) {
                            j = 0;
                        } else {
                            j = xwVar2.a;
                        }
                        videoPlayerHolderBase2.seekTo(j);
                        bu5Var.x.preparePlayer(uri, true, 1.0f);
                        bu5Var.x.play();
                    }
                }
                this.y = wwVar2;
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
                rx rxVar = this.O;
                if (rxVar != null) {
                    rxVar.a(false);
                    return;
                }
                if (this.T.getVisibility() == 0) {
                    if (this.S != null) {
                        this.T.setVisibility(4);
                        this.W.onCustomViewHidden();
                        this.T.removeView(this.S);
                        this.S = null;
                    } else {
                        vjd vjdVar = this.J0;
                        if (vjdVar != null && vjdVar.a0) {
                            vjdVar.a0 = false;
                            vjdVar.m();
                            vjdVar.l(false);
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
                vu vuVar = this.l0;
                if (vuVar.a0) {
                    vuVar.h(false);
                } else if (vuVar.d0) {
                    vuVar.k(false);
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
                            Object n = nk4.n(1, arrayList);
                            if (n instanceof yw) {
                                ((yw) n).a();
                            }
                            if (n instanceof TLRPC.WebPage) {
                                fjd.o((TLRPC.WebPage) n);
                            }
                            c0(-1, arrayList.get(arrayList.size() - 1), false);
                            return;
                        }
                    }
                    v18.f(this.b0).n(this, v18.g2);
                    v18.f(this.b0).n(this, v18.h2);
                    v18.f(this.b0).n(this, v18.i2);
                    v18.f(this.b0).n(this, v18.j2);
                    v18.f(this.b0).n(this, v18.n4);
                    ae6 ae6Var = this.Z0;
                    if (ae6Var != null) {
                        ae6Var.a();
                        this.Z0 = null;
                    }
                    this.Q = null;
                    try {
                        jz0 jz0Var = this.o0;
                        if (jz0Var != null) {
                            jz0Var.dismiss();
                            this.o0 = null;
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, property, 0.0f), ObjectAnimator.ofFloat(this.k0, property, 0.0f), ObjectAnimator.ofFloat(this.j0, View.TRANSLATION_X, 0.0f, cm.M(56.0f)));
                    this.d0 = (byte) 2;
                    this.e0 = new zt(this, (byte) 6);
                    animatorSet.setDuration(150L);
                    animatorSet.setInterpolator(this.g0);
                    animatorSet.addListener(new defpackage.g0(this, (byte) 12));
                    this.f0 = System.currentTimeMillis();
                    this.k0.setLayerType(2, null);
                    animatorSet.start();
                    while (true) {
                        cu6 cu6Var = this.H;
                        if (i < cu6Var.m()) {
                            xw xwVar = (xw) cu6Var.n(i);
                            Bitmap bitmap = xwVar.b;
                            if (bitmap != null) {
                                bitmap.recycle();
                                xwVar.b = null;
                            }
                            i++;
                        } else {
                            cu6Var.b();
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
                if (obj instanceof yw) {
                    m mVar = this.y0[0];
                    if (mVar != null && mVar.O == obj) {
                        ((yw) obj).c(mVar);
                    }
                    m mVar2 = this.y0[1];
                    if (mVar2 != null && mVar2.O == obj) {
                        ((yw) obj).c(mVar2);
                    }
                    ((yw) obj).a();
                } else if (obj instanceof TLRPC.WebPage) {
                    fjd.o((TLRPC.WebPage) obj);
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
                    pj4.g(e, true);
                }
            }
            int i = 0;
            while (true) {
                int size = this.R.size();
                arrayList = this.R;
                if (i >= size) {
                    break;
                }
                ((j) arrayList.get(i)).a(true);
                i++;
            }
            arrayList.clear();
            try {
                this.P.getWindow().clearFlags(128);
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
            this.P = null;
            this.Q = null;
            h1 = null;
        }
    }

    public o() {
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
        this.W0 = new ro(new int[]{v18.r, v18.s});
        this.X0 = new ld[2];
        this.b1 = -1;
        zt ztVar = new zt(this, (byte) 1);
        i83 i83Var = i83.h;
        this.e1 = new gm(ztVar, 320L, i83Var);
        this.f1 = new gm(new zt(this, (byte) 4), 320L, i83Var);
        this.N = false;
        this.O = null;
    }
}
