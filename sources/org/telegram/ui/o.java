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
public final class o extends ev5 implements r28 {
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
    public bld I0;
    public bld J0;
    public int K0;
    public int L0;
    public int M0;
    public final boolean N;
    public int N0;
    public final sy O;
    public boolean O0;
    public Activity P;
    public zx P0;
    public org.telegram.ui.ActionBar.e Q;
    public zx Q0;
    public final ArrayList R;
    public uv R0;
    public View S;
    public int S0;
    public FrameLayout T;
    public f5c T0;
    public TextureView U;
    public f5c U0;
    public iz V;
    public cu8 V0;
    public WebChromeClient.CustomViewCallback W;
    public final rp W0;
    public WindowInsets X;
    public final me[] X0;
    public boolean Y;
    public boolean Y0;
    public boolean Z;
    public gf6 Z0;
    public boolean a0;
    public gs7 a1;
    public int b0;
    public int b1;
    public int c0;
    public ValueAnimator c1;
    public byte d0;
    public float d1;
    public Runnable e0;
    public final gn e1;
    public long f0;
    public final gn f1;
    public final DecelerateInterpolator g0;
    public final ArrayList h0;
    public WindowManager.LayoutParams i0;
    public ArticleViewer$WindowView j0;
    public a k0;
    public vv l0;
    public ib m0;
    public zu n0;
    public h01 o0;
    public Paint p0;
    public Drawable q0;
    public Paint r0;
    public boolean s0;
    public float t0;
    public b6 u0;
    public ImageView v0;
    public ImageView w0;
    public kp x0;
    public m[] y0;
    public AnimatorSet z0;
    public static final HashSet g1 = new HashSet();
    public static volatile o h1 = null;
    public static final b i1 = new tp("innerTranslationX", (byte) 0);
    public static final TextPaint j1 = new TextPaint(1);
    public static final ny k1 = new ny();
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
        this.W0 = new rp(new int[]{v28.r, v28.s});
        this.X0 = new me[2];
        this.b1 = -1;
        zu zuVar = new zu(this, (byte) 1);
        k93 k93Var = k93.h;
        this.e1 = new gn(zuVar, 320L, k93Var);
        this.f1 = new gn(new zu(this, (byte) 4), 320L, k93Var);
        this.N = true;
        this.O = new sy(this, eVar);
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

    public static android.text.TextPaint B(defpackage.ev5 r21, org.telegram.tgnet.tl.TL_iv.RichText r22, org.telegram.tgnet.tl.TL_iv.RichText r23, org.telegram.tgnet.tl.TL_iv.PageBlock r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.B(ev5, org.telegram.tgnet.tl.TL_iv$RichText, org.telegram.tgnet.tl.TL_iv$RichText, org.telegram.tgnet.tl.TL_iv$PageBlock):android.text.TextPaint");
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
        if (!(pageBlock instanceof vy) && !(pageBlock instanceof xy)) {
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

    public static boolean M(ty tyVar) {
        boolean z;
        TL_iv.PageBlock w = w(tyVar.a);
        if (w instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                return true;
            }
        } else if (w instanceof ty) {
            ty tyVar2 = (ty) w;
            TL_iv.PageBlock w2 = w(tyVar2.b);
            if (w2 instanceof TL_iv.pageBlockDetails) {
                TL_iv.pageBlockDetails pageblockdetails2 = (TL_iv.pageBlockDetails) w2;
                if (!pageblockdetails2.open) {
                    pageblockdetails2.open = true;
                    z = true;
                    if (!M(tyVar2) || z) {
                        return true;
                    }
                }
            }
            z = false;
            if (!M(tyVar2)) {
            }
            return true;
        }
        return false;
    }

    public static void R(ev5 ev5Var) {
        if (ev5Var.b != null || ev5Var.f != null) {
            View view = ev5Var.f;
            ev5Var.c.e(true);
            ev5Var.b = null;
            ev5Var.d = null;
            ev5Var.f = null;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public static void c(String str, int i, FrameLayout frameLayout, sy syVar, z6c z6cVar) {
        String r = ly0.r(str);
        long e = yuc.h(i).e();
        epa.B(i).q0(cpa.a(e, r));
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
        v28.f(i).k(v28.J1, new qh7(i, tL_message, false, false));
        new b61(frameLayout, z6cVar).Q(2131624202, 36, cn.R2(uo6.M0(2131742286, null), -1, 0, new jv(syVar, e, (byte) 0), null)).k(true);
    }

    public static void e0(ev5 ev5Var) {
        TextPaint textPaint = r1;
        if (textPaint != null) {
            textPaint.setColor(d7c.v0(null, d7c.A6, false));
        }
        TextPaint textPaint2 = s1;
        if (textPaint2 != null) {
            textPaint2.setColor(d7c.v0(null, d7c.A6, false));
        }
        TextPaint textPaint3 = l1;
        if (textPaint3 != null) {
            textPaint3.setColor(d7c.v0(null, d7c.A6, false));
        }
        TextPaint textPaint4 = n1;
        if (textPaint4 != null) {
            textPaint4.setColor(d7c.v0(null, d7c.A6, false));
        }
        TextPaint textPaint5 = o1;
        if (textPaint5 != null) {
            textPaint5.setColor(-1);
        }
        TextPaint textPaint6 = p1;
        if (textPaint6 != null) {
            textPaint6.setColor(d7c.v0(null, d7c.A6, false));
        }
        TextPaint textPaint7 = q1;
        if (textPaint7 != null) {
            textPaint7.setColor(d7c.v0(null, d7c.s6, false));
        }
        TextPaint textPaint8 = m1;
        if (textPaint8 != null) {
            textPaint8.setColor(d7c.v0(null, d7c.s6, false));
        }
        o(ev5Var, true);
        ny nyVar = k1;
        ny.a(ev5Var, nyVar.d);
        ny.a(ev5Var, nyVar.e);
        ny.a(ev5Var, nyVar.g);
        ny.a(ev5Var, nyVar.f);
        ny.a(ev5Var, nyVar.h);
        ny.a(ev5Var, nyVar.i);
        ny.a(ev5Var, nyVar.j);
        ny.a(ev5Var, nyVar.k);
        ny.a(ev5Var, nyVar.l);
        ny.a(ev5Var, nyVar.m);
        ny.a(ev5Var, nyVar.n);
        ny.a(ev5Var, nyVar.t);
        ny.a(ev5Var, nyVar.s);
        ny.a(ev5Var, nyVar.q);
        ny.a(ev5Var, nyVar.r);
        ny.a(ev5Var, nyVar.u);
        ny.a(ev5Var, nyVar.w);
        ny.a(ev5Var, nyVar.x);
        ny.a(ev5Var, nyVar.b);
        ny.a(ev5Var, nyVar.c);
        ny.a(ev5Var, nyVar.o);
        ny.a(ev5Var, nyVar.p);
        ny.a(ev5Var, nyVar.v);
        ny.a(ev5Var, nyVar.y);
        ny.a(ev5Var, nyVar.z);
        ny.a(ev5Var, nyVar.A);
    }

    public static SpannableStringBuilder f(int i, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) uo6.M0(i, null));
        return spannableStringBuilder;
    }

    public static CharSequence g(ev5 ev5Var, dz dzVar, ay ayVar) {
        StaticLayout staticLayout;
        if (ayVar != null && (staticLayout = ayVar.d) != null) {
            SpannableStringBuilder spannableStringBuilder = ayVar.H;
            if (spannableStringBuilder != null) {
                return spannableStringBuilder;
            }
            CharSequence text = staticLayout.getText();
            if (!(text instanceof Spannable)) {
                return text;
            }
            Spannable spannable = (Spannable) text;
            t4c[] t4cVarArr = (t4c[]) spannable.getSpans(0, spannable.length(), t4c.class);
            SpannableStringBuilder spannableStringBuilder2 = text;
            if (t4cVarArr != null) {
                spannableStringBuilder2 = text;
                if (t4cVarArr.length != 0) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannable);
                    for (t4c t4cVar : t4cVarArr) {
                        int spanStart = spannableStringBuilder3.getSpanStart(t4cVar);
                        int spanEnd = spannableStringBuilder3.getSpanEnd(t4cVar);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            spannableStringBuilder3.setSpan(new pm(ev5Var, dzVar, t4cVar, (byte) 1), spanStart, spanEnd, 33);
                        }
                    }
                    ayVar.H = spannableStringBuilder3;
                    spannableStringBuilder2 = spannableStringBuilder3;
                }
            }
            return spannableStringBuilder2;
        }
        return null;
    }

    public static TL_iv.PageBlock h0(TL_iv.PageBlock pageBlock, ty tyVar) {
        if (pageBlock instanceof vy) {
            vy vyVar = (vy) pageBlock;
            vy vyVar2 = new vy();
            vyVar2.a = vyVar.a;
            vyVar2.b = vyVar.b;
            vyVar2.c = vyVar.c;
            vyVar2.d = h0(vyVar.d, tyVar);
            return vyVar2;
        } else if (pageBlock instanceof xy) {
            xy xyVar = (xy) pageBlock;
            xy xyVar2 = new xy();
            xyVar2.a = xyVar.a;
            xyVar2.b = xyVar.b;
            xyVar2.c = xyVar.c;
            xyVar2.d = h0(xyVar.d, tyVar);
            return xyVar2;
        } else {
            return tyVar;
        }
    }

    public static boolean i(defpackage.ev5 r25, defpackage.dz r26, android.view.MotionEvent r27, android.view.View r28, defpackage.ay r29, int r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.i(ev5, dz, android.view.MotionEvent, android.view.View, ay, int, int):boolean");
    }

    public static ay m(ev5 ev5Var, View view, CharSequence charSequence, TL_iv.RichText richText, int i, int i2, TL_iv.PageBlock pageBlock, dz dzVar) {
        return n(ev5Var, view, charSequence, richText, i, i2, pageBlock, Layout.Alignment.ALIGN_NORMAL, 0, dzVar);
    }

    public static defpackage.ay n(defpackage.ev5 r19, android.view.View r20, java.lang.CharSequence r21, org.telegram.tgnet.tl.TL_iv.RichText r22, int r23, int r24, org.telegram.tgnet.tl.TL_iv.PageBlock r25, android.text.Layout.Alignment r26, int r27, defpackage.dz r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.n(ev5, android.view.View, java.lang.CharSequence, org.telegram.tgnet.tl.TL_iv$RichText, int, int, org.telegram.tgnet.tl.TL_iv$PageBlock, android.text.Layout$Alignment, int, dz):ay");
    }

    public static void o(ev5 ev5Var, boolean z) {
        int i;
        if (v1 == null) {
            v1 = new Paint();
            u1 = new Paint();
            Paint paint = new Paint(1);
            x1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            x1.setStrokeWidth(cn.M(1.0f));
            Paint paint2 = new Paint();
            y1 = paint2;
            paint2.setStyle(style);
            y1.setStrokeWidth(cn.M(1.0f) / 2.0f);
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
        int v0 = d7c.v0(null, d7c.X5, false);
        float green = Color.green(v0) * 0.7152f;
        float A = y50.A(Color.blue(v0), 0.0722f, green + (Color.red(v0) * 0.2126f), 255.0f);
        Paint paint3 = D1;
        if (A <= 0.705f) {
            i = -3041234;
        } else {
            i = -6551;
        }
        paint3.setColor(i);
        Paint paint4 = C1;
        int i2 = d7c.E6;
        paint4.setColor(d7c.v0(null, i2, false) & 872415231);
        C1.setPathEffect(jj6.c());
        B1.setColor(d7c.v0(null, i2, false) & 872415231);
        B1.setPathEffect(jj6.c());
        Paint paint5 = y1;
        int i3 = d7c.e6;
        paint5.setColor(d7c.v0(null, i3, false));
        x1.setColor(d7c.v0(null, i3, false));
        t1.setColor(251658240);
        w1.setColor(d7c.v0(null, d7c.X6, false));
        E1.setColor(d7c.v0(null, i2, false) & 872415231);
        E1.setPathEffect(jj6.c());
        int v02 = d7c.v0(null, d7c.G6, false);
        int red = Color.red(v02);
        int green2 = Color.green(v02);
        int blue = Color.blue(v02);
        A1.setColor(Color.argb(20, red, green2, blue));
        z1.setColor(Color.argb(34, red, green2, blue));
        int v03 = d7c.v0(null, i2, false);
        u1.setColor(Color.argb(20, Color.red(v03), Color.green(v03), Color.blue(v03)));
        v1.setColor(d7c.v0(null, d7c.Fd, false));
    }

    public static void r(Canvas canvas, ev5 ev5Var, TL_iv.PageBlock pageBlock, int i) {
        int i2;
        int M;
        int M2;
        if (pageBlock != null && ev5Var != null && v1 != null) {
            int i3 = 0;
            if (pageBlock.bottom) {
                i2 = cn.M(6.0f);
            } else {
                i2 = 0;
            }
            int i4 = i - i2;
            int i5 = pageBlock.quoteLevels;
            if (i5 == 0) {
                if (pageBlock.level > 0) {
                    canvas.drawRect(cn.M(18.0f), 0.0f, cn.M(2.0f) + M2, i4, v1);
                    return;
                }
                return;
            }
            while (i5 != 0) {
                if ((i5 & 1) != 0) {
                    canvas.drawRect(cn.M((i3 * 14) + 18), 0.0f, cn.M(2.0f) + M, i4, v1);
                }
                i5 >>>= 1;
                i3++;
            }
        }
    }

    public static void s(defpackage.ev5 r2, android.graphics.Canvas r3, defpackage.e5c r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.o.s(ev5, android.graphics.Canvas, e5c, int):void");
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
        en9 en9Var;
        if (view instanceof ww) {
            en9 en9Var2 = ((ww) view).d;
            if (en9Var2 != null) {
                return v(en9Var2.a);
            }
            return view;
        } else if ((view instanceof zw) && (en9Var = ((zw) view).d) != null) {
            return v(en9Var.a);
        } else {
            return view;
        }
    }

    public static TL_iv.PageBlock w(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof vy) {
            TL_iv.PageBlock pageBlock2 = ((vy) pageBlock).d;
            if (pageBlock2 != null) {
                return w(pageBlock2);
            }
            return pageBlock2;
        } else if (pageBlock instanceof xy) {
            TL_iv.PageBlock pageBlock3 = ((xy) pageBlock).d;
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

    public static CharSequence z(ev5 ev5Var, TLRPC.WebPage webPage, View view, TL_iv.RichText richText, TL_iv.RichText richText2, TL_iv.PageBlock pageBlock, int i) {
        boolean z;
        int i2;
        t4c t4cVar;
        t4c t4cVar2;
        TextPaint textPaint = null;
        if (richText2 == null) {
            return null;
        }
        if (richText2 instanceof TL_iv.textFixed) {
            return z(ev5Var, webPage, view, richText, ((TL_iv.textFixed) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textItalic) {
            return z(ev5Var, webPage, view, richText, ((TL_iv.textItalic) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textBold) {
            return z(ev5Var, webPage, view, richText, ((TL_iv.textBold) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textUnderline) {
            return z(ev5Var, webPage, view, richText, ((TL_iv.textUnderline) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textStrike) {
            return z(ev5Var, webPage, view, richText, ((TL_iv.textStrike) richText2).text, pageBlock, i);
        }
        if (richText2 instanceof TL_iv.textEmail) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z(ev5Var, webPage, view, richText, ((TL_iv.textEmail) richText2).text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
            if (spannableStringBuilder.length() != 0) {
                if (metricAffectingSpanArr == null || metricAffectingSpanArr.length == 0) {
                    textPaint = B(ev5Var, richText, richText2, pageBlock);
                }
                spannableStringBuilder.setSpan(new t4c(textPaint, "mailto:" + C(richText2)), 0, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = 0;
        if (richText2 instanceof TL_iv.textUrl) {
            TL_iv.textUrl texturl = (TL_iv.textUrl) richText2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z(ev5Var, webPage, view, richText, texturl.text, pageBlock, i));
            MetricAffectingSpan[] metricAffectingSpanArr2 = (MetricAffectingSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), MetricAffectingSpan.class);
            if (metricAffectingSpanArr2 == null || metricAffectingSpanArr2.length == 0) {
                textPaint = B(ev5Var, richText, richText2, pageBlock);
            }
            if (texturl.webpage_id != 0) {
                t4cVar2 = new t4c(textPaint, C(richText2));
            } else {
                t4cVar2 = new t4c(textPaint, C(richText2));
            }
            if (spannableStringBuilder2.length() != 0) {
                spannableStringBuilder2.setSpan(t4cVar2, 0, spannableStringBuilder2.length(), 33);
            }
            return spannableStringBuilder2;
        } else if (richText2 instanceof TL_iv.textPlain) {
            return ((TL_iv.textPlain) richText2).text;
        } else {
            if (richText2 instanceof TL_iv.textAnchor) {
                TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText2;
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(z(ev5Var, webPage, view, richText, textanchor.text, pageBlock, i));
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
                        CharSequence z2 = z(ev5Var, webPage, view, richText, richText3, pageBlock, i);
                        int A = A(x);
                        int length = spannableStringBuilder4.length();
                        spannableStringBuilder4.append(z2);
                        if (A != 0 && !(z2 instanceof SpannableStringBuilder)) {
                            if ((A & 8) == 0 && (A & 512) == 0) {
                                if (length != spannableStringBuilder4.length()) {
                                    TextPaint B = B(ev5Var, richText, x, pageBlock);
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
                                    t4cVar = new t4c(B(ev5Var, richText, x, pageBlock), C);
                                } else {
                                    t4cVar = new t4c(B(ev5Var, richText, x, pageBlock), C);
                                }
                                if (length != spannableStringBuilder4.length()) {
                                    spannableStringBuilder4.setSpan(t4cVar, length, spannableStringBuilder4.length(), 33);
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
                    return z(ev5Var, webPage, view, richText, ((TL_iv.textSubscript) richText2).text, pageBlock, i);
                } else {
                    if (richText2 instanceof TL_iv.textSuperscript) {
                        return z(ev5Var, webPage, view, richText, ((TL_iv.textSuperscript) richText2).text, pageBlock, i);
                    }
                    if (richText2 instanceof TL_iv.textMarked) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(z(ev5Var, webPage, view, richText, ((TL_iv.textMarked) richText2).text, pageBlock, i));
                        MetricAffectingSpan[] metricAffectingSpanArr3 = (MetricAffectingSpan[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), MetricAffectingSpan.class);
                        if (spannableStringBuilder5.length() != 0) {
                            if (metricAffectingSpanArr3 == null || metricAffectingSpanArr3.length == 0) {
                                textPaint = B(ev5Var, richText, richText2, pageBlock);
                            }
                            ?? metricAffectingSpan3 = new MetricAffectingSpan();
                            metricAffectingSpan3.a = textPaint;
                            spannableStringBuilder5.setSpan(metricAffectingSpan3, 0, spannableStringBuilder5.length(), 33);
                        }
                        return spannableStringBuilder5;
                    } else if (richText2 instanceof TL_iv.textSpoiler) {
                        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(z(ev5Var, webPage, view, richText, ((TL_iv.textSpoiler) richText2).text, pageBlock, i));
                        if (spannableStringBuilder6.length() != 0) {
                            ?? obj = new Object();
                            obj.a |= 256;
                            spannableStringBuilder6.setSpan(new w5c(obj, 0), 0, spannableStringBuilder6.length(), 33);
                        }
                        return spannableStringBuilder6;
                    } else if (richText2 instanceof TL_iv.textPhone) {
                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(z(ev5Var, webPage, view, richText, ((TL_iv.textPhone) richText2).text, pageBlock, i));
                        MetricAffectingSpan[] metricAffectingSpanArr4 = (MetricAffectingSpan[]) spannableStringBuilder7.getSpans(0, spannableStringBuilder7.length(), MetricAffectingSpan.class);
                        if (spannableStringBuilder7.length() != 0) {
                            if (metricAffectingSpanArr4 == null || metricAffectingSpanArr4.length == 0) {
                                textPaint = B(ev5Var, richText, richText2, pageBlock);
                            }
                            spannableStringBuilder7.setSpan(new t4c(textPaint, "tel:" + C(richText2)), 0, spannableStringBuilder7.length(), 33);
                        }
                        return spannableStringBuilder7;
                    } else if (richText2 instanceof TL_iv.textImage) {
                        TL_iv.textImage textimage = (TL_iv.textImage) richText2;
                        TLRPC.Document a = cz.a(webPage, textimage.document_id);
                        TLRPC.Photo e = cz.e(webPage, textimage.photo_id);
                        if (a != null) {
                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("*");
                            int M = cn.M(textimage.w);
                            int M2 = cn.M(textimage.h);
                            int abs = Math.abs(i);
                            if (M > abs) {
                                M2 = (int) (M2 * (abs / M));
                                M = abs;
                            }
                            if (view != null) {
                                int i7 = d7c.X5;
                                ((o) ev5Var).getClass();
                                if (cn.B(d7c.v0(null, i7, false)) <= 0.705f) {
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
                                    imageReceiver.k1 = new s0c((byte) 28);
                                }
                                imageReceiver.Y(tz5.b(a), str2, tz5.c(mk4.y(a.thumbs, 90, false, null, false), a), str2, null, -1L, null, webPage, 1);
                                spannableStringBuilder8.setSpan(replacementSpan, 0, spannableStringBuilder8.length(), 33);
                            }
                            return spannableStringBuilder8;
                        } else if (e instanceof ikd) {
                            ikd ikdVar = (ikd) e;
                            SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder("*");
                            int M3 = cn.M(textimage.w);
                            int M4 = cn.M(textimage.h);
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
                                jkd.g(ikdVar, imageReceiver2, new wd((byte) 10));
                                spannableStringBuilder9.setSpan(replacementSpan2, 0, spannableStringBuilder9.length(), 33);
                            }
                            return spannableStringBuilder9;
                        }
                    } else if (richText2 instanceof TL_iv.textMath) {
                        TL_iv.textMath textmath = (TL_iv.textMath) richText2;
                        if (textmath.bitmap == null && !textmath.tried) {
                            textmath.tried = true;
                            rc6 a2 = rc6.a(textmath.source, cn.M(20.0f), true);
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
                            int i10 = d7c.A6;
                            ((o) ev5Var).getClass();
                            spannableStringBuilder10.setSpan(new q4c(view, bitmap, i8, i9, d7c.v0(null, i10, false), textmath.depth), 0, spannableStringBuilder10.length(), 33);
                            String str4 = textmath.source;
                            if (str4 != null && !str4.isEmpty()) {
                                spannableStringBuilder10.setSpan(new k5c(textmath.source), 0, spannableStringBuilder10.length(), 33);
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
        sy syVar = this.O;
        boolean z2 = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            a aVar = this.k0;
            if (syVar != null) {
                x = syVar.M * syVar.c.getWidth();
            } else {
                x = aVar.getX();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = aVar.getMeasuredWidth() - x;
            if (syVar != null) {
                animatorSet.playTogether(syVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, View.TRANSLATION_X, aVar.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, aVar.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / aVar.getMeasuredWidth()) * measuredWidth), 250));
            animatorSet.setInterpolator(k93.h);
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
        if (syVar == null) {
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
        animatorSet2.setInterpolator(k93.h);
        animatorSet2.addListener(new e(this));
        animatorSet2.start();
        vv vvVar = this.l0;
        m mVar3 = this.y0[0];
        if (mVar3 != null && xwa.q0) {
            v0 = mVar3.getBackgroundColor();
        } else {
            v0 = d7c.v0(null, d7c.yl, false);
        }
        vvVar.setMenuColors(v0);
        vv vvVar2 = this.l0;
        m mVar4 = this.y0[0];
        if (mVar4 != null && xwa.q0) {
            v02 = mVar4.getActionBarColor();
        } else {
            v02 = d7c.v0(null, d7c.yl, false);
        }
        vvVar2.d(v02, true);
        vv vvVar3 = this.l0;
        m mVar5 = this.y0[0];
        if (mVar5 != null && mVar5.d()) {
            z = true;
        } else {
            z = false;
        }
        vvVar3.setIsTonsite(z);
        vv vvVar4 = this.l0;
        m mVar6 = this.y0[0];
        if (mVar6 != null && mVar6.c()) {
            z2 = true;
        }
        vvVar4.setIsLocal(z2);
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
        sy syVar = this.O;
        boolean z2 = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            a aVar = this.k0;
            if (syVar != null) {
                x = syVar.M * syVar.c.getWidth();
            } else {
                x = aVar.getX();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = aVar.getMeasuredWidth() - x;
            if (syVar != null) {
                animatorSet.playTogether(syVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, View.TRANSLATION_X, aVar.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, aVar.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / aVar.getMeasuredWidth()) * measuredWidth), 250));
            animatorSet.setInterpolator(k93.h);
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
        if (syVar == null) {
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
        animatorSet2.setInterpolator(k93.h);
        animatorSet2.addListener(new g(this, i));
        animatorSet2.start();
        vv vvVar = this.l0;
        m mVar3 = this.y0[0];
        if (mVar3 != null && xwa.q0) {
            v0 = mVar3.getBackgroundColor();
        } else {
            v0 = d7c.v0(null, d7c.yl, false);
        }
        vvVar.setMenuColors(v0);
        vv vvVar2 = this.l0;
        m mVar4 = this.y0[0];
        if (mVar4 != null && xwa.q0) {
            v02 = mVar4.getActionBarColor();
        } else {
            v02 = d7c.v0(null, d7c.yl, false);
        }
        vvVar2.d(v02, true);
        vv vvVar3 = this.l0;
        m mVar5 = this.y0[0];
        if (mVar5 != null && mVar5.d()) {
            z = true;
        } else {
            z = false;
        }
        vvVar3.setIsTonsite(z);
        vv vvVar4 = this.l0;
        m mVar6 = this.y0[0];
        if (mVar6 != null && mVar6.c()) {
            z2 = true;
        }
        vvVar4.setIsLocal(z2);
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
                    rk4.g(e, true);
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
                this.k0.post(new zu(this, (byte) 11));
                v28.f(this.b0).k(v28.f1, new Object[0]);
                return;
            }
        }
    }

    public final boolean L(qh7 qh7Var, TLRPC.TL_webPage tL_webPage, String str, String str2) {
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
        sy syVar = this.O;
        if (syVar == null && this.Z) {
            return false;
        }
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && (eVar.getParentLayout() instanceof ActionBarLayout)) {
            cn.x1((ActionBarLayout) this.Q.getParentLayout());
        }
        if (qh7Var != null) {
            if (tL_webPage == null) {
                tL_webPage2 = qh7Var.k.media.webpage;
            } else {
                tL_webPage2 = tL_webPage;
            }
            if (tL_webPage2 != null && (page = tL_webPage2.cached_page) != null && page.local != null) {
                z = true;
            } else {
                z = false;
            }
            for (int i2 = 0; i2 < qh7Var.k.entities.size(); i2++) {
                TLRPC.MessageEntity messageEntity = qh7Var.k.entities.get(i2);
                if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                    try {
                        String str4 = qh7Var.k.message;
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
                        rk4.g(e, true);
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
        if (syVar != null && !arrayList.isEmpty()) {
            z2 = z;
            r5 = 1;
        } else {
            z2 = z;
            r5 = 0;
        }
        if (r5 == 0) {
            arrayList.clear();
            this.k0.setTranslationX(0.0f);
            if (syVar != null) {
                syVar.M = 0.0f;
                syVar.c.invalidate();
                syVar.u();
                syVar.r();
            }
            this.k0.setTranslationY(0.0f);
            this.y0[0].setTranslationY(0.0f);
            this.y0[0].setTranslationX(0.0f);
            this.y0[1].setTranslationX(0.0f);
            this.y0[0].setAlpha(1.0f);
            this.j0.setInnerTranslationX(0.0f);
            this.y0[0].f();
            V(cn.M(56.0f));
        }
        if (syVar != null && ly0.U0) {
            syVar.a.d();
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
                if (qh7Var != null) {
                    i = qh7Var.K1;
                } else {
                    i = yuc.w0;
                }
                int i4 = i;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod_messages_getWebPage, new nv((o) this, i4, tL_webPage2, qh7Var, (boolean) r5, str3));
            }
        } else {
            d(r5, str2);
        }
        vv vvVar = this.l0;
        if (vvVar != null && r5 == 0) {
            vvVar.setIsLocal(this.y0[0].c());
        }
        this.X = null;
        if (syVar != null) {
            if (r5 == 0) {
                cn.F2(this.j0);
                syVar.d = this.j0;
                syVar.A();
                syVar.c.addView(this.j0, eff.c(-1.0f, -1));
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
                rk4.g(e3, true);
                return false;
            }
        } else {
            this.i0.flags &= -17;
            ((WindowManager) this.P.getSystemService("window")).updateViewLayout(this.j0, this.i0);
        }
        this.Z = true;
        this.d0 = (byte) 1;
        if (r5 == 0) {
            if (syVar != null) {
                if (r5 != 0) {
                    syVar.a.e();
                } else if (!syVar.h) {
                    syVar.q(syVar.b);
                    syVar.o();
                }
            } else {
                this.j0.setAlpha(0.0f);
                this.k0.setAlpha(0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.k0, property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.j0, View.TRANSLATION_X, cn.M(56.0f), 0.0f));
                this.e0 = new zu(this, (byte) 9);
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(this.g0);
                animatorSet.addListener(new zv(this));
                this.f0 = System.currentTimeMillis();
                cn.g3(new hj2(this, animatorSet, (byte) 28));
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
            ((LaunchActivity) this.P).v0(new wx1(bundle), false, true);
            l(false, true);
        }
    }

    public final void O(String str, String str2, uv uvVar) {
        Activity activity = this.P;
        if (activity != null && !activity.isFinishing()) {
            m mVar = this.y0[0];
            if (mVar != null && mVar.c()) {
                String M0 = uo6.M0(2131747347, null);
                int indexOf = M0.indexOf("%");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(M0, str));
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(new URLSpan(str), indexOf, str.length() + indexOf, 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, this.P);
                String M02 = uo6.M0(2131747344, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M02;
                efVar.X = spannableStringBuilder;
                efVar.l0 = false;
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.j(uo6.M0(2131747382, null), new ov(this, str, str2, uvVar, (byte) 0));
                alertDialog$Builder.o();
                return;
            }
            P(str, str2, uvVar);
        }
    }

    public final void P(String str, String str2, uv uvVar) {
        sy syVar;
        uv uvVar2 = this.R0;
        if (uvVar2 != null) {
            uvVar2.a(false);
        }
        this.R0 = uvVar;
        if (this.K0 != 0) {
            ConnectionsManager.getInstance(this.b0).cancelRequest(this.K0, false);
            this.K0 = 0;
        }
        boolean[] zArr = new boolean[1];
        if (k31.n(this.P, str, false)) {
            if (this.h0.isEmpty() && (syVar = this.O) != null) {
                syVar.a(false);
                return;
            }
            return;
        }
        pv pvVar = new pv(this, str, zArr, uvVar);
        int i = this.M0 + 1;
        this.M0 = i;
        Z(true);
        TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
        tLMethod_messages_getWebPage.url = str;
        tLMethod_messages_getWebPage.hash = 0;
        this.K0 = ConnectionsManager.getInstance(this.b0).sendRequest(tLMethod_messages_getWebPage, new qv(this, i, uvVar, str2, pvVar, tLMethod_messages_getWebPage));
        if (uvVar != null) {
            uvVar.b = new gs7(this, i, uvVar, (byte) 5);
            uvVar.d();
        }
    }

    public final void Q() {
        int v0;
        int v02;
        TextView textView = this.G0;
        if (textView != null) {
            int i = d7c.c6;
            k3a d0 = d7c.d0(d7c.v0(null, i, false), 2, -1);
            b8c M = f8c.M(i);
            textView.setBackground(d0);
            f8c.j(textView, d0, null, M, null);
            f8c.X(this.G0, d7c.y8, null);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.F0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            f8c.h(d7c.A8, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
        ImageView imageView = this.v0;
        if (imageView != null) {
            f8c.s(imageView, d7c.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.v0;
            int i2 = d7c.t8;
            f8c.R(imageView2, d7c.d0(d7c.v0(null, i2, false), 1, -1), null, f8c.M(i2), null);
        }
        ImageView imageView3 = this.w0;
        if (imageView3 != null) {
            f8c.s(imageView3, d7c.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView4 = this.w0;
            int i3 = d7c.t8;
            f8c.R(imageView4, d7c.d0(d7c.v0(null, i3, false), 1, -1), null, f8c.M(i3), null);
        }
        kp kpVar = this.x0;
        if (kpVar != null) {
            f8c.U(kpVar, d7c.A6, null);
        }
        vv vvVar = this.l0;
        if (vvVar != null) {
            m mVar = this.y0[0];
            if (mVar != null && xwa.q0) {
                v0 = mVar.getBackgroundColor();
            } else {
                v0 = d7c.v0(null, d7c.yl, false);
            }
            vvVar.setMenuColors(v0);
            vv vvVar2 = this.l0;
            m mVar2 = this.y0[0];
            if (mVar2 != null && xwa.q0) {
                v02 = mVar2.getActionBarColor();
            } else {
                v02 = d7c.v0(null, d7c.yl, false);
            }
            vvVar2.d(v02, true);
        }
        this.p0.setColor(d7c.v0(null, d7c.yl, false));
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
            Point point = cn.q;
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
                    pageblockparagraph.text = jkd.d(textanchor.text, lowerCase, lowerCase2);
                    this.y0[0].c.getClass();
                    int I = dz.I(pageblockparagraph);
                    vo9 x = this.y0[0].c.x(null, I);
                    View view = x.a;
                    this.y0[0].c.H(I, x, pageblockparagraph, 0, 0, false);
                    h01 j = k09.j(this.P, false, 1, null);
                    j.w0 = false;
                    j.x0 = false;
                    LinearLayout linearLayout = new LinearLayout(this.P);
                    linearLayout.setOrientation(1);
                    f5c f5cVar = new f5c();
                    this.U0 = f5cVar;
                    f5cVar.Q(linearLayout);
                    this.U0.D = new xv(this, (byte) 1);
                    ac acVar = new ac(this.P, (byte) 11);
                    acVar.setTextSize(1, 16.0f);
                    acVar.setTypeface(cn.o());
                    acVar.setText(uo6.M0(2131748834, null));
                    if (this.y0[0].c.K) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    acVar.setGravity(i | 16);
                    acVar.setTextColor(d7c.v0(null, d7c.A6, false));
                    acVar.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                    linearLayout.addView(acVar, new LinearLayout.LayoutParams(-1, cn.M(48.0f) + 1));
                    view.setTag("bottomSheet");
                    linearLayout.addView(view, eff.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                    q5c m = this.U0.m(this.P);
                    xfa xfaVar = new xfa(this, this.P, linearLayout, (byte) 1);
                    j.A0 = new sv(this, (byte) 0);
                    xfaVar.addView(linearLayout, -1, -2);
                    xfaVar.addView(m, -1, -2);
                    j.Q = xfaVar;
                    if (this.T0.w()) {
                        this.T0.e(false);
                    }
                    this.M = j;
                    Y(j);
                    return true;
                } else if (num2.intValue() >= 0 && num2.intValue() < this.y0[0].c.e.size()) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) this.y0[0].c.e.get(num2.intValue());
                    TL_iv.PageBlock w = w(pageBlock);
                    if ((w instanceof ty) && M((ty) w)) {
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
                            int I2 = dz.I(pageBlock);
                            vo9 x2 = this.y0[0].c.x(null, I2);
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
                        d6b d6bVar = new d6b(this.y0[0].getContext());
                        d6bVar.a = num2.intValue();
                        d6bVar.s = (-cn.M(56.0f)) - num.intValue();
                        this.y0[0].d.v0(d6bVar);
                        return true;
                    }
                    this.y0[0].d.g1(num2.intValue(), (-cn.M(56.0f)) - num.intValue());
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
        vv vvVar = this.l0;
        if (vvVar != null && !vvVar.a0 && !vvVar.d0) {
            int j = Utilities.j(i, cn.M(56.0f), cn.M(24.0f));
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
        sy syVar;
        gf6 gf6Var = this.Z0;
        if (gf6Var != null) {
            gf6Var.a();
            this.Z0 = null;
        }
        this.Z0 = LaunchActivity.d0();
        this.Q = eVar;
        if (!(eVar instanceof r94)) {
            i = eVar.getCurrentAccount();
        } else {
            i = yuc.w0;
        }
        this.b0 = i;
        v28.f(i).b(this, v28.g2);
        v28.f(this.b0).b(this, v28.h2);
        v28.f(this.b0).b(this, v28.i2);
        v28.f(this.b0).b(this, v28.j2);
        v28.f(this.b0).b(this, v28.r4);
        Activity activity2 = this.P;
        if (activity2 != activity && (activity2 == null || !this.N || (syVar = this.O) == null || syVar.e == null)) {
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
            this.j0.addView(aVar, eff.e(-1, -1, 51));
            if (this.O == null) {
                this.j0.setFitsSystemWindows(true);
                this.k0.setOnApplyWindowInsetsListener(new vu((byte) 0));
            }
            FrameLayout frameLayout = new FrameLayout(activity);
            this.T = frameLayout;
            frameLayout.setBackgroundColor(-16777216);
            this.T.setVisibility(4);
            this.j0.addView(this.T, eff.c(-1.0f, -1));
            iz izVar = new iz(activity);
            this.V = izVar;
            izVar.setVisibility(0);
            this.V.setBackgroundColor(-16777216);
            this.T.addView(this.V, eff.e(-1, -1, 17));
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
                this.k0.addView(mVar, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
                mVar.b.setOnItemLongClickListener(new yu(this));
                mVar.b.setOnItemClickListener(new defpackage.n(this, mVar, (byte) 14));
                i4++;
            }
            this.k0.addView(new FrameLayout(activity), eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
            this.A0.setColor(-16777216);
            this.B0.setColor(-16777216);
            this.E0.setColor(-14408666);
            this.C0.setColor(-16777216);
            vv vvVar = new vv(this, activity);
            this.l0 = vvVar;
            if (this.O != null) {
                z = true;
            } else {
                z = false;
            }
            vvVar.i0 = z;
            this.k0.addView(vvVar, eff.e(-1, -2, 48));
            this.l0.setOnClickListener(new defpackage.s(this, activity, (byte) 17));
            this.l0.f0.addTextChangedListener(new d7(this, (byte) 2));
            ib ibVar = new ib(activity);
            this.m0 = ibVar;
            ibVar.setOpenProgress(0.0f);
            this.m0.x.l(new defpackage.x(this, (byte) 4));
            this.k0.addView(this.m0, eff.c(-1.0f, -1));
            this.n0 = new zu(this, (byte) 0);
            this.l0.P.setOnClickListener(new xu(this, (byte) 2));
            this.l0.P.setOnLongClickListener(new av(this, (byte) 0));
            this.l0.setMenuListener(new x0(this, activity, (byte) 3));
            this.l0.S.setOnClickListener(new xu(this, (byte) 3));
            b6 b6Var = new b6(this.P, (byte) 1);
            this.u0 = b6Var;
            b6Var.setOnTouchListener(new s8((byte) 14));
            this.u0.setWillNotDraw(false);
            this.u0.setTranslationY(cn.M(51.0f));
            this.u0.setVisibility(4);
            this.u0.setFocusable(true);
            this.u0.setFocusableInTouchMode(true);
            this.u0.setClickable(true);
            this.u0.setPadding(0, cn.M(3.0f), 0, 0);
            this.k0.addView(this.u0, eff.e(-1, 51, 80));
            new pa6(this.j0, false, new wu(this, (byte) 0));
            ImageView imageView = new ImageView(this.P);
            this.v0 = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            this.v0.setImageResource(2131232189);
            ImageView imageView2 = this.v0;
            int i5 = d7c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f8c.s(imageView2, i5, null, mode);
            ImageView imageView3 = this.v0;
            int i6 = d7c.t8;
            f8c.R(imageView3, d7c.d0(d7c.v0(null, i6, false), 1, -1), null, f8c.M(i6), null);
            this.u0.addView(this.v0, eff.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
            this.v0.setOnClickListener(new xu(this, (byte) 0));
            this.v0.setContentDescription(uo6.M0(2131754774, null));
            ImageView imageView4 = new ImageView(this.P);
            this.w0 = imageView4;
            imageView4.setScaleType(scaleType);
            this.w0.setImageResource(2131232188);
            f8c.s(this.w0, i5, null, mode);
            f8c.R(this.w0, d7c.d0(d7c.v0(null, i6, false), 1, -1), null, f8c.M(i6), null);
            this.u0.addView(this.w0, eff.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            this.w0.setOnClickListener(new xu(this, (byte) 1));
            this.w0.setContentDescription(uo6.M0(2131754773, null));
            kp kpVar = new kp(this.P, true, true, true);
            this.x0 = kpVar;
            kpVar.setScaleProperty(0.6f);
            this.x0.b(0.4f, 350L, k93.h);
            f8c.U(this.x0, i5, null);
            this.x0.setTextSize(cn.M(15.0f));
            this.x0.setTypeface(cn.o());
            this.x0.setGravity(3);
            this.x0.getDrawable().N = cn.q.x;
            this.u0.addView(this.x0, eff.d(-2, -2.0f, 19, 18.0f, 0.0f, 108.0f, 0.0f));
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
                v0 = d7c.v0(null, d7c.U6, true);
            } else {
                v0 = d7c.v0(null, d7c.U6, false);
            }
            if (cn.B(v0) >= 0.721f && Build.VERSION.SDK_INT >= 26) {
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
            f5c f5cVar = new f5c();
            this.T0 = f5cVar;
            f5cVar.Q(this.y0[0].b);
            if (cq7.w1(this.b0).o4.s()) {
                this.T0.k0 = new yu(this);
            }
            f5c f5cVar2 = this.T0;
            f5cVar2.z0 = this.y0[0].d;
            f5cVar2.D = new xv(this, (byte) 0);
            this.k0.addView(f5cVar2.m(activity));
            a aVar2 = this.k0;
            cu8 cu8Var = new cu8(aVar2, aVar2);
            this.V0 = cu8Var;
            cu8Var.F = new yu(this);
            cu8Var.E = new wvd(this, (byte) 6);
            this.p0.setColor(d7c.v0(null, d7c.yl, false));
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
        h01 h01Var = this.M;
        if (h01Var != null) {
            h01Var.dismiss();
            this.M = null;
        }
        h01 j = k09.j(this.P, false, 1, null);
        try {
            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e) {
            rk4.g(e, true);
            str2 = str;
        }
        j.R = str2;
        j.S = false;
        j.T = true;
        CharSequence[] charSequenceArr = {uo6.M0(2131747382, null), uo6.M0(2131751690, null)};
        jj jjVar = new jj(this, str, (byte) 1);
        j.O = charSequenceArr;
        j.N = jjVar;
        j.J0 = new kv(this, (byte) 1);
        Y(j);
    }

    public final void Y(h01 h01Var) {
        if (this.P != null) {
            try {
                h01 h01Var2 = this.o0;
                if (h01Var2 != null) {
                    h01Var2.dismiss();
                    this.o0 = null;
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            try {
                this.o0 = h01Var;
                h01Var.setCanceledOnTouchOutside(true);
                this.o0.setOnDismissListener(new kv(this, (byte) 0));
                h01Var.show();
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
    }

    public final void Z(boolean z) {
        cn.r(this.n0);
        vv vvVar = this.l0;
        if (z) {
            vvVar.h0.a(false, 0.0f);
            this.l0.h0.a(true, 0.3f);
            cn.h3(this.n0, 100L);
            return;
        }
        vvVar.h0.a(true, 1.0f);
    }

    @Override
    public final void a(dz dzVar, t4c t4cVar) {
        String str;
        String str2;
        uj6 uj6Var;
        String lowerCase;
        if (t4cVar != null && (str = t4cVar.b) != null) {
            h01 h01Var = this.M;
            uv uvVar = null;
            if (h01Var != null) {
                h01Var.dismiss();
                this.M = null;
            }
            int lastIndexOf = str.lastIndexOf(35);
            boolean z = false;
            if (lastIndexOf != -1) {
                boolean isEmpty = TextUtils.isEmpty(dzVar.I.cached_page.url);
                TLRPC.WebPage webPage = dzVar.I;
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
                ay ayVar = this.d;
                if (ayVar != null && (uj6Var = this.b) != null) {
                    uvVar = new uv(this, ayVar, uj6Var);
                }
                O(str, str2, uvVar);
            }
        }
    }

    public final void a0() {
        LaunchActivity launchActivity;
        FrameLayout frameLayout;
        if (this.a0 && (launchActivity = LaunchActivity.N1) != null && !launchActivity.isFinishing()) {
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
            new b61(frameLayout, null).G(2131623982, 4, cn.R2(uo6.M0(2131752817, null), -1, 0, new zu(this, (byte) 8), null)).k(true);
        }
    }

    @Override
    public final boolean b(dz dzVar, TL_iv.PageBlock pageBlock) {
        int indexOf;
        List list;
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && eVar.getParentActivity() != null) {
            if ((pageBlock instanceof TL_iv.pageBlockVideo) && !cz.g(dzVar.I, pageBlock)) {
                list = Collections.singletonList(pageBlock);
                indexOf = 0;
            } else {
                ArrayList arrayList = new ArrayList(dzVar.f);
                indexOf = dzVar.f.indexOf(pageBlock);
                list = arrayList;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            r0.U1(null, this.Q, null);
            if (r0.n1(null, null, null, null, null, null, null, indexOf, new ey(this, list), null, 0L, 0L, 0L, true, new ly(this, dzVar.I, list), null)) {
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
        ofFloat.addUpdateListener(new hv(this, (byte) 1));
        this.c1.addListener(new a8((byte) 2, this, z));
        this.c1.setDuration(320L);
        this.c1.setInterpolator(k93.h);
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
            if (((obj instanceof TLRPC.WebPage) && ((TLRPC.WebPage) obj).cached_page != null) || (obj instanceof yx)) {
                int i5 = 1;
                if (!z && i != 0) {
                    m[] mVarArr = this.y0;
                    m mVar = mVarArr[1];
                    mVarArr[1] = mVarArr[0];
                    mVarArr[0] = mVar;
                    this.l0.i();
                    this.e1.a(this.y0[0].getBackgroundColor(), true);
                    this.f1.a(this.y0[1].getBackgroundColor(), true);
                    sy syVar = this.O;
                    if (syVar != null) {
                        syVar.z();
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
                        Point point = cn.q;
                        mVar3.setTranslationX(point.x);
                        this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[0], View.TRANSLATION_X, point.x, 0.0f));
                    } else if (i == -1) {
                        this.y0[0].setTranslationX(0.0f);
                        this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[1], View.TRANSLATION_X, 0.0f, cn.q.x));
                    }
                    this.z0.setDuration(320L);
                    this.z0.setInterpolator(k93.h);
                    this.z0.addListener(new c(this, i4));
                    this.j0.f = true;
                    vv vvVar = this.l0;
                    m mVar4 = this.y0[0];
                    if (mVar4 != null && xwa.q0) {
                        v0 = mVar4.getBackgroundColor();
                    } else {
                        v0 = d7c.v0(null, d7c.yl, false);
                    }
                    vvVar.setMenuColors(v0);
                    vv vvVar2 = this.l0;
                    m mVar5 = this.y0[0];
                    if (mVar5 != null && xwa.q0) {
                        v02 = mVar5.getActionBarColor();
                    } else {
                        v02 = d7c.v0(null, d7c.yl, false);
                    }
                    vvVar2.d(v02, true);
                    vv vvVar3 = this.l0;
                    m mVar6 = this.y0[0];
                    if (mVar6 != null && mVar6.d()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vvVar3.setIsTonsite(z2);
                    vv vvVar4 = this.l0;
                    m mVar7 = this.y0[0];
                    if (mVar7 != null && mVar7.c()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    vvVar4.setIsLocal(z3);
                    AnimatorSet animatorSet = this.z0;
                    Objects.requireNonNull(animatorSet);
                    cn.g3(new bv(animatorSet, (byte) 0));
                }
                if (!z) {
                    this.T0.e(true);
                }
                dz dzVar = this.y0[z ? 1 : 0].c;
                if (z) {
                    obj = y50.g(2, this.h0);
                }
                this.y0[z ? 1 : 0].a();
                if (obj instanceof TLRPC.WebPage) {
                    TLRPC.WebPage webPage = (TLRPC.WebPage) obj;
                    this.y0[z ? 1 : 0].setWeb(null);
                    this.y0[z ? 1 : 0].setType(0);
                    TL_iv.Page page = webPage.cached_page;
                    dzVar.K = page.rtl;
                    dzVar.I = webPage;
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
                                        dzVar.J = (TL_iv.pageBlockChannel) pageBlock2;
                                    }
                                }
                            }
                        } else if (i6 == 1 && dzVar.J != null) {
                        }
                        if (i6 == size - 1) {
                            i3 = i6;
                        } else {
                            i3 = 0;
                        }
                        dzVar.F(dzVar, pageBlock, 0, 0, i3);
                    }
                    dzVar.f();
                    if (this.h0.size() != 1 && i != -1) {
                        bi6 bi6Var = this.y0[z ? 1 : 0].d;
                        sy syVar2 = this.O;
                        if (syVar2 == null) {
                            i5 = 0;
                        }
                        if (syVar2 != null) {
                            i2 = cn.M(32.0f);
                        } else {
                            i2 = 0;
                        }
                        bi6Var.g1(i5, i2);
                    } else {
                        SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("articles", 0);
                        String str = "article" + webPage.id;
                        int i7 = sharedPreferences.getInt(str, -1);
                        boolean z4 = sharedPreferences.getBoolean(str.concat("r"), true);
                        Point point2 = cn.q;
                        if (point2.x <= point2.y) {
                            i5 = 0;
                        }
                        if (z4 == i5) {
                            M = sharedPreferences.getInt(str.concat("o"), 0) - this.y0[z ? 1 : 0].b.getPaddingTop();
                        } else {
                            M = cn.M(10.0f);
                        }
                        if (i7 != -1) {
                            this.y0[z ? 1 : 0].d.g1(i7, M);
                        }
                    }
                } else if (obj instanceof yx) {
                    this.y0[z ? 1 : 0].setType(1);
                    this.y0[z ? 1 : 0].f();
                    this.y0[z ? 1 : 0].setWeb((yx) obj);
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
        t01 t01Var = new t01();
        t01Var.x = str;
        this.h0.add(t01Var);
        this.l0.h(false);
        c0(i, t01Var, false);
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
            vv vvVar = this.l0;
            vvVar.d[0] = this.y0[0].getProgress();
            vvVar.invalidate();
            vv vvVar2 = this.l0;
            vvVar2.d[1] = this.y0[1].getProgress();
            vvVar2.invalidate();
            this.l0.setTransitionProgress(f3);
            vv vvVar3 = this.l0;
            if (!vvVar3.d0 && !vvVar3.a0) {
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
                        float V1 = cn.V1(f, f2, f3);
                        this.l0.Q.c(false, 1.0f - V1);
                        this.l0.T.a();
                        vv vvVar4 = this.l0;
                        if (V1 > 0.5f) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        vvVar4.setBackButtonCached(z3);
                    }
                    this.l0.setHasForward(this.y0[0].w);
                    this.l0.setIsLocal(this.y0[0].c());
                    vv vvVar5 = this.l0;
                    if (this.y0[0].getWebView() != null && this.y0[0].getWebView().b) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    vvVar5.setIsLoaded(z4);
                }
            }
            vv vvVar6 = this.l0;
            int actionBarColor = this.y0[0].getActionBarColor();
            ArticleViewer$WindowView articleViewer$WindowView2 = this.j0;
            if (!articleViewer$WindowView2.e && !articleViewer$WindowView2.f) {
                z = false;
            } else {
                z = true;
            }
            vvVar6.b(0, this.e1.a(actionBarColor, z));
            vv vvVar7 = this.l0;
            int actionBarColor2 = this.y0[1].getActionBarColor();
            ArticleViewer$WindowView articleViewer$WindowView3 = this.j0;
            if (!articleViewer$WindowView3.e && !articleViewer$WindowView3.f) {
                z2 = false;
            } else {
                z2 = true;
            }
            vvVar7.b(1, this.f1.a(actionBarColor2, z2));
            this.l0.d(mr2.f(f3, this.y0[0].getActionBarColor(), this.y0[1].getActionBarColor()), false);
            vv vvVar8 = this.l0;
            int i = (translationX > 0.5f ? 1 : (translationX == 0.5f ? 0 : -1));
            m[] mVarArr2 = this.y0;
            if (i > 0) {
                mVar2 = mVarArr2[0];
            } else {
                mVar2 = mVarArr2[1];
            }
            vvVar8.setMenuType(mVar2.a);
            sy syVar = this.O;
            if (syVar != null) {
                syVar.c.invalidate();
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
        aw awVar;
        qh7 messageObject;
        if (i == v28.j2) {
            qh7 qh7Var = (qh7) objArr[0];
            if (this.y0 != null) {
                int i3 = 0;
                while (true) {
                    m[] mVarArr = this.y0;
                    if (i3 < mVarArr.length) {
                        int childCount = mVarArr[i3].b.getChildCount();
                        for (int i4 = 0; i4 < childCount; i4++) {
                            View childAt = this.y0[i3].b.getChildAt(i4);
                            if (childAt instanceof aw) {
                                ((aw) childAt).a(true);
                            }
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            }
        } else if (i != v28.h2 && i != v28.i2) {
            if (i == v28.g2) {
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
                                    if ((childAt2 instanceof aw) && (messageObject = (awVar = (aw) childAt2).getMessageObject()) != null && messageObject.i1() == num.intValue()) {
                                        qh7 qh7Var2 = MediaController.x().y0;
                                        if (qh7Var2 != null) {
                                            messageObject.b0 = qh7Var2.b0;
                                            messageObject.i0 = qh7Var2.i0;
                                            messageObject.j0 = qh7Var2.j0;
                                            awVar.b();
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
            } else if (i == v28.r4 && this.y0 != null) {
                int i7 = 0;
                while (true) {
                    m[] mVarArr3 = this.y0;
                    if (i7 < mVarArr3.length) {
                        int childCount3 = mVarArr3[i7].b.getChildCount();
                        for (int i8 = 0; i8 < childCount3; i8++) {
                            View childAt3 = this.y0[i7].b.getChildAt(i8);
                            if (childAt3 instanceof tx) {
                                ((tx) childAt3).e.invalidate();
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
                        if (childAt4 instanceof aw) {
                            aw awVar2 = (aw) childAt4;
                            if (awVar2.getMessageObject() != null) {
                                awVar2.a(true);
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
        kp kpVar = this.x0;
        if (size == 0) {
            kpVar.setText(uo6.M0(2131747736, null));
        } else if (size == 1) {
            kpVar.setText(uo6.M0(2131747392, null));
        } else {
            kpVar.setText(String.format(uo6.J0(size, "CountOfResults"), Integer.valueOf(i + 1), Integer.valueOf(size)));
        }
    }

    public final void g0(boolean z) {
        boolean z2;
        boolean z3 = false;
        this.l0.g(0, this.y0[0].getTitle(), z);
        this.l0.f(0, this.y0[0].getSubtitle());
        vv vvVar = this.l0;
        if (this.y0[0].e() && this.y0[0].getWebView() != null && this.y0[0].getWebView().I) {
            z2 = true;
        } else {
            z2 = false;
        }
        vvVar.e(0, z2);
        this.l0.g(1, this.y0[1].getTitle(), z);
        this.l0.f(1, this.y0[1].getSubtitle());
        vv vvVar2 = this.l0;
        if (this.y0[1].e() && this.y0[1].getWebView() != null && this.y0[1].getWebView().I) {
            z3 = true;
        }
        vvVar2.e(1, z3);
    }

    public final void h() {
        this.O0 = false;
        zx zxVar = this.P0;
        if (zxVar != null) {
            this.j0.removeCallbacks(zxVar);
            this.P0 = null;
        }
        zx zxVar2 = this.Q0;
        if (zxVar2 != null) {
            this.j0.removeCallbacks(zxVar2);
            this.Q0 = null;
        }
    }

    public final void j(ev evVar) {
        if (this.N0 == cn.M(56.0f)) {
            if (evVar != null) {
                evVar.run();
                return;
            }
            return;
        }
        ValueAnimator duration = ValueAnimator.ofObject(new IntEvaluator(), Integer.valueOf(this.N0), Integer.valueOf(cn.M(56.0f))).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new hv(this, (byte) 0));
        duration.addListener(new defpackage.g0(evVar, (byte) 13));
        if (evVar != null) {
            duration.setDuration(duration.getDuration() / 2);
        }
        duration.start();
    }

    public final void k() {
        long j;
        wx wxVar;
        hy hyVar = this.y0[0].b;
        if (hyVar != null && this.a0) {
            float measuredHeight = hyVar.getMeasuredHeight() / 2.0f;
            Uri uri = null;
            float f = 0.0f;
            wx wxVar2 = null;
            for (int i = 0; i < hyVar.getChildCount(); i++) {
                View childAt = hyVar.getChildAt(i);
                if (childAt instanceof wx) {
                    float measuredHeight2 = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop();
                    if (wxVar2 == null || Math.abs(measuredHeight - measuredHeight2) < Math.abs(measuredHeight - f)) {
                        wxVar2 = (wx) childAt;
                        f = measuredHeight2;
                    }
                }
            }
            boolean z = PhotoViewer.r0().f;
            if (z || ((wxVar = this.y) != null && wxVar != wxVar2 && this.x != null)) {
                VideoPlayerHolderBase videoPlayerHolderBase = this.x;
                if (videoPlayerHolderBase != null) {
                    wx wxVar3 = this.y;
                    long j2 = wxVar3.P.video_id;
                    xx a = xx.a(videoPlayerHolderBase, wxVar3);
                    wxVar3.c(a);
                    this.H.k(j2, a);
                    wx wxVar4 = this.y;
                    xx xxVar = wxVar4.Q;
                    if (xxVar != null) {
                        Bitmap bitmap = xxVar.b;
                        if (bitmap != null) {
                            wxVar4.e.e0(bitmap);
                        }
                        this.y.e(false);
                    }
                    this.x.release(null);
                }
                this.x = null;
                this.y = null;
            }
            if (!z && wxVar2 != null) {
                int i2 = wx.c0;
                ev5 ev5Var = wxVar2.a;
                if (wxVar2.S != null && ev5Var.x == null) {
                    ev5Var.x = new vx(wxVar2).with(wxVar2.n);
                    TLRPC.Document document = wxVar2.S;
                    for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                        if (document.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i3);
                            wxVar2.h.a(tL_documentAttributeVideo.w / tL_documentAttributeVideo.h, 0);
                        }
                    }
                    TLRPC.WebPage webPage = wxVar2.b.I;
                    if (webPage != null) {
                        uri = zl4.d(((o) ev5Var).b0, webPage, document);
                    }
                    if (uri != null) {
                        VideoPlayerHolderBase videoPlayerHolderBase2 = ev5Var.x;
                        xx xxVar2 = wxVar2.Q;
                        if (xxVar2 == null) {
                            j = 0;
                        } else {
                            j = xxVar2.a;
                        }
                        videoPlayerHolderBase2.seekTo(j);
                        ev5Var.x.preparePlayer(uri, true, 1.0f);
                        ev5Var.x.play();
                    }
                }
                this.y = wxVar2;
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
                sy syVar = this.O;
                if (syVar != null) {
                    syVar.a(false);
                    return;
                }
                if (this.T.getVisibility() == 0) {
                    if (this.S != null) {
                        this.T.setVisibility(4);
                        this.W.onCustomViewHidden();
                        this.T.removeView(this.S);
                        this.S = null;
                    } else {
                        bld bldVar = this.J0;
                        if (bldVar != null && bldVar.a0) {
                            bldVar.a0 = false;
                            bldVar.m();
                            bldVar.l(false);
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
                vv vvVar = this.l0;
                if (vvVar.a0) {
                    vvVar.h(false);
                } else if (vvVar.d0) {
                    vvVar.k(false);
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
                            Object n = pl4.n(1, arrayList);
                            if (n instanceof yx) {
                                ((yx) n).a();
                            }
                            if (n instanceof TLRPC.WebPage) {
                                jkd.o((TLRPC.WebPage) n);
                            }
                            c0(-1, arrayList.get(arrayList.size() - 1), false);
                            return;
                        }
                    }
                    v28.f(this.b0).n(this, v28.g2);
                    v28.f(this.b0).n(this, v28.h2);
                    v28.f(this.b0).n(this, v28.i2);
                    v28.f(this.b0).n(this, v28.j2);
                    v28.f(this.b0).n(this, v28.r4);
                    gf6 gf6Var = this.Z0;
                    if (gf6Var != null) {
                        gf6Var.a();
                        this.Z0 = null;
                    }
                    this.Q = null;
                    try {
                        h01 h01Var = this.o0;
                        if (h01Var != null) {
                            h01Var.dismiss();
                            this.o0 = null;
                        }
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, property, 0.0f), ObjectAnimator.ofFloat(this.k0, property, 0.0f), ObjectAnimator.ofFloat(this.j0, View.TRANSLATION_X, 0.0f, cn.M(56.0f)));
                    this.d0 = (byte) 2;
                    this.e0 = new zu(this, (byte) 6);
                    animatorSet.setDuration(150L);
                    animatorSet.setInterpolator(this.g0);
                    animatorSet.addListener(new defpackage.g0(this, (byte) 14));
                    this.f0 = System.currentTimeMillis();
                    this.k0.setLayerType(2, null);
                    animatorSet.start();
                    while (true) {
                        jv6 jv6Var = this.H;
                        if (i < jv6Var.m()) {
                            xx xxVar = (xx) jv6Var.n(i);
                            Bitmap bitmap = xxVar.b;
                            if (bitmap != null) {
                                bitmap.recycle();
                                xxVar.b = null;
                            }
                            i++;
                        } else {
                            jv6Var.b();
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
                if (obj instanceof yx) {
                    m mVar = this.y0[0];
                    if (mVar != null && mVar.O == obj) {
                        ((yx) obj).c(mVar);
                    }
                    m mVar2 = this.y0[1];
                    if (mVar2 != null && mVar2.O == obj) {
                        ((yx) obj).c(mVar2);
                    }
                    ((yx) obj).a();
                } else if (obj instanceof TLRPC.WebPage) {
                    jkd.o((TLRPC.WebPage) obj);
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
                    rk4.g(e, true);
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
                rk4.g(e2, true);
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
        this.W0 = new rp(new int[]{v28.r, v28.s});
        this.X0 = new me[2];
        this.b1 = -1;
        zu zuVar = new zu(this, (byte) 1);
        k93 k93Var = k93.h;
        this.e1 = new gn(zuVar, 320L, k93Var);
        this.f1 = new gn(new zu(this, (byte) 4), 320L, k93Var);
        this.N = false;
        this.O = null;
    }
}
